package lsk.lsk.honeywave.mixin;

import lsk.lsk.honeywave.Config;
import net.minecraft.advancements.CriteriaTriggers;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.stats.Stats;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.ItemUtils;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.MilkBucketItem;
import net.minecraft.world.level.Level;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(MilkBucketItem.class)
public class MilkBucketItemMixin {

    @Inject(method = "finishUsingItem", at = @At("HEAD"), cancellable = true)
    private void onMilkDrink(ItemStack stack, Level level, LivingEntity entity, CallbackInfoReturnable<ItemStack> cir) {
        // 如果配置为 true，则使用原版逻辑（消除效果）
        if (Config.MILK_REMOVES_EFFECTS.get()) {
            return; // 不取消，让原版逻辑继续执行
        }

        // 配置为 false，模拟原版逻辑但跳过 removeEffectsCuredBy
        if (entity instanceof ServerPlayer serverplayer) {
            CriteriaTriggers.CONSUME_ITEM.trigger(serverplayer, stack);
            serverplayer.awardStat(Stats.ITEM_USED.get((MilkBucketItem)(Object)this));
        }

        if (entity instanceof Player player) {
            cir.setReturnValue(ItemUtils.createFilledResult(stack, player, new ItemStack(Items.BUCKET), false));
        } else {
            stack.consume(1, entity);
            cir.setReturnValue(stack);
        }
    }
}