package p689wk;

import Jj.RegisterUpiLiteModel;
import Jj.RegisterUpiLitePollingModel;
import Xj.AAnYcst;
import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import com.android.volley.NetworkResponse;
import com.android.volley.Response;
import com.android.volley.VolleyError;
import com.google.gson.Gson;
import com.paytm.network.CJRCommonNetworkCall;
import com.paytm.network.model.IJRPaytmDataModel;
import com.paytm.network.model.NetworkCustomError;
import hby71.NwCF.cGjUweLtXwkulA;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import net.one97.paytm.common.entity.shopping.CJRHomePageV2;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.paytm.pluginupi.common.gtm.UpiGTMLoader;
import net.one97.paytm.pluginupi.common.model.SFMiYa;
import net.one97.paytm.pluginupi.common.model.U080F;
import net.one97.paytm.pluginupi.common.model.transaction.UvR31Td;
import net.one97.paytm.pluginupi.common.network.HicDZW;
import net.one97.paytm.pluginupi.common.network.LNd998w;
import net.one97.paytm.pluginupi.common.network.Lx1jI;
import net.one97.paytm.pluginupi.common.network.N1vNRFSd;
import net.one97.paytm.pluginupi.common.repository.JQAVH;
import net.one97.paytm.pluginupi.common.utils.Gyx10a;
import net.one97.paytm.pluginupi.common.utils.O0DWnU;
import net.one97.paytm.pluginupi.common.utils.ZKBAd;
import net.one97.paytm.pluginupi.common.utils.ZTkvew3;
import org.json.JSONObject;
import p363lp.GU39Hcg;
import p630uk.MY3jR;
import p746yj.Qq2TyU2J;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes2.dex */
public class VVpVRy implements MY3jR {
    public static VVpVRy q1ORKN;
    public String dUI84;
    public String osx7Pl0E;
    public final Context zDWsfFRp;
    public final String eszJ2B0a = VVpVRy.class.getSimpleName();
    public long aXYSYCVY = 10000;
    public int eLbhX59K = 5;
    public int ivfTYNl = 0;
    public final boolean oZ7qYn = false;
    public final boolean rjljd6i = false;
    public final boolean zPJpxWz = false;
    public final String qLLw0g = "PulseEventTimeTracking";

    public VVpVRy(Context context) {
        this.zDWsfFRp = context;
    }

    public static /* synthetic */ void bsO5Vo(JQAVH jqavh, VolleyError volleyError) {
        if (jqavh != null) {
            jqavh.onError((N1vNRFSd) volleyError);
        }
    }

