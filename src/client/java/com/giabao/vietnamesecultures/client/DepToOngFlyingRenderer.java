package com.giabao.vietnamesecultures.client;

import com.giabao.vietnamesecultures.entity.DepToOngProjectile;
import com.giabao.vietnamesecultures.client.model.DepToOngFlyingModel;

import net.minecraft.client.render.OverlayTexture;
import net.minecraft.client.render.RenderLayers;
import net.minecraft.client.render.command.OrderedRenderCommandQueue;
import net.minecraft.client.render.entity.EntityRenderer;
import net.minecraft.client.render.entity.EntityRendererFactory;
import net.minecraft.client.render.entity.state.EntityRenderState;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.util.Identifier;
import net.minecraft.util.math.RotationAxis;

public class DepToOngFlyingRenderer
        extends EntityRenderer<DepToOngProjectile, DepToOngFlyingRenderer.DepState> {

    public static class DepState extends EntityRenderState {
        public float yaw;
        public float pitch;
    }

    private static final Identifier TEXTURE =
            Identifier.of("vietnamese-cultures", "textures/models/armor/dep_to_ong.png");

    private final DepToOngFlyingModel model;

    public DepToOngFlyingRenderer(EntityRendererFactory.Context context) {
        super(context);
        this.model = new DepToOngFlyingModel(
                context.getPart(DepToOngFlyingModel.LAYER_LOCATION)
        );
        this.shadowRadius = 0.15F;
    }

    @Override
    public DepState createRenderState() {
        return new DepState();
    }

    @Override
    public void updateRenderState(DepToOngProjectile entity, DepState state, float tickProgress) {
        super.updateRenderState(entity, state, tickProgress);
        state.yaw = entity.getLerpedYaw(tickProgress);
        state.pitch = entity.getLerpedPitch(tickProgress);
    }

    @Override
    public void render(
            DepState state,
            MatrixStack matrices,
            OrderedRenderCommandQueue queue,
            net.minecraft.client.render.state.CameraRenderState cameraState
    ) {
        matrices.push();

        matrices.translate(0.0F, 0.125F, 0.0F);
        matrices.multiply(RotationAxis.POSITIVE_Y.rotationDegrees(180.0F - state.yaw));
        matrices.multiply(RotationAxis.POSITIVE_X.rotationDegrees(-state.pitch));
        matrices.scale(0.65F, 0.65F, 0.65F);

        queue.submitModelPart(
                model.root,
                matrices,
                RenderLayers.entityCutout(TEXTURE),
                15728880,
                OverlayTexture.DEFAULT_UV,
                null
        );

        matrices.pop();

        super.render(state, matrices, queue, cameraState);
    }
}