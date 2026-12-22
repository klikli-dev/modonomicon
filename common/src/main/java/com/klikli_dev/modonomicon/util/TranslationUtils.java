/*
 * SPDX-FileCopyrightText: 2026 klikli-dev
 *
 * SPDX-License-Identifier: MIT
 */

package com.klikli_dev.modonomicon.util;

import net.minecraft.locale.Language;

/**
 * Translation helpers for raw book text.
 */
public final class TranslationUtils {

    private TranslationUtils() {
    }

    /**
     * Resolves a translation key to its raw text without running {@code String.format} on it.
     * <p>
     * Unlike {@code I18n.get}, this never fails on {@code %} sequences: only the zero-argument
     * format sequences that {@code String.format} would have expanded anyway are expanded
     * ({@code %%} becomes {@code %} and {@code %n} becomes a newline). Every other {@code %}
     * sequence — including {@code %s} inside link titles of markdown page text — is left
     * untouched, so markdown text containing {@code %} no longer renders as
     * {@code "Format error: ..."}.
     *
     * @param key the translation key, or literal text if no translation exists
     */
    public static String resolveRaw(String key) {
        if (key == null) {
            return "";
        }
        var raw = Language.getInstance().getOrDefault(key);
        var result = new StringBuilder(raw.length());
        for (int i = 0; i < raw.length(); i++) {
            var c = raw.charAt(i);
            if (c == '%' && i + 1 < raw.length()) {
                var next = raw.charAt(i + 1);
                if (next == '%') {
                    result.append('%');
                    i++;
                    continue;
                }
                if (next == 'n') {
                    result.append('\n');
                    i++;
                    continue;
                }
            }
            result.append(c);
        }
        return result.toString();
    }
}
