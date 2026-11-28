package net.one97.paytm.dynamic.module.bank;

import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import androidx.appcompat.app.AppCompatActivity;
import com.paytmbank.bankCommon.data.bankscope.BankTokenManager;
import com.paytmbank.bankCommon.prefs.BankSharedPrefs;
import com.paytmbank.commontools.appmanager.BankAppManager;
import com.paytmbank.erroranalytics.network.PBHawkeyeErrorHandler;
import com.paytmbank.networkmodule.PBCommonNetworkCall;
import com.paytmbank.oauth.deb.DeviceBindingClientConfig;
import com.paytmbank.oauth.deb.DeviceBindingHandler;
import com.paytmbank.oauth.interfaces.DeviceBindingCallback;
import com.paytmbank.oauth.models.DeviceBindingError;
import com.paytmbank.oauth.utils.DeviceBindingUtils;
import com.paytmbank.paymentsBank.listeners.IPaymentsBankListener;
import com.paytmbank.paymentsBank.twofa.DeviceBindingConfig;
import com.paytmbank.paymentsBank.twofa.PBFailure;
import com.paytmbank.paymentsBank.twofa.PBServiceDelegate;
import com.paytmbank.paymentsBank.twofa.PBSucess;
import com.paytmbank.paymentsBank.utils.PBUtils;
import com.paytmbank.paymentsBank.utils.PaymentsBankHelper;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Objects;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import net.one97.paytm.AJREmbedWebView;
import net.one97.paytm.AJRForgotPassword;
import net.one97.paytm.addmoney.AddMoneyDataProvider;
import net.one97.paytm.app.CJRJarvisApplication;
import net.one97.paytm.bank.appmanager.MY3jR;
import net.one97.paytm.deeplink.AAnYcst;
import net.one97.paytm.deeplink.AL02fFI;
import net.one97.paytm.deeplink.UjGBKKw;
import net.one97.paytm.deeplink.ZTkvew3;
import net.one97.paytm.gtm.GTMLoader;
import net.one97.paytm.gtm.LNd998w;
import net.one97.paytm.landingpage.activity.AJRMainActivity;
import net.one97.paytm.oauth.utils.Gyx10a;
import net.one97.paytm.oauth.utils.SFMiYa;
import net.one97.paytm.utils.PGzD6265;
import p445og.RFQ3AA8;
import p475pg.Lx1jI;
import p563se.W7Cnq5;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
public class PaymentsBankImplProvider implements IPaymentsBankListener {
    private static final String TAG = "PaymentsBankImplProvider";
    private static PaymentsBankImplProvider mInstance;
    String LANG_CHANGE_DEEPLINK = "paytmmp://mini-app?aId=109200364bd9adad098ce67c643bade349cd01d5&data=eyJwYXRoIjoiL2g1LXNldHRpbmdzL3ByZWZlcnJlZC1sYW5ndWFnZSIsInNwYXJhbXMiOnsiY2FuUHVsbERvd24iOmZhbHNlLCJwdWxsUmVmcmVzaCI6ZmFsc2UsInNob3dUaXRsZUJhciI6ZmFsc2V9fQ==&url=https://paytm.com";

    private PaymentsBankImplProvider() {
    }

    private String getCorrectVerticalName(String str) {
        return PBUtils.INSTANCE.checkAndGetCorrectVerticalName(str, false);
    }

    public static void init() {
        if (mInstance == null) {
            mInstance = new PaymentsBankImplProvider();
            initH5();
        }
        PaymentsBankHelper.init(mInstance);
    }

    private static void initH5() {
        try {
            UjGBKKw.qLLw0g().oyaOvpOs(CJRJarvisApplication.getAppContext());
        } catch (Exception e10) {
            e10.getMessage();
        }
    }

