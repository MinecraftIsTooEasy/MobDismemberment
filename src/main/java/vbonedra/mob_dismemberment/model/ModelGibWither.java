package vbonedra.mob_dismemberment.model;

import vbonedra.mob_dismemberment.entity.EntityGibBase;
import net.minecraft.ModelBase;
import net.minecraft.ModelRenderer;
import net.minecraft.Entity;

public class ModelGibWither extends ModelBase {
    public ModelRenderer witherMainHead;
    public ModelRenderer witherSideHeadA;
    public ModelRenderer witherSideHeadB;
    public ModelRenderer witherRibcageBar;
    public ModelRenderer witherSpineMiddle;
    public ModelRenderer witherTail;

    public ModelGibWither() {
        this.textureWidth = 64;
        this.textureHeight = 64;

        // witherMainHead
        this.witherMainHead = new ModelRenderer(this, 0, 0).setTextureSize(64, 64);
        this.witherMainHead.addBox(-4.0F, -4.0F, -4.0F, 8, 8, 8);
        this.witherMainHead.setRotationPoint(0.0F, 0.0F, 0.0F);

        // witherSideHeadA
        this.witherSideHeadA = new ModelRenderer(this, 32, 0).setTextureSize(64, 64);
        this.witherSideHeadA.addBox(-3.0F, -3.0F, -3.0F, 6, 6, 6);
        this.witherSideHeadA.setRotationPoint(0.0F, 0.0F, 0.0F);

        // witherSideHeadB
        this.witherSideHeadB = new ModelRenderer(this, 32, 0).setTextureSize(64, 64);
        this.witherSideHeadB.addBox(-3.0F, -3.0F, -3.0F, 6, 6, 6);
        this.witherSideHeadB.setRotationPoint(0.0F, 0.0F, 0.0F);

        // witherRibcageBar
        this.witherRibcageBar = new ModelRenderer(this, 0, 16).setTextureSize(64, 64);
        this.witherRibcageBar.addBox(-10.0F, -1.5F, -1.5F, 20, 3, 3);
        this.witherRibcageBar.setRotationPoint(0.0F, 0.0F, 0.0F);

        // witherSpineMiddle
        this.witherSpineMiddle = new ModelRenderer(this, 0, 22).setTextureSize(64, 64);
        this.witherSpineMiddle.setTextureOffset(0, 22).addBox(-1.5F, -5.0F, -1.5F, 3, 10, 3);
        this.witherSpineMiddle.setTextureOffset(24, 22).addBox(-5.5F, -3.5F, -1.0F, 11, 2, 2);
        this.witherSpineMiddle.setTextureOffset(24, 22).addBox(-5.5F, -1.0F, -1.0F, 11, 2, 2);
        this.witherSpineMiddle.setTextureOffset(24, 22).addBox(-5.5F, 1.5F, -1.0F, 11, 2, 2);
        this.witherSpineMiddle.setRotationPoint(0.0F, 0.0F, 0.0F);

        // witherTail
        this.witherTail = new ModelRenderer(this, 12, 22).setTextureSize(64, 64);
        this.witherTail.addBox(-1.5F, -3.0F, -1.5F, 3, 6, 3);
        this.witherTail.setRotationPoint(0.0F, 0.0F, 0.0F);
    }

    @Override
    public void render(Entity ent, float f, float f1, float f2, float f3, float f4, float f5) {
        this.setRotationAngles(f, f1, f2, f3, f4, f5, ent);
        if (ent instanceof EntityGibBase gib) {
            if (gib.type == 0) {
                this.witherMainHead.render(f5);
            } else if (gib.type == 1) {
                this.witherSideHeadA.render(f5);
            } else if (gib.type == 2) {
                this.witherSideHeadB.render(f5);
            } else if (gib.type == 3) {
                this.witherRibcageBar.render(f5);
            } else if (gib.type == 4) {
                this.witherSpineMiddle.render(f5);
            } else if (gib.type == 5) {
                this.witherTail.render(f5);
            }
        }
    }

    @Override
    public void setRotationAngles(float f, float f1, float f2, float f3, float f4, float f5, Entity ent) {
        this.witherMainHead.rotateAngleX = 0.0F; this.witherMainHead.rotateAngleY = 0.0F;
        this.witherSideHeadA.rotateAngleX = 0.0F; this.witherSideHeadA.rotateAngleY = 0.0F;
        this.witherSideHeadB.rotateAngleX = 0.0F; this.witherSideHeadB.rotateAngleY = 0.0F;
        this.witherRibcageBar.rotateAngleX = 0.0F; this.witherRibcageBar.rotateAngleY = 0.0F;
        this.witherSpineMiddle.rotateAngleX = 0.0F; this.witherSpineMiddle.rotateAngleY = 0.0F;
        this.witherTail.rotateAngleX = 0.0F; this.witherTail.rotateAngleY = 0.0F;
    }
}