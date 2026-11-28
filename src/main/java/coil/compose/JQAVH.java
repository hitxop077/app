package coil.compose;

import android.content.Context;
import androidx.compose.runtime.Gyx10a;
import androidx.compose.runtime.SFMiYa;
import androidx.compose.ui.layout.Lx1jI;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import fu36n3.VVpVRy;
import fxz8mb.O5Z56VT6;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt;
import kotlin.ranges.RangesKt;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public abstract class JQAVH {
    public static final long eszJ2B0a = fxz8mb.AAnYcst.aXYSYCVY.eLbhX59K(0, 0);

    public static final float aXYSYCVY(long j10, float f10) {
        return RangesKt.coerceIn(f10, fxz8mb.AAnYcst.uYRSwDm(j10), fxz8mb.AAnYcst.q1ORKN(j10));
    }

    public static final long eLbhX59K() {
        return eszJ2B0a;
    }

    public static final float eszJ2B0a(long j10, float f10) {
        return RangesKt.coerceIn(f10, fxz8mb.AAnYcst.uTIfLNK0(j10), fxz8mb.AAnYcst.qLLw0g(j10));
    }

    public static final long ivfTYNl(long j10) {
        return O5Z56VT6.eszJ2B0a(MathKt.roundToInt(VVpVRy.rjljd6i(j10)), MathKt.roundToInt(VVpVRy.dUI84(j10)));
    }

    public static final l2hxr7s.W7Cnq5 osx7Pl0E(Lx1jI lx1jI) {
        Lx1jI.MY3jR mY3jR = Lx1jI.eszJ2B0a;
        return Intrinsics.areEqual(lx1jI, mY3jR.ivfTYNl()) ? true : Intrinsics.areEqual(lx1jI, mY3jR.osx7Pl0E()) ? l2hxr7s.W7Cnq5.FIT : l2hxr7s.W7Cnq5.FILL;
    }

    public static final azd8af.W7Cnq5 zDWsfFRp(Object obj, SFMiYa sFMiYa, int i10) {
        if (Gyx10a.d3penA()) {
            Gyx10a.rrOpSI(1151830858, i10, -1, "coil.compose.requestOf (Utils.kt:21)");
        }
        return obj instanceof azd8af.W7Cnq5 ? (azd8af.W7Cnq5) obj : new azd8af.W7Cnq5.MY3jR((Context) sFMiYa.gA0EO(AndroidCompositionLocals_androidKt.dUI84())).aXYSYCVY(obj).eszJ2B0a();
    }
}
