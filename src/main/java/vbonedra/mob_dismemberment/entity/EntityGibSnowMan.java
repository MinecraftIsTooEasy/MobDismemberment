package vbonedra.mob_dismemberment.entity;

import net.minecraft.Entity;
import net.minecraft.EntityLivingBase;
import net.minecraft.World;

public class EntityGibSnowMan extends EntityGibBase {
    public EntityGibSnowMan(World world) {
        super(world);
    }

    public EntityGibSnowMan(World world, EntityLivingBase gibParent, int gibType, Entity explosion_source) {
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
            this.setSize(0.5F, 0.5F);
            this.rotationYaw = gibParent.rotationYaw;
            startY += 1.3D;
        } else if (gibType == 1) {
            // middle body
            this.setSize(0.6F, 0.6F);
            startY += 0.75D;
        } else if (gibType == 2) {
            // bottom body
            this.setSize(0.75F, 0.75F);
            startY += 0.05D;
        } else if (gibType == 3) {
            // right hand
            this.setSize(0.5F, 0.25F);
            double localX = 0.5D;
            startX += localX * cos;
            startZ += localX * sin;
            startY += 0.9D;
        } else {
            // left hand (gibType == 4)
            this.setSize(0.5F, 0.25F);
            double localX = -0.5D;
            startX += localX * cos;
            startZ += localX * sin;
            startY += 0.9D;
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