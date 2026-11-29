package com.companion.jenny.init;

import com.companion.jenny.JennyCompanion;
import com.companion.jenny.entity.EntityCompanion;
import net.minecraft.util.ResourceLocation;
import net.minecraftforge.fml.common.registry.EntityRegistry;

public final class ModEntities {
    private static int entityId = 0;
    private ModEntities() {}

    public static void registerEntities() {
        EntityRegistry.registerModEntity(
            new ResourceLocation(JennyCompanion.MODID, "companion"),
            EntityCompanion.class,
            "companion",
            entityId++,
            JennyCompanion.instance,
            64,
            3,
            true
        );
    }
}
