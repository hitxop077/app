package androidx.compose.material;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class O0DWnU {
    public static final O0DWnU eszJ2B0a = new O0DWnU();

    public final QLaNltKD eszJ2B0a(float f10, float f11, float f12, float f13, androidx.compose.runtime.SFMiYa sFMiYa, int i10, int i11) {
        if ((i11 & 1) != 0) {
            f10 = fxz8mb.GU39Hcg.qLLw0g(6);
        }
        float f14 = f10;
        if ((i11 & 2) != 0) {
            f11 = fxz8mb.GU39Hcg.qLLw0g(12);
        }
        float f15 = f11;
        if ((i11 & 4) != 0) {
            f12 = fxz8mb.GU39Hcg.qLLw0g(8);
        }
        float f16 = f12;
        if ((i11 & 8) != 0) {
            f13 = fxz8mb.GU39Hcg.qLLw0g(8);
        }
        float f17 = f13;
        if (androidx.compose.runtime.Gyx10a.d3penA()) {
            androidx.compose.runtime.Gyx10a.rrOpSI(380403812, i10, -1, "androidx.compose.material.FloatingActionButtonDefaults.elevation (FloatingActionButton.kt:248)");
        }
        boolean z10 = ((((i10 & 14) ^ 6) > 4 && sFMiYa.oyaOvpOs(f14)) || (i10 & 6) == 4) | ((((i10 & 112) ^ 48) > 32 && sFMiYa.oyaOvpOs(f15)) || (i10 & 48) == 32) | ((((i10 & 896) ^ 384) > 256 && sFMiYa.oyaOvpOs(f16)) || (i10 & 384) == 256) | ((((i10 & 7168) ^ 3072) > 2048 && sFMiYa.oyaOvpOs(f17)) || (i10 & 3072) == 2048);
        Object objSgXstV = sFMiYa.sgXstV();
        if (z10 || objSgXstV == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
            JmXmcSi jmXmcSi = new JmXmcSi(f14, f15, f16, f17, null);
            sFMiYa.z3luKc(jmXmcSi);
            objSgXstV = jmXmcSi;
        }
        JmXmcSi jmXmcSi2 = (JmXmcSi) objSgXstV;
        if (androidx.compose.runtime.Gyx10a.d3penA()) {
            androidx.compose.runtime.Gyx10a.m7KrVcu();
        }
        return jmXmcSi2;
    }
}
