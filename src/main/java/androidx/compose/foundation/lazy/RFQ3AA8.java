package androidx.compose.foundation.lazy;

import androidx.compose.animation.core.EY5bX;
import androidx.compose.animation.core.GJpNs6;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public interface RFQ3AA8 {
    static /* synthetic */ androidx.compose.ui.JQAVH aXYSYCVY(RFQ3AA8 rfq3aa8, androidx.compose.ui.JQAVH jqavh, EY5bX eY5bX, EY5bX eY5bX2, EY5bX eY5bX3, int i10, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: animateItem");
        }
        if ((i10 & 1) != 0) {
            eY5bX = androidx.compose.animation.core.JQAVH.q1ORKN(0.0f, 400.0f, null, 5, null);
        }
        if ((i10 & 2) != 0) {
            eY5bX2 = androidx.compose.animation.core.JQAVH.q1ORKN(0.0f, 400.0f, fxz8mb.SFMiYa.aXYSYCVY(GJpNs6.ivfTYNl(fxz8mb.SFMiYa.aXYSYCVY)), 1, null);
        }
        if ((i10 & 4) != 0) {
            eY5bX3 = androidx.compose.animation.core.JQAVH.q1ORKN(0.0f, 400.0f, null, 5, null);
        }
        return rfq3aa8.eszJ2B0a(jqavh, eY5bX, eY5bX2, eY5bX3);
    }

    static /* synthetic */ androidx.compose.ui.JQAVH eLbhX59K(RFQ3AA8 rfq3aa8, androidx.compose.ui.JQAVH jqavh, float f10, int i10, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: fillParentMaxHeight");
        }
        if ((i10 & 1) != 0) {
            f10 = 1.0f;
        }
        return rfq3aa8.osx7Pl0E(jqavh, f10);
    }

    static /* synthetic */ androidx.compose.ui.JQAVH ivfTYNl(RFQ3AA8 rfq3aa8, androidx.compose.ui.JQAVH jqavh, float f10, int i10, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: fillParentMaxSize");
        }
        if ((i10 & 1) != 0) {
            f10 = 1.0f;
        }
        return rfq3aa8.oZ7qYn(jqavh, f10);
    }

    static /* synthetic */ androidx.compose.ui.JQAVH zDWsfFRp(RFQ3AA8 rfq3aa8, androidx.compose.ui.JQAVH jqavh, float f10, int i10, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: fillParentMaxWidth");
        }
        if ((i10 & 1) != 0) {
            f10 = 1.0f;
        }
        return rfq3aa8.dUI84(jqavh, f10);
    }

    androidx.compose.ui.JQAVH dUI84(androidx.compose.ui.JQAVH jqavh, float f10);

    androidx.compose.ui.JQAVH eszJ2B0a(androidx.compose.ui.JQAVH jqavh, EY5bX eY5bX, EY5bX eY5bX2, EY5bX eY5bX3);

    androidx.compose.ui.JQAVH oZ7qYn(androidx.compose.ui.JQAVH jqavh, float f10);

    androidx.compose.ui.JQAVH osx7Pl0E(androidx.compose.ui.JQAVH jqavh, float f10);
}