    public static synchronized VVpVRy egsKh(Context context) {
        try {
            if (q1ORKN == null) {
                q1ORKN = new VVpVRy(context);
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return q1ORKN;
    }

    public static /* synthetic */ void jAM6dcNA(Gj.MY3jR mY3jR, VolleyError volleyError) {
        NetworkCustomError networkCustomError = new NetworkCustomError();
        NetworkResponse networkResponse = volleyError.networkResponse;
        networkCustomError.setNetworkResponse(new com.paytm.network.model.NetworkResponse(networkResponse.statusCode, networkResponse.data, networkResponse.headers, networkResponse.notModified, networkResponse.networkTimeMs));
        mY3jR.eszJ2B0a(networkCustomError);
    }

    public static /* synthetic */ void n84TFkA9(JQAVH jqavh, VolleyError volleyError) {
        NetworkResponse networkResponse;
        N1vNRFSd n1vNRFSd = new N1vNRFSd();
        n1vNRFSd.setUrl(LNd998w.Gyx10a.aXYSYCVY());
        if (volleyError != null && (networkResponse = volleyError.networkResponse) != null && Lx1jI.uYRSwDm(String.valueOf(networkResponse.statusCode))) {
            n1vNRFSd.setmErrorCode("401");
        }
        jqavh.onError(n1vNRFSd);
    }

    public static /* synthetic */ void oyaOvpOs(JQAVH jqavh, IJRPaytmDataModel iJRPaytmDataModel) {
        if (jqavh != null) {
            jqavh.eszJ2B0a((SFMiYa) iJRPaytmDataModel);
        }
    }

    public static /* synthetic */ void uYRSwDm(Gj.MY3jR mY3jR, IJRPaytmDataModel iJRPaytmDataModel) {
        if (iJRPaytmDataModel instanceof CJRHomePageV2) {
            mY3jR.aXYSYCVY((CJRHomePageV2) iJRPaytmDataModel);
        }
    }

    @Override // p630uk.MY3jR
    public boolean aXYSYCVY() {
        return false;
    }

    /* JADX INFO: renamed from: c1pvtY, reason: merged with bridge method [inline-methods] */
    public void aNB31q(final JQAVH jqavh, final String str) {
        if (!Gyx10a.sVizei(this.zDWsfFRp)) {
            gOqrBax(jqavh);
            return;
        }
        String strQ1ORKN = LNd998w.q1ORKN(wtGiK9b(), this.zDWsfFRp);
        HashMap map = new HashMap();
        map.put("requestId", str);
        map.put("mobile", ZTkvew3.fk0tr(this.zDWsfFRp, Boolean.FALSE));
        HicDZW.eszJ2B0a.dUI84(this.zDWsfFRp, new U080F(CJRCommonNetworkCall.MethodType.GET, strQ1ORKN, new RegisterUpiLiteModel("", "", "", "", null), map, (HashMap) LNd998w.oZ7qYn(this.zDWsfFRp), null, new Response.Listener() { // from class: wk.W7Cnq5
            @Override // com.android.volley.Response.Listener
            public final void onResponse(Object obj) {
                this.njNibPNp.sgXstV(jqavh, str, (IJRPaytmDataModel) obj);
            }
        }, new Response.ErrorListener() { // from class: wk.GU39Hcg
            @Override // com.android.volley.Response.ErrorListener
            public final void onErrorResponse(VolleyError volleyError) {
                this.njNibPNp.ydGaB1bU(jqavh, volleyError);
            }
        }, ""), CJRCommonNetworkCall.VerticalId.TPAP_MONEYTRANSFER, CJRCommonNetworkCall.UserFacing.USER_FACING, -1, -1, false);
    }

    public String ceTXybVl() {
        return LNd998w.Gyx10a.aXYSYCVY();
    }

    public void d3penA(RegisterUpiLiteModel registerUpiLiteModel, JQAVH jqavh, String str) {
        if (registerUpiLiteModel != null) {
            try {
                if ("PENDING".equalsIgnoreCase(registerUpiLiteModel.getStatus()) && "106".equalsIgnoreCase(registerUpiLiteModel.getResponseCode())) {
                    f4bPf(jqavh, str);
                    return;
                }
            } catch (Exception e10) {
                ZKBAd.ivfTYNl(e10);
                rrOpSI(jqavh, this.zDWsfFRp.getString(GU39Hcg.upi_some_went_wrong), "", wtGiK9b());
                return;
            }
        }
        if (registerUpiLiteModel != null && "SUCCESS".equalsIgnoreCase(registerUpiLiteModel.getStatus()) && "0".equalsIgnoreCase(registerUpiLiteModel.getResponseCode())) {
            jqavh.eszJ2B0a(new Jj.GU39Hcg(registerUpiLiteModel.getLiteRegister().getLrn(), registerUpiLiteModel.getLiteRegister().getRespXML()));
        } else if (registerUpiLiteModel != null) {
            rrOpSI(jqavh, registerUpiLiteModel.getResponseMessage(), registerUpiLiteModel.getResponseCode(), wtGiK9b());
        } else {
            m7KrVcu(jqavh, wtGiK9b());
        }
    }

    public void eImdmIyv(final JQAVH jqavh, String str, String str2, String str3) {
        if (!Gyx10a.sVizei(this.zDWsfFRp)) {
            N1vNRFSd n1vNRFSd = new N1vNRFSd();
            n1vNRFSd.setmErrorCode(p497q7.SFMiYa.NETWORK_ERROR_CODE);
            if (jqavh != null) {
                jqavh.onError(n1vNRFSd);
                return;
            }
            return;
        }
        String strAXYSYCVY = net.one97.paytm.pluginupi.common.utils.VVpVRy.aXYSYCVY(this.zDWsfFRp, UpiGTMLoader.pv6OM().aJzbOa5L() + UpiGTMLoader.pv6OM().mtvoSHYx());
        Map mapOZ7qYn = LNd998w.oZ7qYn(this.zDWsfFRp);
        mapOZ7qYn.put(p497q7.SFMiYa.SESSION_UN_TOKEN, p497q7.LNd998w.d3penA(this.zDWsfFRp));
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("deviceId", ZTkvew3.c1pvtY(this.zDWsfFRp));
            jSONObject.put(SDKConstants.SEQUENCE_NUMBER, ZTkvew3.fIz14cTt());
            jSONObject.put("referralCode", str3);
            for (Map.Entry entry : LNd998w.eLbhX59K(this.zDWsfFRp).entrySet()) {
                jSONObject.put((String) entry.getKey(), entry.getValue());
            }
        } catch (Exception e10) {
            ZKBAd.zDWsfFRp(e10);
        }
        HicDZW.eszJ2B0a.ivfTYNl(this.zDWsfFRp, new U080F(CJRCommonNetworkCall.MethodType.POST, strAXYSYCVY, new UvR31Td(), (HashMap) LNd998w.eLbhX59K(this.zDWsfFRp), (HashMap) mapOZ7qYn, jSONObject.toString(), new Response.Listener() { // from class: wk.N1vNRFSd
            @Override // com.android.volley.Response.Listener
            public final void onResponse(Object obj) {
                VVpVRy.oyaOvpOs(jqavh, (IJRPaytmDataModel) obj);
            }
        }, new Response.ErrorListener() { // from class: wk.XbU7b
            @Override // com.android.volley.Response.ErrorListener
            public final void onErrorResponse(VolleyError volleyError) {
                VVpVRy.bsO5Vo(jqavh, volleyError);
            }
        }, str));
    }

    public void eTQUrp(final JQAVH jqavh, String str, String str2) {
        if (!Gyx10a.sVizei(this.zDWsfFRp)) {
            N1vNRFSd n1vNRFSd = new N1vNRFSd();
            n1vNRFSd.setmErrorCode(p497q7.SFMiYa.NETWORK_ERROR_CODE);
            jqavh.onError(n1vNRFSd);
            return;
        }
        String strAXYSYCVY = net.one97.paytm.pluginupi.common.utils.VVpVRy.aXYSYCVY(this.zDWsfFRp, UpiGTMLoader.pv6OM().aJzbOa5L() + UpiGTMLoader.pv6OM().jG8vLKI());
        Map mapOZ7qYn = LNd998w.oZ7qYn(this.zDWsfFRp);
        mapOZ7qYn.put(p497q7.SFMiYa.SESSION_UN_TOKEN, p497q7.LNd998w.d3penA(this.zDWsfFRp));
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("deviceId", ZTkvew3.c1pvtY(this.zDWsfFRp));
            jSONObject.put(SDKConstants.SEQUENCE_NUMBER, ZTkvew3.fIz14cTt());
            for (Map.Entry entry : LNd998w.eLbhX59K(this.zDWsfFRp).entrySet()) {
                jSONObject.put((String) entry.getKey(), entry.getValue());
            }
        } catch (Exception e10) {
            ZKBAd.zDWsfFRp(e10);
        }
        HicDZW.eszJ2B0a.ivfTYNl(this.zDWsfFRp, new U080F(CJRCommonNetworkCall.MethodType.POST, strAXYSYCVY, new UvR31Td(), (HashMap) LNd998w.eLbhX59K(this.zDWsfFRp), (HashMap) mapOZ7qYn, jSONObject.toString(), new Response.Listener() { // from class: wk.MY3jR
            @Override // com.android.volley.Response.Listener
            public final void onResponse(Object obj) {
                jqavh.eszJ2B0a((SFMiYa) ((IJRPaytmDataModel) obj));
            }
        }, new Response.ErrorListener() { // from class: wk.LNd998w
            @Override // com.android.volley.Response.ErrorListener
            public final void onErrorResponse(VolleyError volleyError) {
                jqavh.onError((N1vNRFSd) volleyError);
            }
        }, str));
    }

