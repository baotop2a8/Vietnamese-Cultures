package com.giabao.vietnamesecultures.client.model;

import net.minecraft.client.model.*;
import net.minecraft.client.render.entity.model.BipedEntityModel;
import net.minecraft.client.render.entity.model.EntityModelLayer;
import net.minecraft.client.render.entity.state.BipedEntityRenderState;
import net.minecraft.util.Identifier;

public class NonLaModel extends BipedEntityModel<BipedEntityRenderState> {
    public static final EntityModelLayer LAYER_LOCATION =
            new EntityModelLayer(Identifier.of("vietnamese-cultures", "non_la"), "main");

    public NonLaModel(ModelPart root) {
        super(root);
    }

    public static TexturedModelData getTexturedModelData() {
        ModelData modelData = BipedEntityModel.getModelData(Dilation.NONE, 0.0F);
        ModelPartData root = modelData.getRoot();

        // Chóp Nón Lá 5 tầng + 2 sợi quai nón từ file Blockbench của bạn
        ModelPartData head = root.addChild("head", ModelPartBuilder.create()
                .uv(0, 0).cuboid(-8.0F, -9.0F, -8.0F, 16.0F, 1.0F, 16.0F, new Dilation(0.0F))
                .uv(0, 17).cuboid(-6.0F, -11.0F, -6.0F, 12.0F, 2.0F, 12.0F, new Dilation(0.0F))
                .uv(0, 31).cuboid(-4.0F, -12.0F, -4.0F, 8.0F, 1.0F, 8.0F, new Dilation(0.0F))
                .uv(32, 31).cuboid(-2.0F, -14.0F, -2.0F, 4.0F, 2.0F, 4.0F, new Dilation(0.0F))
                .uv(0, 40).cuboid(-1.0F, -15.0F, -1.0F, 2.0F, 1.0F, 2.0F, new Dilation(0.0F))
                .uv(32, 37).cuboid(-5.0F, -8.0F, 0.0F, 1.0F, 7.0F, 1.0F, new Dilation(0.0F))
                .uv(36, 37).cuboid(4.0F, -8.0F, 0.0F, 1.0F, 7.0F, 1.0F, new Dilation(0.0F))
                .uv(0, 48).cuboid(-5.0F, -1.0F, -5.0F, 1.0F, 1.0F, 5.0F, new Dilation(0.0F))
                .uv(0, 48).cuboid(4.0F, -1.0F, -5.0F, 1.0F, 1.0F, 5.0F, new Dilation(0.0F))
                .uv(0, 48).cuboid(-4.0F, -1.0F, -5.0F, 8.0F, 1.0F, 1.0F, new Dilation(0.0F)),
                ModelTransform.origin(0.0F, 0.0F, 0.0F));

        head.addChild("hat", ModelPartBuilder.create(), ModelTransform.NONE);

        return TexturedModelData.of(modelData, 64, 64);
    }
}
