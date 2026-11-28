package p357lj;

import android.content.Context;
import android.text.TextUtils;
import com.android.volley.Response;
import com.android.volley.VolleyError;
import com.paytm.network.CJRCommonNetworkCall;
import com.paytm.network.model.IJRPaytmDataModel;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.paytm.pluginupi.accountlinking.common.data.model.AAnYcst;
import net.one97.paytm.pluginupi.common.gtm.UpiGTMLoader;
import net.one97.paytm.pluginupi.common.model.H8UuVVi;
import net.one97.paytm.pluginupi.common.model.SFMiYa;
import net.one97.paytm.pluginupi.common.model.U080F;
import net.one97.paytm.pluginupi.common.network.HicDZW;
import net.one97.paytm.pluginupi.common.network.LNd998w;
import net.one97.paytm.pluginupi.common.network.Lx1jI;
import net.one97.paytm.pluginupi.common.network.N1vNRFSd;
import net.one97.paytm.pluginupi.common.repository.JQAVH;
import net.one97.paytm.pluginupi.common.utils.Gyx10a;
import net.one97.paytm.pluginupi.common.utils.O0DWnU;
import net.one97.paytm.pluginupi.common.utils.ZKBAd;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
public final class W7Cnq5 {
    public static volatile W7Cnq5 ivfTYNl;
    public final String aXYSYCVY;
    public final Context eszJ2B0a;
    public static final MY3jR eLbhX59K = new MY3jR(null);
    public static final int zDWsfFRp = 8;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR {
        public /* synthetic */ MY3jR(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final W7Cnq5 eszJ2B0a(Context context) {
            W7Cnq5 w7Cnq5;
            Intrinsics.checkNotNullParameter(context, "context");
            W7Cnq5 w7Cnq6 = W7Cnq5.ivfTYNl;
            if (w7Cnq6 != null) {
                return w7Cnq6;
            }
            synchronized (this) {
                w7Cnq5 = W7Cnq5.ivfTYNl;
                if (w7Cnq5 == null) {
                    w7Cnq5 = new W7Cnq5(context, null);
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

    public static final void mTWLV(JQAVH jqavh, IJRPaytmDataModel iJRPaytmDataModel) {
        jqavh.eszJ2B0a((SFMiYa) iJRPaytmDataModel);
    }

    public static final void qLLw0g(W7Cnq5 w7Cnq5, JQAVH jqavh, VolleyError volleyError) {
        O0DWnU.eszJ2B0a(w7Cnq5.aXYSYCVY, "In UpiProfileRemoteDataSource: ${System.currentTimeMillis()}, url: list-bank-account");
        jqavh.onError((N1vNRFSd) volleyError);
    }

    public static final void rJCQt16(JQAVH jqavh, VolleyError volleyError) {
        jqavh.onError((N1vNRFSd) volleyError);
    }

    public static final void uTIfLNK0(JQAVH jqavh, IJRPaytmDataModel iJRPaytmDataModel) {
        jqavh.eszJ2B0a((SFMiYa) iJRPaytmDataModel);
    }

    public static final void uYRSwDm(JQAVH jqavh, VolleyError volleyError) {
        jqavh.onError((N1vNRFSd) volleyError);
    }

    public static final void zPJpxWz(W7Cnq5 w7Cnq5, JQAVH jqavh, IJRPaytmDataModel iJRPaytmDataModel) {
        O0DWnU.eszJ2B0a(w7Cnq5.aXYSYCVY, "In UpiProfileRemoteDataSource: ${System.currentTimeMillis()}, url: list-bank-account");
        jqavh.eszJ2B0a((SFMiYa) iJRPaytmDataModel);
    }

    public final void q1ORKN(final JQAVH callback, String str, ArrayList accountRefIds, String str2, boolean z10, String str3, boolean z11) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        Intrinsics.checkNotNullParameter(accountRefIds, "accountRefIds");
        if (!Gyx10a.sVizei(this.eszJ2B0a)) {
            N1vNRFSd n1vNRFSd = new N1vNRFSd();
            n1vNRFSd.setmErrorCode(p497q7.SFMiYa.NETWORK_ERROR_CODE);
            callback.onError(n1vNRFSd);
            return;
        }
        String strQ1ORKN = Lx1jI.eszJ2B0a.q1ORKN();
        String strJHZuq = UpiGTMLoader.pv6OM().jHZuq();
        Gyx10a gyx10a = Gyx10a.eszJ2B0a;
        Context context = this.eszJ2B0a;
        Intrinsics.checkNotNull(strJHZuq);
        String strELbhX59K = gyx10a.eLbhX59K(context, strJHZuq);
        if (z11) {
            strELbhX59K = strELbhX59K + "&fetchCreditCardAccounts=true";
        }
        String str4 = strELbhX59K + "&requestId=" + strQ1ORKN + "&timestamp=" + System.currentTimeMillis();
        Map mapOZ7qYn = LNd998w.oZ7qYn(this.eszJ2B0a);
        JSONObject jSONObject = new JSONObject();
        JSONArray jSONArray = new JSONArray();
        Iterator it2 = accountRefIds.iterator();
        Intrinsics.checkNotNullExpressionValue(it2, "iterator(...)");
        while (it2.hasNext()) {
            Object next = it2.next();
            Intrinsics.checkNotNullExpressionValue(next, "next(...)");
            jSONArray.put((String) next);
        }
        try {
            jSONObject.put("screen_id", str3);
            jSONObject.put("deviceId", Gyx10a.rtsRj(this.eszJ2B0a));
            jSONObject.put("mobileNo", Gyx10a.eszJ2B0a.eImdmIyv(this.eszJ2B0a));
            jSONObject.put("requestId", strQ1ORKN);
            jSONObject.put("isProfileRequired", z10);
            jSONObject.put("vpa", str2);
            jSONObject.put("tempAccRefIds", jSONArray);
            for (Map.Entry entry : LNd998w.eLbhX59K(this.eszJ2B0a).entrySet()) {
                jSONObject.put((String) entry.getKey(), (String) entry.getValue());
            }
        } catch (JSONException e10) {
            ZKBAd.zDWsfFRp(e10);
        }
        CJRCommonNetworkCall.MethodType methodType = CJRCommonNetworkCall.MethodType.POST;
        AAnYcst aAnYcst = new AAnYcst();
        Map mapELbhX59K = LNd998w.eLbhX59K(this.eszJ2B0a);
        Intrinsics.checkNotNull(mapELbhX59K, "null cannot be cast to non-null type java.util.HashMap<kotlin.String?, kotlin.String?>");
        Intrinsics.checkNotNull(mapOZ7qYn, "null cannot be cast to non-null type java.util.HashMap<kotlin.String?, kotlin.String?>");
        HicDZW.rjljd6i(HicDZW.eszJ2B0a, this.eszJ2B0a, new U080F(methodType, str4, aAnYcst, (HashMap) mapELbhX59K, (HashMap) mapOZ7qYn, jSONObject.toString(), new Response.Listener() { // from class: lj.N1vNRFSd
            @Override // com.android.volley.Response.Listener
            public final void onResponse(Object obj) {
                W7Cnq5.uTIfLNK0(callback, (IJRPaytmDataModel) obj);
            }
        }, new Response.ErrorListener() { // from class: lj.XbU7b
            @Override // com.android.volley.Response.ErrorListener
            public final void onErrorResponse(VolleyError volleyError) {
                W7Cnq5.uYRSwDm(callback, volleyError);
            }
        }, str), null, null, 0, 0, false, false, null, null, 1020, null);
    }

    public final void rjljd6i(String str, String str2, final JQAVH callback, String str3, String str4, String str5, String str6, String str7, String str8) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        if (!Gyx10a.sVizei(this.eszJ2B0a)) {
            N1vNRFSd n1vNRFSd = new N1vNRFSd();
            n1vNRFSd.setmErrorCode(p497q7.SFMiYa.NETWORK_ERROR_CODE);
            callback.onError(n1vNRFSd);
            return;
        }
        Gyx10a gyx10a = Gyx10a.eszJ2B0a;
        String strZ3luKc = gyx10a.z3luKc();
        String strUahdTd = UpiGTMLoader.pv6OM().uahdTd();
        Context context = this.eszJ2B0a;
        Intrinsics.checkNotNull(strUahdTd);
        String str9 = gyx10a.eLbhX59K(context, strUahdTd) + "&requestId=" + strZ3luKc + "&timestamp=" + System.currentTimeMillis();
        Map mapOZ7qYn = LNd998w.oZ7qYn(this.eszJ2B0a);
        Intrinsics.checkNotNull(mapOZ7qYn, "null cannot be cast to non-null type java.util.HashMap<kotlin.String?, kotlin.String?>");
        HashMap map = (HashMap) mapOZ7qYn;
        LNd998w.eszJ2B0a(map, str8);
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("screen_id", str5);
            jSONObject.put("deviceId", Gyx10a.rtsRj(this.eszJ2B0a));
            jSONObject.put("mobile", gyx10a.eImdmIyv(this.eszJ2B0a));
            jSONObject.put("requestId", strZ3luKc);
            jSONObject.put("payerVa", str2);
            jSONObject.put("ifsc", str);
            if (str7 != null && str7.length() > 0) {
                jSONObject.put("prefferedPsp", str7);
            }
            jSONObject.put("payerName", gyx10a.rJCQt16(this.eszJ2B0a));
            jSONObject.put("shouldAutoBankLinkingOnFailure", true);
            if (!TextUtils.isEmpty(str6)) {
                jSONObject.put("featureType", str6);
            }
            for (Map.Entry entry : LNd998w.eLbhX59K(this.eszJ2B0a).entrySet()) {
                jSONObject.put((String) entry.getKey(), (String) entry.getValue());
            }
        } catch (JSONException e10) {
            ZKBAd.zDWsfFRp(e10);
        }
        CJRCommonNetworkCall.MethodType methodType = CJRCommonNetworkCall.MethodType.POST;
        net.one97.paytm.pluginupi.accountlinking.common.data.model.MY3jR mY3jR = new net.one97.paytm.pluginupi.accountlinking.common.data.model.MY3jR();
        Map mapELbhX59K = LNd998w.eLbhX59K(this.eszJ2B0a);
        Intrinsics.checkNotNull(mapELbhX59K, "null cannot be cast to non-null type java.util.HashMap<kotlin.String?, kotlin.String?>");
        HicDZW.rjljd6i(HicDZW.eszJ2B0a, this.eszJ2B0a, new U080F(methodType, str9, mY3jR, (HashMap) mapELbhX59K, map, jSONObject.toString(), new Response.Listener() { // from class: lj.RFQ3AA8
            @Override // com.android.volley.Response.Listener
            public final void onResponse(Object obj) {
                W7Cnq5.zPJpxWz(this.njNibPNp, callback, (IJRPaytmDataModel) obj);
            }
        }, new Response.ErrorListener() { // from class: lj.LNd998w
            @Override // com.android.volley.Response.ErrorListener
            public final void onErrorResponse(VolleyError volleyError) {
                W7Cnq5.qLLw0g(this.njNibPNp, callback, volleyError);
            }
        }, str3), null, null, 0, 0, false, false, null, null, 1020, null);
    }

    public final void yxejkub(final JQAVH callback, String str, String str2) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        if (!Gyx10a.sVizei(this.eszJ2B0a)) {
            N1vNRFSd n1vNRFSd = new N1vNRFSd();
            n1vNRFSd.setmErrorCode(p497q7.SFMiYa.NETWORK_ERROR_CODE);
            callback.onError(n1vNRFSd);
            return;
        }
        String strMVyDwN = UpiGTMLoader.pv6OM().mVyDwN();
        Gyx10a gyx10a = Gyx10a.eszJ2B0a;
        Context context = this.eszJ2B0a;
        Intrinsics.checkNotNull(strMVyDwN);
        String strELbhX59K = gyx10a.eLbhX59K(context, strMVyDwN);
        Lx1jI lx1jI = Lx1jI.eszJ2B0a;
        Context context2 = this.eszJ2B0a;
        String strAXYSYCVY = lx1jI.aXYSYCVY(context2, strELbhX59K, LNd998w.aXYSYCVY(context2));
        Map mapOZ7qYn = LNd998w.oZ7qYn(this.eszJ2B0a);
        JSONObject jSONObject = new JSONObject();
        Map mapAXYSYCVY = LNd998w.aXYSYCVY(this.eszJ2B0a);
        try {
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put(SDKConstants.KEY_BANK_CODE, str);
            jSONObject2.put("linkAccount", true);
            jSONObject2.put("bankCodeType", "UPI_BANK_CODE");
            JSONArray jSONArray = new JSONArray();
            jSONArray.put(jSONObject2);
            jSONObject.put("consentList", jSONArray);
            jSONObject.put("action", "AUTOMATIC_BANK_LINKING_ON_FAILURE");
            CJRCommonNetworkCall.MethodType methodType = CJRCommonNetworkCall.MethodType.POST;
            H8UuVVi h8UuVVi = new H8UuVVi();
            Intrinsics.checkNotNull(mapAXYSYCVY, "null cannot be cast to non-null type java.util.HashMap<kotlin.String?, kotlin.String?>");
            Intrinsics.checkNotNull(mapOZ7qYn, "null cannot be cast to non-null type java.util.HashMap<kotlin.String?, kotlin.String?>");
            HicDZW.rjljd6i(HicDZW.eszJ2B0a, this.eszJ2B0a, new U080F(methodType, strAXYSYCVY, h8UuVVi, (HashMap) mapAXYSYCVY, (HashMap) mapOZ7qYn, jSONObject.toString(), new Response.Listener() { // from class: lj.MY3jR
                @Override // com.android.volley.Response.Listener
                public final void onResponse(Object obj) {
                    W7Cnq5.mTWLV(callback, (IJRPaytmDataModel) obj);
                }
            }, new Response.ErrorListener() { // from class: lj.AAnYcst
                @Override // com.android.volley.Response.ErrorListener
                public final void onErrorResponse(VolleyError volleyError) {
                    W7Cnq5.rJCQt16(callback, volleyError);
                }
            }, str2), null, null, 0, 0, false, false, null, null, 1020, null);
        } catch (JSONException e10) {
            ZKBAd.zDWsfFRp(e10);
        }
    }

    public W7Cnq5(Context context) {
        this.eszJ2B0a = context;
        this.aXYSYCVY = "PulseEventTimeTracking";
    }
}
