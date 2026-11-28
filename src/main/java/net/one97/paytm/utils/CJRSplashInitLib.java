package net.one97.paytm.utils;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.database.Cursor;
import android.net.Uri;
import android.os.AsyncTask;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.text.TextUtils;
import com.paytm.android.chat.managers.connectivity.EK.lLImZ;
import com.paytm.network.CJRCommonNetworkCall;
import com.paytmbank.walletnew.utilitycommon.GAConstants;
import java.text.DecimalFormat;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Date;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import java.util.regex.Pattern;
import net.one97.paytm.AJRRechargePaymentActivity;
import net.one97.paytm.app.CJRJarvisApplication;
import net.one97.paytm.auth.activity.AJRAuthActivity;
import net.one97.paytm.common.entity.RiskAnalysis.Contact;
import net.one97.paytm.common.entity.chat.sourcetracker.MPCChatSourceTracker;
import net.one97.paytm.common.entity.shopping.CJRHomePageItem;
import net.one97.paytm.deeplink.ChatDeepLinkHandler;
import net.one97.paytm.gtm.GTMLoader;
import net.one97.paytm.moneytransfer.eas.view.activity.MTEnterAmountActivity;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.paytm.nativesdk.Utils.AnalyticsEventUtils;
import net.one97.paytm.pluginupi.common.model.transaction.ExtraDataPlugin;
import net.one97.paytm.scanner.activity.PaySendActivityV2;
import net.one97.paytm.scanner.utils.ScanNPayPaymentsConstants;
import net.one97.paytm.upi.transaction.common.models.payment.PaymentBaseClass;
import net.one97.paytm.upi.transaction.common.models.payment.PaymentData;
import net.one97.paytm.upi.transaction.common.models.payment.ReceiverData;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes2.dex */
public class CJRSplashInitLib {
    private static CJRSplashInitLib INSTANCE = null;
    public static final int MERCHANT_PAYENT_P2BSCREEN = 2;
    public static final int MERCHANT_PAYENT_P2PSCREEN = 1;
    public static final String NATIVE_SDK_FOR_MERCHANT_AMOUNT = "nativeSdkForMerchantAmount";
    public static final int NATIVE_SDK_INVALID_INPUT_PARAMETERS = 100;
    public static final int PAY_WITH_DEEPLINK_SIGN_IN = 50000;
    private static final long SEVEN_DAY = TimeUnit.DAYS.toMillis(7);
    public static final int SPLASH_PAYWITH_NATIVE_SDK_REQUEST = 50003;
    public static final int SPLASH_PAYWITH_PAYTM_REQUEST = 50002;
    public static final int SPLASH_PAYWITH_PAYTM_SIGN_IN = 50001;
    private static final String TAG = "CJRSplashInitLib";
    private boolean isNativeSdkAppInvoke;
    net.one97.paytm.landingpage.utils.W7Cnq5 mSplashUtils = null;
    private boolean isLibInitialized = false;

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes6.dex */
    public class AAnYcst implements Runnable {
        public Activity njNibPNp;
        public Intent vo5p9AUA;

        public AAnYcst(Activity activity, Intent intent) {
            this.njNibPNp = activity;
            this.vo5p9AUA = intent;
        }

