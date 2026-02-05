package org.firsttry.firsttry;

import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.entity.item.ItemEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.CropBlock;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraftforge.event.entity.player.PlayerInteractEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;

import java.util.List;

@Mod.EventBusSubscriber(bus = Mod.EventBusSubscriber.Bus.FORGE)
public class RightClickHarvest {

    @SubscribeEvent
    public static void onRightClickBlock(PlayerInteractEvent.RightClickBlock event) {
        Level level = event.getLevel();
        BlockPos pos = event.getPos();
        BlockState state = level.getBlockState(pos);
        Player player = event.getEntity();
        Block block = state.getBlock();

        // Проверяем, является ли блок растением
        if (isHarvestableCrop(block, state)) {

            event.setCanceled(true);

            InteractionHand hand = event.getHand();

            if (player instanceof ServerPlayer serverPlayer) {
                // Используем метод swing для серверного игрока
                serverPlayer.swing(hand, true); // true = отправляет пакет клиенту
            }
            else {
                player.swing(hand);
            }
            // Только на серверной стороне
            if (!level.isClientSide()) {
                harvestCrop(level, pos, state, player, hand);
            }
        }
    }
    private static boolean isHarvestableCrop(Block block, BlockState state) {
        // Проверяем различные типы растений
        if (block instanceof CropBlock cropBlock) {
            return cropBlock.isMaxAge(state);
        }

        return false;
    }
    private static void harvestCrop(Level level, BlockPos pos, BlockState state, Player player, InteractionHand hand) {
        Block block = state.getBlock();

        // Получаем дроп с учетом инструмента (если в руке мотыга)
        ItemStack tool = player.getItemInHand(hand);
        List<ItemStack> drops = Block.getDrops(
                state,
                (ServerLevel) level,
                pos,
                level.getBlockEntity(pos),
                player,
                tool
        );

        // Сбрасываем предметы в мир
        for (ItemStack drop : drops) {
            if (!drop.isEmpty()) {
                ItemEntity itemEntity = new ItemEntity(
                        level,
                        pos.getX() + 0.5,
                        pos.getY() + 0.5,
                        pos.getZ() + 0.5,
                        drop
                );
                level.addFreshEntity(itemEntity);
            }
        }

        // Возвращаем растение на начальную стадию
        if (block instanceof CropBlock cropBlock) {
            level.setBlock(pos, cropBlock.getStateForAge(0), 3);
        }

        // Воспроизводим звук сбора урожая, если включено в конфиге
        level.playSound(
                null,
                pos,
                SoundEvents.CROP_BREAK,
                SoundSource.BLOCKS,
                1.0F,
                1.0F
        );
    }

}
