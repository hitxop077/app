package com.paytm.android.pd.common.compose;

import androidx.compose.runtime.QwG7ExJ;
import androidx.compose.runtime.SvaBAkIt;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
public abstract class HicDZW {

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR extends SuspendLambda implements Function2 {
        final /* synthetic */ float $expandedHeight;
        final /* synthetic */ W7Cnq5 $state;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public MY3jR(W7Cnq5 w7Cnq5, float f10, Continuation<? super MY3jR> continuation) {
            super(2, continuation);
            this.$state = w7Cnq5;
            this.$expandedHeight = f10;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new MY3jR(this.$state, this.$expandedHeight, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            if (!this.$state.eLbhX59K()) {
                this.$state.oZ7qYn(this.$expandedHeight);
            }
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(kotlinx.coroutines.QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((MY3jR) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    public static final N1vNRFSd aXYSYCVY(float f10, float f11, androidx.compose.foundation.lazy.PGzD6265 lazyListState, androidx.compose.runtime.SFMiYa sFMiYa, int i10, int i11) {
        Intrinsics.checkNotNullParameter(lazyListState, "lazyListState");
        sFMiYa.rJCQt16(-217928858);
        final float fQLLw0g = (i11 & 1) != 0 ? fxz8mb.GU39Hcg.qLLw0g(96) : f10;
        final float fQLLw0g2 = (i11 & 2) != 0 ? fxz8mb.GU39Hcg.qLLw0g(56) : f11;
        if (androidx.compose.runtime.Gyx10a.d3penA()) {
            androidx.compose.runtime.Gyx10a.rrOpSI(-217928858, i10, -1, "com.paytm.android.pd.common.compose.rememberCollapsingHeaderState (CollapsingHeaderState.kt:77)");
        }
        sFMiYa.rJCQt16(-78477027);
        int i12 = (i10 & 14) ^ 6;
        boolean z10 = true;
        boolean z11 = ((i12 > 4 && sFMiYa.oyaOvpOs(fQLLw0g)) || (i10 & 6) == 4) | ((((i10 & 112) ^ 48) > 32 && sFMiYa.oyaOvpOs(fQLLw0g2)) || (i10 & 48) == 32) | ((((i10 & 896) ^ 384) > 256 && sFMiYa.mTWLV(lazyListState)) || (i10 & 384) == 256);
        Object objSgXstV = sFMiYa.sgXstV();
        if (z11 || objSgXstV == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
            objSgXstV = new W7Cnq5(fQLLw0g, fQLLw0g2, lazyListState, null);
            sFMiYa.z3luKc(objSgXstV);
        }
        W7Cnq5 w7Cnq5 = (W7Cnq5) objSgXstV;
        sFMiYa.uYRSwDm();
        final QwG7ExJ qwG7ExJELbhX59K = androidx.compose.animation.core.RFQ3AA8.eLbhX59K(w7Cnq5.dUI84(), null, null, null, sFMiYa, 0, 14);
        sFMiYa.rJCQt16(-78469250);
        Object objSgXstV2 = sFMiYa.sgXstV();
        androidx.compose.runtime.SFMiYa.MY3jR mY3jR = androidx.compose.runtime.SFMiYa.eszJ2B0a;
        if (objSgXstV2 == mY3jR.eszJ2B0a()) {
            objSgXstV2 = SvaBAkIt.ivfTYNl(new Function0() { // from class: com.paytm.android.pd.common.compose.GU39Hcg
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return Float.valueOf(HicDZW.zDWsfFRp(fQLLw0g2, fQLLw0g, qwG7ExJELbhX59K));
                }
            });
            sFMiYa.z3luKc(objSgXstV2);
        }
        QwG7ExJ qwG7ExJ = (QwG7ExJ) objSgXstV2;
        sFMiYa.uYRSwDm();
        Boolean boolValueOf = Boolean.valueOf(w7Cnq5.eLbhX59K());
        sFMiYa.rJCQt16(-78462446);
        boolean zMTWLV = sFMiYa.mTWLV(w7Cnq5);
        if ((i12 <= 4 || !sFMiYa.oyaOvpOs(fQLLw0g)) && (i10 & 6) != 4) {
            z10 = false;
        }
        boolean z12 = zMTWLV | z10;
        Object objSgXstV3 = sFMiYa.sgXstV();
        if (z12 || objSgXstV3 == mY3jR.eszJ2B0a()) {
            objSgXstV3 = new MY3jR(w7Cnq5, fQLLw0g, null);
            sFMiYa.z3luKc(objSgXstV3);
        }
        sFMiYa.uYRSwDm();
        androidx.compose.runtime.CWlPQz9u.dUI84(boolValueOf, (Function2) objSgXstV3, sFMiYa, 0);
        float fELbhX59K = eLbhX59K(qwG7ExJELbhX59K);
        float fIvfTYNl = ivfTYNl(qwG7ExJ);
        sFMiYa.rJCQt16(-78458848);
        boolean zOyaOvpOs = sFMiYa.oyaOvpOs(fELbhX59K) | sFMiYa.mTWLV(w7Cnq5) | sFMiYa.oyaOvpOs(fIvfTYNl);
        Object objSgXstV4 = sFMiYa.sgXstV();
        if (zOyaOvpOs || objSgXstV4 == mY3jR.eszJ2B0a()) {
            objSgXstV4 = new N1vNRFSd(w7Cnq5, eLbhX59K(qwG7ExJELbhX59K), ivfTYNl(qwG7ExJ), null);
            sFMiYa.z3luKc(objSgXstV4);
        }
        N1vNRFSd n1vNRFSd = (N1vNRFSd) objSgXstV4;
        sFMiYa.uYRSwDm();
        if (androidx.compose.runtime.Gyx10a.d3penA()) {
            androidx.compose.runtime.Gyx10a.m7KrVcu();
        }
        sFMiYa.uYRSwDm();
        return n1vNRFSd;
    }

    public static final float eLbhX59K(QwG7ExJ qwG7ExJ) {
        return ((fxz8mb.GU39Hcg) qwG7ExJ.getValue()).rJCQt16();
    }

    public static final float ivfTYNl(QwG7ExJ qwG7ExJ) {
        return ((Number) qwG7ExJ.getValue()).floatValue();
    }

    public static final float zDWsfFRp(float f10, float f11, QwG7ExJ qwG7ExJ) {
        return (eLbhX59K(qwG7ExJ) - f10) / (f11 - f10);
    }
}
