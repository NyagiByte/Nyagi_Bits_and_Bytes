package net.madelyn.nyagibits_bytes.registry.categories;

import net.madelyn.nyagibits_bytes.NyagiBits_Bytes;
import net.madelyn.nyagibits_bytes.registry.ModRegistries;
import net.madelyn.nyagibits_bytes.registry.helpers.FluidInfo;
import net.madelyn.nyagibits_bytes.registry.helpers.ItemInfo;
import net.minecraft.resources.ResourceLocation;

import java.util.ArrayList;
import java.util.List;

public class ModFluids {

    //These are just some commonly used vanilla resourcelocations.
    public static final ResourceLocation WATER_STILL_RL = ResourceLocation.parse("block/water_still");
    public static final ResourceLocation WATER_FLOWING_RL = ResourceLocation.parse("block/water_flow");
    public static final ResourceLocation LAVA_STILL_RL =  ResourceLocation.parse("block/lava_still");
    public static final ResourceLocation LAVA_FLOWING_RL = ResourceLocation.parse("block/lava_flow");

    /*
    Each FluidInfo.Builder creates everything necessary to register one fluid
    It builds all the parameters necessary to register a still fluid, a flowing fluid and a fluid type.
    Builder methods are available to set whichever properties are needed, but pretty much everything has a default value.
    For info on the default values, or the available builder methods, see the FluidInfo.Builder class.
     */

