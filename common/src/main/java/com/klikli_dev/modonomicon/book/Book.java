/*
 * SPDX-FileCopyrightText: 2022 klikli-dev
 *
 * SPDX-License-Identifier: MIT
 */

package com.klikli_dev.modonomicon.book;

import com.google.gson.JsonObject;
import com.klikli_dev.modonomicon.api.ModonomiconConstants;
import com.klikli_dev.modonomicon.book.entries.BookEntry;
import com.klikli_dev.modonomicon.book.error.BookErrorInfo;
import com.klikli_dev.modonomicon.book.error.BookErrorManager;
import com.klikli_dev.modonomicon.client.gui.book.BookAddress;
import com.klikli_dev.modonomicon.client.gui.book.markdown.BookTextRenderer;
import com.klikli_dev.modonomicon.client.gui.book.theme.BookThemeData;
import com.klikli_dev.modonomicon.client.gui.book.theme.BookTheme;
import com.klikli_dev.modonomicon.registry.ThemeRegistry;
import com.klikli_dev.modonomicon.research.tooltip.ScholarshipTooltip;
import com.klikli_dev.modonomicon.util.BookGsonHelper;
import com.klikli_dev.modonomicon.util.Codecs;
import com.mojang.serialization.JsonOps;
import it.unimi.dsi.fastutil.objects.Object2ObjectMaps;
import it.unimi.dsi.fastutil.objects.Object2ObjectOpenHashMap;
import net.minecraft.core.HolderLookup;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.network.codec.ByteBufCodecs;
import net.minecraft.resources.Identifier;
import net.minecraft.util.GsonHelper;
import net.minecraft.world.item.ItemStackTemplate;
import net.minecraft.world.level.Level;
import org.jetbrains.annotations.Nullable;

import java.util.Optional;

import java.util.Comparator;
import java.util.List;
import java.util.Map;

public class Book {
    protected Identifier id;
    protected String name;
    protected BookTextHolder description;
    protected String tooltip;
    protected String creativeTab;


    protected Identifier model;
    protected Identifier turnPageSound;
    protected Map<Identifier, BookCategory> categories;
    protected Map<Identifier, BookEntry> entries;
    protected Map<Identifier, BookCommand> commands;


    protected boolean generateBookItem;
    @Nullable
    protected Identifier customBookItem;

    /**
     * Badge shown on associated-item tooltips for this book.
     * If null, the book's own item stack is used instead.
     */
    @Nullable
    protected ItemStackTemplate associatedItemBadge;

    protected Identifier font;
    protected BookThemeData themeData;
    protected transient BookTheme theme;

    /**
     * The display mode - node based (thaumonomicon style) or index based (lexica botania / patchouli style)
     * If the book is in index mode then all categories will also be shown in index mode. If the book is in node mode, then individual categories can be in index mode.
     * If in index mode, the themed double-page background is used instead of the node frame texture.
     */
    protected BookDisplayMode displayMode;

    /**
     * Governs how categories whose condition is not met are presented in the parent screens.
     * If null, the default applies: hidden for node mode books, shown as locked for index mode books.
     */
    @Nullable
    protected BookLockedCategoryDisplay lockedCategoryDisplay;

    /**
     * Where the requirements of entries with a research are shown, unless the entry overrides it.
     */
    protected ScholarshipDisplay defaultScholarshipDisplay = ScholarshipDisplay.FIRST_PAGE;

    /**
     * The layout of the requirement tooltips of this book, unless a research display overrides it.
     * If null, the built-in layout applies.
     */
    @Nullable
    protected ScholarshipTooltip defaultScholarshipTooltip;

    protected Identifier leafletEntry;

    protected PageDisplayMode pageDisplayMode = PageDisplayMode.DOUBLE_PAGE;

    /**
     * If true, text that overflows a page is scaled down to fit by default.
     * Can be overridden per page. Splitting takes precedence when enabled.
     */
    protected boolean defaultAutoScale = true;

