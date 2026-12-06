package com.klikli_dev.occultism.util;

import net.minecraft.util.RandomSource;

public final class RandomUtil {
    private RandomUtil() {
    }

    public static double stochasticRound(double value, RandomSource random) {
        double rounded = Math.floor(value);
        double fraction = value - rounded;
        if (fraction > 0 && random.nextDouble() < fraction)
            rounded++;

        return rounded;
    }
}
