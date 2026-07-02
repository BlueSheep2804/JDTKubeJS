package dev.bluesheep.jdtkubejs;

import dev.latvian.mods.kubejs.plugin.KubeJSPlugin;
import dev.latvian.mods.kubejs.recipe.component.RecipeComponentTypeRegistry;
import dev.latvian.mods.kubejs.script.BindingRegistry;
import net.neoforged.neoforge.common.crafting.BlockTagIngredient;

public class JDTKubeJSPlugin implements KubeJSPlugin {
    @Override
    public void registerRecipeComponents(RecipeComponentTypeRegistry registry) {
        registry.register(BlockTagIngredientComponent.TYPE);
    }

    @Override
    public void registerBindings(BindingRegistry bindings) {
        bindings.add("BlockTagIngredient", BlockTagIngredient.class);
    }
}
