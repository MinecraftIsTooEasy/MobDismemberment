package vbonedra.mob_dismemberment.entity;

import net.minecraft.Entity;
import net.minecraft.EntityLivingBase;
import net.minecraft.World;

public class EntityGibIronGolem extends EntityGibBase {
    public EntityGibIronGolem(World world) {
        super(world);
    }

    public EntityGibIronGolem(World world, EntityLivingBase gibParent, int gibType, Entity explosion_source) {
        super(world, gibParent, gibType, explosion_source, 0.25F, 0.25F, 0.0D);
        double startX = gibParent.posX;
        double startY = gibParent.boundingBox.minY;
        double startZ = gibParent.posZ;
        float yawOffset = gibParent.renderYawOffset;
        double mathYaw = Math.toRadians(yawOffset);
        double cos = Math.cos(mathYaw);
        double sin = Math.sin(mathYaw);

        if (gibType == 0) {
            // head
            this.setSize(0.5F, 0.65F);
            this.rotationYaw = gibParent.rotationYaw;
            startY += 2.2D;
        } else if (gibType == 1) {
            // nose
            this.setSize(0.2F, 0.2F);
            this.rotationYaw = gibParent.rotationYaw;
            double localZ = -0.35D;
            startX -= localZ * sin;
            startZ += localZ * cos;
            startY += 2.1D;
        } else if (gibType == 2) {
            // upper torso
            this.setSize(1.15F, 0.75F);
            startY += 1.5D;
        } else if (gibType == 3) {
            // lower torso
            this.setSize(0.65F, 0.4F);
            startY += 0.95D;
        } else if (gibType == 4) {
            // right arm
            this.setSize(0.3F, 1.9F);
            double localX = 0.75D;
            startX += localX * cos;
            startZ += localX * sin;
            startY += 1.2D;
        } else if (gibType == 5) {
            // left arm
            this.setSize(0.3F, 1.9F);
            double localX = -0.75D;
            startX += localX * cos;
            startZ += localX * sin;
            startY += 1.2D;
        } else if (gibType == 6) {
            // right leg
            this.setSize(0.35F, 1.0F);
            double localX = 0.25D;
            startX += localX * cos;
            startZ += localX * sin;
            startY += 0.5D;
        } else {
            // left leg (gibType == 7)
            this.setSize(0.35F, 1.0F);
            double localX = -0.25D;
            startX += localX * cos;
            startZ += localX * sin;
            startY += 0.5D;
        }

        this.setPosition(startX, startY, startZ);
        this.setLocationAndAngles(startX, startY, startZ, this.rotationYaw, this.rotationPitch);
        this.prevPosX = this.posX;
        this.prevPosY = this.posY;
        this.prevPosZ = this.posZ;
        this.prevRotationYaw = this.rotationYaw;
        this.prevRotationPitch = this.rotationPitch;
    }
}