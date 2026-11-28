package Jk;

import Oj.UpiPluginServiceActionRequest;
import Oj.UpiPluginServiceActionResponse;
import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import com.android.volley.Response;
import com.android.volley.VolleyError;
import com.paytm.network.CJRCommonNetworkCall;
import com.paytm.network.model.IJRPaytmDataModel;
import com.paytm.sprint.sdk.SprintConfig;
import java.util.HashMap;
import java.util.Map;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import net.one97.paytm.common.widgets.ylg.jGfEYZZVjlBl;
import net.one97.paytm.pluginupi.common.gtm.UpiGTMLoader;
import net.one97.paytm.pluginupi.common.model.U080F;
import net.one97.paytm.pluginupi.common.network.HicDZW;
import net.one97.paytm.pluginupi.common.utils.Gyx10a;
import net.one97.paytm.pluginupi.common.utils.O0DWnU;
import net.one97.paytm.pluginupi.common.utils.VVpVRy;
import net.one97.paytm.pluginupi.common.utils.ZKBAd;
import net.one97.paytm.pluginupi.common.utils.ZTkvew3;
import p497q7.SFMiYa;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
public final class XbU7b {
    public static final AAnYcst ivfTYNl = new AAnYcst(null);
    public static final int osx7Pl0E = 8;
    public Handler eszJ2B0a;
    public final String aXYSYCVY = "SERVICE_ACTION";
    public final String eLbhX59K = "0";
    public final String zDWsfFRp = "106";

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst {
        public /* synthetic */ AAnYcst(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public AAnYcst() {
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public interface MY3jR {
        void eszJ2B0a(UpiPluginServiceActionResponse upiPluginServiceActionResponse);

        void onError(net.one97.paytm.pluginupi.common.network.N1vNRFSd n1vNRFSd);
    }

    public static final void jAM6dcNA(MY3jR mY3jR, VolleyError volleyError) {
        mY3jR.onError(new net.one97.paytm.pluginupi.common.network.N1vNRFSd(volleyError));
    }

    public static final void oyaOvpOs(XbU7b xbU7b, Context context, String str, MY3jR mY3jR, long j10, int i10, int i11) {
        xbU7b.mTWLV(context, str, mY3jR, j10, i10, i11 + 1);
    }

    public static final void rJCQt16(XbU7b xbU7b, Context context, String str, MY3jR mY3jR, long j10, int i10, int i11, IJRPaytmDataModel iJRPaytmDataModel) {
        xbU7b.oZ7qYn(context, iJRPaytmDataModel instanceof UpiPluginServiceActionResponse ? (UpiPluginServiceActionResponse) iJRPaytmDataModel : null, str, mY3jR, j10, i10, i11);
    }

    public static /* synthetic */ void uTIfLNK0(XbU7b xbU7b, Context context, UpiPluginServiceActionRequest upiPluginServiceActionRequest, boolean z10, MY3jR mY3jR, Ik.MY3jR mY3jR2, int i10, Object obj) {
        if ((i10 & 16) != 0) {
            mY3jR2 = null;
        }
        xbU7b.q1ORKN(context, upiPluginServiceActionRequest, z10, mY3jR, mY3jR2);
    }

    public static final void uYRSwDm(XbU7b xbU7b, Context context, boolean z10, MY3jR mY3jR, IJRPaytmDataModel iJRPaytmDataModel) {
        xbU7b.rjljd6i(context, iJRPaytmDataModel instanceof UpiPluginServiceActionResponse ? (UpiPluginServiceActionResponse) iJRPaytmDataModel : null, z10, mY3jR);
    }

    public static final void yxejkub(MY3jR mY3jR, VolleyError volleyError) {
        mY3jR.onError(new net.one97.paytm.pluginupi.common.network.N1vNRFSd(volleyError));
    }

    public final HashMap dUI84(Context context) {
        Map mapOZ7qYn = net.one97.paytm.pluginupi.common.network.LNd998w.oZ7qYn(context);
        Intrinsics.checkNotNull(mapOZ7qYn, "null cannot be cast to non-null type java.util.HashMap<kotlin.String?, kotlin.String?>");
        return (HashMap) mapOZ7qYn;
    }

    public final void mTWLV(final Context context, final String str, final MY3jR mY3jR, final long j10, final int i10, final int i11) {
        if (!Gyx10a.sVizei(context)) {
            net.one97.paytm.pluginupi.common.network.N1vNRFSd n1vNRFSd = new net.one97.paytm.pluginupi.common.network.N1vNRFSd();
            n1vNRFSd.setmErrorCode("-1");
            n1vNRFSd.setAlertMessage("Network not available");
            mY3jR.onError(n1vNRFSd);
            return;
        }
        try {
            String strHOufK = UpiGTMLoader.pv6OM().hOufK();
            String strRJCQt16 = VVpVRy.rJCQt16(context);
            String str2 = strHOufK + "?requestId=" + str + "&timestamp=" + System.currentTimeMillis() + "&deviceId=" + strRJCQt16;
            O0DWnU.eszJ2B0a(this.aXYSYCVY, "Checking service action status: " + str2);
            HicDZW.rjljd6i(HicDZW.eszJ2B0a, context, new U080F(CJRCommonNetworkCall.MethodType.GET, str2, new UpiPluginServiceActionResponse(null, null, null, null, null, 31, null), null, dUI84(context), null, new Response.Listener() { // from class: Jk.LNd998w
                @Override // com.android.volley.Response.Listener
                public final void onResponse(Object obj) {
                    XbU7b.rJCQt16(this.njNibPNp, context, str, mY3jR, j10, i10, i11, (IJRPaytmDataModel) obj);
                }
            }, new Response.ErrorListener() { // from class: Jk.N1vNRFSd
                @Override // com.android.volley.Response.ErrorListener
                public final void onErrorResponse(VolleyError volleyError) {
                    XbU7b.jAM6dcNA(mY3jR, volleyError);
                }
            }, "ServiceActionStatusApi", 32, null), CJRCommonNetworkCall.VerticalId.TPAP_MONEYTRANSFER, CJRCommonNetworkCall.UserFacing.USER_FACING, -1, -1, false, false, null, null, 960, null);
        } catch (Exception e10) {
            ZKBAd.zDWsfFRp(e10);
            net.one97.paytm.pluginupi.common.network.N1vNRFSd n1vNRFSd2 = new net.one97.paytm.pluginupi.common.network.N1vNRFSd();
            n1vNRFSd2.setAlertMessage("Status check request failed");
            n1vNRFSd2.setmErrorCode(SFMiYa.SERVER_ERROR_500);
            mY3jR.onError(n1vNRFSd2);
        }
    }

    public final void oZ7qYn(Context context, UpiPluginServiceActionResponse upiPluginServiceActionResponse, String str, MY3jR mY3jR, long j10, int i10, int i11) {
        if (upiPluginServiceActionResponse == null) {
            net.one97.paytm.pluginupi.common.network.N1vNRFSd n1vNRFSd = new net.one97.paytm.pluginupi.common.network.N1vNRFSd();
            n1vNRFSd.setAlertMessage("Invalid status check response");
            n1vNRFSd.setmErrorCode(SFMiYa.SERVER_ERROR_500);
            mY3jR.onError(n1vNRFSd);
            return;
        }
        O0DWnU.eszJ2B0a(this.aXYSYCVY, "Status check response: " + upiPluginServiceActionResponse.getStatus() + " - " + upiPluginServiceActionResponse.getRespCode());
        if (Intrinsics.areEqual(upiPluginServiceActionResponse.getRespCode(), this.eLbhX59K)) {
            O0DWnU.eszJ2B0a(this.aXYSYCVY, "Service action completed successfully");
            mY3jR.eszJ2B0a(upiPluginServiceActionResponse);
            return;
        }
        if (Intrinsics.areEqual(upiPluginServiceActionResponse.getRespCode(), this.zDWsfFRp)) {
            O0DWnU.eszJ2B0a(this.aXYSYCVY, "Still pending, continuing polling");
            rtsRj(context, str, mY3jR, 0L, j10, i10, i11);
            return;
        }
        O0DWnU.eszJ2B0a(this.aXYSYCVY, "Service action failed: " + upiPluginServiceActionResponse.getRespMessage());
        mY3jR.onError(new net.one97.paytm.pluginupi.common.network.N1vNRFSd(upiPluginServiceActionResponse.getRespCode(), upiPluginServiceActionResponse.getRespMessage()));
    }

    public final Handler osx7Pl0E() {
        if (this.eszJ2B0a == null) {
            this.eszJ2B0a = new Handler(Looper.getMainLooper());
        }
        Handler handler = this.eszJ2B0a;
        Intrinsics.checkNotNull(handler);
        return handler;
    }

    public final void qLLw0g(Context context, UpiPluginServiceActionResponse upiPluginServiceActionResponse, MY3jR mY3jR) {
        Integer intOrNull;
        Oj.LNd998w respDetails = upiPluginServiceActionResponse.getRespDetails();
        if (respDetails == null) {
            rtsRj(context, upiPluginServiceActionResponse.getRequestId(), mY3jR, SprintConfig.DEFAULT_CACHE_TIMEOUT, SprintConfig.DEFAULT_CACHE_TIMEOUT, 5, 0);
            return;
        }
        try {
            long jZPJpxWz = zPJpxWz(respDetails.getInitialDelay());
            long jZPJpxWz2 = zPJpxWz(respDetails.getPollTime());
            String maxRetries = respDetails.getMaxRetries();
            int iIntValue = (maxRetries == null || (intOrNull = StringsKt.toIntOrNull(maxRetries)) == null) ? 5 : intOrNull.intValue();
            O0DWnU.eszJ2B0a(this.aXYSYCVY, "Starting polling: initialDelayMs=" + jZPJpxWz + ", pollIntervalMs=" + jZPJpxWz2 + ", maxRetries=" + iIntValue);
            rtsRj(context, upiPluginServiceActionResponse.getRequestId(), mY3jR, jZPJpxWz, jZPJpxWz2, iIntValue, 0);
        } catch (Exception e10) {
            ZKBAd.zDWsfFRp(e10);
            rtsRj(context, upiPluginServiceActionResponse.getRequestId(), mY3jR, SprintConfig.DEFAULT_CACHE_TIMEOUT, SprintConfig.DEFAULT_CACHE_TIMEOUT, 5, 0);
        }
    }

    public final void rjljd6i(Context context, UpiPluginServiceActionResponse upiPluginServiceActionResponse, boolean z10, MY3jR mY3jR) {
        if (upiPluginServiceActionResponse == null) {
            net.one97.paytm.pluginupi.common.network.N1vNRFSd n1vNRFSd = new net.one97.paytm.pluginupi.common.network.N1vNRFSd();
            n1vNRFSd.setAlertMessage("Invalid response received");
            n1vNRFSd.setmErrorCode(SFMiYa.SERVER_ERROR_500);
            mY3jR.onError(n1vNRFSd);
            return;
        }
        O0DWnU.eszJ2B0a(this.aXYSYCVY, "Service action response: " + upiPluginServiceActionResponse.getStatus() + " - " + upiPluginServiceActionResponse.getRespCode());
        if (Intrinsics.areEqual(upiPluginServiceActionResponse.getRespCode(), this.eLbhX59K)) {
            mY3jR.eszJ2B0a(upiPluginServiceActionResponse);
            return;
        }
        if (!Intrinsics.areEqual(upiPluginServiceActionResponse.getRespCode(), this.zDWsfFRp)) {
            mY3jR.onError(new net.one97.paytm.pluginupi.common.network.N1vNRFSd(upiPluginServiceActionResponse.getRespCode(), upiPluginServiceActionResponse.getRespMessage()));
            return;
        }
        if (z10) {
            O0DWnU.eszJ2B0a(this.aXYSYCVY, "Response pending, starting polling");
            qLLw0g(context, upiPluginServiceActionResponse, mY3jR);
            return;
        }
        O0DWnU.eszJ2B0a(this.aXYSYCVY, "Response pending, but polling is disabled | usePolling=" + z10);
        mY3jR.eszJ2B0a(upiPluginServiceActionResponse);
    }

    public final void rtsRj(final Context context, final String str, final MY3jR mY3jR, long j10, final long j11, final int i10, final int i11) {
        if (i11 >= i10) {
            O0DWnU.eszJ2B0a(this.aXYSYCVY, "Polling limit reached");
            mY3jR.onError(new net.one97.paytm.pluginupi.common.network.N1vNRFSd("408", "Polling timeout - maximum retries reached"));
            return;
        }
        long j12 = i11 == 0 ? j10 : j11;
        O0DWnU.eszJ2B0a(this.aXYSYCVY, "Scheduling status check in " + j12 + "ms (retry " + i11 + "/" + i10 + ")");
        osx7Pl0E().postDelayed(new Runnable() { // from class: Jk.RFQ3AA8
            @Override // java.lang.Runnable
            public final void run() {
                XbU7b.oyaOvpOs(this.njNibPNp, context, str, mY3jR, j11, i10, i11);
            }
        }, j12);
    }

    public final long zPJpxWz(String str) {
        Long longOrNull;
        if (str == null || (longOrNull = StringsKt.toLongOrNull(str)) == null) {
            return SprintConfig.DEFAULT_CACHE_TIMEOUT;
        }
        long jLongValue = longOrNull.longValue();
        return jLongValue <= 0 ? SprintConfig.DEFAULT_CACHE_TIMEOUT : Math.min(jLongValue, SprintConfig.DEFAULT_CACHE_TIMEOUT);
    }

    public final void q1ORKN(final Context context, UpiPluginServiceActionRequest request, final boolean z10, final MY3jR callback, Ik.MY3jR mY3jR) {
        String strZDWsfFRp;
        HashMap mapAXYSYCVY;
        HashMap mapEszJ2B0a;
        String requestBody;
        String strELbhX59K;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(request, "request");
        Intrinsics.checkNotNullParameter(callback, "callback");
        if (!Gyx10a.sVizei(context)) {
            net.one97.paytm.pluginupi.common.network.N1vNRFSd n1vNRFSd = new net.one97.paytm.pluginupi.common.network.N1vNRFSd();
            n1vNRFSd.setmErrorCode("-1");
            n1vNRFSd.setAlertMessage("Network not available");
            callback.onError(n1vNRFSd);
            return;
        }
        try {
            if (mY3jR == null) {
                String strCS1hSU = UpiGTMLoader.pv6OM().cS1hSU();
                String strFIz14cTt = ZTkvew3.fIz14cTt();
                String strRJCQt16 = VVpVRy.rJCQt16(context);
                strZDWsfFRp = strCS1hSU + "?requestId=" + strFIz14cTt + "&timestamp=" + System.currentTimeMillis() + "&deviceId=" + strRJCQt16;
                mapEszJ2B0a = dUI84(context);
                requestBody = request.toRequestBody();
                strELbhX59K = jGfEYZZVjlBl.iKmWGBBXDTFnbQJ;
                mapAXYSYCVY = null;
            } else {
                strZDWsfFRp = mY3jR.zDWsfFRp();
                mapAXYSYCVY = mY3jR.aXYSYCVY();
                mapEszJ2B0a = mY3jR.eszJ2B0a();
                requestBody = request.toRequestBody();
                strELbhX59K = mY3jR.eLbhX59K();
            }
            String str = requestBody;
            HashMap map = mapEszJ2B0a;
            String str2 = strELbhX59K;
            HashMap map2 = mapAXYSYCVY;
            O0DWnU.eszJ2B0a(this.aXYSYCVY, "Executing service action API: " + strZDWsfFRp);
            HicDZW.rjljd6i(HicDZW.eszJ2B0a, context, new U080F(CJRCommonNetworkCall.MethodType.POST, strZDWsfFRp, new UpiPluginServiceActionResponse(null, null, null, null, null, 31, null), map2, map, str, new Response.Listener() { // from class: Jk.MY3jR
                @Override // com.android.volley.Response.Listener
                public final void onResponse(Object obj) {
                    XbU7b.uYRSwDm(this.njNibPNp, context, z10, callback, (IJRPaytmDataModel) obj);
                }
            }, new Response.ErrorListener() { // from class: Jk.AAnYcst
                @Override // com.android.volley.Response.ErrorListener
                public final void onErrorResponse(VolleyError volleyError) {
                    XbU7b.yxejkub(callback, volleyError);
                }
            }, str2), CJRCommonNetworkCall.VerticalId.TPAP_MONEYTRANSFER, CJRCommonNetworkCall.UserFacing.USER_FACING, -1, -1, false, false, null, null, 960, null);
        } catch (Exception e10) {
            ZKBAd.zDWsfFRp(e10);
            net.one97.paytm.pluginupi.common.network.N1vNRFSd n1vNRFSd2 = new net.one97.paytm.pluginupi.common.network.N1vNRFSd();
            n1vNRFSd2.setAlertMessage("Service action request failed");
            n1vNRFSd2.setmErrorCode(SFMiYa.SERVER_ERROR_500);
            callback.onError(n1vNRFSd2);
        }
    }
}
