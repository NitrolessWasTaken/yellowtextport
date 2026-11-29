package net.nitroless.yellowtext.mixin;

import net.minecraft.client.gui.components.AbstractSliderButton;
import net.minecraft.util.FastColor;
import net.nitroless.yellowtext.Config;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.ModifyArg;

// third time's the charm......
@Mixin(AbstractSliderButton.class)
public class AbstractSliderButtonMixin {
    @ModifyArg(method = "renderWidget", index = 3, at = @At(
            value = "INVOKE",
            target = "Lnet/minecraft/client/gui/components/AbstractSliderButton;renderScrollingString(Lnet/minecraft/client/gui/GuiGraphics;Lnet/minecraft/client/gui/Font;II)V"))
    private int sliderRecolorReadyToKMS(int color) {
        AbstractSliderButton self = (AbstractSliderButton) (Object) this;
        // welcome to EVIL coding 😈😈😈😈

        // ok so this might not even be necessary
        // i just thought an optical illusion was a bug
        // and i was furiously trying everything to fix it
        // but im not changing it back lmao
        int alpha = color & 0xFF000000;
        int myAwesomeColor = FastColor.ARGB32.color(0, Config.colorRed,Config.colorGreen,Config.colorBlue);
        if (self.isHoveredOrFocused()) {
            return myAwesomeColor | alpha;
        }
        return color;
    }


}
