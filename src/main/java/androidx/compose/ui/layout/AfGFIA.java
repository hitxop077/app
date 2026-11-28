package androidx.compose.ui.layout;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public abstract class AfGFIA {
    public static final androidx.compose.ui.node.YcaGN eszJ2B0a(androidx.compose.ui.node.YcaGN ycaGN) {
        androidx.compose.ui.node.EY5bX eY5bXJwHWK = ycaGN.jwHWK();
        while (true) {
            androidx.compose.ui.node.EY5bX eY5bXRCZ0V = eY5bXJwHWK.rCZ0V();
            if ((eY5bXRCZ0V != null ? eY5bXRCZ0V.htsFy() : null) == null) {
                androidx.compose.ui.node.YcaGN ycaGNLfkSI = eY5bXJwHWK.yRhi0ouT().lfkSI();
                Intrinsics.checkNotNull(ycaGNLfkSI);
                return ycaGNLfkSI;
            }
            androidx.compose.ui.node.EY5bX eY5bXRCZ0V2 = eY5bXJwHWK.rCZ0V();
            androidx.compose.ui.node.EY5bX eY5bXHtsFy = eY5bXRCZ0V2 != null ? eY5bXRCZ0V2.htsFy() : null;
            Intrinsics.checkNotNull(eY5bXHtsFy);
            if (eY5bXHtsFy.pwNLHN6()) {
                eY5bXJwHWK = eY5bXJwHWK.rCZ0V();
                Intrinsics.checkNotNull(eY5bXJwHWK);
            } else {
                androidx.compose.ui.node.EY5bX eY5bXRCZ0V3 = eY5bXJwHWK.rCZ0V();
                Intrinsics.checkNotNull(eY5bXRCZ0V3);
                eY5bXJwHWK = eY5bXRCZ0V3.htsFy();
                Intrinsics.checkNotNull(eY5bXJwHWK);
            }
        }
    }
}