    @Override // p630uk.MY3jR
    public void eszJ2B0a(String str) {
        if (this.ivfTYNl < 27 && "RegistrationProgressPresenter".equalsIgnoreCase(str)) {
            int i10 = this.ivfTYNl;
            int i11 = i10 - 1;
            int i12 = i11 <= 5 ? i11 * 3 : ((i10 - 6) * 5) + 15;
            ArrayList arrayList = new ArrayList();
            arrayList.add("failed_attempts=" + i11 + ";time=" + i12);
            arrayList.add("sms_operator=" + this.osx7Pl0E + ";vmn=" + this.dUI84);
            arrayList.add("user_aborted_error");
            Qq2TyU2J.ivfTYNl(this.zDWsfFRp, "upi_onb_v1", "device_binding_sms_poll_aborted", arrayList, "", "/upi_onb_device_binding_process", "paytm");
        }
        Lx1jI.eszJ2B0a.eLbhX59K(this.zDWsfFRp, str);
    }

    public void f4bPf(final JQAVH jqavh, final String str) {
        if (gA0EO() > 0) {
            fk0tr().postDelayed(new Runnable() { // from class: wk.HicDZW
                @Override // java.lang.Runnable
                public final void run() {
                    this.njNibPNp.aNB31q(jqavh, str);
                }
            }, this.aXYSYCVY);
        } else {
            hOK23P5(jqavh);
        }
    }

