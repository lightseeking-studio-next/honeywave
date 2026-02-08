package lsk.lsk.honeywave;

import net.neoforged.neoforge.common.ModConfigSpec;

public class Config {
    private static final ModConfigSpec.Builder BUILDER = new ModConfigSpec.Builder();

    public static final ModConfigSpec.BooleanValue MILK_REMOVES_EFFECTS = BUILDER
            .comment("Whether milk removes all potion effects (true) or keeps them (false)")
            .define("milkRemovesEffects", false);

    static final ModConfigSpec SPEC = BUILDER.build();
}