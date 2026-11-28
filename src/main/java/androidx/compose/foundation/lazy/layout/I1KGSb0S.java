package androidx.compose.foundation.lazy.layout;

import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public abstract class I1KGSb0S {
    public static final float aXYSYCVY(int i10, int i11) {
        return i11 + (i10 * 500);
    }

    public static final androidx.compose.ui.JQAVH eLbhX59K(androidx.compose.ui.JQAVH jqavh, Function0 function0, RNKsLmd rNKsLmd, androidx.compose.foundation.gestures.AliKj1I aliKj1I, boolean z10, boolean z11, androidx.compose.runtime.SFMiYa sFMiYa, int i10) {
        if (androidx.compose.runtime.Gyx10a.d3penA()) {
            androidx.compose.runtime.Gyx10a.rrOpSI(1070136913, i10, -1, "androidx.compose.foundation.lazy.layout.lazyLayoutSemantics (LazyLayoutSemantics.kt:46)");
        }
        androidx.compose.ui.JQAVH jqavhIvfTYNl = jqavh.ivfTYNl(new LazyLayoutSemanticsModifier(function0, rNKsLmd, aliKj1I, z10, z11));
        if (androidx.compose.runtime.Gyx10a.d3penA()) {
            androidx.compose.runtime.Gyx10a.m7KrVcu();
        }
        return jqavhIvfTYNl;
    }

    public static final float eszJ2B0a(int i10, int i11, boolean z10) {
        return z10 ? aXYSYCVY(i10, i11) + 100 : aXYSYCVY(i10, i11);
    }
}
