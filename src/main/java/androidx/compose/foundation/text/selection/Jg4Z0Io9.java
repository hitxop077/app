package androidx.compose.foundation.text.selection;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public abstract class Jg4Z0Io9 {
    public static final float aXYSYCVY;
    public static final androidx.compose.ui.semantics.Jg4Z0Io9 eLbhX59K = new androidx.compose.ui.semantics.Jg4Z0Io9("SelectionHandleInfo", null, 2, null);
    public static final float eszJ2B0a;

    static {
        float f10 = 25;
        eszJ2B0a = fxz8mb.GU39Hcg.qLLw0g(f10);
        aXYSYCVY = fxz8mb.GU39Hcg.qLLw0g(f10);
    }

    public static final float aXYSYCVY() {
        return aXYSYCVY;
    }

    public static final float eLbhX59K() {
        return eszJ2B0a;
    }

    public static final long eszJ2B0a(long j10) {
        return fu36n3.GU39Hcg.eszJ2B0a(fu36n3.W7Cnq5.uTIfLNK0(j10), fu36n3.W7Cnq5.uYRSwDm(j10) - 1.0f);
    }

    public static final boolean ivfTYNl(androidx.compose.ui.text.style.HicDZW hicDZW, boolean z10) {
        if (hicDZW != androidx.compose.ui.text.style.HicDZW.Ltr || z10) {
            return hicDZW == androidx.compose.ui.text.style.HicDZW.Rtl && z10;
        }
        return true;
    }

    public static final boolean osx7Pl0E(boolean z10, androidx.compose.ui.text.style.HicDZW hicDZW, boolean z11) {
        if (z10) {
            return ivfTYNl(hicDZW, z11);
        }
        return !ivfTYNl(hicDZW, z11);
    }

    public static final androidx.compose.ui.semantics.Jg4Z0Io9 zDWsfFRp() {
        return eLbhX59K;
    }
}
