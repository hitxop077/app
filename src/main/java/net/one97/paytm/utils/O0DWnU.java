package net.one97.paytm.utils;

import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.text.TextUtils;
import com.paytm.network.CJRCommonNetworkCall;
import com.paytm.network.listener.PaytmCommonApiListener;
import com.paytm.network.model.NetworkCustomError;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import net.one97.paytm.R;
import net.one97.paytm.app.CJRJarvisApplication;
import net.one97.paytm.common.entity.CJRPGToken;
import net.one97.paytm.common.entity.CJRPGTokenList;
import net.one97.paytm.common.entity.recharge.CJRRechargePayment;
import net.one97.paytm.gtm.GTMLoader;
import net.one97.paytm.moneytransfer.MoneyTransferImplProvider;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.paytm.nativesdk.DirectPaymentBL;
import net.one97.paytm.nativesdk.PaytmSDK;
import net.one97.paytm.nativesdk.Utils.FetchOptionsRequest;
import net.one97.paytm.nativesdk.Utils.FetchPayOptionsListener;
import net.one97.paytm.nativesdk.Utils.Server;
import net.one97.paytm.oauth.OauthModule;
import net.one97.paytm.pluginupi.common.gtm.UpiGTMLoader;
import net.one97.paytm.pps.PpsImplProvider;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public abstract class O0DWnU {
    public static String eszJ2B0a = "wallet";

    /* JADX INFO: compiled from: Obfuscated */
    public class MY3jR implements rk.W7Cnq5.XbU7b {
        public final /* synthetic */ Context njNibPNp;

        public MY3jR(Context context) {
            this.njNibPNp = context;
        }

        @Override // rk.W7Cnq5.XbU7b
        public void onServiceConnected() {
            MoneyTransferImplProvider moneyTransferImplProviderEszJ2B0a;
            try {
                if (!net.one97.paytm.pluginupi.common.utils.ECK8f.eszJ2B0a.zDWsfFRp(this.njNibPNp, "lite_bal_warmup") || (moneyTransferImplProviderEszJ2B0a = MoneyTransferImplProvider.INSTANCE.eszJ2B0a()) == null) {
                    return;
                }
                moneyTransferImplProviderEszJ2B0a.nZaGFW();
            } catch (Exception unused) {
            }
        }

        @Override // rk.W7Cnq5.XbU7b
        public void onServiceDisconnected() {
            PGzD6265.eImdmIyv(CJRJarvisApplication.class.getSimpleName(), "initNpciLibrary", new Throwable("NPCI :serviceDisconnected"));
        }
    }

    public static void aXYSYCVY(Context context, CJRRechargePayment cJRRechargePayment, FetchPayOptionsListener fetchPayOptionsListener) {
        HashMap<String, Object> map = new HashMap<>();
        map.put(SDKConstants.PG_KEY_APP_BASEURL, GTMLoader.pGHyP().kHUok5hr(SDKConstants.PG_KEY_APP_BASEURL, SDKConstants.PG_SECUREGW_BASE_URL));
        map.put(SDKConstants.GTM_PAY_ASSIST_CLIENT_ID, GTMLoader.pGHyP().kHUok5hr(SDKConstants.GTM_PAY_ASSIST_CLIENT_ID, ""));
        map.put(SDKConstants.GTM_PAY_ASSIST_SECRET_KEY, GTMLoader.pGHyP().kHUok5hr(SDKConstants.GTM_PAY_ASSIST_SECRET_KEY, ""));
        DirectPaymentBL.getInstance().setGTMStringValues(map);
        PaytmSDK.setServer(p480pl.MY3jR.mTWLV() ? Server.STAGING : Server.PRODUCTION);
        new FetchOptionsRequest(context, cJRRechargePayment.getMID(), cJRRechargePayment.getOrderId(), cJRRechargePayment.getmTxnToken(), fetchPayOptionsListener).executeRequest();
    }

    public static void bsO5Vo(long j10) {
        CPitRVD.eszJ2B0a(CJRJarvisApplication.getAppContext()).nyeBEo("wallet_token_expire=", j10, false);
    }

    public static String dUI84(Context context) {
        String strBsO5Vo = CPitRVD.aXYSYCVY(context.getApplicationContext()).bsO5Vo("resId", "", true);
        if (strBsO5Vo.equals("")) {
            return null;
        }
        return strBsO5Vo;
    }

    public static String eLbhX59K(Context context) {
        String strBsO5Vo = CPitRVD.eszJ2B0a(context.getApplicationContext()).bsO5Vo("cart_id", "", false);
        if (strBsO5Vo.equals("")) {
            return null;
        }
        return strBsO5Vo;
    }

    public static void eszJ2B0a(Context context) {
        C6.AAnYcst aAnYcstAXYSYCVY = CPitRVD.aXYSYCVY(context.getApplicationContext());
        aAnYcstAXYSYCVY.wtGiK9b(p497q7.SFMiYa.USER_NAME, "", true);
        aAnYcstAXYSYCVY.wtGiK9b("city_name", "", true);
        aAnYcstAXYSYCVY.wtGiK9b("pincode", "", true);
        aAnYcstAXYSYCVY.wtGiK9b(p497q7.SFMiYa.DELIVERY_ADDRESS_ID, "", true);
        aAnYcstAXYSYCVY.wtGiK9b(p497q7.SFMiYa.DELIVERY_ADDRESS_1, "", true);
        aAnYcstAXYSYCVY.wtGiK9b(p497q7.SFMiYa.DELIVERY_ADDRESS_2, "", true);
        aAnYcstAXYSYCVY.wtGiK9b(p497q7.SFMiYa.DELIVERY_MOBILE, "", true);
        aAnYcstAXYSYCVY.wtGiK9b(p497q7.SFMiYa.DELIVERY_ADDRESS_STATE, "", true);
    }

    public static Map ivfTYNl(Context context) {
        HashMap map = new HashMap();
        map.put("Content-Type", "application/json");
        map.put("Accept", "application/json");
        map.put(p497q7.SFMiYa.VERIFICATION_TYPE, "oauth_token");
        map.put("data", oZ7qYn(context));
        map.put("Authorization", p497q7.Lx1jI.m7KrVcu());
        return map;
    }

    public static void jAM6dcNA(Context context, String str) {
        CPitRVD.aXYSYCVY(context.getApplicationContext()).wtGiK9b("order_total", str, true);
    }

    public static void mTWLV(Context context, String str) {
        CPitRVD.eszJ2B0a(context.getApplicationContext()).wtGiK9b("cart_id", str, false);
    }

    public static void n84TFkA9(String str) {
        CPitRVD.eszJ2B0a(CJRJarvisApplication.getAppContext()).wtGiK9b("wallet_sso_token=", str, false);
    }

    public static String oZ7qYn(Context context) {
        String strBsO5Vo = CPitRVD.eszJ2B0a(context.getApplicationContext()).bsO5Vo("sso_token=", "", false);
        if (strBsO5Vo.equals("")) {
            return null;
        }
        return strBsO5Vo;
    }

    public static String osx7Pl0E(CJRPGTokenList cJRPGTokenList) {
        long expires;
        ArrayList<CJRPGToken> pGTokenList = cJRPGTokenList.getPGTokenList();
        String token = null;
        if (pGTokenList == null) {
            return null;
        }
        int size = pGTokenList.size();
        String resourceOwnerId = null;
        for (int i10 = 0; i10 < size; i10++) {
            CJRPGToken cJRPGToken = pGTokenList.get(i10);
            String[] strArrSplit = cJRPGToken.getScopes().split(",");
            int length = strArrSplit.length;
            for (int i11 = 0; i11 < length; i11++) {
                if (!TextUtils.isEmpty(strArrSplit[i11]) && strArrSplit[i11].equalsIgnoreCase(eszJ2B0a)) {
                    token = cJRPGToken.getToken();
                    expires = cJRPGToken.getExpires();
                    bsO5Vo(expires);
                    n84TFkA9(token);
                    oyaOvpOs(resourceOwnerId);
                    return token;
                }
            }
            if (resourceOwnerId == null) {
                resourceOwnerId = cJRPGToken.getResourceOwnerId();
            }
        }
        expires = 0;
        bsO5Vo(expires);
        n84TFkA9(token);
        oyaOvpOs(resourceOwnerId);
        return token;
    }

    public static void oyaOvpOs(String str) {
        CPitRVD.aXYSYCVY(CJRJarvisApplication.getAppContext()).wtGiK9b("resource_owner_id", str, true);
    }

    public static long q1ORKN(Context context) {
        return CPitRVD.eszJ2B0a(context).rtsRj("wallet_token_expire=", 0L, false);
    }

    public static void qLLw0g(Context context, PaytmCommonApiListener paytmCommonApiListener, CJRCommonNetworkCall.VerticalId verticalId) {
        if (!(context instanceof Application)) {
            throw new IllegalArgumentException("Application context not found");
        }
        if (verticalId == null) {
            verticalId = CJRCommonNetworkCall.VerticalId.OAUTH;
        }
        if (p497q7.LNd998w.dhljW(context)) {
            OauthModule.qLLw0g(paytmCommonApiListener, verticalId.name());
        } else {
            paytmCommonApiListener.handleErrorCode(-1, new CJRPGTokenList(), new NetworkCustomError());
        }
    }

    public static void rJCQt16(String str) {
        CPitRVD.eszJ2B0a(CJRJarvisApplication.getAppContext()).wtGiK9b(p497q7.SFMiYa.ENCRYPTED_SSO_TOKEN, str, false);
    }

    public static String rjljd6i(Context context) {
        String strBsO5Vo = CPitRVD.eszJ2B0a(context).bsO5Vo("wallet_sso_token=", "", false);
        if ("".equals(strBsO5Vo)) {
            return null;
        }
        return strBsO5Vo;
    }

    public static void rtsRj(String str) {
        CPitRVD.aXYSYCVY(CJRJarvisApplication.getAppContext()).wtGiK9b("resId", str, true);
    }

    public static void sMxPLer(Context context) {
        if (net.one97.paytm.upi.QChIE25g.zPJpxWz()) {
            return;
        }
        uYRSwDm(context);
    }

    public static void uTIfLNK0(Context context) {
        p539rk.W7Cnq5.rJCQt16(context, new MY3jR(context));
    }

    public static void uYRSwDm(Context context) {
        net.one97.paytm.upi.PGzD6265 pGzD6265 = new net.one97.paytm.upi.PGzD6265();
        net.one97.paytm.upi.QChIE25g.osx7Pl0E(context, pGzD6265);
        net.one97.paytm.upi.QChIE25g qChIE25gZDWsfFRp = net.one97.paytm.upi.QChIE25g.zDWsfFRp();
        qChIE25gZDWsfFRp.uTIfLNK0(false);
        qChIE25gZDWsfFRp.qLLw0g(p480pl.MY3jR.eLbhX59K());
        qChIE25gZDWsfFRp.q1ORKN(pGzD6265);
        UpiGTMLoader.pv6OM().aunfN(pGzD6265);
        uTIfLNK0(context);
        MoneyTransferImplProvider.cn2fu();
        PpsImplProvider.initialize();
        p471pc.MY3jR.eszJ2B0a();
    }

    public static void yxejkub(Context context, int i10) {
        CPitRVD.eszJ2B0a(context.getApplicationContext()).eTQUrp("cart_item_qty", i10, false);
    }

    public static Map zDWsfFRp(Context context) {
        HashMap map = new HashMap();
        map.put("Content-Type", "application/json");
        map.put("Accept", "application/json");
        map.put("client_id", p497q7.Lx1jI.bzHsCEa());
        map.put("client_secret", p497q7.Lx1jI.jNLC3lHE());
        map.put("session_token", oZ7qYn(context));
        map.put("Authorization", p497q7.Lx1jI.m7KrVcu());
        if (eLbhX59K(context) != null) {
            map.put("cart_id", eLbhX59K(context));
        }
        return map;
    }

    public static void zPJpxWz(Activity activity, PaytmCommonApiListener paytmCommonApiListener, CJRCommonNetworkCall.VerticalId verticalId) {
        if (verticalId == null) {
            verticalId = CJRCommonNetworkCall.VerticalId.OAUTH;
        }
        if (activity == null || activity.isFinishing()) {
            return;
        }
        if (p497q7.LNd998w.dhljW(activity.getApplicationContext())) {
            OauthModule.qLLw0g(paytmCommonApiListener, verticalId.name());
        } else {
            p497q7.Lx1jI.iu8f9oI(activity, activity.getApplication().getResources().getString(R.string.no_connection), activity.getApplication().getResources().getString(R.string.no_internet));
        }
    }
}
