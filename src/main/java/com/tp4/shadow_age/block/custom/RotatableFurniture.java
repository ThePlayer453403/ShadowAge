package com.tp4.shadow_age.block.custom;

import net.minecraft.block.*;
import net.minecraft.item.ItemPlacementContext;
import net.minecraft.state.StateManager;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.shape.VoxelShape;
import net.minecraft.util.shape.VoxelShapes;
import net.minecraft.world.BlockView;

public class RotatableFurniture extends Furniture {
    public RotatableFurniture(Settings settings, float minX, float minY, float minZ, float maxX, float maxY, float maxZ) {
        super(settings, minX, minY, minZ, maxX, maxY, maxZ);
    }

    @Override
    protected void appendProperties(StateManager.Builder<Block, BlockState> builder) {
        builder.add(FACING);
    }

    @Override
    public BlockState getPlacementState(ItemPlacementContext ctx) {
        return this.getDefaultState().with(FACING, ctx.getHorizontalPlayerFacing().getOpposite());
    }

    @Override
    protected VoxelShape getOutlineShape(BlockState state, BlockView world, BlockPos pos, ShapeContext context) {
        VoxelShape shape = VoxelShapes.empty();
        switch (state.get(FACING)) {
            case EAST -> shape = VoxelShapes.cuboid(1-maxZ, minY, minX, 1-minZ, maxY, maxX);
            case SOUTH -> shape = VoxelShapes.cuboid(1-maxX, minY, 1-maxZ, 1-minX, maxY, 1-minZ);
            case WEST -> shape = VoxelShapes.cuboid(minZ, minY, 1-maxX, maxZ, maxY, 1-minX);
            case NORTH -> shape = VoxelShapes.cuboid(minX, minY, minZ, maxX, maxY, maxZ);
        }
        return shape;
    }
}