    /**
     * If true, overflowing text is split into continuation fragments by default.
     * Can be overridden per page.
     */
    protected boolean defaultAllowPageSplit = false;

    /**
     * If true, invalid links do not show an error screen when opening the book.
     * Instead, the book and pages will open, but the link will not work.
     */
    protected boolean allowOpenBooksWithInvalidLinks;

    /**
     * The hover message shown for invalid links when {@link #allowOpenBooksWithInvalidLinks} is enabled,
     * as a translation key (optionally with a {@code %s} placeholder for the link destination) or literal text.
     * Literal text supports {@code %s} for the destination and {@code %%} for a percent sign;
     * other {@code %} sequences are shown as-is.
     * Empty (or blank) means the default {@code Gui.HOVER_LINK_ERROR} message is used.
     * A per-link CommonMark title, if present, takes precedence over this message.
     * This does not make links non-blocking: it is only visible when {@link #allowOpenBooksWithInvalidLinks} is enabled.
     */
    protected String invalidLinkMessage;

    /**
     * If true, a "Recently Unlocked" button is shown that lists entries sorted by unlock timestamp.
     * Useful for books with many conditional entries. Defaults to true.
     */
    protected boolean showRecentlyUnlocked;

    /**
     * A map of macros. This is filled automatically based on DynamicTextMacroRegistry registrations, not loaded from JSON.
     */
    protected final Map<String, String> textMacros = Object2ObjectMaps.synchronize(new Object2ObjectOpenHashMap<>());

    /**
     * Set if build() failed. Books that failed to build must not be opened or used for markdown prerendering.
     */
    @Nullable
    protected BookErrorInfo buildError;

    public Book(Identifier id, String name, BookTextHolder description, String tooltip, Identifier model, BookDisplayMode displayMode, boolean generateBookItem,
                @Nullable Identifier customBookItem, String creativeTab, Identifier font, Identifier turnPageSound, Identifier leafletEntry,
                PageDisplayMode pageDisplayMode, boolean allowOpenBooksWithInvalidLinks, String invalidLinkMessage, boolean showRecentlyUnlocked,
                boolean defaultAutoScale, boolean defaultAllowPageSplit,
                BookThemeData themeData, @Nullable ItemStackTemplate associatedItemBadge,
                @Nullable BookLockedCategoryDisplay lockedCategoryDisplay, ScholarshipDisplay defaultScholarshipDisplay,
                @Nullable ScholarshipTooltip defaultScholarshipTooltip) {
        this.id = id;
        this.name = name;
        this.description = description;
        this.tooltip = tooltip;
        this.model = model;
        this.displayMode = displayMode;
        this.generateBookItem = generateBookItem;
        this.customBookItem = customBookItem;
        this.creativeTab = creativeTab;
        this.font = font;
        this.turnPageSound = turnPageSound;
        this.categories = Object2ObjectMaps.synchronize(new Object2ObjectOpenHashMap<>());
        this.entries = Object2ObjectMaps.synchronize(new Object2ObjectOpenHashMap<>());
        this.commands = Object2ObjectMaps.synchronize(new Object2ObjectOpenHashMap<>());

        this.leafletEntry = leafletEntry;

        this.pageDisplayMode = pageDisplayMode;

        this.allowOpenBooksWithInvalidLinks = allowOpenBooksWithInvalidLinks;
        this.invalidLinkMessage = invalidLinkMessage;

        this.showRecentlyUnlocked = showRecentlyUnlocked;

        this.defaultAutoScale = defaultAutoScale;
        this.defaultAllowPageSplit = defaultAllowPageSplit;
        this.themeData = themeData;
        this.associatedItemBadge = associatedItemBadge;
        this.lockedCategoryDisplay = lockedCategoryDisplay;
        this.defaultScholarshipDisplay = defaultScholarshipDisplay;
        this.defaultScholarshipTooltip = defaultScholarshipTooltip;
    }

