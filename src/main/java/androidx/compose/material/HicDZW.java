package androidx.compose.material;

import androidx.compose.ui.graphics.H2DWl;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public abstract class HicDZW {
    public static final void eszJ2B0a(androidx.compose.ui.JQAVH jqavh, H2DWl h2DWl, long j10, long j11, androidx.compose.foundation.JQAVH jqavh2, float f10, Function2 function2, androidx.compose.runtime.SFMiYa sFMiYa, int i10, int i11) {
        if ((i11 & 1) != 0) {
            jqavh = androidx.compose.ui.JQAVH.eszJ2B0a;
        }
        if ((i11 & 2) != 0) {
            h2DWl = AL02fFI.eszJ2B0a.aXYSYCVY(sFMiYa, 6).aXYSYCVY();
        }
        H2DWl h2DWl2 = h2DWl;
        long jUYRSwDm = (i11 & 4) != 0 ? AL02fFI.eszJ2B0a.eszJ2B0a(sFMiYa, 6).uYRSwDm() : j10;
        long jAXYSYCVY = (i11 & 8) != 0 ? Lx1jI.aXYSYCVY(jUYRSwDm, sFMiYa, (i10 >> 6) & 14) : j11;
        androidx.compose.foundation.JQAVH jqavh3 = (i11 & 16) != 0 ? null : jqavh2;
        float fQLLw0g = (i11 & 32) != 0 ? fxz8mb.GU39Hcg.qLLw0g(1) : f10;
        if (androidx.compose.runtime.Gyx10a.d3penA()) {
            androidx.compose.runtime.Gyx10a.rrOpSI(1956755640, i10, -1, "androidx.compose.material.Card (Card.kt:62)");
        }
        IDClkQ0.eszJ2B0a(jqavh, h2DWl2, jUYRSwDm, jAXYSYCVY, jqavh3, fQLLw0g, function2, sFMiYa, i10 & 4194302, 0);
        if (androidx.compose.runtime.Gyx10a.d3penA()) {
            androidx.compose.runtime.Gyx10a.m7KrVcu();
        }
    }
}
