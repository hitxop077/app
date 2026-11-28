package androidx.compose.foundation.lazy;

import androidx.compose.foundation.lazy.layout.RNKsLmd;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public abstract class IMpOqqn {
    public static final RNKsLmd eszJ2B0a(PGzD6265 pGzD6265, boolean z10, androidx.compose.runtime.SFMiYa sFMiYa, int i10) {
        if (androidx.compose.runtime.Gyx10a.d3penA()) {
            androidx.compose.runtime.Gyx10a.rrOpSI(596174919, i10, -1, "androidx.compose.foundation.lazy.rememberLazyListSemanticState (LazyListSemantics.kt:26)");
        }
        boolean z11 = ((((i10 & 14) ^ 6) > 4 && sFMiYa.mTWLV(pGzD6265)) || (i10 & 6) == 4) | ((((i10 & 112) ^ 48) > 32 && sFMiYa.rtsRj(z10)) || (i10 & 48) == 32);
        Object objSgXstV = sFMiYa.sgXstV();
        if (z11 || objSgXstV == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
            objSgXstV = N1vNRFSd.eszJ2B0a(pGzD6265, z10);
            sFMiYa.z3luKc(objSgXstV);
        }
        RNKsLmd rNKsLmd = (RNKsLmd) objSgXstV;
        if (androidx.compose.runtime.Gyx10a.d3penA()) {
            androidx.compose.runtime.Gyx10a.m7KrVcu();
        }
        return rNKsLmd;
    }
}
