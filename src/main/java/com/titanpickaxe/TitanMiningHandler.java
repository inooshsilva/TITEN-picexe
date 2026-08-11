package com.titanpickaxe;

import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraftforge.event.level.BlockEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;

public class TitanMiningHandler {

    @SubscribeEvent
    public void onBlockBreak(BlockEvent.BreakEvent event) {
        if (!(event.getLevel() instanceof ServerLevel level)) {
            return;
        }

        ItemStack held = event.getPlayer().getMainHandItem();
        if (!TitanPickaxeMod.isTitanPickaxe(held)) {
            return;
        }

        BlockPos center = event.getPos();

        // 10x10 horizontal square: 4 blocks to one side and 5 to the other.
        for (int dx = -4; dx <= 5; dx++) {
            for (int dz = -4; dz <= 5; dz++) {
                BlockPos target = center.offset(dx, 0, dz);

                if (target.equals(center)) {
                    continue;
                }

                BlockState state = level.getBlockState(target);

                // Don't attempt to break air or unbreakable blocks.
                if (state.isAir() || state.getDestroySpeed(level, target) < 0) {
                    continue;
                }

                // Respect the tool's normal harvest check.
                if (!state.canHarvestBlock(level, target, event.getPlayer())) {
                    continue;
                }

                level.destroyBlock(target, true, event.getPlayer());
                held.hurtAndBreak(1, event.getPlayer(),
                        player -> player.broadcastBreakEvent(player.getUsedItemHand()));

                if (held.isEmpty()) {
                    return;
                }
            }
        }
    }
}
