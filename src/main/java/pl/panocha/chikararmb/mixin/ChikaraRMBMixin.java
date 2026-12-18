
package pl.panocha.chikararmb.mixin;

import com.mojang.blaze3d.platform.InputConstants;
import net.minecraft.client.Minecraft;
import net.minecraft.client.Options;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(Minecraft.class)
public abstract class ChikaraRMBMixin {

    @Shadow
    private int rightClickDelay;

    @Shadow
    @Final
    public Options options;

    @Inject(method = "handleKeybinds", at = @At("HEAD"))
    private void chikararmb$removeRightClickDelay(CallbackInfo ci) {

        InputConstants.Key RMB =
                InputConstants.Type.MOUSE.getOrCreate(
                        InputConstants.MOUSE_BUTTON_RIGHT
                );

        boolean isBoundToRMB =
                this.options.keyUse.matches(RMB);

        boolean isHeld =
                this.options.keyUse.isDown();

        if (isBoundToRMB && isHeld) {
            this.rightClickDelay = 0;
        }
    }
}
