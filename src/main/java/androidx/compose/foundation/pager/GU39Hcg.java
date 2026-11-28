package androidx.compose.foundation.pager;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public abstract class GU39Hcg {
    public static final androidx.compose.foundation.lazy.layout.VVpVRy eszJ2B0a(AliKj1I aliKj1I, int i10, androidx.compose.runtime.SFMiYa sFMiYa, int i11) {
        if (androidx.compose.runtime.Gyx10a.d3penA()) {
            androidx.compose.runtime.Gyx10a.rrOpSI(373558254, i11, -1, "androidx.compose.foundation.pager.rememberPagerBeyondBoundsState (PagerBeyondBoundsModifier.kt:25)");
        }
        boolean z10 = ((((i11 & 14) ^ 6) > 4 && sFMiYa.mTWLV(aliKj1I)) || (i11 & 6) == 4) | ((((i11 & 112) ^ 48) > 32 && sFMiYa.n84TFkA9(i10)) || (i11 & 48) == 32);
        Object objSgXstV = sFMiYa.sgXstV();
        if (z10 || objSgXstV == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
            objSgXstV = new HicDZW(aliKj1I, i10);
            sFMiYa.z3luKc(objSgXstV);
        }
        HicDZW hicDZW = (HicDZW) objSgXstV;
        if (androidx.compose.runtime.Gyx10a.d3penA()) {
            androidx.compose.runtime.Gyx10a.m7KrVcu();
        }
        return hicDZW;
    }
}
