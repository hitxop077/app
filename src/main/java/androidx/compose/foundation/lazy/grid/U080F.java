package androidx.compose.foundation.lazy.grid;

import androidx.compose.animation.core.GJpNs6;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public interface U080F {
    static /* synthetic */ androidx.compose.ui.JQAVH aXYSYCVY(U080F u080f, androidx.compose.ui.JQAVH jqavh, androidx.compose.animation.core.EY5bX eY5bX, androidx.compose.animation.core.EY5bX eY5bX2, androidx.compose.animation.core.EY5bX eY5bX3, int i10, Object obj) {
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
        return u080f.eszJ2B0a(jqavh, eY5bX, eY5bX2, eY5bX3);
    }

    androidx.compose.ui.JQAVH eszJ2B0a(androidx.compose.ui.JQAVH jqavh, androidx.compose.animation.core.EY5bX eY5bX, androidx.compose.animation.core.EY5bX eY5bX2, androidx.compose.animation.core.EY5bX eY5bX3);
}
