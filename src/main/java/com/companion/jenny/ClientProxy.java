package com.companion.jenny;

import com.companion.jenny.entity.EntityCompanion;
import com.companion.jenny.items.ModItems;
import com.companion.jenny.client.model.ModelCompanion;
import net.minecraft.client.renderer.block.model.ModelResourceLocation;
import net.minecraft.client.renderer.entity.RenderBiped;
import net.minecraft.client.renderer.entity.RenderManager;
import net.minecraftforge.client.event.ModelRegistryEvent;
import net.minecraftforge.client.model.ModelLoader;
import net.minecraftforge.common.MinecraftForge;
import net.minecraftforge.fml.client.registry.RenderingRegistry;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;

public class ClientProxy extends CommonProxy {
    @Override
    public void preInit() {
        RenderingRegistry.registerEntityRenderingHandler(
            EntityCompanion.class,
            (RenderManager manager) -> new RenderBiped<EntityCompanion>(
                manager, new ModelCompanion(), 0.35F
            ) {
                @Override
                protected net.minecraft.util.ResourceLocation getEntityTexture(
                    EntityCompanion entity
                ) {
                    return new net.minecraft.util.ResourceLocation(
                        JennyCompanion.MODID, "textures/entity/companion.png"
                    );
                }
            }
        );
        MinecraftForge.EVENT_BUS.register(this);
    }

    @SubscribeEvent
    public void registerModels(ModelRegistryEvent event) {
        ModelLoader.setCustomModelResourceLocation(
            ModItems.ROSE, 0,
            new ModelResourceLocation(ModItems.ROSE.getRegistryName(), "inventory")
        );
    }
}
