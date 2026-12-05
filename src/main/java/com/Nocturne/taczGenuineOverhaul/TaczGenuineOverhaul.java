package com.Nocturne.taczGenuineOverhaul;

import com.mojang.logging.LogUtils;
import net.minecraftforge.common.MinecraftForge;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.event.lifecycle.FMLCommonSetupEvent;
import net.minecraftforge.fml.javafmlmod.FMLJavaModLoadingContext;
import org.slf4j.Logger;
import

@Mod(TaczGenuineOverhaul.MODID)
public class TaczGenuineOverhaul {
    public static final String MODID = "taczGenuineOverhaul";
    private static final Logger LOGGER = LogUtils.getLogger();

    public TaczGenuineOverhaul(FMLJavaModLoadingContext context) {
        var modEventBus = context.getModEventBus();
        modEventBus.addListener(this::commonSetup);

        // 注册服务器事件（后面写伤害逻辑都在这里）
        MinecraftForge.EVENT_BUS.register(this);
    }

    private void commonSetup(final FMLCommonSetupEvent event) {
        LOGGER.info("TACZ Genuine Overhaul 正在加载真实伤害管线...");
    }
}