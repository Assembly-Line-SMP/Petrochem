package io.github.hadron13.petrochem.data.recipe;

import com.simibubi.create.AllBlocks;
import com.simibubi.create.api.data.recipe.MechanicalCraftingRecipeGen;
import com.simibubi.create.foundation.data.recipe.CommonMetal;
import io.github.hadron13.petrochem.Petrochem;
import io.github.hadron13.petrochem.register.PetrochemBlocks;
import net.minecraft.core.HolderLookup;
import net.minecraft.data.PackOutput;
import net.minecraft.world.item.Items;

import java.util.concurrent.CompletableFuture;

public class PetrochemMechanicalCraftingRecipeGen extends MechanicalCraftingRecipeGen {

    GeneratedRecipe PUMPJACK_ARM =
    create(PetrochemBlocks.PUMPJACK_ARM::get).recipe(b -> b
            .key('S', CommonMetal.STEEL.plates)
            .key('I', CommonMetal.STEEL.ingots)
            .key('B', CommonMetal.STEEL.storageBlocks.items())
            .key('A', AllBlocks.SHAFT)
            .key('C', Items.CHAIN)
			.patternLine("SSSSSSB")
			.patternLine("C IAI  ")
    );

    public PetrochemMechanicalCraftingRecipeGen(PackOutput output, CompletableFuture<HolderLookup.Provider> registries) {
        super(output, registries, Petrochem.MODID);
    }
}
