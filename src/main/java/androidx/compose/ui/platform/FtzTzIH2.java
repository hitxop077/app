package androidx.compose.ui.platform;

import android.view.View;
import kotlin.ranges.RangesKt;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public abstract class FtzTzIH2 {
    public static final int dUI84(long j10) {
        int i10 = Math.abs(fu36n3.W7Cnq5.uTIfLNK0(j10)) >= 0.5f ? 1 : 0;
        return Math.abs(fu36n3.W7Cnq5.uYRSwDm(j10)) >= 0.5f ? i10 | 2 : i10;
    }

    public static final float ivfTYNl(float f10) {
        return (float) (f10 >= 0.0f ? Math.ceil(f10) : Math.floor(f10));
    }

    public static final androidx.compose.ui.input.nestedscroll.MY3jR oZ7qYn(View view, androidx.compose.runtime.SFMiYa sFMiYa, int i10, int i11) {
        if ((i11 & 1) != 0) {
            view = (View) sFMiYa.gA0EO(AndroidCompositionLocals_androidKt.qLLw0g());
        }
        if (androidx.compose.runtime.Gyx10a.d3penA()) {
            androidx.compose.runtime.Gyx10a.rrOpSI(1075877987, i10, -1, "androidx.compose.ui.platform.rememberNestedScrollInteropConnection (NestedScrollInteropConnection.android.kt:235)");
        }
        boolean zMTWLV = sFMiYa.mTWLV(view);
        Object objSgXstV = sFMiYa.sgXstV();
        if (zMTWLV || objSgXstV == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
            objSgXstV = new IGmZk(view);
            sFMiYa.z3luKc(objSgXstV);
        }
        IGmZk iGmZk = (IGmZk) objSgXstV;
        if (androidx.compose.runtime.Gyx10a.d3penA()) {
            androidx.compose.runtime.Gyx10a.m7KrVcu();
        }
        return iGmZk;
    }

    public static final int osx7Pl0E(float f10) {
        return ((int) ivfTYNl(f10)) * (-1);
    }

    public static final float q1ORKN(float f10) {
        return f10 * (-1.0f);
    }

    public static final int qLLw0g(int i10) {
        return !androidx.compose.ui.input.nestedscroll.XbU7b.zDWsfFRp(i10, androidx.compose.ui.input.nestedscroll.XbU7b.eszJ2B0a.aXYSYCVY()) ? 1 : 0;
    }

    public static final float rjljd6i(int i10) {
        return i10 * (-1.0f);
    }

    public static final long zPJpxWz(int[] iArr, long j10) {
        return fu36n3.GU39Hcg.eszJ2B0a(fu36n3.W7Cnq5.uTIfLNK0(j10) >= 0.0f ? RangesKt.coerceAtMost(rjljd6i(iArr[0]), fu36n3.W7Cnq5.uTIfLNK0(j10)) : RangesKt.coerceAtLeast(rjljd6i(iArr[0]), fu36n3.W7Cnq5.uTIfLNK0(j10)), fu36n3.W7Cnq5.uYRSwDm(j10) >= 0.0f ? RangesKt.coerceAtMost(rjljd6i(iArr[1]), fu36n3.W7Cnq5.uYRSwDm(j10)) : RangesKt.coerceAtLeast(rjljd6i(iArr[1]), fu36n3.W7Cnq5.uYRSwDm(j10)));
    }
}
