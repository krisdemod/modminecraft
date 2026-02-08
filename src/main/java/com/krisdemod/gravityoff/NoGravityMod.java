package com.krisdemod.gravityoff;

import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.client.event.InputEvent;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.event.lifecycle.FMLClientSetupEvent;
import net.minecraftforge.fml.javafxmod.FXModLanguageProvider;
import net.minecraftforge.api.distmarker.OnlyIn;
import net.minecraftforge.event.entity.living.LivingEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraft.client.Minecraft;
import net.minecraft.world.entity.player.Player;

@Mod("gravityoff")
public class NoGravityMod {
    public static final String MOD_ID = "gravityoff";

    public NoGravityMod() {
    }
}

@Mod.EventBusSubscriber(modid = NoGravityMod.MOD_ID, bus = Mod.EventBusSubscriber.Bus.FORGE)
class NoGravityHandler {
    private static boolean noGravityEnabled = false;

    @SubscribeEvent
    public static void onPlayerTick(LivingEvent.LivingTickEvent event) {
        if (event.getEntity() instanceof Player player && !player.level().isClientSide) {
            if (noGravityEnabled) {
                player.setNoGravity(true);
            }
        }
    }

    @SubscribeEvent
    @OnlyIn(Dist.CLIENT)
    public static void onKeyInput(InputEvent.KeyInputEvent event) {
        Minecraft minecraft = Minecraft.getInstance();
        Player player = minecraft.player;
        
        if (player != null && event.getKey() == 71 && event.getAction() == 1) { // G key pressed
            noGravityEnabled = !noGravityEnabled;
            minecraft.gui.getChat().addMessage(
                net.minecraft.network.chat.Component.literal(
                    noGravityEnabled ? "§aGravity OFF" : "§cGravity ON"
                )
            );
        }
    }
}