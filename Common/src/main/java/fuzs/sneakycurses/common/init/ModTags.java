package fuzs.sneakycurses.common.init;

import fuzs.sneakycurses.common.SneakyCurses;
import net.minecraft.core.registries.Registries;
import net.minecraft.tags.TagKey;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.enchantment.Enchantment;

public class ModTags {
    public static class Items {
        public static final TagKey<Item> REVEALS_CURSES = register("reveals_curses");

        private static TagKey<Item> register(String name) {
            return TagKey.create(Registries.ITEM, SneakyCurses.id(name));
        }
    }

    public static class Enchantments {
        public static final TagKey<Enchantment> OBFUSCATED_CURSE = register("obfuscated_curse");

        private static TagKey<Enchantment> register(String name) {
            return TagKey.create(Registries.ENCHANTMENT, SneakyCurses.id(name));
        }
    }
}
