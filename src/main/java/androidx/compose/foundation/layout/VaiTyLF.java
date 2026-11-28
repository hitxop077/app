package androidx.compose.foundation.layout;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public abstract class VaiTyLF {
    public static final androidx.compose.ui.layout.UvR31Td eszJ2B0a = new ROakya(N1vNRFSd.eszJ2B0a.dUI84(), androidx.compose.ui.RFQ3AA8.eszJ2B0a.q1ORKN());

    public static final androidx.compose.ui.layout.UvR31Td aXYSYCVY(N1vNRFSd.InterfaceC0355N1vNRFSd interfaceC0355N1vNRFSd, androidx.compose.ui.RFQ3AA8.InterfaceC0503RFQ3AA8 interfaceC0503RFQ3AA8, androidx.compose.runtime.SFMiYa sFMiYa, int i10) {
        androidx.compose.ui.layout.UvR31Td uvR31Td;
        if (androidx.compose.runtime.Gyx10a.d3penA()) {
            androidx.compose.runtime.Gyx10a.rrOpSI(-837807694, i10, -1, "androidx.compose.foundation.layout.rowMeasurePolicy (Row.kt:122)");
        }
        if (Intrinsics.areEqual(interfaceC0355N1vNRFSd, N1vNRFSd.eszJ2B0a.dUI84()) && Intrinsics.areEqual(interfaceC0503RFQ3AA8, androidx.compose.ui.RFQ3AA8.eszJ2B0a.q1ORKN())) {
            sFMiYa.rJCQt16(-849081669);
            sFMiYa.uYRSwDm();
            uvR31Td = eszJ2B0a;
        } else {
            sFMiYa.rJCQt16(-849030798);
            boolean z10 = ((((i10 & 14) ^ 6) > 4 && sFMiYa.mTWLV(interfaceC0355N1vNRFSd)) || (i10 & 6) == 4) | ((((i10 & 112) ^ 48) > 32 && sFMiYa.mTWLV(interfaceC0503RFQ3AA8)) || (i10 & 48) == 32);
            Object objSgXstV = sFMiYa.sgXstV();
            if (z10 || objSgXstV == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                objSgXstV = new ROakya(interfaceC0355N1vNRFSd, interfaceC0503RFQ3AA8);
                sFMiYa.z3luKc(objSgXstV);
            }
            uvR31Td = (ROakya) objSgXstV;
            sFMiYa.uYRSwDm();
        }
        if (androidx.compose.runtime.Gyx10a.d3penA()) {
            androidx.compose.runtime.Gyx10a.m7KrVcu();
        }
        return uvR31Td;
    }

    public static final long eszJ2B0a(boolean z10, int i10, int i11, int i12, int i13) {
        return !z10 ? fxz8mb.RFQ3AA8.eszJ2B0a(i10, i12, i11, i13) : fxz8mb.AAnYcst.aXYSYCVY.aXYSYCVY(i10, i12, i11, i13);
    }
}