    public static Book fromJson(Identifier id, JsonObject json, HolderLookup.Provider provider) {
        return fromJson(id, json, BookThemeData.defaults(), provider);
    }

    public static Book fromJson(Identifier id, JsonObject json, BookThemeData themeData, HolderLookup.Provider provider) {
        var name = GsonHelper.getAsString(json, "name");
        var description = BookGsonHelper.getAsBookTextHolder(json, "description", BookTextHolder.EMPTY, provider);
        var tooltip = GsonHelper.getAsString(json, "tooltip", "");
        var model = Identifier.parse(GsonHelper.getAsString(json, "model", ModonomiconConstants.Data.Book.DEFAULT_MODEL));
        var generateBookItem = GsonHelper.getAsBoolean(json, "generate_book_item", true);
        var displayMode = BookDisplayMode.byName(GsonHelper.getAsString(json, "display_mode", BookDisplayMode.NODE.getSerializedName()));
        var customBookItem = json.has("custom_book_item") ?
                Identifier.parse(GsonHelper.getAsString(json, "custom_book_item")) :
                null;
        var creativeTab = GsonHelper.getAsString(json, "creative_tab", "misc");

        var font = Identifier.parse(GsonHelper.getAsString(json, "font", ModonomiconConstants.Data.Book.DEFAULT_FONT));

        var turnPageSound = Identifier.parse(GsonHelper.getAsString(json, "turn_page_sound", ModonomiconConstants.Data.Book.DEFAULT_PAGE_TURN_SOUND));
        Identifier leafletEntry = null;
        if (json.has("leaflet_entry")) {
            leafletEntry = Codecs.parseStrictIdentifier(GsonHelper.getAsString(json, "leaflet_entry"));
        }

        var pageDisplayMode = PageDisplayMode.byName(GsonHelper.getAsString(json, "page_display_mode", PageDisplayMode.DOUBLE_PAGE.getSerializedName()));

        var allowOpenBooksWithInvalidLinks = GsonHelper.getAsBoolean(json, "allow_open_book_with_invalid_links", false);

        var invalidLinkMessage = GsonHelper.getAsString(json, "invalid_link_message", "");

        var showRecentlyUnlocked = GsonHelper.getAsBoolean(json, "show_recently_unlocked", true);

        var defaultAutoScale = GsonHelper.getAsBoolean(json, "default_auto_scale", true);
        var defaultAllowPageSplit = GsonHelper.getAsBoolean(json, "default_allow_page_split", false);

        BookLockedCategoryDisplay lockedCategoryDisplay = null;
        if (json.has("locked_category_display")) {
            lockedCategoryDisplay = BookLockedCategoryDisplay.byName(GsonHelper.getAsString(json, "locked_category_display"));
        }

        ScholarshipDisplay defaultScholarshipDisplay = ScholarshipDisplay.FIRST_PAGE;
        if (json.has("default_scholarship_display")) {
            defaultScholarshipDisplay = ScholarshipDisplay.byName(GsonHelper.getAsString(json, "default_scholarship_display"));
        }

        ScholarshipTooltip defaultScholarshipTooltip = null;
        if (json.has("default_scholarship_tooltip")) {
            defaultScholarshipTooltip = ScholarshipTooltip.CODEC.parse(JsonOps.INSTANCE, json.get("default_scholarship_tooltip"))
                    .getOrThrow(error -> new IllegalArgumentException("Failed to decode default_scholarship_tooltip for book " + id + ": " + error));
        }

        ItemStackTemplate associatedItemBadge = null;
        if (json.has("associated_item_badge")) {
            associatedItemBadge = ItemStackTemplate.CODEC.parse(provider.createSerializationContext(JsonOps.INSTANCE), json.get("associated_item_badge"))
                    .getOrThrow(error -> new IllegalArgumentException("Failed to decode associated_item_badge for book " + id + ": " + error));
        }

        return new Book(id, name, description, tooltip, model, displayMode, generateBookItem, customBookItem, creativeTab, font,
                turnPageSound, leafletEntry, pageDisplayMode, allowOpenBooksWithInvalidLinks, invalidLinkMessage, showRecentlyUnlocked, defaultAutoScale, defaultAllowPageSplit, themeData, associatedItemBadge, lockedCategoryDisplay, defaultScholarshipDisplay, defaultScholarshipTooltip);
    }


