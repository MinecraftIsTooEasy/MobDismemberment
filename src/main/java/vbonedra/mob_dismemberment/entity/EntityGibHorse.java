package vbonedra.mob_dismemberment.entity;

import net.minecraft.Entity;
import net.minecraft.EntityHorse;
import net.minecraft.EntityLivingBase;
import net.minecraft.World;

public class EntityGibHorse extends EntityGibBase {
    public EntityGibHorse(World world) {
        super(world);
    }

    public EntityGibHorse(World world, EntityLivingBase gibParent, int gibType, Entity explosion_source) {
        super(world, gibParent, gibType, explosion_source, 0.25F, 0.25F, 0.0D);
        double startX = gibParent.posX;
        double startY = gibParent.boundingBox.minY;
        double startZ = gibParent.posZ;
        float yawOffset = gibParent.renderYawOffset;
        double mathYaw = Math.toRadians(yawOffset);
        double cos = Math.cos(mathYaw);
        double sin = Math.sin(mathYaw);

        float scale = 1.0F;
        if (gibParent instanceof EntityHorse horse) {
            int ht = horse.getHorseType();
            if (ht == 1) {
                scale = 0.87F;
            } else if (ht == 2) {
                scale = 0.92F;
            }
        }

        float width;
        float height;
        double mx;
        double my;
        double mz;

        if (gibType == 0) {
            // horseHead
            width = 0.5F; height = 0.5F;
            mx = 0.0D; my = -3.495D; mz = -12.018D;
        } else if (gibType == 1) {
            // horseNeck (with mane)
            width = 1.0F; height = 0.75F;
            mx = 0.0D; my = 0.575D; mz = -9.668D;
        } else if (gibType == 2) {
            // horseBody
            width = 1.0F; height = 0.7F;
            mx = 0.0D; my = 8.0D; mz = 2.0D;
        } else if (gibType == 3) {
            // horseTailBase
            width = 0.15F; height = 0.15F;
            mx = 0.0D; my = 4.359D; mz = 14.634D;
        } else if (gibType == 4) {
            // horseTailMiddle
            width = 0.2F; height = 0.25F;
            mx = 0.0D; my = 8.891D; mz = 16.747D;
        } else if (gibType == 5) {
            // horseTailTip
            width = 0.2F; height = 0.25F;
            mx = 0.0D; my = 14.905D; mz = 18.565D;
        } else if (gibType == 6) {
            // horseBackLeftLeg
            width = 0.35F; height = 1.05F;
            mx = 3.5D; my = 15.55D; mz = 11.0D;
        } else if (gibType == 7) {
            // horseBackRightLeg
            width = 0.35F; height = 1.05F;
            mx = -3.5D; my = 15.55D; mz = 11.0D;
        } else if (gibType == 8) {
            // horseFrontLeftLeg
            width = 0.3F; height = 1.0F;
            mx = 3.6D; my = 16.05D; mz = -8.1D;
        } else {
            // horseFrontRightLeg
            width = 0.3F; height = 1.0F;
            mx = -3.6D; my = 16.05D; mz = -8.1D;
        }

        this.setSize(width, height);
        this.rotationYaw = gibParent.renderYawOffset;

        double localX = scale * mx * 0.0625D;
        double localZ = -scale * mz * 0.0625D;
        double offsetY = scale * (1.5D - my * 0.0625D) - height * 0.5D;

        startX += localX * cos - localZ * sin;
        startZ += localX * sin + localZ * cos;
        startY += offsetY;

        this.setPosition(startX, startY, startZ);
        this.setLocationAndAngles(startX, startY, startZ, this.rotationYaw, this.rotationPitch);
        this.prevPosX = this.posX;
        this.prevPosY = this.posY;
        this.prevPosZ = this.posZ;
        this.prevRotationYaw = this.rotationYaw;
        this.prevRotationPitch = this.rotationPitch;
    }
}