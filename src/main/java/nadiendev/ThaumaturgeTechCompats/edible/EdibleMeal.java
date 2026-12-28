package nadiendev.ThaumaturgeTechCompats.edible;

import net.minecraft.core.Holder;
import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Set;

/**
 * What an edible copy gives, decided by the material of the original item (read from the words of its id):
 * drumsticks, saturation points and effects. The same item always feeds the same, on client and server.
 */
public record EdibleMeal(int nutrition, float saturation, List<MobEffectInstance> effects) {

    public static EdibleMeal of(String originalId) {
        Set<String> words = Set.of(Arrays.stream(originalId.substring(originalId.indexOf(':') + 1).split("[_/]"))
                .distinct().toArray(String[]::new));
        for (Material material : Material.values()) {
            if (material.words.stream().anyMatch(words::contains)) {
                return material.meal();
            }
        }
        return unknown(originalId);
    }

    /** Adds the effects of the item class; when both give the same effect, the stronger one stays. */
    public EdibleMeal with(List<MobEffectInstance> more) {
        List<MobEffectInstance> merged = new ArrayList<>(effects);
        for (MobEffectInstance extra : more) {
            int same = -1;
            for (int i = 0; i < merged.size(); i++) {
                if (merged.get(i).getEffect().equals(extra.getEffect())) {
                    same = i;
                }
            }
            if (same < 0) {
                merged.add(extra);
            } else if (extra.getAmplifier() > merged.get(same).getAmplifier()) {
                merged.set(same, extra);
            }
        }
        return new EdibleMeal(nutrition, saturation, merged);
    }

    /** No known material: a small meal with one effect picked from the id. */
    private static EdibleMeal unknown(String originalId) {
        List<Holder<MobEffect>> pool = List.of(MobEffects.MOVEMENT_SPEED, MobEffects.DIG_SPEED, MobEffects.JUMP,
                MobEffects.LUCK, MobEffects.NIGHT_VISION, MobEffects.WATER_BREATHING, MobEffects.SLOW_FALLING);
        // spread the bits: ids that differ in one letter must not get neighbouring meals
        long hash = originalId.hashCode() * 0x9E3779B97F4A7C15L;
        hash ^= hash >>> 32;
        int drumsticks = 1 + (int) Math.floorMod(hash, 2L);
        Holder<MobEffect> effect = pool.get((int) Math.floorMod(hash >>> 8, (long) pool.size()));
        return new EdibleMeal(drumsticks * 2, drumsticks * 1.5F, List.of(instance(effect, 1, 15)));
    }

    private static MobEffectInstance instance(Holder<MobEffect> effect, int level, int seconds) {
        return new MobEffectInstance(effect, seconds * 20, level - 1);
    }

    private record Gives(Holder<MobEffect> effect, int level, int seconds) {
    }

