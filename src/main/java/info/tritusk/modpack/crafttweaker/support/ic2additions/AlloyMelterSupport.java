package info.tritusk.modpack.crafttweaker.support.ic2additions;

import net.minecraft.item.ItemStack;
import com.ic2additions.recipes.alloy_melter.AlloyMelterRecipesHandler;
import crafttweaker.annotations.ModOnly;
import crafttweaker.annotations.ZenRegister;
import crafttweaker.api.item.IIngredient;
import crafttweaker.api.item.IItemStack;
import crafttweaker.api.minecraft.CraftTweakerMC;
import stanhebben.zenscript.annotations.ZenClass;
import stanhebben.zenscript.annotations.ZenMethod;

@ModOnly("ic2additions")
@ZenClass("mods.ic2additions.AlloyMelter")
@ZenRegister
public final class AlloyMelterSupport {

    private AlloyMelterSupport() {}

    @ZenMethod
    public static void addRecipe(IItemStack output, IIngredient inputA, IIngredient inputB) {
        AlloyMelterRecipesHandler.add(
                toStack(inputA),
                toStack(inputB),
                CraftTweakerMC.getItemStack(output)
        );
    }

    @ZenMethod
    public static void addRecipe(IItemStack output, IIngredient inputA, IIngredient inputB, IIngredient inputC) {
        AlloyMelterRecipesHandler.add(
                toStack(inputA),
                toStack(inputB),
                toStack(inputC),
                CraftTweakerMC.getItemStack(output)
        );
    }

    @ZenMethod
    public static void removeRecipe(IItemStack output) {
        net.minecraft.item.ItemStack out = CraftTweakerMC.getItemStack(output);
        RecipeRemover.removeFrom(AlloyMelterRecipesHandler.class,
                r -> RecipeRemover.matchesOutput(r, "output", out));
    }

    private static net.minecraft.item.ItemStack toStack(IIngredient ingredient) {
        if (ingredient instanceof IItemStack) {
            return CraftTweakerMC.getItemStack((IItemStack) ingredient);
        }
        java.util.List<IItemStack> items = ingredient.getItems();
        if (items != null && !items.isEmpty()) {
            return CraftTweakerMC.getItemStack(items.get(0));
        }
        return net.minecraft.item.ItemStack.EMPTY;
    }
}