    public static void add(FluidInfo.Builder fluid){
        ModRegistries.FLUIDS_LIST.add(fluid);
    }
    public static void populateList(){
        //Hydrocarbon Tar - Added 6/25/24
        add(new FluidInfo.Builder("hydrocarbon_tar", 0xff141414)
                .setStillTexture(LAVA_STILL_RL)
                .setFlowingTexture(LAVA_FLOWING_RL)
                .setSlopeFindDistance(2)
                .setLevelDecreasePerBlock(2)
                .setDensity(15)
                .setViscosity(2));
        //Raw Wood Vinegar - Added 6/25/24
        add(new FluidInfo.Builder("raw_wood_vinegar", 0xC18a3a0a)
                .setSlopeFindDistance(4)
                .setViscosity(5));
        //Pyroligneous Acid - Added 6/25/24
        add(new FluidInfo.Builder("pyroligneous_acid", 0xA1be8d43)
                .setSlopeFindDistance(4));
        //Gemstone Polish - Added 11/15/24
        add(new FluidInfo.Builder("gemstone_polish", 0xA100b2a9));
        //Molten Skystone - Added 11/15/24
        add(new FluidInfo.Builder("molten_skystone", 0xff001400)
                .setStillTexture(LAVA_STILL_RL)
                .setFlowingTexture(LAVA_FLOWING_RL));

        //Amorphous Cellulose - Added 11/29/24
        add(new FluidInfo.Builder("amorphous_cellulose", 0xA4b6432));
        //Lithium-Alumino Solution - Added 12/12/24
        add(new FluidInfo.Builder("lithium_alumino_solution", 0xA1c8fa));
        //Tailings - Added 12/12/24
        add(new FluidInfo.Builder("tailings", 0xA4644b32));
        //Petroleum - Added 12/12/24
        add(new FluidInfo.Builder("petroleum", 0xA4c89600));
        //Heavy Crude Oil - Added 12/12/24
        add(new FluidInfo.Builder("heavy_crude_oil", 0xA400000a));
        //Endstone-Leach Water - Added 12/12/24
        add(new FluidInfo.Builder("endstone_leach_water", 0xA1326496));
        // Bio-Glycerol Mix - Added 03/21/25
        add(new FluidInfo.Builder("bio_glycerol_mix", 0xA04f4d0a));
        // Anthocyanin - Added 04/23/25
        add(new FluidInfo.Builder("anthocyanin", 0xA1cc8aec));
        // Malic & Citric Acid - Added 04/23/25
        add(new FluidInfo.Builder("malic_and_citric_acid", 0xA1f0ae5a));
        // Vinegar - Added 04/23/25
        add(new FluidInfo.Builder("vinegar", 0xA1ccc4ae));
        // Salt Water - Added 04/23/25
        add(new FluidInfo.Builder("salt_water", 0xA189a5f5));
        // Vinegar Starter - Added 06/10/25
        add(new FluidInfo.Builder("vinegar_starter", 0xA152362D));
        // Vinegar Starter - Added 06/10/25
        add(new FluidInfo.Builder("thin_ink", 0xA1111111));
        // Chorus Juice - Added 10/16/25
        add(new FluidInfo.Builder("chorus_juice", 0xA1a900dc));
        // De-citrated Chorus Juice - Added 10/16/25
        add(new FluidInfo.Builder("decitrated_chorus_juice", 0xA1420496));
        // De-leaded De-citrated Chorus Juice - Added 10/16/25
        add(new FluidInfo.Builder("deleaded_decitrated_chorus_juice", 0xA1280060));
        // White Liquor - Added 12/29/25
        add(new FluidInfo.Builder("white_liquor", 0xA1d1b4a1));
        // Weak White Liquor - Added 12/29/25
        add(new FluidInfo.Builder("white_liquor_weak", 0xA1e0c9ba));
        // Black Liquor - Added 12/29/25
        add(new FluidInfo.Builder("black_liquor", 0xA14b2a13));
        // Weak Black Liquor - Added 12/29/25
        add(new FluidInfo.Builder("black_liquor_weak", 0xA17c4e2e));
        // Tall Oil - Added 12/29/25
        add(new FluidInfo.Builder("tall_oil", 0xA1371604));
        // Turpentine Vapor - Added 12/29/25
        add(new FluidInfo.Builder("turpentine_vapor", 0xA17d790f));
        // Screened Milk - Added 6/28/26
        add(new FluidInfo.Builder("milk_screened", 0xA1f1fbfc));
        // Pasteurized Milk - Added 6/28/26
        add(new FluidInfo.Builder("milk_pasteurized", 0xA1ffffff));
        // Skim Milk - Added 6/28/26
        add(new FluidInfo.Builder("milk_skim", 0xC1ffffff));
        // Lowfat Milk - Added 6/28/26
        add(new FluidInfo.Builder("milk_lowfat", 0xB1ffffff));
        // Rennet Clot Suspension - Added 6/28/26
        add(new FluidInfo.Builder("rennet_clot_suspension", 0xA19efbc7));
        // Ceramic Glaze - Added 7/25/26
        add(new FluidInfo.Builder("ceramic_glaze", 0xA12054c4));
        // Molten Sulfur - Added 8/7/26
        add(new FluidInfo.Builder("sulfur_molten", 0xA13b3f01));
        // Screened Molten Sulfur - Added 8/7/26
        add(new FluidInfo.Builder("sulfur_molten_screened", 0xA1696e02));
        // Uniform Molten Sulfur - Added 8/7/26
        add(new FluidInfo.Builder("sulfur_molten_uniform", 0xA1929202));
        // Sulfury Volatile Organics - Added 8/7/26
        add(new FluidInfo.Builder("sulfur_volatile_organics", 0xA1dcdebd));
        // Gas Oil Fraction - Added 9/3/26
        add(new FluidInfo.Builder("gas_oil_fraction", 0xA1d5903b));
        // Light Oil - Added 9/3/26
        add(new FluidInfo.Builder("light_oil", 0xA1ebca90));
        // Pre-Reflux Fraction - Added 9/3/26
        add(new FluidInfo.Builder("pre_reflux_fraction", 0xA1abd261));
        // Hydrocarbon Rich Offgas - Added 9/3/26
        add(new FluidInfo.Builder("hydrocarbon_rich_offgas", 0xA132b07b));
        // Sour Water - Added 9/3/26
        add(new FluidInfo.Builder("sour_water", 0xA1a8b032));
        // Gallium Rich White Liquor - Added 10/8/26
        add(new FluidInfo.Builder("white_liquor_gallium", 0xA1a6abbc));
        // Low Concentration Rare Earth Slurry - Added 10/8/26
        add(new FluidInfo.Builder("rare_earth_slurry_low", 0xA1a98430));
        // Rhodium Precipitate - Added 10/8/26
        add(new FluidInfo.Builder("rhodium_precipitate", 0xA1554c44));
        // Formic Acid Mixture - Added 10/8/26
        add(new FluidInfo.Builder("mixture_formic_acid", 0xA16c822c));
        // Raw Natural Gas - Added 10/8/26
        add(new FluidInfo.Builder("natural_gas_raw", 0xA1ccf066));
        // Monazite Sludge - Added 11/11/26
        add(new FluidInfo.Builder("sludge_monazite", 0xA633c22));
        // Cerite Sludge - Added 11/11/26
        add(new FluidInfo.Builder("sludge_cerite", 0xA17780a2));
        // Allanite Sludge - Added 11/11/26
        add(new FluidInfo.Builder("sludge_allanite", 0xA1fcaf69));
        // Bastnäsite Sludge - Added 11/11/26
        add(new FluidInfo.Builder("sludge_bastnasite", 0xA1571e38));
        // Xenotime Sludge - Added 11/11/26
        add(new FluidInfo.Builder("sludge_xenotime", 0xA14a3c2a));
        // Adulterated Chorus Juice - Added 11/22/26
        add(new FluidInfo.Builder("chorus_juice_adulterated", 0xA1bc3fcf));
        // Liquid Slack Wax - Added 11/23/26
        add(new FluidInfo.Builder("slack_wax", 0xA19c7d48));
        // Dissolved Slack Wax - Added 11/23/26
        add(new FluidInfo.Builder("slack_wax_dissolved", 0xA1878d5e));
        // Unrefined Residue Wax - Added 11/23/26
        add(new FluidInfo.Builder("residue_wax_unrefined", 0xA14e5331));


    }

    public static List<ItemInfo.Bucket> buckets = new ArrayList<>();

    public static void init(){
        NyagiBits_Bytes.LOGGER.info("Registering Fluids");
        populateList();
    }


}