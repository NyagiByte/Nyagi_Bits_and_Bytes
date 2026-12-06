package net.madelyn.nyagibits_bytes.registry.categories;

import com.mojang.serialization.Codec;
import net.madelyn.nyagibits_bytes.NyagiBits_Bytes;
import net.madelyn.nyagibits_bytes.misc.PostRollLootMergeModifier;
import net.minecraftforge.registries.RegistryObject;

import static net.madelyn.nyagibits_bytes.registry.ModRegistries.LOOT_MODIFIERS;

public class ModLootModifiers {
    public static final RegistryObject<Codec<PostRollLootMergeModifier>> STACK_MERGE =
            LOOT_MODIFIERS.register("stack_merge", () -> PostRollLootMergeModifier.CODEC);

    public static void init(){
        NyagiBits_Bytes.LOGGER.info("Registering Loot Modifiers");
    }
}
