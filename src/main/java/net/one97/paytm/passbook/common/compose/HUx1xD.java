package net.one97.paytm.passbook.common.compose;

import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
public abstract class HUx1xD {
    public static final FtzTzIH2 aXYSYCVY(androidx.compose.runtime.SFMiYa sFMiYa, int i10) {
        sFMiYa.rJCQt16(-1897752022);
        if (androidx.compose.runtime.Gyx10a.d3penA()) {
            androidx.compose.runtime.Gyx10a.rrOpSI(-1897752022, i10, -1, "net.one97.paytm.passbook.common.compose.rememberSwipeRevealListState (SwipeRevealListState.kt:109)");
        }
        Object objSgXstV = sFMiYa.sgXstV();
        androidx.compose.runtime.SFMiYa.MY3jR mY3jR = androidx.compose.runtime.SFMiYa.eszJ2B0a;
        if (objSgXstV == mY3jR.eszJ2B0a()) {
            androidx.compose.runtime.AliKj1I aliKj1I = new androidx.compose.runtime.AliKj1I(androidx.compose.runtime.CWlPQz9u.qLLw0g(EmptyCoroutineContext.INSTANCE, sFMiYa));
            sFMiYa.z3luKc(aliKj1I);
            objSgXstV = aliKj1I;
        }
        kotlinx.coroutines.QLaNltKD qLaNltKDEszJ2B0a = ((androidx.compose.runtime.AliKj1I) objSgXstV).eszJ2B0a();
        sFMiYa.rJCQt16(-2127259884);
        Object objSgXstV2 = sFMiYa.sgXstV();
        if (objSgXstV2 == mY3jR.eszJ2B0a()) {
            objSgXstV2 = new FtzTzIH2(qLaNltKDEszJ2B0a);
            sFMiYa.z3luKc(objSgXstV2);
        }
        FtzTzIH2 ftzTzIH2 = (FtzTzIH2) objSgXstV2;
        sFMiYa.uYRSwDm();
        if (androidx.compose.runtime.Gyx10a.d3penA()) {
            androidx.compose.runtime.Gyx10a.m7KrVcu();
        }
        sFMiYa.uYRSwDm();
        return ftzTzIH2;
    }

    public static final FtzTzIH2 eszJ2B0a(kotlinx.coroutines.QLaNltKD scope) {
        Intrinsics.checkNotNullParameter(scope, "scope");
        return new FtzTzIH2(scope);
    }
}
