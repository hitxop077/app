package zu;

import Z9.Ncz6mJ;
import com.android.volley.Response;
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
import p021ai.protectt.app.security.api.shouldnotobfuscated.dto.CommonResponse;
import p021ai.protectt.app.security.api.shouldnotobfuscated.dto.DeviceDetails;
import p021ai.protectt.app.security.common.helper.LogUtil;
import p021ai.protectt.app.security.main.N5ObrQe;
import p021ai.protectt.app.security.shouldnotobfuscated.dto.ClientInfo;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
public final class B7egvu extends SuspendLambda implements Function2 {
    public final /* synthetic */ AL02fFI ihueSqAL;
    public final /* synthetic */ String zhrt;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public B7egvu(String str, Continuation continuation, AL02fFI aL02fFI) {
        super(2, continuation);
        this.ihueSqAL = aL02fFI;
        this.zhrt = str;
    }

    public static final void ihueSqAL(AL02fFI aL02fFI, CommonResponse commonResponse) {
        if (commonResponse != null && StringsKt.equals$default(commonResponse.getStatus(), "S", false, 2, null)) {
            LogUtil logUtil = LogUtil.INSTANCE;
            Intrinsics.checkNotNullExpressionValue(aL02fFI.aXYSYCVY, "access$getTAG$p(...)");
            Intrinsics.checkNotNull(commonResponse.getStatusDesc());
            logUtil.getClass();
            return;
        }
        if (commonResponse != null) {
            LogUtil logUtil2 = LogUtil.INSTANCE;
            Intrinsics.checkNotNullExpressionValue(aL02fFI.aXYSYCVY, "access$getTAG$p(...)");
            Intrinsics.checkNotNull(commonResponse.getStatusDesc());
            logUtil2.getClass();
        }
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new B7egvu(this.zhrt, continuation, this.ihueSqAL);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        AL02fFI aL02fFI = this.ihueSqAL;
        return new B7egvu(this.zhrt, (Continuation) obj2, aL02fFI).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        ResultKt.throwOnFailure(obj);
        try {
            CommonRequest commonRequest = new CommonRequest();
            MkXy0K3 mkXy0K3 = MkXy0K3.eLbhX59K;
            Intrinsics.checkNotNull(mkXy0K3);
            DeviceDetails deviceDetailsIvfTYNl = mkXy0K3.ivfTYNl();
            deviceDetailsIvfTYNl.setPbid(this.zhrt);
            commonRequest.setDeviceDetails(deviceDetailsIvfTYNl);
            commonRequest.setRequestInfo(MkXy0K3.eLbhX59K != null ? MkXy0K3.zDWsfFRp() : null);
            commonRequest.setClientInfoHandshake(N5ObrQe.tJtGp6b);
            ClientInfo clientInfo = N5ObrQe.tJtGp6b;
            Integer numBoxInt = clientInfo != null ? Boxing.boxInt(clientInfo.getChannelId()) : null;
            Intrinsics.checkNotNull(numBoxInt);
            commonRequest.setChannelId(numBoxInt.intValue());
            Jg4Z0Io9 jg4Z0Io9 = Jg4Z0Io9.eszJ2B0a;
            final AL02fFI aL02fFI = this.ihueSqAL;
            Response.Listener listener = new Response.Listener() { // from class: zu.ZnYtB8l
                @Override // com.android.volley.Response.Listener
                public final void onResponse(Object obj2) {
                    B7egvu.ihueSqAL(aL02fFI, (CommonResponse) obj2);
                }
            };
            final AL02fFI aL02fFI2 = this.ihueSqAL;
            final String str = this.zhrt;
            Jg4Z0Io9.ivfTYNl(commonRequest, listener, new Response.ErrorListener() { // from class: zu.DrXCNOo9
                @Override // com.android.volley.Response.ErrorListener
                public final void onErrorResponse(VolleyError volleyError) {
                    B7egvu.ihueSqAL(aL02fFI2, str, volleyError);
                }
            });
        } catch (Exception e10) {
            LogUtil logUtil = LogUtil.INSTANCE;
            String str2 = this.ihueSqAL.aXYSYCVY;
            Intrinsics.checkNotNullExpressionValue(str2, "access$getTAG$p(...)");
            logUtil.error(str2, "callBlackListingApi API: Error: ====::: " + e10, e10);
        }
        return Unit.INSTANCE;
    }

    public static final void ihueSqAL(AL02fFI aL02fFI, String str, VolleyError volleyError) {
        LogUtil logUtil = LogUtil.INSTANCE;
        Intrinsics.checkNotNullExpressionValue(aL02fFI.aXYSYCVY, "access$getTAG$p(...)");
        if (volleyError != null) {
            volleyError.toString();
        }
        logUtil.getClass();
        int iEszJ2B0a = F2eIDhA8.eszJ2B0a(volleyError);
        if (iEszJ2B0a != 401 || Ncz6mJ.ivfTYNl) {
            return;
        }
        CuakH3s9 authListener = new CuakH3s9(aL02fFI, str);
        Intrinsics.checkNotNullParameter(authListener, "authListener");
        Intrinsics.checkNotNullParameter("ID7", "from");
        kotlinx.coroutines.Lx1jI.zDWsfFRp(kotlinx.coroutines.OhhnIqrf.njNibPNp, kotlinx.coroutines.Q5YIo.aXYSYCVY(), null, new CWlPQz9u(iEszJ2B0a, "ID7", authListener, null), 2, null);
    }
}
