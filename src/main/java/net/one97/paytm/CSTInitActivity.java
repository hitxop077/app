package net.one97.paytm;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import androidx.compose.ui.graphics.vector.aVy.lOwuPvixBgDWa;
import com.google.gson.Gson;
import com.paytm.network.CJRCommonNetworkCall;
import java.util.HashMap;
import net.one97.paytm.activity.PaytmActivity;
import net.one97.paytm.app.CJRJarvisApplication;
import net.one97.paytm.common.entity.IJRDataModel;
import net.one97.paytm.deeplink.DeepLinkData;
import net.one97.paytm.gtm.GTMLoader;
import net.one97.paytm.homepage.helper.LE.lqJkkIVotwJU;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import org.json.JSONException;
import org.json.JSONObject;
import p176fn.XDu.zkhTrzmEWKTQ;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public class CSTInitActivity extends PaytmActivity {
    public String dNE3s;
    public Bundle fdmP9GD;
    public boolean gmzPK;
    public boolean i2VlO;
    public DeepLinkData njNibPNp;
    public IJRDataModel vo5p9AUA;
    public boolean xINpNt2d;
    public String zYD7SXW6;
    public final String vskcqLTQ = "cst";
    public final String pz7TsV = "fd0f0ecc57a10b7ddd45e29d12415dd1b9e5147e";
    public final String zigsCJW = "agenticBotUrl";
    public final String ca3iT = "agenticRollout";

    @Override // androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.ContextThemeWrapper, android.content.ContextWrapper
    public void attachBaseContext(Context context) {
        super.attachBaseContext(context);
    }

    public final void checkForDeepLinkIntent(Intent intent, Context context) {
        Bundle extras = intent.getExtras();
        this.fdmP9GD = extras;
        if (extras != null) {
            this.gmzPK = extras.getBoolean("isH5", false);
            this.xINpNt2d = this.fdmP9GD.getBoolean(p497q7.SFMiYa.IS_FROM_UPI, false);
            this.vo5p9AUA = (IJRDataModel) this.fdmP9GD.getSerializable("intent_extra_cst_order_item");
            this.zYD7SXW6 = this.fdmP9GD.getString("deeplink");
            if (!TextUtils.isEmpty(this.fdmP9GD.getString("upiItem"))) {
                this.vo5p9AUA = (IJRDataModel) new Gson().fromJson(this.fdmP9GD.getString("upiItem"), Sn.AAnYcst.class);
            }
            this.i2VlO = this.fdmP9GD.getBoolean("isH5Redirection", false);
            this.dNE3s = this.fdmP9GD.getString("h5_order_item", "");
        }
        if (getIntent().hasExtra("EXTRA_DEEP_LINK_DATA")) {
            this.njNibPNp = (DeepLinkData) getIntent().getParcelableExtra("EXTRA_DEEP_LINK_DATA");
        }
        DeepLinkData deepLinkData = this.njNibPNp;
        if (deepLinkData != null && deepLinkData.getMDeepLinkUri() != null) {
            this.zYD7SXW6 = this.njNibPNp.getMDeepLinkUri().toString();
        }
        launchH5Page("?cst-home");
    }

    public final void gmzPK() {
        p624ud.RFQ3AA8.eszJ2B0a.eszJ2B0a("cst", new ud.RFQ3AA8.AAnYcst() { // from class: net.one97.paytm.Q5YIo
            @Override // ud.RFQ3AA8.AAnYcst
            public final void eszJ2B0a(String str, p624ud.RFQ3AA8.InterfaceC2281RFQ3AA8 interfaceC2281RFQ3AA8) {
                this.eszJ2B0a.vo5p9AUA(str, interfaceC2281RFQ3AA8);
            }
        });
    }

    public final void kbvYIwF() {
        CJRJarvisApplication appContext = CJRJarvisApplication.getAppContext();
        HashMap map = new HashMap();
        map.put("screenName", "newLandingPage");
        map.put("event_category", "cst");
        map.put("event_label", TextUtils.isEmpty(this.zYD7SXW6) ? "" : this.zYD7SXW6);
        map.put("event_action", "CARE_ROUTING");
        map.put("vertical_name", "CST");
        net.one97.paytm.gtm.LNd998w.jwHWK("custom_event", map, appContext);
    }

    public final void launchH5Page(String str) {
        String str2;
        String str3;
        boolean zZPJpxWz = net.one97.paytm.chat.Gyx10a.eszJ2B0a.zPJpxWz("agenticRollout", CJRCommonNetworkCall.VerticalId.CST);
        if (TextUtils.isEmpty(Hc.MY3jR.aXYSYCVY().eszJ2B0a())) {
            str2 = "";
        } else {
            str2 = Hc.MY3jR.aXYSYCVY().eszJ2B0a() + str;
        }
        boolean z10 = !TextUtils.isEmpty(this.zYD7SXW6) && this.zYD7SXW6.toLowerCase().contains("ticket");
        DeepLinkData deepLinkData = this.njNibPNp;
        String queryParameter = (deepLinkData == null || deepLinkData.getMDeepLinkUri() == null) ? null : this.njNibPNp.getMDeepLinkUri().getQueryParameter("isAgenticEnabled");
        String strKHUok5hr = GTMLoader.pGHyP().kHUok5hr("agenticBotUrl", "https://agentic-bot.paytm.com/agentic-bot?isPheonix=true");
        if ("true".equalsIgnoreCase(queryParameter)) {
            if (!TextUtils.isEmpty(strKHUok5hr)) {
                str3 = strKHUok5hr;
            }
            net.one97.paytm.deeplink.UjGBKKw.qLLw0g().n84TFkA9("cst", "fd0f0ecc57a10b7ddd45e29d12415dd1b9e5147e", str3, nimiGA(), null, false, CJRJarvisApplication.getAppContext());
        } else if (SDKConstants.FALSE.equalsIgnoreCase(queryParameter)) {
            kbvYIwF();
        } else {
            if (zZPJpxWz && !TextUtils.isEmpty(strKHUok5hr) && !z10) {
                str2 = strKHUok5hr;
            }
            if (!zZPJpxWz || z10) {
                kbvYIwF();
            }
        }
        str3 = str2;
        net.one97.paytm.deeplink.UjGBKKw.qLLw0g().n84TFkA9("cst", "fd0f0ecc57a10b7ddd45e29d12415dd1b9e5147e", str3, nimiGA(), null, false, CJRJarvisApplication.getAppContext());
    }

    public final String ldrPnFf5() {
        net.one97.paytm.notification.W7Cnq5 channelIdProvider = CJRJarvisApplication.getAppContext().getChannelIdProvider();
        return channelIdProvider == null ? "" : channelIdProvider.aXYSYCVY();
    }

    public final String njNibPNp() {
        return p497q7.Bv3FS.eLbhX59K(CJRJarvisApplication.getAppContext(), false);
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        super.onBackPressed();
        finish();
    }

    @Override // net.one97.paytm.activity.PaytmActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        checkForDeepLinkIntent(getIntent(), this);
        gmzPK();
        finish();
    }

    public Bundle nimiGA() {
        Bundle bundle = new Bundle();
        Gc.AAnYcst aAnYcst = new Gc.AAnYcst();
        CJRJarvisApplication appContext = CJRJarvisApplication.getAppContext();
        String strAx4dV = p497q7.Lx1jI.ax4dV(appContext) != null ? p497q7.Lx1jI.ax4dV(appContext) : "";
        String strPwNLHN6 = p497q7.Lx1jI.pwNLHN6(appContext) != null ? p497q7.Lx1jI.pwNLHN6(appContext) : "";
        aAnYcst.setTitle("24x7 Help");
        aAnYcst.setEntryPoint("cstWidgetLanding");
        if (!p497q7.LNd998w.iQPti(appContext) && !TextUtils.isEmpty(p497q7.LNd998w.yxejkub(appContext))) {
            aAnYcst.setDeviceId(p497q7.LNd998w.yxejkub(appContext));
        }
        if (this.xINpNt2d) {
            aAnYcst.setFromBank(true);
            aAnYcst.setClient(SDKConstants.TYPE_BANK);
        } else {
            aAnYcst.setClient("PAYTM");
        }
        if (!TextUtils.isEmpty(this.zYD7SXW6)) {
            aAnYcst.setDeeplink(this.zYD7SXW6);
        }
        DeepLinkData deepLinkData = this.njNibPNp;
        if (deepLinkData != null && deepLinkData.getMDeepLinkUri() != null && this.njNibPNp.getMDeepLinkUri().getQueryParameter("issueListTab") != null) {
            String queryParameter = this.njNibPNp.getMDeepLinkUri().getQueryParameter("issueListTab");
            if (queryParameter.equalsIgnoreCase("all")) {
                aAnYcst.setSelectedIndex("0");
            }
            if (queryParameter.equalsIgnoreCase("open")) {
                aAnYcst.setSelectedIndex("1");
            }
            if (queryParameter.equalsIgnoreCase(lOwuPvixBgDWa.NSKIAVOEP)) {
                aAnYcst.setSelectedIndex("2");
            }
        }
        IJRDataModel iJRDataModel = this.vo5p9AUA;
        if (iJRDataModel != null) {
            if (iJRDataModel instanceof Sn.AAnYcst) {
                aAnYcst.setCstorderItem(new Gson().toJson(Sn.MY3jR.map((Sn.AAnYcst) iJRDataModel)));
            } else {
                aAnYcst.setCstorderItem(new Gson().toJson(this.vo5p9AUA));
            }
        }
        if (this.i2VlO) {
            this.i2VlO = false;
            aAnYcst.setCstorderItem(this.dNE3s);
        }
        aAnYcst.setSource(SDKConstants.OS_TYPE);
        aAnYcst.setUser_first_name(strAx4dV);
        aAnYcst.setUser_last_name(strPwNLHN6);
        aAnYcst.setRequestParameters(njNibPNp());
        aAnYcst.setH5_version(1);
        String strIQPti = p497q7.Lx1jI.iQPti(appContext);
        C6.AAnYcst aAnYcstAXYSYCVY = net.one97.paytm.utils.CPitRVD.aXYSYCVY(getApplicationContext());
        if (!p497q7.LNd998w.iQPti(appContext) && !TextUtils.isEmpty(aAnYcstAXYSYCVY.bsO5Vo("oauth_cst_phone_number", "", true))) {
            strIQPti = aAnYcstAXYSYCVY.bsO5Vo("oauth_cst_phone_number", "", true);
        }
        if (!TextUtils.isEmpty(strIQPti)) {
            aAnYcst.setMobileNumber(strIQPti);
        }
        if (this.fdmP9GD != null) {
            JSONObject jSONObject = new JSONObject();
            for (String str : this.fdmP9GD.keySet()) {
                try {
                    jSONObject.put(str, JSONObject.wrap(this.fdmP9GD.get(str)));
                } catch (JSONException e10) {
                    e10.getMessage();
                }
            }
            aAnYcst.setVerticalParams(jSONObject.toString());
        }
        bundle.putString("initParams", new Gson().toJson(aAnYcst).toString());
        bundle.putBoolean("showTitleBar", false);
        bundle.putBoolean("setSupportMultipleWindows", false);
        return bundle;
    }

    public final /* synthetic */ void vo5p9AUA(String str, p624ud.RFQ3AA8.InterfaceC2281RFQ3AA8 interfaceC2281RFQ3AA8) {
        if (interfaceC2281RFQ3AA8 == null) {
        }
        CJRJarvisApplication appContext = CJRJarvisApplication.getAppContext();
        str.getClass();
        byte b10 = -1;
        switch (str.hashCode()) {
            case -1459599807:
                if (str.equals(p497q7.SFMiYa.KEY_SIGN_UP_LAST_NAME)) {
                    b10 = 0;
                }
                break;
            case -1068855134:
                if (str.equals("mobile")) {
                    b10 = 1;
                }
                break;
            case -836030906:
                if (str.equals(zkhTrzmEWKTQ.tgmbnteLng)) {
                    b10 = 2;
                }
                break;
            case 96619420:
                if (str.equals("email")) {
                    b10 = 3;
                }
                break;
            case 132835675:
                if (str.equals(lqJkkIVotwJU.vVVVWEUL)) {
                    b10 = 4;
                }
                break;
            case 802258218:
                if (str.equals(SDKConstants.KEY_SSO_TOKEN)) {
                    b10 = 5;
                }
                break;
            case 937148627:
                if (str.equals("notificationChannelId")) {
                    b10 = 6;
                }
                break;
        }
        switch (b10) {
            case 0:
                interfaceC2281RFQ3AA8.onResult(p497q7.Lx1jI.pwNLHN6(appContext));
                break;
            case 1:
                interfaceC2281RFQ3AA8.onResult(p497q7.LNd998w.fk0tr(appContext));
                break;
            case 2:
                interfaceC2281RFQ3AA8.onResult(p497q7.LNd998w.gOqrBax(appContext));
                break;
            case 3:
                interfaceC2281RFQ3AA8.onResult(p497q7.LNd998w.bsO5Vo(appContext));
                break;
            case 4:
                interfaceC2281RFQ3AA8.onResult(p497q7.Lx1jI.ax4dV(appContext));
                break;
            case 5:
                interfaceC2281RFQ3AA8.onResult(net.one97.paytm.utils.O0DWnU.oZ7qYn(appContext));
                break;
            case 6:
                interfaceC2281RFQ3AA8.onResult(ldrPnFf5());
                break;
            default:
                interfaceC2281RFQ3AA8.onResult("");
                break;
        }
    }
}
