package net.one97.paytm.moneytransfer.eas_revamp.usecase.fallback;

import android.content.Context;
import com.paytm.network.model.IJRPaytmDataModel;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.SFMiYa;
import kotlinx.coroutines.VI3TfJlk;
import net.one97.paytm.moneytransfer.eas.helper.U080F;
import net.one97.paytm.moneytransfer.eas.model.O5Z56VT6;
import p780zo.ValidateVpaRespDetails;
import p780zo.ValidateVpaResponse;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
public final class Bv3FS {
    public final p148ep.MY3jR eszJ2B0a;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst implements net.one97.paytm.pluginupi.common.network.RFQ3AA8 {
        public final /* synthetic */ SFMiYa aXYSYCVY;
        public final /* synthetic */ String eLbhX59K;
        public final /* synthetic */ Context eszJ2B0a;

        public AAnYcst(Context context, SFMiYa sFMiYa, String str) {
            this.eszJ2B0a = context;
            this.aXYSYCVY = sFMiYa;
            this.eLbhX59K = str;
        }

        @Override // net.one97.paytm.pluginupi.common.network.RFQ3AA8
        public void eszJ2B0a(IJRPaytmDataModel iJRPaytmDataModel) {
            if (!(iJRPaytmDataModel instanceof ValidateVpaResponse)) {
                SFMiYa sFMiYa = this.aXYSYCVY;
                Result.Companion companion = Result.INSTANCE;
                sFMiYa.resumeWith(Result.m429constructorimpl(Result.m428boximpl(Result.m429constructorimpl(ResultKt.createFailure(new net.one97.paytm.pluginupi.common.network.N1vNRFSd("-101", "Invalid response"))))));
                return;
            }
            ValidateVpaResponse validateVpaResponse = (ValidateVpaResponse) iJRPaytmDataModel;
            ValidateVpaRespDetails respDetails = validateVpaResponse.getRespDetails();
            String name = respDetails != null ? respDetails.getName() : null;
            String respCode = validateVpaResponse.getRespCode();
            String str = respCode == null ? "" : respCode;
            ValidateVpaRespDetails respDetails2 = validateVpaResponse.getRespDetails();
            String mcc = respDetails2 != null ? respDetails2.getMcc() : null;
            ValidateVpaRespDetails respDetails3 = validateVpaResponse.getRespDetails();
            boolean merchantVerified = respDetails3 != null ? respDetails3.getMerchantVerified() : false;
            ValidateVpaRespDetails respDetails4 = validateVpaResponse.getRespDetails();
            String type = respDetails4 != null ? respDetails4.getType() : null;
            net.one97.paytm.pluginupi.common.network.N1vNRFSd n1vNRFSdEszJ2B0a = U080F.Companion.eszJ2B0a(this.eszJ2B0a, str);
            int i10 = (!StringsKt.equals(validateVpaResponse.getStatus(), "success", true) || !StringsKt.equals("0", str, true) || name == null || StringsKt.isBlank(name)) ? 2 : 0;
            SFMiYa sFMiYa2 = this.aXYSYCVY;
            Result.Companion companion2 = Result.INSTANCE;
            O5Z56VT6 o5z56vt6 = new O5Z56VT6(i10, name == null ? "" : name, str, "", type, "", mcc, false, merchantVerified, n1vNRFSdEszJ2B0a);
            String str2 = this.eLbhX59K;
            ValidateVpaRespDetails respDetails5 = validateVpaResponse.getRespDetails();
            if (respDetails5 != null) {
                respDetails5.setVpa(str2);
            }
            sFMiYa2.resumeWith(Result.m429constructorimpl(Result.m428boximpl(Result.m429constructorimpl(new Pair(o5z56vt6, iJRPaytmDataModel)))));
        }

        @Override // net.one97.paytm.pluginupi.common.network.RFQ3AA8
        public void onError(net.one97.paytm.pluginupi.common.network.N1vNRFSd n1vNRFSd) {
            Fe.AAnYcst.eszJ2B0a.eLbhX59K("ValidateVpa", "validate_vpa_failed", n1vNRFSd, TuplesKt.to("errorCode", n1vNRFSd != null ? n1vNRFSd.getmErrorCode() : null), TuplesKt.to("statusCode", n1vNRFSd != null ? Integer.valueOf(n1vNRFSd.getStatusCode()) : null));
            SFMiYa sFMiYa = this.aXYSYCVY;
            Result.Companion companion = Result.INSTANCE;
            Exception exc = n1vNRFSd;
            if (n1vNRFSd == null) {
                exc = new Exception("Unknown error");
            }
            sFMiYa.resumeWith(Result.m429constructorimpl(Result.m428boximpl(Result.m429constructorimpl(ResultKt.createFailure(exc)))));
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        int label;
        /* synthetic */ Object result;

        public MY3jR(Continuation<? super MY3jR> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            Object objAXYSYCVY = Bv3FS.this.aXYSYCVY(null, null, null, this);
            return objAXYSYCVY == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objAXYSYCVY : Result.m428boximpl(objAXYSYCVY);
        }
    }

    public Bv3FS(p148ep.MY3jR repository) {
        Intrinsics.checkNotNullParameter(repository, "repository");
        this.eszJ2B0a = repository;
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0014  */
    public final Object aXYSYCVY(Context context, String str, String str2, Continuation continuation) {
        MY3jR mY3jR;
        if (continuation instanceof MY3jR) {
            mY3jR = (MY3jR) continuation;
            int i10 = mY3jR.label;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                mY3jR.label = i10 - Integer.MIN_VALUE;
            } else {
                mY3jR = new MY3jR(continuation);
            }
        } else {
            mY3jR = new MY3jR(continuation);
        }
        MY3jR mY3jR2 = mY3jR;
        Object objSMxPLer = mY3jR2.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i11 = mY3jR2.label;
        if (i11 == 0) {
            ResultKt.throwOnFailure(objSMxPLer);
            mY3jR2.L$0 = this;
            mY3jR2.L$1 = context;
            mY3jR2.L$2 = str;
            mY3jR2.L$3 = str2;
            mY3jR2.label = 1;
            VI3TfJlk vI3TfJlk = new VI3TfJlk(IntrinsicsKt.intercepted(mY3jR2), 1);
            vI3TfJlk.z3luKc();
            Fe.AAnYcst.eszJ2B0a.osx7Pl0E("ValidateVpa", "validate_vpa_invoked", TuplesKt.to("vpaSuffix", "***" + StringsKt.takeLast(str, 4)), TuplesKt.to("intentDataLength", Boxing.boxInt(str2.length())));
            this.eszJ2B0a.eLbhX59K(new AAnYcst(context, vI3TfJlk, str), "valAdd", str, str2, "mt_eas");
            objSMxPLer = vI3TfJlk.sMxPLer();
            if (objSMxPLer == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                DebugProbesKt.probeCoroutineSuspended(mY3jR2);
            }
            if (objSMxPLer == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(objSMxPLer);
        }
        return ((Result) objSMxPLer).getValue();
    }
}
