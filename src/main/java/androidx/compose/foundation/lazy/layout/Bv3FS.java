package androidx.compose.foundation.lazy.layout;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public abstract class Bv3FS {
    public static final androidx.compose.ui.JQAVH aXYSYCVY(androidx.compose.ui.JQAVH jqavh, VVpVRy vVpVRy, JQAVH jqavh2, boolean z10, fxz8mb.AXWzg4r aXWzg4r, androidx.compose.foundation.gestures.AliKj1I aliKj1I, boolean z11, androidx.compose.runtime.SFMiYa sFMiYa, int i10) {
        if (androidx.compose.runtime.Gyx10a.d3penA()) {
            androidx.compose.runtime.Gyx10a.rrOpSI(1331498025, i10, -1, "androidx.compose.foundation.lazy.layout.lazyLayoutBeyondBoundsModifier (LazyLayoutBeyondBoundsModifierLocal.kt:51)");
        }
        if (z11) {
            sFMiYa.rJCQt16(-1890632411);
            boolean z12 = ((((i10 & 112) ^ 48) > 32 && sFMiYa.mTWLV(vVpVRy)) || (i10 & 48) == 32) | ((((i10 & 896) ^ 384) > 256 && sFMiYa.mTWLV(jqavh2)) || (i10 & 384) == 256) | ((((i10 & 7168) ^ 3072) > 2048 && sFMiYa.rtsRj(z10)) || (i10 & 3072) == 2048) | ((((57344 & i10) ^ 24576) > 16384 && sFMiYa.mTWLV(aXWzg4r)) || (i10 & 24576) == 16384) | ((((458752 & i10) ^ 196608) > 131072 && sFMiYa.mTWLV(aliKj1I)) || (i10 & 196608) == 131072);
            Object objSgXstV = sFMiYa.sgXstV();
            if (z12 || objSgXstV == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                Lx1jI lx1jI = new Lx1jI(vVpVRy, jqavh2, z10, aXWzg4r, aliKj1I);
                sFMiYa.z3luKc(lx1jI);
                objSgXstV = lx1jI;
            }
            jqavh = jqavh.ivfTYNl((Lx1jI) objSgXstV);
            sFMiYa.uYRSwDm();
        } else {
            sFMiYa.rJCQt16(-1890658823);
            sFMiYa.uYRSwDm();
        }
        if (androidx.compose.runtime.Gyx10a.d3penA()) {
            androidx.compose.runtime.Gyx10a.m7KrVcu();
        }
        return jqavh;
    }

    public static final Void eLbhX59K() {
        throw new IllegalStateException("Lazy list does not support beyond bounds layout for the specified direction");
    }
}
