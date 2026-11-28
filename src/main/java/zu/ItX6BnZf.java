package zu;

import Z9.Ncz6mJ;
import com.android.volley.Response;
import com.android.volley.VolleyError;
import java.util.List;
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
import p021ai.protectt.app.security.api.shouldnotobfuscated.dto.I4CCheckResponse;
import p021ai.protectt.app.security.common.helper.LogUtil;
import p021ai.protectt.app.security.main.N5ObrQe;
import p021ai.protectt.app.security.shouldnotobfuscated.dto.ClientInfo;
import p021ai.protectt.app.security.shouldnotobfuscated.dto.Rule;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
public final class ItX6BnZf extends SuspendLambda implements Function2 {
    public final /* synthetic */ List ihueSqAL;
    public final /* synthetic */ Rule jy5Wq;
    public final /* synthetic */ Gb.VI3TfJlk yDLVZ;
    public final /* synthetic */ AL02fFI zhrt;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ItX6BnZf(List list, AL02fFI aL02fFI, Gb.VI3TfJlk vI3TfJlk, Rule rule, Continuation continuation) {
        super(2, continuation);
        this.ihueSqAL = list;
        this.zhrt = aL02fFI;
        this.yDLVZ = vI3TfJlk;
        this.jy5Wq = rule;
    }

    public static final void ihueSqAL(AL02fFI aL02fFI, Gb.VI3TfJlk vI3TfJlk, List list, Rule rule, I4CCheckResponse i4CCheckResponse) {
        if (i4CCheckResponse != null && StringsKt.equals$default(i4CCheckResponse.getStatus(), "S", false, 2, null)) {
            kotlinx.coroutines.Lx1jI.zDWsfFRp(kotlinx.coroutines.OhhnIqrf.njNibPNp, kotlinx.coroutines.Q5YIo.aXYSYCVY(), null, new EfnyevO(vI3TfJlk, list, i4CCheckResponse, rule, aL02fFI, null), 2, null);
            return;
        }
        if (i4CCheckResponse != null) {
            LogUtil logUtil = LogUtil.INSTANCE;
            String str = aL02fFI.aXYSYCVY;
            Intrinsics.checkNotNullExpressionValue(str, "access$getTAG$p(...)");
            LogUtil.error$default(logUtil, str, "callI4CServerConfig: Error: =====>>:: " + i4CCheckResponse.getStatusDesc(), null, 4, null);
        }
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new ItX6BnZf(this.ihueSqAL, this.zhrt, this.yDLVZ, this.jy5Wq, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((ItX6BnZf) create((kotlinx.coroutines.QLaNltKD) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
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
            commonRequest.setInstalledApps(this.ihueSqAL);
            Jg4Z0Io9 jg4Z0Io9 = Jg4Z0Io9.eszJ2B0a;
            final AL02fFI aL02fFI = this.zhrt;
            final Gb.VI3TfJlk vI3TfJlk = this.yDLVZ;
            final List list = this.ihueSqAL;
            final Rule rule = this.jy5Wq;
            Response.Listener listener = new Response.Listener() { // from class: zu.PGzD6265
                @Override // com.android.volley.Response.Listener
                public final void onResponse(Object obj2) {
                    ItX6BnZf.ihueSqAL(aL02fFI, vI3TfJlk, list, rule, (I4CCheckResponse) obj2);
                }
            };
            final AL02fFI aL02fFI2 = this.zhrt;
            final List list2 = this.ihueSqAL;
            final Gb.VI3TfJlk vI3TfJlk2 = this.yDLVZ;
            final Rule rule2 = this.jy5Wq;
            Jg4Z0Io9.yxejkub(commonRequest, listener, new Response.ErrorListener() { // from class: zu.AliKj1I
                @Override // com.android.volley.Response.ErrorListener
                public final void onErrorResponse(VolleyError volleyError) {
                    ItX6BnZf.ihueSqAL(aL02fFI2, list2, vI3TfJlk2, rule2, volleyError);
                }
            });
        } catch (Exception e10) {
            LogUtil logUtil = LogUtil.INSTANCE;
            String str = this.zhrt.aXYSYCVY;
            Intrinsics.checkNotNullExpressionValue(str, "access$getTAG$p(...)");
            logUtil.error(str, "callI4CServerConfig: Error: =====>>:: " + e10, e10);
        }
        return Unit.INSTANCE;
    }

    public static final void ihueSqAL(AL02fFI aL02fFI, List list, Gb.VI3TfJlk vI3TfJlk, Rule rule, VolleyError volleyError) {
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
        UvR31Td authListener = new UvR31Td(aL02fFI, list, vI3TfJlk, rule);
        Intrinsics.checkNotNullParameter(authListener, "authListener");
        Intrinsics.checkNotNullParameter("ID7", "from");
        kotlinx.coroutines.Lx1jI.zDWsfFRp(kotlinx.coroutines.OhhnIqrf.njNibPNp, kotlinx.coroutines.Q5YIo.aXYSYCVY(), null, new CWlPQz9u(iEszJ2B0a, "ID7", authListener, null), 2, null);
    }
}
