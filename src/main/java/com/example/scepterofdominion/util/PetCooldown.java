package com.example.scepterofdominion.util;

/**
 * 宠物死亡/重伤撤回后的冷却计算。
 *
 * <p>统一使用主世界 gameTime，避免跨维度或重载后时间基准不一致。</p>
 */
public final class PetCooldown {
    public static final long TICKS_PER_SECOND = 20L;
    public static final long TICKS_PER_MINUTE = TICKS_PER_SECOND * 60L;

    private PetCooldown() {
    }

    public static long durationTicks(int minutes) {
        return Math.max(0, minutes) * TICKS_PER_MINUTE;
    }

    public static long cooldownEnd(long currentGameTime, int minutes) {
        return currentGameTime + durationTicks(minutes);
    }

    public static boolean isActive(long currentGameTime, long cooldownEndGameTime) {
        return cooldownEndGameTime > currentGameTime;
    }

    public static long remainingSeconds(long currentGameTime, long cooldownEndGameTime) {
        if (!isActive(currentGameTime, cooldownEndGameTime)) {
            return 0L;
        }
        long remainingTicks = cooldownEndGameTime - currentGameTime;
        return (remainingTicks + TICKS_PER_SECOND - 1L) / TICKS_PER_SECOND;
    }

    public static boolean shouldShowNoPetsStored(int releasedCount, int activeCooldownCount) {
        return releasedCount == 0 && activeCooldownCount == 0;
    }
}
