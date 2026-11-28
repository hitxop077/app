package androidx.compose.foundation.lazy;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public abstract class W7Cnq5 {
    public static final androidx.compose.foundation.lazy.layout.VVpVRy eszJ2B0a(PGzD6265 pGzD6265, int i10, androidx.compose.runtime.SFMiYa sFMiYa, int i11) {
        if (androidx.compose.runtime.Gyx10a.d3penA()) {
            androidx.compose.runtime.Gyx10a.rrOpSI(-1877443446, i11, -1, "androidx.compose.foundation.lazy.rememberLazyListBeyondBoundsState (LazyListBeyondBoundsModifier.kt:26)");
        }
        boolean z10 = ((((i11 & 14) ^ 6) > 4 && sFMiYa.mTWLV(pGzD6265)) || (i11 & 6) == 4) | ((((i11 & 112) ^ 48) > 32 && sFMiYa.n84TFkA9(i10)) || (i11 & 48) == 32);
        Object objSgXstV = sFMiYa.sgXstV();
        if (z10 || objSgXstV == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
            objSgXstV = new GU39Hcg(pGzD6265, i10);
            sFMiYa.z3luKc(objSgXstV);
        }
        GU39Hcg gU39Hcg = (GU39Hcg) objSgXstV;
        if (androidx.compose.runtime.Gyx10a.d3penA()) {
            androidx.compose.runtime.Gyx10a.m7KrVcu();
        }
        return gU39Hcg;
    }
}
