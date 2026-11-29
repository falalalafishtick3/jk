package com.companion.jenny;

import com.companion.jenny.init.ModEntities;
import com.companion.jenny.items.ModItems;
import net.minecraft.item.Item;
import net.minecraftforge.event.RegistryEvent;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.common.SidedProxy;
import net.minecraftforge.fml.common.event.FMLPreInitializationEvent;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;

@Mod(
    modid = JennyCompanion.MODID,
    name = JennyCompanion.NAME,
    version = JennyCompanion.VERSION,
    acceptedMinecraftVersions = "[1.12.2]"
)
public class JennyCompanion {
    public static final String MODID = "jennycompanion";
    public static final String NAME = "Jenny-style Companion Mod";
    public static final String VERSION = "1.1.0";

    @Mod.Instance(MODID)
    public static JennyCompanion instance;

    @SidedProxy(
        clientSide = "com.companion.jenny.ClientProxy",
        serverSide = "com.companion.jenny.CommonProxy"
    )
    public static CommonProxy proxy;

    @Mod.EventHandler
    public void preInit(FMLPreInitializationEvent event) {
        ModEntities.registerEntities();
        proxy.preInit();
    }

    @Mod.EventBusSubscriber(modid = MODID)
    public static class RegistryHandler {
        @SubscribeEvent
        public static void registerItems(RegistryEvent.Register<Item> event) {
            event.getRegistry().register(ModItems.ROSE);
        }
    }
}