    @Override // com.paytmbank.paymentsBank.listeners.IPaymentsBankListener
    public void checkAndInitiateDeviceBinding(AppCompatActivity appCompatActivity, DeviceBindingConfig deviceBindingConfig, final PBServiceDelegate pBServiceDelegate) {
        try {
            String screenName = "";
            String flowName = (deviceBindingConfig == null || deviceBindingConfig.getFlowName() == null) ? "" : deviceBindingConfig.getFlowName();
            String verticalName = (deviceBindingConfig == null || deviceBindingConfig.getVerticalName() == null) ? "ppbl" : deviceBindingConfig.getVerticalName();
            if (deviceBindingConfig != null && deviceBindingConfig.getScreenName() != null) {
                screenName = deviceBindingConfig.getScreenName();
            }
            Gyx10a.eszJ2B0a.oZ7qYn(appCompatActivity, new SFMiYa.MY3jR(flowName, verticalName, screenName).dUI84(deviceBindingConfig != null && deviceBindingConfig.getIsForceDeviceBinding()).aXYSYCVY(), new RFQ3AA8() { // from class: net.one97.paytm.dynamic.module.bank.PaymentsBankImplProvider.1
                @Override // p445og.RFQ3AA8
                public /* bridge */ /* synthetic */ void onFailure(boolean z10, String str, Lx1jI lx1jI) {
                    super.onFailure(z10, str, lx1jI);
                }

                @Override // p445og.RFQ3AA8
                public void onSuccess(Bundle bundle) {
                    PBServiceDelegate pBServiceDelegate2 = pBServiceDelegate;
                    if (pBServiceDelegate2 != null) {
                        pBServiceDelegate2.onSuccess(PBSucess.DEVICE_BINDING_SUCCESS);
                    }
                }

                @Override // p445og.RFQ3AA8
                public void onFailure(boolean z10, String str, Lx1jI lx1jI, Bundle bundle) {
                    PBFailure pBFailure = PBFailure.DEVICE_BINDING_FAILURE;
                    pBFailure.setDataBindingError(lx1jI.name());
                    PBServiceDelegate pBServiceDelegate2 = pBServiceDelegate;
                    if (pBServiceDelegate2 != null) {
                        pBServiceDelegate2.onError(z10, pBFailure);
                    }
                }

                @Override // p445og.RFQ3AA8
                public void onContinueWithOtpClicked() {
                }
            });
        } catch (Exception e10) {
            e10.getMessage();
        }
    }

    @Override // com.paytmbank.paymentsBank.listeners.IPaymentsBankListener
    public void checkAndInitiateDeviceBindingBankAuth(AppCompatActivity appCompatActivity, DeviceBindingConfig deviceBindingConfig, final PBServiceDelegate pBServiceDelegate) {
        try {
            DeviceBindingHandler.INSTANCE.checkAndInitiateDeviceBinding(appCompatActivity, p497q7.Lx1jI.jQ1un5PA(appCompatActivity), new DeviceBindingClientConfig.DeviceBindingClientConfigBuilder("", "", "", false, false, true, false, false, null, null, "", "").isForceDeviceBinding(deviceBindingConfig != null && deviceBindingConfig.getIsForceDeviceBinding()).build(), new DeviceBindingCallback() { // from class: net.one97.paytm.dynamic.module.bank.PaymentsBankImplProvider.2
                @Override // com.paytmbank.oauth.interfaces.DeviceBindingCallback
                public void onFailure(boolean z10, String str, DeviceBindingError deviceBindingError) {
                    DeviceBindingUtils.INSTANCE.setDebExist(false);
                    deviceBindingError.name();
                    PBFailure pBFailure = PBFailure.DEVICE_BINDING_FAILURE;
                    pBFailure.setDataBindingError(deviceBindingError.name());
                    PBServiceDelegate pBServiceDelegate2 = pBServiceDelegate;
                    if (pBServiceDelegate2 != null) {
                        pBServiceDelegate2.onError(z10, pBFailure);
                    }
                }

                @Override // com.paytmbank.oauth.interfaces.DeviceBindingCallback
                public void onSuccess(Bundle bundle) {
                    if (pBServiceDelegate != null) {
                        DeviceBindingUtils.INSTANCE.setDebExist(true);
                        pBServiceDelegate.onSuccess(PBSucess.DEVICE_BINDING_SUCCESS);
                    }
                }
            });
        } catch (Exception e10) {
            e10.getMessage();
        }
    }

