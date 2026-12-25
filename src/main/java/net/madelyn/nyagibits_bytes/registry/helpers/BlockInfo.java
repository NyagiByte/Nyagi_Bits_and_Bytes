package net.madelyn.nyagibits_bytes.registry.helpers;

import net.madelyn.nyagibits_bytes.content.block.NBNBBlock;
import net.madelyn.nyagibits_bytes.misc.Utils;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.RotatedPillarBlock;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.material.MapColor;

import java.util.function.Function;

public class BlockInfo {
    private final String id;
    private final SoundType soundtype;
    private final float strength;
    private final boolean requiresTool;
    private final Utils.Tab tab;
    private int tint = -1;
    private boolean isTinted = false;
    private String abbreviation = "";
    private MapColor mapColor = null;

    Function<BlockBehaviour.Properties, Block> constructor = null;
    //This is to be used when an extra class must be made for logic that only applies to a single block.
    //To see it in use, see the registration of Enriched Soul Soil. This lets us drop in a custom subclass without having to fully integrate it within NBNBBlock
    public BlockInfo(Function<BlockBehaviour.Properties, Block> constructor, String id, SoundType soundtype, float str, boolean tool, Utils.Tab tab){
        this.constructor = constructor;
        this.id = id;
        this.soundtype = soundtype;
        this.strength = str;
        this.requiresTool = tool;
        this.tab = tab;
    }

    public BlockInfo(String id, SoundType soundtype, float str, boolean tool, Utils.Tab tab){
        this.id = id;
        this.soundtype = soundtype;
        this.strength = str;
        this.requiresTool = tool;
        this.tab = tab;
    }

    public BlockInfo tint(int tint){
        this.isTinted = true;
        this.tint = tint;
        return this;
    }

    public BlockInfo abbreviation(String abbreviation){
        this.abbreviation = abbreviation;
        return this;
    }

    //You're not supposed to define fully custom ones.
    //Look at the MapColor class and pick from there.
    public BlockInfo map(MapColor color){
        this.mapColor = color;
        return this;
    }

    public boolean isTinted(){
        return isTinted;
    }

    public int getTint(){
        return tint;
    }

    public String getId(){
        return id;
    }

    public Utils.Tab getTab(){
        return tab;
    }

    public String getAbbreviation(){
        return abbreviation;
    }

    public Block createBlock(){
        BlockBehaviour.Properties props = BlockBehaviour.Properties.of()
                .strength(strength).sound(soundtype);
        if(requiresTool) props = props.requiresCorrectToolForDrops();
        if(mapColor != null) props = props.mapColor(mapColor);
        if(constructor != null) return constructor.apply(props);
        return isTinted ? new NBNBBlock(props, tint) : new NBNBBlock(props);
    }
    //This is mostly to enable instanceof shenanigans later in loot table datagen.
    public static class Ore extends BlockInfo{
        public Ore(String id, SoundType soundtype, float str, boolean tool, Utils.Tab tab){
            super(id, soundtype, str, tool, tab);
        }
    }

    public static class Rotatable extends BlockInfo{
        public Rotatable(String id, SoundType soundtype, float str, boolean tool, Utils.Tab tab){
            super(id, soundtype, str, tool, tab);
        }

        @Override
        public Block createBlock(){
            BlockBehaviour.Properties props = BlockBehaviour.Properties.of()
                    .strength(super.strength).sound(super.soundtype);
            if(super.requiresTool) props = props.requiresCorrectToolForDrops();
            return new RotatedPillarBlock(props);
        }

    }

}
