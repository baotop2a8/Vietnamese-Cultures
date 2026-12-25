
package com.giabao.vietnamesecultures.client;

import com.giabao.vietnamesecultures.ModBlocks;
import com.giabao.vietnamesecultures.ModEntities;
import com.giabao.vietnamesecultures.ModItems;

import com.giabao.vietnamesecultures.client.model.AoDaiModel;
import com.giabao.vietnamesecultures.client.model.DepToOngModel;
import com.giabao.vietnamesecultures.client.model.DepToOngFlyingModel;
import com.giabao.vietnamesecultures.client.model.NonLaModel;

import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.rendering.v1.ArmorRenderer;
import net.fabricmc.fabric.api.client.rendering.v1.BlockRenderLayerMap;
import net.fabricmc.fabric.api.client.rendering.v1.EntityModelLayerRegistry;
import net.minecraft.client.render.entity.EntityRendererFactories;

import net.minecraft.client.MinecraftClient;
import net.minecraft.client.render.BlockRenderLayer;
import net.minecraft.client.render.OverlayTexture;
import net.minecraft.client.render.RenderLayers;
import net.minecraft.entity.EquipmentSlot;
import net.minecraft.registry.Registries;
import net.minecraft.util.Identifier;

public class VietnameseCulturesClient implements ClientModInitializer {

    private static AoDaiModel aoDaiModel;
    private static NonLaModel nonLaModel;
    private static DepToOngModel depToOngModel;

