package zu;

import Z9.PURLX;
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
import p021ai.protectt.app.security.api.shouldnotobfuscated.dto.DeviceDetails;
import p021ai.protectt.app.security.api.shouldnotobfuscated.dto.HandShakeResponse;
import p021ai.protectt.app.security.common.helper.LogUtil;
import p021ai.protectt.app.security.main.N5ObrQe;
import p021ai.protectt.app.security.shouldnotobfuscated.dto.AnalyticsData;
import p021ai.protectt.app.security.shouldnotobfuscated.dto.ClientInfo;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
public final class Gyx10a extends SuspendLambda implements Function2 {
    public final /* synthetic */ String ihueSqAL;
    public final /* synthetic */ AL02fFI yDLVZ;
    public final /* synthetic */ List zhrt;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Gyx10a(String str, List list, AL02fFI aL02fFI, Continuation continuation) {
        super(2, continuation);
        this.ihueSqAL = str;
        this.zhrt = list;
        this.yDLVZ = aL02fFI;
    }

    public static final void ihueSqAL(AL02fFI aL02fFI, HandShakeResponse handShakeResponse) {
        if (handShakeResponse != null && StringsKt.equals$default(handShakeResponse.getStatus(), "S", false, 2, null)) {
            vu.U080F.uTIfLNK0(Boolean.TRUE, "app_protectt_analytics_data_sent");
            LogUtil logUtil = LogUtil.INSTANCE;
            Intrinsics.checkNotNullExpressionValue(aL02fFI.aXYSYCVY, "access$getTAG$p(...)");
            handShakeResponse.getStatus();
            logUtil.getClass();
        } else if (handShakeResponse != null) {
            LogUtil logUtil2 = LogUtil.INSTANCE;
            Intrinsics.checkNotNullExpressionValue(aL02fFI.aXYSYCVY, "access$getTAG$p(...)");
            handShakeResponse.getStatus();
            logUtil2.getClass();
        }
        PURLX purlx = PURLX.eszJ2B0a;
        PURLX.aXYSYCVY = false;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new Gyx10a(this.ihueSqAL, this.zhrt, this.yDLVZ, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((Gyx10a) create((kotlinx.coroutines.QLaNltKD) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        ResultKt.throwOnFailure(obj);
        try {
            MkXy0K3 mkXy0K3 = MkXy0K3.eLbhX59K;
            Intrinsics.checkNotNull(mkXy0K3);
            DeviceDetails deviceDetailsIvfTYNl = mkXy0K3.ivfTYNl();
            AnalyticsData analyticsData = new AnalyticsData();
            analyticsData.setOsVersion(deviceDetailsIvfTYNl.getOsVersion());
            analyticsData.setDeviceId(deviceDetailsIvfTYNl.getDeviceId());
            analyticsData.setBootStatus(this.ihueSqAL);
            analyticsData.setDeviceModel(deviceDetailsIvfTYNl.getDeviceModel());
            analyticsData.setSerialNo(this.zhrt);
            CommonRequest commonRequest = new CommonRequest();
            commonRequest.setAnalyticsData(analyticsData);
            ClientInfo clientInfo = N5ObrQe.tJtGp6b;
            Integer numBoxInt = clientInfo != null ? Boxing.boxInt(clientInfo.getChannelId()) : null;
            Intrinsics.checkNotNull(numBoxInt);
            commonRequest.setChannelId(numBoxInt.intValue());
            Jg4Z0Io9 jg4Z0Io9 = Jg4Z0Io9.eszJ2B0a;
            final AL02fFI aL02fFI = this.yDLVZ;
            Response.Listener listener = new Response.Listener() { // from class: zu.U080F
                @Override // com.android.volley.Response.Listener
                public final void onResponse(Object obj2) {
                    Gyx10a.ihueSqAL(aL02fFI, (HandShakeResponse) obj2);
                }
            };
            final AL02fFI aL02fFI2 = this.yDLVZ;
            Jg4Z0Io9.mTWLV(commonRequest, listener, new Response.ErrorListener() { // from class: zu.VI3TfJlk
                @Override // com.android.volley.Response.ErrorListener
                public final void onErrorResponse(VolleyError volleyError) {
                    Gyx10a.ihueSqAL(aL02fFI2, volleyError);
                }
            });
        } catch (Exception e10) {
            LogUtil logUtil = LogUtil.INSTANCE;
            String str = this.yDLVZ.aXYSYCVY;
            Intrinsics.checkNotNullExpressionValue(str, "access$getTAG$p(...)");
            logUtil.error(str, "callAnalyticsdata API: Error: ===>:: " + e10, e10);
            PURLX purlx = PURLX.eszJ2B0a;
            PURLX.aXYSYCVY = false;
        }
        return Unit.INSTANCE;
    }

    public static final void ihueSqAL(AL02fFI aL02fFI, VolleyError volleyError) {
        LogUtil logUtil = LogUtil.INSTANCE;
        String str = aL02fFI.aXYSYCVY;
        Intrinsics.checkNotNullExpressionValue(str, "access$getTAG$p(...)");
        LogUtil.error$default(logUtil, str, "callAnalyticsdata API: Error: ===>:: " + volleyError, null, 4, null);
        PURLX purlx = PURLX.eszJ2B0a;
        PURLX.aXYSYCVY = false;
    }
}
