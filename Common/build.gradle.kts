plugins {
    id("fuzs.multiloader.multiloader-convention-plugins-common")
}

dependencies {
    modCompileOnlyApi(sharedLibs.puzzleslib.common)
}

multiloader {
    mixins {
        clientMixin(
            "EquipmentLayerRendererMixin",
            "ItemFeatureRendererMixin",
            "ItemFeatureRendererSubmitMixin",
            "LayerRenderStateMixin",
            "ModelFeatureRendererMixin",
            "ModelWrapperMixin",
            "ShieldSpecialRendererMixin",
            "ThrownTridentRendererMixin"
        )
    }
}
