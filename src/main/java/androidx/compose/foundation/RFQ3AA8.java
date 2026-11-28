package androidx.compose.foundation;

import android.content.Context;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public abstract class RFQ3AA8 {
    public static final TPlO3 eszJ2B0a(androidx.compose.runtime.SFMiYa sFMiYa, int i10) {
        TPlO3 tPlO3;
        if (androidx.compose.runtime.Gyx10a.d3penA()) {
            androidx.compose.runtime.Gyx10a.rrOpSI(-1476348564, i10, -1, "androidx.compose.foundation.rememberOverscrollEffect (AndroidOverscroll.android.kt:63)");
        }
        Context context = (Context) sFMiYa.gA0EO(AndroidCompositionLocals_androidKt.dUI84());
        B7egvu b7egvu = (B7egvu) sFMiYa.gA0EO(Db8eU7XV.eszJ2B0a());
        if (b7egvu != null) {
            sFMiYa.rJCQt16(1586021609);
            boolean zMTWLV = sFMiYa.mTWLV(context) | sFMiYa.mTWLV(b7egvu);
            Object objSgXstV = sFMiYa.sgXstV();
            if (zMTWLV || objSgXstV == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                objSgXstV = new AAnYcst(context, b7egvu);
                sFMiYa.z3luKc(objSgXstV);
            }
            tPlO3 = (AAnYcst) objSgXstV;
            sFMiYa.uYRSwDm();
        } else {
            sFMiYa.rJCQt16(1586120933);
            sFMiYa.uYRSwDm();
            tPlO3 = DrXCNOo9.eszJ2B0a;
        }
        if (androidx.compose.runtime.Gyx10a.d3penA()) {
            androidx.compose.runtime.Gyx10a.m7KrVcu();
        }
        return tPlO3;
    }
}
