package com.example.mixin;

import net.fabricmc.loader.FabricLoader;
import net.fabricmc.loader.impl.FabricLoaderImpl;
import net.minecraft.stat.Stats;
import net.minecraft.stat.achievement.Achievements;
import net.minecraft.world.World;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(Achievements.class)
public class WorldMixin {
    @Inject(method = "init", at=@At("HEAD"))
    private static void onInit(CallbackInfo ci) {
        System.out.println("Hello from Achievements init!");
    }
}
