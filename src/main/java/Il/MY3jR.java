package Il;

import Ml.JQAVH;
import android.content.Context;
import android.net.Uri;
import android.text.TextUtils;
import android.webkit.URLUtil;
import com.paytm.network.CJRCommonNetworkCall;
import java.net.URL;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedList;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import net.one97.paytm.common.entity.CJRPGToken;
import net.one97.paytm.common.entity.CJRPGTokenList;
import net.one97.paytm.common.entity.CJRRechargeCart;
import net.one97.paytm.common.entity.recharge.CJRFrequentOrderList;
import net.one97.paytm.common.entity.recharge.CJRRechargePayment;
import net.one97.paytm.controller.RiskInformationController;
import net.one97.paytm.recharge.common.utils.AL02fFI;
import net.one97.paytm.recharge.common.utils.BgOcqi;
import net.one97.paytm.recharge.common.utils.CWlPQz9u;
import net.one97.paytm.recharge.common.utils.QChIE25g;
import net.one97.paytm.recharge.common.utils.Qq2TyU2J;
import net.one97.paytm.recharge.common.utils.UvR31Td;
import net.one97.paytm.recharge.common.utils.ZQB7k;
import net.one97.paytm.recharge.di.helper.CJRRechargeUtilities;
import net.one97.paytm.recharge.di.helper.GTMLoader;
import net.one97.paytm.recharge.model.automatic.CJRAutomaticSubscriptionCheckModel;
import org.json.JSONException;
import org.json.JSONObject;
import p497q7.Bv3FS;
import p497q7.Lx1jI;
import p497q7.SFMiYa;
import p497q7.VVpVRy;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
public abstract class MY3jR implements LNd998w {
    public static final C0083MY3jR vo5p9AUA = new C0083MY3jR(null);
    public Context njNibPNp;

    /* JADX INFO: renamed from: Il.MY3jR$MY3jR, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Obfuscated */
    public static final class C0083MY3jR {
        public /* synthetic */ C0083MY3jR(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public C0083MY3jR() {
        }
    }

    public MY3jR(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.njNibPNp = context;
    }

