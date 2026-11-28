package androidx.compose.runtime;

import java.util.Arrays;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public abstract class CWlPQz9u {
    public static final O0DWnU eszJ2B0a = new O0DWnU();

    public static final void aXYSYCVY(Object obj, Object obj2, Function1 function1, SFMiYa sFMiYa, int i10) {
        if (Gyx10a.d3penA()) {
            Gyx10a.rrOpSI(1429097729, i10, -1, "androidx.compose.runtime.DisposableEffect (Effects.kt:195)");
        }
        boolean zMTWLV = sFMiYa.mTWLV(obj) | sFMiYa.mTWLV(obj2);
        Object objSgXstV = sFMiYa.sgXstV();
        if (zMTWLV || objSgXstV == SFMiYa.eszJ2B0a.eszJ2B0a()) {
            objSgXstV = new QChIE25g(function1);
            sFMiYa.z3luKc(objSgXstV);
        }
        if (Gyx10a.d3penA()) {
            Gyx10a.m7KrVcu();
        }
    }

    public static final void dUI84(Object obj, Function2 function2, SFMiYa sFMiYa, int i10) {
        if (Gyx10a.d3penA()) {
            Gyx10a.rrOpSI(1179185413, i10, -1, "androidx.compose.runtime.LaunchedEffect (Effects.kt:337)");
        }
        CoroutineContext coroutineContextFk0tr = sFMiYa.fk0tr();
        boolean zMTWLV = sFMiYa.mTWLV(obj);
        Object objSgXstV = sFMiYa.sgXstV();
        if (zMTWLV || objSgXstV == SFMiYa.eszJ2B0a.eszJ2B0a()) {
            objSgXstV = new TPlO3(coroutineContextFk0tr, function2);
            sFMiYa.z3luKc(objSgXstV);
        }
        if (Gyx10a.d3penA()) {
            Gyx10a.m7KrVcu();
        }
    }

    public static final void eLbhX59K(Object obj, Function1 function1, SFMiYa sFMiYa, int i10) {
        if (Gyx10a.d3penA()) {
            Gyx10a.rrOpSI(-1371986847, i10, -1, "androidx.compose.runtime.DisposableEffect (Effects.kt:155)");
        }
        boolean zMTWLV = sFMiYa.mTWLV(obj);
        Object objSgXstV = sFMiYa.sgXstV();
        if (zMTWLV || objSgXstV == SFMiYa.eszJ2B0a.eszJ2B0a()) {
            objSgXstV = new QChIE25g(function1);
            sFMiYa.z3luKc(objSgXstV);
        }
        if (Gyx10a.d3penA()) {
            Gyx10a.m7KrVcu();
        }
    }

    public static final void eszJ2B0a(Object obj, Object obj2, Object obj3, Function1 function1, SFMiYa sFMiYa, int i10) {
        if (Gyx10a.d3penA()) {
            Gyx10a.rrOpSI(-1239538271, i10, -1, "androidx.compose.runtime.DisposableEffect (Effects.kt:236)");
        }
        boolean zMTWLV = sFMiYa.mTWLV(obj) | sFMiYa.mTWLV(obj2) | sFMiYa.mTWLV(obj3);
        Object objSgXstV = sFMiYa.sgXstV();
        if (zMTWLV || objSgXstV == SFMiYa.eszJ2B0a.eszJ2B0a()) {
            objSgXstV = new QChIE25g(function1);
            sFMiYa.z3luKc(objSgXstV);
        }
        if (Gyx10a.d3penA()) {
            Gyx10a.m7KrVcu();
        }
    }

    public static final void ivfTYNl(Object obj, Object obj2, Object obj3, Function2 function2, SFMiYa sFMiYa, int i10) {
        if (Gyx10a.d3penA()) {
            Gyx10a.rrOpSI(-54093371, i10, -1, "androidx.compose.runtime.LaunchedEffect (Effects.kt:384)");
        }
        CoroutineContext coroutineContextFk0tr = sFMiYa.fk0tr();
        boolean zMTWLV = sFMiYa.mTWLV(obj) | sFMiYa.mTWLV(obj2) | sFMiYa.mTWLV(obj3);
        Object objSgXstV = sFMiYa.sgXstV();
        if (zMTWLV || objSgXstV == SFMiYa.eszJ2B0a.eszJ2B0a()) {
            objSgXstV = new TPlO3(coroutineContextFk0tr, function2);
            sFMiYa.z3luKc(objSgXstV);
        }
        if (Gyx10a.d3penA()) {
            Gyx10a.m7KrVcu();
        }
    }

    public static final void oZ7qYn(Object[] objArr, Function2 function2, SFMiYa sFMiYa, int i10) {
        if (Gyx10a.d3penA()) {
            Gyx10a.rrOpSI(-139560008, i10, -1, "androidx.compose.runtime.LaunchedEffect (Effects.kt:410)");
        }
        CoroutineContext coroutineContextFk0tr = sFMiYa.fk0tr();
        boolean zMTWLV = false;
        for (Object obj : Arrays.copyOf(objArr, objArr.length)) {
            zMTWLV |= sFMiYa.mTWLV(obj);
        }
        Object objSgXstV = sFMiYa.sgXstV();
        if (zMTWLV || objSgXstV == SFMiYa.eszJ2B0a.eszJ2B0a()) {
            sFMiYa.z3luKc(new TPlO3(coroutineContextFk0tr, function2));
        }
        if (Gyx10a.d3penA()) {
            Gyx10a.m7KrVcu();
        }
    }

    public static final void osx7Pl0E(Object obj, Object obj2, Function2 function2, SFMiYa sFMiYa, int i10) {
        if (Gyx10a.d3penA()) {
            Gyx10a.rrOpSI(590241125, i10, -1, "androidx.compose.runtime.LaunchedEffect (Effects.kt:360)");
        }
        CoroutineContext coroutineContextFk0tr = sFMiYa.fk0tr();
        boolean zMTWLV = sFMiYa.mTWLV(obj) | sFMiYa.mTWLV(obj2);
        Object objSgXstV = sFMiYa.sgXstV();
        if (zMTWLV || objSgXstV == SFMiYa.eszJ2B0a.eszJ2B0a()) {
            objSgXstV = new TPlO3(coroutineContextFk0tr, function2);
            sFMiYa.z3luKc(objSgXstV);
        }
        if (Gyx10a.d3penA()) {
            Gyx10a.m7KrVcu();
        }
    }

    public static final kotlinx.coroutines.QLaNltKD qLLw0g(CoroutineContext coroutineContext, SFMiYa sFMiYa) {
        kotlinx.coroutines.IDClkQ0.AAnYcst aAnYcst = kotlinx.coroutines.IDClkQ0.eTQUrp;
        if (coroutineContext.get(aAnYcst) == null) {
            CoroutineContext coroutineContextFk0tr = sFMiYa.fk0tr();
            return kotlinx.coroutines.YcaGN.eszJ2B0a(coroutineContextFk0tr.plus(kotlinx.coroutines.FtzTzIH2.eszJ2B0a((kotlinx.coroutines.IDClkQ0) coroutineContextFk0tr.get(aAnYcst))).plus(coroutineContext));
        }
        kotlinx.coroutines.IMpOqqn iMpOqqnAXYSYCVY = kotlinx.coroutines.HUx1xD.aXYSYCVY(null, 1, null);
        iMpOqqnAXYSYCVY.eszJ2B0a(new IllegalArgumentException("CoroutineContext supplied to rememberCoroutineScope may not include a parent job"));
        return kotlinx.coroutines.YcaGN.eszJ2B0a(iMpOqqnAXYSYCVY);
    }

    public static final void rjljd6i(Function0 function0, SFMiYa sFMiYa, int i10) {
        if (Gyx10a.d3penA()) {
            Gyx10a.rrOpSI(-1288466761, i10, -1, "androidx.compose.runtime.SideEffect (Effects.kt:48)");
        }
        sFMiYa.oZ7qYn(function0);
        if (Gyx10a.d3penA()) {
            Gyx10a.m7KrVcu();
        }
    }

    public static final void zDWsfFRp(Object[] objArr, Function1 function1, SFMiYa sFMiYa, int i10) {
        if (Gyx10a.d3penA()) {
            Gyx10a.rrOpSI(-1307627122, i10, -1, "androidx.compose.runtime.DisposableEffect (Effects.kt:276)");
        }
        boolean zMTWLV = false;
        for (Object obj : Arrays.copyOf(objArr, objArr.length)) {
            zMTWLV |= sFMiYa.mTWLV(obj);
        }
        Object objSgXstV = sFMiYa.sgXstV();
        if (zMTWLV || objSgXstV == SFMiYa.eszJ2B0a.eszJ2B0a()) {
            sFMiYa.z3luKc(new QChIE25g(function1));
        }
        if (Gyx10a.d3penA()) {
            Gyx10a.m7KrVcu();
        }
    }
}
