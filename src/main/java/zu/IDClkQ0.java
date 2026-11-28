package zu;

import Z9.Ncz6mJ;
import com.android.volley.NetworkResponse;
import com.android.volley.VolleyError;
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
import p021ai.protectt.app.security.common.helper.LogUtil;
import p021ai.protectt.app.security.main.N5ObrQe;
import p021ai.protectt.app.security.shouldnotobfuscated.dto.ClientInfo;
import p021ai.protectt.app.security.shouldnotobfuscated.dto.Response;
import p021ai.protectt.app.security.shouldnotobfuscated.dto.RulesConfigResponse;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
public final class IDClkQ0 extends SuspendLambda implements Function2 {
    public final /* synthetic */ AL02fFI ihueSqAL;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public IDClkQ0(AL02fFI aL02fFI, Continuation continuation) {
        super(2, continuation);
        this.ihueSqAL = aL02fFI;
    }

    public static final void ihueSqAL(AL02fFI aL02fFI, RulesConfigResponse rulesConfigResponse) {
        if (rulesConfigResponse != null && StringsKt.equals$default(rulesConfigResponse.getStatus(), "S", false, 2, null)) {
            kotlinx.coroutines.Lx1jI.zDWsfFRp(kotlinx.coroutines.OhhnIqrf.njNibPNp, kotlinx.coroutines.Q5YIo.aXYSYCVY(), null, new GMtmhHQ(rulesConfigResponse, aL02fFI, null), 2, null);
            return;
        }
        if (rulesConfigResponse != null) {
            aL02fFI.eszJ2B0a.yDLVZ(new Response(-8, rulesConfigResponse.getStatus(), "RulesConfig FailedResponse " + rulesConfigResponse.getStatusDesc() + " --- Error code: 503"));
        }
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new IDClkQ0(this.ihueSqAL, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return new IDClkQ0(this.ihueSqAL, (Continuation) obj2).invokeSuspend(Unit.INSTANCE);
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
            commonRequest.setLastRuleModifyMobReq(vu.U080F.aXYSYCVY("", "app_protectt_dateTimeForRuleConfigAPI").toString());
            Jg4Z0Io9 jg4Z0Io9 = Jg4Z0Io9.eszJ2B0a;
            final AL02fFI aL02fFI = this.ihueSqAL;
            com.android.volley.Response.Listener listener = new com.android.volley.Response.Listener() { // from class: zu.CpUzy
                @Override // com.android.volley.Response.Listener
                public final void onResponse(Object obj2) {
                    IDClkQ0.ihueSqAL(aL02fFI, (RulesConfigResponse) obj2);
                }
            };
            final AL02fFI aL02fFI2 = this.ihueSqAL;
            Jg4Z0Io9.zPJpxWz(commonRequest, listener, new com.android.volley.Response.ErrorListener() { // from class: zu.IvVqPzQ
                @Override // com.android.volley.Response.ErrorListener
                public final void onErrorResponse(VolleyError volleyError) {
                    IDClkQ0.ihueSqAL(aL02fFI2, volleyError);
                }
            });
        } catch (Exception e10) {
            LogUtil logUtil = LogUtil.INSTANCE;
            String str = this.ihueSqAL.aXYSYCVY;
            Intrinsics.checkNotNullExpressionValue(str, "access$getTAG$p(...)");
            logUtil.error(str, "callRulesConfig: Error: =====>>:: " + e10, e10);
        }
        return Unit.INSTANCE;
    }

    public static final void ihueSqAL(AL02fFI aL02fFI, VolleyError volleyError) {
        String str;
        LogUtil logUtil = LogUtil.INSTANCE;
        Intrinsics.checkNotNullExpressionValue(aL02fFI.aXYSYCVY, "access$getTAG$p(...)");
        if (volleyError != null) {
            volleyError.toString();
        }
        logUtil.getClass();
        int iEszJ2B0a = F2eIDhA8.eszJ2B0a(volleyError);
        if (iEszJ2B0a == 401) {
            if (Ncz6mJ.ivfTYNl) {
                return;
            }
            FOuNY authListener = new FOuNY(aL02fFI);
            Intrinsics.checkNotNullParameter(authListener, "authListener");
            Intrinsics.checkNotNullParameter("ID8", "from");
            kotlinx.coroutines.Lx1jI.zDWsfFRp(kotlinx.coroutines.OhhnIqrf.njNibPNp, kotlinx.coroutines.Q5YIo.aXYSYCVY(), null, new CWlPQz9u(iEszJ2B0a, "ID8", authListener, null), 2, null);
            return;
        }
        if (volleyError != null) {
            String message = volleyError.getMessage();
            String localizedMessage = volleyError.getLocalizedMessage();
            String string = localizedMessage != null ? localizedMessage.toString() : null;
            NetworkResponse networkResponse = volleyError.networkResponse;
            str = volleyError + "|" + message + "|" + string + "|" + (networkResponse != null ? Integer.valueOf(networkResponse.statusCode).toString() : null);
        } else {
            str = "";
        }
        N5ObrQe n5ObrQe = aL02fFI.eszJ2B0a;
        if (str.length() == 0) {
            str = "error msg is null";
        }
        n5ObrQe.yDLVZ(new Response(-9, "F", "RulesConfig errorcode else Error code: " + iEszJ2B0a + "||" + ((Object) str)));
    }
}
