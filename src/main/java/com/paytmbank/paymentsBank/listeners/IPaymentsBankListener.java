package com.paytmbank.paymentsBank.listeners;

import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import com.paytmbank.paymentsBank.twofa.DeviceBindingConfig;
import com.paytmbank.paymentsBank.twofa.PBServiceDelegate;
import java.util.ArrayList;
import java.util.HashMap;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import net.one97.paytm.scanner.utils.ScanNPayPaymentsConstants;
import net.one97.storefront.modal.sfcommon.Item;
import net.one97.storefront.utils.GAUtil;
import p497q7.SFMiYa;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
@Metadata(d1 = {"\u0000~\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b#\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\bg\u0018\u00002\u00020\u0001J\u0012\u0010\u0006\u001a\u00020\u00072\b\u0010\b\u001a\u0004\u0018\u00010\tH&J\u0014\u0010\n\u001a\u0004\u0018\u00010\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\u0003H&J\u001c\u0010\r\u001a\u00020\u000e2\b\u0010\f\u001a\u0004\u0018\u00010\u00032\b\u0010\u000f\u001a\u0004\u0018\u00010\u0010H&J&\u0010\u0011\u001a\u00020\u00072\b\u0010\u0012\u001a\u0004\u0018\u00010\u00102\b\u0010\u0013\u001a\u0004\u0018\u00010\u00102\b\u0010\f\u001a\u0004\u0018\u00010\u0003H&J\u0014\u0010\u0014\u001a\u0004\u0018\u00010\u00102\b\u0010\u0015\u001a\u0004\u0018\u00010\u0010H&J\u0014\u0010\u0016\u001a\u0004\u0018\u00010\u00102\b\u0010\u0015\u001a\u0004\u0018\u00010\u0010H&J\u001a\u0010\u0017\u001a\u00020\u000e2\b\u0010\u0015\u001a\u0004\u0018\u00010\u00102\u0006\u0010\u0018\u001a\u00020\u000eH&J\u0012\u0010\u0019\u001a\u00020\u001a2\b\u0010\u0015\u001a\u0004\u0018\u00010\u0010H&J\u0012\u0010\u001b\u001a\u00020\u00072\b\u0010\f\u001a\u0004\u0018\u00010\u0003H&J\u001a\u0010/\u001a\u00020\u00072\b\u00100\u001a\u0004\u0018\u00010\u00032\u0006\u00101\u001a\u00020\u000eH&J&\u00102\u001a\u00020\u00072\b\u0010\f\u001a\u0004\u0018\u00010\u00032\b\u00103\u001a\u0004\u0018\u00010\u00102\b\u00104\u001a\u0004\u0018\u00010\u0010H&J\u001c\u00105\u001a\u00020\u00072\b\u0010\f\u001a\u0004\u0018\u00010\u00032\b\u0010\u000f\u001a\u0004\u0018\u00010\u0010H&J\u0012\u00106\u001a\u00020\u000e2\b\u0010\b\u001a\u0004\u0018\u00010\tH&J\u0012\u00107\u001a\u00020\u000e2\b\u0010\b\u001a\u0004\u0018\u00010\tH&J\u001a\u00108\u001a\u00020\u00072\b\u0010\b\u001a\u0004\u0018\u00010\t2\u0006\u00109\u001a\u00020\u000eH&JN\u0010:\u001a\u00020\u00072\b\u0010\b\u001a\u0004\u0018\u00010\u00032\b\u0010;\u001a\u0004\u0018\u00010\u00102\b\u0010<\u001a\u0004\u0018\u00010\u00102\b\u0010=\u001a\u0004\u0018\u00010\u00102\b\u0010>\u001a\u0004\u0018\u00010\u00102\b\u0010?\u001a\u0004\u0018\u00010\u00102\b\u0010@\u001a\u0004\u0018\u00010\u0010H&J2\u0010A\u001a\u00020\u00072\b\u0010B\u001a\u0004\u0018\u00010\u00102\u0014\u0010C\u001a\u0010\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u0001\u0018\u00010D2\b\u0010\f\u001a\u0004\u0018\u00010\u0003H&J\u0012\u0010G\u001a\u00020\u00072\b\u0010\b\u001a\u0004\u0018\u00010\tH&J:\u0010H\u001a\u00020\u00072\b\u0010\f\u001a\u0004\u0018\u00010\u00032\b\u00103\u001a\u0004\u0018\u00010\u00102\b\u00104\u001a\u0004\u0018\u00010\u00102\b\u0010I\u001a\u0004\u0018\u00010\u00102\b\u0010J\u001a\u0004\u0018\u00010\u0010H&J\u001c\u0010K\u001a\u00020\u00072\b\u0010\f\u001a\u0004\u0018\u00010\u00032\b\u0010L\u001a\u0004\u0018\u00010MH&JX\u0010N\u001a\u00020\u00072\b\u0010\f\u001a\u0004\u0018\u00010\u00032\b\u0010O\u001a\u0004\u0018\u00010\u00102\b\u0010P\u001a\u0004\u0018\u00010\u00102\b\u0010Q\u001a\u0004\u0018\u00010\u00102\b\u0010R\u001a\u0004\u0018\u00010\u00102\b\u0010S\u001a\u0004\u0018\u00010\u00102\b\u0010\u0012\u001a\u0004\u0018\u00010\u00102\b\u0010T\u001a\u0004\u0018\u00010\u0010H&J@\u0010U\u001a\u00020\u00072\b\u0010\b\u001a\u0004\u0018\u00010\t2\b\u0010V\u001a\u0004\u0018\u00010\u00102\b\u0010L\u001a\u0004\u0018\u00010M2\b\u0010W\u001a\u0004\u0018\u00010X2\u0006\u0010Y\u001a\u00020\u000e2\u0006\u0010Z\u001a\u00020\u000eH&J\b\u0010[\u001a\u00020\u0007H&J:\u0010\\\u001a\u00020\u00072\b\u0010\f\u001a\u0004\u0018\u00010\u00032\b\u0010\u0012\u001a\u0004\u0018\u00010\u00102\b\u0010]\u001a\u0004\u0018\u00010\u00102\b\u0010^\u001a\u0004\u0018\u00010\u00102\b\u0010_\u001a\u0004\u0018\u00010\u0010H&Jg\u0010:\u001a\u00020\u00072\b\u0010\f\u001a\u0004\u0018\u00010\u00032\b\u0010O\u001a\u0004\u0018\u00010\u00102\b\u0010P\u001a\u0004\u0018\u00010\u00102\u0012\u0010`\u001a\u000e\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u00010D2\b\u0010\u0012\u001a\u0004\u0018\u00010\u00102\b\u0010T\u001a\u0004\u0018\u00010\u00102\b\u0010a\u001a\u0004\u0018\u00010\u00102\b\u0010b\u001a\u0004\u0018\u00010\u000eH&¢\u0006\u0002\u0010cJV\u0010d\u001a\u00020\u00072\b\u0010\f\u001a\u0004\u0018\u00010\u00032\b\u0010O\u001a\u0004\u0018\u00010\u00102\b\u0010P\u001a\u0004\u0018\u00010\u00102\u0010\u0010e\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0010\u0018\u00010f2\b\u0010S\u001a\u0004\u0018\u00010\u00102\b\u0010\u0012\u001a\u0004\u0018\u00010\u00102\b\u0010T\u001a\u0004\u0018\u00010\u0010H&J\u0012\u0010g\u001a\u00020\u000e2\b\u0010h\u001a\u0004\u0018\u00010\u0010H&J\u0012\u0010i\u001a\u00020\u000e2\b\u0010h\u001a\u0004\u0018\u00010\u0010H&J&\u0010j\u001a\u00020\u00072\b\u0010\b\u001a\u0004\u0018\u00010k2\b\u0010l\u001a\u0004\u0018\u00010m2\b\u0010n\u001a\u0004\u0018\u00010oH&J&\u0010p\u001a\u00020\u00072\b\u0010\b\u001a\u0004\u0018\u00010k2\b\u0010l\u001a\u0004\u0018\u00010m2\b\u0010n\u001a\u0004\u0018\u00010oH&J\u0010\u0010s\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH&J\b\u0010t\u001a\u00020\u0010H&J$\u0010u\u001a\u00020\u00072\u0006\u0010\f\u001a\u00020\u00032\u0012\u0010v\u001a\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u00070wH&R\u0014\u0010\u0002\u001a\u0004\u0018\u00010\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005R\u0014\u0010\u001c\u001a\u0004\u0018\u00010\u0010X¦\u0004¢\u0006\u0006\u001a\u0004\b\u001d\u0010\u001eR\u0018\u0010\u001f\u001a\b\u0012\u0002\b\u0003\u0018\u00010 X¦\u0004¢\u0006\u0006\u001a\u0004\b!\u0010\"R\u0018\u0010#\u001a\b\u0012\u0002\b\u0003\u0018\u00010 X¦\u0004¢\u0006\u0006\u001a\u0004\b$\u0010\"R\u0018\u0010%\u001a\b\u0012\u0002\b\u0003\u0018\u00010 X¦\u0004¢\u0006\u0006\u001a\u0004\b&\u0010\"R\u0014\u0010'\u001a\u0004\u0018\u00010\u0010X¦\u0004¢\u0006\u0006\u001a\u0004\b(\u0010\u001eR\u0014\u0010)\u001a\u0004\u0018\u00010\u0010X¦\u0004¢\u0006\u0006\u001a\u0004\b*\u0010\u001eR\u0018\u0010+\u001a\b\u0012\u0002\b\u0003\u0018\u00010 X¦\u0004¢\u0006\u0006\u001a\u0004\b,\u0010\"R\u0018\u0010-\u001a\b\u0012\u0002\b\u0003\u0018\u00010 X¦\u0004¢\u0006\u0006\u001a\u0004\b.\u0010\"R\u0018\u0010E\u001a\b\u0012\u0002\b\u0003\u0018\u00010 X¦\u0004¢\u0006\u0006\u001a\u0004\bF\u0010\"R\u0014\u0010q\u001a\u0004\u0018\u00010\u0010X¦\u0004¢\u0006\u0006\u001a\u0004\br\u0010\u001e¨\u0006x"}, d2 = {"Lcom/paytmbank/paymentsBank/listeners/IPaymentsBankListener;", "", "applicationContext", "Landroid/content/Context;", "getApplicationContext", "()Landroid/content/Context;", "openLandingActivity", "", "activity", "Landroid/app/Activity;", "getBaseContext", "Landroid/content/ContextWrapper;", "context", "checkDeepLinking", "", "url", "", "sendOpenScreenWithDeviceInfo", "screenName", "vertical", "getStringFromGTM", "key", "getOCLStringFromGTM", "getBooleanFromGTM", "defaultValue", "getIntFromGTM", "", "openPaySendActivityForActivatingPDC", "client", "getClient", "()Ljava/lang/String;", "mainActivityClass", "Ljava/lang/Class;", "getMainActivityClass", "()Ljava/lang/Class;", "moneyTransferActivityV3Class", "getMoneyTransferActivityV3Class", "aJRForgotPasscodeClass", "getAJRForgotPasscodeClass", "getBuildConfigFlavor", "getGetBuildConfigFlavor", "buildConfigBuildType", "getBuildConfigBuildType", "addMoneyToPPBActivityClass", "getAddMoneyToPPBActivityClass", "embeddedWebViewActivityClass", "getEmbeddedWebViewActivityClass", "openHelpAndSupport", "mContext", "b", "openSavingPassbookWithBalance", "mSavingsAccBalanceString", "mAccountNumber", "checkDeepLink", "isInstanceOfAJRMainActivity", "showBankPassCode", "setBankPassCodeInAJRMainActivity", "showBankPasscode", "sendCustomGTMEvents", "bank_saving_account", "pay_icon_clicked", "s", SFMiYa.SELLAR_S1, SFMiYa.SELLAR_S2, "new_bank", "sendCustomEventWithMap", GAUtil.EVENT, Item.CTA_URL_TYPE_MAP, "Ljava/util/HashMap;", "aJRForgotPasswordClass", "getAJRForgotPasswordClass", "openLanguageChangeActivity", "openInnerSavingAccPasscodeActivity", "totalBalance", "accType", "openCstWithBundle", ScanNPayPaymentsConstants.KEY_BUNDLE, "Landroid/os/Bundle;", "sendNewCustomGTMEvents", "category", "action", "label", "label2", "value", SFMiYa.CST_NEW_FLOW_VERTICAL_ID, "handleSessionTimeOut", "targetClassName", "error1", "Ljava/lang/Exception;", "finishCurrent", "startForResult", "setPassCodeConsentSuccess", "logHawkEyeEventForRootedDeviceCheck", "flowName", "errorMsg", "CustomMsg", "eventMap", "analytics", "isPulse", "(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;Ljava/util/HashMap;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;)V", "sendCustomGTMEventsNew", "labels", "Ljava/util/ArrayList;", "isDeviceBindingExist", "verticalName", "isDeviceBindingExistBankAuth", "checkAndInitiateDeviceBinding", "Landroidx/appcompat/app/AppCompatActivity;", "deviceBindingConfig", "Lcom/paytmbank/paymentsBank/twofa/DeviceBindingConfig;", "pbServiceDelegate", "Lcom/paytmbank/paymentsBank/twofa/PBServiceDelegate;", "checkAndInitiateDeviceBindingBankAuth", "hostAppName", "getHostAppName", "navigateToLogoutScreen", "getHostPackageName", "checkBankCoreModulesInitialised", "isModuleInitialised", "Lkotlin/Function1;", "paymentsbank_consumerAppRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public interface IPaymentsBankListener {
    void checkAndInitiateDeviceBinding(AppCompatActivity activity, DeviceBindingConfig deviceBindingConfig, PBServiceDelegate pbServiceDelegate);

    void checkAndInitiateDeviceBindingBankAuth(AppCompatActivity activity, DeviceBindingConfig deviceBindingConfig, PBServiceDelegate pbServiceDelegate);

    void checkBankCoreModulesInitialised(Context context, Function1<? super Boolean, Unit> isModuleInitialised);

    void checkDeepLink(Context context, String url);

    boolean checkDeepLinking(Context context, String url);

    Class<?> getAJRForgotPasscodeClass();

    Class<?> getAJRForgotPasswordClass();

    Class<?> getAddMoneyToPPBActivityClass();

    Context getApplicationContext();

    ContextWrapper getBaseContext(Context context);

    boolean getBooleanFromGTM(String key, boolean defaultValue);

    String getBuildConfigBuildType();

    String getClient();

    Class<?> getEmbeddedWebViewActivityClass();

    String getGetBuildConfigFlavor();

    String getHostAppName();

    String getHostPackageName();

    int getIntFromGTM(String key);

    Class<?> getMainActivityClass();

    Class<?> getMoneyTransferActivityV3Class();

    String getOCLStringFromGTM(String key);

    String getStringFromGTM(String key);

    void handleSessionTimeOut(Activity activity, String targetClassName, Bundle bundle, Exception error1, boolean finishCurrent, boolean startForResult);

    boolean isDeviceBindingExist(String verticalName);

    boolean isDeviceBindingExistBankAuth(String verticalName);

    boolean isInstanceOfAJRMainActivity(Activity activity);

    void logHawkEyeEventForRootedDeviceCheck(Context context, String screenName, String flowName, String errorMsg, String CustomMsg);

    void navigateToLogoutScreen(Activity activity);

    void openCstWithBundle(Context context, Bundle bundle);

    void openHelpAndSupport(Context mContext, boolean b10);

    void openInnerSavingAccPasscodeActivity(Context context, String mSavingsAccBalanceString, String mAccountNumber, String totalBalance, String accType);

    void openLandingActivity(Activity activity);

    void openLanguageChangeActivity(Activity activity);

    void openPaySendActivityForActivatingPDC(Context context);

    void openSavingPassbookWithBalance(Context context, String mSavingsAccBalanceString, String mAccountNumber);

    void sendCustomEventWithMap(String event, HashMap<String, Object> map, Context context);

    void sendCustomGTMEvents(Context activity, String bank_saving_account, String pay_icon_clicked, String s10, String s11, String s12, String new_bank);

    void sendCustomGTMEvents(Context context, String category, String action, HashMap<String, Object> eventMap, String screenName, String verticalId, String analytics, Boolean isPulse);

    void sendCustomGTMEventsNew(Context context, String category, String action, ArrayList<String> labels, String value, String screenName, String verticalId);

    void sendNewCustomGTMEvents(Context context, String category, String action, String label, String label2, String value, String screenName, String verticalId);

    void sendOpenScreenWithDeviceInfo(String screenName, String vertical, Context context);

    void setBankPassCodeInAJRMainActivity(Activity activity, boolean showBankPasscode);

    void setPassCodeConsentSuccess();

    boolean showBankPassCode(Activity activity);
}