    @Override // Il.LNd998w
    public void dUI84(String tag, String walletToken, JQAVH responseListener, String str, String str2, boolean z10, JSONObject jsonCart, boolean z11, String str3, Object obj) throws JSONException {
        p451om.LNd998w lNd998wRjljd6i;
        String str4;
        p451om.LNd998w lNd998wRjljd6i2;
        JSONObject jSONObject;
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(walletToken, "walletToken");
        Intrinsics.checkNotNullParameter(responseListener, "responseListener");
        Intrinsics.checkNotNullParameter(jsonCart, "jsonCart");
        BgOcqi.eszJ2B0a.eszJ2B0a(tag, obj);
        HashMap map = new HashMap();
        map.put("Content-Type", "application/json");
        map.put(SFMiYa.KEY_WALLET_TOKEN, walletToken);
        map.put("sso_token", VVpVRy.zDWsfFRp(this.njNibPNp));
        if (!TextUtils.isEmpty(str3)) {
            Intrinsics.checkNotNull(str3);
            map.put("risk_extended_info", str3);
        }
        RiskInformationController.aXYSYCVY().eszJ2B0a();
        String strZPJpxWz = GTMLoader.eszJ2B0a.zPJpxWz(jsonCart);
        if (!URLUtil.isValidUrl(strZPJpxWz)) {
            if ((obj instanceof p451om.AAnYcst) && (lNd998wRjljd6i = ((p451om.AAnYcst) obj).rjljd6i()) != null) {
                lNd998wRjljd6i.q1ORKN("INVALID_URL");
            }
            responseListener.pz7TsV(tag, 0, null, new QChIE25g(), obj);
            return;
        }
        String strELbhX59K = Lx1jI.eLbhX59K(this.njNibPNp, strZPJpxWz);
        if (ZQB7k.eszJ2B0a.rtsRj(this.njNibPNp)) {
            strELbhX59K = strELbhX59K + "&is_reseller=1";
        }
        String str5 = strELbhX59K + "&platform_info=v1";
        String strBzHsCEa = Lx1jI.bzHsCEa();
        if (Uri.parse(str5).getQuery() != null) {
            str4 = str5 + "&client_id=" + strBzHsCEa;
        } else {
            str4 = str5 + "?client_id=" + strBzHsCEa;
        }
        if (z11) {
            str4 = str4 + "&withdraw=1";
        }
        String strJAMNa31d = Lx1jI.jAMNa31d(str4, "POST");
        Object obj2 = jsonCart.getJSONArray("cart_items").get(0);
        JSONObject jSONObject2 = obj2 instanceof JSONObject ? (JSONObject) obj2 : null;
        String strDUI84 = (jSONObject2 == null || !jSONObject2.has("configuration") || jSONObject2 == null || (jSONObject = jSONObject2.getJSONObject("configuration")) == null || !jSONObject.has("PnS")) ? Qq2TyU2J.dUI84(strJAMNa31d) : Qq2TyU2J.ivfTYNl(strJAMNa31d);
        Lx1jI.cSLNcU("S-URL", strDUI84 + "json cart item " + jsonCart);
        if (!Lx1jI.eGN7m5(this.njNibPNp)) {
            if ((obj instanceof p451om.AAnYcst) && (lNd998wRjljd6i2 = ((p451om.AAnYcst) obj).rjljd6i()) != null) {
                lNd998wRjljd6i2.q1ORKN("NO_CONNECTION");
            }
            responseListener.pz7TsV(tag, 0, null, new UvR31Td(false, 1, null), obj);
            return;
        }
        Nl.RFQ3AA8 rfq3aa8 = new Nl.RFQ3AA8(tag, strDUI84, responseListener, new CJRRechargePayment(), null, map, jsonCart.toString(), obj);
        String VOLLEY_REQ_TAG = AL02fFI.eszJ2B0a;
        Intrinsics.checkNotNullExpressionValue(VOLLEY_REQ_TAG, "VOLLEY_REQ_TAG");
        rfq3aa8.dUI84(VOLLEY_REQ_TAG);
        Nl.LNd998w.zDWsfFRp(this.njNibPNp).eszJ2B0a(rfq3aa8);
    }

    @Override // Il.LNd998w
    public void eLbhX59K(String tag, JQAVH responseListener, Object obj) {
        p451om.LNd998w lNd998wRjljd6i;
        p451om.LNd998w lNd998wRjljd6i2;
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(responseListener, "responseListener");
        BgOcqi.eszJ2B0a.eszJ2B0a(tag, obj);
        String strZDWsfFRp = VVpVRy.zDWsfFRp(this.njNibPNp);
        if (TextUtils.isEmpty(strZDWsfFRp)) {
            return;
        }
        GTMLoader gTMLoader = GTMLoader.eszJ2B0a;
        String strSMxPLer = gTMLoader.sMxPLer();
        if (TextUtils.isEmpty(strSMxPLer) || !URLUtil.isValidUrl(strSMxPLer)) {
            CJRRechargeUtilities.INSTANCE.debugLog(MY3jR.class.getSimpleName() + " getFrequentOrders() InvalidUrlError");
            if ((obj instanceof p451om.AAnYcst) && (lNd998wRjljd6i = ((p451om.AAnYcst) obj).rjljd6i()) != null) {
                lNd998wRjljd6i.q1ORKN("INVALID_URL");
            }
            responseListener.pz7TsV(tag, 0, null, new QChIE25g(), obj);
            return;
        }
        if (strSMxPLer == null) {
            strSMxPLer = "";
        }
        StringBuilder sb2 = new StringBuilder(strSMxPLer);
        if (StringsKt.contains$default((CharSequence) sb2, (CharSequence) "?", false, 2, (Object) null)) {
            String strELbhX59K = Bv3FS.eLbhX59K(this.njNibPNp, false);
            Intrinsics.checkNotNull(strELbhX59K);
            if (StringsKt.contains$default((CharSequence) strELbhX59K, (CharSequence) "?", false, 2, (Object) null)) {
                Intrinsics.checkNotNull(strELbhX59K);
                strELbhX59K = StringsKt.replace$default(strELbhX59K, "?", "&", false, 4, (Object) null);
            }
            sb2.append(strELbhX59K);
        } else {
            sb2.append(Bv3FS.eLbhX59K(this.njNibPNp, false));
        }
        HashMap map = new HashMap();
        map.put("sso_token", strZDWsfFRp);
        map.put("Content-Type", "application/json");
        if (Lx1jI.eGN7m5(this.njNibPNp)) {
            CJRRechargeUtilities.INSTANCE.debugLog(MY3jR.class.getSimpleName() + " getFrequentOrders()");
            Nl.LNd998w.zDWsfFRp(this.njNibPNp).eszJ2B0a(new Nl.AAnYcst(tag, sb2.toString(), responseListener, new CJRFrequentOrderList(), map, obj, gTMLoader.mK94T(), 0));
            return;
        }
        CJRRechargeUtilities.INSTANCE.debugLog(MY3jR.class.getSimpleName() + " getFrequentOrders() NetworkError");
        if ((obj instanceof p451om.AAnYcst) && (lNd998wRjljd6i2 = ((p451om.AAnYcst) obj).rjljd6i()) != null) {
            lNd998wRjljd6i2.q1ORKN("NO_CONNECTION");
        }
        responseListener.pz7TsV(tag, 0, null, new UvR31Td(false, 1, null), obj);
    }

