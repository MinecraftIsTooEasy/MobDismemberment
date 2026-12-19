package vbonedra.mob_dismemberment.entity;

import net.minecraft.Entity;
import net.minecraft.EntityLivingBase;
import net.minecraft.World;

public class EntityGibWither extends EntityGibBase {
    public EntityGibWither(World world) {
        super(world);
    }

    public EntityGibWither(World world, EntityLivingBase gibParent, int gibType, Entity explosion_source) {
        super(world, gibParent, gibType, explosion_source, 0.25F, 0.25F, 0.0D);
        double startX = gibParent.posX;
        double startY = gibParent.boundingBox.minY;
        double startZ = gibParent.posZ;
        float yawOffset = gibParent.renderYawOffset;
        double mathYaw = Math.toRadians(yawOffset);
        double cos = Math.cos(mathYaw);
        double sin = Math.sin(mathYaw);

        if (gibType == 0) {
            // witherMainHead
            this.setSize(1.0F, 1.0F);
            this.rotationYaw = gibParent.rotationYaw;
            startY += 2.5D;
        } else if (gibType == 1) {
            // witherSideHeadA
            this.setSize(0.75F, 0.75F);
            this.rotationYaw = gibParent.rotationYaw;
            double localX = -1.125D;
            startX += localX * cos;
            startZ += localX * sin;
            startY += 2.25D;
        } else if (gibType == 2) {
            // witherSideHeadB
            this.setSize(0.75F, 0.75F);
            this.rotationYaw = gibParent.rotationYaw;
            double localX = 1.125D;
            startX += localX * cos;
            startZ += localX * sin;
            startY += 2.25D;
        } else if (gibType == 3) {
            // witherRibcageBar
            this.setSize(2.5F, 0.375F);
            double localZ = -0.125D;
            startX -= localZ * sin;
            startZ += localZ * cos;
            startY += 2.1375D;
        } else if (gibType == 4) {
            // witherSpineMiddle
            this.setSize(1.375F, 1.25F);
            startY += 0.8875D;
        } else {
            // witherTail
            this.setSize(0.375F, 0.75F);
            startY += 0.165D;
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