package Jo;

import Io.AuthMandateRequestModelPlugin;
import Io.CheckMandateStatusRequestModelPlugin;
import Io.CheckMandateStatusResponseModelPlugin;
import Io.CreateMandateRequestModelPlugin;
import Io.CreateRecurringMandateRequestModelPlugin;
import Io.MandateDefaultResponseModelPlugin;
import Io.MandateListResponseModelPlugin;
import Io.MandateTimeLineResponse;
import android.content.Context;
import com.android.volley.Response;
import com.android.volley.VolleyError;
import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.paytm.network.CJRCommonNetworkCall;
import com.paytm.network.model.IJRPaytmDataModel;
import com.paytmbank.walletnew.passbook.utility.CJRConstants;
import java.util.HashMap;
import java.util.Map;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.pluginupi.common.gtm.UpiGTMLoader;
import net.one97.paytm.pluginupi.common.utils.ZTkvew3;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes4.dex */
public final class Gyx10a implements Ho.AAnYcst {
    public static final MY3jR eLbhX59K = new MY3jR(null);
    public static Gyx10a zDWsfFRp;
    public final Gson aXYSYCVY;
    public final Context eszJ2B0a;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR {
        public /* synthetic */ MY3jR(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final Gyx10a eszJ2B0a(Context context) {
            Intrinsics.checkNotNullParameter(context, "context");
            if (Gyx10a.zDWsfFRp == null) {
                Gyx10a.zDWsfFRp = new Gyx10a(context);
            }
            Gyx10a gyx10a = Gyx10a.zDWsfFRp;
            Intrinsics.checkNotNull(gyx10a);
            return gyx10a;
        }

        public MY3jR() {
        }
    }

    public Gyx10a(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.eszJ2B0a = context;
        this.aXYSYCVY = new GsonBuilder().disableHtmlEscaping().create();
    }

    public static final void ceTXybVl(Ho.AAnYcst.MY3jR mY3jR, VolleyError volleyError) {
        mY3jR.onError(new net.one97.paytm.pluginupi.common.network.N1vNRFSd(volleyError));
    }

    public static final void d3penA(Ho.AAnYcst.MY3jR mY3jR, IJRPaytmDataModel iJRPaytmDataModel) {
        Intrinsics.checkNotNull(iJRPaytmDataModel, "null cannot be cast to non-null type net.one97.paytm.pluginupi.common.model.UpiPluginBaseDataModel");
        mY3jR.eszJ2B0a((net.one97.paytm.pluginupi.common.model.SFMiYa) iJRPaytmDataModel);
    }

    public static final void egsKh(Ho.AAnYcst.MY3jR mY3jR, IJRPaytmDataModel iJRPaytmDataModel) {
        Intrinsics.checkNotNull(iJRPaytmDataModel, "null cannot be cast to non-null type net.one97.paytm.pluginupi.common.model.UpiPluginBaseDataModel");
        mY3jR.eszJ2B0a((net.one97.paytm.pluginupi.common.model.SFMiYa) iJRPaytmDataModel);
    }

    public static final void f4bPf(Ho.AAnYcst.MY3jR mY3jR, VolleyError volleyError) {
        mY3jR.onError(new net.one97.paytm.pluginupi.common.network.N1vNRFSd(volleyError));
    }

    public static final void fIz14cTt(Ho.AAnYcst.MY3jR mY3jR, IJRPaytmDataModel iJRPaytmDataModel) {
        Intrinsics.checkNotNull(iJRPaytmDataModel, "null cannot be cast to non-null type net.one97.paytm.pluginupi.common.model.UpiPluginBaseDataModel");
        mY3jR.eszJ2B0a((net.one97.paytm.pluginupi.common.model.SFMiYa) iJRPaytmDataModel);
    }

    public static final void fk0tr(Ho.AAnYcst.MY3jR mY3jR, IJRPaytmDataModel iJRPaytmDataModel) {
        Intrinsics.checkNotNull(iJRPaytmDataModel, "null cannot be cast to non-null type net.one97.paytm.pluginupi.common.model.UpiPluginBaseDataModel");
        mY3jR.eszJ2B0a((net.one97.paytm.pluginupi.common.model.SFMiYa) iJRPaytmDataModel);
    }

    public static final void gA0EO(Ho.AAnYcst.MY3jR mY3jR, VolleyError volleyError) {
        mY3jR.onError(new net.one97.paytm.pluginupi.common.network.N1vNRFSd(volleyError));
    }

    public static final void jdF33N(Ho.AAnYcst.MY3jR mY3jR, IJRPaytmDataModel iJRPaytmDataModel) {
        Intrinsics.checkNotNull(iJRPaytmDataModel, "null cannot be cast to non-null type net.one97.paytm.upi.transaction.mandate.data.model.CheckMandateStatusResponseModelPlugin");
        mY3jR.eszJ2B0a((CheckMandateStatusResponseModelPlugin) iJRPaytmDataModel);
    }

    public static final void m7KrVcu(Ho.AAnYcst.MY3jR mY3jR, IJRPaytmDataModel iJRPaytmDataModel) {
        Intrinsics.checkNotNull(iJRPaytmDataModel, "null cannot be cast to non-null type net.one97.paytm.pluginupi.common.model.UpiPluginBaseDataModel");
        mY3jR.eszJ2B0a((net.one97.paytm.pluginupi.common.model.SFMiYa) iJRPaytmDataModel);
    }

    public static final void nyeBEo(Ho.AAnYcst.MY3jR mY3jR, IJRPaytmDataModel iJRPaytmDataModel) {
        Intrinsics.checkNotNull(iJRPaytmDataModel, "null cannot be cast to non-null type net.one97.paytm.pluginupi.common.model.UpiPluginBaseDataModel");
        mY3jR.eszJ2B0a((net.one97.paytm.pluginupi.common.model.SFMiYa) iJRPaytmDataModel);
    }

    public static final void rrOpSI(Ho.AAnYcst.MY3jR mY3jR, VolleyError volleyError) {
        mY3jR.onError(new net.one97.paytm.pluginupi.common.network.N1vNRFSd(volleyError));
    }

    public static final void sVizei(Ho.AAnYcst.MY3jR mY3jR, VolleyError volleyError) {
        mY3jR.onError(new net.one97.paytm.pluginupi.common.network.N1vNRFSd(volleyError));
    }

    public static final void sgXstV(Ho.AAnYcst.MY3jR mY3jR, IJRPaytmDataModel iJRPaytmDataModel) {
        Intrinsics.checkNotNull(iJRPaytmDataModel, "null cannot be cast to non-null type net.one97.paytm.pluginupi.common.model.UpiPluginBaseDataModel");
        mY3jR.eszJ2B0a((net.one97.paytm.pluginupi.common.model.SFMiYa) iJRPaytmDataModel);
    }

    public static final void wtGiK9b(Ho.AAnYcst.MY3jR mY3jR, VolleyError volleyError) {
        mY3jR.onError(new net.one97.paytm.pluginupi.common.network.N1vNRFSd(volleyError));
    }

    public static final void ydGaB1bU(Ho.AAnYcst.MY3jR mY3jR, VolleyError volleyError) {
        mY3jR.onError(new net.one97.paytm.pluginupi.common.network.N1vNRFSd(volleyError));
    }

    public static final void z3luKc(Ho.AAnYcst.MY3jR mY3jR, VolleyError volleyError) {
        mY3jR.onError(new net.one97.paytm.pluginupi.common.network.N1vNRFSd(volleyError));
    }

    public final void aNB31q(String str, Map map, Map map2, String str2, final Ho.AAnYcst.MY3jR mY3jR) {
        net.one97.paytm.pluginupi.common.network.HicDZW.rjljd6i(net.one97.paytm.pluginupi.common.network.HicDZW.eszJ2B0a, this.eszJ2B0a, new net.one97.paytm.pluginupi.common.model.U080F(CJRCommonNetworkCall.MethodType.POST, net.one97.paytm.pluginupi.common.network.LNd998w.q1ORKN(str, this.eszJ2B0a) + "&requestId=" + ZTkvew3.fIz14cTt(), new MandateDefaultResponseModelPlugin(null, null, null, null, null, null, null, 127, null), map2 != null ? new HashMap(map2) : null, new HashMap(map), String.valueOf(str2), new Response.Listener() { // from class: Jo.XbU7b
            @Override // com.android.volley.Response.Listener
            public final void onResponse(Object obj) {
                Gyx10a.fIz14cTt(mY3jR, (IJRPaytmDataModel) obj);
            }
        }, new Response.ErrorListener() { // from class: Jo.W7Cnq5
            @Override // com.android.volley.Response.ErrorListener
            public final void onErrorResponse(VolleyError volleyError) {
                Gyx10a.sVizei(mY3jR, volleyError);
            }
        }, null, 256, null), null, null, 0, 0, false, false, null, null, 1020, null);
    }

    @Override // Ho.AAnYcst
    public void aXYSYCVY(int i10, final Ho.AAnYcst.MY3jR callback) throws JSONException {
        Intrinsics.checkNotNullParameter(callback, "callback");
        JSONObject jSONObject = new JSONObject();
        jSONObject.put(CJRConstants.PAGE_NO, i10);
        jSONObject.put(CJRConstants.PAGE_SIZE, 20);
        String str = UpiGTMLoader.pv6OM().nuVNgEgU() + UpiGTMLoader.pv6OM().aaT6EaG();
        net.one97.paytm.pluginupi.common.network.HicDZW.rjljd6i(net.one97.paytm.pluginupi.common.network.HicDZW.eszJ2B0a, this.eszJ2B0a, new net.one97.paytm.pluginupi.common.model.U080F(CJRCommonNetworkCall.MethodType.POST, net.one97.paytm.pluginupi.common.network.LNd998w.q1ORKN(str, this.eszJ2B0a), new MandateListResponseModelPlugin(null, null, null, null, null, null, 63, null), null, new HashMap(myMyVU()), jSONObject.toString(), new Response.Listener() { // from class: Jo.HicDZW
            @Override // com.android.volley.Response.Listener
            public final void onResponse(Object obj) {
                Gyx10a.d3penA(callback, (IJRPaytmDataModel) obj);
            }
        }, new Response.ErrorListener() { // from class: Jo.JQAVH
            @Override // com.android.volley.Response.ErrorListener
            public final void onErrorResponse(VolleyError volleyError) {
                Gyx10a.f4bPf(callback, volleyError);
            }
        }, null, 256, null), null, null, 0, 0, false, false, null, null, 1020, null);
    }

    @Override // Ho.AAnYcst
    public void dUI84(Io.VI3TfJlk updateMandateRequestModel, Ho.AAnYcst.MY3jR callback) {
        Intrinsics.checkNotNullParameter(updateMandateRequestModel, "updateMandateRequestModel");
        Intrinsics.checkNotNullParameter(callback, "callback");
        aNB31q(UpiGTMLoader.pv6OM().jU0WYe() + UpiGTMLoader.pv6OM().jcL6PiUV(), myMyVU(), null, this.aXYSYCVY.toJson(updateMandateRequestModel), callback);
    }

    @Override // Ho.AAnYcst
    public void eLbhX59K(AuthMandateRequestModelPlugin authMandateRequestModel, final Ho.AAnYcst.MY3jR callback) {
        Intrinsics.checkNotNullParameter(authMandateRequestModel, "authMandateRequestModel");
        Intrinsics.checkNotNullParameter(callback, "callback");
        String json = this.aXYSYCVY.toJson(authMandateRequestModel);
        net.one97.paytm.pluginupi.common.network.HicDZW.rjljd6i(net.one97.paytm.pluginupi.common.network.HicDZW.eszJ2B0a, this.eszJ2B0a, new net.one97.paytm.pluginupi.common.model.U080F(CJRCommonNetworkCall.MethodType.POST, net.one97.paytm.pluginupi.common.network.LNd998w.q1ORKN(UpiGTMLoader.pv6OM().jU0WYe() + UpiGTMLoader.pv6OM().sMxPLer(), this.eszJ2B0a) + "&requestId=" + ZTkvew3.fIz14cTt(), new MandateDefaultResponseModelPlugin(null, null, null, null, null, null, null, 127, null), null, new HashMap(myMyVU()), json.toString(), new Response.Listener() { // from class: Jo.AAnYcst
            @Override // com.android.volley.Response.Listener
            public final void onResponse(Object obj) {
                Gyx10a.nyeBEo(callback, (IJRPaytmDataModel) obj);
            }
        }, new Response.ErrorListener() { // from class: Jo.RFQ3AA8
            @Override // com.android.volley.Response.ErrorListener
            public final void onErrorResponse(VolleyError volleyError) {
                Gyx10a.wtGiK9b(callback, volleyError);
            }
        }, null, 256, null), null, null, 0, 0, false, false, null, null, 1020, null);
    }

    @Override // Ho.AAnYcst
    public void eszJ2B0a(CreateRecurringMandateRequestModelPlugin createMandateRequestModel, final Ho.AAnYcst.MY3jR callback) {
        Intrinsics.checkNotNullParameter(createMandateRequestModel, "createMandateRequestModel");
        Intrinsics.checkNotNullParameter(callback, "callback");
        Map mapMyMyVU = myMyVU();
        net.one97.paytm.pluginupi.common.network.HicDZW.rjljd6i(net.one97.paytm.pluginupi.common.network.HicDZW.eszJ2B0a, this.eszJ2B0a, new net.one97.paytm.pluginupi.common.model.U080F(CJRCommonNetworkCall.MethodType.POST, net.one97.paytm.pluginupi.common.network.LNd998w.q1ORKN(UpiGTMLoader.pv6OM().jU0WYe() + UpiGTMLoader.pv6OM().jNLC3lHE(), this.eszJ2B0a), new MandateDefaultResponseModelPlugin(null, null, null, null, null, null, null, 127, null), null, new HashMap(mapMyMyVU), this.aXYSYCVY.toJson(createMandateRequestModel), new Response.Listener() { // from class: Jo.VVpVRy
            @Override // com.android.volley.Response.Listener
            public final void onResponse(Object obj) {
                Gyx10a.fk0tr(callback, (IJRPaytmDataModel) obj);
            }
        }, new Response.ErrorListener() { // from class: Jo.SFMiYa
            @Override // com.android.volley.Response.ErrorListener
            public final void onErrorResponse(VolleyError volleyError) {
                Gyx10a.z3luKc(callback, volleyError);
            }
        }, null, 256, null), null, null, 0, 0, false, false, null, null, 1020, null);
    }

    @Override // Ho.AAnYcst
    public void ivfTYNl(String umn, final Ho.AAnYcst.MY3jR callback) throws JSONException {
        Intrinsics.checkNotNullParameter(umn, "umn");
        Intrinsics.checkNotNullParameter(callback, "callback");
        String str = UpiGTMLoader.pv6OM().nuVNgEgU() + UpiGTMLoader.pv6OM().r5PETn();
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("umn", umn);
        net.one97.paytm.pluginupi.common.network.HicDZW.rjljd6i(net.one97.paytm.pluginupi.common.network.HicDZW.eszJ2B0a, this.eszJ2B0a, new net.one97.paytm.pluginupi.common.model.U080F(CJRCommonNetworkCall.MethodType.POST, net.one97.paytm.pluginupi.common.network.LNd998w.q1ORKN(str, this.eszJ2B0a), new MandateTimeLineResponse(null, null, null, null, 15, null), null, new HashMap(myMyVU()), jSONObject.toString(), new Response.Listener() { // from class: Jo.LNd998w
            @Override // com.android.volley.Response.Listener
            public final void onResponse(Object obj) {
                Gyx10a.sgXstV(callback, (IJRPaytmDataModel) obj);
            }
        }, new Response.ErrorListener() { // from class: Jo.N1vNRFSd
            @Override // com.android.volley.Response.ErrorListener
            public final void onErrorResponse(VolleyError volleyError) {
                Gyx10a.ydGaB1bU(callback, volleyError);
            }
        }, null, 256, null), null, null, 0, 0, false, false, null, null, 1020, null);
    }

    public final Map myMyVU() {
        HashMap map = new HashMap();
        map.put("channel", "paytm");
        map.put("Content-Type", "application/json");
        map.put("channel-token", p497q7.LNd998w.d3penA(this.eszJ2B0a));
        return map;
    }

    @Override // Ho.AAnYcst
    public void oZ7qYn(CheckMandateStatusRequestModelPlugin mandateStatusRequestModel, final Ho.AAnYcst.MY3jR callback) {
        Intrinsics.checkNotNullParameter(mandateStatusRequestModel, "mandateStatusRequestModel");
        Intrinsics.checkNotNullParameter(callback, "callback");
        if (net.one97.paytm.pluginupi.common.utils.Gyx10a.sVizei(this.eszJ2B0a)) {
            net.one97.paytm.pluginupi.common.network.HicDZW.rjljd6i(net.one97.paytm.pluginupi.common.network.HicDZW.eszJ2B0a, this.eszJ2B0a, new net.one97.paytm.pluginupi.common.model.U080F(CJRCommonNetworkCall.MethodType.POST, net.one97.paytm.pluginupi.common.network.LNd998w.AXWzg4r.eszJ2B0a.zDWsfFRp(this.eszJ2B0a), new CheckMandateStatusResponseModelPlugin(false, null, null, null, null, null, null, 127, null), null, (HashMap) net.one97.paytm.pluginupi.common.network.LNd998w.ivfTYNl(this.eszJ2B0a), net.one97.paytm.pluginupi.common.utils.Gyx10a.eszJ2B0a.nyeBEo(net.one97.paytm.pluginupi.common.network.LNd998w.AXWzg4r.ivfTYNl(this.eszJ2B0a, mandateStatusRequestModel.getTxnId())), new Response.Listener() { // from class: Jo.Lx1jI
                @Override // com.android.volley.Response.Listener
                public final void onResponse(Object obj) {
                    Gyx10a.jdF33N(callback, (IJRPaytmDataModel) obj);
                }
            }, new Response.ErrorListener() { // from class: Jo.Bv3FS
                @Override // com.android.volley.Response.ErrorListener
                public final void onErrorResponse(VolleyError volleyError) {
                    Gyx10a.gA0EO(callback, volleyError);
                }
            }, ""), CJRCommonNetworkCall.VerticalId.TPAP_UPI, CJRCommonNetworkCall.UserFacing.USER_FACING, -1, -1, true, false, null, null, 896, null);
        } else {
            net.one97.paytm.pluginupi.common.network.N1vNRFSd n1vNRFSd = new net.one97.paytm.pluginupi.common.network.N1vNRFSd();
            n1vNRFSd.setUrl(net.one97.paytm.pluginupi.common.network.LNd998w.AXWzg4r.eszJ2B0a.zDWsfFRp(this.eszJ2B0a));
            n1vNRFSd.setmErrorCode(p497q7.SFMiYa.NETWORK_ERROR_CODE);
            callback.onError(n1vNRFSd);
        }
    }

    @Override // Ho.AAnYcst
    public void osx7Pl0E(CreateMandateRequestModelPlugin createMandateRequestModel, Ho.AAnYcst.MY3jR callback) {
        Intrinsics.checkNotNullParameter(createMandateRequestModel, "createMandateRequestModel");
        Intrinsics.checkNotNullParameter(callback, "callback");
        aNB31q(UpiGTMLoader.pv6OM().jU0WYe() + UpiGTMLoader.pv6OM().rrOpSI(), myMyVU(), null, this.aXYSYCVY.toJson(createMandateRequestModel), callback);
    }

    @Override // Ho.AAnYcst
    public void rjljd6i(int i10, final Ho.AAnYcst.MY3jR callback) throws JSONException {
        Intrinsics.checkNotNullParameter(callback, "callback");
        JSONObject jSONObject = new JSONObject();
        jSONObject.put(CJRConstants.PAGE_NO, i10);
        jSONObject.put(CJRConstants.PAGE_SIZE, 20);
        String str = UpiGTMLoader.pv6OM().nuVNgEgU() + UpiGTMLoader.pv6OM().mdZSo();
        net.one97.paytm.pluginupi.common.network.HicDZW.rjljd6i(net.one97.paytm.pluginupi.common.network.HicDZW.eszJ2B0a, this.eszJ2B0a, new net.one97.paytm.pluginupi.common.model.U080F(CJRCommonNetworkCall.MethodType.POST, net.one97.paytm.pluginupi.common.network.LNd998w.q1ORKN(str, this.eszJ2B0a), new MandateListResponseModelPlugin(null, null, null, null, null, null, 63, null), null, new HashMap(myMyVU()), jSONObject.toString(), new Response.Listener() { // from class: Jo.MY3jR
            @Override // com.android.volley.Response.Listener
            public final void onResponse(Object obj) {
                Gyx10a.egsKh(callback, (IJRPaytmDataModel) obj);
            }
        }, new Response.ErrorListener() { // from class: Jo.GU39Hcg
            @Override // com.android.volley.Response.ErrorListener
            public final void onErrorResponse(VolleyError volleyError) {
                Gyx10a.ceTXybVl(callback, volleyError);
            }
        }, null, 256, null), null, null, 0, 0, false, false, null, null, 1020, null);
    }

    @Override // Ho.AAnYcst
    public void zDWsfFRp(Wo.VVpVRy updateMandateRequestBody, final Ho.AAnYcst.MY3jR callback) {
        Intrinsics.checkNotNullParameter(updateMandateRequestBody, "updateMandateRequestBody");
        Intrinsics.checkNotNullParameter(callback, "callback");
        Map mapMyMyVU = myMyVU();
        net.one97.paytm.pluginupi.common.network.HicDZW.rjljd6i(net.one97.paytm.pluginupi.common.network.HicDZW.eszJ2B0a, this.eszJ2B0a, new net.one97.paytm.pluginupi.common.model.U080F(CJRCommonNetworkCall.MethodType.POST, net.one97.paytm.pluginupi.common.network.LNd998w.q1ORKN(UpiGTMLoader.pv6OM().jU0WYe() + UpiGTMLoader.pv6OM().lLajV96G(), this.eszJ2B0a), new MandateDefaultResponseModelPlugin(null, null, null, null, null, null, null, 127, null), null, new HashMap(mapMyMyVU), this.aXYSYCVY.toJson(updateMandateRequestBody), new Response.Listener() { // from class: Jo.U080F
            @Override // com.android.volley.Response.Listener
            public final void onResponse(Object obj) {
                Gyx10a.m7KrVcu(callback, (IJRPaytmDataModel) obj);
            }
        }, new Response.ErrorListener() { // from class: Jo.VI3TfJlk
            @Override // com.android.volley.Response.ErrorListener
            public final void onErrorResponse(VolleyError volleyError) {
                Gyx10a.rrOpSI(callback, volleyError);
            }
        }, null, 256, null), null, null, 0, 0, false, false, null, null, 1020, null);
    }
}