    public static Book fromNetwork(Identifier id, RegistryFriendlyByteBuf buffer) {
        var name = buffer.readUtf();
        var description = BookTextHolder.fromNetwork(buffer);
        var tooltip = buffer.readUtf();
        var model = buffer.readIdentifier();
        var displayMode = BookDisplayMode.byId(buffer.readByte());
        var themeData = BookThemeData.fromNetwork(buffer);

        var generateBookItem = buffer.readBoolean();
        var customBookItem = buffer.readNullable(FriendlyByteBuf::readIdentifier);
        var creativeTab = buffer.readUtf();

        var font = buffer.readIdentifier();

        var turnPageSound = buffer.readIdentifier();
        var leafletEntry = buffer.readNullable(FriendlyByteBuf::readIdentifier);

        var pageDisplayMode = PageDisplayMode.byId(buffer.readByte());

        var allowOpenBooksWithInvalidLinks = buffer.readBoolean();

        var invalidLinkMessage = buffer.readUtf();

        var showRecentlyUnlocked = buffer.readBoolean();

        var defaultAutoScale = buffer.readBoolean();
        var defaultAllowPageSplit = buffer.readBoolean();

        var textMacros = readStringMap(buffer);
        var associatedItemBadge = ByteBufCodecs.optional(ItemStackTemplate.STREAM_CODEC).decode(buffer).orElse(null);
        var hasLockedCategoryDisplay = buffer.readBoolean();
        var lockedCategoryDisplay = hasLockedCategoryDisplay ? BookLockedCategoryDisplay.byId(buffer.readByte()) : null;
        var defaultScholarshipDisplay = buffer.readEnum(ScholarshipDisplay.class);
        var defaultScholarshipTooltip = ByteBufCodecs.optional(ScholarshipTooltip.STREAM_CODEC).decode(buffer).orElse(null);
        var book = new Book(id, name, description, tooltip, model, displayMode, generateBookItem, customBookItem, creativeTab, font,
                turnPageSound, leafletEntry, pageDisplayMode, allowOpenBooksWithInvalidLinks, invalidLinkMessage, showRecentlyUnlocked, defaultAutoScale, defaultAllowPageSplit, themeData, associatedItemBadge, lockedCategoryDisplay, defaultScholarshipDisplay, defaultScholarshipTooltip);

        book.textMacros().putAll(textMacros);

        return book;
    }

    /**
     * Marks this book as failed to build. Sticky until the next build() call; books are recreated on reload.
     */
    public void markBuildFailed(BookErrorInfo error) {
        this.buildError = error;
    }

    public boolean hasBuildFailed() {
        return this.buildError != null;
    }

    @Nullable
    public BookErrorInfo getBuildError() {
        return this.buildError;
    }

    /**
     * call after loading the book jsons to finalize.
     */
    public void build(Level level) {
        this.buildError = null;

        //first "backlink" all our entries directly into the book
        for (var category : this.categories.values()) {
            for (var entry : category.getEntries().values()) {
                this.addEntry(entry);
            }
        }

        //then build categories, which will in turn build entries (which need the above backlinks to resolve parents)
        for (var category : this.categories.values()) {
            BookErrorManager.get().getContextHelper().categoryId = category.getId();
            category.build(level, this);
            BookErrorManager.get().getContextHelper().categoryId = null;
        }

        for (var command : this.commands.values()) {
            command.build(this);
        }
    }

