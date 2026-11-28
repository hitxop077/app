package androidx.compose.material.ripple;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public abstract class HicDZW {
    public static final float eszJ2B0a = fxz8mb.GU39Hcg.qLLw0g(10);

    public static final float aXYSYCVY(long j10) {
        return Math.max(fu36n3.VVpVRy.rjljd6i(j10), fu36n3.VVpVRy.dUI84(j10)) * 0.3f;
    }

    public static final float eszJ2B0a(fxz8mb.LNd998w lNd998w, boolean z10, long j10) {
        float fQLLw0g = fu36n3.W7Cnq5.qLLw0g(fu36n3.GU39Hcg.eszJ2B0a(fu36n3.VVpVRy.rjljd6i(j10), fu36n3.VVpVRy.dUI84(j10))) / 2.0f;
        return z10 ? fQLLw0g + lNd998w.wsnPLH(eszJ2B0a) : fQLLw0g;
    }
}
