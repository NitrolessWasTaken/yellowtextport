package net.nitroless.yellowtext.mixin;

import net.minecraft.client.gui.components.PlainTextButton;
import net.minecraft.util.FastColor;
import net.nitroless.yellowtext.Config;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.ModifyArg;

@Mixin(PlainTextButton.class)
public class PlainTextButtonMixin {
    @ModifyArg(method = "renderWidget", index = 4, at = @At(
        value = "INVOKE",
        target = "Lnet/minecraft/client/gui/GuiGraphics;drawString(Lnet/minecraft/client/gui/Font;Lnet/minecraft/network/chat/Component;III)I"
    ))
    private int RenderWidgetRecolor(int color){
        PlainTextButton self = (PlainTextButton) (Object) this;
        if (self.isHoveredOrFocused()) {
            return FastColor.ARGB32.color(Config.colorRed,Config.colorGreen,Config.colorBlue);
        }
        return color;
    }
    // fuuuuuck bro i thought this was responsible for texts on buttons
    // but it turns out its the FUCKING MOJANG COPYRIGHT BUTTON THING
    // half an hour wasted 🥀
    // but idgaf im keeping it
}
