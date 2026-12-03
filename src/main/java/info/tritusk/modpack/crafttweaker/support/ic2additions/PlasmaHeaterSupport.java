package info.tritusk.modpack.crafttweaker.support.ic2additions;

import java.lang.reflect.Field;
import com.ic2additions.recipes.plasma_heater.PlasmaHeaterRecipesHandler;
import crafttweaker.annotations.ModOnly;
import crafttweaker.annotations.ZenRegister;
import crafttweaker.api.liquid.ILiquidStack;
import crafttweaker.api.minecraft.CraftTweakerMC;
import net.minecraftforge.fluids.FluidStack;
import stanhebben.zenscript.annotations.ZenClass;
import stanhebben.zenscript.annotations.ZenMethod;

@ModOnly("ic2additions")
@ZenClass("mods.ic2additions.PlasmaHeater")
@ZenRegister
public final class PlasmaHeaterSupport {
    private PlasmaHeaterSupport() {}

    @ZenMethod
    public static void addRecipe(ILiquidStack output, int totalEU, ILiquidStack... inputs) {
        FluidStack[] ins = new FluidStack[inputs.length];
        for (int i = 0; i < inputs.length; i++) ins[i] = CraftTweakerMC.getLiquidStack(inputs[i]);
        PlasmaHeaterRecipesHandler.add(ins, totalEU, CraftTweakerMC.getLiquidStack(output));
    }

    @ZenMethod
    public static void removeRecipe(ILiquidStack output) {
        net.minecraftforge.fluids.FluidStack out = CraftTweakerMC.getLiquidStack(output);
        RecipeRemover.removeFrom(PlasmaHeaterRecipesHandler.class, r -> {
            try {
                Field f = r.getClass().getDeclaredField("fluidOutput");
                f.setAccessible(true);
                net.minecraftforge.fluids.FluidStack fs = (net.minecraftforge.fluids.FluidStack) f.get(r);
                return fs != null && fs.isFluidEqual(out);
            } catch (Exception e) {
                return false;
            }
        });
    }
}