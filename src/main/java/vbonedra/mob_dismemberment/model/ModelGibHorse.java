package vbonedra.mob_dismemberment.model;

import vbonedra.mob_dismemberment.entity.EntityGibBase;
import net.minecraft.ModelBase;
import net.minecraft.ModelRenderer;
import net.minecraft.Entity;
import net.minecraft.EntityHorse;

public class ModelGibHorse extends ModelBase {
    public ModelRenderer horseHead;
    public ModelRenderer horseMouthTop;
    public ModelRenderer horseMouthBottom;
    public ModelRenderer horseEarsShort;
    public ModelRenderer horseEarTallLeft;
    public ModelRenderer horseEarTallRight;
    public ModelRenderer horseNeck;
    public ModelRenderer horseBody;
    public ModelRenderer horseTailBase;
    public ModelRenderer horseTailMiddle;
    public ModelRenderer horseTailTip;
    public ModelRenderer horseBackLeftLeg;
    public ModelRenderer horseBackRightLeg;
    public ModelRenderer horseFrontLeftLeg;
    public ModelRenderer horseFrontRightLeg;

    private static final float QUARTER = (float)Math.PI / 2F;

    public ModelGibHorse() {
        this.textureWidth = 128;
        this.textureHeight = 128;

        // horseHead
        this.horseHead = new ModelRenderer(this, 0, 0).setTextureSize(128, 128);
        this.horseHead.setRotationPoint(0.0F, 0.0F, 0.0F);
        this.horseHead.rotateAngleX = -QUARTER;
        this.horseHead.setTextureOffset(0, 0).addBox(-2.5F, -2.5F, -0.75F, 5, 5, 7);

        // horseMouthTop
        this.horseMouthTop = new ModelRenderer(this, 24, 18).setTextureSize(128, 128);
        this.horseMouthTop.setRotationPoint(0.0F, 0.0F, 0.0F);
        this.horseMouthTop.setTextureOffset(24, 18).addBox(-2.0F, -2.55F, -6.25F, 4, 3, 6);
        this.horseHead.addChild(this.horseMouthTop);

        // horseMouthBottom
        this.horseMouthBottom = new ModelRenderer(this, 24, 27).setTextureSize(128, 128);
        this.horseMouthBottom.setRotationPoint(0.0F, 0.0F, 0.0F);
        this.horseMouthBottom.setTextureOffset(24, 27).addBox(-2.0F, 0.45F, -5.75F, 4, 2, 5);
        this.horseHead.addChild(this.horseMouthBottom);

        // horseEarsShort
        this.horseEarsShort = new ModelRenderer(this, 0, 0).setTextureSize(128, 128);
        this.horseEarsShort.setRotationPoint(0.0F, 0.0F, 0.0F);
        this.horseEarsShort.rotateAngleX = -QUARTER;
        this.horseEarsShort.setTextureOffset(0, 0).addBox(0.45F, -4.5F, 4.75F, 2, 3, 1);
        this.horseEarsShort.setTextureOffset(0, 0).addBox(-2.45F, -4.5F, 4.75F, 2, 3, 1);

        // horseEarTallLeft
        this.horseEarTallLeft = new ModelRenderer(this, 0, 12).setTextureSize(128, 128);
        this.horseEarTallLeft.setRotationPoint(0.0F, 0.0F, 0.0F);
        this.horseEarTallLeft.rotateAngleX = -QUARTER;
        this.horseEarTallLeft.setTextureOffset(0, 12).addBox(-2.0F, -8.5F, 4.75F, 2, 7, 1);

        // horseEarTallRight
        this.horseEarTallRight = new ModelRenderer(this, 0, 12).setTextureSize(128, 128);
        this.horseEarTallRight.setRotationPoint(0.0F, 0.0F, 0.0F);
        this.horseEarTallRight.rotateAngleX = -QUARTER;
        this.horseEarTallRight.setTextureOffset(0, 12).addBox(0.0F, -8.5F, 4.75F, 2, 7, 1);

        // horseNeck (with mane)
        this.horseNeck = new ModelRenderer(this, 0, 12).setTextureSize(128, 128);
        this.horseNeck.setRotationPoint(0.0F, 0.0F, 0.0F);
        this.horseNeck.rotateAngleY = QUARTER;
        this.horseNeck.setTextureOffset(0, 12).addBox(-2.0F, -7.0F, -4.0F, 4, 14, 8);
        this.horseNeck.setTextureOffset(58, 0).addBox(-1.0F, -8.75F, 3.0F, 2, 16, 4);

        // horseBody
        this.horseBody = new ModelRenderer(this, 0, 34).setTextureSize(128, 128);
        this.horseBody.setRotationPoint(0.0F, 0.0F, 0.0F);
        this.horseBody.rotateAngleX = QUARTER;
        this.horseBody.setTextureOffset(0, 34).addBox(-5.0F, -5.0F, -12.0F, 10, 10, 24);

        // horseTailBase
        this.horseTailBase = new ModelRenderer(this, 44, 0).setTextureSize(128, 128);
        this.horseTailBase.setRotationPoint(0.0F, 0.0F, 0.0F);
        this.horseTailBase.setTextureOffset(44, 0).addBox(-1.0F, -1.0F, -1.5F, 2, 2, 3);

        // horseTailMiddle
        this.horseTailMiddle = new ModelRenderer(this, 38, 7).setTextureSize(128, 128);
        this.horseTailMiddle.setRotationPoint(0.0F, 0.0F, 0.0F);
        this.horseTailMiddle.setTextureOffset(38, 7).addBox(-1.5F, -2.0F, -3.5F, 3, 4, 7);

        // horseTailTip
        this.horseTailTip = new ModelRenderer(this, 24, 3).setTextureSize(128, 128);
        this.horseTailTip.setRotationPoint(0.0F, 0.0F, 0.0F);
        this.horseTailTip.setTextureOffset(24, 3).addBox(-1.5F, -2.0F, -3.5F, 3, 4, 7);

        // horseBackLeftLeg
        this.horseBackLeftLeg = new ModelRenderer(this, 78, 29).setTextureSize(128, 128);
        this.horseBackLeftLeg.setRotationPoint(0.0F, 0.0F, 0.0F);
        this.horseBackLeftLeg.setTextureOffset(78, 29).addBox(-2.0F, -8.55F, -2.5F, 4, 9, 5);
        this.horseBackLeftLeg.setTextureOffset(78, 43).addBox(-1.5F, 0.45F, -1.5F, 3, 5, 3);
        this.horseBackLeftLeg.setTextureOffset(78, 51).addBox(-2.0F, 5.55F, -2.0F, 4, 3, 4);

        // horseBackRightLeg
        this.horseBackRightLeg = new ModelRenderer(this, 96, 29).setTextureSize(128, 128);
        this.horseBackRightLeg.setRotationPoint(0.0F, 0.0F, 0.0F);
        this.horseBackRightLeg.setTextureOffset(96, 29).addBox(-2.0F, -8.55F, -2.5F, 4, 9, 5);
        this.horseBackRightLeg.setTextureOffset(96, 43).addBox(-1.5F, 0.45F, -1.5F, 3, 5, 3);
        this.horseBackRightLeg.setTextureOffset(96, 51).addBox(-2.0F, 5.55F, -2.0F, 4, 3, 4);

        // horseFrontLeftLeg
        this.horseFrontLeftLeg = new ModelRenderer(this, 44, 29).setTextureSize(128, 128);
        this.horseFrontLeftLeg.setRotationPoint(0.0F, 0.0F, 0.0F);
        this.horseFrontLeftLeg.setTextureOffset(44, 29).addBox(-1.5F, -8.05F, -2.0F, 3, 8, 4);
        this.horseFrontLeftLeg.setTextureOffset(44, 41).addBox(-1.5F, -0.05F, -1.5F, 3, 5, 3);
        this.horseFrontLeftLeg.setTextureOffset(44, 51).addBox(-2.0F, 5.05F, -2.0F, 4, 3, 4);

        // horseFrontRightLeg
        this.horseFrontRightLeg = new ModelRenderer(this, 60, 29).setTextureSize(128, 128);
        this.horseFrontRightLeg.setRotationPoint(0.0F, 0.0F, 0.0F);
        this.horseFrontRightLeg.setTextureOffset(60, 29).addBox(-1.5F, -8.05F, -2.0F, 3, 8, 4);
        this.horseFrontRightLeg.setTextureOffset(60, 41).addBox(-1.5F, -0.05F, -1.5F, 3, 5, 3);
        this.horseFrontRightLeg.setTextureOffset(60, 51).addBox(-2.0F, 5.05F, -2.0F, 4, 3, 4);
    }

