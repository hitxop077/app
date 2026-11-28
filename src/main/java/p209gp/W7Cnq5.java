package p209gp;

import android.content.Context;
import android.webkit.URLUtil;
import com.android.volley.Response;
import com.android.volley.VolleyError;
import com.google.gson.JsonSyntaxException;
import com.paytm.network.CJRCommonNetworkCall;
import com.paytm.network.model.IJRPaytmDataModel;
import java.util.HashMap;
import java.util.Map;
import net.one97.paytm.pluginupi.common.gtm.UpiGTMLoader;
import net.one97.paytm.pluginupi.common.model.AAnYcst;
import net.one97.paytm.pluginupi.common.model.U080F;
import net.one97.paytm.pluginupi.common.network.HicDZW;
import net.one97.paytm.pluginupi.common.network.LNd998w;
import net.one97.paytm.pluginupi.common.network.Lx1jI;
import net.one97.paytm.pluginupi.common.network.N1vNRFSd;
import net.one97.paytm.pluginupi.common.network.RFQ3AA8;
import net.one97.paytm.pluginupi.common.utils.Gyx10a;
import net.one97.paytm.pluginupi.common.utils.ZTkvew3;
import org.json.JSONObject;
import p148ep.MY3jR;
import p497q7.SFMiYa;
import p780zo.ValidateVpaResponse;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes4.dex */
public class W7Cnq5 implements MY3jR {
    public static W7Cnq5 eLbhX59K;
    public final Context aXYSYCVY;
    public final String eszJ2B0a = W7Cnq5.class.getSimpleName();

    public W7Cnq5(Context context) {
        this.aXYSYCVY = context;
    }

    public static /* synthetic */ void dUI84(String str, RFQ3AA8 rfq3aa8, VolleyError volleyError) {
        N1vNRFSd n1vNRFSd = (N1vNRFSd) volleyError;
        n1vNRFSd.setUrl(str);
        rfq3aa8.onError(n1vNRFSd);
    }

    public static /* synthetic */ void oZ7qYn(MY3jR.InterfaceC1351MY3jR interfaceC1351MY3jR, IJRPaytmDataModel iJRPaytmDataModel) {
        try {
            interfaceC1351MY3jR.eszJ2B0a((AAnYcst) iJRPaytmDataModel);
        } catch (JsonSyntaxException unused) {
            AAnYcst aAnYcst = new AAnYcst();
            aAnYcst.setSuccess(false);
            aAnYcst.setResponse("");
            interfaceC1351MY3jR.eszJ2B0a(aAnYcst);
        }
    }

