package androidx.compose.foundation.text.selection;

import androidx.compose.ui.text.QLaNltKD;
import kotlin.ranges.RangesKt;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public abstract class UjGBKKw {
    public static final long aXYSYCVY(QLaNltKD qLaNltKD, int i10, boolean z10, boolean z11) {
        int iRJCQt16 = qLaNltKD.rJCQt16(i10);
        return iRJCQt16 >= qLaNltKD.uYRSwDm() ? fu36n3.W7Cnq5.aXYSYCVY.aXYSYCVY() : fu36n3.GU39Hcg.eszJ2B0a(RangesKt.coerceIn(eszJ2B0a(qLaNltKD, i10, z10, z11), 0.0f, fxz8mb.NUIvmoc.dUI84(qLaNltKD.nyeBEo())), RangesKt.coerceIn(qLaNltKD.uTIfLNK0(iRJCQt16), 0.0f, fxz8mb.NUIvmoc.osx7Pl0E(qLaNltKD.nyeBEo())));
    }

    public static final float eszJ2B0a(QLaNltKD qLaNltKD, int i10, boolean z10, boolean z11) {
        return qLaNltKD.zPJpxWz(i10, qLaNltKD.eLbhX59K(((!z10 || z11) && (z10 || !z11)) ? Math.max(i10 + (-1), 0) : i10) == qLaNltKD.eImdmIyv(i10));
    }
}