    @Override
    public void render(Entity ent, float f, float f1, float f2, float f3, float f4, float f5) {
        this.setRotationAngles(f, f1, f2, f3, f4, f5, ent);
        if (ent instanceof EntityGibBase gib) {
            if (gib.type == 0) {
                this.horseHead.render(f5);
                boolean tallEars = false;
                if (gib.parent instanceof EntityHorse horse) {
                    int t = horse.getHorseType();
                    tallEars = (t == 1 || t == 2);
                }
                if (tallEars) {
                    this.horseEarTallLeft.render(f5);
                    this.horseEarTallRight.render(f5);
                } else {
                    this.horseEarsShort.render(f5);
                }
            } else if (gib.type == 1) {
                this.horseNeck.render(f5);
            } else if (gib.type == 2) {
                this.horseBody.render(f5);
            } else if (gib.type == 3) {
                this.horseTailBase.render(f5);
            } else if (gib.type == 4) {
                this.horseTailMiddle.render(f5);
            } else if (gib.type == 5) {
                this.horseTailTip.render(f5);
            } else if (gib.type == 6) {
                this.horseBackLeftLeg.render(f5);
            } else if (gib.type == 7) {
                this.horseBackRightLeg.render(f5);
            } else if (gib.type == 8) {
                this.horseFrontLeftLeg.render(f5);
            } else if (gib.type == 9) {
                this.horseFrontRightLeg.render(f5);
            }
        }
    }

