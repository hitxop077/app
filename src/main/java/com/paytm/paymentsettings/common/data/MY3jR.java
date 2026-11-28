package com.paytm.paymentsettings.common.data;

import android.content.Context;
import com.paytm.network.CJRCommonNetworkCallBuilder;
import kotlin.ResultKt;
import kotlin.TypeCastException;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.internal.Intrinsics;
import p617u6.Jg4Z0Io9;
import p617u6.JmXmcSi;
import p617u6.LNd998w;
import p617u6.N1vNRFSd;
import p617u6.SFMiYa;
import p617u6.U080F;
import p617u6.VI3TfJlk;
import p617u6.XR9Xco;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
public final class MY3jR {
    public final CJRCommonNetworkCallBuilder aXYSYCVY;
    public final Context eszJ2B0a;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        int label;
        /* synthetic */ Object result;

        public AAnYcst(Continuation continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return MY3jR.this.aXYSYCVY(null, null, null, this);
        }
    }

    /* JADX INFO: renamed from: com.paytm.paymentsettings.common.data.MY3jR$MY3jR, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Obfuscated */
    public static final class C1188MY3jR extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        int label;
        /* synthetic */ Object result;

        public C1188MY3jR(Continuation continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return MY3jR.this.eszJ2B0a(null, null, null, this);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class RFQ3AA8 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        int label;
        /* synthetic */ Object result;

        public RFQ3AA8(Continuation continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return MY3jR.this.eLbhX59K(null, null, null, this);
        }
    }

    public MY3jR(Context context, CJRCommonNetworkCallBuilder cJRCommonNetworkCallBuilder) {
        Intrinsics.checkParameterIsNotNull(context, "context");
        this.eszJ2B0a = context;
        this.aXYSYCVY = cJRCommonNetworkCallBuilder;
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0014  */
    public final Object aXYSYCVY(String str, JmXmcSi jmXmcSi, Jg4Z0Io9 jg4Z0Io9, Continuation continuation) {
        AAnYcst aAnYcst;
        if (continuation instanceof AAnYcst) {
            aAnYcst = (AAnYcst) continuation;
            int i10 = aAnYcst.label;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                aAnYcst.label = i10 - Integer.MIN_VALUE;
            } else {
                aAnYcst = new AAnYcst(continuation);
            }
        } else {
            aAnYcst = new AAnYcst(continuation);
        }
        AAnYcst aAnYcst2 = aAnYcst;
        Object objAXYSYCVY = aAnYcst2.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i11 = aAnYcst2.label;
        if (i11 == 0) {
            ResultKt.throwOnFailure(objAXYSYCVY);
            Context context = this.eszJ2B0a;
            CJRCommonNetworkCallBuilder cJRCommonNetworkCallBuilder = this.aXYSYCVY;
            aAnYcst2.L$0 = this;
            aAnYcst2.L$1 = str;
            aAnYcst2.L$2 = jmXmcSi;
            aAnYcst2.L$3 = jg4Z0Io9;
            aAnYcst2.label = 1;
            objAXYSYCVY = p586t6.MY3jR.aXYSYCVY(context, str, jmXmcSi, jg4Z0Io9, cJRCommonNetworkCallBuilder, aAnYcst2);
            if (objAXYSYCVY == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(objAXYSYCVY);
        }
        if (objAXYSYCVY != null) {
            return (XR9Xco) objAXYSYCVY;
        }
        throw new TypeCastException("null cannot be cast to non-null type com.paytm.paymentsettings.merchantSubscriptions.model.EditSubscriptionResponse");
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0014  */
    public final Object eLbhX59K(String str, p617u6.RFQ3AA8 rfq3aa8, LNd998w lNd998w, Continuation continuation) {
        RFQ3AA8 rfq3aa9;
        if (continuation instanceof RFQ3AA8) {
            rfq3aa9 = (RFQ3AA8) continuation;
            int i10 = rfq3aa9.label;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                rfq3aa9.label = i10 - Integer.MIN_VALUE;
            } else {
                rfq3aa9 = new RFQ3AA8(continuation);
            }
        } else {
            rfq3aa9 = new RFQ3AA8(continuation);
        }
        RFQ3AA8 rfq3aa10 = rfq3aa9;
        Object objELbhX59K = rfq3aa10.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i11 = rfq3aa10.label;
        if (i11 == 0) {
            ResultKt.throwOnFailure(objELbhX59K);
            Context context = this.eszJ2B0a;
            CJRCommonNetworkCallBuilder cJRCommonNetworkCallBuilder = this.aXYSYCVY;
            rfq3aa10.L$0 = this;
            rfq3aa10.L$1 = str;
            rfq3aa10.L$2 = rfq3aa8;
            rfq3aa10.L$3 = lNd998w;
            rfq3aa10.label = 1;
            objELbhX59K = p586t6.MY3jR.eLbhX59K(context, str, rfq3aa8, lNd998w, cJRCommonNetworkCallBuilder, rfq3aa10);
            if (objELbhX59K == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(objELbhX59K);
        }
        if (objELbhX59K != null) {
            return (N1vNRFSd) objELbhX59K;
        }
        throw new TypeCastException("null cannot be cast to non-null type com.paytm.paymentsettings.merchantSubscriptions.model.ActiveSubscriptionResponse");
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0014  */
    public final Object eszJ2B0a(String str, SFMiYa sFMiYa, U080F u080f, Continuation continuation) {
        C1188MY3jR c1188MY3jR;
        if (continuation instanceof C1188MY3jR) {
            c1188MY3jR = (C1188MY3jR) continuation;
            int i10 = c1188MY3jR.label;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c1188MY3jR.label = i10 - Integer.MIN_VALUE;
            } else {
                c1188MY3jR = new C1188MY3jR(continuation);
            }
        } else {
            c1188MY3jR = new C1188MY3jR(continuation);
        }
        C1188MY3jR c1188MY3jR2 = c1188MY3jR;
        Object objEszJ2B0a = c1188MY3jR2.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i11 = c1188MY3jR2.label;
        if (i11 == 0) {
            ResultKt.throwOnFailure(objEszJ2B0a);
            Context context = this.eszJ2B0a;
            CJRCommonNetworkCallBuilder cJRCommonNetworkCallBuilder = this.aXYSYCVY;
            c1188MY3jR2.L$0 = this;
            c1188MY3jR2.L$1 = str;
            c1188MY3jR2.L$2 = sFMiYa;
            c1188MY3jR2.L$3 = u080f;
            c1188MY3jR2.label = 1;
            objEszJ2B0a = p586t6.MY3jR.eszJ2B0a(context, str, sFMiYa, u080f, cJRCommonNetworkCallBuilder, c1188MY3jR2);
            if (objEszJ2B0a == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(objEszJ2B0a);
        }
        if (objEszJ2B0a != null) {
            return (VI3TfJlk) objEszJ2B0a;
        }
        throw new TypeCastException("null cannot be cast to non-null type com.paytm.paymentsettings.merchantSubscriptions.model.AuthorisedEditSubscriptionResponse");
    }
}