    @Override
    public void onInitializeClient() {

        // =====================================
        // DEP TO ONG BAY 3D
        // =====================================

        EntityModelLayerRegistry.registerModelLayer(
                DepToOngFlyingModel.LAYER_LOCATION,
                DepToOngFlyingModel::getTexturedModelData
        );

        EntityRendererFactories.register(
                ModEntities.DEP_TO_ONG_PROJECTILE,
                DepToOngFlyingRenderer::new
        );

        // =====================================
        // BLOCK RENDER LAYERS
        // =====================================

        BlockRenderLayerMap.putBlock(ModBlocks.LUA_NUOC, BlockRenderLayer.CUTOUT);
        BlockRenderLayerMap.putBlock(ModBlocks.CAY_CA_PHE, BlockRenderLayer.CUTOUT);
        BlockRenderLayerMap.putBlock(ModBlocks.CAY_HANH_LA, BlockRenderLayer.CUTOUT);
        BlockRenderLayerMap.putBlock(ModBlocks.CAY_HANH_TIM, BlockRenderLayer.CUTOUT);
        BlockRenderLayerMap.putBlock(ModBlocks.CAY_HE, BlockRenderLayer.CUTOUT);
        BlockRenderLayerMap.putBlock(ModBlocks.CAY_OT, BlockRenderLayer.CUTOUT);
        BlockRenderLayerMap.putBlock(ModBlocks.CAY_TIEU, BlockRenderLayer.CUTOUT);
        BlockRenderLayerMap.putBlock(ModBlocks.CAY_TOI, BlockRenderLayer.CUTOUT);

        // =====================================
        // ARMOR MODEL LAYERS
        // =====================================

        EntityModelLayerRegistry.registerModelLayer(
                AoDaiModel.LAYER_LOCATION,
                AoDaiModel::getTexturedModelData
        );

        EntityModelLayerRegistry.registerModelLayer(
                NonLaModel.LAYER_LOCATION,
                NonLaModel::getTexturedModelData
        );

        EntityModelLayerRegistry.registerModelLayer(
                DepToOngModel.LAYER_LOCATION,
                DepToOngModel::getTexturedModelData
        );

        // =====================================
        // NON LA RENDERER
        // =====================================

        ArmorRenderer.register((matrices, queue, stack, state, slot, light, contextModel) -> {

            if (nonLaModel == null) {
                nonLaModel = new NonLaModel(
                        MinecraftClient.getInstance()
                                .getLoadedEntityModels()
                                .getModelPart(NonLaModel.LAYER_LOCATION)
                );
            }

            Identifier tex = Identifier.of(
                    "vietnamese-cultures",
                    "textures/models/armor/non_la.png"
            );

            nonLaModel.setVisible(false);

            if (slot == EquipmentSlot.HEAD) {
                nonLaModel.head.visible = true;
            }

            ArmorRenderer.submitTransformCopyingModel(
                    contextModel,
                    state,
                    nonLaModel,
                    state,
                    true,
                    queue,
                    matrices,
                    RenderLayers.armorCutoutNoCull(tex),
                    light,
                    OverlayTexture.DEFAULT_UV,
                    state.outlineColor,
                    null
            );

        }, ModItems.NON_LA);

        // =====================================
        // DEP TO ONG ARMOR RENDERER
        // =====================================

        ArmorRenderer.register((matrices, queue, stack, state, slot, light, contextModel) -> {

            if (depToOngModel == null) {
                depToOngModel = new DepToOngModel(
                        MinecraftClient.getInstance()
                                .getLoadedEntityModels()
                                .getModelPart(DepToOngModel.LAYER_LOCATION)
                );
            }

            Identifier tex = Identifier.of(
                    "vietnamese-cultures",
                    "textures/models/armor/dep_to_ong.png"
            );

            depToOngModel.setVisible(false);

            if (slot == EquipmentSlot.FEET) {
                depToOngModel.leftLeg.visible = true;
                depToOngModel.rightLeg.visible = true;
            }

            ArmorRenderer.submitTransformCopyingModel(
                    contextModel,
                    state,
                    depToOngModel,
                    state,
                    true,
                    queue,
                    matrices,
                    RenderLayers.armorCutoutNoCull(tex),
                    light,
                    OverlayTexture.DEFAULT_UV,
                    state.outlineColor,
                    null
            );

        }, ModItems.DEP_TO_ONG);

        // =====================================
        // AO DAI RENDERER
        // =====================================

        ArmorRenderer.register((matrices, queue, stack, state, slot, light, contextModel) -> {

            if (aoDaiModel == null) {
                aoDaiModel = new AoDaiModel(
                        MinecraftClient.getInstance()
                                .getLoadedEntityModels()
                                .getModelPart(AoDaiModel.LAYER_LOCATION)
                );
            }

            String itemName = Registries.ITEM
                    .getId(stack.getItem())
                    .getPath();

            Identifier tex = Identifier.of(
                    "vietnamese-cultures",
                    "textures/models/armor/" + itemName + ".png"
            );

            aoDaiModel.setVisible(false);

            if (slot == EquipmentSlot.CHEST) {
                aoDaiModel.body.visible = true;
                aoDaiModel.leftArm.visible = true;
                aoDaiModel.rightArm.visible = true;
                aoDaiModel.leftLeg.visible = true;
                aoDaiModel.rightLeg.visible = true;
            }

            ArmorRenderer.submitTransformCopyingModel(
                    contextModel,
                    state,
                    aoDaiModel,
                    state,
                    true,
                    queue,
                    matrices,
                    RenderLayers.armorCutoutNoCull(tex),
                    light,
                    OverlayTexture.DEFAULT_UV,
                    state.outlineColor,
                    null
            );

        },
                ModItems.AO_DAI_TRANG,
                ModItems.AO_DAI_DO,
                ModItems.AO_DAI_DO_TUOI,
                ModItems.AO_DAI_CAM,
                ModItems.AO_DAI_VANG,
                ModItems.AO_DAI_XANH_LA_MA,
                ModItems.AO_DAI_XANH_LA,
                ModItems.AO_DAI_LUC_LAM,
                ModItems.AO_DAI_XANH_NUOC_BIEN_NHAT,
                ModItems.AO_DAI_XANH_NUOC_BIEN,
                ModItems.AO_DAI_TIM,
                ModItems.AO_DAI_HONG,
                ModItems.AO_DAI_NAU,
                ModItems.AO_DAI_DEN,
                ModItems.AO_DAI_XAM,
                ModItems.AO_DAI_XAM_NHAT
        );
    }
}
