package com.giabao.vietnamesecultures.client.model;

import net.minecraft.client.model.*;
import net.minecraft.client.render.entity.model.BipedEntityModel;
import net.minecraft.client.render.entity.model.EntityModelLayer;
import net.minecraft.client.render.entity.state.BipedEntityRenderState;
import net.minecraft.util.Identifier;

public class DepToOngModel extends BipedEntityModel<BipedEntityRenderState> {
    public static final EntityModelLayer LAYER_LOCATION =
            new EntityModelLayer(Identifier.of("vietnamese-cultures", "dep_to_ong"), "main");

    public DepToOngModel(ModelPart root) {
        super(root);
    }

    public static TexturedModelData getTexturedModelData() {
        ModelData modelData = BipedEntityModel.getModelData(Dilation.NONE, 0.0F);
        ModelPartData root = modelData.getRoot();

        // Chiếc dép bên chân trái (đế dép 4x1x5 + quai tổ ong 4x1x2)
        root.addChild("left_leg", ModelPartBuilder.create()
                .uv(0, 0).cuboid(-2.0F, 11.2F, -3.0F, 4.0F, 1.0F, 5.0F, new Dilation(0.25F))
                .uv(0, 6).cuboid(-2.0F, 10.2F, -2.5F, 4.0F, 1.0F, 2.0F, new Dilation(0.28F)),
                ModelTransform.origin(1.9F, 12.0F, 0.0F));

        // Chiếc dép bên chân phải
        root.addChild("right_leg", ModelPartBuilder.create()
                .uv(0, 0).cuboid(-2.0F, 11.2F, -3.0F, 4.0F, 1.0F, 5.0F, new Dilation(0.25F))
                .uv(0, 6).cuboid(-2.0F, 10.2F, -2.5F, 4.0F, 1.0F, 2.0F, new Dilation(0.28F)),
                ModelTransform.origin(-1.9F, 12.0F, 0.0F));

        return TexturedModelData.of(modelData, 32, 32);
    }
}
