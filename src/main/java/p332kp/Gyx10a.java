package p332kp;

import Vn.GlDZha1l;
import Vn.ZbNvtLI;
import android.content.Context;
import android.os.Handler;
import android.text.TextUtils;
import androidx.compose.foundation.lazy.mVyI.YXAkFhvmrjl;
import com.android.volley.Header;
import com.android.volley.NetworkResponse;
import com.android.volley.Response;
import com.android.volley.VolleyError;
import com.google.gson.Gson;
import com.google.gson.JsonSyntaxException;
import com.paytm.network.CJRCommonNetworkCall;
import com.paytm.network.model.IJRPaytmDataModel;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import net.one97.paytm.cllibsdk.hawkeye.CLlibHawkeyeEventBuilder;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.paytm.pluginupi.common.gtm.UpiGTMLoader;
import net.one97.paytm.pluginupi.common.model.AAnYcst;
import net.one97.paytm.pluginupi.common.model.SFMiYa;
import net.one97.paytm.pluginupi.common.model.U080F;
import net.one97.paytm.pluginupi.common.model.transaction.CWlPQz9u;
import net.one97.paytm.pluginupi.common.model.transaction.PendingRequestsModelPlugin;
import net.one97.paytm.pluginupi.common.network.HicDZW;
import net.one97.paytm.pluginupi.common.network.LNd998w;
import net.one97.paytm.pluginupi.common.network.Lx1jI;
import net.one97.paytm.pluginupi.common.network.N1vNRFSd;
import net.one97.paytm.pluginupi.common.network.RFQ3AA8;
import net.one97.paytm.pluginupi.common.utils.ECK8f;
import net.one97.paytm.pluginupi.common.utils.O0DWnU;
import net.one97.paytm.pluginupi.common.utils.VVpVRy;
import net.one97.paytm.pluginupi.common.utils.ZKBAd;
import net.one97.paytm.pluginupi.common.utils.ZTkvew3;
import net.one97.paytm.pluginupi.lite.XbU7b;
import org.json.JSONObject;
import p363lp.GU39Hcg;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes4.dex */
public class Gyx10a implements p270ip.MY3jR {
    public static String uTIfLNK0 = "UPI_POLLING_ERROR";
    public static int uYRSwDm = 5;
    public static Gyx10a yxejkub;
    public Context aXYSYCVY;
    public AAnYcst oZ7qYn;
    public Runnable rjljd6i;
    public String[] zDWsfFRp;
    public final String eszJ2B0a = UpiGTMLoader.pv6OM().eeGvX4e();
    public int eLbhX59K = 0;
    public Handler ivfTYNl = null;
    public Handler osx7Pl0E = null;
    public Handler dUI84 = null;
    public boolean zPJpxWz = false;
    public String qLLw0g = null;
    public Handler q1ORKN = null;

    /* JADX INFO: compiled from: Obfuscated */
    public class MY3jR implements p270ip.MY3jR.InterfaceC1457MY3jR {
        public final /* synthetic */ ip.MY3jR.AAnYcst eszJ2B0a;

        public MY3jR(ip.MY3jR.AAnYcst aAnYcst) {
            this.eszJ2B0a = aAnYcst;
        }

        @Override // p270ip.MY3jR.InterfaceC1457MY3jR
        public void eszJ2B0a(SFMiYa sFMiYa) {
            this.eszJ2B0a.eszJ2B0a(sFMiYa);
        }

        @Override // p270ip.MY3jR.InterfaceC1457MY3jR
        public void onError(N1vNRFSd n1vNRFSd) {
            this.eszJ2B0a.onError(n1vNRFSd);
        }
    }

    public Gyx10a(Context context) {
        this.aXYSYCVY = context;
    }

