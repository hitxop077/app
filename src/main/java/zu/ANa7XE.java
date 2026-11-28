package zu;

import Z9.Ncz6mJ;
import com.android.volley.NetworkResponse;
import com.android.volley.VolleyError;
import klo.yui.bnm.NativeInteractor;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import p021ai.protectt.app.security.api.shouldnotobfuscated.dto.CommonRequest;
import p021ai.protectt.app.security.api.shouldnotobfuscated.dto.HandShakeResponse;
import p021ai.protectt.app.security.common.helper.LogUtil;
import p021ai.protectt.app.security.main.N5ObrQe;
import p021ai.protectt.app.security.shouldnotobfuscated.dto.ClientInfo;
import p021ai.protectt.app.security.shouldnotobfuscated.dto.Response;
import tf9n8a5.KPH7ZX6;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
public final class ANa7XE extends SuspendLambda implements Function2 {
    public final /* synthetic */ AL02fFI ihueSqAL;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ANa7XE(AL02fFI aL02fFI, Continuation continuation) {
        super(2, continuation);
        this.ihueSqAL = aL02fFI;
    }

    public static final void ihueSqAL(AL02fFI aL02fFI, HandShakeResponse handShakeResponse) {
        if (handShakeResponse == null || !StringsKt.equals$default(handShakeResponse.getStatus(), "S", false, 2, null)) {
            if (handShakeResponse != null) {
                LogUtil logUtil = LogUtil.INSTANCE;
                String str = aL02fFI.aXYSYCVY;
                Intrinsics.checkNotNullExpressionValue(str, "access$getTAG$p(...)");
                logUtil.error(str, "#### doHandShake : on Fail: " + handShakeResponse.getStatusDescription(), new Exception("#### doHandShake : on Fail: " + handShakeResponse.getStatusDescription()));
                aL02fFI.eszJ2B0a.yDLVZ(new Response(-8, handShakeResponse.getStatus(), "doHandShake Trust else " + handShakeResponse.getStatusDescription() + " --- Error code: 503"));
                return;
            }
            return;
        }
        String str2 = N5ObrQe.ocNj + "|Hand-R" + Ncz6mJ.aNB31q();
        Intrinsics.checkNotNullParameter(str2, "<set-?>");
        N5ObrQe.ocNj = str2;
        String clientSecret = handShakeResponse.getEncryptedResponse();
        Intrinsics.checkNotNull(clientSecret);
        Intrinsics.checkNotNullParameter(clientSecret, "clientSecret");
        vu.U080F.uTIfLNK0(clientSecret, "client_secret");
        vu.U080F.uTIfLNK0(Boolean.TRUE, "app_protectt_handshake");
        NativeInteractor nativeInteractor = NativeInteractor.INSTANCE;
        nativeInteractor.setGetServerTrust(handShakeResponse.getTrust());
        String trust = handShakeResponse.getTrust();
        Intrinsics.checkNotNullParameter(trust, "trust");
        vu.U080F.uTIfLNK0(trust, "app_protectt_server_trust");
        aL02fFI.zDWsfFRp(nativeInteractor.getGetpublickey(), "HandShake");
        LogUtil logUtil2 = LogUtil.INSTANCE;
        Intrinsics.checkNotNullExpressionValue(aL02fFI.aXYSYCVY, "access$getTAG$p(...)");
        handShakeResponse.getEncryptedResponse();
        logUtil2.getClass();
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new ANa7XE(this.ihueSqAL, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return new ANa7XE(this.ihueSqAL, (Continuation) obj2).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        ResultKt.throwOnFailure(obj);
        try {
            CommonRequest commonRequest = new CommonRequest();
            MkXy0K3 mkXy0K3 = MkXy0K3.eLbhX59K;
            Intrinsics.checkNotNull(mkXy0K3);
            commonRequest.setDeviceDetails(mkXy0K3.ivfTYNl());
            commonRequest.setRequestInfo(MkXy0K3.eLbhX59K != null ? MkXy0K3.zDWsfFRp() : null);
            commonRequest.setClientInfoHandshake(N5ObrQe.tJtGp6b);
            ClientInfo clientInfo = N5ObrQe.tJtGp6b;
            Integer numBoxInt = clientInfo != null ? Boxing.boxInt(clientInfo.getChannelId()) : null;
            Intrinsics.checkNotNull(numBoxInt);
            commonRequest.setChannelId(numBoxInt.intValue());
            commonRequest.setVbsFlag(Z9.ANa7XE.qTUhfZ());
            String str = N5ObrQe.ocNj + "|Hand-C" + Ncz6mJ.aNB31q();
            Intrinsics.checkNotNullParameter(str, "<set-?>");
            N5ObrQe.ocNj = str;
            Jg4Z0Io9 jg4Z0Io9 = Jg4Z0Io9.eszJ2B0a;
            final AL02fFI aL02fFI = this.ihueSqAL;
            com.android.volley.Response.Listener listener = new com.android.volley.Response.Listener() { // from class: zu.MCUSO
                @Override // com.android.volley.Response.Listener
                public final void onResponse(Object obj2) {
                    ANa7XE.ihueSqAL(aL02fFI, (HandShakeResponse) obj2);
                }
            };
            final AL02fFI aL02fFI2 = this.ihueSqAL;
            Jg4Z0Io9.eszJ2B0a(commonRequest, listener, new com.android.volley.Response.ErrorListener() { // from class: zu.HUwff
                @Override // com.android.volley.Response.ErrorListener
                public final void onErrorResponse(VolleyError volleyError) {
                    ANa7XE.ihueSqAL(aL02fFI2, volleyError);
                }
            });
        } catch (Exception e10) {
            LogUtil logUtil = LogUtil.INSTANCE;
            String str2 = this.ihueSqAL.aXYSYCVY;
            Intrinsics.checkNotNullExpressionValue(str2, "access$getTAG$p(...)");
            logUtil.error(str2, "HandShake: =======>:: Error: " + e10, e10);
        }
        return Unit.INSTANCE;
    }

    public static final void ihueSqAL(final AL02fFI aL02fFI, VolleyError volleyError) {
        LogUtil logUtil = LogUtil.INSTANCE;
        Intrinsics.checkNotNullExpressionValue(aL02fFI.aXYSYCVY, "access$getTAG$p(...)");
        if (volleyError != null) {
            volleyError.toString();
        }
        logUtil.getClass();
        if (volleyError != null) {
            String message = volleyError.getMessage();
            String localizedMessage = volleyError.getLocalizedMessage();
            String string = localizedMessage != null ? localizedMessage.toString() : null;
            NetworkResponse networkResponse = volleyError.networkResponse;
            String str = volleyError + "|" + message + "|" + string + "|" + (networkResponse != null ? Integer.valueOf(networkResponse.statusCode).toString() : null);
            int iEszJ2B0a = F2eIDhA8.eszJ2B0a(volleyError);
            N5ObrQe n5ObrQe = aL02fFI.eszJ2B0a;
            String message2 = volleyError.getMessage();
            if (message2 == null) {
                message2 = "Server Unavailable";
            }
            n5ObrQe.yDLVZ(new Response(-9, "F", "doHandShake::Error code: " + iEszJ2B0a + ": " + message2 + "||" + str));
            Z9.ANa7XE.egsKh(new Runnable() { // from class: zu.LzHtV
                @Override // java.lang.Runnable
                public final void run() {
                    ANa7XE.ihueSqAL(aL02fFI);
                }
            }, volleyError);
            return;
        }
        int iEszJ2B0a2 = F2eIDhA8.eszJ2B0a(volleyError);
        aL02fFI.eszJ2B0a.yDLVZ(new Response(-9, "F", "Error message not available" + iEszJ2B0a2));
    }

    public static final void ihueSqAL(AL02fFI aL02fFI) {
        int i10 = KPH7ZX6.osx7Pl0E;
        if (i10 < 2) {
            KPH7ZX6.osx7Pl0E = i10 + 1;
            LogUtil logUtil = LogUtil.INSTANCE;
            String str = KPH7ZX6.eszJ2B0a;
            logUtil.getClass();
            aL02fFI.eszJ2B0a();
        }
    }
}
