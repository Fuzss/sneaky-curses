package fuzs.sneakycurses.common.data.client;

import fuzs.puzzleslib.common.api.client.data.v3.language.AbstractLanguageProvider;
import fuzs.puzzleslib.common.api.data.v3.core.DataProviderContext;
import fuzs.sneakycurses.common.handler.CurseRevealHandler;

public class ModLanguageProvider extends AbstractLanguageProvider {

    public ModLanguageProvider(DataProviderContext context) {
        super(context);
    }

    @Override
    public void addTranslations() {
        this.add(CurseRevealHandler.KEY_ITEM_CURSES_REVEALED, "Curses revealed for %s...");
    }
}