    /**
     * Called after build() (after loading the book jsons) to render markdown and store any errors
     */
    public void prerenderMarkdown(BookTextRenderer textRenderer) {
        if (!this.description.hasComponent()) {
            this.description = new RenderedBookTextHolder(this.description, textRenderer.render(this.description.getString()));
        }

        for (var category : this.categories.values()) {
            BookErrorManager.get().getContextHelper().categoryId = category.getId();
            category.prerenderMarkdown(textRenderer);
            BookErrorManager.get().getContextHelper().categoryId = null;
        }
    }

    public void addMacro(String key, String value) {
        this.textMacros.put(key, value);
    }

    public void toNetwork(RegistryFriendlyByteBuf buffer) {
        buffer.writeUtf(this.name);
        this.description.toNetwork(buffer);
        buffer.writeUtf(this.tooltip);
        buffer.writeIdentifier(this.model);
        buffer.writeByte(this.displayMode.ordinal());
        this.themeData.toNetwork(buffer);

        buffer.writeBoolean(this.generateBookItem);

        buffer.writeNullable(this.customBookItem, FriendlyByteBuf::writeIdentifier);

        buffer.writeUtf(this.creativeTab);

        buffer.writeIdentifier(this.font);

        buffer.writeIdentifier(this.turnPageSound);
        buffer.writeNullable(this.leafletEntry, FriendlyByteBuf::writeIdentifier);

        buffer.writeByte(this.pageDisplayMode.ordinal());

        buffer.writeBoolean(this.allowOpenBooksWithInvalidLinks);
        buffer.writeUtf(this.invalidLinkMessage == null ? "" : this.invalidLinkMessage);
        buffer.writeBoolean(this.showRecentlyUnlocked);
        buffer.writeBoolean(this.defaultAutoScale);
        buffer.writeBoolean(this.defaultAllowPageSplit);
        writeStringMap(buffer, this.textMacros);
        ByteBufCodecs.optional(ItemStackTemplate.STREAM_CODEC).encode(buffer, Optional.ofNullable(this.associatedItemBadge));
        buffer.writeBoolean(this.lockedCategoryDisplay != null);
        if (this.lockedCategoryDisplay != null) {
            buffer.writeByte(this.lockedCategoryDisplay.ordinal());
        }
        buffer.writeEnum(this.defaultScholarshipDisplay);
        ByteBufCodecs.optional(ScholarshipTooltip.STREAM_CODEC).encode(buffer, Optional.ofNullable(this.defaultScholarshipTooltip));
    }

    //FriendlyByteBuf#readMap/writeMap were removed in 26.3, so we replicate the previous wire format here
    private static Map<String, String> readStringMap(RegistryFriendlyByteBuf buffer) {
        int size = buffer.readVarInt();
        Map<String, String> map = new java.util.HashMap<>(size);
        for (int i = 0; i < size; i++) {
            map.put(buffer.readUtf(), buffer.readUtf());
        }
        return map;
    }

    //FriendlyByteBuf#readMap/writeMap were removed in 26.3, so we replicate the previous wire format here
    private static void writeStringMap(RegistryFriendlyByteBuf buffer, Map<String, String> map) {
        buffer.writeVarInt(map.size());
        for (var entry : map.entrySet()) {
            buffer.writeUtf(entry.getKey());
            buffer.writeUtf(entry.getValue());
        }
    }

    public Identifier getTurnPageSound() {
        return this.turnPageSound;
    }    public Identifier getId() {
        return this.id;
    }

    public Map<String, String> textMacros() {
        return this.textMacros;
    }

    public void addCategory(BookCategory category) {
        this.categories.putIfAbsent(category.id, category);
    }

    public BookCategory getCategory(Identifier id) {
        return this.categories.get(id);
    }

    public Map<Identifier, BookCategory> getCategories() {
        return this.categories;
    }

    public List<BookCategory> getCategoriesSorted() {
        return this.categories.values().stream().sorted(Comparator.comparingInt(BookCategory::getSortNumber)).toList();
    }

