package vbonedra.mob_dismemberment.mixin;

import net.minecraft.EntityLivingBase;
import net.minecraft.EntityVillager;
import net.minecraft.EntityZombie;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import vbonedra.mob_dismemberment.util.IMobDismembermentGibSkip;

@Mixin(EntityZombie.class)
public abstract class EntityZombieMixin {
    @Inject(method = "onKillEntity", at = @At(value = "INVOKE", target = "Lnet/minecraft/World;removeEntity(Lnet/minecraft/Entity;)V"))
    private void onKillEntity_flagConversion(EntityLivingBase par1EntityLivingBase, CallbackInfo ci) {
        if (par1EntityLivingBase instanceof EntityVillager && par1EntityLivingBase instanceof IMobDismembermentGibSkip iMobDismembermentGibSkip) {
            iMobDismembermentGibSkip.MD$setSkipGibs(true);
        }
    }
}