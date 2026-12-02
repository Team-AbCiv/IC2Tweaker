package info.tritusk.modpack.crafttweaker.support.ic2additions;

import java.lang.reflect.Field;
import java.util.Iterator;
import java.util.List;
import java.util.function.Predicate;

public final class RecipeRemover {
    private RecipeRemover() {}

    @SuppressWarnings("unchecked")
    public static <T> boolean removeFrom(Class<?> handlerClass, Predicate<T> predicate) {
        try {
            Field field = handlerClass.getDeclaredField("RECIPES");
            field.setAccessible(true);
            List<T> recipes = (List<T>) field.get(null);
            boolean removed = false;
            Iterator<T> it = recipes.iterator();
            while (it.hasNext()) {
                if (predicate.test(it.next())) {
                    it.remove();
                    removed = true;
                }
            }
            return removed;
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

    public static boolean matchesOutput(Object recipe, String fieldName, net.minecraft.item.ItemStack target) {
        try {
            Field f = recipe.getClass().getDeclaredField(fieldName);
            f.setAccessible(true);
            Object val = f.get(recipe);
            if (val instanceof net.minecraft.item.ItemStack) {
                return net.minecraft.item.ItemStack.areItemsEqual((net.minecraft.item.ItemStack) val, target);
            }
            if (val instanceof net.minecraft.item.ItemStack[]) {
                for (net.minecraft.item.ItemStack s : (net.minecraft.item.ItemStack[]) val) {
                    if (s != null && net.minecraft.item.ItemStack.areItemsEqual(s, target)) {
                        return true;
                    }
                }
            }
        } catch (Exception ignored) {}
        return false;
    }
}