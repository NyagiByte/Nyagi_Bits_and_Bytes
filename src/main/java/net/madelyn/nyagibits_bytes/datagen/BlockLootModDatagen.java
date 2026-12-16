package net.madelyn.nyagibits_bytes.datagen;

import net.madelyn.nyagibits_bytes.NyagiBits_Bytes;
import net.madelyn.nyagibits_bytes.misc.PostRollLootMergeModifier;
import net.madelyn.nyagibits_bytes.registry.categories.ModBlocks;
import net.minecraft.data.PackOutput;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.level.storage.loot.predicates.AnyOfCondition;
import net.minecraft.world.level.storage.loot.predicates.LootItemCondition;
import net.minecraftforge.common.data.GlobalLootModifierProvider;
import net.minecraftforge.common.loot.LootTableIdCondition;

import java.util.ArrayList;
import java.util.List;

public class BlockLootModDatagen extends GlobalLootModifierProvider {

    public BlockLootModDatagen(PackOutput output) {
        super(output, NyagiBits_Bytes.MOD_ID);
    }

    @Override
    protected void start() {
        add("stack_merge",
                new PostRollLootMergeModifier(combinedConditions()));
    }

    LootItemCondition[] combinedConditions(){
        List<LootItemCondition.Builder> conditions = new ArrayList<>();
        for(String ore_type : ModBlocks.BOULDER_TYPES){
            conditions.addAll(generateConglomerates(ore_type));
        }
        return new LootItemCondition[]{
                AnyOfCondition.anyOf(
                        conditions.toArray(new LootItemCondition.Builder[0])
                ).build()};
    }


    private static List<LootItemCondition.Builder> generateConglomerates(String type){
            List<LootItemCondition.Builder> ores = new ArrayList<>();
            ores.add(LootTableIdCondition.builder(ResourceLocation.fromNamespaceAndPath(NyagiBits_Bytes.MOD_ID, "blocks/conglomerate_" + type + "_ore")));
            ores.add(LootTableIdCondition.builder(ResourceLocation.fromNamespaceAndPath(NyagiBits_Bytes.MOD_ID, "blocks/dense_conglomerate_" + type + "_ore")));
            ores.add(LootTableIdCondition.builder(ResourceLocation.fromNamespaceAndPath(NyagiBits_Bytes.MOD_ID, "blocks/hyper_conglomerate_" + type + "_ore")));
            ores.add(LootTableIdCondition.builder(ResourceLocation.fromNamespaceAndPath(NyagiBits_Bytes.MOD_ID, "blocks/tectonic_conglomerate_" + type + "_ore")));
            ores.add(LootTableIdCondition.builder(ResourceLocation.fromNamespaceAndPath(NyagiBits_Bytes.MOD_ID, "blocks/core_conglomerate_" + type + "_ore")));
            return ores;

    }

}
