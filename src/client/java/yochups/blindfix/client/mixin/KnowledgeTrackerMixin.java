package yochups.blindfix.client.mixin;

import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(targets = "com.blindmod.KnowledgeTracker", remap = false)
public class KnowledgeTrackerMixin {
	@Inject(method = "isKnown", at = @At("HEAD"), cancellable = true)
	private static void showItemsWhenSightlessIsDisabled(CallbackInfoReturnable<Boolean> cir) {
		if (!BlindRendererAccessor.sightlessInventoryFix$isEnabled()) {
			cir.setReturnValue(true);
		}
	}
}
