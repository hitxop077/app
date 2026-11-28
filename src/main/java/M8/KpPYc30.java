package M8;

import com.paytmbank.networkmodule.PBCommonNetworkCallBuilder;
import com.paytmbank.networkmodule.model.PBNetworkDataModel;
import com.paytmbank.ppssdk.helper.BankPPSMtPPSGTMHelper;
import java.util.HashMap;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.SafeContinuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
public final class KpPYc30 {
    public final DVE5E eszJ2B0a;

    public KpPYc30(DVE5E bankMTPpsRepository) {
        Intrinsics.checkNotNullParameter(bankMTPpsRepository, "bankMTPpsRepository");
        this.eszJ2B0a = bankMTPpsRepository;
    }

    /* JADX WARN: Code duplicated, block: B:30:0x00ca  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object aXYSYCVY(ContinuationImpl continuationImpl) {
        FsJiNjAN fsJiNjAN;
        KpPYc30 kpPYc30;
        PBNetworkDataModel pBNetworkDataModel;
        if (continuationImpl instanceof FsJiNjAN) {
            fsJiNjAN = (FsJiNjAN) continuationImpl;
            int i10 = fsJiNjAN.f300d;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                fsJiNjAN.f300d = i10 - Integer.MIN_VALUE;
            } else {
                fsJiNjAN = new FsJiNjAN(this, continuationImpl);
            }
        } else {
            fsJiNjAN = new FsJiNjAN(this, continuationImpl);
        }
        Object objELbhX59K = fsJiNjAN.f298b;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i11 = fsJiNjAN.f300d;
        if (i11 != 0) {
            if (i11 == 1) {
                kpPYc30 = (KpPYc30) fsJiNjAN.f297a;
                ResultKt.throwOnFailure(objELbhX59K);
            } else {
                if (i11 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                pBNetworkDataModel = (PBNetworkDataModel) fsJiNjAN.f297a;
                ResultKt.throwOnFailure(objELbhX59K);
            }
            return Boxing.boxBoolean(pBNetworkDataModel == null && ((PBNetworkDataModel) objELbhX59K) != null);
        }
        ResultKt.throwOnFailure(objELbhX59K);
        DVE5E dve5e = this.eszJ2B0a;
        String paymentSuccessGreenBgUrl = BankPPSMtPPSGTMHelper.INSTANCE.getPaymentSuccessGreenBgUrl();
        fsJiNjAN.f297a = this;
        fsJiNjAN.f300d = 1;
        objELbhX59K = ((AAnYcst) dve5e).eLbhX59K(paymentSuccessGreenBgUrl, fsJiNjAN);
        if (objELbhX59K != coroutine_suspended) {
            kpPYc30 = this;
        }
        return coroutine_suspended;
        PBNetworkDataModel pBNetworkDataModel2 = (PBNetworkDataModel) objELbhX59K;
        DVE5E dve5e2 = kpPYc30.eszJ2B0a;
        String paymentSuccessAudioFile = BankPPSMtPPSGTMHelper.INSTANCE.getPaymentSuccessAudioFile();
        fsJiNjAN.f297a = pBNetworkDataModel2;
        fsJiNjAN.f300d = 2;
        AAnYcst aAnYcst = (AAnYcst) dve5e2;
        aAnYcst.getClass();
        HashMap map = new HashMap();
        map.put("Accept-Encoding", "text/plain");
        SafeContinuation safeContinuation = new SafeContinuation(IntrinsicsKt.intercepted(fsJiNjAN));
        ((PBCommonNetworkCallBuilder) aAnYcst.aXYSYCVY.getValue()).setContext(aAnYcst.eszJ2B0a).setRequestHeaders(map).setUrl(paymentSuccessAudioFile).setModel(new XHtY1tQ()).setPaytmBankCommonApiListener(new BKEAPb(safeContinuation, aAnYcst, paymentSuccessAudioFile)).build().performNetworkRequest();
        Object orThrow = safeContinuation.getOrThrow();
        if (orThrow == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            DebugProbesKt.probeCoroutineSuspended(fsJiNjAN);
        }
        if (orThrow != coroutine_suspended) {
            pBNetworkDataModel = pBNetworkDataModel2;
            objELbhX59K = orThrow;
            return Boxing.boxBoolean(pBNetworkDataModel == null && ((PBNetworkDataModel) objELbhX59K) != null);
        }
        return coroutine_suspended;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object eszJ2B0a(Continuation continuation) {
        TPlO3 tPlO3;
        if (continuation instanceof TPlO3) {
            tPlO3 = (TPlO3) continuation;
            int i10 = tPlO3.f390c;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                tPlO3.f390c = i10 - Integer.MIN_VALUE;
            } else {
                tPlO3 = new TPlO3(this, continuation);
            }
        } else {
            tPlO3 = new TPlO3(this, continuation);
        }
        Object objELbhX59K = tPlO3.f388a;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i11 = tPlO3.f390c;
        if (i11 == 0) {
            ResultKt.throwOnFailure(objELbhX59K);
            DVE5E dve5e = this.eszJ2B0a;
            String paymentSuccessFullAnimUrl = BankPPSMtPPSGTMHelper.INSTANCE.getPaymentSuccessFullAnimUrl();
            tPlO3.f390c = 1;
            objELbhX59K = ((AAnYcst) dve5e).eLbhX59K(paymentSuccessFullAnimUrl, tPlO3);
            if (objELbhX59K == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(objELbhX59K);
        }
        return Boxing.boxBoolean(((PBNetworkDataModel) objELbhX59K) != null);
    }
}
