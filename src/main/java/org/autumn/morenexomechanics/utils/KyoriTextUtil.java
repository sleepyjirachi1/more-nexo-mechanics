package org.autumn.morenexomechanics.utils;

import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.format.NamedTextColor;
import net.kyori.adventure.text.format.TextDecoration;

import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/**
 * A lightweight helper for kyori adventure text.
 */
public final class KyoriTextUtil {

    /**
     * Creates a valid text component from a string
     *
     * @param text the string to convert to kyori adventure text
     * @return net.kyori.adventure.text.Component
     */
    public static Component text(@NotNull String text) {
        return Component.text(text).decoration(TextDecoration.ITALIC, false);
    }

    /**
     * Creates a valid text component from a string and text color
     *
     * @param text  the string to convert to kyori adventure text
     * @param color the color to apply
     *
     * @return net.kyori.adventure.text.Component
     */
    public static Component text(@NotNull String text, @NotNull NamedTextColor color) {
        return Component.text(text, color).decoration(TextDecoration.ITALIC, false);
    }

    /**
     * Creates a valid text component from a string, color and optional decoration specifiers
     *
     * @param text        the string to convert to kyori adventure text
     * @param color       the color of the text
     * @param decorations the decorations to apply, if any
     *
     * @return net.kyori.adventure.text.Component
     */
    public static Component text(@NotNull String text,
                                 @NotNull NamedTextColor color,
                                 @Nullable TextDecoration... decorations) {
        Component component = Component.text(text, color).decoration(TextDecoration.ITALIC, false);

        // Apply decorations if any were specified
        if  (decorations != null) {
            for (TextDecoration decoration : decorations) {
                if (decoration == null) continue;
                component = component.decoration(decoration, true);
            }
        }

        return component;
    }

}
