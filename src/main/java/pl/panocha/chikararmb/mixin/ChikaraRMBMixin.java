
package pl.panocha.chikararmb.mixin;

import com.mojang.blaze3d.platform.InputConstants;
import net.minecraft.client.Minecraft;
import net.minecraft.client.Options;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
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

    @Unique
    private static final InputConstants.Key RMB =
            InputConstants.Type.MOUSE.getOrCreate(
                    InputConstants.MOUSE_BUTTON_RIGHT
            );

    @Unique
    private int counter;

    @Unique
    private boolean chikararmb$wasHeld;

    @Inject(method = "handleKeybinds", at = @At("HEAD"))
    private void chikararmb$removeRightClickDelay(CallbackInfo ci) {

        boolean isBoundToRMB =
                this.options.keyUse.matches(RMB);

        boolean isHeld =
                isBoundToRMB && this.options.keyUse.isDown();

        if (isHeld) {

            if (!chikararmb$wasHeld) {
                counter = 0;
            }

            this.rightClickDelay = switch (counter++) {
                case 0 -> 4;
                case 1, 2 -> 2;
                case 3 -> 1;
                default -> 0;
            };

        } else {
            counter = 0;
        }

        chikararmb$wasHeld = isHeld;
    }
}
