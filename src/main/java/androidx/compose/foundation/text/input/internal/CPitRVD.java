package androidx.compose.foundation.text.input.internal;

import android.graphics.Matrix;
import android.os.Build;
import android.view.inputmethod.CursorAnchorInfo;
import kotlin.ranges.RangesKt;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public abstract class CPitRVD {
    public static final CursorAnchorInfo aXYSYCVY(CursorAnchorInfo.Builder builder, androidx.compose.ui.text.input.CWlPQz9u cWlPQz9u, androidx.compose.ui.text.input.AfGFIA afGFIA, androidx.compose.ui.text.QLaNltKD qLaNltKD, Matrix matrix, fu36n3.HicDZW hicDZW, fu36n3.HicDZW hicDZW2, boolean z10, boolean z11, boolean z12, boolean z13) {
        builder.reset();
        builder.setMatrix(matrix);
        int iQ1ORKN = androidx.compose.ui.text.Kuh1mAB7.q1ORKN(cWlPQz9u.dUI84());
        builder.setSelectionRange(iQ1ORKN, androidx.compose.ui.text.Kuh1mAB7.qLLw0g(cWlPQz9u.dUI84()));
        if (z10) {
            zDWsfFRp(builder, iQ1ORKN, afGFIA, qLaNltKD, hicDZW);
        }
        if (z11) {
            androidx.compose.ui.text.Kuh1mAB7 kuh1mAB7Osx7Pl0E = cWlPQz9u.osx7Pl0E();
            int iQ1ORKN2 = kuh1mAB7Osx7Pl0E != null ? androidx.compose.ui.text.Kuh1mAB7.q1ORKN(kuh1mAB7Osx7Pl0E.jAM6dcNA()) : -1;
            androidx.compose.ui.text.Kuh1mAB7 kuh1mAB7Osx7Pl0E2 = cWlPQz9u.osx7Pl0E();
            int iQLLw0g = kuh1mAB7Osx7Pl0E2 != null ? androidx.compose.ui.text.Kuh1mAB7.qLLw0g(kuh1mAB7Osx7Pl0E2.jAM6dcNA()) : -1;
            if (iQ1ORKN2 >= 0 && iQ1ORKN2 < iQLLw0g) {
                builder.setComposingText(iQ1ORKN2, cWlPQz9u.oZ7qYn().subSequence(iQ1ORKN2, iQLLw0g));
                eszJ2B0a(builder, iQ1ORKN2, iQLLw0g, afGFIA, qLaNltKD, hicDZW);
            }
        }
        int i10 = Build.VERSION.SDK_INT;
        if (i10 >= 33 && z12) {
            Bv3FS.eszJ2B0a(builder, hicDZW2);
        }
        if (i10 >= 34 && z13) {
            SFMiYa.eszJ2B0a(builder, qLaNltKD, hicDZW);
        }
        return builder.build();
    }

    public static final boolean eLbhX59K(fu36n3.HicDZW hicDZW, float f10, float f11) {
        float fRjljd6i = hicDZW.rjljd6i();
        if (f10 > hicDZW.zPJpxWz() || fRjljd6i > f10) {
            return false;
        }
        return f11 <= hicDZW.ivfTYNl() && hicDZW.q1ORKN() <= f11;
    }

    /* JADX WARN: Code duplicated, block: B:10:0x0064  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r16v0 */
    /* JADX WARN: Type inference failed for: r5v10 */
    /* JADX WARN: Type inference failed for: r5v13 */
    /* JADX WARN: Type inference failed for: r5v14 */
    /* JADX WARN: Type inference failed for: r5v8 */
    /* JADX WARN: Type inference failed for: r5v9 */
    public static final CursorAnchorInfo.Builder eszJ2B0a(CursorAnchorInfo.Builder builder, int i10, int i11, androidx.compose.ui.text.input.AfGFIA afGFIA, androidx.compose.ui.text.QLaNltKD qLaNltKD, fu36n3.HicDZW hicDZW) {
        ?? r10;
        int iAXYSYCVY = afGFIA.aXYSYCVY(i10);
        int iAXYSYCVY2 = afGFIA.aXYSYCVY(i11);
        float[] fArr = new float[(iAXYSYCVY2 - iAXYSYCVY) * 4];
        qLaNltKD.sMxPLer().eszJ2B0a(androidx.compose.ui.text.ECK8f.aXYSYCVY(iAXYSYCVY, iAXYSYCVY2), fArr, 0);
        for (int i12 = i10; i12 < i11; i12++) {
            int iAXYSYCVY3 = afGFIA.aXYSYCVY(i12);
            int i13 = (iAXYSYCVY3 - iAXYSYCVY) * 4;
            fu36n3.HicDZW hicDZW2 = new fu36n3.HicDZW(fArr[i13], fArr[i13 + 1], fArr[i13 + 2], fArr[i13 + 3]);
            boolean zJAM6dcNA = hicDZW.jAM6dcNA(hicDZW2);
            if (eLbhX59K(hicDZW, hicDZW2.rjljd6i(), hicDZW2.q1ORKN())) {
                r10 = zJAM6dcNA;
                if (!eLbhX59K(hicDZW, hicDZW2.zPJpxWz(), hicDZW2.ivfTYNl())) {
                    r10 = (zJAM6dcNA ? 1 : 0) | 2;
                }
            } else {
                r10 = (zJAM6dcNA ? 1 : 0) | 2;
            }
            if (qLaNltKD.eLbhX59K(iAXYSYCVY3) == androidx.compose.ui.text.style.HicDZW.Rtl) {
                r10 = (r10 == true ? 1 : 0) | 4;
            }
            builder.addCharacterBounds(i12, hicDZW2.rjljd6i(), hicDZW2.q1ORKN(), hicDZW2.zPJpxWz(), hicDZW2.ivfTYNl(), r10 == true ? 1 : 0);
        }
        return builder;
    }

    public static final CursorAnchorInfo.Builder zDWsfFRp(CursorAnchorInfo.Builder builder, int i10, androidx.compose.ui.text.input.AfGFIA afGFIA, androidx.compose.ui.text.QLaNltKD qLaNltKD, fu36n3.HicDZW hicDZW) {
        if (i10 < 0) {
            return builder;
        }
        int iAXYSYCVY = afGFIA.aXYSYCVY(i10);
        fu36n3.HicDZW hicDZWIvfTYNl = qLaNltKD.ivfTYNl(iAXYSYCVY);
        float fCoerceIn = RangesKt.coerceIn(hicDZWIvfTYNl.rjljd6i(), 0.0f, fxz8mb.NUIvmoc.dUI84(qLaNltKD.nyeBEo()));
        boolean zELbhX59K = eLbhX59K(hicDZW, fCoerceIn, hicDZWIvfTYNl.q1ORKN());
        boolean zELbhX59K2 = eLbhX59K(hicDZW, fCoerceIn, hicDZWIvfTYNl.ivfTYNl());
        boolean z10 = qLaNltKD.eLbhX59K(iAXYSYCVY) == androidx.compose.ui.text.style.HicDZW.Rtl;
        int i11 = (zELbhX59K || zELbhX59K2) ? 1 : 0;
        if (!zELbhX59K || !zELbhX59K2) {
            i11 |= 2;
        }
        if (z10) {
            i11 |= 4;
        }
        builder.setInsertionMarkerLocation(fCoerceIn, hicDZWIvfTYNl.q1ORKN(), hicDZWIvfTYNl.ivfTYNl(), hicDZWIvfTYNl.ivfTYNl(), i11);
        return builder;
    }
}
