package net.one97.paytm.passbook.v2.home.ui.component;

import android.content.Context;
import android.view.View;
import androidx.compose.runtime.AWBQ0Hz;
import androidx.compose.runtime.FjjWA4N;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public abstract class O5Z56VT6 {

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR implements androidx.compose.runtime.UvR31Td {
        public final /* synthetic */ FjjWA4N aXYSYCVY;
        public final /* synthetic */ androidx.compose.runtime.O0DWnU eszJ2B0a;

        public MY3jR(androidx.compose.runtime.O0DWnU o0DWnU, FjjWA4N fjjWA4N) {
            this.eszJ2B0a = o0DWnU;
            this.aXYSYCVY = fjjWA4N;
        }

        @Override // androidx.compose.runtime.UvR31Td
        public void dispose() {
            Unit unit;
            try {
                Result.Companion companion = Result.INSTANCE;
                Nc.VI3TfJlk vI3TfJlkOsx7Pl0E = O5Z56VT6.osx7Pl0E(this.aXYSYCVY);
                if (vI3TfJlkOsx7Pl0E != null) {
                    Nc.VI3TfJlk.uYRSwDm(vI3TfJlkOsx7Pl0E, false, 1, null);
                    unit = Unit.INSTANCE;
                } else {
                    unit = null;
                }
                Result.m429constructorimpl(unit);
            } catch (Throwable th2) {
                Result.Companion companion2 = Result.INSTANCE;
                Result.m429constructorimpl(ResultKt.createFailure(th2));
            }
            O5Z56VT6.dUI84(this.aXYSYCVY, null);
        }
    }

    public static final void dUI84(FjjWA4N fjjWA4N, Nc.VI3TfJlk vI3TfJlk) {
        fjjWA4N.setValue(vI3TfJlk);
    }

    public static final Function2 ivfTYNl(androidx.compose.runtime.SFMiYa sFMiYa, int i10) {
        sFMiYa.rJCQt16(1069228294);
        if (androidx.compose.runtime.Gyx10a.d3penA()) {
            androidx.compose.runtime.Gyx10a.rrOpSI(1069228294, i10, -1, "net.one97.paytm.passbook.v2.home.ui.component.rememberShowCombinedBalanceNudge (PBCombinedBalanceNudge.kt:71)");
        }
        final Context context = (Context) sFMiYa.gA0EO(AndroidCompositionLocals_androidKt.dUI84());
        sFMiYa.rJCQt16(-98696482);
        Object objSgXstV = sFMiYa.sgXstV();
        androidx.compose.runtime.SFMiYa.MY3jR mY3jR = androidx.compose.runtime.SFMiYa.eszJ2B0a;
        if (objSgXstV == mY3jR.eszJ2B0a()) {
            objSgXstV = AWBQ0Hz.ivfTYNl(null, null, 2, null);
            sFMiYa.z3luKc(objSgXstV);
        }
        final FjjWA4N fjjWA4N = (FjjWA4N) objSgXstV;
        sFMiYa.uYRSwDm();
        Unit unit = Unit.INSTANCE;
        sFMiYa.rJCQt16(-98694007);
        Object objSgXstV2 = sFMiYa.sgXstV();
        if (objSgXstV2 == mY3jR.eszJ2B0a()) {
            objSgXstV2 = new Function1() { // from class: net.one97.paytm.passbook.v2.home.ui.component.Gyx10a
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return O5Z56VT6.oZ7qYn(fjjWA4N, (androidx.compose.runtime.O0DWnU) obj);
                }
            };
            sFMiYa.z3luKc(objSgXstV2);
        }
        sFMiYa.uYRSwDm();
        androidx.compose.runtime.CWlPQz9u.eLbhX59K(unit, (Function1) objSgXstV2, sFMiYa, 54);
        sFMiYa.rJCQt16(-98689576);
        Object objSgXstV3 = sFMiYa.sgXstV();
        if (objSgXstV3 == mY3jR.eszJ2B0a()) {
            objSgXstV3 = new Function2() { // from class: net.one97.paytm.passbook.v2.home.ui.component.NUIvmoc
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return O5Z56VT6.rjljd6i(context, fjjWA4N, (View) obj, (View) obj2);
                }
            };
            sFMiYa.z3luKc(objSgXstV3);
        }
        Function2 function2 = (Function2) objSgXstV3;
        sFMiYa.uYRSwDm();
        if (androidx.compose.runtime.Gyx10a.d3penA()) {
            androidx.compose.runtime.Gyx10a.m7KrVcu();
        }
        sFMiYa.uYRSwDm();
        return function2;
    }

    public static final androidx.compose.runtime.UvR31Td oZ7qYn(FjjWA4N fjjWA4N, androidx.compose.runtime.O0DWnU DisposableEffect) {
        Intrinsics.checkNotNullParameter(DisposableEffect, "$this$DisposableEffect");
        return new MY3jR(DisposableEffect, fjjWA4N);
    }

    public static final Nc.VI3TfJlk osx7Pl0E(FjjWA4N fjjWA4N) {
        return (Nc.VI3TfJlk) fjjWA4N.getValue();
    }

    public static final Unit rjljd6i(Context context, FjjWA4N fjjWA4N, View content, View anchor) {
        Intrinsics.checkNotNullParameter(content, "content");
        Intrinsics.checkNotNullParameter(anchor, "anchor");
        try {
            Result.Companion companion = Result.INSTANCE;
            Nc.VI3TfJlk vI3TfJlkOsx7Pl0E = osx7Pl0E(fjjWA4N);
            Unit unit = null;
            if (vI3TfJlkOsx7Pl0E != null) {
                Nc.VI3TfJlk.uYRSwDm(vI3TfJlkOsx7Pl0E, false, 1, null);
            }
            dUI84(fjjWA4N, VI3TfJlk.eszJ2B0a.eszJ2B0a(context, content, anchor));
            Nc.VI3TfJlk vI3TfJlkOsx7Pl0E2 = osx7Pl0E(fjjWA4N);
            if (vI3TfJlkOsx7Pl0E2 != null) {
                vI3TfJlkOsx7Pl0E2.bsO5Vo();
                unit = Unit.INSTANCE;
            }
            Result.m429constructorimpl(unit);
        } catch (Throwable th2) {
            Result.Companion companion2 = Result.INSTANCE;
            Result.m429constructorimpl(ResultKt.createFailure(th2));
        }
        return Unit.INSTANCE;
    }
}
