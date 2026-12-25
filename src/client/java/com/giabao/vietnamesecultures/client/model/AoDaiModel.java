package com.giabao.vietnamesecultures.client.model;

import net.minecraft.client.model.*;
import net.minecraft.client.render.entity.model.BipedEntityModel;
import net.minecraft.client.render.entity.model.EntityModelLayer;
import net.minecraft.client.render.entity.state.BipedEntityRenderState;
import net.minecraft.util.Identifier;
import net.minecraft.util.math.MathHelper;

public class AoDaiModel extends BipedEntityModel<BipedEntityRenderState> {
    public static final EntityModelLayer LAYER_LOCATION =
            new EntityModelLayer(Identifier.of("vietnamese-cultures", "ao_dai"), "main");

    private final ModelPart taSau;
    private final ModelPart taTruoc;

    public AoDaiModel(ModelPart root) {
        super(root);
        this.taSau = this.body.getChild("ta_sau_r1");
        this.taTruoc = this.body.getChild("ta_truoc_r1");
    }

    public static TexturedModelData getTexturedModelData() {
        ModelData modelData = BipedEntityModel.getModelData(Dilation.NONE, 0.0F);
        ModelPartData root = modelData.getRoot();

        // 1. Thân áo ôm gọn (Dilation 0.25F vừa đủ che skin, không bị cồng kềnh) + Cổ áo đứng 1.5px
        ModelPartData body = root.addChild("body", ModelPartBuilder.create()
                .uv(0, 0).cuboid(-4.0F, 0.0F, -2.0F, 8.0F, 12.0F, 4.0F, new Dilation(0.26F))
                .uv(16, 32).cuboid(-4.0F, -1.5F, -2.0F, 8.0F, 1.5F, 4.0F, new Dilation(0.28F)),
                ModelTransform.origin(0.0F, 0.0F, 0.0F));

        // 2. Hai tà áo rủ mềm từ eo (y=12) xuống bắp chân (dài 10px), ép mỏng sát thân
        body.addChild("ta_sau_r1", ModelPartBuilder.create()
                .uv(16, 38).cuboid(-4.0F, 0.0F, 0.0F, 8.0F, 10.0F, 1.0F, new Dilation(0.2F, 0.0F, -0.35F)),
                ModelTransform.of(0.0F, 12.0F, 2.0F, 0.06F, 0.0F, 0.0F));

        body.addChild("ta_truoc_r1", ModelPartBuilder.create()
                .uv(32, 16).cuboid(-4.0F, 0.0F, -1.0F, 8.0F, 10.0F, 1.0F, new Dilation(0.2F, 0.0F, -0.35F)),
                ModelTransform.of(0.0F, 12.0F, -2.0F, -0.06F, 0.0F, 0.0F));

        // 3. Tay áo dài chuẩn khớp vai trái/phải của nhân vật Minecraft
        root.addChild("left_arm", ModelPartBuilder.create()
                .uv(0, 16).cuboid(-1.0F, -2.0F, -2.0F, 4.0F, 12.0F, 4.0F, new Dilation(0.25F)),
                ModelTransform.origin(5.0F, 2.0F, 0.0F));

        root.addChild("right_arm", ModelPartBuilder.create()
                .uv(16, 16).cuboid(-3.0F, -2.0F, -2.0F, 4.0F, 12.0F, 4.0F, new Dilation(0.25F)),
                ModelTransform.origin(-5.0F, 2.0F, 0.0F));

        // 4. Quần lụa suông ống
        root.addChild("left_leg", ModelPartBuilder.create()
                .uv(24, 0).cuboid(-2.0F, 0.0F, -2.0F, 4.0F, 12.0F, 4.0F, new Dilation(0.22F)),
                ModelTransform.origin(1.9F, 12.0F, 0.0F));

        root.addChild("right_leg", ModelPartBuilder.create()
                .uv(0, 32).cuboid(-2.0F, 0.0F, -2.0F, 4.0F, 12.0F, 4.0F, new Dilation(0.22F)),
                ModelTransform.origin(-1.9F, 12.0F, 0.0F));

        return TexturedModelData.of(modelData, 64, 64);
    }

    @Override
    public void setAngles(BipedEntityRenderState state) {
        super.setAngles(state);
        float tocDoChay = Math.abs(MathHelper.cos(state.limbSwingAnimationProgress * 0.6662F) * 0.45F * state.limbSwingAmplitude);
        this.taTruoc.pitch = -0.06F - tocDoChay;
        this.taSau.pitch = 0.06F + tocDoChay;
    }
}
