package com.giabao.vietnamesecultures.client.model;

import net.minecraft.client.model.*;
import net.minecraft.util.Identifier;

public class DepToOngFlyingModel {
    public static final net.minecraft.client.render.entity.model.EntityModelLayer LAYER_LOCATION =
            new net.minecraft.client.render.entity.model.EntityModelLayer(
                    Identifier.of("vietnamese-cultures", "dep_to_ong_flying"),
                    "main"
            );

    public final ModelPart root;

    public DepToOngFlyingModel(ModelPart root) {
        this.root = root;
    }

    public static TexturedModelData getTexturedModelData() {
        ModelData data = new ModelData();
        ModelPartData root = data.getRoot();

        // Đế dép
        root.addChild("sole",
                ModelPartBuilder.create()
                        .uv(0, 0)
                        .cuboid(-4.0F, -0.5F, -7.0F, 8.0F, 1.0F, 14.0F),
                ModelTransform.NONE);

        // Quai dép (nằm TRÊN đế)
        root.addChild("strap",
                ModelPartBuilder.create()
                        .uv(0, 16)
                        .cuboid(-3.0F, 0.5F, -2.0F, 6.0F, 1.0F, 5.0F),
                ModelTransform.NONE);

        return TexturedModelData.of(data, 32, 32);
    }
}