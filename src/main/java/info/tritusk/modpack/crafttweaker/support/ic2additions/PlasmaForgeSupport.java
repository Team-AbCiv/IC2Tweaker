package info.tritusk.modpack.crafttweaker.support.ic2additions;

import com.ic2additions.recipes.forge_pe.PlasmaForgeRecipesHandler;
import crafttweaker.annotations.ModOnly;
import crafttweaker.annotations.ZenRegister;
import crafttweaker.api.item.IIngredient;
import crafttweaker.api.item.IItemStack;
import crafttweaker.api.liquid.ILiquidStack;
import crafttweaker.api.minecraft.CraftTweakerMC;
import net.minecraft.item.ItemStack;
import net.minecraftforge.fluids.FluidStack;
import stanhebben.zenscript.annotations.ZenClass;
import stanhebben.zenscript.annotations.ZenMethod;

@ModOnly("ic2additions")
@ZenClass("mods.ic2additions.PlasmaForge")
@ZenRegister
public final class PlasmaForgeSupport {
    private PlasmaForgeSupport() {}

    @ZenMethod
    public static void addRecipe(IItemStack output, int duration, int pePerTick, IIngredient... inputs) {
        PlasmaForgeRecipesHandler.add(toStacks(inputs), duration, pePerTick, CraftTweakerMC.getItemStack(output));
    }

    @ZenMethod
    public static void addRecipe(IItemStack output, int duration, int pePerTick, ILiquidStack fluidInput, IIngredient... inputs) {
        PlasmaForgeRecipesHandler.add(toStacks(inputs), CraftTweakerMC.getLiquidStack(fluidInput), duration, pePerTick, CraftTweakerMC.getItemStack(output));
    }

    @ZenMethod
    public static void removeRecipe(IItemStack output) {
        net.minecraft.item.ItemStack out = CraftTweakerMC.getItemStack(output);
        RecipeRemover.removeFrom(PlasmaForgeRecipesHandler.class,
                r -> RecipeRemover.matchesOutput(r, "output", out));
    }

    private static ItemStack[] toStacks(IIngredient[] ings) {
        ItemStack[] arr = new ItemStack[ings.length];
        for (int i = 0; i < ings.length; i++) arr[i] = toStack(ings[i]);
        return arr;
    }
    private static ItemStack toStack(IIngredient ing) {
        if (ing instanceof IItemStack) return CraftTweakerMC.getItemStack((IItemStack) ing);
        java.util.List<IItemStack> items = ing.getItems();
        return (items != null && !items.isEmpty()) ? CraftTweakerMC.getItemStack(items.get(0)) : ItemStack.EMPTY;
    }
}