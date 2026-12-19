package fuzs.sneakycurses.common.client;

import com.mojang.renderpearl.api.pipeline.RenderPipeline;
import fuzs.puzzleslib.common.api.client.core.v1.ClientModConstructor;
import fuzs.puzzleslib.common.api.client.core.v1.context.RenderPipelinesContext;
import fuzs.puzzleslib.common.api.client.event.v1.entity.ClientEntityEvents;
import fuzs.puzzleslib.common.api.client.event.v1.gui.ItemTooltipCallback;
import fuzs.puzzleslib.common.api.client.event.v1.gui.ScreenEvents;
import fuzs.puzzleslib.common.api.client.event.v1.renderer.ExtractEntityRenderStateCallback;
import fuzs.puzzleslib.common.api.core.v1.context.PackRepositorySourcesContext;
import fuzs.puzzleslib.common.api.resources.v2.PackResourcesBuilder;
import fuzs.sneakycurses.common.SneakyCurses;
import fuzs.sneakycurses.common.client.handler.ItemTooltipHandler;
import fuzs.sneakycurses.common.client.handler.TridentGlintHandler;
import fuzs.sneakycurses.common.client.packs.TransformingPackResources;
import fuzs.sneakycurses.common.client.renderer.rendertype.ModRenderTypes;
import net.minecraft.client.gui.screens.Screen;

public class SneakyCursesClient implements ClientModConstructor {

    @Override
    public void onConstructMod() {
        registerEventHandlers();
    }

    private static void registerEventHandlers() {
        ItemTooltipCallback.EVENT.register(ItemTooltipHandler::onItemTooltip);
        ScreenEvents.afterInit(Screen.class).register(ItemTooltipHandler::onAfterInit);
        ClientEntityEvents.LOAD.register(TridentGlintHandler::onEntityLoad);
        ExtractEntityRenderStateCallback.EVENT.register(TridentGlintHandler::onExtractEntityRenderState);
    }

    @Override
    public void onAddResourcePackFinders(PackRepositorySourcesContext context) {
        context.registerRepositorySource(PackResourcesBuilder.client(SneakyCurses.id("grayscale_glint"),
                TransformingPackResources::new).fixedPosition(true).hidden(true).buildRepositorySource());
    }

    @Override
    public void onRegisterRenderPipelines(RenderPipelinesContext context) {
        for (RenderPipeline renderPipeline : ModRenderTypes.getCursedPipelines()) {
            context.registerPipeline(renderPipeline);
        }

        context.registerOitPipelineSet(ModRenderTypes.CURSED_OIT_ITEM_GLINT);
        context.registerOitPipelineSet(ModRenderTypes.CURSED_OIT_ITEM_GLINT_SPECIAL);
    }
}
