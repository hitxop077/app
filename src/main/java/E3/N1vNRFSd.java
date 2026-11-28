package E3;

import androidx.compose.animation.core.QChIE25g;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
public abstract class N1vNRFSd {
    public static final float aXYSYCVY(float f10, float f11, float f12) {
        return ((1 - f12) * f10) + (f12 * f11);
    }

    public static final AAnYcst eLbhX59K(AAnYcst.MY3jR shimmer, long j10, QChIE25g animationSpec, float f10) {
        Intrinsics.checkNotNullParameter(shimmer, "$this$shimmer");
        Intrinsics.checkNotNullParameter(animationSpec, "animationSpec");
        return new MY3jR(j10, animationSpec, f10, null);
    }

    public static /* synthetic */ AAnYcst zDWsfFRp(AAnYcst.MY3jR mY3jR, long j10, QChIE25g qChIE25g, float f10, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            qChIE25g = LNd998w.eszJ2B0a.aXYSYCVY();
        }
        if ((i10 & 4) != 0) {
            f10 = 0.6f;
        }
        return eLbhX59K(mY3jR, j10, qChIE25g, f10);
    }
}