    public final /* synthetic */ void fIz14cTt(JQAVH jqavh, RegisterUpiLitePollingModel registerUpiLitePollingModel) {
        if (gA0EO() > 0) {
            aNB31q(jqavh, registerUpiLitePollingModel.getSeqNo());
        } else {
            mK94T(jqavh);
        }
    }

    public Handler fk0tr() {
        return new Handler(Looper.getMainLooper());
    }

    public final int gA0EO() {
        int i10 = this.eLbhX59K;
        this.eLbhX59K = i10 - 1;
        return i10;
    }

    public void hOK23P5(JQAVH jqavh) {
        net.one97.paytm.pluginupi.MY3jR.eszJ2B0a.eLbhX59K().sMxPLer(this.zDWsfFRp, "Token Failed", "", "CL_Register");
        N1vNRFSd n1vNRFSd = new N1vNRFSd();
        n1vNRFSd.setAlertMessage(nyeBEo().getString(GU39Hcg.upi_some_went_wrong));
        n1vNRFSd.setUrl(ceTXybVl());
        n1vNRFSd.setmErrorCode("106");
        jqavh.onError(n1vNRFSd);
    }

    @Override // p630uk.MY3jR
    public String ivfTYNl() {
        return null;
    }

    public String jdF33N() {
        return UpiGTMLoader.pv6OM().kD6QDVn();
    }

    public final void m7KrVcu(JQAVH jqavh, String str) {
        N1vNRFSd n1vNRFSd = new N1vNRFSd();
        n1vNRFSd.setAlertMessage(nyeBEo().getString(GU39Hcg.upi_some_went_wrong));
        n1vNRFSd.setUrl(str);
        jqavh.onError(n1vNRFSd);
    }

    public void mK94T(JQAVH jqavh) {
        N1vNRFSd n1vNRFSd = new N1vNRFSd();
        n1vNRFSd.setAlertMessage(nyeBEo().getString(GU39Hcg.upi_some_went_wrong));
        n1vNRFSd.setUrl(jdF33N());
        jqavh.onError(n1vNRFSd);
    }

