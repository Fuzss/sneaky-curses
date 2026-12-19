package fuzs.sneakycurses.common.init;

import com.mojang.serialization.MapCodec;
import net.minecraft.core.Holder;
import net.minecraft.core.component.DataComponentType;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.util.Unit;

public class ModDataComponentTypes {
    public static final Holder.Reference<DataComponentType<Unit>> REVEAL_CURSES = ModRegistry.REGISTRIES.registerDataComponentType(
            "curses_revealed",
            (DataComponentType.Builder<Unit> builder) -> builder.persistent(MapCodec.unitCodec(Unit.INSTANCE))
                    .networkSynchronized(StreamCodec.unit(Unit.INSTANCE)));

    public static void bootstrap() {
        // NO-OP
    }
}
