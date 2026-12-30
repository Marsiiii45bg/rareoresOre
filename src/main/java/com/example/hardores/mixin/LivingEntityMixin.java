package com.example.hardores.mixin;

import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityType;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.damage.DamageSource;
import net.minecraft.entity.passive.IronGolemEntity;
import net.minecraft.item.Items;
import net.minecraft.world.World;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(LivingEntity.class)
public abstract class LivingEntityMixin extends Entity {

    public LivingEntityMixin(EntityType<?> type, World world) {
        super(type, world);
    }

    @Inject(method = "dropLoot", at = @At("HEAD"), cancellable = true)
    private void hardores$nerfIronGolemDrops(DamageSource damageSource, boolean causedByPlayer, CallbackInfo ci) {
        if ((Object) this instanceof IronGolemEntity) {
            if (!this.getWorld().isClient) {
                int ironCount = this.random.nextInt(3);
                for (int i = 0; i < ironCount; i++) {
                    this.dropItem(Items.IRON_INGOT);
                }
                int poppyCount = this.random.nextInt(3);
                for (int i = 0; i < poppyCount; i++) {
                    this.dropItem(Items.POPPY);
                }
            }
            ci.cancel();
        }
    }
}
