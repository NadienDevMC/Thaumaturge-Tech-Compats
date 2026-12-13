package nadiendev.ThaumaturgeTechCompats.edible;

import net.neoforged.neoforge.common.data.LanguageProvider;

public final class EdibleTranslations {
    private EdibleTranslations() {
    }

    public static void english(LanguageProvider lang) {
        lang.add(EdibleItem.NAME_KEY, "Edible %s");
        lang.add(EdibleItem.EATING_KEY, "When eaten:");
        lang.add(EdibleItem.FOOD_KEY, "Food: %s drumsticks");
        lang.add(EdibleItem.FOOD_ONE_KEY, "Food: 1 drumstick");
        lang.add(EdibleItem.SATURATION_KEY, "Saturation: %s");
        lang.add(EdibleItem.EFFECT_KEY, "%s (%s s)");
    }

    public static void spanish(LanguageProvider lang) {
        lang.add(EdibleItem.NAME_KEY, "%s comestible");
        lang.add(EdibleItem.EATING_KEY, "Al comer:");
        lang.add(EdibleItem.FOOD_KEY, "Comida: %s muslitos");
        lang.add(EdibleItem.FOOD_ONE_KEY, "Comida: 1 muslito");
        lang.add(EdibleItem.SATURATION_KEY, "Saturación: %s");
        lang.add(EdibleItem.EFFECT_KEY, "%s (%s s)");
    }
}
