package androidx.compose.foundation.layout;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public abstract class IvVqPzQ {
    public static /* synthetic */ ANa7XE aXYSYCVY(int i10, int i11, int i12, int i13, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            i10 = 0;
        }
        if ((i14 & 2) != 0) {
            i11 = 0;
        }
        if ((i14 & 4) != 0) {
            i12 = 0;
        }
        if ((i14 & 8) != 0) {
            i13 = 0;
        }
        return eszJ2B0a(i10, i11, i12, i13);
    }

    public static final ANa7XE dUI84(ANa7XE aNa7XE, ANa7XE aNa7XE2) {
        return new XR9Xco(aNa7XE, aNa7XE2);
    }

    public static final ANa7XE eLbhX59K(float f10, float f11, float f12, float f13) {
        return new LksRT6(f10, f11, f12, f13, null);
    }

    public static final ANa7XE eszJ2B0a(int i10, int i11, int i12, int i13) {
        return new RkdvoZ(i10, i11, i12, i13);
    }

    public static final Q5YIo ivfTYNl(ANa7XE aNa7XE, androidx.compose.runtime.SFMiYa sFMiYa, int i10) {
        if (androidx.compose.runtime.Gyx10a.d3penA()) {
            androidx.compose.runtime.Gyx10a.rrOpSI(-1485016250, i10, -1, "androidx.compose.foundation.layout.asPaddingValues (WindowInsets.kt:244)");
        }
        O0DWnU o0DWnU = new O0DWnU(aNa7XE, (fxz8mb.LNd998w) sFMiYa.gA0EO(androidx.compose.ui.platform.CuakH3s9.ivfTYNl()));
        if (androidx.compose.runtime.Gyx10a.d3penA()) {
            androidx.compose.runtime.Gyx10a.m7KrVcu();
        }
        return o0DWnU;
    }

    public static final ANa7XE oZ7qYn(ANa7XE aNa7XE, int i10) {
        return new AL02fFI(aNa7XE, i10, null);
    }

    public static final Q5YIo osx7Pl0E(ANa7XE aNa7XE, fxz8mb.LNd998w lNd998w) {
        return new O0DWnU(aNa7XE, lNd998w);
    }

    public static final ANa7XE rjljd6i(ANa7XE aNa7XE, ANa7XE aNa7XE2) {
        return new OhhnIqrf(aNa7XE, aNa7XE2);
    }

    public static /* synthetic */ ANa7XE zDWsfFRp(float f10, float f11, float f12, float f13, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            f10 = fxz8mb.GU39Hcg.qLLw0g(0);
        }
        if ((i10 & 2) != 0) {
            f11 = fxz8mb.GU39Hcg.qLLw0g(0);
        }
        if ((i10 & 4) != 0) {
            f12 = fxz8mb.GU39Hcg.qLLw0g(0);
        }
        if ((i10 & 8) != 0) {
            f13 = fxz8mb.GU39Hcg.qLLw0g(0);
        }
        return eLbhX59K(f10, f11, f12, f13);
    }
}
