package net.one97.paytm.moneytransfer.eas_revamp.usecase.postpaid;

import android.content.Context;
import com.android.volley.NetworkResponse;
import com.paytm.network.CJRCommonNetworkCall;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.SFMiYa;
import kotlinx.coroutines.VI3TfJlk;
import net.one97.paytm.moneytransfer.base.helper.UhFXwfhx;
import net.one97.paytm.upi.transaction.common.models.payment.InstrumentData;
import net.one97.paytm.upi.transaction.common.models.payment.PaymentBaseClass;
import net.one97.paytm.upi.transaction.common.models.payment.PaymentInstrumentItem;
import p230hf.PostpaidTransactionEligibilityResponse;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
public final class MY3jR {
    public final String aXYSYCVY;
    public final Context eszJ2B0a;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst implements Df.RFQ3AA8 {
        public final /* synthetic */ MY3jR aXYSYCVY;
        public final /* synthetic */ SFMiYa eszJ2B0a;

        public AAnYcst(SFMiYa sFMiYa, MY3jR mY3jR) {
            this.eszJ2B0a = sFMiYa;
            this.aXYSYCVY = mY3jR;
        }

        @Override // Df.RFQ3AA8
        public void onError(NetworkResponse networkResponse, boolean z10) {
            if (this.eszJ2B0a.isActive()) {
                if (z10) {
                    SFMiYa sFMiYa = this.eszJ2B0a;
                    Result.Companion companion = Result.INSTANCE;
                    sFMiYa.resumeWith(Result.m429constructorimpl(net.one97.paytm.moneytransfer.eas_revamp.usecase.postpaid.AAnYcst.LNd998w.eszJ2B0a));
                } else {
                    SFMiYa sFMiYa2 = this.eszJ2B0a;
                    Result.Companion companion2 = Result.INSTANCE;
                    sFMiYa2.resumeWith(Result.m429constructorimpl(net.one97.paytm.moneytransfer.eas_revamp.usecase.postpaid.AAnYcst.MY3jR.eszJ2B0a));
                }
            }
        }

        @Override // Df.RFQ3AA8
        public void onSuccess(String rawResponse, PostpaidTransactionEligibilityResponse postpaidTransactionEligibilityResponse) {
            Intrinsics.checkNotNullParameter(rawResponse, "rawResponse");
            if (this.eszJ2B0a.isActive()) {
                if (postpaidTransactionEligibilityResponse == null || !this.aXYSYCVY.oZ7qYn(postpaidTransactionEligibilityResponse)) {
                    SFMiYa sFMiYa = this.eszJ2B0a;
                    Result.Companion companion = Result.INSTANCE;
                    sFMiYa.resumeWith(Result.m429constructorimpl(net.one97.paytm.moneytransfer.eas_revamp.usecase.postpaid.AAnYcst.MY3jR.eszJ2B0a));
                } else {
                    SFMiYa sFMiYa2 = this.eszJ2B0a;
                    Result.Companion companion2 = Result.INSTANCE;
                    sFMiYa2.resumeWith(Result.m429constructorimpl(new net.one97.paytm.moneytransfer.eas_revamp.usecase.postpaid.AAnYcst.RFQ3AA8(postpaidTransactionEligibilityResponse, rawResponse)));
                }
            }
        }
    }

