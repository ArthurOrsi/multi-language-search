package net.arthurorsi.multilanguagesearch.mixin;

import net.arthurorsi.multilanguagesearch.client.MultiLanguageSearchIndex;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.TooltipFlag;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

import java.util.Collection;
import java.util.List;
import java.util.stream.Stream;

@Mixin(net.minecraft.client.multiplayer.SessionSearchTrees.class)
public abstract class SessionSearchTreesMixin {
    @Inject(method = "getTooltipLines", at = @At("HEAD"), cancellable = true)
    private static void multi_language_search$getTooltipLines(
            Stream<ItemStack> stacks,
            Item.TooltipContext context,
            TooltipFlag flag,
            CallbackInfoReturnable<Stream<String>> cir
    ) {
        List<ItemStack> items = stacks.toList();
        Stream<String> vanilla = items.stream()
                .map(stack -> stack.getTooltipLines(context, null, flag))
                .flatMap(Collection::stream)
                .map(Component::getString)
                .filter(text -> !text.isBlank());
        Stream<String> multilingual = items.stream()
                .map(MultiLanguageSearchIndex::termsFor)
                .flatMap(Collection::stream)
                .filter(text -> !text.isBlank());

        cir.setReturnValue(Stream.concat(vanilla, multilingual).distinct());
    }
}
