/*
 * SPDX-FileCopyrightText: 2026 klikli-dev
 *
 * SPDX-License-Identifier: MIT
 */

package com.klikli_dev.modonomicon.util;

/**
 * Helpers for writing CommonMark text.
 */
public final class MarkdownUtils {

    private MarkdownUtils() {
    }

    /**
     * Appends a title to a CommonMark link of the form {@code [text](destination)}.
     * Backslashes, double quotes and ampersands (which start character references such as {@code &lt;})
     * are escaped, so parsing the link returns the title unchanged.
     */
    public static String withLinkTitle(String link, String title) {
        var escaped = title.replace("\\", "\\\\").replace("\"", "\\\"").replace("&", "\\&");
        return link.substring(0, link.length() - 1) + " \"" + escaped + "\")";
    }
}
