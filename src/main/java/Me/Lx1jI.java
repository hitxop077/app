package Me;

import android.content.Context;
import android.webkit.URLUtil;
import com.android.volley.Response;
import com.android.volley.VolleyError;
import com.google.gson.Gson;
import com.paytm.network.CJRCommonNetworkCall;
import com.paytm.network.model.IJRPaytmDataModel;
import com.paytmbank.walletnew.passbook.utility.CJRConstants;
import java.util.HashMap;
import net.one97.paytm.moneytransfer.base.helper.UhFXwfhx;
import net.one97.paytm.pluginupi.common.model.H8UuVVi;
import net.one97.paytm.pluginupi.common.model.U080F;
import net.one97.paytm.pluginupi.common.model.transaction.I1KGSb0S;
import net.one97.paytm.pluginupi.common.model.transaction.PendingRequestsModelPlugin;
import net.one97.paytm.pluginupi.common.utils.Gyx10a;
import net.one97.paytm.pluginupi.common.utils.VVpVRy;
import net.one97.paytm.upi.transaction.common.models.BlockUserResponse;
import p497q7.SFMiYa;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
public class Lx1jI implements AAnYcst {
    public static Lx1jI aXYSYCVY;
    public Context eszJ2B0a;

    public Lx1jI(Context context) {
        this.eszJ2B0a = context;
    }

    public static /* synthetic */ void rjljd6i(AAnYcst.MY3jR mY3jR, VolleyError volleyError) {
        if (volleyError instanceof net.one97.paytm.pluginupi.common.network.N1vNRFSd) {
            mY3jR.onError((net.one97.paytm.pluginupi.common.network.N1vNRFSd) volleyError);
        }
    }

