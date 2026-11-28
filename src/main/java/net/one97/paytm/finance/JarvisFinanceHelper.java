package net.one97.paytm.finance;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import androidx.appcompat.app.AppCompatActivity;
import com.paytm.network.CJRCommonNetworkCall;
import com.paytm.network.CJRCommonNetworkCallBuilder;
import com.paytm.network.listener.PaytmCommonApiListener;
import com.paytm.network.model.NetworkCustomError;
import com.paytmbank.walletnew.provider.AddMoneyDeepLinkConstant;
import java.net.URLEncoder;
import java.util.HashMap;
import net.one97.paytm.common.entity.paymentsbank.CJRVerifyPasscodeResponse;
import net.one97.paytm.common.entity.recharge.CJRRechargePayment;
import net.one97.paytm.deeplink.RFQ3AA8;
import net.one97.paytm.gtm.GTMLoader;
import net.one97.paytm.recharge.common.utils.Qq2TyU2J;
import net.one97.paytm.utils.CPitRVD;
import net.one97.paytm.utils.UvR31Td;
import p411nc.Gyx10a;
import p411nc.JQAVH;
import p411nc.O5Z56VT6;
import p497q7.LNd998w;
import p497q7.Lx1jI;
import p524r4.HicDZW;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
public class JarvisFinanceHelper {
    private static JarvisFinanceHelper mInstance;
    private final String UTF_8 = "UTF-8";
    private FinanceAccessProviderListener financeAccessProviderListener;

    private JarvisFinanceHelper() {
    }

    private static void createInstance() {
        if (mInstance == null) {
            mInstance = new JarvisFinanceHelper();
        }
    }

    public static JarvisFinanceHelper getInstance() {
        JarvisFinanceHelper jarvisFinanceHelper = mInstance;
        if (jarvisFinanceHelper != null) {
            return jarvisFinanceHelper;
        }
        throw new RuntimeException("getInstance() called before initFinanceApp()");
    }

    public static void initFinanceApp(FinanceAccessProviderListener financeAccessProviderListener) {
        createInstance();
        getInstance().setFinanceAccessProviderListener(financeAccessProviderListener);
    }

    public boolean checkErrorCode(Context context, NetworkCustomError networkCustomError) {
        return UvR31Td.ivfTYNl(context, networkCustomError);
    }

    public FinanceAccessProviderListener getFinanceAccessProviderListener() {
        return this.financeAccessProviderListener;
    }

    public CJRVerifyPasscodeResponse getVerifyPasscodeResponseClass() {
        return new CJRVerifyPasscodeResponse();
    }

    public void handleCustomError(Activity activity, NetworkCustomError networkCustomError, String str, Bundle bundle, boolean z10) {
        UvR31Td.uTIfLNK0(activity, networkCustomError, null, null, false);
    }

    public void initPostVerifyNativePGFlow(CJRRechargePayment cJRRechargePayment, Intent intent) {
        Qq2TyU2J.osx7Pl0E(cJRRechargePayment, intent);
    }

    public String initPreVerifyNativePGFlow(String str) {
        return Qq2TyU2J.dUI84(str);
    }

    public View onTransactionComplete(Context context, String str) {
        Gyx10a gyx10aEszJ2B0a = RFQ3AA8.ivfTYNl() ? JQAVH.eszJ2B0a() : null;
        if (gyx10aEszJ2B0a == null) {
            return new View(context);
        }
        gyx10aEszJ2B0a.unpHX((AppCompatActivity) context);
        gyx10aEszJ2B0a.k85yoboL(new O5Z56VT6.MY3jR().eszJ2B0a(), null);
        return new View(context);
    }

    public void openPassbook(Context context, String str) {
        p745yi.MY3jR.aXYSYCVY(context, AddMoneyDeepLinkConstant.DL_OPEN_PB_WALLET);
    }

    public void setFinanceAccessProviderListener(FinanceAccessProviderListener financeAccessProviderListener) {
        getInstance().financeAccessProviderListener = financeAccessProviderListener;
    }

    public void setUserPreference(String str, Context context, PaytmCommonApiListener paytmCommonApiListener) {
        UvR31Td.n84TFkA9(str, context, paytmCommonApiListener);
    }

    public void showSessionTimeoutAlert(Activity activity, String str, Bundle bundle, NetworkCustomError networkCustomError) {
        UvR31Td.eTQUrp(activity, str, bundle, networkCustomError);
    }

    public void verifyPasscode(Context context, String str, PaytmCommonApiListener paytmCommonApiListener) {
        try {
            HashMap map = new HashMap();
            map.put("screen_name", getClass().getSimpleName());
            String strAXYSYCVY = R7.MY3jR.aXYSYCVY(GTMLoader.pGHyP().mO2eijT("pb_rsa_key"), str);
            HashMap map2 = new HashMap();
            map2.put("Authorization", Lx1jI.m7KrVcu());
            map2.put("Content-Type", "application/x-www-form-urlencoded");
            map2.put("session_token", LNd998w.d3penA(context));
            new CJRCommonNetworkCallBuilder().setUserFacing(CJRCommonNetworkCall.UserFacing.SILENT).setScreenName("AutoSubscriptionUtil").setContext(context).setVerticalId(CJRCommonNetworkCall.VerticalId.GOLD).setType(CJRCommonNetworkCall.MethodType.POST).setUrl(Lx1jI.aXYSYCVY(context, GTMLoader.pGHyP().lAA5v0F())).setPath(null).setRequestHeaders(map2).setRequestQueryParamsMap(map).setRequestBody("grant_type=" + URLEncoder.encode("password", "UTF-8") + "&login_id=" + URLEncoder.encode(CPitRVD.eszJ2B0a(context.getApplicationContext()).bsO5Vo("mobile", "", false), "UTF-8") + "&login_secret=" + URLEncoder.encode(strAXYSYCVY, "UTF-8") + "&scope=" + URLEncoder.encode("bank_txn", "UTF-8") + "&login_id_type=" + URLEncoder.encode(HicDZW.KEY_PHONE, "UTF-8") + "&login_secret_type=" + URLEncoder.encode("passcode", "UTF-8")).setModel(getInstance().getVerifyPasscodeResponseClass()).setPaytmCommonApiListener(paytmCommonApiListener).build().performNetworkRequest();
        } catch (Exception e10) {
            e10.getMessage();
        }
    }
}