    public static synchronized W7Cnq5 zPJpxWz(Context context) {
        try {
            if (eLbhX59K == null) {
                eLbhX59K = new W7Cnq5(context);
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return eLbhX59K;
    }

    @Override // p148ep.MY3jR
    public void aXYSYCVY(final MY3jR.InterfaceC1351MY3jR interfaceC1351MY3jR, String str, String str2, String str3, String str4) {
        if (Gyx10a.sVizei(this.aXYSYCVY)) {
            HicDZW.eszJ2B0a.dUI84(this.aXYSYCVY, new U080F(CJRCommonNetworkCall.MethodType.POST, LNd998w.JmXmcSi.aXYSYCVY(this.aXYSYCVY), new AAnYcst(), null, (HashMap) LNd998w.ivfTYNl(this.aXYSYCVY), Lx1jI.eszJ2B0a.zPJpxWz(LNd998w.JmXmcSi.eszJ2B0a(this.aXYSYCVY, str2, str3)), new Response.Listener() { // from class: gp.RFQ3AA8
                @Override // com.android.volley.Response.Listener
                public final void onResponse(Object obj) {
                    W7Cnq5.oZ7qYn(interfaceC1351MY3jR, (IJRPaytmDataModel) obj);
                }
            }, new Response.ErrorListener() { // from class: gp.LNd998w
                @Override // com.android.volley.Response.ErrorListener
                public final void onErrorResponse(VolleyError volleyError) {
                    this.njNibPNp.qLLw0g(interfaceC1351MY3jR, volleyError);
                }
            }, str), CJRCommonNetworkCall.VerticalId.TPAP_UPI, CJRCommonNetworkCall.UserFacing.USER_FACING, -1, -1, true);
        } else {
            N1vNRFSd n1vNRFSd = new N1vNRFSd();
            n1vNRFSd.setAlertMessage("Something went wrong.");
            n1vNRFSd.setUrl(LNd998w.JmXmcSi.aXYSYCVY(this.aXYSYCVY));
            n1vNRFSd.setmErrorCode(SFMiYa.NETWORK_ERROR_CODE);
            interfaceC1351MY3jR.onError(null);
        }
    }

    @Override // p148ep.MY3jR
    public void eLbhX59K(final RFQ3AA8 rfq3aa8, String str, String str2, String str3, String str4) {
        final String str5 = LNd998w.Jg4Z0Io9.aXYSYCVY(this.aXYSYCVY) + "?timestamp=" + System.currentTimeMillis() + "&requestId=" + ZTkvew3.fIz14cTt();
        HicDZW.eszJ2B0a.dUI84(this.aXYSYCVY, new U080F(CJRCommonNetworkCall.MethodType.POST, str5, new ValidateVpaResponse(), null, (HashMap) LNd998w.oZ7qYn(this.aXYSYCVY), new JSONObject(LNd998w.Jg4Z0Io9.eszJ2B0a(this.aXYSYCVY, str2, str3)).toString(), new Response.Listener() { // from class: gp.MY3jR
            @Override // com.android.volley.Response.Listener
            public final void onResponse(Object obj) {
                rfq3aa8.eszJ2B0a((IJRPaytmDataModel) obj);
            }
        }, new Response.ErrorListener() { // from class: gp.AAnYcst
            @Override // com.android.volley.Response.ErrorListener
            public final void onErrorResponse(VolleyError volleyError) {
                W7Cnq5.dUI84(str5, rfq3aa8, volleyError);
            }
        }, str), CJRCommonNetworkCall.VerticalId.TPAP_UPI, CJRCommonNetworkCall.UserFacing.USER_FACING, UpiGTMLoader.pv6OM().jbLylZb7() * 1000, UpiGTMLoader.pv6OM().hvhb3(), true);
    }

    @Override // p148ep.MY3jR
    public void eszJ2B0a(final MY3jR.InterfaceC1351MY3jR interfaceC1351MY3jR, String str, int i10, String str2) {
        if (Gyx10a.sVizei(this.aXYSYCVY) && this.aXYSYCVY == null) {
            return;
        }
        String str3 = UpiGTMLoader.pv6OM().nuVNgEgU() + UpiGTMLoader.pv6OM().dalcauvV();
        if (URLUtil.isValidUrl(str3)) {
            Map mapOZ7qYn = LNd998w.oZ7qYn(this.aXYSYCVY);
            mapOZ7qYn.put("cust-id", str2);
            HicDZW.eszJ2B0a.ivfTYNl(this.aXYSYCVY, new U080F(CJRCommonNetworkCall.MethodType.POST, str3, new p780zo.AAnYcst(), null, (HashMap) mapOZ7qYn, null, new Response.Listener() { // from class: gp.N1vNRFSd
                @Override // com.android.volley.Response.Listener
                public final void onResponse(Object obj) {
                    interfaceC1351MY3jR.eszJ2B0a((net.one97.paytm.pluginupi.common.model.SFMiYa) ((IJRPaytmDataModel) obj));
                }
            }, new Response.ErrorListener() { // from class: gp.XbU7b
                @Override // com.android.volley.Response.ErrorListener
                public final void onErrorResponse(VolleyError volleyError) {
                    interfaceC1351MY3jR.onError((N1vNRFSd) volleyError);
                }
            }, str));
        }
    }

    public final /* synthetic */ void qLLw0g(MY3jR.InterfaceC1351MY3jR interfaceC1351MY3jR, VolleyError volleyError) {
        N1vNRFSd n1vNRFSd = (N1vNRFSd) volleyError;
        n1vNRFSd.setAlertMessage("Something went wrong.");
        n1vNRFSd.setUrl(LNd998w.N1vNRFSd.eszJ2B0a(this.aXYSYCVY));
        interfaceC1351MY3jR.onError(n1vNRFSd);
    }
}
