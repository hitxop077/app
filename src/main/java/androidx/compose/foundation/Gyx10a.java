package androidx.compose.foundation;

import androidx.compose.ui.graphics.H2DWl;
import androidx.compose.ui.graphics.OKFkKs;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public abstract class Gyx10a {
    public static final androidx.compose.ui.JQAVH aXYSYCVY;
    public static final androidx.compose.ui.JQAVH eLbhX59K;
    public static final float eszJ2B0a = fxz8mb.GU39Hcg.qLLw0g(30);

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst implements H2DWl {
        @Override // androidx.compose.ui.graphics.H2DWl
        public OKFkKs eszJ2B0a(long j10, fxz8mb.AXWzg4r aXWzg4r, fxz8mb.LNd998w lNd998w) {
            float fE0iijGfH = lNd998w.e0iijGfH(Gyx10a.aXYSYCVY());
            return new OKFkKs.AAnYcst(new fu36n3.HicDZW(-fE0iijGfH, 0.0f, fu36n3.VVpVRy.rjljd6i(j10) + fE0iijGfH, fu36n3.VVpVRy.dUI84(j10)));
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR implements H2DWl {
        @Override // androidx.compose.ui.graphics.H2DWl
        public OKFkKs eszJ2B0a(long j10, fxz8mb.AXWzg4r aXWzg4r, fxz8mb.LNd998w lNd998w) {
            float fE0iijGfH = lNd998w.e0iijGfH(Gyx10a.aXYSYCVY());
            return new OKFkKs.AAnYcst(new fu36n3.HicDZW(0.0f, -fE0iijGfH, fu36n3.VVpVRy.rjljd6i(j10), fu36n3.VVpVRy.dUI84(j10) + fE0iijGfH));
        }
    }

    static {
        androidx.compose.ui.JQAVH.MY3jR mY3jR = androidx.compose.ui.JQAVH.eszJ2B0a;
        aXYSYCVY = androidx.compose.ui.draw.GU39Hcg.eszJ2B0a(mY3jR, new MY3jR());
        eLbhX59K = androidx.compose.ui.draw.GU39Hcg.eszJ2B0a(mY3jR, new AAnYcst());
    }

    public static final float aXYSYCVY() {
        return eszJ2B0a;
    }

    public static final androidx.compose.ui.JQAVH eszJ2B0a(androidx.compose.ui.JQAVH jqavh, androidx.compose.foundation.gestures.AliKj1I aliKj1I) {
        return jqavh.ivfTYNl(aliKj1I == androidx.compose.foundation.gestures.AliKj1I.Vertical ? eLbhX59K : aXYSYCVY);
    }
}
