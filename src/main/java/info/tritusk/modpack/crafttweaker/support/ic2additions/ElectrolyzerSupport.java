package info.tritusk.modpack.crafttweaker.support.ic2additions;

import java.lang.reflect.Field;
import com.ic2additions.recipes.electrolyzer.ElectrolyzerRecipesHandler;
import crafttweaker.annotations.ModOnly;
import crafttweaker.annotations.ZenRegister;
import crafttweaker.api.liquid.ILiquidStack;
import crafttweaker.api.minecraft.CraftTweakerMC;
import net.minecraftforge.fluids.FluidStack;
import stanhebben.zenscript.annotations.ZenClass;
import stanhebben.zenscript.annotations.ZenMethod;

@ModOnly("ic2additions")
@ZenClass("mods.ic2additions.Electrolyzer")
@ZenRegister
public final class ElectrolyzerSupport {
    private ElectrolyzerSupport() {}

    @ZenMethod
    public static void addRecipe(ILiquidStack input, ILiquidStack... outputs) {
        FluidStack[] outs = new FluidStack[outputs.length];
        for (int i = 0; i < outputs.length; i++) outs[i] = CraftTweakerMC.getLiquidStack(outputs[i]);
        ElectrolyzerRecipesHandler.add(CraftTweakerMC.getLiquidStack(input), outs);
    }

    @ZenMethod
    public static void removeRecipe(ILiquidStack output) {
        net.minecraftforge.fluids.FluidStack out = CraftTweakerMC.getLiquidStack(output);
        RecipeRemover.removeFrom(ElectrolyzerRecipesHandler.class, r -> {
            try {
                Field f = r.getClass().getDeclaredField("fluidOutputs");
                f.setAccessible(true);
                net.minecraftforge.fluids.FluidStack[] outs = (net.minecraftforge.fluids.FluidStack[]) f.get(r);
                for (net.minecraftforge.fluids.FluidStack fs : outs) {
                    if (fs != null && fs.isFluidEqual(out)) return true;
                }
            } catch (Exception ignored) {}
            return false;
        });
    }
}