package zu;

import Z9.Ncz6mJ;
import com.android.volley.Response;
import com.android.volley.VolleyError;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import p021ai.protectt.app.security.api.shouldnotobfuscated.dto.CommonRequest;
import p021ai.protectt.app.security.api.shouldnotobfuscated.dto.CommonResponse;
import p021ai.protectt.app.security.api.shouldnotobfuscated.dto.SignalDto;
import p021ai.protectt.app.security.common.helper.LogUtil;
import p021ai.protectt.app.security.main.N5ObrQe;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
public final class UjGBKKw extends SuspendLambda implements Function2 {
    public final /* synthetic */ SignalDto ihueSqAL;
    public final /* synthetic */ AL02fFI zhrt;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public UjGBKKw(SignalDto signalDto, AL02fFI aL02fFI, Continuation continuation) {
        super(2, continuation);
        this.ihueSqAL = signalDto;
        this.zhrt = aL02fFI;
    }

    public static final void ihueSqAL(AL02fFI aL02fFI, CommonResponse commonResponse) {
        if (commonResponse != null && StringsKt.equals$default(commonResponse.getStatus(), "S", false, 2, null)) {
            LogUtil logUtil = LogUtil.INSTANCE;
            Intrinsics.checkNotNullExpressionValue(aL02fFI.aXYSYCVY, "access$getTAG$p(...)");
            logUtil.getClass();
        } else if (commonResponse != null) {
            LogUtil logUtil2 = LogUtil.INSTANCE;
            String str = aL02fFI.aXYSYCVY;
            Intrinsics.checkNotNullExpressionValue(str, "access$getTAG$p(...)");
            LogUtil.error$default(logUtil2, str, "sl: Error: =====>>:: " + commonResponse.getStatusDesc(), null, 4, null);
        }
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new UjGBKKw(this.ihueSqAL, this.zhrt, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return new UjGBKKw(this.ihueSqAL, this.zhrt, (Continuation) obj2).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        ResultKt.throwOnFailure(obj);
        try {
            CommonRequest commonRequest = new CommonRequest();
            MkXy0K3 mkXy0K3 = MkXy0K3.eLbhX59K;
            if (mkXy0K3 != null) {
                commonRequest.setDeviceDetails(mkXy0K3.ivfTYNl());
                commonRequest.setRequestInfo(MkXy0K3.zDWsfFRp());
            }
            commonRequest.setClientInfoHandshake(N5ObrQe.tJtGp6b);
            commonRequest.setSdkVersion("4.29(3)");
            commonRequest.setSignalDto(this.ihueSqAL);
            Jg4Z0Io9 jg4Z0Io9 = Jg4Z0Io9.eszJ2B0a;
            final AL02fFI aL02fFI = this.zhrt;
            Response.Listener listener = new Response.Listener() { // from class: zu.RNKsLmd
                @Override // com.android.volley.Response.Listener
                public final void onResponse(Object obj2) {
                    UjGBKKw.ihueSqAL(aL02fFI, (CommonResponse) obj2);
                }
            };
            final AL02fFI aL02fFI2 = this.zhrt;
            final SignalDto signalDto = this.ihueSqAL;
            Jg4Z0Io9.dUI84(commonRequest, listener, new Response.ErrorListener() { // from class: zu.I1KGSb0S
                @Override // com.android.volley.Response.ErrorListener
                public final void onErrorResponse(VolleyError volleyError) {
                    UjGBKKw.ihueSqAL(aL02fFI2, signalDto, volleyError);
                }
            });
        } catch (Exception e10) {
            LogUtil logUtil = LogUtil.INSTANCE;
            String str = this.zhrt.aXYSYCVY;
            Intrinsics.checkNotNullExpressionValue(str, "access$getTAG$p(...)");
            logUtil.error(str, "sl: Error: =====>>:: " + e10, e10);
        }
        return Unit.INSTANCE;
    }

    public static final void ihueSqAL(AL02fFI aL02fFI, SignalDto signalDto, VolleyError volleyError) {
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
        C7hy1o authListener = new C7hy1o(aL02fFI, signalDto);
        Intrinsics.checkNotNullParameter(authListener, "authListener");
        Intrinsics.checkNotNullParameter("ID9", "from");
        kotlinx.coroutines.Lx1jI.zDWsfFRp(kotlinx.coroutines.OhhnIqrf.njNibPNp, kotlinx.coroutines.Q5YIo.aXYSYCVY(), null, new CWlPQz9u(iEszJ2B0a, "ID9", authListener, null), 2, null);
    }
}
