/*
 * SPDX-FileCopyrightText: 2022 klikli-dev
 *
 * SPDX-License-Identifier: MIT
 */

package com.klikli_dev.modonomicon.client.gui.book.markdown;

import com.klikli_dev.modonomicon.Modonomicon;
import com.klikli_dev.modonomicon.api.ModonomiconConstants.I18n.Gui;
import com.klikli_dev.modonomicon.book.error.BookErrorManager;
import com.klikli_dev.modonomicon.client.gui.book.markdown.internal.renderer.BulletListHolder;
import com.klikli_dev.modonomicon.client.gui.book.markdown.internal.renderer.OrderedListHolder;
import it.unimi.dsi.fastutil.objects.ObjectOpenHashSet;
import net.minecraft.ChatFormatting;
import net.minecraft.locale.Language;
import net.minecraft.network.chat.ClickEvent;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.HoverEvent;
import net.minecraft.network.chat.MutableComponent;
import net.minecraft.network.chat.Style;
import org.commonmark.node.*;
import org.commonmark.renderer.NodeRenderer;

import java.net.URI;
import java.util.Arrays;
import java.util.Set;

public class CoreComponentNodeRenderer extends AbstractVisitor implements NodeRenderer {

    private final ComponentNodeRendererContext context;

    public CoreComponentNodeRenderer(ComponentNodeRendererContext context) {
        this.context = context;
    }

    @Override
    public Set<Class<? extends Node>> getNodeTypes() {
        //we need to return nodes here even if we don't do special handling, otherwise they will be skipped.
        ObjectOpenHashSet<Class<? extends Node>> classes = new ObjectOpenHashSet<>(Arrays.asList(
                Document.class,
                Heading.class,
                Paragraph.class,
                BulletList.class,
                Link.class,
                ListItem.class,
                OrderedList.class,
                Emphasis.class,
                StrongEmphasis.class,
                Text.class,
                SoftLineBreak.class,
                HardLineBreak.class));
        classes.trim();
        return classes;
    }

    public void render(Node node) {
        node.accept(this);
    }

    @Override
    public void visit(BulletList bulletList) {
        //create a new list holder with our (potential) current holder as parent
        this.context.setListHolder(new BulletListHolder(this.context.getListHolder(), bulletList));

        //render the list
        this.visitChildren(bulletList);

        //Now, if we have a parent, set it as current to handle nested lists
        if (this.context.getListHolder().getParent() != null) {
            this.context.setListHolder(this.context.getListHolder().getParent());
        } else {
            this.context.setListHolder(null);
        }

        if (bulletList.getParent() instanceof ListItem item && item.getNext() instanceof ListItem) {
            //do nothing - we are in a nested list so the next item will finalize before handling children.
        } else {
            this.context.finalizeCurrentComponent();
        }
    }

    @Override
    public void visit(Emphasis emphasis) {
        var italic = this.context.getCurrentStyle().isItalic();
        this.context.setCurrentStyle(this.context.getCurrentStyle().withItalic(true));
        this.visitChildren(emphasis);
        this.context.setCurrentStyle(this.context.getCurrentStyle().withItalic(italic));
    }

    @Override
    public void visit(Paragraph paragraph) {
        //Each paragraph gets its own component, separated from the previous content by a blank line.
        //Lists are exempt: list items manage their own components and must not gain blank lines.
        if (this.context.getListHolder() == null
                && (!this.context.isEmptyComponent() || !this.context.getComponents().isEmpty())) {
            if (!this.context.isEmptyComponent()) {
                this.context.finalizeCurrentComponent();
            }
            //a leading newline wraps to exactly one empty line, giving the paragraph break
            this.context.getCurrentComponent().append(Component.literal("\n"));
        }
        this.visitChildren(paragraph);
    }

    @Override
    public void visit(HardLineBreak hardLineBreak) {
        //note: space-space-newline hard line breaks will usually not happen
        // due to java stripping trailing white spaces from text blocks
        // and data gen will use text blocks 99% of the time
        // one way to still get them is to use \s as the last space at the end of the line in the text block
        this.context.getCurrentComponent().append(Component.literal("\n"));

        //finalization is only required by lists currently, and they do it on their own
//        if (this.context.getListHolder() == null) {
//            this.context.finalizeCurrentComponent();
//        }
        this.visitChildren(hardLineBreak);
    }

