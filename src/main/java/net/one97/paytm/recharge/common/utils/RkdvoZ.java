package net.one97.paytm.recharge.common.utils;

import android.app.Activity;
import android.content.Context;
import android.text.TextUtils;
import android.webkit.URLUtil;
import com.paytm.network.CJRCommonNetworkCall;
import com.paytm.network.model.IJRPaytmDataModel;
import com.paytm.network.model.NetworkCustomError;
import java.util.HashMap;
import java.util.Map;
import net.one97.paytm.common.entity.recharge.CJRFrequentOrder;
import net.one97.paytm.common.entity.recharge.CJRFrequentOrderList;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.paytm.recharge.di.helper.CJRRechargeUtilities;
import net.one97.paytm.recharge.di.helper.GTMLoader;
import net.one97.paytm.recharge.model.rechargeutility.UnsubscribeApiResponse;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
public class RkdvoZ implements Ml.JQAVH {
    public String gmzPK = "automatic_my_paymentn_button_visibility";
    public LNd998w njNibPNp;
    public Context vo5p9AUA;

    /* JADX INFO: compiled from: Obfuscated */
    public class AAnYcst implements Ml.JQAVH {
        public final /* synthetic */ Context njNibPNp;
        public final /* synthetic */ CJRFrequentOrder vo5p9AUA;

        public AAnYcst(Context context, CJRFrequentOrder cJRFrequentOrder) {
            this.njNibPNp = context;
            this.vo5p9AUA = cJRFrequentOrder;
        }

        @Override // Ml.JQAVH
        public void pz7TsV(String str, int i10, IJRPaytmDataModel iJRPaytmDataModel, NetworkCustomError networkCustomError, Object obj) {
            RkdvoZ.this.njNibPNp.onError();
        }

