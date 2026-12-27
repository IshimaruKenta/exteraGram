/*

 This is the source code of exteraGram for Android.

 We do not and cannot prevent the use of our code,
 but be respectful and credit the original author.

 Copyright @exteraGram, 2022-2026

 Licensed under the GNU GPL v. 3 or later, with the additional terms
 in ADDITIONAL_TERMS.md at the root of the repository.

*/

package com.exteragram.messenger.utils.ui.material;

import android.graphics.Color;

import androidx.core.graphics.ColorUtils;

public final class ColorTones {

    private static final float LIGHT_SURFACE_MIN_TONE = 50f;

    private static final double[] lab = new double[3];

    private ColorTones() {
    }

    public static boolean isLightSurface(int color) {
        return getTone(color) > LIGHT_SURFACE_MIN_TONE;
    }

    public static float getTone(int color) {
        ColorUtils.colorToLAB(color, lab);
        return (float) lab[0];
    }

    public static int withTone(int color, float tone, double maxChroma) {
        ColorUtils.colorToLAB(color, lab);
        final double chroma = Math.hypot(lab[1], lab[2]);
        if (chroma > maxChroma && chroma > 0) {
            final double scale = maxChroma / chroma;
            lab[1] *= scale;
            lab[2] *= scale;
        }
        return ColorUtils.LABToColor(tone, lab[1], lab[2]);
    }

    public static int boostChroma(int color, double multiplier, double minChroma, double maxChroma) {
        final int alpha = Color.alpha(color);
        if (alpha == 0) {
            return color;
        }
        final double[] localLab = new double[3];
        ColorUtils.colorToLAB(color, localLab);
        if (localLab[0] <= 2.0 || localLab[0] >= 99.0) {
            return color;
        }
        final double chroma = Math.hypot(localLab[1], localLab[2]);
        if (chroma <= 0.5) {
            return color;
        }
        final double target = Math.max(minChroma, Math.min(maxChroma, chroma * multiplier));
        final double scale = target / chroma;
        final int boosted = ColorUtils.LABToColor(localLab[0], localLab[1] * scale, localLab[2] * scale);
        return ColorUtils.setAlphaComponent(boosted, alpha);
    }

    public static int tintSurface(int surface, int accent, float amount) {
        final int alpha = Color.alpha(surface);
        if (alpha == 0 || amount <= 0f) {
            return surface;
        }
        final double[] surfaceLab = new double[3];
        ColorUtils.colorToLAB(surface, surfaceLab);
        if (surfaceLab[0] <= 1.0) {
            return surface;
        }
        final double[] accentLab = new double[3];
        ColorUtils.colorToLAB(accent, accentLab);
        final int tinted = ColorUtils.LABToColor(
                surfaceLab[0],
                surfaceLab[1] + (accentLab[1] - surfaceLab[1]) * amount,
                surfaceLab[2] + (accentLab[2] - surfaceLab[2]) * amount
        );
        return ColorUtils.setAlphaComponent(tinted, alpha);
    }
}
