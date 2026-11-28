package com.paytm.utility.imagelib.compose.core;

import androidx.compose.runtime.Gyx10a;
import androidx.compose.runtime.IGmZk;
import androidx.compose.runtime.QwG7ExJ;
import androidx.compose.runtime.SFMiYa;
import androidx.compose.runtime.SvaBAkIt;
import com.paytm.utility.imagelib.VVpVRy;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.HicDZW;
import kotlinx.coroutines.flow.JQAVH;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
public abstract class LNd998w {

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR extends SuspendLambda implements Function2 {
        final /* synthetic */ VVpVRy.MY3jR.C1237MY3jR $request;
        private /* synthetic */ Object L$0;
        int label;

        /* JADX INFO: renamed from: com.paytm.utility.imagelib.compose.core.LNd998w$MY3jR$MY3jR, reason: collision with other inner class name */
        /* JADX INFO: compiled from: Obfuscated */
        public static final class C1240MY3jR implements JQAVH {
            public final /* synthetic */ IGmZk njNibPNp;

            public C1240MY3jR(IGmZk iGmZk) {
                this.njNibPNp = iGmZk;
            }

            @Override // kotlinx.coroutines.flow.JQAVH
            /* JADX INFO: renamed from: eszJ2B0a, reason: merged with bridge method [inline-methods] */
            public final Object emit(RFQ3AA8 rfq3aa8, Continuation continuation) {
                this.njNibPNp.setValue(rfq3aa8);
                return Unit.INSTANCE;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public MY3jR(VVpVRy.MY3jR.C1237MY3jR c1237MY3jR, Continuation<? super MY3jR> continuation) {
            super(2, continuation);
            this.$request = c1237MY3jR;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            MY3jR mY3jR = new MY3jR(this.$request, continuation);
            mY3jR.L$0 = obj;
            return mY3jR;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(IGmZk iGmZk, Continuation<? super Unit> continuation) {
            return ((MY3jR) create(iGmZk, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                IGmZk iGmZk = (IGmZk) this.L$0;
                HicDZW hicDZWEszJ2B0a = N1vNRFSd.eszJ2B0a(this.$request);
                C1240MY3jR c1240MY3jR = new C1240MY3jR(iGmZk);
                this.label = 1;
                if (hicDZWEszJ2B0a.collect(c1240MY3jR, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return Unit.INSTANCE;
        }
    }

    public static final QwG7ExJ eszJ2B0a(VVpVRy.MY3jR.C1237MY3jR request, SFMiYa sFMiYa, int i10) {
        Intrinsics.checkNotNullParameter(request, "request");
        sFMiYa.rJCQt16(1638877037);
        if (Gyx10a.d3penA()) {
            Gyx10a.rrOpSI(1638877037, i10, -1, "com.paytm.utility.imagelib.compose.core.rememberImageState (ImageState.kt:44)");
        }
        RFQ3AA8.AAnYcst aAnYcst = RFQ3AA8.AAnYcst.eszJ2B0a;
        Object objD3penA = request.d3penA();
        sFMiYa.rJCQt16(62922505);
        boolean zANB31q = sFMiYa.aNB31q(request);
        Object objSgXstV = sFMiYa.sgXstV();
        if (zANB31q || objSgXstV == SFMiYa.eszJ2B0a.eszJ2B0a()) {
            objSgXstV = new MY3jR(request, null);
            sFMiYa.z3luKc(objSgXstV);
        }
        sFMiYa.uYRSwDm();
        QwG7ExJ qwG7ExJUYRSwDm = SvaBAkIt.uYRSwDm(aAnYcst, objD3penA, (Function2) objSgXstV, sFMiYa, 6);
        if (Gyx10a.d3penA()) {
            Gyx10a.m7KrVcu();
        }
        sFMiYa.uYRSwDm();
        return qwG7ExJUYRSwDm;
    }
}
