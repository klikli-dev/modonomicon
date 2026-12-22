/*
 * SPDX-FileCopyrightText: 2026 klikli-dev
 *
 * SPDX-License-Identifier: MIT
 */

package com.klikli_dev.modonomicon.gametest;

import com.klikli_dev.modonomicon.util.MarkdownUtils;
import net.minecraft.gametest.framework.GameTestHelper;
import org.commonmark.node.Link;
import org.commonmark.parser.Parser;

import java.util.List;

public class MarkdownGameTests {

    /**
     * Link titles written by datagen are parsed back unchanged, including characters with a meaning in CommonMark.
     */
    public static void linkTitleSurvivesParserRoundTrip(GameTestHelper helper) {
        var destination = "entry://modonomicon:demo/category/entry";
        var titles = List.of(
                "Requires the Foo feature: %s",
                "Requires \"Foo\"",
                "Path C:\\foo\\",
                "Requires &lt;feature&gt;",
                "Foo & Bar &amp; &#35; &quot;",
                "Mixed \\&lt; \\\" & \"&gt;\""
        );
        var parser = Parser.builder().build();
        for (var title : titles) {
            var markdown = MarkdownUtils.withLinkTitle("[text](" + destination + ")", title);
            var node = parser.parse(markdown).getFirstChild().getFirstChild();
            helper.assertTrue(node instanceof Link, "Not parsed as a link: " + markdown);
            var link = (Link) node;
            helper.assertTrue(destination.equals(link.getDestination()), "Destination changed to " + link.getDestination());
            helper.assertTrue(title.equals(link.getTitle()), "Title changed from " + title + " to " + link.getTitle());
        }
        helper.succeed();
    }
}
