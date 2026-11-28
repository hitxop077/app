package androidx.compose.ui.graphics.drawscope;

import androidx.compose.ui.graphics.FjpcyPCD;
import androidx.compose.ui.graphics.LzHtV;
import fu36n3.VVpVRy;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public interface GU39Hcg {
    static /* synthetic */ void qLLw0g(GU39Hcg gU39Hcg, float f10, float f11, float f12, float f13, int i10, int i11, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: clipRect-N_I0leg");
        }
        if ((i11 & 1) != 0) {
            f10 = 0.0f;
        }
        if ((i11 & 2) != 0) {
            f11 = 0.0f;
        }
        if ((i11 & 4) != 0) {
            f12 = VVpVRy.rjljd6i(gU39Hcg.eszJ2B0a());
        }
        if ((i11 & 8) != 0) {
            f13 = VVpVRy.dUI84(gU39Hcg.eszJ2B0a());
        }
        if ((i11 & 16) != 0) {
            i10 = LzHtV.eszJ2B0a.aXYSYCVY();
        }
        gU39Hcg.aXYSYCVY(f10, f11, f12, f13, i10);
    }

    static /* synthetic */ void rjljd6i(GU39Hcg gU39Hcg, float f10, float f11, int i10, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: translate");
        }
        if ((i10 & 1) != 0) {
            f10 = 0.0f;
        }
        if ((i10 & 2) != 0) {
            f11 = 0.0f;
        }
        gU39Hcg.eLbhX59K(f10, f11);
    }

    static /* synthetic */ void zPJpxWz(GU39Hcg gU39Hcg, FjpcyPCD fjpcyPCD, int i10, int i11, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: clipPath-mtrdD-E");
        }
        if ((i11 & 2) != 0) {
            i10 = LzHtV.eszJ2B0a.aXYSYCVY();
        }
        gU39Hcg.ivfTYNl(fjpcyPCD, i10);
    }

    void aXYSYCVY(float f10, float f11, float f12, float f13, int i10);

    void dUI84(float f10, long j10);

    void eLbhX59K(float f10, float f11);

    long eszJ2B0a();

    void ivfTYNl(FjpcyPCD fjpcyPCD, int i10);

    void oZ7qYn(float f10, float f11, float f12, float f13);

    void osx7Pl0E(float f10, float f11, long j10);

    void zDWsfFRp(float[] fArr);
}
