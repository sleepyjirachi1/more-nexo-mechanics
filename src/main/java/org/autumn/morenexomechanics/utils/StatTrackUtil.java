package org.autumn.morenexomechanics.utils;

import org.autumn.morenexomechanics.mechanics.StatTrack;

import org.bukkit.NamespacedKey;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.meta.ItemMeta;
import org.bukkit.persistence.PersistentDataContainer;
import org.bukkit.persistence.PersistentDataType;

import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.minimessage.MiniMessage;
import net.kyori.adventure.text.minimessage.tag.resolver.Placeholder;
import net.kyori.adventure.text.format.TextDecoration;

import java.util.List;

public final class StatTrackUtil {

    private static final String NAMESPACE = "morenexo";

    private static NamespacedKey key(String statName) {
        return NamespacedKey.fromString(NAMESPACE + ":" + statName);
    }

    public static boolean has(ItemStack item, String statName) {
        ItemMeta meta = item.getItemMeta();
        if (meta == null) return false;

        PersistentDataContainer pdc = meta.getPersistentDataContainer();
        return pdc.has(key(statName), PersistentDataType.LONG);
    }

    public static long get(ItemStack item, String statName) {
        ItemMeta meta = item.getItemMeta();
        if (meta == null) return 0L;

        PersistentDataContainer pdc = meta.getPersistentDataContainer();
        Long value = pdc.get(key(statName), PersistentDataType.LONG);
        return value != null ? value : 0L;
    }

    public static void set(ItemStack item, String statName, long value) {
        ItemMeta meta = item.getItemMeta();
        if (meta == null) return;

        PersistentDataContainer pdc = meta.getPersistentDataContainer();
        pdc.set(key(statName), PersistentDataType.LONG, value);

        item.setItemMeta(meta);
    }

    public static long increment(ItemStack item, String statName) {
        long incremented = get(item, statName) + 1L;

        set(item, statName, incremented);
        return incremented;
    }

    public static void setLore(ItemMeta meta, StatTrack mechanic, String statName, long value) {
        StatTrack.StatInfo info = mechanic.getStat(statName);
        if (info == null) return;

        List<Component> lore = meta.lore();
        if (lore == null) return;

        int line = info.line();
        if (line < 0 || line >= lore.size()) return;

        Component newLine = MiniMessage.miniMessage()
                .deserialize(
                        info.format(),
                        Placeholder.unparsed("value", String.valueOf(value))
                )
                .decoration(TextDecoration.ITALIC, false);

        lore.set(line, newLine);
        meta.lore(lore);
    }

}
