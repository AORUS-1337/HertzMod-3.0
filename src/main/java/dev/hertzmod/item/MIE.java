package dev.hertzmod.item;

import dev.hertzmod.ModState;
import net.minecraft.entity.effect.StatusEffectInstance;
import net.minecraft.entity.effect.StatusEffects;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.util.Hand;
import net.minecraft.util.TypedActionResult;
import net.minecraft.world.World;

public class MIE extends Item {

    public MIE(Settings settings) {
        super(settings);
    }

    @Override
    public TypedActionResult<ItemStack> use(World world, PlayerEntity user, Hand hand) {

        ItemStack stack = user.getStackInHand(hand);

        if (!ModState.effectsEnabled) {
            return TypedActionResult.pass(stack);
        }

        if (!world.isClient) {
            user.addStatusEffect(
                    new StatusEffectInstance(StatusEffects.SPEED, 350, 1)
            );
            user.addStatusEffect(
                    new StatusEffectInstance(StatusEffects.HASTE, 1000, 1)// 急迫 II
            );
            user.getItemCooldownManager().set(stack.getItem(), 60);
            stack.decrement(1);
        }
        world.playSound(
                null,
                user.getBlockPos(),
                net.minecraft.sound.SoundEvents.ENTITY_PLAYER_LEVELUP,
                net.minecraft.sound.SoundCategory.PLAYERS,
                1.0f,
                1.0f
        );

        return TypedActionResult.success(stack, world.isClient());
    }}