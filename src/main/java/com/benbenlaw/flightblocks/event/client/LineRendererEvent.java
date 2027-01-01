package com.benbenlaw.flightblocks.event.client;

import com.benbenlaw.flightblocks.FlightBlocks;
import com.benbenlaw.flightblocks.block.entity.FlightBlockEntity;
import com.benbenlaw.flightblocks.block.entity.renderer.ClientRenderState;
import net.minecraft.client.renderer.rendertype.RenderTypes;
import net.minecraft.core.BlockPos;
import net.minecraft.util.ARGB;
import net.minecraft.util.context.ContextKey;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;
import net.minecraft.world.phys.shapes.Shapes;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.client.event.ExtractLevelRenderStateEvent;
import net.neoforged.neoforge.client.event.SubmitCustomGeometryEvent;

@EventBusSubscriber(modid = FlightBlocks.MOD_ID, value = Dist.CLIENT)
public class LineRendererEvent {

    private static final ContextKey<AABB> FLIGHT_AREA =
            new ContextKey<>(FlightBlocks.rl("flight_area"));

    @SubscribeEvent
    public static void onExtractLevelRenderState(ExtractLevelRenderStateEvent event) {
        BlockPos pos = ClientRenderState.get();
        if (pos == null) return;

        BlockEntity be = event.getLevel().getBlockEntity(pos);
        if (!(be instanceof FlightBlockEntity flightBlock)) return;

        // Relative to the camera, which is the space the geometry is submitted in
        Vec3 cam = event.getCamera().position();
        event.getRenderState().setRenderData(FLIGHT_AREA, flightBlock.createArea().move(-cam.x, -cam.y, -cam.z));
    }

    @SubscribeEvent
    public static void onSubmitCustomGeometry(SubmitCustomGeometryEvent event) {
        AABB area = event.getLevelRenderState().getRenderData(FLIGHT_AREA);
        if (area == null) return;

        event.getSubmitNodeCollector().submitShapeOutline(event.getPoseStack(), Shapes.create(area),
                RenderTypes.lines(), ARGB.colorFromFloat(0.4F, 1, 1, 0), 2f, true);
    }
}
