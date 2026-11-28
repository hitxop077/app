package net.one97.paytm.recharge.common.utils;

import android.view.animation.DecelerateInterpolator;
import android.view.animation.Interpolator;
import android.view.animation.LinearInterpolator;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AAnYcst {
    public static final Interpolator eszJ2B0a = new LinearInterpolator();
    public static final Interpolator aXYSYCVY = new u59z72tu.MY3jR();
    public static final Interpolator eLbhX59K = new u59z72tu.RFQ3AA8();
    public static final Interpolator zDWsfFRp = new DecelerateInterpolator();

    public static float eszJ2B0a(float f10, float f11, float f12) {
        return f10 + (f12 * (f11 - f10));
    }
}