    @Override // Il.LNd998w
    public void eszJ2B0a(String tag, JQAVH responseListener, Object obj) {
        p451om.LNd998w lNd998wRjljd6i;
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(responseListener, "responseListener");
        CWlPQz9u.MY3jR mY3jR = CWlPQz9u.eszJ2B0a;
        Context applicationContext = this.njNibPNp.getApplicationContext();
        Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
        mY3jR.aXYSYCVY(applicationContext).bsO5Vo("sso_token=", "", true);
        BgOcqi.eszJ2B0a.eszJ2B0a(tag, obj);
        boolean z10 = obj instanceof p451om.AAnYcst;
        if (z10) {
            ((p451om.AAnYcst) obj).c1pvtY(GTMLoader.eszJ2B0a.eLbhX59K());
        }
        if (rjljd6i()) {
            responseListener.sisiEl(tag, oZ7qYn(), obj);
            return;
        }
        if (Lx1jI.eGN7m5(this.njNibPNp)) {
            CJRRechargeUtilities.INSTANCE.fetchWalletToken(this.njNibPNp, new Ml.MY3jR(responseListener, tag));
            return;
        }
        if (z10 && (lNd998wRjljd6i = ((p451om.AAnYcst) obj).rjljd6i()) != null) {
            lNd998wRjljd6i.q1ORKN("NO_CONNECTION");
        }
        responseListener.pz7TsV(tag, 0, null, new UvR31Td(false, 1, null), obj);
    }