    @Override // com.paytmbank.paymentsBank.listeners.IPaymentsBankListener
    public void checkBankCoreModulesInitialised(Context context, Function1<? super Boolean, Unit> function1) {
        MY3jR.osx7Pl0E(context, function1);
    }

    @Override // com.paytmbank.paymentsBank.listeners.IPaymentsBankListener
    public void checkDeepLink(Context context, String str) {
        p745yi.MY3jR.aXYSYCVY(context, str);
    }

    @Override // com.paytmbank.paymentsBank.listeners.IPaymentsBankListener
    public boolean checkDeepLinking(Context context, String str) {
        return net.one97.paytm.deeplink.Gyx10a.eszJ2B0a.rjljd6i(context, str, null);
    }

    @Override // com.paytmbank.paymentsBank.listeners.IPaymentsBankListener
    public Class getAJRForgotPasscodeClass() {
        return null;
    }

    @Override // com.paytmbank.paymentsBank.listeners.IPaymentsBankListener
    public Class getAJRForgotPasswordClass() {
        return AJRForgotPassword.class;
    }

    @Override // com.paytmbank.paymentsBank.listeners.IPaymentsBankListener
    public Class getAddMoneyToPPBActivityClass() {
        AddMoneyDataProvider addMoneyDataProviderEszJ2B0a = AddMoneyDataProvider.INSTANCE.eszJ2B0a();
        Objects.requireNonNull(addMoneyDataProviderEszJ2B0a);
        return addMoneyDataProviderEszJ2B0a.getIntentForAJrBankActivity();
    }

    @Override // com.paytmbank.paymentsBank.listeners.IPaymentsBankListener
    public Context getApplicationContext() {
        return CJRJarvisApplication.getAppContext();
    }

    @Override // com.paytmbank.paymentsBank.listeners.IPaymentsBankListener
    public ContextWrapper getBaseContext(Context context) {
        return W7Cnq5.osx7Pl0E(context);
    }

    @Override // com.paytmbank.paymentsBank.listeners.IPaymentsBankListener
    public boolean getBooleanFromGTM(String str, boolean z10) {
        return BankAppManager.getInstance().getBoolean(str, z10);
    }

    @Override // com.paytmbank.paymentsBank.listeners.IPaymentsBankListener
    public String getBuildConfigBuildType() {
        return p480pl.MY3jR.eLbhX59K();
    }

    @Override // com.paytmbank.paymentsBank.listeners.IPaymentsBankListener
    public String getClient() {
        return "androidapp";
    }

    @Override // com.paytmbank.paymentsBank.listeners.IPaymentsBankListener
    public Class getEmbeddedWebViewActivityClass() {
        return AJREmbedWebView.class;
    }

    @Override // com.paytmbank.paymentsBank.listeners.IPaymentsBankListener
    public String getGetBuildConfigFlavor() {
        return "paytm";
    }

    @Override // com.paytmbank.paymentsBank.listeners.IPaymentsBankListener
    public String getHostAppName() {
        return "";
    }

    @Override // com.paytmbank.paymentsBank.listeners.IPaymentsBankListener
    public String getHostPackageName() {
        return "net.one97.paytm";
    }

    @Override // com.paytmbank.paymentsBank.listeners.IPaymentsBankListener
    public int getIntFromGTM(String str) {
        return BankAppManager.getInstance().getInteger(str, 0);
    }

    @Override // com.paytmbank.paymentsBank.listeners.IPaymentsBankListener
    public Class getMainActivityClass() {
        return AJRMainActivity.class;
    }

    @Override // com.paytmbank.paymentsBank.listeners.IPaymentsBankListener
    public Class getMoneyTransferActivityV3Class() {
        return null;
    }

    @Override // com.paytmbank.paymentsBank.listeners.IPaymentsBankListener
    public String getOCLStringFromGTM(String str) {
        return GTMLoader.pGHyP().mO2eijT(str);
    }

