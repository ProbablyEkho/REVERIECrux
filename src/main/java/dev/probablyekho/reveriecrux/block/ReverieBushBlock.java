package dev.probablyekho.reveriecrux.block;

import com.mojang.serialization.MapCodec;
import net.minecraft.core.BlockPos;
import net.minecraft.tags.ItemTags;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.BushBlock;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.shapes.CollisionContext;
import net.minecraft.world.phys.shapes.EntityCollisionContext;
import net.minecraft.world.phys.shapes.Shapes;
import net.minecraft.world.phys.shapes.VoxelShape;

public class ReverieBushBlock extends BushBlock {
    private static final VoxelShape SHAPE = Block.box(0, 0, 0, 16, 12, 16);

    protected ReverieBushBlock(Properties properties) {
        super(properties);
    }

    @Override
    protected MapCodec<? extends BushBlock> codec() {
        return simpleCodec(ReverieBushBlock::new);
    }

    @Override
    protected VoxelShape getShape(final BlockState state, final BlockGetter level, final BlockPos pos, final CollisionContext context) {
        if (context == CollisionContext.empty()) {
            return SHAPE;
        }
        else if (context instanceof EntityCollisionContext entityContext) {
            if (entityContext.getEntity() instanceof LivingEntity livingEntity) {
                if (livingEntity.getMainHandItem().is(ItemTags.HOES)) {
                    return SHAPE;
                }
            }
        }
        return Shapes.empty();
    }
}
