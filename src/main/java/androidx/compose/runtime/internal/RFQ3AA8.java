package androidx.compose.runtime.internal;

import androidx.compose.runtime.EfnyevO;
import androidx.compose.runtime.GJpNs6;
import androidx.compose.runtime.Gyx10a;
import androidx.compose.runtime.SFMiYa;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public abstract class RFQ3AA8 {
    public static final Object eszJ2B0a = new Object();

    public static final MY3jR aXYSYCVY(SFMiYa sFMiYa, int i10, boolean z10, Object obj) {
        AAnYcst aAnYcst;
        sFMiYa.sVizei(Integer.rotateLeft(i10, 1), eszJ2B0a);
        Object objSgXstV = sFMiYa.sgXstV();
        if (objSgXstV == SFMiYa.eszJ2B0a.eszJ2B0a()) {
            aAnYcst = new AAnYcst(i10, z10, obj);
            sFMiYa.z3luKc(aAnYcst);
        } else {
            Intrinsics.checkNotNull(objSgXstV, "null cannot be cast to non-null type androidx.compose.runtime.internal.ComposableLambdaImpl");
            aAnYcst = (AAnYcst) objSgXstV;
            aAnYcst.bsO5Vo(obj);
        }
        sFMiYa.gOqrBax();
        return aAnYcst;
    }

    public static final int dUI84(int i10) {
        return eszJ2B0a(1, i10);
    }

    public static final MY3jR eLbhX59K(int i10, boolean z10, Object obj) {
        return new AAnYcst(i10, z10, obj);
    }

    public static final int eszJ2B0a(int i10, int i11) {
        return i10 << (((i11 % 10) * 3) + 1);
    }

    public static final MY3jR ivfTYNl(int i10, boolean z10, Object obj, SFMiYa sFMiYa, int i11) {
        if (Gyx10a.d3penA()) {
            Gyx10a.rrOpSI(-1573003438, i11, -1, "androidx.compose.runtime.internal.rememberComposableLambda (ComposableLambda.kt:628)");
        }
        Object objSgXstV = sFMiYa.sgXstV();
        if (objSgXstV == SFMiYa.eszJ2B0a.eszJ2B0a()) {
            objSgXstV = new AAnYcst(i10, z10, obj);
            sFMiYa.z3luKc(objSgXstV);
        }
        AAnYcst aAnYcst = (AAnYcst) objSgXstV;
        aAnYcst.bsO5Vo(obj);
        if (Gyx10a.d3penA()) {
            Gyx10a.m7KrVcu();
        }
        return aAnYcst;
    }

    public static final boolean osx7Pl0E(GJpNs6 gJpNs6, GJpNs6 gJpNs7) {
        if (gJpNs6 == null) {
            return true;
        }
        if (!(gJpNs6 instanceof EfnyevO) || !(gJpNs7 instanceof EfnyevO)) {
            return false;
        }
        EfnyevO efnyevO = (EfnyevO) gJpNs6;
        return !efnyevO.jAM6dcNA() || Intrinsics.areEqual(gJpNs6, gJpNs7) || Intrinsics.areEqual(efnyevO.rjljd6i(), ((EfnyevO) gJpNs7).rjljd6i());
    }

    public static final int zDWsfFRp(int i10) {
        return eszJ2B0a(2, i10);
    }
}
