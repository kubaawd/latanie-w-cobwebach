package example.cobwebfirework.mixin;

import net.minecraft.block.Blocks;
import net.minecraft.entity.EquipmentSlot;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.Items;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Box;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(PlayerEntity.class)
public abstract class PlayerEntityMixin {
    /**
     * In a cobweb, let the rocket item's fall-flying check pass if the player
     * is wearing an elytra. This does not remove or alter the cobweb block.
     *
     * The same mod must be installed server-side for multiplayer servers,
     * because the server performs its own item-use validation.
     */
    @Inject(method = "isFallFlying", at = @At("RETURN"), cancellable = true)
    private void cobwebFirework$allowRocketInCobweb(CallbackInfoReturnable<Boolean> cir) {
        PlayerEntity player = (PlayerEntity) (Object) this;
        if (cir.getReturnValueZ()) {
            return;
        }

        if (!player.getEquippedStack(EquipmentSlot.CHEST).isOf(Items.ELYTRA)) {
            return;
        }

        Box box = player.getBoundingBox();
        BlockPos min = BlockPos.ofFloored(box.minX, box.minY, box.minZ);
        BlockPos max = BlockPos.ofFloored(box.maxX, box.maxY, box.maxZ);

        for (BlockPos pos : BlockPos.iterate(min, max)) {
            if (player.getWorld().getBlockState(pos).isOf(Blocks.COBWEB)) {
                cir.setReturnValue(true);
                return;
            }
        }
    }
}
