package androidx.compose.animation;

import android.view.ViewConfiguration;
import androidx.compose.ui.platform.CuakH3s9;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public abstract class VX4rr {
    public static final float eszJ2B0a = ViewConfiguration.getScrollFriction();

    public static final androidx.compose.animation.core.RkdvoZ aXYSYCVY(androidx.compose.runtime.SFMiYa sFMiYa, int i10) {
        if (androidx.compose.runtime.Gyx10a.d3penA()) {
            androidx.compose.runtime.Gyx10a.rrOpSI(904445851, i10, -1, "androidx.compose.animation.rememberSplineBasedDecay (SplineBasedFloatDecayAnimationSpec.android.kt:40)");
        }
        fxz8mb.LNd998w lNd998w = (fxz8mb.LNd998w) sFMiYa.gA0EO(CuakH3s9.ivfTYNl());
        boolean zOyaOvpOs = sFMiYa.oyaOvpOs(lNd998w.getDensity());
        Object objSgXstV = sFMiYa.sgXstV();
        if (zOyaOvpOs || objSgXstV == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
            objSgXstV = androidx.compose.animation.core.PGzD6265.aXYSYCVY(new AL02fFI(lNd998w));
            sFMiYa.z3luKc(objSgXstV);
        }
        androidx.compose.animation.core.RkdvoZ rkdvoZ = (androidx.compose.animation.core.RkdvoZ) objSgXstV;
        if (androidx.compose.runtime.Gyx10a.d3penA()) {
            androidx.compose.runtime.Gyx10a.m7KrVcu();
        }
        return rkdvoZ;
    }

    public static final float eszJ2B0a() {
        return eszJ2B0a;
    }
}