    @Override
    public void visit(Link link) {
        try {
            for (var renderer : this.context.getLinkRenderers()) {
                if (renderer.visit(link, this::visitChildren, this.context)) {
                    return;
                }
            }

            //if no link renderer, we just do a http link
            var currentColor = this.context.getCurrentStyle().getColor();
            var hoverComponent = Component.translatable(Gui.HOVER_HTTP_LINK, link.getDestination());
            //if we have a color we use it, otherwise we use link default.
            this.context.setCurrentStyle(this.context.getCurrentStyle()
                    .withColor(currentColor == null ? this.context.getLinkColor() : currentColor)
                    .withClickEvent(new ClickEvent.OpenUrl(URI.create(link.getDestination())))
                    .withHoverEvent(new HoverEvent.ShowText(hoverComponent))
            );

            this.visitChildren(link);

            //at the end of the link we reset to our previous color.
            this.context.setCurrentStyle(this.context.getCurrentStyle()
                    .withColor(currentColor)
                    .withClickEvent(null)
                    .withHoverEvent(null)
            );
        } catch (Exception e) {
            this.renderBrokenLink(link, e);
        }
    }

    private void renderBrokenLink(Link link, Exception exception) {
        var blocksOpening = !this.context.getBook().allowOpenBooksWithInvalidLinks();
        BookErrorManager.get().error("Failed to parse markdown link '" + link.getDestination() + "'", exception, blocksOpening);
        Modonomicon.LOG.error("Failed to parse markdown link. allowOpenBooksWithInvalidLinks = {}, blocksOpening = {}. Original error:",
                this.context.getBook().allowOpenBooksWithInvalidLinks(), blocksOpening, exception);

        var currentColor = this.context.getCurrentStyle().getColor();
        var hoverComponent = this.resolveInvalidLinkHoverComponent(link).withStyle(ChatFormatting.RED);
        this.context.setCurrentStyle(this.context.getCurrentStyle()
                .withColor(ChatFormatting.RED)
                .withClickEvent(null)
                .withHoverEvent(new HoverEvent.ShowText(hoverComponent))
        );

        this.visitChildren(link);

        this.context.setCurrentStyle(this.context.getCurrentStyle()
                .withColor(currentColor)
                .withClickEvent(null)
                .withHoverEvent(null)
        );
    }

    /**
     * Builds the hover component for a broken link from the resolved message.
     * If the message is an existing translation key it is used as one, with the link
     * destination as the {@code %s} argument. Otherwise it is treated as literal text:
     * {@code %s} is replaced with the destination and {@code %%} with {@code %}, while
     * every other {@code %} sequence is left untouched, so e.g. {@code "100% broken: %s"}
     * shows as-is instead of triggering Minecraft's translatable format fallback.
     */
    private MutableComponent resolveInvalidLinkHoverComponent(Link link) {
        var message = this.resolveInvalidLinkMessage(link);
        if (Language.getInstance().has(message)) {
            return Component.translatable(message, link.getDestination());
        }
        return Component.literal(this.replaceInvalidLinkPlaceholders(message, link.getDestination()));
    }

    private String replaceInvalidLinkPlaceholders(String message, String destination) {
        var result = new StringBuilder(message.length());
        for (int i = 0; i < message.length(); i++) {
            var c = message.charAt(i);
            if (c == '%' && i + 1 < message.length()) {
                var next = message.charAt(i + 1);
                if (next == '%') {
                    result.append('%');
                    i++;
                    continue;
                }
                if (next == 's') {
                    result.append(destination);
                    i++;
                    continue;
                }
            }
            result.append(c);
        }
        return result.toString();
    }