    @Override // com.paytmbank.paymentsBank.listeners.IPaymentsBankListener
    public String getStringFromGTM(String str) {
        return BankAppManager.getInstance().getString(str, "");
    }

    @Override // com.paytmbank.paymentsBank.listeners.IPaymentsBankListener
    public void handleSessionTimeOut(Activity activity, String str, Bundle bundle, Exception exc, boolean z10, boolean z11) {
        logHawkEyeEventForRootedDeviceCheck(activity, "Bank logout", p497q7.SFMiYa.OAUTH_LOGOUT, "", "session timed out");
        BankTokenManager.INSTANCE.initiateBankPasscode(activity, PBCommonNetworkCall.VerticalId.PB_CASA, "", "", "", null, true, false);
        activity.finish();
    }

    @Override // com.paytmbank.paymentsBank.listeners.IPaymentsBankListener
    public boolean isDeviceBindingExist(String str) {
        Gyx10a gyx10a = Gyx10a.eszJ2B0a;
        if (str == null) {
            str = "ppbl";
        }
        return gyx10a.rJCQt16(str).getSuccess();
    }

    @Override // com.paytmbank.paymentsBank.listeners.IPaymentsBankListener
    public boolean isDeviceBindingExistBankAuth(String str) {
        return DeviceBindingHandler.INSTANCE.isDebExist();
    }

    @Override // com.paytmbank.paymentsBank.listeners.IPaymentsBankListener
    public boolean isInstanceOfAJRMainActivity(Activity activity) {
        return activity instanceof AJRMainActivity;
    }

    @Override // com.paytmbank.paymentsBank.listeners.IPaymentsBankListener
    public void logHawkEyeEventForRootedDeviceCheck(Context context, String str, String str2, String str3, String str4) {
        if (context != null) {
            PBHawkeyeErrorHandler.PBHawkEyePayload pBHawkEyePayload = new PBHawkeyeErrorHandler.PBHawkEyePayload();
            pBHawkEyePayload.setVerticalName(PBCommonNetworkCall.VerticalId.PB_CASA.name());
            pBHawkEyePayload.setScreenName(str);
            pBHawkEyePayload.setFlownName(str2);
            pBHawkEyePayload.setErrorMsg(str3);
            pBHawkEyePayload.setCustomMessage(str4);
            pBHawkEyePayload.setUserFacing("None");
            PBHawkeyeErrorHandler.INSTANCE.sendEventToPaytmBankErrorAnalytics(pBHawkEyePayload, PBHawkeyeErrorHandler.EventType.LocalError.name(), context, true);
        }
    }

    @Override // com.paytmbank.paymentsBank.listeners.IPaymentsBankListener
    public void openCstWithBundle(Context context, Bundle bundle) {
        AAnYcst.eLbhX59K(context, bundle);
    }

    @Override // com.paytmbank.paymentsBank.listeners.IPaymentsBankListener
    public void openHelpAndSupport(Context context, boolean z10) {
        PGzD6265.m7KrVcu(context, true);
    }

    @Override // com.paytmbank.paymentsBank.listeners.IPaymentsBankListener
    public void openInnerSavingAccPasscodeActivity(Context context, String str, String str2, String str3, String str4) {
        if (BankSharedPrefs.SOURCE_ICA.equalsIgnoreCase(str4)) {
            p745yi.MY3jR.aXYSYCVY(context, ZTkvew3.MY3jR.aXYSYCVY(str2, str, str3));
        } else {
            p745yi.MY3jR.aXYSYCVY(context, ZTkvew3.MY3jR.eLbhX59K(str2, str, str3));
        }
    }

    @Override // com.paytmbank.paymentsBank.listeners.IPaymentsBankListener
    public void openLandingActivity(Activity activity) {
        Intent intent = new Intent(activity, (Class<?>) AJRMainActivity.class);
        intent.setFlags(67108864);
        activity.startActivity(intent);
        activity.finish();
    }

