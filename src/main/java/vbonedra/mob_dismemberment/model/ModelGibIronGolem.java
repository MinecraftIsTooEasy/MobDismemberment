package vbonedra.mob_dismemberment.model;

import vbonedra.mob_dismemberment.entity.EntityGibBase;
import net.minecraft.ModelBase;
import net.minecraft.ModelRenderer;
import net.minecraft.Entity;

public class ModelGibIronGolem extends ModelBase {
    public ModelRenderer golemHead;
    public ModelRenderer golemNose;
    public ModelRenderer golemUpperTorso;
    public ModelRenderer golemLowerTorso;
    public ModelRenderer golemRightArm;
    public ModelRenderer golemLeftArm;
    public ModelRenderer golemRightLeg;
    public ModelRenderer golemLeftLeg;

    public ModelGibIronGolem() {
        this.textureWidth = 128;
        this.textureHeight = 128;

        this.golemHead = new ModelRenderer(this, 0, 0).setTextureSize(128, 128);
        this.golemHead.addBox(-4.0F, -5.0F, -4.0F, 8, 10, 8);
        this.golemHead.setRotationPoint(0.0F, 0.0F, 0.0F);

        this.golemNose = new ModelRenderer(this, 24, 0).setTextureSize(128, 128);
        this.golemNose.addBox(-1.0F, -2.0F, -1.0F, 2, 4, 2);
        this.golemNose.setRotationPoint(0.0F, 0.0F, 0.0F);

        this.golemUpperTorso = new ModelRenderer(this, 0, 40).setTextureSize(128, 128);
        this.golemUpperTorso.addBox(-9.0F, -6.0F, -5.5F, 18, 12, 11);
        this.golemUpperTorso.setRotationPoint(0.0F, 0.0F, 0.0F);

        this.golemLowerTorso = new ModelRenderer(this, 0, 70).setTextureSize(128, 128);
        this.golemLowerTorso.addBox(-4.5F, -2.5F, -3.0F, 9, 5, 6, 0.5F);
        this.golemLowerTorso.setRotationPoint(0.0F, 0.0F, 0.0F);

        this.golemRightArm = new ModelRenderer(this, 60, 21).setTextureSize(128, 128);
        this.golemRightArm.addBox(-2.0F, -15.0F, -3.0F, 4, 30, 6);
        this.golemRightArm.setRotationPoint(0.0F, 0.0F, 0.0F);

        this.golemLeftArm = new ModelRenderer(this, 60, 58).setTextureSize(128, 128);
        this.golemLeftArm.addBox(-2.0F, -15.0F, -3.0F, 4, 30, 6);
        this.golemLeftArm.setRotationPoint(0.0F, 0.0F, 0.0F);

        this.golemRightLeg = new ModelRenderer(this, 60, 0).setTextureSize(128, 128);
        this.golemRightLeg.mirror = true;
        this.golemRightLeg.addBox(-3.0F, -8.0F, -2.5F, 6, 16, 5);
        this.golemRightLeg.setRotationPoint(0.0F, 0.0F, 0.0F);

        this.golemLeftLeg = new ModelRenderer(this, 37, 0).setTextureSize(128, 128);
        this.golemLeftLeg.addBox(-3.0F, -8.0F, -2.5F, 6, 16, 5);
        this.golemLeftLeg.setRotationPoint(0.0F, 0.0F, 0.0F);
    }

    @Override
    public void render(Entity ent, float f, float f1, float f2, float f3, float f4, float f5) {
        this.setRotationAngles(f, f1, f2, f3, f4, f5, ent);
        if (ent instanceof EntityGibBase gib) {
            if (gib.type == 0) {
                this.golemHead.render(f5);
            } else if (gib.type == 1) {
                this.golemNose.render(f5);
            } else if (gib.type == 2) {
                this.golemUpperTorso.render(f5);
            } else if (gib.type == 3) {
                this.golemLowerTorso.render(f5);
            } else if (gib.type == 4) {
                this.golemRightArm.render(f5);
            } else if (gib.type == 5) {
                this.golemLeftArm.render(f5);
            } else if (gib.type == 6) {
                this.golemRightLeg.render(f5);
            } else if (gib.type == 7) {
                this.golemLeftLeg.render(f5);
            }
        }
    }

    @Override
    public void setRotationAngles(float f, float f1, float f2, float f3, float f4, float f5, Entity ent) {
        this.golemHead.rotateAngleX = 0.0F; this.golemHead.rotateAngleY = 0.0F;
        this.golemNose.rotateAngleX = 0.0F; this.golemNose.rotateAngleY = 0.0F;
        this.golemUpperTorso.rotateAngleX = 0.0F; this.golemUpperTorso.rotateAngleY = 0.0F;
        this.golemLowerTorso.rotateAngleX = 0.0F; this.golemLowerTorso.rotateAngleY = 0.0F;
        this.golemRightArm.rotateAngleX = 0.0F; this.golemRightArm.rotateAngleY = 0.0F; this.golemRightArm.rotateAngleZ = 0.0F;
        this.golemLeftArm.rotateAngleX = 0.0F; this.golemLeftArm.rotateAngleY = 0.0F; this.golemLeftArm.rotateAngleZ = 0.0F;
        this.golemRightLeg.rotateAngleX = 0.0F; this.golemRightLeg.rotateAngleY = 0.0F;
        this.golemLeftLeg.rotateAngleX = 0.0F; this.golemLeftLeg.rotateAngleY = 0.0F;
    }
}