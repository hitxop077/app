package androidx.compose.foundation.pager;

import androidx.compose.foundation.lazy.layout.RNKsLmd;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public abstract class RkdvoZ {
    public static final RNKsLmd eszJ2B0a(AliKj1I aliKj1I, boolean z10, androidx.compose.runtime.SFMiYa sFMiYa, int i10) {
        if (androidx.compose.runtime.Gyx10a.d3penA()) {
            androidx.compose.runtime.Gyx10a.rrOpSI(-786344289, i10, -1, "androidx.compose.foundation.pager.rememberPagerSemanticState (PagerSemantics.kt:26)");
        }
        boolean z11 = ((((i10 & 14) ^ 6) > 4 && sFMiYa.mTWLV(aliKj1I)) || (i10 & 6) == 4) | ((((i10 & 112) ^ 48) > 32 && sFMiYa.rtsRj(z10)) || (i10 & 48) == 32);
        Object objSgXstV = sFMiYa.sgXstV();
        if (z11 || objSgXstV == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
            objSgXstV = LNd998w.eszJ2B0a(aliKj1I, z10);
            sFMiYa.z3luKc(objSgXstV);
        }
        RNKsLmd rNKsLmd = (RNKsLmd) objSgXstV;
        if (androidx.compose.runtime.Gyx10a.d3penA()) {
            androidx.compose.runtime.Gyx10a.m7KrVcu();
        }
        return rNKsLmd;
    }
}
