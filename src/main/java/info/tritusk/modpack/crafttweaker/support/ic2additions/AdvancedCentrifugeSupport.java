package info.tritusk.modpack.crafttweaker.support.ic2additions;

import com.ic2additions.recipes.centrifuge.AdvancedCentrifugeRecipesHandler;
import crafttweaker.annotations.ModOnly;
import crafttweaker.annotations.ZenRegister;
import crafttweaker.api.item.IIngredient;
import crafttweaker.api.item.IItemStack;
import crafttweaker.api.minecraft.CraftTweakerMC;
import net.minecraft.item.ItemStack;
import stanhebben.zenscript.annotations.ZenClass;
import stanhebben.zenscript.annotations.ZenMethod;

@ModOnly("ic2additions")
@ZenClass("mods.ic2additions.AdvancedCentrifuge")
@ZenRegister
public final class AdvancedCentrifugeSupport {
    private AdvancedCentrifugeSupport() {}

    @ZenMethod
    public static void addRecipe(IItemStack[] outputs, IIngredient input, int minHeat) {
        ItemStack[] out = new ItemStack[outputs.length];
        for (int i = 0; i < outputs.length; i++) out[i] = CraftTweakerMC.getItemStack(outputs[i]);
        AdvancedCentrifugeRecipesHandler.add(toStack(input), minHeat, out);
    }

    @ZenMethod
    public static void removeRecipe(IItemStack output) {
        net.minecraft.item.ItemStack out = CraftTweakerMC.getItemStack(output);
        RecipeRemover.removeFrom(AdvancedCentrifugeRecipesHandler.class,
                r -> RecipeRemover.matchesOutput(r, "outputs", out));
    }

    private static ItemStack toStack(IIngredient ing) {
        if (ing instanceof IItemStack) return CraftTweakerMC.getItemStack((IItemStack) ing);
        java.util.List<IItemStack> items = ing.getItems();
        return (items != null && !items.isEmpty()) ? CraftTweakerMC.getItemStack(items.get(0)) : ItemStack.EMPTY;
    }
}