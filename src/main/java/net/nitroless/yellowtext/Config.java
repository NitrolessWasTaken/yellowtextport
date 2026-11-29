package net.nitroless.yellowtext;

import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.fml.event.config.ModConfigEvent;
import net.neoforged.neoforge.common.ModConfigSpec;

// An example config class. This is not required, but it's a good idea to have one to keep your config organized.
// Demonstrates how to use Neo's config APIs
@EventBusSubscriber(modid = Yellowtext.MODID)
public class Config {
    private static final ModConfigSpec.Builder BUILDER = new ModConfigSpec.Builder();

    private static final ModConfigSpec.IntValue RED = BUILDER.comment("Red value for text color").defineInRange("colorRed", 252, 0, 255);
    private static final ModConfigSpec.IntValue GREEN = BUILDER.comment("Green value for text color").defineInRange("colorGreen", 252, 0, 255);
    private static final ModConfigSpec.IntValue BLUE = BUILDER.comment("Blue value for text color").defineInRange("colorBlue", 158, 0, 255);

    static final ModConfigSpec SPEC = BUILDER.build();

    public static int colorRed;
    public static int colorGreen;
    public static int colorBlue;

    @SubscribeEvent
    static void onLoad(final ModConfigEvent event) {
        colorRed = RED.get();
        colorBlue = BLUE.get();
        colorGreen = GREEN.get();
    }
}