    @Override // Il.LNd998w
    public void ivfTYNl(String tag, JQAVH responseListener, String rechargeNumber, Object obj) {
        LinkedList linkedListDUI84;
        p451om.LNd998w lNd998wRjljd6i;
        p451om.LNd998w lNd998wRjljd6i2;
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(responseListener, "responseListener");
        Intrinsics.checkNotNullParameter(rechargeNumber, "rechargeNumber");
        BgOcqi.eszJ2B0a.eszJ2B0a(tag, obj);
        String strZDWsfFRp = VVpVRy.zDWsfFRp(this.njNibPNp);
        CWlPQz9u.MY3jR mY3jR = CWlPQz9u.eszJ2B0a;
        Context applicationContext = this.njNibPNp.getApplicationContext();
        Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
        C6.AAnYcst aAnYcstAXYSYCVY = mY3jR.aXYSYCVY(applicationContext);
        String CUSTOMER_ID_SMS = SFMiYa.CUSTOMER_ID_SMS;
        Intrinsics.checkNotNullExpressionValue(CUSTOMER_ID_SMS, "CUSTOMER_ID_SMS");
        String strBsO5Vo = aAnYcstAXYSYCVY.bsO5Vo(CUSTOMER_ID_SMS, "", true);
        if (TextUtils.isEmpty(strZDWsfFRp) || TextUtils.isEmpty(strBsO5Vo)) {
            if (obj instanceof p451om.AAnYcst) {
                p451om.AAnYcst aAnYcst = (p451om.AAnYcst) obj;
                p451om.LNd998w lNd998wRjljd6i3 = aAnYcst.rjljd6i();
                if (lNd998wRjljd6i3 != null && (linkedListDUI84 = lNd998wRjljd6i3.dUI84()) != null) {
                    linkedListDUI84.push("TOKEN is EMPTY: " + TextUtils.isEmpty(strZDWsfFRp) + " or CustID is EMPTY: " + TextUtils.isEmpty(strBsO5Vo));
                }
                ZQB7k.eszJ2B0a.eTQUrp(aAnYcst);
                return;
            }
            return;
        }
        String strHtsFy = GTMLoader.eszJ2B0a.htsFy();
        if (!URLUtil.isValidUrl(strHtsFy)) {
            if ((obj instanceof p451om.AAnYcst) && (lNd998wRjljd6i = ((p451om.AAnYcst) obj).rjljd6i()) != null) {
                lNd998wRjljd6i.q1ORKN("INVALID_URL");
            }
            responseListener.pz7TsV(tag, 0, null, new QChIE25g(), obj);
            return;
        }
        String strELbhX59K = Lx1jI.eLbhX59K(this.njNibPNp, (strHtsFy + "?cust_id=" + strBsO5Vo) + "&rech_num=" + rechargeNumber);
        HashMap map = new HashMap();
        map.put("sso_token", strZDWsfFRp);
        if (Lx1jI.eGN7m5(this.njNibPNp)) {
            Nl.LNd998w.zDWsfFRp(this.njNibPNp).eszJ2B0a(new Nl.AAnYcst(tag, strELbhX59K, responseListener, new CJRAutomaticSubscriptionCheckModel(), map, obj));
            return;
        }
        if ((obj instanceof p451om.AAnYcst) && (lNd998wRjljd6i2 = ((p451om.AAnYcst) obj).rjljd6i()) != null) {
            lNd998wRjljd6i2.q1ORKN("NO_CONNECTION");
        }
        responseListener.pz7TsV(tag, 0, null, new UvR31Td(false, 1, null), obj);
    }

    public final CJRPGTokenList oZ7qYn() {
        CJRPGToken cJRPGToken = new CJRPGToken();
        CJRRechargeUtilities cJRRechargeUtilities = CJRRechargeUtilities.INSTANCE;
        cJRPGToken.setToken(cJRRechargeUtilities.getWalletSSOToken(this.njNibPNp));
        cJRPGToken.setExpires(cJRRechargeUtilities.getWalletTokenExpireTime(this.njNibPNp));
        cJRPGToken.setScopes("wallet");
        cJRPGToken.setResourceOwnerId(cJRRechargeUtilities.getResourceId(this.njNibPNp));
        ArrayList<CJRPGToken> arrayList = new ArrayList<>();
        arrayList.add(cJRPGToken);
        CJRPGTokenList cJRPGTokenList = new CJRPGTokenList();
        cJRPGTokenList.setPGTokenList(arrayList);
        return cJRPGTokenList;
    }

    public final Context osx7Pl0E() {
        return this.njNibPNp;
    }

    public final boolean rjljd6i() {
        CJRRechargeUtilities cJRRechargeUtilities = CJRRechargeUtilities.INSTANCE;
        if (TextUtils.isEmpty(cJRRechargeUtilities.getWalletSSOToken(this.njNibPNp))) {
            return false;
        }
        return System.currentTimeMillis() < cJRRechargeUtilities.getWalletTokenExpireTime(this.njNibPNp);
    }

