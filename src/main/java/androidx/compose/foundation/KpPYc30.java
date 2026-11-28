package androidx.compose.foundation;

import android.view.View;
import android.widget.Magnifier;
import kotlin.math.MathKt;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class KpPYc30 implements IJQvNt {
    public static final KpPYc30 aXYSYCVY = new KpPYc30();
    public static final boolean eLbhX59K = true;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR extends D4KLUvX.MY3jR {
        public MY3jR(Magnifier magnifier) {
            super(magnifier);
        }

        @Override // androidx.compose.foundation.D4KLUvX.MY3jR, androidx.compose.foundation.CuakH3s9
        public void eLbhX59K(long j10, long j11, float f10) {
            if (!Float.isNaN(f10)) {
                eszJ2B0a().setZoom(f10);
            }
            if (fu36n3.GU39Hcg.eLbhX59K(j11)) {
                eszJ2B0a().show(fu36n3.W7Cnq5.uTIfLNK0(j10), fu36n3.W7Cnq5.uYRSwDm(j10), fu36n3.W7Cnq5.uTIfLNK0(j11), fu36n3.W7Cnq5.uYRSwDm(j11));
            } else {
                eszJ2B0a().show(fu36n3.W7Cnq5.uTIfLNK0(j10), fu36n3.W7Cnq5.uYRSwDm(j10));
            }
        }
    }

    @Override // androidx.compose.foundation.IJQvNt
    public boolean aXYSYCVY() {
        return eLbhX59K;
    }

    @Override // androidx.compose.foundation.IJQvNt
    /* JADX INFO: renamed from: eLbhX59K, reason: merged with bridge method [inline-methods] */
    public MY3jR eszJ2B0a(View view, boolean z10, long j10, float f10, float f11, boolean z11, fxz8mb.LNd998w lNd998w, float f12) {
        if (z10) {
            return new MY3jR(new Magnifier(view));
        }
        long jR5PETn = lNd998w.r5PETn(j10);
        float fWsnPLH = lNd998w.wsnPLH(f10);
        float fWsnPLH2 = lNd998w.wsnPLH(f11);
        Magnifier.Builder builder = new Magnifier.Builder(view);
        if (jR5PETn != 9205357640488583168L) {
            builder.setSize(MathKt.roundToInt(fu36n3.VVpVRy.rjljd6i(jR5PETn)), MathKt.roundToInt(fu36n3.VVpVRy.dUI84(jR5PETn)));
        }
        if (!Float.isNaN(fWsnPLH)) {
            builder.setCornerRadius(fWsnPLH);
        }
        if (!Float.isNaN(fWsnPLH2)) {
            builder.setElevation(fWsnPLH2);
        }
        if (!Float.isNaN(f12)) {
            builder.setInitialZoom(f12);
        }
        builder.setClippingEnabled(z11);
        return new MY3jR(builder.build());
    }
}
