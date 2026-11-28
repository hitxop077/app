package zu;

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
import p021ai.protectt.app.security.common.helper.LogUtil;
import p021ai.protectt.app.security.main.N5ObrQe;
import p021ai.protectt.app.security.shouldnotobfuscated.dto.ClientInfo;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
public final class Q5YIo extends SuspendLambda implements Function2 {
    public final /* synthetic */ String ihueSqAL;
    public final /* synthetic */ AL02fFI zhrt;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Q5YIo(String str, Continuation continuation, AL02fFI aL02fFI) {
        super(2, continuation);
        this.ihueSqAL = str;
        this.zhrt = aL02fFI;
    }

    public static final void ihueSqAL(AL02fFI aL02fFI, CommonResponse commonResponse) {
        if (commonResponse == null || !StringsKt.equals$default(commonResponse.getStatus(), "S", false, 2, null)) {
            return;
        }
        LogUtil logUtil = LogUtil.INSTANCE;
        Intrinsics.checkNotNullExpressionValue(aL02fFI.aXYSYCVY, "access$getTAG$p(...)");
        logUtil.getClass();
        vu.U080F.uTIfLNK0(Boolean.TRUE, "app_protectt_props");
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new Q5YIo(this.ihueSqAL, continuation, this.zhrt);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return new Q5YIo(this.ihueSqAL, (Continuation) obj2, this.zhrt).invokeSuspend(Unit.INSTANCE);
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
            commonRequest.setProps(this.ihueSqAL);
            ClientInfo clientInfo = N5ObrQe.tJtGp6b;
            Integer numBoxInt = clientInfo != null ? Boxing.boxInt(clientInfo.getChannelId()) : null;
            Intrinsics.checkNotNull(numBoxInt);
            commonRequest.setChannelId(numBoxInt.intValue());
            Jg4Z0Io9 jg4Z0Io9 = Jg4Z0Io9.eszJ2B0a;
            final AL02fFI aL02fFI = this.zhrt;
            Response.Listener listener = new Response.Listener() { // from class: zu.Db8eU7XV
                @Override // com.android.volley.Response.Listener
                public final void onResponse(Object obj2) {
                    Q5YIo.ihueSqAL(aL02fFI, (CommonResponse) obj2);
                }
            };
            final AL02fFI aL02fFI2 = this.zhrt;
            Jg4Z0Io9.oZ7qYn(commonRequest, listener, new Response.ErrorListener() { // from class: zu.TPlO3
                @Override // com.android.volley.Response.ErrorListener
                public final void onErrorResponse(VolleyError volleyError) {
                    Q5YIo.ihueSqAL(aL02fFI2, volleyError);
                }
            });
        } catch (Exception e10) {
            LogUtil logUtil = LogUtil.INSTANCE;
            String str = this.zhrt.aXYSYCVY;
            Intrinsics.checkNotNullExpressionValue(str, "access$getTAG$p(...)");
            logUtil.error(str, "calDevProps API: Error: ====::: " + e10, e10);
        }
        return Unit.INSTANCE;
    }

    public static final void ihueSqAL(AL02fFI aL02fFI, VolleyError volleyError) {
        int iEszJ2B0a = F2eIDhA8.eszJ2B0a(volleyError);
        LogUtil logUtil = LogUtil.INSTANCE;
        String str = aL02fFI.aXYSYCVY;
        Intrinsics.checkNotNullExpressionValue(str, "access$getTAG$p(...)");
        LogUtil.error$default(logUtil, str, "calDevProps API: Error: ====::: " + iEszJ2B0a, null, 4, null);
    }
}
