plugins {
    id("fuzs.multiloader.multiloader-convention-plugins-common")
}

dependencies {
    modCompileOnlyApi(sharedLibs.puzzleslib.common)
}

multiloader {
    mixins {
        clientMixin(
            "CuboidItemModelWrapperMixin",
            "EquipmentLayerRendererMixin",
            "ItemFeatureRendererMixin",
            "ItemFeatureRendererSubmitMixin",
            "LayerRenderStateMixin",
            "RenderTypeMixin",
            "ShieldSpecialRendererMixin",
            "SpecialModelWrapperMixin",
            "ThrownTridentRendererMixin",
            "TridentSpecialRendererMixin"
        )
    }
}