        @Override // Ml.JQAVH
        public void sisiEl(String str, IJRPaytmDataModel iJRPaytmDataModel, Object obj) {
            if (iJRPaytmDataModel != null) {
                if (((UnsubscribeApiResponse) iJRPaytmDataModel).getStatus().intValue() == 200) {
                    RkdvoZ.this.osx7Pl0E(this.njNibPNp, this.vo5p9AUA);
                } else {
                    RkdvoZ.this.njNibPNp.onError();
                }
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public interface LNd998w {
        void eszJ2B0a(int i10, CJRFrequentOrder cJRFrequentOrder);

        void onError();
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class MY3jR implements Ml.JQAVH {
        public final /* synthetic */ Context njNibPNp;
        public final /* synthetic */ CJRFrequentOrder vo5p9AUA;

        public MY3jR(Context context, CJRFrequentOrder cJRFrequentOrder) {
            this.njNibPNp = context;
            this.vo5p9AUA = cJRFrequentOrder;
        }

        @Override // Ml.JQAVH
        public void pz7TsV(String str, int i10, IJRPaytmDataModel iJRPaytmDataModel, NetworkCustomError networkCustomError, Object obj) {
            RkdvoZ.this.pz7TsV(str, i10, iJRPaytmDataModel, networkCustomError, obj);
        }

        @Override // Ml.JQAVH
        public void sisiEl(String str, IJRPaytmDataModel iJRPaytmDataModel, Object obj) {
            RkdvoZ.this.osx7Pl0E(this.njNibPNp, this.vo5p9AUA);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class RFQ3AA8 implements Ml.JQAVH {
        public final /* synthetic */ Context njNibPNp;
        public final /* synthetic */ CJRFrequentOrder vo5p9AUA;

        public RFQ3AA8(Context context, CJRFrequentOrder cJRFrequentOrder) {
            this.njNibPNp = context;
            this.vo5p9AUA = cJRFrequentOrder;
        }

        @Override // Ml.JQAVH
        public void pz7TsV(String str, int i10, IJRPaytmDataModel iJRPaytmDataModel, NetworkCustomError networkCustomError, Object obj) {
            RkdvoZ.this.pz7TsV(str, i10, iJRPaytmDataModel, networkCustomError, obj);
        }

        @Override // Ml.JQAVH
        public void sisiEl(String str, IJRPaytmDataModel iJRPaytmDataModel, Object obj) {
            if (iJRPaytmDataModel instanceof CJRFrequentOrderList) {
                CJRFrequentOrderList cJRFrequentOrderList = (CJRFrequentOrderList) iJRPaytmDataModel;
                Context context = this.njNibPNp;
                if (context == null || context.getApplicationContext() == null || RkdvoZ.this.njNibPNp == null) {
                    return;
                }
                try {
                    Context context2 = this.njNibPNp;
                    if (context2 == null || context2.getApplicationContext() == null) {
                        RkdvoZ.this.njNibPNp.onError();
                    } else {
                        CJRRechargeUtilities.INSTANCE.setFrequentOrderList(cJRFrequentOrderList);
                        RkdvoZ.this.njNibPNp.eszJ2B0a(1007, this.vo5p9AUA);
                    }
                } catch (Exception e10) {
                    RkdvoZ.this.dUI84(e10.getMessage());
                    RkdvoZ.this.njNibPNp.onError();
                }
            }
        }
    }

    public RkdvoZ(Context context, LNd998w lNd998w) {
        this.vo5p9AUA = context;
        this.njNibPNp = lNd998w;
    }

    public void ivfTYNl(Context context, CJRFrequentOrder cJRFrequentOrder) {
        p481pm.AAnYcst aAnYcst = p481pm.AAnYcst.eszJ2B0a;
        p451om.MY3jR mY3jR = p451om.MY3jR.DELETE_RECENT;
        p451om.AAnYcst aAnYcstOyaOvpOs = aAnYcst.oyaOvpOs(mY3jR, p451om.N1vNRFSd.UNDEFINED);
        String strMTWLV = GTMLoader.eszJ2B0a.mTWLV();
        String strELbhX59K = p497q7.Bv3FS.eLbhX59K(context, false);
        CJRFrequentOrderList cJRFrequentOrderList = new CJRFrequentOrderList();
        if (p497q7.Lx1jI.eGN7m5(context)) {
            HashMap map = new HashMap();
            map.put("Content-Type", "application/json");
            map.put("sso_token", p497q7.VVpVRy.zDWsfFRp(context));
            String strZDWsfFRp = zDWsfFRp(cJRFrequentOrder);
            if (TextUtils.isEmpty(strZDWsfFRp) || TextUtils.isEmpty(strMTWLV)) {
                this.njNibPNp.onError();
                oZ7qYn(mY3jR);
                return;
            }
            Nl.LNd998w.zDWsfFRp(context).eszJ2B0a(new Nl.RFQ3AA8("delete_recents", strMTWLV + strELbhX59K, new MY3jR(context, cJRFrequentOrder), cJRFrequentOrderList, null, map, strZDWsfFRp, aAnYcstOyaOvpOs));
        }
    }

    public final void oZ7qYn(p451om.MY3jR mY3jR) {
        LNd998w lNd998w = this.njNibPNp;
        if (lNd998w != null) {
            lNd998w.onError();
        }
        ZQB7k zQB7k = ZQB7k.eszJ2B0a;
        Context context = this.vo5p9AUA;
        zQB7k.z3luKc(context, p451om.N1vNRFSd.NO_CONNECTION, mY3jR, context.getString(net.one97.paytm.recharge.Gyx10a.no_connection), this.vo5p9AUA.getString(net.one97.paytm.recharge.Gyx10a.no_internet));
    }

    public final void osx7Pl0E(Context context, CJRFrequentOrder cJRFrequentOrder) {
        if (!p497q7.Lx1jI.eGN7m5(context)) {
            oZ7qYn(p451om.MY3jR.FETCH_RECENTS);
            return;
        }
        String strSMxPLer = GTMLoader.eszJ2B0a.sMxPLer();
        if (strSMxPLer == null || !URLUtil.isValidUrl(strSMxPLer)) {
            return;
        }
        Nl.LNd998w.zDWsfFRp(context).eszJ2B0a(new Nl.AAnYcst("frequent_api", strSMxPLer + p497q7.Bv3FS.eLbhX59K(context, false), new RFQ3AA8(context, cJRFrequentOrder), new CJRFrequentOrderList(), p497q7.Lx1jI.nZaGFW(context), p481pm.AAnYcst.eszJ2B0a.oyaOvpOs(p451om.MY3jR.FETCH_RECENTS, p451om.N1vNRFSd.UNDEFINED)));
    }

    @Override // Ml.JQAVH
    public void pz7TsV(String str, int i10, IJRPaytmDataModel iJRPaytmDataModel, NetworkCustomError networkCustomError, Object obj) {
        LNd998w lNd998w = this.njNibPNp;
        if (lNd998w != null) {
            lNd998w.onError();
        }
        LNd998w lNd998w2 = this.njNibPNp;
        if (lNd998w2 != null) {
            lNd998w2.onError();
        }
        if (networkCustomError != null) {
            if (networkCustomError.getMessage() != null) {
                dUI84(networkCustomError.getMessage());
            }
            CJRRechargeUtilities.INSTANCE.handleError(str, (Activity) this.vo5p9AUA, null, networkCustomError, true, 3, obj);
        }
    }

    public void rjljd6i(Context context, CJRFrequentOrder cJRFrequentOrder) {
        String strRjljd6i = GTMLoader.eszJ2B0a.rjljd6i();
        if (!URLUtil.isValidUrl(strRjljd6i)) {
            this.njNibPNp.onError();
            return;
        }
        if (!p497q7.Lx1jI.eGN7m5(context)) {
            this.njNibPNp.onError();
            oZ7qYn(p451om.MY3jR.BILL_CONSENT);
            return;
        }
        HashMap map = new HashMap();
        map.put("Content-Type", "application/json");
        CJRRechargeUtilities cJRRechargeUtilities = CJRRechargeUtilities.INSTANCE;
        map.put("sso_token", cJRRechargeUtilities.getSSOToken(context));
        map.put(SDKConstants.content_type, "application/json");
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("operator", cJRFrequentOrder.getOperator());
            jSONObject.put(p497q7.SFMiYa.FAV_RECHARGE_NUMBER, cJRFrequentOrder.getRechargeNumber());
            jSONObject.put("notificationStatus", 0);
            jSONObject.put("stopBillFetch", true);
            jSONObject.put(p497q7.SFMiYa.KEY_CAMEL_CASE_CUSTOMER_ID, p497q7.Lx1jI.mdZSo(context));
            jSONObject.put("sso_token", cJRRechargeUtilities.getSSOToken(context));
        } catch (JSONException e10) {
            dUI84(e10.getMessage());
        }
        Nl.LNd998w.zDWsfFRp(this.vo5p9AUA).eszJ2B0a(new Nl.RFQ3AA8("consent_unsubscribe", strRjljd6i, new AAnYcst(context, cJRFrequentOrder), new UnsubscribeApiResponse(), (Map) null, map, jSONObject.toString(), CJRCommonNetworkCall.MethodType.PUT, p481pm.AAnYcst.eszJ2B0a.oyaOvpOs(p451om.MY3jR.BILL_CONSENT, p451om.N1vNRFSd.UNDEFINED)));
    }

    public final String zDWsfFRp(CJRFrequentOrder cJRFrequentOrder) {
        JSONArray jSONArray = new JSONArray();
        if (cJRFrequentOrder != null) {
            try {
                jSONArray.put(0, cJRFrequentOrder.getFavOrderId());
            } catch (JSONException e10) {
                dUI84(e10.getMessage());
            }
        }
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put(p497q7.SFMiYa.FAV_LABEL_ID, jSONArray);
            jSONObject.put("channel", "android");
            jSONObject.put("version", 2);
            return jSONObject.toString();
        } catch (JSONException e11) {
            dUI84(e11.getMessage());
            return "";
        }
    }

    public final void dUI84(String str) {
    }

    @Override // Ml.JQAVH
    public void sisiEl(String str, IJRPaytmDataModel iJRPaytmDataModel, Object obj) {
    }
}
