package net.one97.paytm.moneytransfer.eas_revamp.usecase.fallback.profile;

import android.content.Context;
import com.paytm.network.networkstate.NetworkStateConstants;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.moneytransfer.eas.combination.PCRepository;
import net.one97.paytm.moneytransfer.eas_revamp.usecase.fallback.GU39Hcg;
import net.one97.paytm.upi.transaction.common.models.payment.InstrumentData;
import net.one97.paytm.upi.transaction.common.models.payment.PaymentBaseClass;
import net.one97.paytm.upi.transaction.common.models.payment.collectpayment.CollectPaymentModelClass;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
public final class N1vNRFSd {
    public static final MY3jR dUI84 = new MY3jR(null);
    public static final int oZ7qYn = 8;
    public final RFQ3AA8 aXYSYCVY;
    public final net.one97.paytm.moneytransfer.eas_revamp.usecase.fallback.profile.MY3jR eLbhX59K;
    public final LNd998w eszJ2B0a;
    public final XbU7b ivfTYNl;
    public final Context osx7Pl0E;
    public final net.one97.paytm.moneytransfer.eas_revamp.usecase.fallback.profile.AAnYcst zDWsfFRp;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        int label;
        /* synthetic */ Object result;

        public AAnYcst(Continuation<? super AAnYcst> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            Object objEszJ2B0a = N1vNRFSd.this.eszJ2B0a(null, null, null, null, false, this);
            return objEszJ2B0a == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objEszJ2B0a : Result.m428boximpl(objEszJ2B0a);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR {
        public /* synthetic */ MY3jR(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public MY3jR() {
        }
    }

    public N1vNRFSd(LNd998w selfFlowUseCase, RFQ3AA8 mandateFlowUseCase, net.one97.paytm.moneytransfer.eas_revamp.usecase.fallback.profile.MY3jR collectFlowUseCase, net.one97.paytm.moneytransfer.eas_revamp.usecase.fallback.profile.AAnYcst defaultFlowUseCase, XbU7b onboardingChecker, Context context) {
        Intrinsics.checkNotNullParameter(selfFlowUseCase, "selfFlowUseCase");
        Intrinsics.checkNotNullParameter(mandateFlowUseCase, "mandateFlowUseCase");
        Intrinsics.checkNotNullParameter(collectFlowUseCase, "collectFlowUseCase");
        Intrinsics.checkNotNullParameter(defaultFlowUseCase, "defaultFlowUseCase");
        Intrinsics.checkNotNullParameter(onboardingChecker, "onboardingChecker");
        Intrinsics.checkNotNullParameter(context, "context");
        this.eszJ2B0a = selfFlowUseCase;
        this.aXYSYCVY = mandateFlowUseCase;
        this.eLbhX59K = collectFlowUseCase;
        this.zDWsfFRp = defaultFlowUseCase;
        this.ivfTYNl = onboardingChecker;
        this.osx7Pl0E = context;
    }

    /* JADX WARN: Code duplicated, block: B:101:0x022a  */
    /* JADX WARN: Code duplicated, block: B:104:0x023e A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:114:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:115:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:61:0x0144  */
    /* JADX WARN: Code duplicated, block: B:63:0x0159  */
    /* JADX WARN: Code duplicated, block: B:65:0x015d  */
    /* JADX WARN: Code duplicated, block: B:67:0x0174  */
    /* JADX WARN: Code duplicated, block: B:69:0x017a  */
    /* JADX WARN: Code duplicated, block: B:71:0x0180  */
    /* JADX WARN: Code duplicated, block: B:79:0x01b0  */
    /* JADX WARN: Code duplicated, block: B:7:0x0019  */
    /* JADX WARN: Code duplicated, block: B:81:0x01b4  */
    /* JADX WARN: Code duplicated, block: B:83:0x01c5  */
    /* JADX WARN: Code duplicated, block: B:85:0x01cb  */
    /* JADX WARN: Code duplicated, block: B:88:0x01de  */
    /* JADX WARN: Code duplicated, block: B:90:0x01f3  */
    /* JADX WARN: Code duplicated, block: B:92:0x01f9  */
    /* JADX WARN: Code duplicated, block: B:93:0x01fe  */
    /* JADX WARN: Code duplicated, block: B:95:0x0201  */
    /* JADX WARN: Code duplicated, block: B:99:0x0215  */
    public Object eszJ2B0a(PaymentBaseClass paymentBaseClass, GU39Hcg gU39Hcg, net.one97.paytm.pluginupi.AAnYcst aAnYcst, p138ef.LNd998w lNd998w, boolean z10, Continuation continuation) {
        AAnYcst aAnYcst2;
        PaymentBaseClass paymentBaseClass2;
        GU39Hcg gU39Hcg2;
        N1vNRFSd n1vNRFSd;
        PaymentBaseClass paymentBaseClass3;
        GU39Hcg gU39Hcg3;
        W7Cnq5 w7Cnq5;
        Object objAXYSYCVY;
        CollectPaymentModelClass collectPaymentModelClass;
        InstrumentData instrumentData;
        String senderVPA;
        Object objEszJ2B0a;
        String str;
        Object objEszJ2B0a2;
        InstrumentData instrumentData2;
        String receiverAccountRefId;
        net.one97.paytm.pluginupi.AAnYcst aAnYcst3 = aAnYcst;
        if (continuation instanceof AAnYcst) {
            aAnYcst2 = (AAnYcst) continuation;
            int i10 = aAnYcst2.label;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                aAnYcst2.label = i10 - Integer.MIN_VALUE;
            } else {
                aAnYcst2 = new AAnYcst(continuation);
            }
        } else {
            aAnYcst2 = new AAnYcst(continuation);
        }
        Object objELbhX59K = aAnYcst2.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i11 = aAnYcst2.label;
        if (i11 == 0) {
            ResultKt.throwOnFailure(objELbhX59K);
            PCRepository.eszJ2B0a.zPJpxWz(this.osx7Pl0E, "combination_api");
            if (z10) {
                net.one97.paytm.pluginupi.common.repository.N1vNRFSd n1vNRFSdZDWsfFRp = Vj.MY3jR.zDWsfFRp(this.osx7Pl0E, null);
                boolean zGbFHS2 = n1vNRFSdZDWsfFRp.gbFHS2();
                if (!n1vNRFSdZDWsfFRp.pXVfQS()) {
                    Result.Companion companion = Result.INSTANCE;
                    net.one97.paytm.pluginupi.common.network.N1vNRFSd n1vNRFSd2 = new net.one97.paytm.pluginupi.common.network.N1vNRFSd("-1", NetworkStateConstants.ERROR_MSG_NO_NETWORK);
                    n1vNRFSd2.setRawErrorCode(-1);
                    return Result.m429constructorimpl(ResultKt.createFailure(n1vNRFSd2));
                }
                Zj.GU39Hcg.MY3jR mY3jR = Zj.GU39Hcg.ivfTYNl;
                w7Cnq5 = (mY3jR.eszJ2B0a().rtsRj().eImdmIyv(this.osx7Pl0E) || mY3jR.eszJ2B0a().rtsRj().n84TFkA9(this.osx7Pl0E)) ? W7Cnq5.UPI_USER : W7Cnq5.NOT_UPI_USER;
                if (!zGbFHS2) {
                    Result.Companion companion2 = Result.INSTANCE;
                    net.one97.paytm.pluginupi.common.network.N1vNRFSd n1vNRFSd3 = new net.one97.paytm.pluginupi.common.network.N1vNRFSd("-1", NetworkStateConstants.ERROR_MSG_NO_NETWORK);
                    n1vNRFSd3.setRawErrorCode(-1);
                    return Result.m429constructorimpl(ResultKt.createFailure(n1vNRFSd3));
                }
                paymentBaseClass3 = paymentBaseClass;
                gU39Hcg3 = gU39Hcg;
                n1vNRFSd = this;
                if (gU39Hcg3 == null) {
                    Result.Companion companion3 = Result.INSTANCE;
                    net.one97.paytm.pluginupi.common.network.N1vNRFSd n1vNRFSd4 = new net.one97.paytm.pluginupi.common.network.N1vNRFSd("-101", "Screen recreated unexpectedly");
                    n1vNRFSd4.setRawErrorCode(101);
                    return Result.m429constructorimpl(ResultKt.createFailure(n1vNRFSd4));
                }
                if (w7Cnq5 == W7Cnq5.NOT_UPI_USER) {
                    net.one97.paytm.pluginupi.common.network.N1vNRFSd n1vNRFSd5 = new net.one97.paytm.pluginupi.common.network.N1vNRFSd("514", "Upi Profile doesn't exist");
                    n1vNRFSd5.setRawErrorCode(101);
                    Result.Companion companion4 = Result.INSTANCE;
                    return Result.m429constructorimpl(ResultKt.createFailure(n1vNRFSd5));
                }
                if (paymentBaseClass3.ceTXybVl()) {
                    instrumentData2 = paymentBaseClass3.getInstrumentData();
                    if (instrumentData2 != null || (receiverAccountRefId = instrumentData2.getReceiverAccountRefId()) == null) {
                        Result.Companion companion5 = Result.INSTANCE;
                        net.one97.paytm.pluginupi.common.network.N1vNRFSd n1vNRFSd6 = new net.one97.paytm.pluginupi.common.network.N1vNRFSd("-101", "Receiver accRefId not found");
                        n1vNRFSd6.setRawErrorCode(101);
                        return Result.m429constructorimpl(ResultKt.createFailure(n1vNRFSd6));
                    }
                    LNd998w lNd998w2 = n1vNRFSd.eszJ2B0a;
                    aAnYcst2.L$0 = null;
                    aAnYcst2.L$1 = null;
                    aAnYcst2.L$2 = null;
                    aAnYcst2.L$3 = null;
                    aAnYcst2.label = 2;
                    Object objELbhX59K2 = lNd998w2.eLbhX59K(gU39Hcg3, receiverAccountRefId, aAnYcst3, aAnYcst2);
                    if (objELbhX59K2 != coroutine_suspended) {
                        return objELbhX59K2;
                    }
                } else if (paymentBaseClass3 instanceof CollectPaymentModelClass) {
                    collectPaymentModelClass = (CollectPaymentModelClass) paymentBaseClass3;
                    if (Intrinsics.areEqual(collectPaymentModelClass.getIsMandateAFA(), Boxing.boxBoolean(true))) {
                        str = collectPaymentModelClass.getR4.HicDZW.KEY_ACC_REF_ID java.lang.String();
                        if (str == null) {
                            Result.Companion companion6 = Result.INSTANCE;
                            net.one97.paytm.pluginupi.common.network.N1vNRFSd n1vNRFSd7 = new net.one97.paytm.pluginupi.common.network.N1vNRFSd("-101", "AccrefId not found");
                            n1vNRFSd7.setRawErrorCode(101);
                            return Result.m429constructorimpl(ResultKt.createFailure(n1vNRFSd7));
                        }
                        RFQ3AA8 rfq3aa8 = n1vNRFSd.aXYSYCVY;
                        aAnYcst2.L$0 = null;
                        aAnYcst2.L$1 = null;
                        aAnYcst2.L$2 = null;
                        aAnYcst2.L$3 = null;
                        aAnYcst2.label = 3;
                        objEszJ2B0a2 = rfq3aa8.eszJ2B0a(gU39Hcg3, str, aAnYcst3, aAnYcst2);
                        if (objEszJ2B0a2 != coroutine_suspended) {
                            return objEszJ2B0a2;
                        }
                    } else {
                        instrumentData = paymentBaseClass3.getInstrumentData();
                        if (instrumentData != null) {
                            senderVPA = instrumentData.getSenderVPA();
                        } else {
                            senderVPA = null;
                        }
                        if (senderVPA == null) {
                            Result.Companion companion7 = Result.INSTANCE;
                            net.one97.paytm.pluginupi.common.network.N1vNRFSd n1vNRFSd8 = new net.one97.paytm.pluginupi.common.network.N1vNRFSd("-101", "Sender VPA not found");
                            n1vNRFSd8.setRawErrorCode(101);
                            return Result.m429constructorimpl(ResultKt.createFailure(n1vNRFSd8));
                        }
                        net.one97.paytm.moneytransfer.eas_revamp.usecase.fallback.profile.MY3jR mY3jR2 = n1vNRFSd.eLbhX59K;
                        aAnYcst2.L$0 = null;
                        aAnYcst2.L$1 = null;
                        aAnYcst2.L$2 = null;
                        aAnYcst2.L$3 = null;
                        aAnYcst2.label = 4;
                        objEszJ2B0a = mY3jR2.eszJ2B0a(gU39Hcg3, senderVPA, aAnYcst3, aAnYcst2);
                        if (objEszJ2B0a != coroutine_suspended) {
                            return objEszJ2B0a;
                        }
                    }
                } else {
                    net.one97.paytm.moneytransfer.eas_revamp.usecase.fallback.profile.AAnYcst aAnYcst4 = n1vNRFSd.zDWsfFRp;
                    aAnYcst2.L$0 = null;
                    aAnYcst2.L$1 = null;
                    aAnYcst2.L$2 = null;
                    aAnYcst2.L$3 = null;
                    aAnYcst2.label = 5;
                    objAXYSYCVY = aAnYcst4.aXYSYCVY(gU39Hcg3, aAnYcst3, aAnYcst2);
                    if (objAXYSYCVY != coroutine_suspended) {
                        return objAXYSYCVY;
                    }
                }
            } else {
                try {
                    XbU7b xbU7b = this.ivfTYNl;
                    aAnYcst2.L$0 = this;
                    paymentBaseClass2 = paymentBaseClass;
                    try {
                        aAnYcst2.L$1 = paymentBaseClass2;
                        gU39Hcg2 = gU39Hcg;
                        try {
                            aAnYcst2.L$2 = gU39Hcg2;
                            aAnYcst2.L$3 = aAnYcst3;
                            aAnYcst2.label = 1;
                            objELbhX59K = xbU7b.eLbhX59K(aAnYcst3, lNd998w, aAnYcst2);
                            if (objELbhX59K != coroutine_suspended) {
                                n1vNRFSd = this;
                                paymentBaseClass3 = paymentBaseClass2;
                                gU39Hcg3 = gU39Hcg2;
                            }
                        } catch (Exception e10) {
                            e = e10;
                            n1vNRFSd = this;
                            Fe.AAnYcst.eszJ2B0a.eLbhX59K("GetProfileFromCacheUseCase", "eas_fallback_profile_cache_onboarding_error", e, TuplesKt.to("flow", "eas_fallback_profile_cache"), TuplesKt.to("exceptionClass", e.getClass().getSimpleName()));
                            paymentBaseClass3 = paymentBaseClass2;
                            gU39Hcg3 = gU39Hcg2;
                            w7Cnq5 = null;
                        }
                    } catch (Exception e11) {
                        e = e11;
                        gU39Hcg2 = gU39Hcg;
                        n1vNRFSd = this;
                        Fe.AAnYcst.eszJ2B0a.eLbhX59K("GetProfileFromCacheUseCase", "eas_fallback_profile_cache_onboarding_error", e, TuplesKt.to("flow", "eas_fallback_profile_cache"), TuplesKt.to("exceptionClass", e.getClass().getSimpleName()));
                        paymentBaseClass3 = paymentBaseClass2;
                        gU39Hcg3 = gU39Hcg2;
                        w7Cnq5 = null;
                        if (gU39Hcg3 == null) {
                            Result.Companion companion8 = Result.INSTANCE;
                            net.one97.paytm.pluginupi.common.network.N1vNRFSd n1vNRFSd9 = new net.one97.paytm.pluginupi.common.network.N1vNRFSd("-101", "Screen recreated unexpectedly");
                            n1vNRFSd9.setRawErrorCode(101);
                            return Result.m429constructorimpl(ResultKt.createFailure(n1vNRFSd9));
                        }
                        if (w7Cnq5 == W7Cnq5.NOT_UPI_USER) {
                            net.one97.paytm.pluginupi.common.network.N1vNRFSd n1vNRFSd10 = new net.one97.paytm.pluginupi.common.network.N1vNRFSd("514", "Upi Profile doesn't exist");
                            n1vNRFSd10.setRawErrorCode(101);
                            Result.Companion companion9 = Result.INSTANCE;
                            return Result.m429constructorimpl(ResultKt.createFailure(n1vNRFSd10));
                        }
                        if (paymentBaseClass3.ceTXybVl()) {
                            instrumentData2 = paymentBaseClass3.getInstrumentData();
                            if (instrumentData2 != null) {
                            }
                            Result.Companion companion10 = Result.INSTANCE;
                            net.one97.paytm.pluginupi.common.network.N1vNRFSd n1vNRFSd11 = new net.one97.paytm.pluginupi.common.network.N1vNRFSd("-101", "Receiver accRefId not found");
                            n1vNRFSd11.setRawErrorCode(101);
                            return Result.m429constructorimpl(ResultKt.createFailure(n1vNRFSd11));
                        }
                        if (paymentBaseClass3 instanceof CollectPaymentModelClass) {
                            collectPaymentModelClass = (CollectPaymentModelClass) paymentBaseClass3;
                            if (Intrinsics.areEqual(collectPaymentModelClass.getIsMandateAFA(), Boxing.boxBoolean(true))) {
                                str = collectPaymentModelClass.getR4.HicDZW.KEY_ACC_REF_ID java.lang.String();
                                if (str == null) {
                                    Result.Companion companion11 = Result.INSTANCE;
                                    net.one97.paytm.pluginupi.common.network.N1vNRFSd n1vNRFSd12 = new net.one97.paytm.pluginupi.common.network.N1vNRFSd("-101", "AccrefId not found");
                                    n1vNRFSd12.setRawErrorCode(101);
                                    return Result.m429constructorimpl(ResultKt.createFailure(n1vNRFSd12));
                                }
                                RFQ3AA8 rfq3aa9 = n1vNRFSd.aXYSYCVY;
                                aAnYcst2.L$0 = null;
                                aAnYcst2.L$1 = null;
                                aAnYcst2.L$2 = null;
                                aAnYcst2.L$3 = null;
                                aAnYcst2.label = 3;
                                objEszJ2B0a2 = rfq3aa9.eszJ2B0a(gU39Hcg3, str, aAnYcst3, aAnYcst2);
                                if (objEszJ2B0a2 != coroutine_suspended) {
                                    return objEszJ2B0a2;
                                }
                            } else {
                                instrumentData = paymentBaseClass3.getInstrumentData();
                                if (instrumentData != null) {
                                    senderVPA = instrumentData.getSenderVPA();
                                } else {
                                    senderVPA = null;
                                }
                                if (senderVPA == null) {
                                    Result.Companion companion12 = Result.INSTANCE;
                                    net.one97.paytm.pluginupi.common.network.N1vNRFSd n1vNRFSd13 = new net.one97.paytm.pluginupi.common.network.N1vNRFSd("-101", "Sender VPA not found");
                                    n1vNRFSd13.setRawErrorCode(101);
                                    return Result.m429constructorimpl(ResultKt.createFailure(n1vNRFSd13));
                                }
                                net.one97.paytm.moneytransfer.eas_revamp.usecase.fallback.profile.MY3jR mY3jR3 = n1vNRFSd.eLbhX59K;
                                aAnYcst2.L$0 = null;
                                aAnYcst2.L$1 = null;
                                aAnYcst2.L$2 = null;
                                aAnYcst2.L$3 = null;
                                aAnYcst2.label = 4;
                                objEszJ2B0a = mY3jR3.eszJ2B0a(gU39Hcg3, senderVPA, aAnYcst3, aAnYcst2);
                                if (objEszJ2B0a != coroutine_suspended) {
                                    return objEszJ2B0a;
                                }
                            }
                        } else {
                            net.one97.paytm.moneytransfer.eas_revamp.usecase.fallback.profile.AAnYcst aAnYcst5 = n1vNRFSd.zDWsfFRp;
                            aAnYcst2.L$0 = null;
                            aAnYcst2.L$1 = null;
                            aAnYcst2.L$2 = null;
                            aAnYcst2.L$3 = null;
                            aAnYcst2.label = 5;
                            objAXYSYCVY = aAnYcst5.aXYSYCVY(gU39Hcg3, aAnYcst3, aAnYcst2);
                            if (objAXYSYCVY != coroutine_suspended) {
                                return objAXYSYCVY;
                            }
                        }
                        return coroutine_suspended;
                    }
                } catch (Exception e12) {
                    e = e12;
                    paymentBaseClass2 = paymentBaseClass;
                }
            }
            return coroutine_suspended;
        }
        if (i11 != 1) {
            if (i11 == 2 || i11 == 3 || i11 == 4) {
                ResultKt.throwOnFailure(objELbhX59K);
                return ((Result) objELbhX59K).getValue();
            }
            if (i11 != 5) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(objELbhX59K);
            return ((Result) objELbhX59K).getValue();
        }
        aAnYcst3 = (net.one97.paytm.pluginupi.AAnYcst) aAnYcst2.L$3;
        gU39Hcg3 = (GU39Hcg) aAnYcst2.L$2;
        paymentBaseClass3 = (PaymentBaseClass) aAnYcst2.L$1;
        n1vNRFSd = (N1vNRFSd) aAnYcst2.L$0;
        try {
            ResultKt.throwOnFailure(objELbhX59K);
        } catch (Exception e13) {
            e = e13;
            gU39Hcg2 = gU39Hcg3;
            paymentBaseClass2 = paymentBaseClass3;
            Fe.AAnYcst.eszJ2B0a.eLbhX59K("GetProfileFromCacheUseCase", "eas_fallback_profile_cache_onboarding_error", e, TuplesKt.to("flow", "eas_fallback_profile_cache"), TuplesKt.to("exceptionClass", e.getClass().getSimpleName()));
            paymentBaseClass3 = paymentBaseClass2;
            gU39Hcg3 = gU39Hcg2;
            w7Cnq5 = null;
        }
        w7Cnq5 = (W7Cnq5) objELbhX59K;
        if (gU39Hcg3 == null) {
            Result.Companion companion13 = Result.INSTANCE;
            net.one97.paytm.pluginupi.common.network.N1vNRFSd n1vNRFSd14 = new net.one97.paytm.pluginupi.common.network.N1vNRFSd("-101", "Screen recreated unexpectedly");
            n1vNRFSd14.setRawErrorCode(101);
            return Result.m429constructorimpl(ResultKt.createFailure(n1vNRFSd14));
        }
        if (w7Cnq5 == W7Cnq5.NOT_UPI_USER) {
            net.one97.paytm.pluginupi.common.network.N1vNRFSd n1vNRFSd15 = new net.one97.paytm.pluginupi.common.network.N1vNRFSd("514", "Upi Profile doesn't exist");
            n1vNRFSd15.setRawErrorCode(101);
            Result.Companion companion14 = Result.INSTANCE;
            return Result.m429constructorimpl(ResultKt.createFailure(n1vNRFSd15));
        }
        if (paymentBaseClass3.ceTXybVl()) {
            instrumentData2 = paymentBaseClass3.getInstrumentData();
            if (instrumentData2 != null) {
            }
            Result.Companion companion15 = Result.INSTANCE;
            net.one97.paytm.pluginupi.common.network.N1vNRFSd n1vNRFSd16 = new net.one97.paytm.pluginupi.common.network.N1vNRFSd("-101", "Receiver accRefId not found");
            n1vNRFSd16.setRawErrorCode(101);
            return Result.m429constructorimpl(ResultKt.createFailure(n1vNRFSd16));
        }
        if (paymentBaseClass3 instanceof CollectPaymentModelClass) {
            collectPaymentModelClass = (CollectPaymentModelClass) paymentBaseClass3;
            if (Intrinsics.areEqual(collectPaymentModelClass.getIsMandateAFA(), Boxing.boxBoolean(true))) {
                str = collectPaymentModelClass.getR4.HicDZW.KEY_ACC_REF_ID java.lang.String();
                if (str == null) {
                    Result.Companion companion16 = Result.INSTANCE;
                    net.one97.paytm.pluginupi.common.network.N1vNRFSd n1vNRFSd17 = new net.one97.paytm.pluginupi.common.network.N1vNRFSd("-101", "AccrefId not found");
                    n1vNRFSd17.setRawErrorCode(101);
                    return Result.m429constructorimpl(ResultKt.createFailure(n1vNRFSd17));
                }
                RFQ3AA8 rfq3aa10 = n1vNRFSd.aXYSYCVY;
                aAnYcst2.L$0 = null;
                aAnYcst2.L$1 = null;
                aAnYcst2.L$2 = null;
                aAnYcst2.L$3 = null;
                aAnYcst2.label = 3;
                objEszJ2B0a2 = rfq3aa10.eszJ2B0a(gU39Hcg3, str, aAnYcst3, aAnYcst2);
                if (objEszJ2B0a2 != coroutine_suspended) {
                    return objEszJ2B0a2;
                }
            } else {
                instrumentData = paymentBaseClass3.getInstrumentData();
                if (instrumentData != null) {
                    senderVPA = instrumentData.getSenderVPA();
                } else {
                    senderVPA = null;
                }
                if (senderVPA == null) {
                    Result.Companion companion17 = Result.INSTANCE;
                    net.one97.paytm.pluginupi.common.network.N1vNRFSd n1vNRFSd18 = new net.one97.paytm.pluginupi.common.network.N1vNRFSd("-101", "Sender VPA not found");
                    n1vNRFSd18.setRawErrorCode(101);
                    return Result.m429constructorimpl(ResultKt.createFailure(n1vNRFSd18));
                }
                net.one97.paytm.moneytransfer.eas_revamp.usecase.fallback.profile.MY3jR mY3jR4 = n1vNRFSd.eLbhX59K;
                aAnYcst2.L$0 = null;
                aAnYcst2.L$1 = null;
                aAnYcst2.L$2 = null;
                aAnYcst2.L$3 = null;
                aAnYcst2.label = 4;
                objEszJ2B0a = mY3jR4.eszJ2B0a(gU39Hcg3, senderVPA, aAnYcst3, aAnYcst2);
                if (objEszJ2B0a != coroutine_suspended) {
                    return objEszJ2B0a;
                }
            }
        } else {
            net.one97.paytm.moneytransfer.eas_revamp.usecase.fallback.profile.AAnYcst aAnYcst6 = n1vNRFSd.zDWsfFRp;
            aAnYcst2.L$0 = null;
            aAnYcst2.L$1 = null;
            aAnYcst2.L$2 = null;
            aAnYcst2.L$3 = null;
            aAnYcst2.label = 5;
            objAXYSYCVY = aAnYcst6.aXYSYCVY(gU39Hcg3, aAnYcst3, aAnYcst2);
            if (objAXYSYCVY != coroutine_suspended) {
                return objAXYSYCVY;
            }
        }
        return coroutine_suspended;
    }
}
