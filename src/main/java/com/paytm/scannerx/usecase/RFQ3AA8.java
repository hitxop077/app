package com.paytm.scannerx.usecase;

import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class RFQ3AA8 implements com.paytm.scannerx.usecase.MY3jR {
    public final F6.MY3jR aXYSYCVY;
    public final F6.MY3jR eLbhX59K;
    public final boolean eszJ2B0a;

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes9.dex */
    public static final class AAnYcst extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        public AAnYcst(Continuation<? super AAnYcst> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return RFQ3AA8.this.eszJ2B0a(this);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes9.dex */
    public static final class MY3jR extends SuspendLambda implements Function3 {
        private /* synthetic */ Object L$0;
        /* synthetic */ Object L$1;
        int label;
        final /* synthetic */ RFQ3AA8 this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public MY3jR(Continuation continuation, RFQ3AA8 rfq3aa8) {
            super(3, continuation);
            this.this$0 = rfq3aa8;
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
            return invoke((kotlinx.coroutines.flow.JQAVH) obj, (Boolean) obj2, (Continuation<? super Unit>) obj3);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                kotlinx.coroutines.flow.JQAVH jqavh = (kotlinx.coroutines.flow.JQAVH) this.L$0;
                kotlinx.coroutines.flow.HicDZW hicDZWELbhX59K = this.this$0.eLbhX59K(((Boolean) this.L$1).booleanValue());
                this.label = 1;
                if (kotlinx.coroutines.flow.Lx1jI.bsO5Vo(jqavh, hicDZWELbhX59K, this) == coroutine_suspended) {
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

        public final Object invoke(kotlinx.coroutines.flow.JQAVH jqavh, Boolean bool, Continuation<? super Unit> continuation) {
            MY3jR mY3jR = new MY3jR(continuation, this.this$0);
            mY3jR.L$0 = jqavh;
            mY3jR.L$1 = bool;
            return mY3jR.invokeSuspend(Unit.INSTANCE);
        }
    }

    public RFQ3AA8(boolean z10, F6.MY3jR sensorLightAnalyzer, F6.MY3jR imageLightAnalyzer) {
        Intrinsics.checkNotNullParameter(sensorLightAnalyzer, "sensorLightAnalyzer");
        Intrinsics.checkNotNullParameter(imageLightAnalyzer, "imageLightAnalyzer");
        this.eszJ2B0a = z10;
        this.aXYSYCVY = sensorLightAnalyzer;
        this.eLbhX59K = imageLightAnalyzer;
    }

    public final kotlinx.coroutines.flow.HicDZW eLbhX59K(boolean z10) {
        return z10 ? this.eLbhX59K.zDWsfFRp() : kotlinx.coroutines.flow.Lx1jI.sMxPLer();
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x007e, code lost:
    
        if (kotlinx.coroutines.flow.Lx1jI.eTQUrp(r9, r2, r0) == r1) goto L29;
     */
    @Override // com.paytm.scannerx.usecase.MY3jR
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.Object eszJ2B0a(kotlin.coroutines.Continuation r9) {
        /*
            r8 = this;
            boolean r0 = r9 instanceof com.paytm.scannerx.usecase.RFQ3AA8.AAnYcst
            if (r0 == 0) goto L13
            r0 = r9
            com.paytm.scannerx.usecase.RFQ3AA8$AAnYcst r0 = (com.paytm.scannerx.usecase.RFQ3AA8.AAnYcst) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.paytm.scannerx.usecase.RFQ3AA8$AAnYcst r0 = new com.paytm.scannerx.usecase.RFQ3AA8$AAnYcst
            r0.<init>(r9)
        L18:
            java.lang.Object r9 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 2
            r4 = 0
            r5 = 1
            if (r2 == 0) goto L3d
            if (r2 == r5) goto L35
            if (r2 != r3) goto L2d
            kotlin.ResultKt.throwOnFailure(r9)
            goto L81
        L2d:
            java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r9.<init>(r0)
            throw r9
        L35:
            java.lang.Object r2 = r0.L$0
            com.paytm.scannerx.usecase.RFQ3AA8 r2 = (com.paytm.scannerx.usecase.RFQ3AA8) r2
            kotlin.ResultKt.throwOnFailure(r9)
            goto L6b
        L3d:
            kotlin.ResultKt.throwOnFailure(r9)
            F6.MY3jR r9 = r8.aXYSYCVY
            boolean r9 = r9.aXYSYCVY()
            if (r9 == 0) goto L5d
            F6.MY3jR r9 = r8.aXYSYCVY
            kotlinx.coroutines.flow.HicDZW r9 = r9.zDWsfFRp()
            boolean r2 = r8.eszJ2B0a
            if (r2 == 0) goto L53
            goto L71
        L53:
            com.paytm.scannerx.usecase.RFQ3AA8$MY3jR r2 = new com.paytm.scannerx.usecase.RFQ3AA8$MY3jR
            r2.<init>(r4, r8)
            kotlinx.coroutines.flow.HicDZW r9 = kotlinx.coroutines.flow.Lx1jI.dhljW(r9, r2)
            goto L71
        L5d:
            r0.L$0 = r8
            r0.label = r5
            r6 = 500(0x1f4, double:2.47E-321)
            java.lang.Object r9 = kotlinx.coroutines.VX4rr.aXYSYCVY(r6, r0)
            if (r9 != r1) goto L6a
            goto L80
        L6a:
            r2 = r8
        L6b:
            F6.MY3jR r9 = r2.eLbhX59K
            kotlinx.coroutines.flow.HicDZW r9 = r9.zDWsfFRp()
        L71:
            com.paytm.scannerx.usecase.AAnYcst r2 = new com.paytm.scannerx.usecase.AAnYcst
            r2.<init>(r4)
            r0.L$0 = r4
            r0.label = r3
            java.lang.Object r9 = kotlinx.coroutines.flow.Lx1jI.eTQUrp(r9, r2, r0)
            if (r9 != r1) goto L81
        L80:
            return r1
        L81:
            I6.AAnYcst r9 = I6.RFQ3AA8.eszJ2B0a()
            r9.qLLw0g(r5)
            kotlin.Unit r9 = kotlin.Unit.INSTANCE
            return r9
        */
        throw new UnsupportedOperationException("Method not decompiled: com.paytm.scannerx.usecase.RFQ3AA8.eszJ2B0a(kotlin.coroutines.Continuation):java.lang.Object");
    }
}
