package nadiendev.ThaumaturgeTechCompats.registry;

import com.leclowndu93150.thaumaturge.content.wands.ItemWand;
import com.leclowndu93150.thaumaturge.content.wands.WandVisHelper;
import com.leclowndu93150.thaumaturge.registry.TTItems;
import de.dafuqs.fractal.api.CreativeSubTab;
import nadiendev.ThaumaturgeTechCompats.ThaumaturgeTechCompats;
import nadiendev.ThaumaturgeTechCompats.config.AvaritiaContent;
import nadiendev.ThaumaturgeTechCompats.auraconverter.AuraConverterIntegration;
import nadiendev.ThaumaturgeTechCompats.braincharger.BrainChargerIntegration;
import nadiendev.ThaumaturgeTechCompats.compats.avaritia.machines.AvaritiaMachinesIntegration;
import nadiendev.ThaumaturgeTechCompats.compats.hephaestus.HephaestusSmelteryIntegration;
import nadiendev.ThaumaturgeTechCompats.compats.botania.BotaniaIntegration;
import nadiendev.ThaumaturgeTechCompats.compats.create.CreateIntegration;
import nadiendev.ThaumaturgeTechCompats.compats.create.thaummotor.ThaummotorIntegration;
import nadiendev.ThaumaturgeTechCompats.compats.enderio.EnderIOIntegration;
import nadiendev.ThaumaturgeTechCompats.compats.ftbunearthed.FtbUnearthedIntegration;
import nadiendev.ThaumaturgeTechCompats.compats.ftbunearthed.magical.MagicalUneartherIntegration;
import nadiendev.ThaumaturgeTechCompats.compats.industrialforegoing.IndustrialForegoingIntegration;
import nadiendev.ThaumaturgeTechCompats.compats.industrialforegoing.addons.IndustrialForegoingAddonsIntegration;
import nadiendev.ThaumaturgeTechCompats.compats.industrialforegoing.drill.MagicalInfinityDrillIntegration;
import nadiendev.ThaumaturgeTechCompats.compats.mekanism.MekanismIntegration;
import nadiendev.ThaumaturgeTechCompats.compats.mekanism.tools.MekanismToolIntegration;
import nadiendev.ThaumaturgeTechCompats.compats.oritech.OritechFeatures;
import nadiendev.ThaumaturgeTechCompats.compats.oritech.OritechIntegration;
import nadiendev.ThaumaturgeTechCompats.compats.oritech.intelligence.UnholyIntelligenceIntegration;
import nadiendev.ThaumaturgeTechCompats.compats.solarflux.SolarFluxIntegration;
import nadiendev.ThaumaturgeTechCompats.compats.sophisticated.SophisticatedIntegration;
import nadiendev.ThaumaturgeTechCompats.compats.voidminers.VoidMinersMagicalIntegration;
import nadiendev.ThaumaturgeTechCompats.flux.charger.ChargerIntegration;
import nadiendev.ThaumaturgeTechCompats.flux.core.CoreIntegration;
import nadiendev.ThaumaturgeTechCompats.flux.field.FieldIntegration;
import nadiendev.ThaumaturgeTechCompats.flux.gear.GearIntegration;
import nadiendev.ThaumaturgeTechCompats.flux.link.LinkIntegration;
import nadiendev.ThaumaturgeTechCompats.focus.FocusIntegration;
import nadiendev.ThaumaturgeTechCompats.furnace.FurnaceIntegration;
import nadiendev.ThaumaturgeTechCompats.golem.GolemIntegration;
import nadiendev.ThaumaturgeTechCompats.infusion.InfusionIntegration;
import nadiendev.ThaumaturgeTechCompats.jar.JarIntegration;
import nadiendev.ThaumaturgeTechCompats.nodepower.NodePowerIntegration;
import nadiendev.ThaumaturgeTechCompats.planetary.crucifix.CrucifixIntegration;
import nadiendev.ThaumaturgeTechCompats.planetary.pearl.PearlIntegration;
import nadiendev.ThaumaturgeTechCompats.planetary.salis.SalisIntegration;
import nadiendev.ThaumaturgeTechCompats.purity.PurityIntegration;
import nadiendev.ThaumaturgeTechCompats.scribing.ScribingIntegration;
import nadiendev.ThaumaturgeTechCompats.singularity.SingularityIntegration;
import nadiendev.ThaumaturgeTechCompats.smelter.SmelterIntegration;
import nadiendev.ThaumaturgeTechCompats.stabilizer.StabilizerIntegration;
import nadiendev.ThaumaturgeTechCompats.edible.EdibleIntegration;
import nadiendev.ThaumaturgeTechCompats.taintedfood.TaintedFoodIntegration;
import nadiendev.ThaumaturgeTechCompats.taintedfood.farmersdelight.FarmersDelightTaintedIntegration;
import nadiendev.ThaumaturgeTechCompats.transducer.TransducerIntegration;
import nadiendev.ThaumaturgeTechCompats.wandtier.WandTierIntegration;
import nadiendev.ThaumaturgeTechCompats.metals.ExtraMetalIntegration;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.ItemStack;
import net.neoforged.fml.ModList;

