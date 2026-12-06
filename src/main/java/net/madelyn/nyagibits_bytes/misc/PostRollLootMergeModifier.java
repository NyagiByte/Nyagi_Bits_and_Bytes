package net.madelyn.nyagibits_bytes.misc;

import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import it.unimi.dsi.fastutil.objects.ObjectArrayList;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.storage.loot.LootContext;
import net.minecraft.world.level.storage.loot.predicates.LootItemCondition;
import net.minecraftforge.common.loot.IGlobalLootModifier;
import net.minecraftforge.common.loot.LootModifier;
import org.jetbrains.annotations.NotNull;

public class PostRollLootMergeModifier  extends LootModifier {
    public static final Codec<PostRollLootMergeModifier> CODEC = RecordCodecBuilder.create(inst ->
            codecStart(inst).apply(inst, PostRollLootMergeModifier::new));

    public PostRollLootMergeModifier(LootItemCondition[] conditions) {
        super(conditions);
    }

    protected @NotNull ObjectArrayList<ItemStack> doApply(
            ObjectArrayList<ItemStack> generatedLoot,
            LootContext context
    ) {
        // NyagiBits_Bytes.LOGGER.info("Stacking your Ores for your convenience: {}",generatedLoot.size());
//        HashMap<String, Integer> itemCounts = new HashMap<>();
        ObjectArrayList<ItemStack> merged = new ObjectArrayList<>();

        // Merge compatible stacks
        for (ItemStack stack : generatedLoot) {
            if (stack.isEmpty()) continue;

            ItemStack existing = merged.stream().filter(s -> ItemStack.isSameItemSameTags(s, stack)).findFirst().orElse(null);

            if (existing != null) {
                existing.grow(stack.getCount());
            } else {
                merged.add(stack.copy());
            }
        }

        // Split into legal stack sizes
        ObjectArrayList<ItemStack> result = new ObjectArrayList<>();

        for (ItemStack stack : merged) {
            int maxSize = stack.getMaxStackSize();

            while (stack.getCount() > maxSize) {
                ItemStack part = stack.copyWithCount(maxSize);
                result.add(part);
                stack.shrink(maxSize);
            }

            if (!stack.isEmpty()) {
                result.add(stack);
            }
        }

        return result;
    }

    @Override
    public Codec<? extends IGlobalLootModifier> codec() {
        return CODEC;
    }
}

