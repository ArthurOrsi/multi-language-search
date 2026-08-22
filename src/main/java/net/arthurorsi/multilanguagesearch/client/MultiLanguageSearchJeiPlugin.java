package net.arthurorsi.multilanguagesearch.client;

import mezz.jei.api.IModPlugin;
import mezz.jei.api.JeiPlugin;
import mezz.jei.api.registration.IIngredientAliasRegistration;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.Identifier;
import net.minecraft.world.item.Item;

import java.util.Collection;

@JeiPlugin
public final class MultiLanguageSearchJeiPlugin implements IModPlugin {
    private static final Identifier UID = Identifier.fromNamespaceAndPath("multi_language_search", "jei");

    @Override
    public Identifier getPluginUid() {
        return UID;
    }

    @Override
    public void registerIngredientAliases(IIngredientAliasRegistration registration) {
        BuiltInRegistries.ITEM.stream().forEach(item -> addAliases(registration, item));
    }

    private static void addAliases(IIngredientAliasRegistration registration, Item item) {
        Collection<String> aliases = MultiLanguageSearchIndex.termsFor(item);
        if (!aliases.isEmpty()) {
            registration.addAliases(item, aliases);
        }
    }
}