import java.util.ArrayList;
import java.util.List;

public final class ModCreativeSubTabs {
    private ModCreativeSubTabs() {
    }

    public static List<CreativeSubTab> build(CreativeParent parent, CreativeModeTab parentTab) {
        List<CreativeSubTab> tabs = new ArrayList<>();
        for (CreativeSection section : CreativeSection.values()) {
            if (section.parent() == parent && present(section)) {
                tabs.add(new CreativeSubTab.Builder(parentTab, ThaumaturgeTechCompats.id(section.id()), Component.translatable(section.key()))
                        .hideParentTitle()
                        .entries((parameters, output) -> fillOrdered(section, new HiddenFilter(output)))
                        .build());
            }
        }
        return List.copyOf(tabs);
    }

    private record HiddenFilter(CreativeModeTab.Output output) implements CreativeModeTab.Output {
        @Override
        public void accept(ItemStack stack, CreativeModeTab.TabVisibility visibility) {
            if (!AvaritiaContent.isHidden(stack)) {
                output.accept(stack, visibility);
            }
        }
    }

    private static boolean loaded(String modId) {
        return ModList.get() != null && ModList.get().isLoaded(modId);
    }

    private static boolean present(CreativeSection section) {
        return switch (section) {
            case ENDERIO -> loaded(EnderIOIntegration.MOD_ID);
            case CREATE -> loaded(CreateIntegration.MOD_ID);
            case ORITECH -> loaded(OritechFeatures.MOD_ID);
            case MEKANISM -> loaded(MekanismToolIntegration.MOD_ID);
            case FOREGOING -> loaded(IndustrialForegoingAddonsIntegration.MOD_ID);
            case FTB -> loaded(FtbUnearthedIntegration.MOD_ID);
            case SOLAR_FLUX -> loaded(SolarFluxIntegration.MOD_ID);
            case SOPHISTICATED -> loaded("sophisticatedcore");
            case BOTANIA -> loaded(BotaniaIntegration.MOD_ID);
            case VOID -> loaded(VoidMinersMagicalIntegration.MOD_ID);
            case FOOD_FARMERS -> loaded(FarmersDelightTaintedIntegration.MOD_ID);
            case CORE, PEARLS -> AvaritiaContent.loaded();
            default -> true;
        };
    }

    /** Solar panels keep their own exact order; every other section lists Brass, Thaumium, Void, Salis, Fibric, Crimson, Rifting. */
    private static void fillOrdered(CreativeSection section, CreativeModeTab.Output output) {
        // Compat sections follow the tier order of the other mod (stats), so they are left as registered
        boolean compat = switch (section) {
            case ENDERIO, CREATE, ORITECH, MEKANISM, FOREGOING, FTB, SOLAR_FLUX, SOPHISTICATED, BOTANIA, VOID, FOOD_FARMERS -> true;
            default -> false;
        };
        if (compat) {
            fill(section, output);
            return;
        }
        if (section == CreativeSection.CORE) {
            avaritia(output);
            return;
        }
        MaterialOrder.Buffer buffer = new MaterialOrder.Buffer();
        fill(section, buffer);
        buffer.flushTo(output);
    }

    /** One Avaritia tab: core, machines, devices, jars and matrices, each part in material order, without repeats. */
    private static void avaritia(CreativeModeTab.Output output) {
        CreativeModeTab.Output distinct = new DistinctOutput(output);
        List<java.util.function.Consumer<CreativeModeTab.Output>> parts = List.of(
                ModCreativeSubTabs::core,
                AvaritiaMachinesIntegration::fillCreativeTab,
                ModCreativeSubTabs::devices,
                ModCreativeSubTabs::jars,
                ModCreativeSubTabs::matrices);
        for (java.util.function.Consumer<CreativeModeTab.Output> part : parts) {
            MaterialOrder.Buffer buffer = new MaterialOrder.Buffer();
            part.accept(buffer);
            buffer.flushTo(distinct);
        }
    }

