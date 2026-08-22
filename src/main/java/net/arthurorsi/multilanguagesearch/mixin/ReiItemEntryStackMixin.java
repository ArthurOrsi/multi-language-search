package net.arthurorsi.multilanguagesearch.mixin;

import net.arthurorsi.multilanguagesearch.client.MultiLanguageSearchIndex;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.ItemStack;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

import java.util.Collection;

@Mixin(targets = "me.shedaniel.rei.impl.ItemEntryStack", remap = false)
public abstract class ReiItemEntryStackMixin {
    @Shadow(remap = false)
    private ItemStack itemStack;

    @Inject(method = "asFormattedText", at = @At("RETURN"), cancellable = true, remap = false)
    private void multi_language_search$appendLanguageTerms(CallbackInfoReturnable<Component> cir) {
        Collection<String> terms = MultiLanguageSearchIndex.termsFor(this.itemStack);
        if (terms.isEmpty()) {
            return;
        }

        Component base = cir.getReturnValue();
        cir.setReturnValue(Component.literal(base.getString() + " " + String.join(" ", terms)));
    }
}