    public static synchronized Lx1jI uTIfLNK0(Context context) {
        try {
            if (aXYSYCVY == null) {
                aXYSYCVY = new Lx1jI(context);
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return aXYSYCVY;
    }

    @Override // Me.AAnYcst
    public void aXYSYCVY(final AAnYcst.MY3jR mY3jR, String str, String str2, String str3) {
        if (Gyx10a.sVizei(this.eszJ2B0a)) {
            net.one97.paytm.pluginupi.common.network.HicDZW.eszJ2B0a.dUI84(this.eszJ2B0a, new U080F(CJRCommonNetworkCall.MethodType.POST, net.one97.paytm.pluginupi.common.network.LNd998w.VI3TfJlk.eLbhX59K(this.eszJ2B0a), new net.one97.paytm.pluginupi.common.model.AAnYcst(), null, (HashMap) net.one97.paytm.pluginupi.common.network.LNd998w.ivfTYNl(this.eszJ2B0a), Gyx10a.eszJ2B0a.nyeBEo((HashMap) net.one97.paytm.pluginupi.common.network.LNd998w.VI3TfJlk.aXYSYCVY(this.eszJ2B0a, str3)), new Response.Listener() { // from class: Me.N1vNRFSd
                @Override // com.android.volley.Response.Listener
                public final void onResponse(Object obj) {
                    this.njNibPNp.uYRSwDm(mY3jR, (IJRPaytmDataModel) obj);
                }
            }, new Response.ErrorListener() { // from class: Me.XbU7b
                @Override // com.android.volley.Response.ErrorListener
                public final void onErrorResponse(VolleyError volleyError) {
                    mY3jR.onError(new net.one97.paytm.pluginupi.common.network.N1vNRFSd(volleyError));
                }
            }, str), CJRCommonNetworkCall.VerticalId.TPAP_UPI, CJRCommonNetworkCall.UserFacing.USER_FACING, -1, -1, true);
        } else {
            net.one97.paytm.pluginupi.common.network.N1vNRFSd n1vNRFSd = new net.one97.paytm.pluginupi.common.network.N1vNRFSd();
            n1vNRFSd.setUrl(net.one97.paytm.pluginupi.common.network.LNd998w.AXWzg4r.osx7Pl0E(false, false));
            n1vNRFSd.setmErrorCode(SFMiYa.NETWORK_ERROR_CODE);
            mY3jR.onError(n1vNRFSd);
        }
    }

    @Override // Me.AAnYcst
    public void eLbhX59K(final AAnYcst.MY3jR mY3jR, String str, int i10, String str2) {
        if (this.eszJ2B0a == null) {
            return;
        }
        String strEszJ2B0a = net.one97.paytm.pluginupi.common.network.LNd998w.Bv3FS.eszJ2B0a();
        if (URLUtil.isValidUrl(strEszJ2B0a)) {
            net.one97.paytm.pluginupi.common.network.HicDZW.eszJ2B0a.dUI84(this.eszJ2B0a, new U080F(CJRCommonNetworkCall.MethodType.GET, strEszJ2B0a + "&" + CJRConstants.PAGE_NO + SFMiYa.EQUAL_TO + i10 + "&" + CJRConstants.PAGE_SIZE + SFMiYa.EQUAL_TO + 30, new BlockUserResponse(), null, (HashMap) net.one97.paytm.pluginupi.common.network.LNd998w.Bv3FS.eLbhX59K(this.eszJ2B0a), null, new Response.Listener() { // from class: Me.W7Cnq5
                @Override // com.android.volley.Response.Listener
                public final void onResponse(Object obj) {
                    mY3jR.eszJ2B0a((BlockUserResponse) ((IJRPaytmDataModel) obj));
                }
            }, new Response.ErrorListener() { // from class: Me.GU39Hcg
                @Override // com.android.volley.Response.ErrorListener
                public final void onErrorResponse(VolleyError volleyError) {
                    Lx1jI.rjljd6i(mY3jR, volleyError);
                }
            }, str), CJRCommonNetworkCall.VerticalId.TPAP_UPI, CJRCommonNetworkCall.UserFacing.USER_FACING, -1, -1, true);
        }
    }

    @Override // Me.AAnYcst
    public void eszJ2B0a(final AAnYcst.InterfaceC0122AAnYcst interfaceC0122AAnYcst, String str, String str2, String str3, String str4, String str5, String str6, String str7, Boolean bool, String str8) {
        String json;
        if (Gyx10a.sVizei(this.eszJ2B0a)) {
            new HashMap().put("screen_name", str6);
            try {
                json = new Gson().toJson(net.one97.paytm.pluginupi.common.network.LNd998w.O5Z56VT6.aXYSYCVY(this.eszJ2B0a, str5, str2, str3, str4, str7, bool.booleanValue()));
            } catch (Exception unused) {
                json = "";
            }
            net.one97.paytm.pluginupi.common.network.HicDZW.eszJ2B0a.dUI84(this.eszJ2B0a, new U080F(CJRCommonNetworkCall.MethodType.POST, net.one97.paytm.pluginupi.common.network.LNd998w.Bv3FS.aXYSYCVY(), new H8UuVVi(), null, (HashMap) net.one97.paytm.pluginupi.common.network.LNd998w.osx7Pl0E(this.eszJ2B0a, str8), json, new Response.Listener() { // from class: Me.HicDZW
                @Override // com.android.volley.Response.Listener
                public final void onResponse(Object obj) {
                    this.njNibPNp.yxejkub(interfaceC0122AAnYcst, (IJRPaytmDataModel) obj);
                }
            }, new Response.ErrorListener() { // from class: Me.JQAVH
                @Override // com.android.volley.Response.ErrorListener
                public final void onErrorResponse(VolleyError volleyError) {
                    this.njNibPNp.mTWLV(interfaceC0122AAnYcst, volleyError);
                }
            }, str), CJRCommonNetworkCall.VerticalId.TPAP_UPI, CJRCommonNetworkCall.UserFacing.USER_FACING, -1, -1, true);
        }
    }

    public final /* synthetic */ void mTWLV(AAnYcst.InterfaceC0122AAnYcst interfaceC0122AAnYcst, VolleyError volleyError) {
        net.one97.paytm.pluginupi.common.network.N1vNRFSd n1vNRFSd = (net.one97.paytm.pluginupi.common.network.N1vNRFSd) volleyError;
        n1vNRFSd.setAlertMessage("Time out Error");
        n1vNRFSd.setUrl(net.one97.paytm.pluginupi.common.network.LNd998w.O5Z56VT6.eszJ2B0a(this.eszJ2B0a));
        interfaceC0122AAnYcst.onError(n1vNRFSd);
    }

    public final /* synthetic */ void uYRSwDm(AAnYcst.MY3jR mY3jR, IJRPaytmDataModel iJRPaytmDataModel) {
        net.one97.paytm.pluginupi.common.model.AAnYcst aAnYcst = (net.one97.paytm.pluginupi.common.model.AAnYcst) iJRPaytmDataModel;
        String response = aAnYcst.getResponse();
        String message = aAnYcst.getMessage();
        if (!aAnYcst.isSuccess()) {
            net.one97.paytm.pluginupi.common.network.N1vNRFSd n1vNRFSd = new net.one97.paytm.pluginupi.common.network.N1vNRFSd();
            n1vNRFSd.setUrl(net.one97.paytm.pluginupi.common.network.LNd998w.VI3TfJlk.eLbhX59K(this.eszJ2B0a));
            n1vNRFSd.setAlertMessage(message);
            n1vNRFSd.setmAlertTitle(response);
            mY3jR.onError(n1vNRFSd);
            return;
        }
        if (!"0".equalsIgnoreCase(aAnYcst.getResponse())) {
            net.one97.paytm.pluginupi.common.network.N1vNRFSd n1vNRFSd2 = new net.one97.paytm.pluginupi.common.network.N1vNRFSd();
            n1vNRFSd2.setUrl(net.one97.paytm.pluginupi.common.network.LNd998w.VI3TfJlk.eLbhX59K(this.eszJ2B0a));
            n1vNRFSd2.setAlertMessage(message);
            n1vNRFSd2.setmAlertTitle(response);
            mY3jR.onError(n1vNRFSd2);
            return;
        }
        Gson gson = new Gson();
        PendingRequestsModelPlugin pendingRequestsModelPlugin = (PendingRequestsModelPlugin) gson.fromJson(gson.toJson(aAnYcst.getMobileAppData()), PendingRequestsModelPlugin.class);
        if (pendingRequestsModelPlugin == null) {
            net.one97.paytm.pluginupi.common.network.N1vNRFSd n1vNRFSd3 = new net.one97.paytm.pluginupi.common.network.N1vNRFSd();
            n1vNRFSd3.setUrl(net.one97.paytm.pluginupi.common.network.LNd998w.VI3TfJlk.eLbhX59K(this.eszJ2B0a));
            n1vNRFSd3.setAlertMessage(message);
            n1vNRFSd3.setmAlertTitle(response);
            mY3jR.onError(n1vNRFSd3);
            return;
        }
        if (pendingRequestsModelPlugin.getDetails() != null) {
            mY3jR.eszJ2B0a(pendingRequestsModelPlugin.getDetails());
            return;
        }
        net.one97.paytm.pluginupi.common.network.N1vNRFSd n1vNRFSd4 = new net.one97.paytm.pluginupi.common.network.N1vNRFSd();
        n1vNRFSd4.setUrl(net.one97.paytm.pluginupi.common.network.LNd998w.VI3TfJlk.eLbhX59K(this.eszJ2B0a));
        n1vNRFSd4.setAlertMessage(message);
        n1vNRFSd4.setmAlertTitle(response);
        mY3jR.onError(n1vNRFSd4);
    }

    public final /* synthetic */ void yxejkub(AAnYcst.InterfaceC0122AAnYcst interfaceC0122AAnYcst, IJRPaytmDataModel iJRPaytmDataModel) {
        H8UuVVi h8UuVVi = (H8UuVVi) iJRPaytmDataModel;
        if (!h8UuVVi.getStatus().equalsIgnoreCase("FAILURE")) {
            interfaceC0122AAnYcst.eszJ2B0a(h8UuVVi);
            return;
        }
        net.one97.paytm.pluginupi.common.network.N1vNRFSd n1vNRFSd = new net.one97.paytm.pluginupi.common.network.N1vNRFSd();
        n1vNRFSd.setAlertMessage(h8UuVVi.getRespMessage());
        n1vNRFSd.setUrl(net.one97.paytm.pluginupi.common.network.LNd998w.O5Z56VT6.eszJ2B0a(this.eszJ2B0a));
        n1vNRFSd.setmErrorCode(h8UuVVi.getRespCode());
        interfaceC0122AAnYcst.onError(n1vNRFSd);
    }

    @Override // Me.AAnYcst
    public void zDWsfFRp(final AAnYcst.MY3jR mY3jR, String str, p780zo.RFQ3AA8 rfq3aa8) {
        if (!Gyx10a.sVizei(this.eszJ2B0a)) {
            net.one97.paytm.pluginupi.common.network.N1vNRFSd n1vNRFSd = new net.one97.paytm.pluginupi.common.network.N1vNRFSd();
            n1vNRFSd.setmErrorCode(SFMiYa.NETWORK_ERROR_CODE);
            mY3jR.onError(n1vNRFSd);
            return;
        }
        net.one97.paytm.pluginupi.common.network.HicDZW.eszJ2B0a.ivfTYNl(this.eszJ2B0a, new U080F(CJRCommonNetworkCall.MethodType.POST, VVpVRy.aXYSYCVY(this.eszJ2B0a, UhFXwfhx.kTQyJgB().i1TWm() + UhFXwfhx.kTQyJgB().pShAnnp()), new I1KGSb0S(), (HashMap) net.one97.paytm.pluginupi.common.network.LNd998w.eLbhX59K(this.eszJ2B0a), (HashMap) net.one97.paytm.pluginupi.common.network.LNd998w.oZ7qYn(this.eszJ2B0a), new Gson().toJson(rfq3aa8), new Response.Listener() { // from class: Me.RFQ3AA8
            @Override // com.android.volley.Response.Listener
            public final void onResponse(Object obj) {
                mY3jR.eszJ2B0a((net.one97.paytm.pluginupi.common.model.SFMiYa) ((IJRPaytmDataModel) obj));
            }
        }, new Response.ErrorListener() { // from class: Me.LNd998w
            @Override // com.android.volley.Response.ErrorListener
            public final void onErrorResponse(VolleyError volleyError) {
                mY3jR.onError((net.one97.paytm.pluginupi.common.network.N1vNRFSd) volleyError);
            }
        }, str));
    }
}
