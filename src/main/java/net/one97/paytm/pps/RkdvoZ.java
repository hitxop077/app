package net.one97.paytm.pps;

import com.paytm.android.chat.managers.connectivity.EK.lLImZ;
import com.paytm.network.CJRCommonNetworkCall;
import com.paytm.network.CJRCommonNetworkCallBuilder;
import com.paytm.network.E2EEnvelopeEncryptor;
import com.paytm.network.listener.PaytmCommonApiListener;
import com.paytm.network.model.IJRPaytmDataModel;
import com.paytm.network.model.NetworkCustomError;
import java.util.HashMap;
import java.util.Map;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import net.one97.paytm.app.CJRJarvisApplication;
import net.one97.paytm.gtm.GTMLoader;
import net.one97.storefront.modal.StringResponseModel;
import org.json.JSONObject;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public final class RkdvoZ {
    public static final RkdvoZ eszJ2B0a = new RkdvoZ();

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst implements Function1 {
        public final /* synthetic */ CJRCommonNetworkCall.MethodType njNibPNp;
        public final /* synthetic */ String vo5p9AUA;

        public AAnYcst(CJRCommonNetworkCall.MethodType methodType, String str) {
            this.njNibPNp = methodType;
            this.vo5p9AUA = str;
        }

        public final void eszJ2B0a(Throwable th2) {
            XR9Xco.aXYSYCVY("network cancelled " + this.njNibPNp.name() + " url=" + this.vo5p9AUA);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            eszJ2B0a((Throwable) obj);
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class LNd998w extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        public LNd998w(Continuation<? super LNd998w> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return RkdvoZ.this.eLbhX59K(null, this);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR {
        public final long aXYSYCVY;
        public final String eszJ2B0a;

        public MY3jR(String nonce, long j10) {
            Intrinsics.checkNotNullParameter(nonce, "nonce");
            this.eszJ2B0a = nonce;
            this.aXYSYCVY = j10;
        }

        public final long aXYSYCVY() {
            return this.aXYSYCVY;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof MY3jR)) {
                return false;
            }
            MY3jR mY3jR = (MY3jR) obj;
            return Intrinsics.areEqual(this.eszJ2B0a, mY3jR.eszJ2B0a) && this.aXYSYCVY == mY3jR.aXYSYCVY;
        }

        public final String eszJ2B0a() {
            return this.eszJ2B0a;
        }

        public int hashCode() {
            return (this.eszJ2B0a.hashCode() * 31) + Long.hashCode(this.aXYSYCVY);
        }

        public String toString() {
            return "NonceApiResponse(nonce=" + this.eszJ2B0a + ", timestampSeconds=" + this.aXYSYCVY + ")";
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class N1vNRFSd extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        public N1vNRFSd(Continuation<? super N1vNRFSd> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return RkdvoZ.this.dUI84(null, null, this);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes2.dex */
    public static final class RFQ3AA8 implements PaytmCommonApiListener {
        public final /* synthetic */ String gmzPK;
        public final /* synthetic */ kotlinx.coroutines.SFMiYa njNibPNp;
        public final /* synthetic */ CJRCommonNetworkCall.MethodType vo5p9AUA;

        public RFQ3AA8(kotlinx.coroutines.SFMiYa sFMiYa, CJRCommonNetworkCall.MethodType methodType, String str) {
            this.njNibPNp = sFMiYa;
            this.vo5p9AUA = methodType;
            this.gmzPK = str;
        }

        @Override // com.paytm.network.listener.PaytmCommonApiListener
        public void handleErrorCode(int i10, IJRPaytmDataModel iJRPaytmDataModel, NetworkCustomError networkCustomError) {
            if (this.njNibPNp.isActive()) {
                XR9Xco.aXYSYCVY("network failed " + this.vo5p9AUA.name() + " url=" + this.gmzPK + " status=" + i10 + " error=" + (networkCustomError != null ? networkCustomError.getMessage() : null));
                if (networkCustomError != null) {
                    networkCustomError.getMessage();
                }
                this.njNibPNp.resumeWith(Result.m429constructorimpl(null));
            }
        }

        @Override // com.paytm.network.listener.PaytmCommonApiListener
        public void onApiSuccess(IJRPaytmDataModel iJRPaytmDataModel) {
            if (this.njNibPNp.isActive()) {
                StringResponseModel stringResponseModel = iJRPaytmDataModel instanceof StringResponseModel ? (StringResponseModel) iJRPaytmDataModel : null;
                String rawResponse = stringResponseModel != null ? stringResponseModel.getRawResponse() : null;
                XR9Xco.zDWsfFRp("network success " + this.vo5p9AUA.name() + lLImZ.Ebvo + this.gmzPK + " responseLen=" + (rawResponse != null ? rawResponse.length() : 0));
                this.njNibPNp.resumeWith(Result.m429constructorimpl(rawResponse));
            }
        }
    }

    public final Object aXYSYCVY(String str, CJRCommonNetworkCall.MethodType methodType, Map map, String str2, Continuation continuation) throws Throwable {
        CJRJarvisApplication cJRJarvisApplicationAXYSYCVY = CJRJarvisApplication.INSTANCE.aXYSYCVY();
        kotlinx.coroutines.VI3TfJlk vI3TfJlk = new kotlinx.coroutines.VI3TfJlk(IntrinsicsKt.intercepted(continuation), 1);
        vI3TfJlk.z3luKc();
        String strName = methodType.name();
        boolean z10 = str2 == null || StringsKt.isBlank(str2);
        StringBuilder sb2 = new StringBuilder();
        sb2.append("network dispatch ");
        sb2.append(strName);
        sb2.append(" url=");
        sb2.append(str);
        sb2.append(" hasBody=");
        sb2.append(!z10);
        sb2.append(" defaultParamsNeeded=true");
        XR9Xco.eLbhX59K(sb2.toString());
        CJRCommonNetworkCallBuilder paytmCommonApiListener = new CJRCommonNetworkCallBuilder().setContext(cJRJarvisApplicationAXYSYCVY).setUrl(str).setType(methodType).setUserFacing(CJRCommonNetworkCall.UserFacing.SILENT).setVerticalId(CJRCommonNetworkCall.VerticalId.JARVIS).setScreenName("PaytmSignerNetworkClient").setModel(new StringResponseModel()).setDefaultParamsNeeded(true).setRequestHeaders(new HashMap(map)).setDefaultParamsNeeded(true).setPaytmCommonApiListener(new RFQ3AA8(vI3TfJlk, methodType, str));
        if (str2 != null && !StringsKt.isBlank(str2)) {
            paytmCommonApiListener.setRequestBody(str2);
        }
        vI3TfJlk.wtGiK9b(new AAnYcst(methodType, str));
        paytmCommonApiListener.build().performNetworkRequest();
        Object objSMxPLer = vI3TfJlk.sMxPLer();
        if (objSMxPLer == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            DebugProbesKt.probeCoroutineSuspended(continuation);
        }
        return objSMxPLer;
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0014  */
    public final Object dUI84(String str, JSONObject jSONObject, Continuation continuation) {
        N1vNRFSd n1vNRFSd;
        if (continuation instanceof N1vNRFSd) {
            n1vNRFSd = (N1vNRFSd) continuation;
            int i10 = n1vNRFSd.label;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                n1vNRFSd.label = i10 - Integer.MIN_VALUE;
            } else {
                n1vNRFSd = new N1vNRFSd(continuation);
            }
        } else {
            n1vNRFSd = new N1vNRFSd(continuation);
        }
        N1vNRFSd n1vNRFSd2 = n1vNRFSd;
        Object objAXYSYCVY = n1vNRFSd2.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i11 = n1vNRFSd2.label;
        if (i11 == 0) {
            ResultKt.throwOnFailure(objAXYSYCVY);
            if (StringsKt.isBlank(str)) {
                XR9Xco.aXYSYCVY("postHandshake rejected — blank device id");
                return null;
            }
            String strZDWsfFRp = zDWsfFRp();
            XR9Xco.eLbhX59K("postHandshake dispatch POST url=" + strZDWsfFRp + " bodyLen=" + jSONObject.length() + " channelId=" + jSONObject.optString("channelId"));
            Map mapMapOf = MapsKt.mapOf(TuplesKt.to("x-device-identifier", str), TuplesKt.to("Content-Type", "application/json"));
            CJRCommonNetworkCall.MethodType methodType = CJRCommonNetworkCall.MethodType.POST;
            String string = jSONObject.toString();
            n1vNRFSd2.label = 1;
            objAXYSYCVY = aXYSYCVY(strZDWsfFRp, methodType, mapMapOf, string, n1vNRFSd2);
            if (objAXYSYCVY == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(objAXYSYCVY);
        }
        String str2 = (String) objAXYSYCVY;
        if (str2 == null) {
            XR9Xco.aXYSYCVY("postHandshake no response body");
        }
        return str2;
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0014  */
    public final Object eLbhX59K(String str, Continuation continuation) {
        LNd998w lNd998w;
        RkdvoZ rkdvoZ;
        if (continuation instanceof LNd998w) {
            lNd998w = (LNd998w) continuation;
            int i10 = lNd998w.label;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                lNd998w.label = i10 - Integer.MIN_VALUE;
            } else {
                lNd998w = new LNd998w(continuation);
            }
        } else {
            lNd998w = new LNd998w(continuation);
        }
        LNd998w lNd998w2 = lNd998w;
        Object objAXYSYCVY = lNd998w2.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i11 = lNd998w2.label;
        if (i11 == 0) {
            ResultKt.throwOnFailure(objAXYSYCVY);
            if (StringsKt.isBlank(str)) {
                XR9Xco.aXYSYCVY("fetchNonce rejected — blank device id");
                return null;
            }
            String strIvfTYNl = ivfTYNl();
            XR9Xco.eLbhX59K("fetchNonce dispatch GET url=" + strIvfTYNl + " deviceIdLen=" + str.length());
            Map mapMapOf = MapsKt.mapOf(TuplesKt.to("x-device-identifier", str));
            CJRCommonNetworkCall.MethodType methodType = CJRCommonNetworkCall.MethodType.GET;
            lNd998w2.L$0 = this;
            lNd998w2.label = 1;
            objAXYSYCVY = aXYSYCVY(strIvfTYNl, methodType, mapMapOf, null, lNd998w2);
            if (objAXYSYCVY == coroutine_suspended) {
                return coroutine_suspended;
            }
            rkdvoZ = this;
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            rkdvoZ = (RkdvoZ) lNd998w2.L$0;
            ResultKt.throwOnFailure(objAXYSYCVY);
        }
        String str2 = (String) objAXYSYCVY;
        if (str2 == null) {
            XR9Xco.aXYSYCVY("fetchNonce no response body");
            return null;
        }
        MY3jR mY3jROsx7Pl0E = rkdvoZ.osx7Pl0E(str2);
        if (mY3jROsx7Pl0E == null) {
            XR9Xco.aXYSYCVY("fetchNonce parse failed responseLen=" + str2.length());
        }
        return mY3jROsx7Pl0E;
    }

    public final JSONObject eszJ2B0a(String signerInitEnvelopeJson) {
        Object objM429constructorimpl;
        Intrinsics.checkNotNullParameter(signerInitEnvelopeJson, "signerInitEnvelopeJson");
        try {
            Result.Companion companion = Result.INSTANCE;
            XR9Xco.eLbhX59K("buildHandshakeRequestBody parsing " + XR9Xco.osx7Pl0E("envelope", signerInitEnvelopeJson));
            JSONObject jSONObject = new JSONObject(signerInitEnvelopeJson);
            String strOptString = jSONObject.optString("channelId");
            String strOptString2 = jSONObject.optString("key");
            String strOptString3 = jSONObject.optString("encryptedRequest");
            Intrinsics.checkNotNull(strOptString);
            if (!StringsKt.isBlank(strOptString)) {
                Intrinsics.checkNotNull(strOptString2);
                if (!StringsKt.isBlank(strOptString2)) {
                    Intrinsics.checkNotNull(strOptString3);
                    if (!StringsKt.isBlank(strOptString3)) {
                        JSONObject jSONObject2 = new JSONObject();
                        jSONObject2.put("channelId", strOptString);
                        jSONObject2.put("key", strOptString2);
                        jSONObject2.put("encryptedRequest", strOptString3);
                        objM429constructorimpl = Result.m429constructorimpl(jSONObject2);
                    }
                    return (JSONObject) (Result.m432exceptionOrNullimpl(objM429constructorimpl) == null ? objM429constructorimpl : null);
                }
            }
            return null;
        } catch (Throwable th2) {
            Result.Companion companion2 = Result.INSTANCE;
            objM429constructorimpl = Result.m429constructorimpl(ResultKt.createFailure(th2));
        }
    }

    public final String ivfTYNl() {
        return oZ7qYn("ppsSignerNonceUrl", "https://digitalapiproxy.paytm.com/bouncer/v1/nonce");
    }

    public final String oZ7qYn(String str, String str2) {
        Object objM429constructorimpl;
        try {
            Result.Companion companion = Result.INSTANCE;
            String strKHUok5hr = GTMLoader.pGHyP().kHUok5hr(str, str2);
            boolean zIsBlank = StringsKt.isBlank(strKHUok5hr);
            String str3 = strKHUok5hr;
            if (zIsBlank) {
                str3 = str2;
            }
            objM429constructorimpl = Result.m429constructorimpl(str3);
        } catch (Throwable th2) {
            Result.Companion companion2 = Result.INSTANCE;
            objM429constructorimpl = Result.m429constructorimpl(ResultKt.createFailure(th2));
        }
        Object obj = str2;
        if (!Result.m435isFailureimpl(objM429constructorimpl)) {
            obj = objM429constructorimpl;
        }
        return (String) obj;
    }

    public final MY3jR osx7Pl0E(String str) {
        Object objM429constructorimpl;
        try {
            Result.Companion companion = Result.INSTANCE;
            JSONObject jSONObject = new JSONObject(str);
            String strOptString = jSONObject.optString(E2EEnvelopeEncryptor.INNER_NONCE_KEY);
            Intrinsics.checkNotNull(strOptString);
            if (StringsKt.isBlank(strOptString) || !jSONObject.has("timestamp") || jSONObject.isNull("timestamp")) {
                return null;
            }
            long jOptLong = jSONObject.optLong("timestamp", 0L);
            if (jOptLong <= 0) {
                return null;
            }
            objM429constructorimpl = Result.m429constructorimpl(new MY3jR(strOptString, jOptLong));
        } catch (Throwable th2) {
            Result.Companion companion2 = Result.INSTANCE;
            objM429constructorimpl = Result.m429constructorimpl(ResultKt.createFailure(th2));
        }
        return (MY3jR) (Result.m432exceptionOrNullimpl(objM429constructorimpl) == null ? objM429constructorimpl : null);
    }

    public final String zDWsfFRp() {
        return oZ7qYn("ppsSignerHandshakeUrl", "https://digitalapiproxy.paytm.com/bouncer/v1/handshake");
    }
}