    public void myMyVU(final RegisterUpiLitePollingModel registerUpiLitePollingModel, final JQAVH jqavh) {
        try {
            O0DWnU.eszJ2B0a("Create", new Gson().toJson(registerUpiLitePollingModel));
            if (registerUpiLitePollingModel != null && "PENDING".equalsIgnoreCase(registerUpiLitePollingModel.getStatus()) && "106".equalsIgnoreCase(registerUpiLitePollingModel.getResponseCode())) {
                if (registerUpiLitePollingModel.getRegisterLiteDetails() == null) {
                    mK94T(jqavh);
                    return;
                }
                this.aXYSYCVY = registerUpiLitePollingModel.getRegisterLiteDetails().getPollingTimeSec() * 1000;
                this.eLbhX59K = registerUpiLitePollingModel.getRegisterLiteDetails().getMaxRetriesInt();
                z3luKc().postDelayed(new Runnable() { // from class: wk.RFQ3AA8
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.njNibPNp.fIz14cTt(jqavh, registerUpiLitePollingModel);
                    }
                }, registerUpiLitePollingModel.getRegisterLiteDetails().getInitialDelaySec() * 1000);
                return;
            }
            if (registerUpiLitePollingModel != null && "FAILURE".equalsIgnoreCase(registerUpiLitePollingModel.getStatus()) && "1001".equalsIgnoreCase(registerUpiLitePollingModel.getResponseCode())) {
                rrOpSI(jqavh, registerUpiLitePollingModel.getResponseCode(), registerUpiLitePollingModel.getResponseMessage(), jdF33N());
                return;
            }
            if (registerUpiLitePollingModel == null || !"FAILURE".equalsIgnoreCase(registerUpiLitePollingModel.getStatus()) || !"1006".equalsIgnoreCase(registerUpiLitePollingModel.getResponseCode())) {
                rrOpSI(jqavh, registerUpiLitePollingModel.getResponseCode(), registerUpiLitePollingModel.getResponseMessage(), jdF33N());
            } else {
                ZTkvew3.rrOpSI();
                rrOpSI(jqavh, registerUpiLitePollingModel.getResponseCode(), registerUpiLitePollingModel.getResponseMessage(), jdF33N());
            }
        } catch (Exception e10) {
            ZKBAd.ivfTYNl(e10);
            rrOpSI(jqavh, this.zDWsfFRp.getString(GU39Hcg.upi_some_went_wrong), "", jdF33N());
        }
    }

    public Context nyeBEo() {
        return this.zDWsfFRp;
    }

    @Override // p630uk.MY3jR
    public void oZ7qYn(String str, String str2, String str3, final JQAVH jqavh, String str4) {
        if (!Gyx10a.sVizei(this.zDWsfFRp)) {
            gOqrBax(jqavh);
            return;
        }
        String strJdF33N = jdF33N();
        String strFIz14cTt = ZTkvew3.fIz14cTt();
        HicDZW.eszJ2B0a.dUI84(this.zDWsfFRp, new U080F(CJRCommonNetworkCall.MethodType.POST, net.one97.paytm.pluginupi.common.utils.VVpVRy.aXYSYCVY(this.zDWsfFRp, strJdF33N) + "&requestId=" + strFIz14cTt, new RegisterUpiLitePollingModel("", "", "", "", null), null, (HashMap) LNd998w.oZ7qYn(this.zDWsfFRp), LNd998w.Gyx10a.eLbhX59K(this.zDWsfFRp, str, str3, str2, strFIz14cTt), new Response.Listener() { // from class: wk.Bv3FS
            @Override // com.android.volley.Response.Listener
            public final void onResponse(Object obj) {
                this.njNibPNp.sVizei(jqavh, (IJRPaytmDataModel) obj);
            }
        }, new Response.ErrorListener() { // from class: wk.AAnYcst
            @Override // com.android.volley.Response.ErrorListener
            public final void onErrorResponse(VolleyError volleyError) {
                VVpVRy.n84TFkA9(jqavh, volleyError);
            }
        }, str4), CJRCommonNetworkCall.VerticalId.TPAP_MONEYTRANSFER, CJRCommonNetworkCall.UserFacing.USER_FACING, -1, -1, true);
    }

    @Override // p630uk.MY3jR
    public boolean osx7Pl0E() {
        return false;
    }

    @Override // p630uk.MY3jR
    public void qLLw0g(final Gj.MY3jR mY3jR) {
        if (!Gyx10a.sVizei(this.zDWsfFRp)) {
            NetworkCustomError networkCustomError = new NetworkCustomError();
            networkCustomError.setErrorType(NetworkCustomError.ErrorType.NetworkError);
            mY3jR.eszJ2B0a(networkCustomError);
        } else {
            HicDZW.eszJ2B0a.dUI84(this.zDWsfFRp, new U080F(CJRCommonNetworkCall.MethodType.POST, LNd998w.AAnYcst.aXYSYCVY(), new CJRHomePageV2(), (HashMap) LNd998w.AAnYcst.eszJ2B0a(), null, null, new Response.Listener() { // from class: wk.JQAVH
                @Override // com.android.volley.Response.Listener
                public final void onResponse(Object obj) {
                    VVpVRy.uYRSwDm(mY3jR, (IJRPaytmDataModel) obj);
                }
            }, new Response.ErrorListener() { // from class: wk.Lx1jI
                @Override // com.android.volley.Response.ErrorListener
                public final void onErrorResponse(VolleyError volleyError) {
                    VVpVRy.jAM6dcNA(mY3jR, volleyError);
                }
            }, ""), CJRCommonNetworkCall.VerticalId.TPAP_MONEYTRANSFER, CJRCommonNetworkCall.UserFacing.USER_FACING, -1, -1, false);
        }
    }

    @Override // p630uk.MY3jR
    public boolean rjljd6i() {
        return false;
    }

    public final void rrOpSI(JQAVH jqavh, String str, String str2, String str3) {
        N1vNRFSd n1vNRFSd = new N1vNRFSd();
        n1vNRFSd.setUrl(str3);
        if (str == null) {
            str = "";
        }
        n1vNRFSd.setAlertMessage(str);
        if (str2 == null) {
            str2 = "";
        }
        n1vNRFSd.setmErrorCode(str2);
        jqavh.onError(n1vNRFSd);
    }

    public final /* synthetic */ void sVizei(JQAVH jqavh, IJRPaytmDataModel iJRPaytmDataModel) {
        if (iJRPaytmDataModel instanceof RegisterUpiLitePollingModel) {
            myMyVU((RegisterUpiLitePollingModel) iJRPaytmDataModel, jqavh);
        } else {
            hOK23P5(jqavh);
        }
    }

    public final /* synthetic */ void sgXstV(JQAVH jqavh, String str, IJRPaytmDataModel iJRPaytmDataModel) {
        if (!(iJRPaytmDataModel instanceof RegisterUpiLiteModel)) {
            m7KrVcu(jqavh, jdF33N());
        } else {
            O0DWnU.eszJ2B0a("Create", new Gson().toJson(iJRPaytmDataModel));
            d3penA((RegisterUpiLiteModel) iJRPaytmDataModel, jqavh, str);
        }
    }

    public String wtGiK9b() {
        return UpiGTMLoader.pv6OM().hLnhOuCL();
    }

    public final /* synthetic */ void ydGaB1bU(JQAVH jqavh, VolleyError volleyError) {
        NetworkResponse networkResponse;
        N1vNRFSd n1vNRFSd = new N1vNRFSd();
        n1vNRFSd.setUrl(wtGiK9b());
        if (volleyError != null && (networkResponse = volleyError.networkResponse) != null && Lx1jI.uYRSwDm(String.valueOf(networkResponse.statusCode))) {
            n1vNRFSd.setmErrorCode("401");
        }
        jqavh.onError(n1vNRFSd);
    }

    public final void yiLiUsMh(JQAVH jqavh, String str, String str2) {
        AAnYcst aAnYcstELbhX59K = net.one97.paytm.pluginupi.MY3jR.eszJ2B0a.eLbhX59K();
        Context context = this.zDWsfFRp;
        StringBuilder sb2 = new StringBuilder();
        sb2.append("Token Failed ");
        sb2.append(TextUtils.isEmpty(str2) ? str : str2);
        aAnYcstELbhX59K.sMxPLer(context, sb2.toString(), "", "CL_Register");
        N1vNRFSd n1vNRFSd = new N1vNRFSd();
        n1vNRFSd.setUrl(ceTXybVl());
        if (str == null) {
            str = nyeBEo().getString(GU39Hcg.upi_some_went_wrong);
        }
        n1vNRFSd.setAlertMessage(str);
        if (str2 == null) {
            str2 = "";
        }
        n1vNRFSd.setmErrorCode(str2);
        jqavh.onError(n1vNRFSd);
    }

    public Handler z3luKc() {
        return new Handler(Looper.getMainLooper());
    }

    @Override // p630uk.MY3jR
    public boolean zPJpxWz() {
        return false;
    }

    public final void gOqrBax(JQAVH jqavh) {
        net.one97.paytm.pluginupi.MY3jR.eszJ2B0a.eLbhX59K().sMxPLer(this.zDWsfFRp, "Token Failed Network", cGjUweLtXwkulA.IicbiazSSAWw, "CL_Register");
        yiLiUsMh(jqavh, nyeBEo().getString(GU39Hcg.network_error_message), p497q7.SFMiYa.NETWORK_ERROR_CODE);
    }

    @Override // p630uk.MY3jR
    public void dUI84() {
    }

    @Override // p630uk.MY3jR
    public void eLbhX59K(boolean z10) {
    }

    @Override // p630uk.MY3jR
    public void zDWsfFRp(boolean z10) {
    }
}