    @Override
    public void setRotationAngles(float f, float f1, float f2, float f3, float f4, float f5, Entity ent) {
        this.horseHead.rotateAngleX = -QUARTER; this.horseHead.rotateAngleY = 0.0F; this.horseHead.rotateAngleZ = 0.0F;
        this.horseMouthTop.rotateAngleX = 0.0F; this.horseMouthTop.rotateAngleY = 0.0F; this.horseMouthTop.rotateAngleZ = 0.0F;
        this.horseMouthBottom.rotateAngleX = 0.0F; this.horseMouthBottom.rotateAngleY = 0.0F; this.horseMouthBottom.rotateAngleZ = 0.0F;
        this.horseEarsShort.rotateAngleX = -QUARTER; this.horseEarsShort.rotateAngleY = 0.0F; this.horseEarsShort.rotateAngleZ = 0.0F;
        this.horseEarTallLeft.rotateAngleX = -QUARTER; this.horseEarTallLeft.rotateAngleY = 0.0F; this.horseEarTallLeft.rotateAngleZ = 0.0F;
        this.horseEarTallRight.rotateAngleX = -QUARTER; this.horseEarTallRight.rotateAngleY = 0.0F; this.horseEarTallRight.rotateAngleZ = 0.0F;
        this.horseNeck.rotateAngleX = 0.0F; this.horseNeck.rotateAngleY = QUARTER; this.horseNeck.rotateAngleZ = 0.0F;
        this.horseBody.rotateAngleX = QUARTER; this.horseBody.rotateAngleY = 0.0F; this.horseBody.rotateAngleZ = 0.0F;
        this.horseTailBase.rotateAngleX = 0.0F; this.horseTailBase.rotateAngleY = 0.0F; this.horseTailBase.rotateAngleZ = 0.0F;
        this.horseTailMiddle.rotateAngleX = 0.0F; this.horseTailMiddle.rotateAngleY = 0.0F; this.horseTailMiddle.rotateAngleZ = 0.0F;
        this.horseTailTip.rotateAngleX = 0.0F; this.horseTailTip.rotateAngleY = 0.0F; this.horseTailTip.rotateAngleZ = 0.0F;
        this.horseBackLeftLeg.rotateAngleX = 0.0F; this.horseBackLeftLeg.rotateAngleY = 0.0F; this.horseBackLeftLeg.rotateAngleZ = 0.0F;
        this.horseBackRightLeg.rotateAngleX = 0.0F; this.horseBackRightLeg.rotateAngleY = 0.0F; this.horseBackRightLeg.rotateAngleZ = 0.0F;
        this.horseFrontLeftLeg.rotateAngleX = 0.0F; this.horseFrontLeftLeg.rotateAngleY = 0.0F; this.horseFrontLeftLeg.rotateAngleZ = 0.0F;
        this.horseFrontRightLeg.rotateAngleX = 0.0F; this.horseFrontRightLeg.rotateAngleY = 0.0F; this.horseFrontRightLeg.rotateAngleZ = 0.0F;
    }
}