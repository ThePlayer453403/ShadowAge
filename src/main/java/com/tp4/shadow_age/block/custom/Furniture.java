package com.tp4.shadow_age.block.custom;

import com.mojang.serialization.MapCodec;
import net.minecraft.block.AbstractBlock;
import net.minecraft.block.BlockState;
import net.minecraft.block.HorizontalFacingBlock;
import net.minecraft.block.ShapeContext;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.shape.VoxelShape;
import net.minecraft.util.shape.VoxelShapes;
import net.minecraft.world.BlockView;

public class Furniture extends HorizontalFacingBlock {
    public final float minX;
    public final float minY;
    public final float minZ;
    public final float maxX;
    public final float maxY;
    public final float maxZ;
    public Furniture(Settings settings, float minX, float minY, float minZ, float maxX, float maxY, float maxZ) {
        super(settings.nonOpaque());
        this.minX = minX/16;
        this.minY = minY/16;
        this.minZ = minZ/16;
        this.maxX = maxX/16;
        this.maxY = maxY/16;
        this.maxZ = maxZ/16;
    }

    protected VoxelShape getOutlineShape(BlockState state, BlockView world, BlockPos pos, ShapeContext context) {
        return VoxelShapes.cuboid(minX, minY, minZ, maxX, maxY, maxZ);
    }

    @Override
    protected MapCodec<? extends HorizontalFacingBlock> getCodec() {
        return null;
    }
}
