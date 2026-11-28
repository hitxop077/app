package p508qj;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import com.android.volley.Response;
import com.android.volley.VolleyError;
import com.paytm.network.CJRCommonNetworkCall;
import com.paytm.network.model.IJRPaytmDataModel;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import net.one97.paytm.pluginupi.common.gtm.UpiGTMLoader;
import net.one97.paytm.pluginupi.common.model.SFMiYa;
import net.one97.paytm.pluginupi.common.model.U080F;
import net.one97.paytm.pluginupi.common.network.HicDZW;
import net.one97.paytm.pluginupi.common.network.LNd998w;
import net.one97.paytm.pluginupi.common.network.N1vNRFSd;
import net.one97.paytm.pluginupi.common.repository.JQAVH;
import net.one97.paytm.pluginupi.common.utils.Gyx10a;
import net.one97.paytm.pluginupi.common.utils.RNKsLmd;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import p419nj.CreateProfileResponseModel;
import p419nj.CreateProfileResponseStatus;
import p746yj.GMtmhHQ;
import p746yj.ZKBAd;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
public final class W7Cnq5 implements p448oj.AAnYcst {
    public static final MY3jR dUI84 = new MY3jR(null);
    public static final int oZ7qYn = 8;
    public Handler aXYSYCVY;
    public int eLbhX59K;
    public final Context eszJ2B0a;
    public long ivfTYNl;
    public long osx7Pl0E;
    public long zDWsfFRp;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst implements RNKsLmd.AAnYcst {
        public final /* synthetic */ String aXYSYCVY;
        public final /* synthetic */ String eLbhX59K;
        public final /* synthetic */ JQAVH zDWsfFRp;

        public AAnYcst(String str, String str2, JQAVH jqavh) {
            this.aXYSYCVY = str;
            this.eLbhX59K = str2;
            this.zDWsfFRp = jqavh;
        }

        @Override // net.one97.paytm.pluginupi.common.utils.RNKsLmd.AAnYcst
        public void aXYSYCVY(SFMiYa sFMiYa, RNKsLmd.MY3jR mY3jR) {
            if (sFMiYa instanceof CreateProfileResponseModel) {
                GMtmhHQ gMtmhHQ = GMtmhHQ.eszJ2B0a;
                Context context = W7Cnq5.this.eszJ2B0a;
                String strGOqrBax = UpiGTMLoader.pv6OM().gOqrBax();
                Intrinsics.checkNotNullExpressionValue(strGOqrBax, "getCreateProfileStatusUrl(...)");
                CreateProfileResponseModel createProfileResponseModel = (CreateProfileResponseModel) sFMiYa;
                gMtmhHQ.eszJ2B0a(context, "upi_create_profile", strGOqrBax, this.aXYSYCVY, "Success", createProfileResponseModel.getRespCode(), createProfileResponseModel.getRespMessage(), String.valueOf(mY3jR != null ? mY3jR.eszJ2B0a() : null), W7Cnq5.this.yxejkub(), this.eLbhX59K);
                W7Cnq5.this.c1pvtY(createProfileResponseModel, this.zDWsfFRp, this.aXYSYCVY);
                return;
            }
            GMtmhHQ gMtmhHQ2 = GMtmhHQ.eszJ2B0a;
            Context context2 = W7Cnq5.this.eszJ2B0a;
            String strGOqrBax2 = UpiGTMLoader.pv6OM().gOqrBax();
            Intrinsics.checkNotNullExpressionValue(strGOqrBax2, "getCreateProfileStatusUrl(...)");
            String str = this.aXYSYCVY;
            ZKBAd zKBAd = ZKBAd.UPI_POLLING_TYPE_MISMATCH_ERROR;
            gMtmhHQ2.eszJ2B0a(context2, "upi_create_profile", strGOqrBax2, str, "Failure", zKBAd.getErrorCode(), zKBAd.getErrorMessage(), String.valueOf(mY3jR != null ? mY3jR.eszJ2B0a() : null), W7Cnq5.this.yxejkub(), this.eLbhX59K);
            this.zDWsfFRp.onError(new N1vNRFSd());
        }

        @Override // net.one97.paytm.pluginupi.common.utils.RNKsLmd.AAnYcst
        public void eszJ2B0a(N1vNRFSd n1vNRFSd, RNKsLmd.MY3jR mY3jR) {
            GMtmhHQ gMtmhHQ = GMtmhHQ.eszJ2B0a;
            Context context = W7Cnq5.this.eszJ2B0a;
            String strGOqrBax = UpiGTMLoader.pv6OM().gOqrBax();
            Intrinsics.checkNotNullExpressionValue(strGOqrBax, "getCreateProfileStatusUrl(...)");
            gMtmhHQ.eszJ2B0a(context, "upi_create_profile", strGOqrBax, this.aXYSYCVY, "Failure", n1vNRFSd != null ? n1vNRFSd.getmErrorCode() : null, n1vNRFSd != null ? n1vNRFSd.getAlertMessage() : null, String.valueOf(mY3jR != null ? mY3jR.eszJ2B0a() : null), W7Cnq5.this.yxejkub(), this.eLbhX59K);
            JQAVH jqavh = this.zDWsfFRp;
            Intrinsics.checkNotNull(n1vNRFSd, "null cannot be cast to non-null type net.one97.paytm.pluginupi.common.network.UpiPluginCustomVolleyError");
            jqavh.onError(n1vNRFSd);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR {
        public /* synthetic */ MY3jR(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final W7Cnq5 eszJ2B0a(Context context) {
            Intrinsics.checkNotNullParameter(context, "context");
            return new W7Cnq5(context, null);
        }

        public MY3jR() {
        }
    }

    public /* synthetic */ W7Cnq5(Context context, DefaultConstructorMarker defaultConstructorMarker) {
        this(context);
    }

    public static final void bsO5Vo(W7Cnq5 w7Cnq5, JQAVH jqavh, String str, String str2, String str3, IJRPaytmDataModel iJRPaytmDataModel) {
        w7Cnq5.mTWLV(iJRPaytmDataModel, jqavh, str, str2, str3);
    }

    public static final void eTQUrp(JQAVH jqavh, VolleyError volleyError) {
        jqavh.onError((N1vNRFSd) volleyError);
    }

    public static final void mK94T(W7Cnq5 w7Cnq5, JQAVH jqavh, String str, IJRPaytmDataModel iJRPaytmDataModel) {
        if (iJRPaytmDataModel instanceof CreateProfileResponseModel) {
            w7Cnq5.c1pvtY((CreateProfileResponseModel) iJRPaytmDataModel, jqavh, str);
        } else {
            jqavh.onError(new N1vNRFSd());
        }
    }

    public static final void q1ORKN(W7Cnq5 w7Cnq5, String str, JQAVH jqavh, String str2) {
        w7Cnq5.eImdmIyv(str, jqavh, str2);
    }

    public static final void rtsRj(W7Cnq5 w7Cnq5, CreateProfileResponseModel createProfileResponseModel, JQAVH jqavh, String str) {
        int i10 = w7Cnq5.eLbhX59K;
        w7Cnq5.eLbhX59K = i10 - 1;
        if (i10 > 0) {
            w7Cnq5.eImdmIyv(createProfileResponseModel.getRequestId(), jqavh, str);
        } else {
            jqavh.onError(new N1vNRFSd());
        }
    }

    public static final void sMxPLer(W7Cnq5 w7Cnq5, String str, String str2, JQAVH jqavh, String str3, VolleyError volleyError) {
        if (UpiGTMLoader.pv6OM().yRR2N()) {
            RNKsLmd rNKsLmd = RNKsLmd.eszJ2B0a;
            if (rNKsLmd.qLLw0g(volleyError instanceof N1vNRFSd ? (N1vNRFSd) volleyError : null)) {
                w7Cnq5.oyaOvpOs(rNKsLmd.dUI84(), str, str2, jqavh, str3);
                return;
            }
        }
        jqavh.onError(volleyError instanceof N1vNRFSd ? (N1vNRFSd) volleyError : null);
    }

    public final void c1pvtY(CreateProfileResponseModel createProfileResponseModel, JQAVH jqavh, String str) {
        if (StringsKt.equals(createProfileResponseModel.getStatus(), "PENDING", true) && Intrinsics.areEqual(createProfileResponseModel.getRespCode(), "106")) {
            qLLw0g(createProfileResponseModel.getRequestId(), jqavh, str);
            return;
        }
        if (StringsKt.equals(createProfileResponseModel.getStatus(), "SUCCESS", true) && Intrinsics.areEqual(createProfileResponseModel.getRespCode(), "0")) {
            jqavh.eszJ2B0a(createProfileResponseModel);
            return;
        }
        N1vNRFSd n1vNRFSd = new N1vNRFSd();
        n1vNRFSd.setmErrorCode(createProfileResponseModel.getRespCode());
        n1vNRFSd.setAlertMessage(createProfileResponseModel.getRespMessage());
        jqavh.onError(n1vNRFSd);
    }

    public final void eImdmIyv(String str, final JQAVH jqavh, final String str2) {
        if (!Gyx10a.sVizei(this.eszJ2B0a)) {
            N1vNRFSd n1vNRFSd = new N1vNRFSd();
            n1vNRFSd.setmErrorCode(p497q7.SFMiYa.NETWORK_ERROR_CODE);
            jqavh.onError(n1vNRFSd);
            return;
        }
        String strUYRSwDm = uYRSwDm(str);
        HashMap mapUTIfLNK0 = uTIfLNK0(str2);
        CJRCommonNetworkCall.MethodType methodType = CJRCommonNetworkCall.MethodType.GET;
        CreateProfileResponseModel createProfileResponseModel = new CreateProfileResponseModel(null, null, 3, null);
        Map mapELbhX59K = LNd998w.eLbhX59K(this.eszJ2B0a);
        Intrinsics.checkNotNull(mapELbhX59K, "null cannot be cast to non-null type java.util.HashMap<kotlin.String?, kotlin.String?>");
        HicDZW.rjljd6i(HicDZW.eszJ2B0a, this.eszJ2B0a, new U080F(methodType, strUYRSwDm, createProfileResponseModel, (HashMap) mapELbhX59K, mapUTIfLNK0, null, new Response.Listener() { // from class: qj.LNd998w
            @Override // com.android.volley.Response.Listener
            public final void onResponse(Object obj) {
                W7Cnq5.mK94T(this.njNibPNp, jqavh, str2, (IJRPaytmDataModel) obj);
            }
        }, new Response.ErrorListener() { // from class: qj.N1vNRFSd
            @Override // com.android.volley.Response.ErrorListener
            public final void onErrorResponse(VolleyError volleyError) {
                W7Cnq5.eTQUrp(jqavh, volleyError);
            }
        }, null, 256, null), null, null, 0, 0, false, false, null, null, 1020, null);
    }

    @Override // p448oj.RFQ3AA8
    public void eszJ2B0a(final JQAVH callback, final String str, String ifscList, boolean z10, final String screenName) {
        String str2;
        String str3;
        Gyx10a gyx10a;
        String str4;
        final String onboardPsp = str;
        Intrinsics.checkNotNullParameter(callback, "callback");
        Intrinsics.checkNotNullParameter(onboardPsp, "onboardPsp");
        Intrinsics.checkNotNullParameter(ifscList, "ifscList");
        Intrinsics.checkNotNullParameter(screenName, "screenName");
        if (!Gyx10a.sVizei(this.eszJ2B0a)) {
            N1vNRFSd n1vNRFSd = new N1vNRFSd();
            n1vNRFSd.setmErrorCode(p497q7.SFMiYa.NETWORK_ERROR_CODE);
            callback.onError(n1vNRFSd);
            return;
        }
        Gyx10a gyx10a2 = Gyx10a.eszJ2B0a;
        String strZ3luKc = gyx10a2.z3luKc();
        StringBuilder sb2 = new StringBuilder();
        sb2.append(UpiGTMLoader.pv6OM().bzHsCEa());
        sb2.append("?requestId=" + strZ3luKc);
        sb2.append("&fetchNewPollConfig=" + UpiGTMLoader.pv6OM().yRR2N());
        String string = sb2.toString();
        if (UpiGTMLoader.pv6OM().yRR2N()) {
            GMtmhHQ gMtmhHQ = GMtmhHQ.eszJ2B0a;
            Context context = this.eszJ2B0a;
            String strBzHsCEa = UpiGTMLoader.pv6OM().bzHsCEa();
            Intrinsics.checkNotNullExpressionValue(strBzHsCEa, "getCreateProfileUrl(...)");
            str3 = "ifscList";
            str2 = "onboardPsp";
            gyx10a = gyx10a2;
            GMtmhHQ.aXYSYCVY(gMtmhHQ, context, "upi_create_profile", strBzHsCEa, str, "Called", null, null, null, null, screenName, 480, null);
            onboardPsp = str;
        } else {
            str2 = "onboardPsp";
            str3 = "ifscList";
            gyx10a = gyx10a2;
        }
        Map mapOZ7qYn = LNd998w.oZ7qYn(this.eszJ2B0a);
        Intrinsics.checkNotNull(mapOZ7qYn, "null cannot be cast to non-null type java.util.HashMap<kotlin.String?, kotlin.String?>");
        HashMap map = (HashMap) mapOZ7qYn;
        LNd998w.eszJ2B0a(map, onboardPsp);
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("mobile", gyx10a.eImdmIyv(this.eszJ2B0a));
            jSONObject.put(str2, onboardPsp);
            str4 = strZ3luKc;
            try {
                jSONObject.put("requestId", str4);
                jSONObject.put("linkBankAccounts", z10);
                jSONObject.put(str3, new JSONArray(ifscList));
            } catch (JSONException e10) {
                e = e10;
                net.one97.paytm.pluginupi.common.utils.ZKBAd.zDWsfFRp(e);
            }
        } catch (JSONException e11) {
            e = e11;
            str4 = strZ3luKc;
        }
        jSONObject.toString();
        CJRCommonNetworkCall.MethodType methodType = CJRCommonNetworkCall.MethodType.POST;
        CreateProfileResponseModel createProfileResponseModel = new CreateProfileResponseModel(null, null, 3, null);
        Map mapELbhX59K = LNd998w.eLbhX59K(this.eszJ2B0a);
        Intrinsics.checkNotNull(mapELbhX59K, "null cannot be cast to non-null type java.util.HashMap<kotlin.String?, kotlin.String?>");
        final String str5 = str4;
        HicDZW.rjljd6i(HicDZW.eszJ2B0a, this.eszJ2B0a, new U080F(methodType, string, createProfileResponseModel, (HashMap) mapELbhX59K, map, jSONObject.toString(), new Response.Listener() { // from class: qj.MY3jR
            @Override // com.android.volley.Response.Listener
            public final void onResponse(Object obj) {
                W7Cnq5.bsO5Vo(this.njNibPNp, callback, onboardPsp, screenName, str5, (IJRPaytmDataModel) obj);
            }
        }, new Response.ErrorListener() { // from class: qj.AAnYcst
            @Override // com.android.volley.Response.ErrorListener
            public final void onErrorResponse(VolleyError volleyError) {
                W7Cnq5.sMxPLer(this.njNibPNp, str, screenName, callback, str5, volleyError);
            }
        }, null, 256, null), null, null, 0, 0, false, false, null, null, 1020, null);
    }

    public final void jAM6dcNA(final CreateProfileResponseModel responseModel, final JQAVH callback, final String onboardPsp) {
        Intrinsics.checkNotNullParameter(responseModel, "responseModel");
        Intrinsics.checkNotNullParameter(callback, "callback");
        Intrinsics.checkNotNullParameter(onboardPsp, "onboardPsp");
        if (!StringsKt.equals(responseModel.getStatus(), "PENDING", true) || !Intrinsics.areEqual(responseModel.getRespCode(), "106")) {
            if (StringsKt.equals(responseModel.getStatus(), "SUCCESS", true) && Intrinsics.areEqual(responseModel.getRespCode(), "0")) {
                callback.eszJ2B0a(responseModel);
                return;
            }
            N1vNRFSd n1vNRFSd = new N1vNRFSd();
            n1vNRFSd.setmErrorCode(responseModel.getRespCode());
            n1vNRFSd.setAlertMessage(responseModel.getRespMessage());
            callback.onError(n1vNRFSd);
            return;
        }
        CreateProfileResponseStatus respDetails = responseModel.getRespDetails();
        this.zDWsfFRp = respDetails != null ? respDetails.getPollingTimeMilliSec() : 0L;
        CreateProfileResponseStatus respDetails2 = responseModel.getRespDetails();
        this.eLbhX59K = respDetails2 != null ? respDetails2.getMaxRetriesInt() : 0;
        Handler handler = this.aXYSYCVY;
        if (handler != null) {
            Runnable runnable = new Runnable() { // from class: qj.RFQ3AA8
                @Override // java.lang.Runnable
                public final void run() {
                    W7Cnq5.rtsRj(this.njNibPNp, responseModel, callback, onboardPsp);
                }
            };
            CreateProfileResponseStatus respDetails3 = responseModel.getRespDetails();
            handler.postDelayed(runnable, respDetails3 != null ? respDetails3.getInitialDelayMilliSec() : 0L);
        }
    }

    public final void mTWLV(IJRPaytmDataModel iJRPaytmDataModel, JQAVH callback, String onboardPsp, String screenName, String upiRequestId) {
        List<Integer> list;
        Intrinsics.checkNotNullParameter(callback, "callback");
        Intrinsics.checkNotNullParameter(onboardPsp, "onboardPsp");
        Intrinsics.checkNotNullParameter(screenName, "screenName");
        Intrinsics.checkNotNullParameter(upiRequestId, "upiRequestId");
        if (!(iJRPaytmDataModel instanceof CreateProfileResponseModel)) {
            callback.onError(new N1vNRFSd());
            return;
        }
        if (!UpiGTMLoader.pv6OM().yRR2N()) {
            jAM6dcNA((CreateProfileResponseModel) iJRPaytmDataModel, callback, onboardPsp);
            return;
        }
        CreateProfileResponseModel createProfileResponseModel = (CreateProfileResponseModel) iJRPaytmDataModel;
        CreateProfileResponseStatus respDetails = createProfileResponseModel.getRespDetails();
        List<Integer> pollIntervalList = respDetails != null ? respDetails.getPollIntervalList() : null;
        if (Intrinsics.areEqual(createProfileResponseModel.getStatus(), "FAILURE") || (((list = pollIntervalList) == null || list.isEmpty()) && !n84TFkA9(createProfileResponseModel))) {
            jAM6dcNA(createProfileResponseModel, callback, onboardPsp);
        } else {
            rJCQt16(pollIntervalList, onboardPsp, screenName, callback, upiRequestId);
        }
    }

    public final boolean n84TFkA9(CreateProfileResponseModel createProfileResponseModel) {
        CreateProfileResponseStatus respDetails = createProfileResponseModel.getRespDetails();
        return (respDetails != null ? respDetails.getPollTime() : null) == null || createProfileResponseModel.getRespDetails().getMaxTries() == null || createProfileResponseModel.getRespDetails().getInitialDelay() == null;
    }

    public final void oyaOvpOs(List list, String str, String str2, JQAVH jqavh, String str3) {
        RNKsLmd rNKsLmd = RNKsLmd.eszJ2B0a;
        AAnYcst aAnYcst = new AAnYcst(str, str2, jqavh);
        Context context = this.eszJ2B0a;
        String strUYRSwDm = uYRSwDm(str3);
        HashMap mapUTIfLNK0 = uTIfLNK0(str);
        Map mapELbhX59K = LNd998w.eLbhX59K(this.eszJ2B0a);
        Intrinsics.checkNotNull(mapELbhX59K, "null cannot be cast to non-null type java.util.HashMap<kotlin.String?, kotlin.String?>");
        rNKsLmd.zPJpxWz(list, aAnYcst, "", context, strUYRSwDm, mapUTIfLNK0, (HashMap) mapELbhX59K, null, new CreateProfileResponseModel(null, null, 3, null));
    }

    public final void qLLw0g(final String str, final JQAVH jqavh, final String str2) {
        int i10 = this.eLbhX59K;
        this.eLbhX59K = i10 - 1;
        if (i10 <= 0) {
            jqavh.onError(new N1vNRFSd());
            return;
        }
        Handler handler = this.aXYSYCVY;
        if (handler != null) {
            handler.postDelayed(new Runnable() { // from class: qj.XbU7b
                @Override // java.lang.Runnable
                public final void run() {
                    W7Cnq5.q1ORKN(this.njNibPNp, str, jqavh, str2);
                }
            }, this.zDWsfFRp);
        }
    }

    public final void rJCQt16(List list, String onboardPsp, String screenName, JQAVH callback, String upiRequestId) {
        Intrinsics.checkNotNullParameter(onboardPsp, "onboardPsp");
        Intrinsics.checkNotNullParameter(screenName, "screenName");
        Intrinsics.checkNotNullParameter(callback, "callback");
        Intrinsics.checkNotNullParameter(upiRequestId, "upiRequestId");
        List list2 = list;
        if (list2 == null || list2.isEmpty()) {
            list = RNKsLmd.eszJ2B0a.dUI84();
        }
        oyaOvpOs(list, onboardPsp, screenName, callback, upiRequestId);
    }

    public final HashMap uTIfLNK0(String str) {
        Map mapOZ7qYn = LNd998w.oZ7qYn(this.eszJ2B0a);
        Intrinsics.checkNotNull(mapOZ7qYn, "null cannot be cast to non-null type java.util.HashMap<kotlin.String?, kotlin.String?>");
        HashMap map = (HashMap) mapOZ7qYn;
        LNd998w.eszJ2B0a(map, str);
        return map;
    }

    public final String uYRSwDm(String str) {
        StringBuilder sb2 = new StringBuilder();
        sb2.append(UpiGTMLoader.pv6OM().gOqrBax());
        sb2.append("?requestId=" + str);
        return sb2.toString();
    }

    public final String yxejkub() {
        long jCurrentTimeMillis = System.currentTimeMillis();
        this.osx7Pl0E = jCurrentTimeMillis;
        return String.valueOf(jCurrentTimeMillis - this.ivfTYNl);
    }

    public W7Cnq5(Context context) {
        this.eszJ2B0a = context;
        this.aXYSYCVY = new Handler(Looper.getMainLooper());
    }
}
