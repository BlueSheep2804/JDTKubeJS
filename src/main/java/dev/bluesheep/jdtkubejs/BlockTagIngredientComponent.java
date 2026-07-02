package dev.bluesheep.jdtkubejs;

import dev.latvian.mods.kubejs.recipe.component.RecipeComponentType;
import dev.latvian.mods.kubejs.recipe.component.SimpleRecipeComponent;
import dev.latvian.mods.rhino.type.TypeInfo;
import net.neoforged.neoforge.common.crafting.BlockTagIngredient;

public class BlockTagIngredientComponent extends SimpleRecipeComponent<BlockTagIngredient> {
    public static RecipeComponentType<BlockTagIngredient> TYPE = RecipeComponentType.unit(JDTKubeJS.rl("block_tag_ingredient"), BlockTagIngredientComponent::new);
    public static TypeInfo TYPE_INFO = TypeInfo.of(BlockTagIngredient.class);
    public BlockTagIngredientComponent(RecipeComponentType<?> type) {
        super(type, BlockTagIngredient.CODEC.codec(), TYPE_INFO);
    }
}
