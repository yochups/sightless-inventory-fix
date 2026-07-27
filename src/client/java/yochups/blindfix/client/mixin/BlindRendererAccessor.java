package yochups.blindfix.client.mixin;

import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;

@Mixin(targets = "com.blindmod.BlindRenderer", remap = false)
public interface BlindRendererAccessor {
	@Accessor(value = "enabled", remap = false)
	static boolean sightlessInventoryFix$isEnabled() {
		throw new AssertionError();
	}
}
