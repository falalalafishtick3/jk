package com.companion.jenny.entity;

import com.companion.jenny.dialogue.DialogueManager;
import com.companion.jenny.items.GiftItem;
import net.minecraft.entity.EntityCreature;
import net.minecraft.entity.SharedMonsterAttributes;
import net.minecraft.entity.ai.EntityAIWander;
import net.minecraft.entity.ai.EntityAIWatchClosest;
import net.minecraft.entity.ai.EntityAILookIdle;
import net.minecraft.entity.ai.EntityAISwimming;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.item.ItemStack;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.util.EnumHand;
import net.minecraft.world.World;

public class EntityCompanion extends EntityCreature {
    private int affection = 0;

    public EntityCompanion(World world) {
        super(world);
        setSize(0.6F, 1.8F);
        setCustomNameTag("Companion");
        setAlwaysRenderNameTag(true);
    }

    @Override
    protected void initEntityAI() {
        tasks.addTask(0, new EntityAISwimming(this));
        tasks.addTask(5, new EntityAIWander(this, 0.8D));
        tasks.addTask(6, new EntityAIWatchClosest(this, EntityPlayer.class, 8.0F));
        tasks.addTask(7, new EntityAILookIdle(this));
    }

    @Override
    protected void applyEntityAttributes() {
        super.applyEntityAttributes();
        getEntityAttribute(SharedMonsterAttributes.MAX_HEALTH).setBaseValue(20.0D);
        getEntityAttribute(SharedMonsterAttributes.MOVEMENT_SPEED).setBaseValue(0.28D);
    }

    @Override
    public boolean processInteract(EntityPlayer player, EnumHand hand) {
        ItemStack held = player.getHeldItem(hand);
        if (!held.isEmpty() && held.getItem() instanceof GiftItem) {
            if (!world.isRemote) {
                affection = Math.min(100, affection + 10);
                if (!player.capabilities.isCreativeMode) held.shrink(1);
                DialogueManager.happy(player);
            }
            return true;
        }

        if (!world.isRemote) {
            DialogueManager.greet(player);
            player.sendMessage(new net.minecraft.util.text.TextComponentString(
                "Affection: " + affection + "/100"
            ));
        }
        return true;
    }

    public int getAffection() {
        return affection;
    }

    @Override
    public void writeEntityToNBT(NBTTagCompound compound) {
        super.writeEntityToNBT(compound);
        compound.setInteger("Affection", affection);
    }

    @Override
    public void readEntityFromNBT(NBTTagCompound compound) {
        super.readEntityFromNBT(compound);
        affection = compound.getInteger("Affection");
    }
}
