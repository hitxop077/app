package androidx.compose.runtime;

import kotlin.collections.ArraysKt;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public abstract /* synthetic */ class AWBQ0Hz {
    public static final androidx.compose.runtime.snapshots.Jg4Z0Io9 aXYSYCVY(Object... objArr) {
        androidx.compose.runtime.snapshots.Jg4Z0Io9 jg4Z0Io9 = new androidx.compose.runtime.snapshots.Jg4Z0Io9();
        jg4Z0Io9.addAll(ArraysKt.toList(objArr));
        return jg4Z0Io9;
    }

    public static final androidx.compose.runtime.snapshots.H8UuVVi eLbhX59K() {
        return new androidx.compose.runtime.snapshots.H8UuVVi();
    }

    public static final androidx.compose.runtime.snapshots.Jg4Z0Io9 eszJ2B0a() {
        return new androidx.compose.runtime.snapshots.Jg4Z0Io9();
    }

    public static /* synthetic */ FjjWA4N ivfTYNl(Object obj, KeEzd6Yp keEzd6Yp, int i10, Object obj2) {
        if ((i10 & 2) != 0) {
            keEzd6Yp = SvaBAkIt.oyaOvpOs();
        }
        return SvaBAkIt.rjljd6i(obj, keEzd6Yp);
    }

    public static final QwG7ExJ osx7Pl0E(Object obj, SFMiYa sFMiYa, int i10) {
        if (Gyx10a.d3penA()) {
            Gyx10a.rrOpSI(-1058319986, i10, -1, "androidx.compose.runtime.rememberUpdatedState (SnapshotState.kt:309)");
        }
        Object objSgXstV = sFMiYa.sgXstV();
        if (objSgXstV == SFMiYa.eszJ2B0a.eszJ2B0a()) {
            objSgXstV = ivfTYNl(obj, null, 2, null);
            sFMiYa.z3luKc(objSgXstV);
        }
        FjjWA4N fjjWA4N = (FjjWA4N) objSgXstV;
        fjjWA4N.setValue(obj);
        if (Gyx10a.d3penA()) {
            Gyx10a.m7KrVcu();
        }
        return fjjWA4N;
    }

    public static final FjjWA4N zDWsfFRp(Object obj, KeEzd6Yp keEzd6Yp) {
        return AAnYcst.zDWsfFRp(obj, keEzd6Yp);
    }
}
