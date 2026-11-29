package com.companion.jenny.client.model;

import net.minecraft.client.model.ModelBiped;
import net.minecraft.client.model.ModelRenderer;

/**
 * A vanilla-compatible 64x64 biped with extra voxel hair and clothing layers.
 * All added parts are children of the normal biped parts, so head and body
 * rotations stay aligned with the standard walking animation.
 */
public class ModelCompanion extends ModelBiped {
    private final ModelRenderer hairCap;
    private final ModelRenderer hairFringe;
    private final ModelRenderer hairBack;
    private final ModelRenderer hairLeft;
    private final ModelRenderer hairRight;
    private final ModelRenderer leftRibbon;
    private final ModelRenderer rightRibbon;
    private final ModelRenderer tunic;
    private final ModelRenderer skirt;

    public ModelCompanion() {
        super(0.0F, 0.0F, 64, 64);

        // Blonde voxel hairstyle. These pieces follow head rotation.
        hairCap = new ModelRenderer(this, 32, 0);
        hairCap.addBox(-4.5F, -9.0F, -4.5F, 9, 3, 9, 0.15F);
        bipedHead.addChild(hairCap);

        hairFringe = new ModelRenderer(this, 32, 12);
        hairFringe.addBox(-4.0F, -7.0F, -4.65F, 8, 3, 1, 0.08F);
        bipedHead.addChild(hairFringe);

        hairBack = new ModelRenderer(this, 32, 20);
        hairBack.addBox(-4.0F, -5.0F, 2.5F, 8, 9, 3, 0.12F);
        bipedHead.addChild(hairBack);

        hairLeft = new ModelRenderer(this, 48, 20);
        hairLeft.addBox(3.2F, -5.0F, -2.5F, 2, 8, 4, 0.08F);
        bipedHead.addChild(hairLeft);

        hairRight = new ModelRenderer(this, 48, 20);
        hairRight.addBox(-5.2F, -5.0F, -2.5F, 2, 8, 4, 0.08F);
        bipedHead.addChild(hairRight);

        leftRibbon = new ModelRenderer(this, 56, 0);
        leftRibbon.addBox(3.5F, -3.0F, -2.0F, 2, 2, 2, 0.05F);
        bipedHead.addChild(leftRibbon);

        rightRibbon = new ModelRenderer(this, 56, 0);
        rightRibbon.addBox(-5.5F, -3.0F, -2.0F, 2, 2, 2, 0.05F);
        bipedHead.addChild(rightRibbon);

        // Light tunic and short outer skirt are attached to the torso.
        tunic = new ModelRenderer(this, 0, 32);
        tunic.addBox(-4.15F, 0.0F, -2.15F, 8, 12, 4, 0.12F);
        bipedBody.addChild(tunic);

        skirt = new ModelRenderer(this, 24, 32);
        skirt.addBox(-4.5F, 8.0F, -2.6F, 9, 4, 5, 0.12F);
        bipedBody.addChild(skirt);
    }
}