    public static synchronized Gyx10a mK94T(Context context) {
        try {
            if (yxejkub == null) {
                yxejkub = new Gyx10a(context);
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return yxejkub;
    }

    public static /* synthetic */ void yxejkub(p270ip.MY3jR.InterfaceC1457MY3jR interfaceC1457MY3jR) {
        N1vNRFSd n1vNRFSd = new N1vNRFSd();
        n1vNRFSd.setmErrorCode(uTIfLNK0);
        interfaceC1457MY3jR.onError(n1vNRFSd);
    }

    public final void aNB31q(String str, String str2, String str3) {
        try {
            StringBuilder sb2 = new StringBuilder();
            sb2.append("cooldown_outcome: ");
            if (str == null) {
                str = SDKConstants.UNKNOWN;
            }
            sb2.append(str);
            sb2.append(" -> ");
            if (str2 == null) {
                str2 = SDKConstants.UNKNOWN;
            }
            sb2.append(str2);
            String string = sb2.toString();
            if (str3 != null && !str3.isEmpty()) {
                string = string + " (" + str3 + ")";
            }
            String str4 = string + ", timestamp: " + System.currentTimeMillis();
            ydGaB1bU("logCooldownOutcome()", str4);
            new CLlibHawkeyeEventBuilder().setCustomMessage(str4).setScreenName(GlDZha1l.eszJ2B0a.akPTh9t()).setFlow(ZbNvtLI.eszJ2B0a.buZWv2l()).setVerticalId(CJRCommonNetworkCall.VerticalId.TPAP_MONEYTRANSFER.value).pushHawkEyeEvent(this.aXYSYCVY);
        } catch (Exception e10) {
            ZKBAd.zDWsfFRp(e10);
        } finally {
            this.zPJpxWz = false;
            this.qLLw0g = null;
        }
    }

    @Override // p270ip.MY3jR
    public void aXYSYCVY(int i10) {
        String strF65E22u;
        this.eLbhX59K = 0;
        sVizei();
        if (ECK8f.eszJ2B0a.zDWsfFRp(this.aXYSYCVY, "polling_strategy_v2")) {
            strF65E22u = UpiGTMLoader.pv6OM().ovlLw();
            if (TextUtils.isEmpty(strF65E22u)) {
                O0DWnU.eszJ2B0a("PassbookRemoteSource", "Experimental polling enabled but GTM key 'upi_transaction_status_polling_limit_exp' returned empty. Falling back to standard polling.");
                strF65E22u = UpiGTMLoader.pv6OM().f65E22u();
            } else {
                O0DWnU.eszJ2B0a("PassbookRemoteSource", "Using experimental polling pattern: " + strF65E22u);
            }
        } else {
            strF65E22u = UpiGTMLoader.pv6OM().f65E22u();
            O0DWnU.eszJ2B0a("PassbookRemoteSource", "Using standard polling pattern: " + strF65E22u);
        }
        if (TextUtils.isEmpty(strF65E22u)) {
            return;
        }
        String[] strArrSplit = strF65E22u.split(",");
        this.zDWsfFRp = strArrSplit;
        uYRSwDm = strArrSplit.length;
    }

    public final /* synthetic */ void ceTXybVl(p270ip.MY3jR.InterfaceC1457MY3jR interfaceC1457MY3jR, String str, String str2, String str3, Boolean bool, boolean z10, boolean z11, boolean z12, boolean z13, boolean z14) {
        zDWsfFRp(interfaceC1457MY3jR, str, str2, str3, bool, z10, z11, z12, 0, z13, z14);
    }

    @Override // p270ip.MY3jR
    public void eLbhX59K(final RFQ3AA8 rfq3aa8, String str, String str2, String str3) {
        if (net.one97.paytm.pluginupi.common.utils.Gyx10a.sVizei(this.aXYSYCVY)) {
            String strHdY4U1I = UpiGTMLoader.pv6OM().hdY4U1I();
            Map mapOZ7qYn = LNd998w.oZ7qYn(this.aXYSYCVY);
            mapOZ7qYn.put("cust-id", str);
            HicDZW.eszJ2B0a.dUI84(this.aXYSYCVY, new U080F(CJRCommonNetworkCall.MethodType.POST, strHdY4U1I, new p780zo.MY3jR(), (HashMap) LNd998w.N1vNRFSd.aXYSYCVY(this.aXYSYCVY), (HashMap) mapOZ7qYn, null, new Response.Listener() { // from class: kp.Lx1jI
                @Override // com.android.volley.Response.Listener
                public final void onResponse(Object obj) {
                    rfq3aa8.eszJ2B0a((IJRPaytmDataModel) obj);
                }
            }, new Response.ErrorListener() { // from class: kp.Bv3FS
                @Override // com.android.volley.Response.ErrorListener
                public final void onErrorResponse(VolleyError volleyError) {
                    rfq3aa8.onError((N1vNRFSd) volleyError);
                }
            }, null), CJRCommonNetworkCall.VerticalId.TPAP_UPI, CJRCommonNetworkCall.UserFacing.USER_FACING, -1, -1, true);
        }
    }

    public final p270ip.MY3jR.InterfaceC1457MY3jR eTQUrp(ip.MY3jR.AAnYcst aAnYcst) {
        return new MY3jR(aAnYcst);
    }

    public final /* synthetic */ void egsKh(U080F u080f) {
        HicDZW.eszJ2B0a.dUI84(this.aXYSYCVY, u080f, CJRCommonNetworkCall.VerticalId.TPAP_UPI, CJRCommonNetworkCall.UserFacing.USER_FACING, -1, -1, true);
        this.eLbhX59K++;
    }

    @Override // p270ip.MY3jR
    public void eszJ2B0a(String str) {
        sVizei();
        Lx1jI.eszJ2B0a.eLbhX59K(this.aXYSYCVY, str);
    }

    public final /* synthetic */ void f4bPf(p270ip.MY3jR.InterfaceC1457MY3jR interfaceC1457MY3jR, ip.MY3jR.AAnYcst aAnYcst, p332kp.MY3jR mY3jR, CJRCommonNetworkCall.VerticalId verticalId, IJRPaytmDataModel iJRPaytmDataModel) {
        ip.MY3jR.AAnYcst aAnYcst2;
        JsonSyntaxException jsonSyntaxException;
        String strOyaOvpOs;
        ydGaB1bU("performTxnCheckStatusApiCall()", "Response " + iJRPaytmDataModel);
        try {
            CWlPQz9u.MY3jR mY3jR2 = (CWlPQz9u.MY3jR) iJRPaytmDataModel;
            if (mY3jR2 != null) {
                try {
                    if (mY3jR2.getArpc() != null && (strOyaOvpOs = VVpVRy.oyaOvpOs(this.aXYSYCVY)) != null) {
                        Boolean boolJdF33N = VVpVRy.jdF33N(this.aXYSYCVY);
                        net.one97.paytm.pluginupi.MY3jR.eszJ2B0a.ivfTYNl().oZ7qYn(this.aXYSYCVY, strOyaOvpOs, mY3jR2.getArpc());
                        if (boolJdF33N.booleanValue()) {
                            VVpVRy.fIz14cTt(this.aXYSYCVY, Boolean.TRUE);
                        }
                    }
                } catch (JsonSyntaxException e10) {
                    jsonSyntaxException = e10;
                    aAnYcst2 = aAnYcst;
                }
            }
            AAnYcst aAnYcst3 = new AAnYcst();
            CWlPQz9u cWlPQz9u = new CWlPQz9u();
            cWlPQz9u.setmDetails(mY3jR2);
            aAnYcst3.setMobileAppData(cWlPQz9u);
            if (mY3jR2 == null) {
                wtGiK9b(interfaceC1457MY3jR, null);
                return;
            }
            aAnYcst3.setMid(mY3jR2.getMid());
            aAnYcst3.setOrderId(mY3jR2.getOrderId());
            aAnYcst3.setBankRRN(mY3jR2.getRrn());
            aAnYcst3.setMessage(mY3jR2.getMessage());
            aAnYcst3.setSeqNo(mY3jR2.getRequestId());
            aAnYcst3.setResponse(mY3jR2.getRc());
            aAnYcst3.setRetryableTxn(mY3jR2.getRetryableTxn());
            try {
                if (mY3jR2.getStatus() == null) {
                    wtGiK9b(interfaceC1457MY3jR, null);
                    return;
                }
                if (mY3jR2.getStatus().equalsIgnoreCase(net.one97.paytm.upi.transaction.common.models.VVpVRy.PENDING.getValue())) {
                    mY3jR2.setHeader(this.aXYSYCVY.getString(GU39Hcg.mt_post_txn_primary_status_pending));
                    this.oZ7qYn = aAnYcst3;
                    aAnYcst.aXYSYCVY(aAnYcst3);
                    jdF33N(mY3jR, aAnYcst3, null, verticalId, aAnYcst);
                    return;
                }
                aAnYcst2 = aAnYcst;
                fIz14cTt(interfaceC1457MY3jR);
                if (mY3jR2.getStatus().equalsIgnoreCase(net.one97.paytm.upi.transaction.common.models.VVpVRy.FAILURE.getValue())) {
                    try {
                        if (mY3jR2.getHeader() != null) {
                            mY3jR2.setHeader(mY3jR2.getHeader().toUpperCase(Locale.getDefault()));
                        }
                    } catch (Exception e11) {
                        O0DWnU.eszJ2B0a("UpiPassbook", "setHeader exception: " + e11.getMessage());
                    }
                    aAnYcst3.setSuccess(false);
                } else {
                    aAnYcst3.setSuccess(true);
                }
                aAnYcst2.eszJ2B0a(aAnYcst3);
                return;
            } catch (JsonSyntaxException e12) {
                e = e12;
            }
        } catch (JsonSyntaxException e13) {
            e = e13;
            aAnYcst2 = aAnYcst;
        }
        jsonSyntaxException = e;
        fIz14cTt(interfaceC1457MY3jR);
        ZKBAd.zDWsfFRp(jsonSyntaxException);
        N1vNRFSd n1vNRFSd = new N1vNRFSd();
        n1vNRFSd.setUrl(LNd998w.AXWzg4r.osx7Pl0E(false, false));
        aAnYcst2.onError(n1vNRFSd);
    }

    public final void fIz14cTt(p270ip.MY3jR.InterfaceC1457MY3jR interfaceC1457MY3jR) {
        sVizei();
    }

    public final /* synthetic */ void fk0tr(final p270ip.MY3jR.InterfaceC1457MY3jR interfaceC1457MY3jR, final String str, final String str2, final String str3, final Boolean bool, final boolean z10, final boolean z11, final boolean z12, final boolean z13, final boolean z14, IJRPaytmDataModel iJRPaytmDataModel) {
        String strOyaOvpOs;
        p270ip.MY3jR.InterfaceC1457MY3jR interfaceC1457MY3jR2 = interfaceC1457MY3jR;
        ydGaB1bU("getUpiTransactionStatus()", "Response " + iJRPaytmDataModel);
        try {
            CWlPQz9u.MY3jR mY3jR = (CWlPQz9u.MY3jR) iJRPaytmDataModel;
            if (mY3jR != null && mY3jR.getArpc() != null && (strOyaOvpOs = VVpVRy.oyaOvpOs(this.aXYSYCVY)) != null) {
                Boolean boolJdF33N = VVpVRy.jdF33N(this.aXYSYCVY);
                net.one97.paytm.pluginupi.MY3jR.eszJ2B0a.ivfTYNl().oZ7qYn(this.aXYSYCVY, strOyaOvpOs, mY3jR.getArpc());
                if (boolJdF33N.booleanValue()) {
                    VVpVRy.fIz14cTt(this.aXYSYCVY, Boolean.TRUE);
                }
            }
            AAnYcst aAnYcst = new AAnYcst();
            CWlPQz9u cWlPQz9u = new CWlPQz9u();
            cWlPQz9u.setmDetails(mY3jR);
            aAnYcst.setMobileAppData(cWlPQz9u);
            if (mY3jR == null) {
                wtGiK9b(interfaceC1457MY3jR2, null);
                return;
            }
            aAnYcst.setMid(mY3jR.getMid());
            aAnYcst.setOrderId(mY3jR.getOrderId());
            aAnYcst.setBankRRN(mY3jR.getRrn());
            aAnYcst.setMessage(mY3jR.getMessage());
            aAnYcst.setSeqNo(mY3jR.getRequestId());
            aAnYcst.setResponse(mY3jR.getRc());
            aAnYcst.setRetryableTxn(mY3jR.getRetryableTxn());
            if (mY3jR.getStatus() == null) {
                wtGiK9b(interfaceC1457MY3jR2, null);
                return;
            }
            String status = mY3jR.getStatus();
            String rc2 = mY3jR.getRc();
            try {
                if (status.equalsIgnoreCase(net.one97.paytm.upi.transaction.common.models.VVpVRy.PENDING.getValue())) {
                    String str4 = this.qLLw0g;
                    if (str4 != null) {
                        aNB31q(str4, status, rc2);
                    }
                    mY3jR.setHeader(this.aXYSYCVY.getString(GU39Hcg.mt_post_txn_primary_status_pending));
                    this.oZ7qYn = aAnYcst;
                    rrOpSI(interfaceC1457MY3jR2, str, str2, str3, bool, aAnYcst, null, z10, z11, z12, z13, z14);
                    return;
                }
                if (!status.equalsIgnoreCase(net.one97.paytm.upi.transaction.common.models.VVpVRy.FAILURE.getValue())) {
                    String str5 = this.qLLw0g;
                    if (str5 != null) {
                        aNB31q(str5, status, rc2);
                    }
                    fIz14cTt(interfaceC1457MY3jR);
                    aAnYcst.setSuccess(true);
                    interfaceC1457MY3jR.eszJ2B0a(aAnYcst);
                    return;
                }
                XbU7b.dUI84(this.aXYSYCVY, bool.booleanValue() || z14, mY3jR.getStatus(), mY3jR.getRc(), null);
                if (m7KrVcu(rc2)) {
                    int iD3penA = UpiGTMLoader.pv6OM().d3penA();
                    long j10 = ((long) iD3penA) * 1000;
                    this.zPJpxWz = true;
                    this.qLLw0g = rc2;
                    ydGaB1bU("getUpiTransactionStatus()", "CAPP-6192: Applying cool-down delay of " + iD3penA + "s for error code: " + rc2);
                    if (this.q1ORKN == null) {
                        this.q1ORKN = new Handler();
                    }
                    this.q1ORKN.postDelayed(new Runnable() { // from class: kp.W7Cnq5
                        @Override // java.lang.Runnable
                        public final void run() {
                            this.njNibPNp.ceTXybVl(interfaceC1457MY3jR, str, str2, str3, bool, z10, z11, z12, z13, z14);
                        }
                    }, j10);
                    return;
                }
                interfaceC1457MY3jR2 = interfaceC1457MY3jR;
                String str6 = this.qLLw0g;
                if (str6 != null) {
                    aNB31q(str6, status, rc2);
                }
                fIz14cTt(interfaceC1457MY3jR);
                try {
                    if (mY3jR.getHeader() != null) {
                        mY3jR.setHeader(mY3jR.getHeader().toUpperCase(Locale.getDefault()));
                    }
                } catch (Exception e10) {
                    O0DWnU.eszJ2B0a("UpiPassbook", "setHeader exception: " + e10.getMessage());
                }
                aAnYcst.setSuccess(false);
                interfaceC1457MY3jR2.eszJ2B0a(aAnYcst);
            } catch (JsonSyntaxException e11) {
                e = e11;
                interfaceC1457MY3jR2 = interfaceC1457MY3jR;
                fIz14cTt(interfaceC1457MY3jR);
                ZKBAd.zDWsfFRp(e);
                N1vNRFSd n1vNRFSd = new N1vNRFSd();
                n1vNRFSd.setUrl(LNd998w.AXWzg4r.osx7Pl0E(false, false));
                interfaceC1457MY3jR2.onError(n1vNRFSd);
            }
        } catch (JsonSyntaxException e12) {
            e = e12;
            fIz14cTt(interfaceC1457MY3jR);
            ZKBAd.zDWsfFRp(e);
            N1vNRFSd n1vNRFSd2 = new N1vNRFSd();
            n1vNRFSd2.setUrl(LNd998w.AXWzg4r.osx7Pl0E(false, false));
            interfaceC1457MY3jR2.onError(n1vNRFSd2);
        }
    }

    public final /* synthetic */ void gA0EO(p270ip.MY3jR.InterfaceC1457MY3jR interfaceC1457MY3jR, IJRPaytmDataModel iJRPaytmDataModel) {
        AAnYcst aAnYcst = (AAnYcst) iJRPaytmDataModel;
        String response = aAnYcst.getResponse();
        String message = aAnYcst.getMessage();
        if (!aAnYcst.isSuccess()) {
            N1vNRFSd n1vNRFSd = new N1vNRFSd();
            n1vNRFSd.setUrl(LNd998w.VI3TfJlk.eLbhX59K(this.aXYSYCVY));
            n1vNRFSd.setAlertMessage(message);
            n1vNRFSd.setmAlertTitle(response);
            interfaceC1457MY3jR.onError(n1vNRFSd);
            return;
        }
        if (!"0".equalsIgnoreCase(aAnYcst.getResponse())) {
            N1vNRFSd n1vNRFSd2 = new N1vNRFSd();
            n1vNRFSd2.setUrl(LNd998w.VI3TfJlk.eLbhX59K(this.aXYSYCVY));
            n1vNRFSd2.setAlertMessage(message);
            n1vNRFSd2.setmAlertTitle(response);
            interfaceC1457MY3jR.onError(n1vNRFSd2);
            return;
        }
        Gson gson = new Gson();
        PendingRequestsModelPlugin pendingRequestsModelPlugin = (PendingRequestsModelPlugin) gson.fromJson(gson.toJson(aAnYcst.getMobileAppData()), PendingRequestsModelPlugin.class);
        if (pendingRequestsModelPlugin == null) {
            N1vNRFSd n1vNRFSd3 = new N1vNRFSd();
            n1vNRFSd3.setUrl(LNd998w.VI3TfJlk.eLbhX59K(this.aXYSYCVY));
            n1vNRFSd3.setAlertMessage(message);
            n1vNRFSd3.setmAlertTitle(response);
            interfaceC1457MY3jR.onError(n1vNRFSd3);
            return;
        }
        if (pendingRequestsModelPlugin.getDetails() != null) {
            interfaceC1457MY3jR.eszJ2B0a(pendingRequestsModelPlugin.getDetails());
            return;
        }
        N1vNRFSd n1vNRFSd4 = new N1vNRFSd();
        n1vNRFSd4.setUrl(LNd998w.VI3TfJlk.eLbhX59K(this.aXYSYCVY));
        n1vNRFSd4.setAlertMessage(message);
        n1vNRFSd4.setmAlertTitle(response);
        interfaceC1457MY3jR.onError(n1vNRFSd4);
    }

    @Override // p270ip.MY3jR
    public void ivfTYNl() {
        this.oZ7qYn = null;
    }

    public final void jdF33N(final p332kp.MY3jR mY3jR, AAnYcst aAnYcst, N1vNRFSd n1vNRFSd, final CJRCommonNetworkCall.VerticalId verticalId, final ip.MY3jR.AAnYcst aAnYcst2) {
        ydGaB1bU("handleCheckStatusPolling()", "current polling index -> " + this.eLbhX59K + "| total polling count" + uYRSwDm);
        p270ip.MY3jR.InterfaceC1457MY3jR interfaceC1457MY3jRETQUrp = eTQUrp(aAnYcst2);
        if (this.eLbhX59K > uYRSwDm) {
            if (aAnYcst == null) {
                wtGiK9b(interfaceC1457MY3jRETQUrp, n1vNRFSd);
                return;
            } else {
                aAnYcst2.eszJ2B0a(aAnYcst);
                fIz14cTt(interfaceC1457MY3jRETQUrp);
                return;
            }
        }
        if (this.dUI84 == null) {
            this.dUI84 = new Handler();
        }
        int i10 = this.eLbhX59K;
        if (i10 == 0) {
            this.eLbhX59K = i10 + 1;
        }
        this.dUI84.postDelayed(new Runnable() { // from class: kp.U080F
            @Override // java.lang.Runnable
            public final void run() {
                this.njNibPNp.d3penA(mY3jR, verticalId, aAnYcst2);
            }
        }, ((long) Integer.parseInt(this.zDWsfFRp[this.eLbhX59K - 1])) * 1000);
    }

    public final boolean m7KrVcu(String str) {
        if (UpiGTMLoader.pv6OM().iAHTCl(str) && !this.zPJpxWz) {
            return UpiGTMLoader.pv6OM().fgJ48(this.aXYSYCVY);
        }
        return false;
    }

    public final /* synthetic */ void myMyVU(p332kp.MY3jR mY3jR, CJRCommonNetworkCall.VerticalId verticalId, ip.MY3jR.AAnYcst aAnYcst, p270ip.MY3jR.InterfaceC1457MY3jR interfaceC1457MY3jR, VolleyError volleyError) {
        N1vNRFSd n1vNRFSd = (N1vNRFSd) volleyError;
        NetworkResponse networkResponse = n1vNRFSd.networkResponse;
        if (networkResponse == null || networkResponse.statusCode != -1) {
            wtGiK9b(interfaceC1457MY3jR, n1vNRFSd);
        } else {
            jdF33N(mY3jR, this.oZ7qYn, n1vNRFSd, verticalId, aAnYcst);
        }
    }

    public void nyeBEo(final p270ip.MY3jR.InterfaceC1457MY3jR interfaceC1457MY3jR, String str, int i10, String str2) {
        if (net.one97.paytm.pluginupi.common.utils.Gyx10a.sVizei(this.aXYSYCVY)) {
            HicDZW.eszJ2B0a.dUI84(this.aXYSYCVY, new U080F(CJRCommonNetworkCall.MethodType.POST, LNd998w.VI3TfJlk.eLbhX59K(this.aXYSYCVY), new AAnYcst(), null, (HashMap) LNd998w.ivfTYNl(this.aXYSYCVY), Lx1jI.eszJ2B0a.zPJpxWz(LNd998w.VI3TfJlk.eszJ2B0a(this.aXYSYCVY, i10)), new Response.Listener() { // from class: kp.AAnYcst
                @Override // com.android.volley.Response.Listener
                public final void onResponse(Object obj) {
                    this.njNibPNp.gA0EO(interfaceC1457MY3jR, (IJRPaytmDataModel) obj);
                }
            }, new Response.ErrorListener() { // from class: kp.GU39Hcg
                @Override // com.android.volley.Response.ErrorListener
                public final void onErrorResponse(VolleyError volleyError) {
                    interfaceC1457MY3jR.onError(new N1vNRFSd(volleyError));
                }
            }, str), CJRCommonNetworkCall.VerticalId.TPAP_UPI, CJRCommonNetworkCall.UserFacing.USER_FACING, -1, -1, true);
        } else {
            N1vNRFSd n1vNRFSd = new N1vNRFSd();
            n1vNRFSd.setmErrorCode(p497q7.SFMiYa.NETWORK_ERROR_CODE);
            interfaceC1457MY3jR.onError(n1vNRFSd);
        }
    }

    @Override // p270ip.MY3jR
    public AAnYcst oZ7qYn() {
        return this.oZ7qYn;
    }

    @Override // p270ip.MY3jR
    public void osx7Pl0E(String str) {
        this.eLbhX59K = 0;
        sVizei();
        if (TextUtils.isEmpty(str)) {
            return;
        }
        String[] strArrSplit = str.split(",");
        this.zDWsfFRp = strArrSplit;
        uYRSwDm = strArrSplit.length;
    }

    @Override // p270ip.MY3jR
    public void rjljd6i(final p270ip.MY3jR.InterfaceC1457MY3jR interfaceC1457MY3jR, String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, String str11, String str12, String str13) {
        if (net.one97.paytm.pluginupi.common.utils.Gyx10a.sVizei(this.aXYSYCVY)) {
            LNd998w.C1871LNd998w c1871LNd998w = LNd998w.C1871LNd998w.eszJ2B0a;
            HicDZW.eszJ2B0a.dUI84(this.aXYSYCVY, new U080F(CJRCommonNetworkCall.MethodType.POST, c1871LNd998w.eszJ2B0a(this.aXYSYCVY), new AAnYcst(), null, (HashMap) LNd998w.osx7Pl0E(this.aXYSYCVY, str13), new JSONObject(c1871LNd998w.aXYSYCVY(this.aXYSYCVY, str2, str3, str4, str5, str6, str7, str8, str9, str10, str12)).toString(), new Response.Listener() { // from class: kp.HicDZW
                @Override // com.android.volley.Response.Listener
                public final void onResponse(Object obj) {
                    interfaceC1457MY3jR.eszJ2B0a((AAnYcst) ((IJRPaytmDataModel) obj));
                }
            }, new Response.ErrorListener() { // from class: kp.JQAVH
                @Override // com.android.volley.Response.ErrorListener
                public final void onErrorResponse(VolleyError volleyError) {
                    interfaceC1457MY3jR.onError((N1vNRFSd) volleyError);
                }
            }, str), CJRCommonNetworkCall.VerticalId.TPAP_UPI, CJRCommonNetworkCall.UserFacing.USER_FACING, -1, -1, true);
        }
    }

    public final void rrOpSI(final p270ip.MY3jR.InterfaceC1457MY3jR interfaceC1457MY3jR, final String str, final String str2, final String str3, final Boolean bool, AAnYcst aAnYcst, N1vNRFSd n1vNRFSd, final boolean z10, final boolean z11, final boolean z12, final boolean z13, final boolean z14) {
        String rc2;
        String status;
        CWlPQz9u cWlPQz9u;
        O0DWnU.eszJ2B0a("IntentPolling", "" + this.eLbhX59K + " " + uYRSwDm);
        boolean z15 = true;
        if (this.eLbhX59K <= uYRSwDm) {
            if (this.dUI84 == null) {
                this.dUI84 = new Handler();
            }
            int i10 = this.eLbhX59K;
            if (i10 == 0) {
                this.eLbhX59K = i10 + 1;
            }
            if (this.rjljd6i == null) {
                this.rjljd6i = new Runnable() { // from class: kp.XbU7b
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.njNibPNp.sgXstV(interfaceC1457MY3jR, str, str2, str3, bool, z10, z11, z12, z13, z14);
                    }
                };
            }
            this.dUI84.postDelayed(this.rjljd6i, ((long) Integer.parseInt(this.zDWsfFRp[this.eLbhX59K - 1])) * 1000);
            return;
        }
        if (aAnYcst == null) {
            wtGiK9b(interfaceC1457MY3jR, n1vNRFSd);
            return;
        }
        if (!(aAnYcst.getMobileAppData() instanceof CWlPQz9u) || (cWlPQz9u = (CWlPQz9u) aAnYcst.getMobileAppData()) == null || cWlPQz9u.getDetails() == null) {
            rc2 = null;
            status = null;
        } else {
            status = cWlPQz9u.getDetails().getStatus();
            rc2 = cWlPQz9u.getDetails().getRc();
        }
        Context context = this.aXYSYCVY;
        if (!bool.booleanValue() && !z14) {
            z15 = false;
        }
        XbU7b.dUI84(context, z15, status, rc2, null);
        interfaceC1457MY3jR.eszJ2B0a(aAnYcst);
        fIz14cTt(interfaceC1457MY3jR);
    }

    public final void sVizei() {
        Handler handler = this.ivfTYNl;
        if (handler != null) {
            handler.removeCallbacksAndMessages(null);
            this.ivfTYNl = null;
        }
        Handler handler2 = this.dUI84;
        if (handler2 != null) {
            handler2.removeCallbacksAndMessages(null);
            this.dUI84 = null;
            this.rjljd6i = null;
        }
        Handler handler3 = this.osx7Pl0E;
        if (handler3 != null) {
            handler3.removeCallbacksAndMessages(null);
            this.osx7Pl0E = null;
        }
        Handler handler4 = this.q1ORKN;
        if (handler4 != null) {
            handler4.removeCallbacksAndMessages(null);
            this.q1ORKN = null;
        }
        this.zPJpxWz = false;
        this.qLLw0g = null;
    }

    public final /* synthetic */ void sgXstV(p270ip.MY3jR.InterfaceC1457MY3jR interfaceC1457MY3jR, String str, String str2, String str3, Boolean bool, boolean z10, boolean z11, boolean z12, boolean z13, boolean z14) {
        zDWsfFRp(interfaceC1457MY3jR, str, str2, str3, bool, z10, z11, z12, 0, z13, z14);
    }

    public final void wtGiK9b(p270ip.MY3jR.InterfaceC1457MY3jR interfaceC1457MY3jR, N1vNRFSd n1vNRFSd) {
        fIz14cTt(interfaceC1457MY3jR);
        AAnYcst aAnYcst = this.oZ7qYn;
        if (aAnYcst != null) {
            interfaceC1457MY3jR.eszJ2B0a(aAnYcst);
        } else {
            if (n1vNRFSd != null) {
                interfaceC1457MY3jR.onError(n1vNRFSd);
                return;
            }
            N1vNRFSd n1vNRFSd2 = new N1vNRFSd();
            n1vNRFSd2.networkResponse = new NetworkResponse(-1, (byte[]) null, true, System.currentTimeMillis(), (List<Header>) null);
            interfaceC1457MY3jR.onError(n1vNRFSd2);
        }
    }

    public final void ydGaB1bU(String str, String str2) {
        O0DWnU.eszJ2B0a("PassbookRemoteSource", str + " |  " + str2);
    }

    public final /* synthetic */ void z3luKc(p270ip.MY3jR.InterfaceC1457MY3jR interfaceC1457MY3jR, String str, String str2, String str3, Boolean bool, boolean z10, boolean z11, boolean z12, boolean z13, boolean z14, VolleyError volleyError) {
        N1vNRFSd n1vNRFSd = (N1vNRFSd) volleyError;
        NetworkResponse networkResponse = n1vNRFSd.networkResponse;
        if (networkResponse == null || networkResponse.statusCode != -1) {
            wtGiK9b(interfaceC1457MY3jR, n1vNRFSd);
        } else {
            rrOpSI(interfaceC1457MY3jR, str, str2, str3, bool, this.oZ7qYn, n1vNRFSd, z10, z11, z12, z13, z14);
        }
    }

    @Override // p270ip.MY3jR
    public void zDWsfFRp(final p270ip.MY3jR.InterfaceC1457MY3jR interfaceC1457MY3jR, final String str, final String str2, final String str3, final Boolean bool, final boolean z10, final boolean z11, final boolean z12, int i10, final boolean z13, final boolean z14) {
        final boolean z15;
        final boolean z16;
        String strOsx7Pl0E;
        CJRCommonNetworkCall.MethodType methodType;
        JSONObject jSONObject;
        String str4;
        if (!net.one97.paytm.pluginupi.common.utils.Gyx10a.sVizei(this.aXYSYCVY)) {
            ydGaB1bU("getUpiTransactionStatus()", "Network not available");
            wtGiK9b(interfaceC1457MY3jR, null);
            return;
        }
        if (this.ivfTYNl == null && !z10) {
            Handler handler = new Handler();
            this.ivfTYNl = handler;
            handler.postDelayed(new Runnable() { // from class: kp.VI3TfJlk
                @Override // java.lang.Runnable
                public final void run() {
                    Gyx10a.yxejkub(interfaceC1457MY3jR);
                }
            }, ((long) Integer.parseInt(this.eszJ2B0a)) * 1000);
        }
        CJRCommonNetworkCall.MethodType methodType2 = CJRCommonNetworkCall.MethodType.GET;
        if (bool.booleanValue()) {
            String strAXYSYCVY = LNd998w.AXWzg4r.aXYSYCVY(this.aXYSYCVY);
            CJRCommonNetworkCall.MethodType methodType3 = CJRCommonNetworkCall.MethodType.POST;
            HashMap map = new HashMap();
            map.put("mobile", ZTkvew3.fk0tr(this.aXYSYCVY, Boolean.FALSE));
            map.put("txnId", str);
            map.put("deviceId", ZTkvew3.c1pvtY(this.aXYSYCVY));
            map.put("channelCode", net.one97.paytm.pluginupi.common.utils.Gyx10a.yxejkub());
            jSONObject = new JSONObject(map);
            z15 = z12;
            z16 = z13;
            str4 = strAXYSYCVY;
            methodType = methodType3;
        } else {
            if (z11) {
                strOsx7Pl0E = LNd998w.AXWzg4r.eLbhX59K(this.aXYSYCVY);
                z15 = z12;
                z16 = z13;
            } else {
                z15 = z12;
                z16 = z13;
                strOsx7Pl0E = LNd998w.AXWzg4r.osx7Pl0E(z15, z16);
            }
            methodType = methodType2;
            jSONObject = null;
            str4 = strOsx7Pl0E;
        }
        final U080F u080f = new U080F(methodType, str4, new CWlPQz9u.MY3jR(), (HashMap) LNd998w.AXWzg4r.eszJ2B0a(this.aXYSYCVY, str), (HashMap) LNd998w.oZ7qYn(this.aXYSYCVY), jSONObject != null ? jSONObject.toString() : null, new Response.Listener() { // from class: kp.RFQ3AA8
            @Override // com.android.volley.Response.Listener
            public final void onResponse(Object obj) {
                this.njNibPNp.fk0tr(interfaceC1457MY3jR, str, str2, str3, bool, z10, z11, z15, z16, z14, (IJRPaytmDataModel) obj);
            }
        }, new Response.ErrorListener() { // from class: kp.LNd998w
            @Override // com.android.volley.Response.ErrorListener
            public final void onErrorResponse(VolleyError volleyError) {
                this.njNibPNp.z3luKc(interfaceC1457MY3jR, str, str2, str3, bool, z10, z11, z12, z13, z14, volleyError);
            }
        }, str2);
        if (i10 == 0 || this.osx7Pl0E != null) {
            HicDZW.eszJ2B0a.dUI84(this.aXYSYCVY, u080f, CJRCommonNetworkCall.VerticalId.TPAP_UPI, CJRCommonNetworkCall.UserFacing.USER_FACING, -1, -1, true);
            this.eLbhX59K++;
        } else {
            Handler handler2 = new Handler();
            this.osx7Pl0E = handler2;
            handler2.postDelayed(new Runnable() { // from class: kp.N1vNRFSd
                @Override // java.lang.Runnable
                public final void run() {
                    this.njNibPNp.egsKh(u080f);
                }
            }, i10);
        }
        ydGaB1bU("getUpiTransactionStatus()", "Incrementing mTransactionStatusPollCount : " + this.eLbhX59K);
    }

    @Override // p270ip.MY3jR
    /* JADX INFO: renamed from: zPJpxWz, reason: merged with bridge method [inline-methods] */
    public void d3penA(final p332kp.MY3jR mY3jR, final CJRCommonNetworkCall.VerticalId verticalId, final ip.MY3jR.AAnYcst aAnYcst) {
        ydGaB1bU("performTxnCheckStatusApiCall()", "started");
        final p270ip.MY3jR.InterfaceC1457MY3jR interfaceC1457MY3jRETQUrp = eTQUrp(aAnYcst);
        if (mY3jR == null) {
            ydGaB1bU("performTxnCheckStatusApiCall()", "invalid request - txnCheckStatusApiData is null ");
            N1vNRFSd n1vNRFSd = new N1vNRFSd();
            n1vNRFSd.setmErrorCode("INVALID_REQUEST");
            aAnYcst.onError(n1vNRFSd);
            return;
        }
        if (!net.one97.paytm.pluginupi.common.utils.Gyx10a.sVizei(this.aXYSYCVY)) {
            ydGaB1bU("performTxnCheckStatusApiCall()", "Network not available");
            wtGiK9b(interfaceC1457MY3jRETQUrp, null);
            return;
        }
        HicDZW.eszJ2B0a.dUI84(this.aXYSYCVY, new U080F(CJRCommonNetworkCall.MethodType.GET, mY3jR.getUrl(), new CWlPQz9u.MY3jR(), (HashMap) LNd998w.AXWzg4r.eszJ2B0a(this.aXYSYCVY, mY3jR.getTxnId()), (HashMap) LNd998w.oZ7qYn(this.aXYSYCVY), null, new Response.Listener() { // from class: kp.VVpVRy
            @Override // com.android.volley.Response.Listener
            public final void onResponse(Object obj) {
                this.njNibPNp.f4bPf(interfaceC1457MY3jRETQUrp, aAnYcst, mY3jR, verticalId, (IJRPaytmDataModel) obj);
            }
        }, new Response.ErrorListener() { // from class: kp.SFMiYa
            @Override // com.android.volley.Response.ErrorListener
            public final void onErrorResponse(VolleyError volleyError) {
                this.njNibPNp.myMyVU(mY3jR, verticalId, aAnYcst, interfaceC1457MY3jRETQUrp, volleyError);
            }
        }, mY3jR.getRequestTag()), verticalId, CJRCommonNetworkCall.UserFacing.USER_FACING, -1, -1, true);
        this.eLbhX59K++;
        ydGaB1bU("performTxnCheckStatusApiCall()", "Incrementing mTransactionStatusPollCount : " + this.eLbhX59K);
    }

    @Override // p270ip.MY3jR
    public String dUI84() {
        try {
            if (this.eLbhX59K == 0) {
                return "NeverStarted";
            }
            return "Ongoing-" + this.eLbhX59K;
        } catch (Exception e10) {
            O0DWnU.eszJ2B0a(YXAkFhvmrjl.pHmlRS, "getCurrentApiStatus exception: " + e10.getMessage());
            return "";
        }
    }
}