    /** Checked from top to bottom, so the rarer material of a mixed name wins (netherite before iron). */
    private enum Material {
        INFINITY("infinity cosmic", 10, 20F,
                gives(MobEffects.HEALTH_BOOST, 3, 120), gives(MobEffects.REGENERATION, 2, 60)),
        NEUTRONIUM("neutronium neutron matrix", 8, 16F,
                gives(MobEffects.DAMAGE_RESISTANCE, 2, 90), gives(MobEffects.HEALTH_BOOST, 2, 90)),
        NETHERITE("netherite", 6, 14F,
                gives(MobEffects.DAMAGE_BOOST, 2, 60), gives(MobEffects.FIRE_RESISTANCE, 1, 60)),
        VOID("void", 5, 12F, gives(MobEffects.DAMAGE_BOOST, 2, 45)),
        TERRASTEEL("terrasteel gaia", 5, 12F, gives(MobEffects.REGENERATION, 2, 30)),
        DIAMOND("diamond", 4, 10F, gives(MobEffects.DAMAGE_RESISTANCE, 2, 45)),
        EMERALD("emerald", 4, 9F, gives(MobEffects.LUCK, 2, 45)),
        ELEMENTAL("elemental elementium", 4, 9F, gives(MobEffects.MOVEMENT_SPEED, 2, 45)),
        THAUMIUM("thaumium", 4, 8F, gives(MobEffects.REGENERATION, 1, 30)),
        MANASTEEL("manasteel mana", 4, 8F, gives(MobEffects.REGENERATION, 1, 25)),
        SILVERWOOD("silverwood", 3, 6F, gives(MobEffects.REGENERATION, 1, 20)),
        BRASS("brass", 3, 6F, gives(MobEffects.DIG_SPEED, 2, 30)),
        GOLD("gold golden", 3, 10F, gives(MobEffects.ABSORPTION, 2, 30)),
        OBSIDIAN("obsidian", 3, 6F, gives(MobEffects.DAMAGE_RESISTANCE, 1, 60)),
        STEEL("steel", 3, 7F, gives(MobEffects.DAMAGE_RESISTANCE, 1, 45)),
        IRON("iron", 3, 5F, gives(MobEffects.DAMAGE_RESISTANCE, 1, 30)),
        METAL("osmium tin lead zinc silver nickel uranium cobalt aluminum alloy ingot nugget", 2, 4F,
                gives(MobEffects.DAMAGE_RESISTANCE, 1, 20)),
        COPPER("copper bronze", 2, 3F, gives(MobEffects.DIG_SPEED, 1, 20)),
        AMETHYST("amethyst amber", 2, 3F, gives(MobEffects.NIGHT_VISION, 1, 30)),
        GLOW("glowstone glow lantern torch lamp", 2, 3F, gives(MobEffects.NIGHT_VISION, 1, 45)),
        LAPIS("lapis", 2, 3F, gives(MobEffects.LUCK, 1, 30)),
        REDSTONE("redstone", 2, 2F, gives(MobEffects.MOVEMENT_SPEED, 1, 30)),
        QUARTZ("quartz", 2, 3F, gives(MobEffects.DAMAGE_BOOST, 1, 20)),
        QUICKSILVER("quicksilver", 2, 3F, gives(MobEffects.MOVEMENT_SPEED, 2, 20)),
        COAL("coal charcoal", 2, 2F, gives(MobEffects.FIRE_RESISTANCE, 1, 15)),
        NETHER("nether blaze magma netherrack soul basalt blackstone", 2, 4F,
                gives(MobEffects.FIRE_RESISTANCE, 1, 30)),
        ENDER("ender end purpur chorus shulker elytra", 3, 5F, gives(MobEffects.SLOW_FALLING, 1, 30)),
        WATER("prismarine sea coral kelp sponge nautilus turtle", 2, 3F, gives(MobEffects.WATER_BREATHING, 1, 45)),
        SOFT("wool carpet bed banner string leather feather phantom", 1, 1F, gives(MobEffects.SLOW_FALLING, 1, 10)),
        SLIME("slime honey", 2, 2F, gives(MobEffects.JUMP, 2, 30)),
        GLASS("glass pane ice snow", 1, 1F, gives(MobEffects.WATER_BREATHING, 1, 15)),
        STONE("stone cobblestone deepslate andesite diorite granite tuff brick bricks sandstone terracotta concrete",
                1, 2F, gives(MobEffects.DAMAGE_RESISTANCE, 1, 10)),
        EARTH("dirt grass mud sand gravel clay", 1, 1F, gives(MobEffects.DIG_SPEED, 1, 10)),
        STORAGE("chest", 3, 6F, gives(MobEffects.LUCK, 1, 30)),
        PLANT("sapling leaves flower seeds vine moss azalea tulip mushroom", 1, 2F,
                gives(MobEffects.REGENERATION, 1, 5)),
        WOOD("wood wooden log planks oak spruce birch jungle acacia mangrove cherry bamboo crimson warped "
                + "livingwood greatwood", 1, 1F, gives(MobEffects.JUMP, 1, 10));

        private final Set<String> words;
        private final int drumsticks;
        private final float saturation;
        private final List<Gives> gives;

        Material(String words, int drumsticks, float saturation, Gives... gives) {
            this.words = Set.of(words.split(" "));
            this.drumsticks = drumsticks;
            this.saturation = saturation;
            this.gives = List.of(gives);
        }

        private EdibleMeal meal() {
            return new EdibleMeal(drumsticks * 2, saturation,
                    gives.stream().map(g -> instance(g.effect(), g.level(), g.seconds())).toList());
        }

        private static Gives gives(Holder<MobEffect> effect, int level, int seconds) {
            return new Gives(effect, level, seconds);
        }
    }
}
