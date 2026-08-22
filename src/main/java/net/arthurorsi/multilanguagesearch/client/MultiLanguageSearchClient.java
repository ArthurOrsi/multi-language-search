package net.arthurorsi.multilanguagesearch.client;

import net.fabricmc.api.ClientModInitializer;

public final class MultiLanguageSearchClient implements ClientModInitializer {
    @Override
    public void onInitializeClient() {
        MultiLanguageSearchIndex.invalidate();
    }
}
