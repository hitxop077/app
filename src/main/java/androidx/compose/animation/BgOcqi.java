package androidx.compose.animation;

import androidx.compose.animation.core.CuakH3s9;
import androidx.compose.animation.core.Wg91SLQ;
import androidx.compose.runtime.QwG7ExJ;
import androidx.compose.ui.graphics.ANa7XE;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public abstract class BgOcqi {
    public static final CuakH3s9 eszJ2B0a = androidx.compose.animation.core.JQAVH.q1ORKN(0.0f, 0.0f, null, 7, null);

    public static final QwG7ExJ eszJ2B0a(long j10, androidx.compose.animation.core.HicDZW hicDZW, String str, Function1 function1, androidx.compose.runtime.SFMiYa sFMiYa, int i10, int i11) {
        if ((i11 & 2) != 0) {
            hicDZW = eszJ2B0a;
        }
        androidx.compose.animation.core.HicDZW hicDZW2 = hicDZW;
        if ((i11 & 4) != 0) {
            str = "ColorAnimation";
        }
        String str2 = str;
        if ((i11 & 8) != 0) {
            function1 = null;
        }
        Function1 function2 = function1;
        if (androidx.compose.runtime.Gyx10a.d3penA()) {
            androidx.compose.runtime.Gyx10a.rrOpSI(-451899108, i10, -1, "androidx.compose.animation.animateColorAsState (SingleValueAnimation.kt:61)");
        }
        boolean zMTWLV = sFMiYa.mTWLV(ANa7XE.jAM6dcNA(j10));
        Object objSgXstV = sFMiYa.sgXstV();
        if (zMTWLV || objSgXstV == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
            objSgXstV = (Wg91SLQ) Gyx10a.eszJ2B0a(ANa7XE.aXYSYCVY).invoke(ANa7XE.jAM6dcNA(j10));
            sFMiYa.z3luKc(objSgXstV);
        }
        int i12 = i10 << 6;
        QwG7ExJ qwG7ExJOsx7Pl0E = androidx.compose.animation.core.RFQ3AA8.osx7Pl0E(ANa7XE.rjljd6i(j10), (Wg91SLQ) objSgXstV, hicDZW2, null, str2, function2, sFMiYa, (i10 & 14) | ((i10 << 3) & 896) | (57344 & i12) | (i12 & 458752), 8);
        if (androidx.compose.runtime.Gyx10a.d3penA()) {
            androidx.compose.runtime.Gyx10a.m7KrVcu();
        }
        return qwG7ExJOsx7Pl0E;
    }
}
