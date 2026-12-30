package com.example.hardores.mixin;

import net.minecraft.block.Block;
import net.minecraft.block.Blocks;
import net.minecraft.util.math.random.Random;
import net.minecraft.world.gen.feature.OreFeature;
import net.minecraft.world.gen.feature.OreFeatureConfig;
import net.minecraft.world.gen.feature.ScatteredOreFeature;
import net.minecraft.world.gen.feature.util.FeatureContext;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin({OreFeature.class, ScatteredOreFeature.class})
public class OreFeatureMixin {

    @Inject(method = "generate", at = @At("HEAD"), cancellable = true)
    private void hardores$reduceOreGeneration(FeatureContext<OreFeatureConfig> context, CallbackInfoReturnable<Boolean> cir) {
        OreFeatureConfig config = context.getConfig();
        Random random = context.getRandom();

        for (OreFeatureConfig.Target target : config.targets) {
            Block block = target.state.getBlock();

            if (block == Blocks.DIAMOND_ORE || block == Blocks.DEEPSLATE_DIAMOND_ORE) {
                if (random.nextFloat() >= 0.25f) {
                    cir.setReturnValue(false);
                }
                return;
            }

            if (block == Blocks.IRON_ORE || block == Blocks.DEEPSLATE_IRON_ORE) {
                if (random.nextFloat() >= 0.20f) {
                    cir.setReturnValue(false);
                }
                return;
            }

            if (block == Blocks.GOLD_ORE || block == Blocks.DEEPSLATE_GOLD_ORE) {
                if (random.nextFloat() >= 0.20f) {
                    cir.setReturnValue(false);
                }
                return;
            }

            if (block == Blocks.COAL_ORE || block == Blocks.DEEPSLATE_COAL_ORE) {
                if (random.nextFloat() >= 0.65f) {
                    cir.setReturnValue(false);
                }
                return;
            }

            if (block == Blocks.EMERALD_ORE || block == Blocks.DEEPSLATE_EMERALD_ORE) {
                if (random.nextFloat() >= 0.40f) {
                    cir.setReturnValue(false);
                }
                return;
            }
        }
    }
}