        @Override // java.lang.Runnable
        public void run() {
            CJRSplashInitLib.this.mSplashUtils = new net.one97.paytm.landingpage.utils.W7Cnq5(this.njNibPNp);
            CJRSplashInitLib.this.removeSharedPreferenceValue(this.njNibPNp);
            net.one97.paytm.gtm.LNd998w.ax4dV(this.njNibPNp.getApplicationContext(), this.vo5p9AUA);
            CJRSplashInitLib.this.userFrequency(this.njNibPNp);
            CJRJarvisApplication.getAppContext().setPopUpMessageShownonGrid(false);
            CJRJarvisApplication.getAppContext().setPopUpMessageShown(false);
            CJRJarvisApplication.getAppContext().setPopUpMessageShownonOrderDetail(false);
            CJRSplashInitLib.this.setCallIntoRisk();
            CJRSplashInitLib.this.sendGAEventForAppLaunchFromSmartNotification(this.njNibPNp, this.vo5p9AUA);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes6.dex */
    public class MY3jR implements Runnable {
        public Activity njNibPNp;
        public Intent vo5p9AUA;

        public MY3jR(Activity activity, Intent intent) {
            this.njNibPNp = activity;
            this.vo5p9AUA = intent;
        }

        @Override // java.lang.Runnable
        public void run() {
            System.currentTimeMillis();
            net.one97.paytm.landingpage.utils.W7Cnq5 w7Cnq5 = CJRSplashInitLib.this.mSplashUtils;
            if (w7Cnq5 != null) {
                w7Cnq5.ivfTYNl();
            }
            if (KeEzd6Yp.zDWsfFRp() && (!p497q7.VX4rr.dUI84() || p497q7.VX4rr.ivfTYNl(this.njNibPNp))) {
                CJRSplashInitLib.this.getContact(this.njNibPNp, this.vo5p9AUA);
            }
            p497q7.LNd998w.u4hrVG5i(GTMLoader.pGHyP().d3penA());
            p497q7.LNd998w.nZaGFW(GTMLoader.pGHyP().bbHLTg0());
            net.one97.paytm.landingpage.utils.W7Cnq5 w7Cnq6 = CJRSplashInitLib.this.mSplashUtils;
            if (w7Cnq6 != null) {
                w7Cnq6.eLbhX59K();
            }
            try {
                int iP5ixf7A = GTMLoader.pGHyP().p5ixf7A();
                if (p497q7.LNd998w.zlPyDfl()) {
                    p066c2.MY3jR.uTIfLNK0(new p6.RFQ3AA8.MY3jR().gA0EO(GTMLoader.pGHyP().pYrsb()).ceTXybVl(Integer.valueOf(iP5ixf7A)).rJCQt16(Boolean.valueOf(GTMLoader.pGHyP().wbdsoq())).c1pvtY(Integer.valueOf(GTMLoader.pGHyP().gGesuy64())).sMxPLer(Integer.valueOf(GTMLoader.pGHyP().oG3PNj())).bsO5Vo(Integer.valueOf(GTMLoader.pGHyP().rE2D9ww())).eTQUrp(Integer.valueOf(GTMLoader.pGHyP().q621agW())).z3luKc(Integer.valueOf((int) TimeUnit.HOURS.toSeconds(1L))).ivfTYNl(GTMLoader.pGHyP().uYRSwDm()).dUI84(GTMLoader.pGHyP().rJCQt16()).uYRSwDm(Boolean.valueOf(GTMLoader.pGHyP().yxejkub())).yxejkub(Boolean.valueOf(GTMLoader.pGHyP().mTWLV())).rtsRj(Boolean.valueOf(GTMLoader.pGHyP().h50zL1N())).oyaOvpOs(Boolean.valueOf(GTMLoader.pGHyP().pwNLHN6())).oZ7qYn());
                }
            } catch (Exception e10) {
                e10.getMessage();
            }
            try {
                if (p497q7.LNd998w.oqgjooY()) {
                    W4.XbU7b.eLbhX59K().oZ7qYn(new p220h5.MY3jR.C1392MY3jR().c1pvtY(p497q7.LNd998w.gOqrBax(this.njNibPNp.getApplicationContext())).eImdmIyv(p497q7.LNd998w.yxejkub(this.njNibPNp.getApplicationContext())).bsO5Vo(p480pl.MY3jR.eLbhX59K()).rJCQt16("paytm").wtGiK9b(GTMLoader.pGHyP().bzHsCEa()).sMxPLer("androidapp").mK94T(GTMLoader.pGHyP().yiLiUsMh()).jdF33N(GTMLoader.pGHyP().hLnhOuCL()).n84TFkA9(GTMLoader.pGHyP().hOK23P5()).rtsRj(GTMLoader.pGHyP().mO2eijT("errorSdkBankUrl")).oyaOvpOs(GTMLoader.pGHyP().rJCQt16()).mTWLV(GTMLoader.pGHyP().mK94T("enableHEBankUpload", true)).nyeBEo(p497q7.Lx1jI.iqeJCB()).yxejkub());
                }
            } catch (Exception e11) {
                e11.getMessage();
            }
            System.currentTimeMillis();
        }
    }

    public static void clear() {
        INSTANCE = null;
    }

    private void closeCursor(Cursor cursor) {
        try {
            if ((true ^ cursor.isClosed()) && (cursor != null)) {
                cursor.close();
            }
        } catch (Exception e10) {
            e10.getMessage();
        }
    }

    public static CJRSplashInitLib getInstance() {
        if (INSTANCE == null) {
            INSTANCE = new CJRSplashInitLib();
        }
        return INSTANCE;
    }

    private void launchScanner(Activity activity) {
        Intent intent = new Intent(activity, (Class<?>) PaySendActivityV2.class);
        intent.addFlags(268435456);
        intent.addFlags(67108864);
        intent.putExtra("scan_only", false);
        activity.startActivity(intent);
        activity.overridePendingTransition(0, 0);
        activity.finish();
    }

    private void loadHomePage(Activity activity, Intent intent) {
        p497q7.LNd998w.rCZ0V("MAP", "loadHomePage");
        openPaymentActivity(activity, intent);
    }

    private boolean merchantInputValidation(Intent intent, Activity activity) {
        if (intent == null) {
            setResultAndFinish("Invalid Input Parameters", activity);
            return false;
        }
        Bundle bundleExtra = intent.getBundleExtra(ScanNPayPaymentsConstants.MERCHANT_DATA);
        if (bundleExtra == null) {
            setResultAndFinish("Invalid Input Parameters", activity);
            return false;
        }
        if (TextUtils.isEmpty(bundleExtra.getString("orderid"))) {
            setResultAndFinish("Invalid Order Id", activity);
            return false;
        }
        if (TextUtils.isEmpty(bundleExtra.getString("txnToken"))) {
            setResultAndFinish("Invalid Transaction Token", activity);
            return false;
        }
        if (bundleExtra.getDouble("nativeSdkForMerchantAmount", 0.0d) == 0.0d) {
            setResultAndFinish(GAConstants.EXCEEDED_MAX_LIMIT, activity);
            return false;
        }
        if (!TextUtils.isEmpty(bundleExtra.getString("mid"))) {
            return true;
        }
        setResultAndFinish("Invalid MID", activity);
        return false;
    }

    private boolean openMerchantPaymentScreen(Activity activity, Intent intent) {
        int intExtra = intent.getIntExtra(ScanNPayPaymentsConstants.PAYMENT_MODE, 0);
        if (intExtra != 1) {
            if (intExtra != 2) {
                return false;
            }
            if (merchantInputValidation(intent, activity)) {
                intent.setClass(activity.getApplicationContext(), AJRRechargePaymentActivity.class);
                intent.putExtra(p497q7.SFMiYa.ENABLE_PAYTM_INVOKE, true);
                intent.putExtra("appInvokeFrom", SDKConstants.DIRECT_APPINVOKE);
                Bundle bundleExtra = intent.getBundleExtra(ScanNPayPaymentsConstants.MERCHANT_DATA);
                intent.putExtra("orderid", bundleExtra.getString("orderid"));
                intent.putExtra("txnToken", bundleExtra.getString("txnToken"));
                intent.putExtra("price", String.valueOf(bundleExtra.getDouble("nativeSdkForMerchantAmount", 0.0d)));
                intent.putExtra("mid", bundleExtra.getString("mid"));
                intent.putExtra("nativeSdkEnabled", true);
                activity.startActivityForResult(intent, 50003);
            }
            return true;
        }
        Bundle bundleExtra2 = intent.getBundleExtra(ScanNPayPaymentsConstants.MERCHANT_DATA);
        Double dValueOf = Double.valueOf(Double.parseDouble(new DecimalFormat("#.00").format(Double.parseDouble(Pattern.compile("[^0-9.]").matcher(bundleExtra2.getString("transaction_amount")).replaceAll("")))));
        String string = bundleExtra2.getString(ScanNPayPaymentsConstants.P2P.PAYEE_MOBILE_NUMBER);
        String string2 = bundleExtra2.getString(ScanNPayPaymentsConstants.P2P.TXN_MESSAGE);
        PaymentBaseClass paymentBaseClass = new PaymentBaseClass();
        ReceiverData receiverData = new ReceiverData();
        receiverData.gA0EO(string);
        PaymentData paymentData = new PaymentData();
        paymentData.eTQUrp(dValueOf);
        paymentData.nyeBEo(dValueOf.toString());
        paymentData.myMyVU(string2);
        ExtraDataPlugin extraDataPlugin = new ExtraDataPlugin();
        extraDataPlugin.setAmount(dValueOf.toString());
        extraDataPlugin.setComment(string2);
        extraDataPlugin.setCommentEditable(false);
        extraDataPlugin.setAmountEditable(false);
        extraDataPlugin.setMobileNo(string);
        paymentBaseClass.rrOpSI(extraDataPlugin);
        paymentBaseClass.oqgjooY(receiverData);
        paymentBaseClass.bzHsCEa(paymentData);
        net.one97.paytm.upi.transaction.common.models.GU39Hcg.Bv3FS bv3FS = net.one97.paytm.upi.transaction.common.models.GU39Hcg.Bv3FS.INSTANCE;
        CJRCommonNetworkCall.VerticalId verticalId = CJRCommonNetworkCall.VerticalId.TPAP_MONEYTRANSFER;
        Map map = Collections.EMPTY_MAP;
        activity.startActivityForResult(MTEnterAmountActivity.gmzPK(activity, 2001, paymentBaseClass, bv3FS, new MPCChatSourceTracker("splitwise", verticalId, map, map)), 50002);
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void removeSharedPreferenceValue(Context context) {
        Wl27nX2.rtsRj(context.getApplicationContext());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void sendGAEventForAppLaunchFromSmartNotification(Context context, Intent intent) {
        if (intent.hasExtra("FROM") && intent.getStringExtra("FROM").equalsIgnoreCase(p497q7.SFMiYa.EXTRA_SMART_NOTIFICATION)) {
            HashMap map = new HashMap();
            map.put("user_id", p497q7.LNd998w.gOqrBax(context.getApplicationContext()) != null ? p497q7.LNd998w.gOqrBax(context.getApplicationContext()) : "");
            map.put("event_label", p497q7.SFMiYa.PAYTM_HOME);
            net.one97.paytm.gtm.LNd998w.jwHWK(Ac.RFQ3AA8.GTM_SMART_NOTIFICATION_EVENT, map, context.getApplicationContext());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setCallIntoRisk() {
        net.one97.paytm.controller.MY3jR.eLbhX59K().yxejkub(p497q7.LNd998w.jNLC3lHE(CJRJarvisApplication.getAppContext()));
        HashMap mapUTIfLNK0 = p497q7.LNd998w.uTIfLNK0(new Date(System.currentTimeMillis()), CJRJarvisApplication.getAppContext());
        if (mapUTIfLNK0 != null) {
            ArrayList<String> arrayList = (ArrayList) mapUTIfLNK0.get(1);
            if (arrayList != null) {
                for (String str : arrayList) {
                    Contact contactN84TFkA9 = PGzD6265.n84TFkA9(CJRJarvisApplication.getAppContext(), str);
                    net.one97.paytm.controller.MY3jR.eLbhX59K().qLLw0g(str, contactN84TFkA9 != null && contactN84TFkA9.isContactExits(), true);
                    net.one97.paytm.controller.MY3jR.eLbhX59K().mTWLV();
                }
            } else {
                net.one97.paytm.controller.MY3jR.eLbhX59K().eszJ2B0a();
            }
            net.one97.paytm.controller.MY3jR.eLbhX59K().q1ORKN((ArrayList) mapUTIfLNK0.get(2));
        }
        net.one97.paytm.controller.MY3jR.eLbhX59K().uYRSwDm(p497q7.LNd998w.supclA());
        net.one97.paytm.controller.MY3jR.eLbhX59K().zPJpxWz(PGzD6265.uYRSwDm(CJRJarvisApplication.getAppContext()));
    }

    private void setResultAndFinish(String str, Activity activity) {
        Intent intent = new Intent();
        intent.putExtra(SDKConstants.RESPONSE, "");
        intent.putExtra(p497q7.SFMiYa.NATIVE_SDK_FOR_MERCHANT_Message, str);
        activity.setResult(100, intent);
        activity.finish();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void userFrequency(Context context) {
        C6.AAnYcst aAnYcstEszJ2B0a = CPitRVD.eszJ2B0a(context.getApplicationContext());
        long jCurrentTimeMillis = System.currentTimeMillis();
        long jRtsRj = aAnYcstEszJ2B0a.rtsRj(p497q7.SFMiYa.USER_FREQUENCY, 0L, false);
        long jRtsRj2 = jCurrentTimeMillis - aAnYcstEszJ2B0a.rtsRj(p497q7.SFMiYa.USER_FREQUENCY_LAST_UPDATED_DATE, jCurrentTimeMillis, false);
        if (jRtsRj2 == 0) {
            aAnYcstEszJ2B0a.nyeBEo(p497q7.SFMiYa.USER_FREQUENCY_LAST_UPDATED_DATE, jCurrentTimeMillis, false);
            aAnYcstEszJ2B0a.nyeBEo(p497q7.SFMiYa.USER_FREQUENCY, jRtsRj + 1, false);
        } else {
            if (jRtsRj2 < SEVEN_DAY) {
                aAnYcstEszJ2B0a.nyeBEo(p497q7.SFMiYa.USER_FREQUENCY, jRtsRj + 1, false);
                return;
            }
            aAnYcstEszJ2B0a.nyeBEo(p497q7.SFMiYa.USER_FREQUENCY, jCurrentTimeMillis, false);
            aAnYcstEszJ2B0a.nyeBEo(p497q7.SFMiYa.USER_FREQUENCY, 1L, false);
            aAnYcstEszJ2B0a.nyeBEo(p497q7.SFMiYa.USER_FREQUENCY_LAST_UPDATED_DATE, jCurrentTimeMillis, false);
        }
    }

    public void deepLinkHandel(Context context, Intent intent) {
        CJRHomePageItem cJRHomePageItemIvfTYNl = XbU7b.ivfTYNl(context, intent.getData().toString());
        net.one97.paytm.deeplink.Gyx10a.eszJ2B0a.rjljd6i(context, cJRHomePageItemIvfTYNl.getDeeplink(), net.one97.paytm.deeplink.NUIvmoc.eszJ2B0a.dUI84(cJRHomePageItemIvfTYNl));
    }

    public void executeSplashWorkerThread2(Activity activity, Intent intent) {
        AsyncTask.SERIAL_EXECUTOR.execute(new MY3jR(activity, intent));
    }

    public Intent getSplashIntent(Activity activity, Intent intent) {
        CJRHomePageItem cJRHomePageItemIvfTYNl;
        if (TextUtils.isEmpty(intent.getStringExtra(p497q7.SFMiYa.EXTRA_INTENT_REFERRAL_SOURCE))) {
            cJRHomePageItemIvfTYNl = null;
        } else {
            cJRHomePageItemIvfTYNl = this.mSplashUtils.osx7Pl0E();
            if (cJRHomePageItemIvfTYNl != null) {
                intent.putExtra(p497q7.SFMiYa.EXTRA_IS_REF_DATA, true);
                intent.putExtra(p497q7.SFMiYa.EXTRA_REF_DATA, cJRHomePageItemIvfTYNl);
            }
        }
        if (!intent.getBooleanExtra(p497q7.SFMiYa.FROM_PUSH_NOTIFICATION, false)) {
            Uri data = intent.getData();
            if (data != null) {
                cJRHomePageItemIvfTYNl = XbU7b.ivfTYNl(activity, data.toString());
                if (cJRHomePageItemIvfTYNl != null && cJRHomePageItemIvfTYNl.getURLType() != null && cJRHomePageItemIvfTYNl.getURLType().equalsIgnoreCase("merchantpayment")) {
                    if (O0DWnU.oZ7qYn(activity.getApplicationContext()) == null) {
                        Intent intent2 = new Intent(activity, (Class<?>) AJRAuthActivity.class);
                        intent2.putExtra("launchSignUp", false);
                        intent2.putExtra(p497q7.SFMiYa.SET_RESULT_REQUIRED, true);
                        activity.startActivityForResult(intent2, 50000);
                    } else {
                        net.one97.paytm.deeplink.Gyx10a.eszJ2B0a.rjljd6i(activity, cJRHomePageItemIvfTYNl.getDeeplink(), net.one97.paytm.deeplink.NUIvmoc.eszJ2B0a.dUI84(cJRHomePageItemIvfTYNl));
                    }
                    return null;
                }
                if (cJRHomePageItemIvfTYNl == null && !TextUtils.isEmpty(data.toString()) && data.toString().startsWith("paytmmp")) {
                    intent.putExtra("resultant fragment type", p497q7.SFMiYa.URL_TYPE_MAIN);
                } else if (cJRHomePageItemIvfTYNl != null) {
                    String uRLType = cJRHomePageItemIvfTYNl.getURLType();
                    if (uRLType != null && (uRLType.equalsIgnoreCase(p497q7.SFMiYa.URL_TYPE_PRIMARY_HOMEPAGE) || uRLType.equalsIgnoreCase("open"))) {
                        intent.putExtra("resultant fragment type", p497q7.SFMiYa.URL_TYPE_MAIN);
                    } else if (uRLType != null && uRLType.equalsIgnoreCase(p497q7.SFMiYa.URL_TYPE_SHEROSE)) {
                        intent.putExtra(p497q7.SFMiYa.EXTRA_OPEN_SHEROSE_TAB, p497q7.SFMiYa.URL_TYPE_MAIN);
                        intent.putExtra("extra_home_data", cJRHomePageItemIvfTYNl);
                    } else if (!TextUtils.isEmpty(data.toString()) && data.toString().startsWith("paytmmp") && p497q7.SFMiYa.URL_TYPE_NEWS_DETAILS.equals(uRLType)) {
                        intent.putExtra("extra_home_data", cJRHomePageItemIvfTYNl);
                        intent.putExtra(p497q7.SFMiYa.EXTRA_NEWS_DETAILS_PAGE, true);
                    }
                }
            }
            if (cJRHomePageItemIvfTYNl != null && cJRHomePageItemIvfTYNl.getURLType() != null && cJRHomePageItemIvfTYNl.getURLType().equalsIgnoreCase("mall")) {
                intent.putExtra("resultant fragment type", "mall");
            } else if (cJRHomePageItemIvfTYNl != null && cJRHomePageItemIvfTYNl.getURLType() != null && cJRHomePageItemIvfTYNl.getURLType().equalsIgnoreCase("myprofile")) {
                intent.putExtra("resultant fragment type", "myprofile");
            }
            if (cJRHomePageItemIvfTYNl != null && data != null && !TextUtils.isEmpty(data.toString()) && (data.toString().contains("https") || data.toString().contains("http"))) {
                intent.putExtra("urlToCheck", cJRHomePageItemIvfTYNl.getDeeplink());
            } else if ("vnd.android.cursor.item/net.one97.paytm.chat".equals(intent.getType())) {
                ChatDeepLinkHandler.eszJ2B0a.dUI84(activity, intent, activity.getContentResolver());
            } else if (data != null && !TextUtils.isEmpty(data.toString())) {
                intent.putExtra("urlToCheck", data.toString());
            }
        }
        boolean booleanExtra = intent.getBooleanExtra(p497q7.SFMiYa.EXTRA_INTENT_FROM_WEAR, false);
        boolean booleanExtra2 = intent.getBooleanExtra(p497q7.SFMiYa.EXTRA_INTENT_FROM_WEAR_LAUNCH_FAVOURITES, false);
        if (booleanExtra) {
            String stringExtra = intent.getStringExtra("resultant fragment type");
            intent.putExtra(p497q7.SFMiYa.EXTRA_INTENT_FROM_WEAR_LAUNCH_FAVOURITES, booleanExtra2);
            if (!TextUtils.isEmpty(stringExtra)) {
                intent.putExtra("resultant fragment type", stringExtra);
            }
        }
        if (intent.hasExtra(p497q7.SFMiYa.INTENT_QUERY)) {
            intent.putExtra(p497q7.SFMiYa.INTENT_QUERY, intent.getStringExtra(p497q7.SFMiYa.INTENT_QUERY));
        }
        boolean booleanExtra3 = intent.getBooleanExtra(p497q7.SFMiYa.IS_FROM_NOTIFICATION, false);
        Bundle bundle = intent.getExtras() != null ? intent.getExtras().getBundle(p497q7.SFMiYa.NOTIFICATION_BUNDLE) : null;
        intent.putExtra(p497q7.SFMiYa.WAS_LAUNCHED_FROM_RECENT, wasLaunchedFromRecents(intent));
        if (booleanExtra3) {
            if (bundle != null) {
                intent.putExtra(p497q7.SFMiYa.DEEP_LINK_URL, bundle.getString("url_type", ""));
            }
            intent.putExtra(p497q7.SFMiYa.IS_FROM_NOTIFICATION, true);
        }
        intent.putExtra(p497q7.SFMiYa.NOTIFICATION_BUNDLE, bundle);
        return intent;
    }

    public void initAllLib(Activity activity, Intent intent) {
        if (this.isLibInitialized) {
            return;
        }
        this.isLibInitialized = true;
        ((CJRJarvisApplication) activity.getApplication()).setSelectedCatalog(null);
        AsyncTask.SERIAL_EXECUTOR.execute(new AAnYcst(activity, intent));
    }

    public boolean isNativeSdkAppInvoke() {
        return this.isNativeSdkAppInvoke;
    }

    public boolean isPayWithPaytmSignInRequestCode(int i10) {
        return i10 == 50001;
    }

    public boolean isPaywithDeepLinkSignInRequestCode(int i10) {
        return i10 == 50000;
    }

    public boolean isPaywithNativeSDKRequestCode(int i10) {
        return i10 == 50003;
    }

    public boolean isPaywithPaytmRequestCode(int i10) {
        return i10 == 50002;
    }

    public void loadNativeApp(Activity activity, Intent intent) {
        if (!intent.getBooleanExtra(p497q7.SFMiYa.FROM_SHORTCUT, false)) {
            loadHomePage(activity, intent);
            return;
        }
        try {
            HashMap map = new HashMap();
            map.put("mobile_homescreen_icon_name", p497q7.SFMiYa.URL_TYPE_SCAN);
            net.one97.paytm.gtm.LNd998w.jwHWK("mobile_homescreen_paytm_icon_clicked", map, activity.getApplicationContext());
        } catch (Exception e10) {
            e10.getMessage();
        }
        launchScanner(activity);
    }

    public void onContainerReady(Activity activity, Intent intent) {
        loadNativeApp(activity, intent);
        AsyncTask.SERIAL_EXECUTOR.execute(new MY3jR(activity, intent));
    }

    public boolean openPaymentActivity(Activity activity, Intent intent) {
        Intent intent2;
        if (intent == null || intent.getBundleExtra(ScanNPayPaymentsConstants.MERCHANT_DATA) == null) {
            return false;
        }
        try {
            this.isNativeSdkAppInvoke = true;
            if (Build.VERSION.SDK_INT >= 26) {
                intent.removeFlags(33554432);
            }
            if (O0DWnU.oZ7qYn(activity.getApplicationContext()) != null) {
                return openMerchantPaymentScreen(activity, intent);
            }
            sendAppInvokeLoginEvent(intent, activity, "before_login");
            Intent intent3 = new Intent(activity, (Class<?>) AJRAuthActivity.class);
            try {
                intent3.putExtra("launchSignUp", false);
                intent3.putExtra(p497q7.SFMiYa.SET_RESULT_REQUIRED, true);
                activity.startActivityForResult(intent3, 50001);
                return true;
            } catch (Exception e10) {
                intent2 = intent3;
                e = e10;
                if (intent2.getIntExtra(ScanNPayPaymentsConstants.PAYMENT_MODE, 0) == 2) {
                    UvR31Td.rjljd6i("AJRJarvisSplash", "Mid: " + intent.getBundleExtra(ScanNPayPaymentsConstants.MERCHANT_DATA).getString("mid"));
                }
                UvR31Td.rJCQt16("AJRJarvisSplash", "openPaymentActivity", e);
                e.getMessage();
                activity.finish();
                return true;
            }
        } catch (Exception e11) {
            e = e11;
            intent2 = intent;
        }
    }

    public void sendAppInvokeLoginEvent(Intent intent, final Context context, String str) {
        Bundle bundleExtra = intent.getBundleExtra(ScanNPayPaymentsConstants.MERCHANT_DATA);
        if (bundleExtra != null) {
            String string = bundleExtra.getString("mid");
            String string2 = bundleExtra.getString("orderid");
            final Map<String, Object> allInOneEventParams = AnalyticsEventUtils.getAllInOneEventParams(str, "");
            if (!TextUtils.isEmpty(string2)) {
                allInOneEventParams.put("event_label", string2);
            }
            if (!TextUtils.isEmpty(string)) {
                allInOneEventParams.put("event_label3", string);
            }
            new Handler().postDelayed(new Runnable() { // from class: net.one97.paytm.utils.QLaNltKD
                @Override // java.lang.Runnable
                public final void run() {
                    net.one97.paytm.gtm.LNd998w.jwHWK("custom_event", allInOneEventParams, context);
                }
            }, p497q7.SFMiYa.ANIM_VIEWPAGER_DELAY);
        }
    }

    public void setNativeSdkAppInvoke(boolean z10) {
        this.isNativeSdkAppInvoke = z10;
    }

    public boolean wasLaunchedFromRecents(Intent intent) {
        return (intent.getFlags() & 1048576) == 1048576;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void getContact(Context context, Intent intent) {
        if (intent != null) {
            try {
                if (intent.getData() == null || TextUtils.isEmpty(intent.getData().toString()) || !intent.getData().toString().contains("com.android.contacts") || intent.getType() == null || TextUtils.isEmpty(intent.getType().toString())) {
                    return;
                }
                boolean zContains = intent.getType().toString().contains("send_money");
                String str = lLImZ.bIdlFsOIXryKXIy;
                Cursor cursorQuery = null;
                if (zContains) {
                    try {
                        try {
                            cursorQuery = context.getContentResolver().query(intent.getData(), null, null, null, null);
                            if (cursorQuery.moveToNext()) {
                                String string = cursorQuery.getString(cursorQuery.getColumnIndex(str));
                                String strReplaceAll = string.substring(string.lastIndexOf(p497q7.SFMiYa.SEND_MONEY)).replaceAll("[\\D]", "");
                                if (strReplaceAll.length() > 10 && (strReplaceAll.startsWith("0") || strReplaceAll.startsWith("91"))) {
                                    strReplaceAll = strReplaceAll.substring(strReplaceAll.length() - 10).trim();
                                }
                                intent.setData(Uri.parse("paytmmp://cash_wallet?featuretype=sendmoneymobile&recipient=" + strReplaceAll.trim()));
                            }
                        } catch (Throwable th2) {
                            closeCursor(cursorQuery);
                            throw th2;
                        }
                    } catch (Exception e10) {
                        e10.getMessage();
                    }
                    closeCursor(cursorQuery);
                } else if (intent.getType().toString().contains(Ac.RFQ3AA8.GTM_KEY_MOBILE_RECHARGE)) {
                    try {
                        try {
                            cursorQuery = context.getContentResolver().query(intent.getData(), null, null, null, null);
                            if (cursorQuery.moveToNext()) {
                                String string2 = cursorQuery.getString(cursorQuery.getColumnIndex(str));
                                String strReplaceAll2 = string2.substring(string2.lastIndexOf("Recharge")).replaceAll("[\\D]", "");
                                if (strReplaceAll2.length() > 10 && (strReplaceAll2.startsWith("0") || strReplaceAll2.startsWith("91"))) {
                                    strReplaceAll2 = strReplaceAll2.substring(strReplaceAll2.length() - 10).trim();
                                }
                                intent.setData(Uri.parse("paytmmp://mobile_prepaid?url=https://catalog.paytm.com/v1/mobile/mobile-prepaid/17$label=Prepaid%20Mobile$related_category=[%7B%20\"url\":\"https://catalog.paytm.com/v1/mobile/mobile-postpaid/21\",%20\"label\":\"Postpaid%20Mobile\"%7D]$prepaid_on=Y$ff=N$bottom_tab=offers$title=Prepaid test$recharge_number=" + strReplaceAll2.trim()));
                            }
                        } catch (Exception e11) {
                            e11.getMessage();
                        }
                        closeCursor(cursorQuery);
                    } catch (Throwable th3) {
                        closeCursor(cursorQuery);
                        throw th3;
                    }
                }
                try {
                    HashMap map = new HashMap();
                    map.put("mobile_homescreen_icon_name", "Phonebook");
                    net.one97.paytm.gtm.LNd998w.jwHWK("mobile_homescreen_paytm_icon_clicked", map, context.getApplicationContext());
                } catch (Exception e12) {
                    if (p497q7.Lx1jI.jAM6dcNA) {
                        e12.getMessage();
                    }
                }
            } catch (Exception e13) {
                e13.getMessage();
            }
        }
    }
}
