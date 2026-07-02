package dev.bluesheep.jdtkubejs.mixin;

import com.direwolf20.justdirethings.client.jei.GooSpreadRecipeCategory;
import com.direwolf20.justdirethings.datagen.recipes.GooSpreadRecipe;
import com.direwolf20.justdirethings.setup.Registration;
import mezz.jei.api.recipe.category.IRecipeCategory;
import net.minecraft.client.Minecraft;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.crafting.RecipeHolder;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.spongepowered.asm.mixin.Mixin;

import java.util.List;

@Mixin(value = GooSpreadRecipeCategory.class, remap = false)
public abstract class GooSpreadRecipeCategoryMixin implements IRecipeCategory<GooSpreadRecipe> {
    @Override
    public @Nullable ResourceLocation getRegistryName(@NotNull GooSpreadRecipe recipe) {
        ClientLevel level = Minecraft.getInstance().level;
        if (level != null) {
            List<RecipeHolder<GooSpreadRecipe>> recipes = level.getRecipeManager().getAllRecipesFor(Registration.GOO_SPREAD_RECIPE_TYPE.get());
            var filteredRecipe = recipes.stream().filter(
                    it -> it.value().getInput() == recipe.getInput()
            ).toList();
            if (!filteredRecipe.isEmpty()) {
                return filteredRecipe.getFirst().id();
            }
        }
        return null;
    }
}