    /**
     * Resolves the hover message for a broken link: the link's CommonMark title first,
     * then the book-wide invalid link message, then the default {@link Gui#HOVER_LINK_ERROR}.
     * Blank (or null) values count as unset.
     * This only affects the hover text; blocking behaviour, errors and logging are unchanged.
     */
    private String resolveInvalidLinkMessage(Link link) {
        var perLinkMessage = link.getTitle();
        if (perLinkMessage != null && !perLinkMessage.isBlank()) {
            return perLinkMessage;
        }
        var bookMessage = this.context.getBook().getInvalidLinkMessage();
        if (bookMessage != null && !bookMessage.isBlank()) {
            return bookMessage;
        }
        return Gui.HOVER_LINK_ERROR;
    }

    @Override
    public void visit(ListItem listItem) {
        //while hard newlines don't force a new component in a list, a new list item does.
        this.context.finalizeCurrentComponent();

        var listHolder = this.context.getListHolder();
        if (listHolder != null && listHolder instanceof OrderedListHolder orderedListHolder) {
            //List bullets/numbers will not be affected by current style
            //however, we do use the font!
            //the prefix is stored on the component instead of being appended, so it does not consume text width
            this.setListPrefix(Component.translatable(
                    orderedListHolder.getIndent() + orderedListHolder.getCounter() + orderedListHolder.getDelimiter() + " "));

            this.visitChildren(listItem);
            orderedListHolder.increaseCounter();
        } else if (listHolder != null && listHolder instanceof BulletListHolder bulletListHolder) {
            //List bullets/numbers will not be affected by current style
            //however, we do use the font!
            this.setListPrefix(Component.translatable(
                    bulletListHolder.getIndent() + bulletListHolder.getMarker() + " "));
            this.visitChildren(listItem);
        }
    }

    private void setListPrefix(MutableComponent prefix) {
        var styledPrefix = prefix.withStyle(Style.EMPTY).withStyle(s -> s.withFont(this.context.getCurrentStyle().getFont()));
        if (this.context.getCurrentComponent().getContents() instanceof ListItemContents listItemContents) {
            listItemContents.setPrefix(styledPrefix);
        } else {
            //fallback to the previous behaviour if the current component is not a list item
            this.context.getCurrentComponent().append(styledPrefix);
        }
    }

    @Override
    public void visit(OrderedList orderedList) {
        //create a new list holder with our (potential) current holder as parent
        this.context.setListHolder(new OrderedListHolder(this.context.getListHolder(), orderedList));

        //render the list
        this.visitChildren(orderedList);

        //Now, if we have a parent, set it as current to handle nested lists
        if (this.context.getListHolder().getParent() != null) {
            this.context.setListHolder(this.context.getListHolder().getParent());
        } else {
            this.context.setListHolder(null);
        }

        if (orderedList.getParent() instanceof ListItem item && item.getNext() instanceof ListItem) {
            //do nothing - we are in a nested list so the next item will finalize before handling children.
        } else {
            this.context.finalizeCurrentComponent();
        }
    }

    @Override
    public void visit(SoftLineBreak softLineBreak) {
        if (this.context.getRenderSoftLineBreaks()) {
            this.context.getCurrentComponent().append("\n");
        } else if (this.context.getReplaceSoftLineBreaksWithSpace()) {
            this.context.getCurrentComponent().append(Component.literal(" "));
        }
        this.visitChildren(softLineBreak);
    }

    @Override
    public void visit(StrongEmphasis strongEmphasis) {
        var emphasis = this.context.getCurrentStyle().isBold();
        this.context.setCurrentStyle(this.context.getCurrentStyle().withBold(true));
        this.visitChildren(strongEmphasis);
        this.context.setCurrentStyle(this.context.getCurrentStyle().withBold(emphasis));

    }

    @Override
    public void visit(Text text) {
        var style = this.context.getCurrentStyle();
        if (style.getColor() == null) {
            style = style.withColor(this.context.getDefaultTextColor());
        }
        this.context.getCurrentComponent().append(
                Component.translatable(text.getLiteral()).withStyle(style));
        this.visitChildren(text);
    }

    @Override
    protected void visitChildren(Node parent) {
        Node node = parent.getFirstChild();
        while (node != null) {
            Node next = node.getNext();
            this.context.render(node); //very important -> otherwise extensions will not render
            node = next;
        }
    }
}