    private static void fill(CreativeSection section, CreativeModeTab.Output output) {
        switch (section) {
            case CORE -> avaritia(output);
            case PEARLS -> pearls(output);
            case CREATE -> create(output);
            case ORITECH -> oritech(output);
            case MEKANISM -> mekanism(output);
            case FOREGOING -> foregoing(output);
            case FTB -> ftb(output);
            case SOLAR_FLUX -> SolarFluxIntegration.fillCreativeTab(output);
            case SOPHISTICATED -> SophisticatedIntegration.fillCreativeTab(output);
            case BOTANIA -> BotaniaIntegration.fillCreativeTab(output);
            case VOID -> VoidMinersMagicalIntegration.fillCreativeTab(output);
            case NODES -> NodePowerIntegration.fillCreativeTab(new FilteredOutput(output, path -> !AvaritiaContent.loaded() || !fluxJar(path)));
            case FLUX_NETWORK -> fluxNetwork(output);
            case FLUX_GEAR -> fluxGear(output);
            case FOOD_TAINTED -> TaintedFoodIntegration.fillCreativeTab(output);
            case FOOD_FARMERS -> FarmersDelightTaintedIntegration.fillCreativeTab(output);
            case FOOD_EDIBLE -> EdibleIntegration.fillCreativeTab(output);
            case PURITY -> PurityIntegration.fillCreativeTab(output);
            case ENDERIO -> EnderIOIntegration.fillCreativeTab(output);
            case METALS -> ExtraMetalIntegration.fillCreativeTab(output);
            case EXTRAS -> extras(output);
        }
    }

    private static boolean fluxJar(String path) {
        return path.endsWith("flux_jar");
    }

    private static void core(CreativeModeTab.Output output) {
        output.accept(ModItems.AKASHIC_RECORD.get());
        output.accept(ModItems.EXTREMELY_PRIMORDIAL_PEARL.get());
        ItemStack wand = ItemWand.create(TTItems.WAND.get(), ModWandParts.INFINITY_CAP.get(), ModWandParts.INFINITY_ROD.get(), false);
        WandVisHelper.fill(wand);
        if (AvaritiaContent.loaded()) {
            output.accept(wand);
        }
        ScribingIntegration.fillCreativeTab(output);
        SingularityIntegration.fillCreativeTab(output);
    }

    private static void jars(CreativeModeTab.Output output) {
        JarIntegration.fillCreativeTab(output);
        NodePowerIntegration.fillCreativeTab(new FilteredOutput(output, ModCreativeSubTabs::fluxJar));
    }

    private static void devices(CreativeModeTab.Output output) {
        SmelterIntegration.fillCreativeTab(output);
        StabilizerIntegration.fillCreativeTab(output);
        TransducerIntegration.fillCreativeTab(output);
        FurnaceIntegration.fillCreativeTab(output);
        BrainChargerIntegration.fillCreativeTab(output);
        GolemIntegration.fillCreativeTab(output);
        HephaestusSmelteryIntegration.fillCreativeTab(output);
        WandTierIntegration.fillCreativeTab(output);
        FocusIntegration.fillCreativeTab(output);
    }

    private static void matrices(CreativeModeTab.Output output) {
        InfusionIntegration.fillCreativeTab(output);
        SalisIntegration.fillCreativeTab(output);
    }

    private static void pearls(CreativeModeTab.Output output) {
        PearlIntegration.fillCreativeTab(output);
        CrucifixIntegration.fillCreativeTab(output);
    }

    private static void create(CreativeModeTab.Output output) {
        CreateIntegration.fillCreativeTab(output);
        ThaummotorIntegration.fillCreativeTab(output);
    }

    private static void oritech(CreativeModeTab.Output output) {
        OritechIntegration.fillCreativeTab(output);
        UnholyIntelligenceIntegration.fillCreativeTab(output);
    }

    private static void mekanism(CreativeModeTab.Output output) {
        MekanismIntegration.fillCreativeTab(output);
        MekanismToolIntegration.fillCreativeTab(output);
    }

    private static void foregoing(CreativeModeTab.Output output) {
        IndustrialForegoingIntegration.fillCreativeTab(output);
        MagicalInfinityDrillIntegration.fillCreativeTab(output);
        IndustrialForegoingAddonsIntegration.fillCreativeTab(output);
    }

    private static void ftb(CreativeModeTab.Output output) {
        FtbUnearthedIntegration.fillCreativeTab(output);
        MagicalUneartherIntegration.fillCreativeTab(output);
    }

    private static void extras(CreativeModeTab.Output output) {
        AuraConverterIntegration.fillCreativeTab(output);
    }

    private static void fluxNetwork(CreativeModeTab.Output output) {
        CoreIntegration.fillCreativeTab(output);
        LinkIntegration.fillCreativeTab(output);
        ChargerIntegration.fillCreativeTab(output);
    }

    private static void fluxGear(CreativeModeTab.Output output) {
        GearIntegration.fillCreativeTab(output);
        FieldIntegration.fillCreativeTab(output);
    }
}
