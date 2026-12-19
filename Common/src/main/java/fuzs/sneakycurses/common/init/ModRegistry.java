package fuzs.sneakycurses.common.init;

import fuzs.puzzleslib.common.api.init.v4.registrar.RegistryManager;
import fuzs.sneakycurses.common.SneakyCurses;

public class ModRegistry {
    static final RegistryManager REGISTRIES = RegistryManager.from(SneakyCurses.MOD_ID);

    public static void bootstrap() {
        ModDataComponentTypes.bootstrap();
    }
}
