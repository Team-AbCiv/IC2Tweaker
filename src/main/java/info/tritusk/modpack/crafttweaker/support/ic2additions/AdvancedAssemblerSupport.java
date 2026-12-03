package info.tritusk.modpack.crafttweaker.support.ic2additions;

import com.ic2additions.recipes.assembler.AdvancedAssemblerRecipesHandler;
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
@ZenClass("mods.ic2additions.AdvancedAssembler")
@ZenRegister
public final class AdvancedAssemblerSupport {
    private AdvancedAssemblerSupport() {}

    @ZenMethod
    public static void addRecipe(IItemStack[] outputs, int totalEU, IIngredient... inputs) {
        AdvancedAssemblerRecipesHandler.add(toStacks(inputs), totalEU, toStacks(outputs));
    }

    @ZenMethod
    public static void addRecipe(IItemStack[] outputs, int totalEU, ILiquidStack[] fluidInputs, IIngredient... inputs) {
        AdvancedAssemblerRecipesHandler.add(toStacks(inputs), toFluids(fluidInputs), totalEU, toStacks(outputs));
    }

    @ZenMethod
    public static void removeRecipe(IItemStack output) {
        net.minecraft.item.ItemStack out = CraftTweakerMC.getItemStack(output);
        RecipeRemover.removeFrom(AdvancedAssemblerRecipesHandler.class,
                r -> RecipeRemover.matchesOutput(r, "outputs", out));
    }

    private static ItemStack[] toStacks(IIngredient[] ings) {
        ItemStack[] arr = new ItemStack[ings.length];
        for (int i = 0; i < ings.length; i++) arr[i] = toStack(ings[i]);
        return arr;
    }
    private static ItemStack[] toStacks(IItemStack[] stacks) {
        ItemStack[] arr = new ItemStack[stacks.length];
        for (int i = 0; i < stacks.length; i++) arr[i] = CraftTweakerMC.getItemStack(stacks[i]);
        return arr;
    }
    private static FluidStack[] toFluids(ILiquidStack[] fluids) {
        if (fluids == null) return new FluidStack[0];
        FluidStack[] arr = new FluidStack[fluids.length];
        for (int i = 0; i < fluids.length; i++) arr[i] = CraftTweakerMC.getLiquidStack(fluids[i]);
        return arr;
    }
    private static ItemStack toStack(IIngredient ing) {
        if (ing instanceof IItemStack) return CraftTweakerMC.getItemStack((IItemStack) ing);
        java.util.List<IItemStack> items = ing.getItems();
        return (items != null && !items.isEmpty()) ? CraftTweakerMC.getItemStack(items.get(0)) : ItemStack.EMPTY;
    }
}