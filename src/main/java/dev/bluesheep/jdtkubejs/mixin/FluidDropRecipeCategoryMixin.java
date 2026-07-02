package dev.bluesheep.jdtkubejs.mixin;

import com.direwolf20.justdirethings.client.jei.FluidDropRecipeCategory;
import com.direwolf20.justdirethings.datagen.recipes.FluidDropRecipe;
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

@Mixin(value = FluidDropRecipeCategory.class, remap = false)
public abstract class FluidDropRecipeCategoryMixin implements IRecipeCategory<FluidDropRecipe> {
    @Override
    public @Nullable ResourceLocation getRegistryName(@NotNull FluidDropRecipe recipe) {
        ClientLevel level = Minecraft.getInstance().level;
        if (level != null) {
            List<RecipeHolder<FluidDropRecipe>> recipes = level.getRecipeManager().getAllRecipesFor(Registration.FLUID_DROP_RECIPE_TYPE.get());
            var filteredRecipe = recipes.stream().filter(
                    it -> it.value().getInput() == recipe.getInput() && it.value().getCatalyst() == recipe.getCatalyst()
            ).toList();
            if (!filteredRecipe.isEmpty()) {
                return filteredRecipe.getFirst().id();
            }
        }
        return null;
    }
}
