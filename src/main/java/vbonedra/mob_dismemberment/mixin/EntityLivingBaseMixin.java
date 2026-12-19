package vbonedra.mob_dismemberment.mixin;

import vbonedra.mob_dismemberment.MobDismembermentMod;
import net.minecraft.EntityLivingBase;
import net.minecraft.DamageSource;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import vbonedra.mob_dismemberment.util.IMobDismembermentGibSkip;

@Mixin(EntityLivingBase.class)
public class EntityLivingBaseMixin implements IMobDismembermentGibSkip {
    @Unique private boolean skipGibs = false;
    @Override public void MD$setSkipGibs(boolean skip) {
        this.skipGibs = skip;
    }

    @Inject(method = "onDeath", at = @At("HEAD"))
    private void onDeath_spawnGib(DamageSource par1DamageSource, CallbackInfo ci) {
        if (this.skipGibs) {
            return;
        }
        EntityLivingBase entity = (EntityLivingBase) (Object) this;
        if (entity.worldObj != null && entity.worldObj.isWorldClient()) {
            if (MobDismembermentMod.EventHandlerClient != null) {
                MobDismembermentMod.EventHandlerClient.onLivingDeath(entity);
            }
        }
    }
}