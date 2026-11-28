package androidx.compose.ui.draw;

import androidx.compose.ui.graphics.CpUzy;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public abstract class U080F {
    public static /* synthetic */ androidx.compose.ui.JQAVH aXYSYCVY(androidx.compose.ui.JQAVH jqavh, androidx.compose.ui.graphics.painter.LNd998w lNd998w, boolean z10, androidx.compose.ui.RFQ3AA8 rfq3aa8, androidx.compose.ui.layout.Lx1jI lx1jI, float f10, CpUzy cpUzy, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            z10 = true;
        }
        boolean z11 = z10;
        if ((i10 & 4) != 0) {
            rfq3aa8 = androidx.compose.ui.RFQ3AA8.eszJ2B0a.ivfTYNl();
        }
        androidx.compose.ui.RFQ3AA8 rfq3aa9 = rfq3aa8;
        if ((i10 & 8) != 0) {
            lx1jI = androidx.compose.ui.layout.Lx1jI.eszJ2B0a.osx7Pl0E();
        }
        androidx.compose.ui.layout.Lx1jI lx1jI2 = lx1jI;
        if ((i10 & 16) != 0) {
            f10 = 1.0f;
        }
        float f11 = f10;
        if ((i10 & 32) != 0) {
            cpUzy = null;
        }
        return eszJ2B0a(jqavh, lNd998w, z11, rfq3aa9, lx1jI2, f11, cpUzy);
    }

    public static final androidx.compose.ui.JQAVH eszJ2B0a(androidx.compose.ui.JQAVH jqavh, androidx.compose.ui.graphics.painter.LNd998w lNd998w, boolean z10, androidx.compose.ui.RFQ3AA8 rfq3aa8, androidx.compose.ui.layout.Lx1jI lx1jI, float f10, CpUzy cpUzy) {
        return jqavh.ivfTYNl(new PainterElement(lNd998w, z10, rfq3aa8, lx1jI, f10, cpUzy));
    }
}
