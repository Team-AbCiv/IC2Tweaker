package info.tritusk.modpack.crafttweaker.support.ic2additions;

import com.ic2additions.recipes.breeding.BreederReactorRecipesHandler;
import crafttweaker.annotations.ModOnly;
import crafttweaker.annotations.ZenRegister;
import crafttweaker.api.item.IIngredient;
import crafttweaker.api.item.IItemStack;
import crafttweaker.api.minecraft.CraftTweakerMC;
import stanhebben.zenscript.annotations.ZenClass;
import stanhebben.zenscript.annotations.ZenMethod;

@ModOnly("ic2additions")
@ZenClass("mods.ic2additions.BreederReactor")
@ZenRegister
public final class BreederReactorSupport {
    private BreederReactorSupport() {}

    @ZenMethod
    public static void addRecipe(IItemStack output, IIngredient input, int totalEU, int totalTime) {
        BreederReactorRecipesHandler.add(toStack(input), totalEU, totalTime, CraftTweakerMC.getItemStack(output));
    }

    @ZenMethod
    public static void removeRecipe(IItemStack output) {
        net.minecraft.item.ItemStack out = CraftTweakerMC.getItemStack(output);
        RecipeRemover.removeFrom(BreederReactorRecipesHandler.class,
                r -> RecipeRemover.matchesOutput(r, "output", out));
    }

    private static net.minecraft.item.ItemStack toStack(IIngredient ing) {
        if (ing instanceof IItemStack) return CraftTweakerMC.getItemStack((IItemStack) ing);
        java.util.List<IItemStack> items = ing.getItems();
        return (items != null && !items.isEmpty()) ? CraftTweakerMC.getItemStack(items.get(0)) : net.minecraft.item.ItemStack.EMPTY;
    }
}