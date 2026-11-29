package net.nitroless.yellowtext.mixin;

import net.minecraft.client.gui.components.AbstractButton;
import net.minecraft.client.gui.components.AbstractWidget;
import net.minecraft.util.FastColor;
import net.nitroless.yellowtext.Config;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(AbstractWidget.class)
public abstract class AbstractWidgetMixin {
    @Shadow
    public boolean active;

    @Shadow
    public abstract boolean isHoveredOrFocused();

    @Inject(method = "getFGColor", at = @At("RETURN"), cancellable = true)
    private void getFGColorButCustom (CallbackInfoReturnable<Integer> cir) {
        if ((Object)this instanceof AbstractButton && this.active && this.isHoveredOrFocused()) {
            cir.setReturnValue(FastColor.ARGB32.color(Config.colorRed, Config.colorGreen, Config.colorBlue));
        }
    }
}
