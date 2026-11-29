package com.companion.jenny.items;

import com.companion.jenny.JennyCompanion;

public final class ModItems {
    public static final GiftItem ROSE = (GiftItem) new GiftItem()
        .setRegistryName(JennyCompanion.MODID, "rose")
        .setTranslationKey(JennyCompanion.MODID + ".rose");

    private ModItems() {}
}
