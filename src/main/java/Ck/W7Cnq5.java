package Ck;

import android.content.Context;
import com.android.volley.Response;
import com.android.volley.VolleyError;
import com.paytm.network.CJRCommonNetworkCall;
import com.paytm.network.model.IJRPaytmDataModel;
import java.util.HashMap;
import java.util.Map;
import kotlin.io.ConstantsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.pluginupi.common.gtm.UpiGTMLoader;
import net.one97.paytm.pluginupi.common.model.SFMiYa;
import net.one97.paytm.pluginupi.common.model.U080F;
import net.one97.paytm.pluginupi.common.network.HicDZW;
import net.one97.paytm.pluginupi.common.network.Lx1jI;
import net.one97.paytm.pluginupi.common.repository.JQAVH;
import net.one97.paytm.pluginupi.common.utils.Gyx10a;
import net.one97.paytm.pluginupi.common.utils.O0DWnU;
import net.one97.paytm.pluginupi.common.utils.ZKBAd;
import net.one97.paytm.pluginupi.selectbank.data.models.IfscResponseV2;
import org.json.JSONObject;
import p363lp.GU39Hcg;
import p776zk.AccountProviderDto;
import p776zk.UpiPluginIfscDetailsDto;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
public final class W7Cnq5 {
    public static volatile W7Cnq5 ivfTYNl;
    public final Context eszJ2B0a;
    public static final MY3jR aXYSYCVY = new MY3jR(null);
    public static final int eLbhX59K = 8;
    public static final String zDWsfFRp = W7Cnq5.class.getSimpleName();

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR {
        public /* synthetic */ MY3jR(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final W7Cnq5 eszJ2B0a(Context context) {
            W7Cnq5 w7Cnq5;
            Intrinsics.checkNotNullParameter(context, "context");
            Context applicationContext = context.getApplicationContext();
            W7Cnq5 w7Cnq6 = W7Cnq5.ivfTYNl;
            if (w7Cnq6 != null) {
                return w7Cnq6;
            }
            synchronized (this) {
                w7Cnq5 = W7Cnq5.ivfTYNl;
                if (w7Cnq5 == null) {
                    Intrinsics.checkNotNull(applicationContext);
                    w7Cnq5 = new W7Cnq5(applicationContext, null);
                    W7Cnq5.ivfTYNl = w7Cnq5;
                }
            }
            return w7Cnq5;
        }

        public MY3jR() {
        }
    }

    public /* synthetic */ W7Cnq5(Context context, DefaultConstructorMarker defaultConstructorMarker) {
        this(context);
    }

    public static final void jAM6dcNA(JQAVH jqavh, VolleyError volleyError) {
        Intrinsics.checkNotNullParameter(volleyError, "volleyError");
        net.one97.paytm.pluginupi.common.network.N1vNRFSd n1vNRFSd = (net.one97.paytm.pluginupi.common.network.N1vNRFSd) volleyError;
        String TAG = zDWsfFRp;
        Intrinsics.checkNotNullExpressionValue(TAG, "TAG");
        O0DWnU.aXYSYCVY(TAG, n1vNRFSd.toString());
        n1vNRFSd.setUrl(net.one97.paytm.pluginupi.common.network.LNd998w.HicDZW.aXYSYCVY());
        jqavh.onError(n1vNRFSd);
    }

    public static final void q1ORKN(W7Cnq5 w7Cnq5, JQAVH jqavh, String str, VolleyError volleyError) {
        Intrinsics.checkNotNullParameter(volleyError, "volleyError");
        O0DWnU.eszJ2B0a("PulseEventTimeTracking", "In UpiProfileRemoteDataSource: ${System.currentTimeMillis()}, url: account-provider");
        net.one97.paytm.pluginupi.MY3jR.eszJ2B0a.eLbhX59K().rtsRj(w7Cnq5.eszJ2B0a, "UpiBankLinking", "LAP", "BankLinking_UpiRemoteDataSource_Trace", "event: api handleErrorCode || action: sending error || data:: statusCode: " + volleyError.networkResponse.statusCode + " errorMessage: " + volleyError.getMessage());
        int i10 = volleyError.networkResponse.statusCode;
        String message = volleyError.getMessage();
        if (message == null) {
            message = "";
        }
        w7Cnq5.rjljd6i(i10, jqavh, str, message);
    }

    public static final void qLLw0g(W7Cnq5 w7Cnq5, JQAVH jqavh, String str, IJRPaytmDataModel model) {
        Intrinsics.checkNotNullParameter(model, "model");
        O0DWnU.eszJ2B0a("PulseEventTimeTracking", "In UpiProfileRemoteDataSource: ${System.currentTimeMillis()}, url: account-provider");
        if (model instanceof AccountProviderDto) {
            net.one97.paytm.pluginupi.MY3jR.eszJ2B0a.eLbhX59K().rtsRj(w7Cnq5.eszJ2B0a, "UpiBankLinking", "LAP", "BankLinking_UpiRemoteDataSource_Trace", "event: api response received || action: sending response on callback success || data:: status: " + model.getNetworkResponse().statusCode + " uniqueRequestId: " + model.getUniqueRequestId());
            jqavh.eszJ2B0a((SFMiYa) model);
            return;
        }
        net.one97.paytm.pluginupi.MY3jR.eszJ2B0a.eLbhX59K().rtsRj(w7Cnq5.eszJ2B0a, "UpiBankLinking", "LAP", "BankLinking_UpiRemoteDataSource_Trace", "event: api response received || action: sending parsing error || data:: status: " + model.getNetworkResponse().statusCode + " uniqueRequestId: " + model.getUniqueRequestId());
        w7Cnq5.rjljd6i(-1, jqavh, str, "Error in parsing");
    }

    public static final void rJCQt16(JQAVH jqavh, IJRPaytmDataModel iJRPaytmDataModel) {
        jqavh.eszJ2B0a((IfscResponseV2) iJRPaytmDataModel);
    }

    public static final void uYRSwDm(JQAVH jqavh, IJRPaytmDataModel iJRPaytmDataModel) {
        jqavh.eszJ2B0a((UpiPluginIfscDetailsDto) iJRPaytmDataModel);
    }

    public static final void yxejkub(JQAVH jqavh, VolleyError volleyError) {
        Intrinsics.checkNotNullParameter(volleyError, "volleyError");
        net.one97.paytm.pluginupi.common.network.N1vNRFSd n1vNRFSd = (net.one97.paytm.pluginupi.common.network.N1vNRFSd) volleyError;
        String TAG = zDWsfFRp;
        Intrinsics.checkNotNullExpressionValue(TAG, "TAG");
        O0DWnU.aXYSYCVY(TAG, n1vNRFSd.toString());
        n1vNRFSd.setUrl(net.one97.paytm.pluginupi.common.network.LNd998w.HicDZW.aXYSYCVY());
        jqavh.onError(n1vNRFSd);
    }

    public final void mTWLV(final JQAVH callback, String str, String str2, String str3) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        if (!Gyx10a.sVizei(this.eszJ2B0a)) {
            net.one97.paytm.pluginupi.common.network.N1vNRFSd n1vNRFSd = new net.one97.paytm.pluginupi.common.network.N1vNRFSd();
            n1vNRFSd.setAlertMessage(this.eszJ2B0a.getString(GU39Hcg.network_error_message));
            n1vNRFSd.setmErrorCode(p497q7.SFMiYa.NETWORK_ERROR_CODE);
            callback.onError(n1vNRFSd);
            return;
        }
        String strAXYSYCVY = net.one97.paytm.pluginupi.common.network.LNd998w.JQAVH.aXYSYCVY();
        Map mapEszJ2B0a = net.one97.paytm.pluginupi.common.network.LNd998w.JQAVH.eszJ2B0a(this.eszJ2B0a);
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("ifscCode", str);
        } catch (Exception e10) {
            ZKBAd.zDWsfFRp(e10);
        }
        HicDZW.rjljd6i(HicDZW.eszJ2B0a, this.eszJ2B0a, new U080F(CJRCommonNetworkCall.MethodType.POST, strAXYSYCVY, new IfscResponseV2(null, null, null, null, null, null, 63, null), null, (HashMap) mapEszJ2B0a, jSONObject.toString(), new Response.Listener() { // from class: Ck.RFQ3AA8
            @Override // com.android.volley.Response.Listener
            public final void onResponse(Object obj) {
                W7Cnq5.rJCQt16(callback, (IJRPaytmDataModel) obj);
            }
        }, new Response.ErrorListener() { // from class: Ck.LNd998w
            @Override // com.android.volley.Response.ErrorListener
            public final void onErrorResponse(VolleyError volleyError) {
                W7Cnq5.jAM6dcNA(callback, volleyError);
            }
        }, str2), CJRCommonNetworkCall.VerticalId.TPAP_MONEYTRANSFER, CJRCommonNetworkCall.UserFacing.USER_FACING, -1, -1, false, false, null, null, 896, null);
    }

    public final void rjljd6i(int i10, JQAVH jqavh, String str, String str2) {
        net.one97.paytm.pluginupi.common.network.N1vNRFSd n1vNRFSd = new net.one97.paytm.pluginupi.common.network.N1vNRFSd(str2);
        StringBuilder sb2 = new StringBuilder();
        sb2.append(i10);
        n1vNRFSd.setmErrorCode(sb2.toString());
        n1vNRFSd.setUrl(str);
        jqavh.onError(n1vNRFSd);
    }

    public final int rtsRj() {
        return UpiGTMLoader.pv6OM().ziEMq() ? 12 : 8;
    }

    public final void uTIfLNK0(final JQAVH callback, String str, String str2, String str3) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        if (!Gyx10a.sVizei(this.eszJ2B0a)) {
            net.one97.paytm.pluginupi.common.network.N1vNRFSd n1vNRFSd = new net.one97.paytm.pluginupi.common.network.N1vNRFSd();
            n1vNRFSd.setAlertMessage(this.eszJ2B0a.getString(GU39Hcg.network_error_message));
            n1vNRFSd.setmErrorCode(p497q7.SFMiYa.NETWORK_ERROR_CODE);
            callback.onError(n1vNRFSd);
            return;
        }
        String strAXYSYCVY = net.one97.paytm.pluginupi.common.network.LNd998w.HicDZW.aXYSYCVY();
        Map mapEszJ2B0a = net.one97.paytm.pluginupi.common.network.LNd998w.HicDZW.eszJ2B0a(this.eszJ2B0a);
        JSONObject jSONObject = new JSONObject();
        JSONObject jSONObject2 = new JSONObject();
        try {
            jSONObject2.put("ifscCode", str);
            jSONObject.put("request", jSONObject2);
        } catch (Exception e10) {
            ZKBAd.zDWsfFRp(e10);
        }
        HicDZW.rjljd6i(HicDZW.eszJ2B0a, this.eszJ2B0a, new U080F(CJRCommonNetworkCall.MethodType.POST, strAXYSYCVY, new UpiPluginIfscDetailsDto("", "", null, "", "", ""), null, (HashMap) mapEszJ2B0a, jSONObject.toString(), new Response.Listener() { // from class: Ck.N1vNRFSd
            @Override // com.android.volley.Response.Listener
            public final void onResponse(Object obj) {
                W7Cnq5.uYRSwDm(callback, (IJRPaytmDataModel) obj);
            }
        }, new Response.ErrorListener() { // from class: Ck.XbU7b
            @Override // com.android.volley.Response.ErrorListener
            public final void onErrorResponse(VolleyError volleyError) {
                W7Cnq5.yxejkub(callback, volleyError);
            }
        }, str2), CJRCommonNetworkCall.VerticalId.TPAP_MONEYTRANSFER, CJRCommonNetworkCall.UserFacing.USER_FACING, -1, -1, false, false, null, null, 896, null);
    }

    public final void zPJpxWz(final JQAVH callback, String str, String str2) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        if (!Gyx10a.sVizei(this.eszJ2B0a)) {
            net.one97.paytm.pluginupi.MY3jR.eszJ2B0a.eLbhX59K().rtsRj(this.eszJ2B0a, "UpiBankLinking", "LAP", "BankLinking_UpiRemoteDataSource_Trace", "event: api no network error || action: sending error");
            net.one97.paytm.pluginupi.common.network.N1vNRFSd n1vNRFSd = new net.one97.paytm.pluginupi.common.network.N1vNRFSd();
            n1vNRFSd.setAlertMessage(this.eszJ2B0a.getString(GU39Hcg.network_error_message));
            n1vNRFSd.setmErrorCode(p497q7.SFMiYa.NETWORK_ERROR_CODE);
            callback.onError(n1vNRFSd);
            return;
        }
        final String str3 = (Gyx10a.eszJ2B0a.eLbhX59K(this.eszJ2B0a, net.one97.paytm.pluginupi.common.network.LNd998w.MY3jR.eszJ2B0a(this.eszJ2B0a)) + "&requestId=" + Lx1jI.eszJ2B0a.q1ORKN()) + "&topProviderCount=" + rtsRj();
        Map mapDUI84 = net.one97.paytm.pluginupi.common.network.LNd998w.dUI84(this.eszJ2B0a);
        CJRCommonNetworkCall.MethodType methodType = CJRCommonNetworkCall.MethodType.GET;
        AccountProviderDto accountProviderDto = new AccountProviderDto(null, "", "", "");
        Intrinsics.checkNotNull(mapDUI84, "null cannot be cast to non-null type java.util.HashMap<kotlin.String?, kotlin.String?>");
        HicDZW.rjljd6i(HicDZW.eszJ2B0a, this.eszJ2B0a, new U080F(methodType, str3, accountProviderDto, null, (HashMap) mapDUI84, null, new Response.Listener() { // from class: Ck.MY3jR
            @Override // com.android.volley.Response.Listener
            public final void onResponse(Object obj) {
                W7Cnq5.qLLw0g(this.njNibPNp, callback, str3, (IJRPaytmDataModel) obj);
            }
        }, new Response.ErrorListener() { // from class: Ck.AAnYcst
            @Override // com.android.volley.Response.ErrorListener
            public final void onErrorResponse(VolleyError volleyError) {
                W7Cnq5.q1ORKN(this.njNibPNp, callback, str3, volleyError);
            }
        }, str), CJRCommonNetworkCall.VerticalId.TPAP_UPI, CJRCommonNetworkCall.UserFacing.USER_FACING, -1, -1, false, true, "account-providers", null, ConstantsKt.MINIMUM_BLOCK_SIZE, null);
    }

    public W7Cnq5(Context context) {
        this.eszJ2B0a = context;
    }
}
