package androidx.compose.foundation.lazy.grid;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public abstract class XbU7b {
    public static final androidx.compose.foundation.lazy.layout.VVpVRy eszJ2B0a(AfGFIA afGFIA, androidx.compose.runtime.SFMiYa sFMiYa, int i10) {
        if (androidx.compose.runtime.Gyx10a.d3penA()) {
            androidx.compose.runtime.Gyx10a.rrOpSI(2004349821, i10, -1, "androidx.compose.foundation.lazy.grid.rememberLazyGridBeyondBoundsState (LazyGridBeyondBoundsModifier.kt:23)");
        }
        boolean z10 = (((i10 & 14) ^ 6) > 4 && sFMiYa.mTWLV(afGFIA)) || (i10 & 6) == 4;
        Object objSgXstV = sFMiYa.sgXstV();
        if (z10 || objSgXstV == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
            objSgXstV = new W7Cnq5(afGFIA);
            sFMiYa.z3luKc(objSgXstV);
        }
        W7Cnq5 w7Cnq5 = (W7Cnq5) objSgXstV;
        if (androidx.compose.runtime.Gyx10a.d3penA()) {
            androidx.compose.runtime.Gyx10a.m7KrVcu();
        }
        return w7Cnq5;
    }
}