    public void addEntry(BookEntry entry) {
        this.entries.putIfAbsent(entry.getId(), entry);
    }

    public BookEntry getEntry(Identifier id) {
        return this.entries.get(id);
    }

    public Map<Identifier, BookEntry> getEntries() {
        return this.entries;
    }

    public void addCommand(BookCommand command) {
        this.commands.putIfAbsent(command.id, command);
    }

    public Map<Identifier, BookCommand> getCommands() {
        return this.commands;
    }

    public BookCommand getCommand(Identifier id) {
        return this.commands.get(id);
    }

    public String getName() {
        return this.name;
    }

    public BookTextHolder getDescription() {
        return this.description;
    }

    public String getTooltip() {
        return this.tooltip;
    }

    public String getCreativeTab() {
        return this.creativeTab;
    }

    public Identifier getFont() {
        return this.font;
    }

    @Nullable
    public Identifier getCustomBookItem() {
        return this.customBookItem;
    }

    /**
     * Badge item shown on associated-item tooltips for this book, or null to
     * default to the book's own item stack.
     */
    @Nullable
    public ItemStackTemplate getAssociatedItemBadge() {
        return this.associatedItemBadge;
    }

    public Identifier getModel() {
        return this.model;
    }

    public BookDisplayMode getDisplayMode() {
        if (this.isLeaflet()) {
            return BookDisplayMode.INDEX;
        }
        return this.displayMode;
    }

    public boolean generateBookItem() {
        return this.generateBookItem;
    }

    public Identifier getLeafletEntry() {
        return this.leafletEntry;
    }

    public boolean isLeaflet() {
        return this.leafletEntry != null;
    }

    public BookAddress getLeafletAddress() {
        var leafletEntry = this.getEntry(this.leafletEntry);
        return BookAddress.ignoreSaved(leafletEntry);
    }

    public PageDisplayMode getPageDisplayMode() {
        return this.pageDisplayMode;
    }

    public BookThemeData themeData() {
        return this.themeData;
    }

    public BookTheme theme() {
        if (this.theme == null) {
            this.theme = ThemeRegistry.createTheme(this.themeData);
        }
        return this.theme;
    }

    public boolean allowOpenBooksWithInvalidLinks() {
        return this.allowOpenBooksWithInvalidLinks;
    }

    /**
     * The book-wide hover message for invalid links, or an empty/blank string to use the default.
     * Only visible when {@link #allowOpenBooksWithInvalidLinks()} is enabled.
     */
    public String getInvalidLinkMessage() {
        return this.invalidLinkMessage;
    }

    public boolean showRecentlyUnlocked() {
        return this.showRecentlyUnlocked;
    }

    /**
     * The configured locked category display, or null to use the default
     * (hidden for node mode books, shown as locked for index mode books).
     */
    @Nullable
    public BookLockedCategoryDisplay getLockedCategoryDisplay() {
        return this.lockedCategoryDisplay;
    }

    public ScholarshipDisplay getDefaultScholarshipDisplay() {
        return this.defaultScholarshipDisplay;
    }

    /**
     * The layout of the requirement tooltips of this book, or null for the built-in layout.
     */
    @Nullable
    public ScholarshipTooltip getDefaultScholarshipTooltip() {
        return this.defaultScholarshipTooltip;
    }

    /**
     * The effective locked category display, resolving the default based on the display mode.
     */
    public BookLockedCategoryDisplay getEffectiveLockedCategoryDisplay() {
        if (this.lockedCategoryDisplay != null) {
            return this.lockedCategoryDisplay;
        }
        return this.getDisplayMode() == BookDisplayMode.INDEX
                ? BookLockedCategoryDisplay.SHOW_AS_LOCKED
                : BookLockedCategoryDisplay.HIDDEN;
    }

    public boolean defaultAutoScale() {
        return this.defaultAutoScale;
    }

    public boolean defaultAllowPageSplit() {
        return this.defaultAllowPageSplit;
    }
}
