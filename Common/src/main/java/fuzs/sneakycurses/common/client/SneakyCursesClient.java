package fuzs.sneakycurses.common.client;

import fuzs.puzzleslib.common.api.client.core.v1.ClientModConstructor;
import fuzs.puzzleslib.common.api.client.core.v2.context.RenderPipelinesContext;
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
import fuzs.sneakycurses.common.client.renderer.pipeline.ModRenderPipelines;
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
        context.registerPipeline(ModRenderPipelines.CURSED_ARMOR_GLINT_PIPELINE);
        context.registerPipeline(ModRenderPipelines.CURSED_ENTITY_GLINT_PIPELINE);
        context.registerPipeline(ModRenderPipelines.CURSED_GLINT_PIPELINE);
        context.registerPipeline(ModRenderPipelines.CURSED_ITEM_CUTOUT_GLINT_PIPELINE);
        context.registerPipeline(ModRenderPipelines.CURSED_ITEM_CUTOUT_GLINT_SPECIAL_PIPELINE);
        context.registerOitPipeline(ModRenderPipelines::cursedItemTranslucentGlintPipeline);
        context.registerOitPipeline(ModRenderPipelines::cursedItemTranslucentGlintSpecialPipeline);
    }
}