    @Override // Il.LNd998w
    public void zDWsfFRp(String tag, JQAVH responseListener, JSONObject jsonCart, String screenName, CJRCommonNetworkCall.UserFacing userFacing, Object obj, int i10, boolean z10) throws JSONException {
        p451om.LNd998w lNd998wRjljd6i;
        p451om.LNd998w lNd998wRjljd6i2;
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(responseListener, "responseListener");
        Intrinsics.checkNotNullParameter(jsonCart, "jsonCart");
        Intrinsics.checkNotNullParameter(screenName, "screenName");
        Intrinsics.checkNotNullParameter(userFacing, "userFacing");
        HashMap map = new HashMap();
        map.put("Content-Type", "application/json");
        HashMap mapOsx7Pl0E = Lx1jI.osx7Pl0E(map, this.njNibPNp);
        ZQB7k zQB7k = ZQB7k.eszJ2B0a;
        String strRjljd6i = zQB7k.rjljd6i(jsonCart);
        String strQLLw0g = GTMLoader.eszJ2B0a.qLLw0g(strRjljd6i);
        BgOcqi.eszJ2B0a.eszJ2B0a(tag, obj);
        if (!URLUtil.isValidUrl(strQLLw0g)) {
            if ((obj instanceof p451om.AAnYcst) && (lNd998wRjljd6i = ((p451om.AAnYcst) obj).rjljd6i()) != null) {
                lNd998wRjljd6i.q1ORKN("INVALID_URL");
            }
            responseListener.pz7TsV(tag, 0, null, new QChIE25g(), obj);
            return;
        }
        if (z10) {
            strQLLw0g = AL02fFI.eszJ2B0a(strRjljd6i, strQLLw0g);
        }
        String strELbhX59K = Lx1jI.eLbhX59K(this.njNibPNp, AL02fFI.aXYSYCVY(strQLLw0g));
        if (zQB7k.rtsRj(this.njNibPNp)) {
            strELbhX59K = strELbhX59K + "&is_reseller=1";
        }
        if (ZQB7k.oyaOvpOs(this.njNibPNp, strRjljd6i)) {
            try {
                strELbhX59K = new URL(Uri.parse(strELbhX59K).buildUpon().appendQueryParameter("payment_info_version", "2").build().toString()).toString();
            } catch (Exception unused) {
            }
            if (ZQB7k.jAM6dcNA(this.njNibPNp)) {
                strELbhX59K = strELbhX59K + "&show_bank_offers=1";
            }
        }
        String str = strELbhX59K;
        if (!Lx1jI.eGN7m5(this.njNibPNp)) {
            if ((obj instanceof p451om.AAnYcst) && (lNd998wRjljd6i2 = ((p451om.AAnYcst) obj).rjljd6i()) != null) {
                lNd998wRjljd6i2.q1ORKN("NO_CONNECTION");
            }
            responseListener.pz7TsV(tag, 0, null, new UvR31Td(false, 1, null), obj);
            return;
        }
        Nl.RFQ3AA8 rfq3aa8 = new Nl.RFQ3AA8(tag, str, responseListener, new CJRRechargeCart(), null, mapOsx7Pl0E, jsonCart.toString(), CJRCommonNetworkCall.MethodType.POST, CJRCommonNetworkCall.VerticalId.RECHARGES, userFacing, screenName, null, obj, 0, i10, 10240, null);
        String VOLLEY_REQ_TAG = AL02fFI.eszJ2B0a;
        Intrinsics.checkNotNullExpressionValue(VOLLEY_REQ_TAG, "VOLLEY_REQ_TAG");
        rfq3aa8.dUI84(VOLLEY_REQ_TAG);
        Nl.LNd998w.zDWsfFRp(this.njNibPNp).eszJ2B0a(rfq3aa8);
    }
}