    @Override // com.paytmbank.paymentsBank.listeners.IPaymentsBankListener
    public void openLanguageChangeActivity(Activity activity) {
        p745yi.MY3jR.eszJ2B0a(activity, this.LANG_CHANGE_DEEPLINK);
    }

    @Override // com.paytmbank.paymentsBank.listeners.IPaymentsBankListener
    public void openPaySendActivityForActivatingPDC(Context context) {
        AL02fFI.eszJ2B0a.rjljd6i(context);
    }

    @Override // com.paytmbank.paymentsBank.listeners.IPaymentsBankListener
    public void openSavingPassbookWithBalance(Context context, String str, String str2) {
        p745yi.MY3jR.aXYSYCVY(context, "paytmmp://cash_wallet?featuretype=cash_ledger&open_source=bank");
    }

    @Override // com.paytmbank.paymentsBank.listeners.IPaymentsBankListener
    public void sendCustomEventWithMap(String str, HashMap<String, Object> map, Context context) {
        if (map == null) {
            map = new HashMap<>();
        }
        if (!map.containsKey("vertical_name") || map.get("vertical_name") == null) {
            map.put("vertical_name", getCorrectVerticalName(""));
        } else {
            map.put("vertical_name", getCorrectVerticalName(String.valueOf(map.get("vertical_name"))));
        }
        LNd998w.jwHWK(str, map, context);
    }

    @Override // com.paytmbank.paymentsBank.listeners.IPaymentsBankListener
    public void sendCustomGTMEvents(Context context, String str, String str2, HashMap<String, Object> map, String str3, String str4, String str5, Boolean bool) {
        LNd998w.h50zL1N(context, str, str2, map, str3, getCorrectVerticalName(str4), str5, bool.booleanValue());
    }

    @Override // com.paytmbank.paymentsBank.listeners.IPaymentsBankListener
    public void sendCustomGTMEventsNew(Context context, String str, String str2, ArrayList<String> arrayList, String str3, String str4, String str5) {
        LNd998w.iH2Sq1o7(context, str, str2, arrayList, str3, str4, getCorrectVerticalName(str5));
    }

    @Override // com.paytmbank.paymentsBank.listeners.IPaymentsBankListener
    public void sendNewCustomGTMEvents(Context context, String str, String str2, String str3, String str4, String str5, String str6, String str7) {
        LNd998w.jAMNa31d(context, str, str2, str3, str4, str5, str6, getCorrectVerticalName(str7), "signal");
    }

    @Override // com.paytmbank.paymentsBank.listeners.IPaymentsBankListener
    public void sendOpenScreenWithDeviceInfo(String str, String str2, Context context) {
        LNd998w.mdZSo(str, getCorrectVerticalName(str2), context, "signal");
    }

    @Override // com.paytmbank.paymentsBank.listeners.IPaymentsBankListener
    public void setBankPassCodeInAJRMainActivity(Activity activity, boolean z10) {
        ((AJRMainActivity) activity).unpHX = z10;
    }

    @Override // com.paytmbank.paymentsBank.listeners.IPaymentsBankListener
    public boolean showBankPassCode(Activity activity) {
        if (activity instanceof AJRMainActivity) {
            return ((AJRMainActivity) activity).unpHX;
        }
        return false;
    }

    @Override // com.paytmbank.paymentsBank.listeners.IPaymentsBankListener
    public void sendCustomGTMEvents(Context context, String str, String str2, String str3, String str4, String str5, String str6) {
        ArrayList arrayList = new ArrayList();
        if (!TextUtils.isEmpty(str3)) {
            arrayList.add(str3);
        }
        LNd998w.iH2Sq1o7(context, str, str2, arrayList, str4, str5, getCorrectVerticalName(str6));
    }

    @Override // com.paytmbank.paymentsBank.listeners.IPaymentsBankListener
    public void setPassCodeConsentSuccess() {
    }

    @Override // com.paytmbank.paymentsBank.listeners.IPaymentsBankListener
    public void navigateToLogoutScreen(Activity activity) {
    }
}