    /* JADX INFO: renamed from: net.one97.paytm.moneytransfer.eas_revamp.usecase.postpaid.MY3jR$MY3jR, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Obfuscated */
    public /* synthetic */ class C1671MY3jR {
        public static final /* synthetic */ int[] eszJ2B0a;

        static {
            int[] iArr = new int[net.one97.paytm.moneytransfer.eas_revamp.usecase.postpaid.RFQ3AA8.values().length];
            try {
                iArr[net.one97.paytm.moneytransfer.eas_revamp.usecase.postpaid.RFQ3AA8.OAUTH_PRECHECK.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[net.one97.paytm.moneytransfer.eas_revamp.usecase.postpaid.RFQ3AA8.AUTO.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[net.one97.paytm.moneytransfer.eas_revamp.usecase.postpaid.RFQ3AA8.MANUAL_CHECK_BALANCE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            eszJ2B0a = iArr;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class RFQ3AA8 extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        public RFQ3AA8(Continuation<? super RFQ3AA8> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return MY3jR.this.osx7Pl0E(null, null, false, false, this);
        }
    }

    public MY3jR(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.eszJ2B0a = context;
        this.aXYSYCVY = "FetchPostpaidEligibilityUseCase";
    }

    public static /* synthetic */ Object dUI84(MY3jR mY3jR, PaymentBaseClass paymentBaseClass, net.one97.paytm.moneytransfer.eas_revamp.usecase.postpaid.RFQ3AA8 rfq3aa8, boolean z10, boolean z11, Continuation continuation, int i10, Object obj) {
        if ((i10 & 4) != 0) {
            z10 = false;
        }
        if ((i10 & 8) != 0) {
            z11 = false;
        }
        return mY3jR.osx7Pl0E(paymentBaseClass, rfq3aa8, z10, z11, continuation);
    }

    public final He.LNd998w ivfTYNl() {
        He.LNd998w lNd998wEszJ2B0a = Ce.LNd998w.eszJ2B0a(this.eszJ2B0a);
        Intrinsics.checkNotNullExpressionValue(lNd998wEszJ2B0a, "provideMoneyTransferRepository(...)");
        return lNd998wEszJ2B0a;
    }

    public final boolean oZ7qYn(PostpaidTransactionEligibilityResponse postpaidTransactionEligibilityResponse) {
        return StringsKt.equals(postpaidTransactionEligibilityResponse.getStatus(), "SUCCESS", true) && Intrinsics.areEqual(postpaidTransactionEligibilityResponse.getCode(), "200");
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object osx7Pl0E(PaymentBaseClass paymentBaseClass, net.one97.paytm.moneytransfer.eas_revamp.usecase.postpaid.RFQ3AA8 rfq3aa8, boolean z10, boolean z11, Continuation continuation) throws Throwable {
        RFQ3AA8 rfq3aa9;
        PaymentInstrumentItem paymentInstrumentItemAXYSYCVY;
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
        Object objZDWsfFRp = rfq3aa9.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i11 = rfq3aa9.label;
        if (i11 == 0) {
            ResultKt.throwOnFailure(objZDWsfFRp);
            UhFXwfhx uhFXwfhxQ1ORKN = UhFXwfhx.pOWyalWZ.q1ORKN();
            int i12 = C1671MY3jR.eszJ2B0a[rfq3aa8.ordinal()];
            if (i12 != 1) {
                if (i12 != 2) {
                    if (i12 != 3) {
                        throw new NoWhenBranchMatchedException();
                    }
                    if (!uhFXwfhxQ1ORKN.loUCr(this.eszJ2B0a)) {
                        return TuplesKt.to(net.one97.paytm.moneytransfer.eas_revamp.usecase.postpaid.AAnYcst.C1670AAnYcst.eszJ2B0a, null);
                    }
                } else if (!uhFXwfhxQ1ORKN.yfybksym(this.eszJ2B0a)) {
                    return TuplesKt.to(net.one97.paytm.moneytransfer.eas_revamp.usecase.postpaid.AAnYcst.C1670AAnYcst.eszJ2B0a, null);
                }
            } else {
                if (!z11) {
                    return TuplesKt.to(net.one97.paytm.moneytransfer.eas_revamp.usecase.postpaid.AAnYcst.C1670AAnYcst.eszJ2B0a, null);
                }
                if (!z10) {
                    return TuplesKt.to(net.one97.paytm.moneytransfer.eas_revamp.usecase.postpaid.AAnYcst.C1670AAnYcst.eszJ2B0a, null);
                }
            }
            InstrumentData instrumentData = paymentBaseClass.getInstrumentData();
            paymentInstrumentItemAXYSYCVY = LNd998w.aXYSYCVY(instrumentData != null ? instrumentData.getSourceInstruments() : null);
            if (paymentInstrumentItemAXYSYCVY == null && rfq3aa8 != net.one97.paytm.moneytransfer.eas_revamp.usecase.postpaid.RFQ3AA8.OAUTH_PRECHECK) {
                return TuplesKt.to(net.one97.paytm.moneytransfer.eas_revamp.usecase.postpaid.AAnYcst.C1670AAnYcst.eszJ2B0a, null);
            }
            if (rfq3aa8 == net.one97.paytm.moneytransfer.eas_revamp.usecase.postpaid.RFQ3AA8.AUTO && paymentInstrumentItemAXYSYCVY != null && !LNd998w.zDWsfFRp(paymentInstrumentItemAXYSYCVY)) {
                return TuplesKt.to(net.one97.paytm.moneytransfer.eas_revamp.usecase.postpaid.AAnYcst.C1670AAnYcst.eszJ2B0a, null);
            }
            p230hf.AAnYcst aAnYcst = new p230hf.AAnYcst(null, null, 3, null);
            rfq3aa9.L$0 = paymentInstrumentItemAXYSYCVY;
            rfq3aa9.label = 1;
            objZDWsfFRp = zDWsfFRp(aAnYcst, rfq3aa9);
            if (objZDWsfFRp == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            paymentInstrumentItemAXYSYCVY = (PaymentInstrumentItem) rfq3aa9.L$0;
            ResultKt.throwOnFailure(objZDWsfFRp);
        }
        return TuplesKt.to(objZDWsfFRp, paymentInstrumentItemAXYSYCVY);
    }

    public final Object zDWsfFRp(p230hf.AAnYcst aAnYcst, Continuation continuation) throws Throwable {
        VI3TfJlk vI3TfJlk = new VI3TfJlk(IntrinsicsKt.intercepted(continuation), 1);
        vI3TfJlk.z3luKc();
        ivfTYNl().mTWLV(this.eszJ2B0a, aAnYcst, new AAnYcst(vI3TfJlk, this), CJRCommonNetworkCall.VerticalId.TPAP_MONEYTRANSFER);
        Object objSMxPLer = vI3TfJlk.sMxPLer();
        if (objSMxPLer == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            DebugProbesKt.probeCoroutineSuspended(continuation);
        }
        return objSMxPLer;
    }
}
