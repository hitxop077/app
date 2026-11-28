package androidx.compose.foundation.layout;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public abstract class VI3TfJlk {
    public static final androidx.compose.ui.layout.UvR31Td eszJ2B0a = new Gyx10a(N1vNRFSd.eszJ2B0a.oZ7qYn(), androidx.compose.ui.RFQ3AA8.eszJ2B0a.qLLw0g());

    public static final long aXYSYCVY(boolean z10, int i10, int i11, int i12, int i13) {
        return !z10 ? fxz8mb.RFQ3AA8.eszJ2B0a(i11, i13, i10, i12) : fxz8mb.AAnYcst.aXYSYCVY.eszJ2B0a(i11, i13, i10, i12);
    }

    public static final androidx.compose.ui.layout.UvR31Td eszJ2B0a(N1vNRFSd.VVpVRy vVpVRy, androidx.compose.ui.RFQ3AA8.AAnYcst aAnYcst, androidx.compose.runtime.SFMiYa sFMiYa, int i10) {
        androidx.compose.ui.layout.UvR31Td uvR31Td;
        if (androidx.compose.runtime.Gyx10a.d3penA()) {
            androidx.compose.runtime.Gyx10a.rrOpSI(1089876336, i10, -1, "androidx.compose.foundation.layout.columnMeasurePolicy (Column.kt:106)");
        }
        if (Intrinsics.areEqual(vVpVRy, N1vNRFSd.eszJ2B0a.oZ7qYn()) && Intrinsics.areEqual(aAnYcst, androidx.compose.ui.RFQ3AA8.eszJ2B0a.qLLw0g())) {
            sFMiYa.rJCQt16(345962472);
            sFMiYa.uYRSwDm();
            uvR31Td = eszJ2B0a;
        } else {
            sFMiYa.rJCQt16(346016319);
            boolean z10 = ((((i10 & 14) ^ 6) > 4 && sFMiYa.mTWLV(vVpVRy)) || (i10 & 6) == 4) | ((((i10 & 112) ^ 48) > 32 && sFMiYa.mTWLV(aAnYcst)) || (i10 & 48) == 32);
            Object objSgXstV = sFMiYa.sgXstV();
            if (z10 || objSgXstV == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                objSgXstV = new Gyx10a(vVpVRy, aAnYcst);
                sFMiYa.z3luKc(objSgXstV);
            }
            uvR31Td = (Gyx10a) objSgXstV;
            sFMiYa.uYRSwDm();
        }
        if (androidx.compose.runtime.Gyx10a.d3penA()) {
            androidx.compose.runtime.Gyx10a.m7KrVcu();
        }
        return uvR31Td;
    }
}
