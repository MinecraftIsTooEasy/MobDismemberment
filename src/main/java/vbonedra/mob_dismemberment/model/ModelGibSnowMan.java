package vbonedra.mob_dismemberment.model;

import vbonedra.mob_dismemberment.entity.EntityGibBase;
import net.minecraft.ModelBase;
import net.minecraft.ModelRenderer;
import net.minecraft.Entity;

public class ModelGibSnowMan extends ModelBase {
    public ModelRenderer snowmanHead;
    public ModelRenderer snowmanBody;
    public ModelRenderer snowmanBottomBody;
    public ModelRenderer snowmanRightHand;
    public ModelRenderer snowmanLeftHand;

    public ModelGibSnowMan() {
        this.textureWidth = 64;
        this.textureHeight = 64;

        this.snowmanHead = new ModelRenderer(this, 0, 0).setTextureSize(64, 64);
        this.snowmanHead.addBox(-4.0F, -4.0F, -4.0F, 8, 8, 8, -0.5F);
        this.snowmanHead.setRotationPoint(0.0F, 0.0F, 0.0F);

        this.snowmanBody = new ModelRenderer(this, 0, 16).setTextureSize(64, 64);
        this.snowmanBody.addBox(-5.0F, -5.0F, -5.0F, 10, 10, 10, -0.5F);
        this.snowmanBody.setRotationPoint(0.0F, 0.0F, 0.0F);

        this.snowmanBottomBody = new ModelRenderer(this, 0, 36).setTextureSize(64, 64);
        this.snowmanBottomBody.addBox(-6.0F, -6.0F, -6.0F, 12, 12, 12, -0.5F);
        this.snowmanBottomBody.setRotationPoint(0.0F, 0.0F, 0.0F);

        this.snowmanRightHand = new ModelRenderer(this, 32, 0).setTextureSize(64, 64);
        this.snowmanRightHand.addBox(-6.0F, -1.0F, -1.0F, 12, 2, 2, -0.5F);
        this.snowmanRightHand.setRotationPoint(0.0F, 0.0F, 0.0F);

        this.snowmanLeftHand = new ModelRenderer(this, 32, 0).setTextureSize(64, 64);
        this.snowmanLeftHand.mirror = true;
        this.snowmanLeftHand.addBox(-6.0F, -1.0F, -1.0F, 12, 2, 2, -0.5F);
        this.snowmanLeftHand.setRotationPoint(0.0F, 0.0F, 0.0F);
    }

    @Override
    public void render(Entity ent, float f, float f1, float f2, float f3, float f4, float f5) {
        this.setRotationAngles(f, f1, f2, f3, f4, f5, ent);
        if (ent instanceof EntityGibBase gib) {
            if (gib.type == 0) {
                this.snowmanHead.render(f5);
            } else if (gib.type == 1) {
                this.snowmanBody.render(f5);
            } else if (gib.type == 2) {
                this.snowmanBottomBody.render(f5);
            } else if (gib.type == 3) {
                this.snowmanRightHand.render(f5);
            } else if (gib.type == 4) {
                this.snowmanLeftHand.render(f5);
            }
        }
    }

    @Override
    public void setRotationAngles(float f, float f1, float f2, float f3, float f4, float f5, Entity ent) {
        this.snowmanHead.rotateAngleX = 0.0F; this.snowmanHead.rotateAngleY = 0.0F;
        this.snowmanBody.rotateAngleX = 0.0F; this.snowmanBody.rotateAngleY = 0.0F;
        this.snowmanBottomBody.rotateAngleX = 0.0F; this.snowmanBottomBody.rotateAngleY = 0.0F;
        this.snowmanRightHand.rotateAngleX = 0.0F; this.snowmanRightHand.rotateAngleY = 0.0F; this.snowmanRightHand.rotateAngleZ = 0.0F;
        this.snowmanLeftHand.rotateAngleX = 0.0F; this.snowmanLeftHand.rotateAngleY = 0.0F; this.snowmanLeftHand.rotateAngleZ = 0.0F;
    }
}