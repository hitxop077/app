package com.paytmbank.upgradeKyc.helper;

import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.Intent;
import android.widget.LinearLayout;
import java.util.ArrayList;
import java.util.HashMap;
import kotlin.Metadata;
import p497q7.SFMiYa;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000d\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0011\bg\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&J\b\u0010\u0004\u001a\u00020\u0005H&J\u0010\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u0003H&J\u0018\u0010\t\u001a\u00020\n2\u0006\u0010\b\u001a\u00020\u00032\u0006\u0010\u000b\u001a\u00020\u0005H&JP\u0010\f\u001a\u00020\r2\u0006\u0010\b\u001a\u00020\u00032\u0006\u0010\u000e\u001a\u00020\u00052\u0006\u0010\u000f\u001a\u00020\u00052\u0016\u0010\u0010\u001a\u0012\u0012\u0004\u0012\u00020\u00050\u0011j\b\u0012\u0004\u0012\u00020\u0005`\u00122\u0006\u0010\u0013\u001a\u00020\u00052\u0006\u0010\u0014\u001a\u00020\u00052\u0006\u0010\u0015\u001a\u00020\u0005H&J \u0010\u0016\u001a\u00020\r2\u0006\u0010\u0014\u001a\u00020\u00052\u0006\u0010\u0017\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0003H&J\u0012\u0010\u0018\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0019\u001a\u00020\u0005H&J\u0018\u0010\u001a\u001a\u00020\n2\u0006\u0010\u0019\u001a\u00020\u00052\u0006\u0010\u001b\u001a\u00020\nH&J\u0010\u0010\u001c\u001a\u00020\u001d2\u0006\u0010\u0019\u001a\u00020\u0005H&J<\u0010\u001e\u001a\u00020\r2\u0006\u0010\u001f\u001a\u00020\u00052\"\u0010 \u001a\u001e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00010!j\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0001`\"2\u0006\u0010\b\u001a\u00020\u0003H&J\b\u0010#\u001a\u00020\u0005H&J\u0018\u0010$\u001a\u00020\r2\u0006\u0010%\u001a\u00020&2\u0006\u0010'\u001a\u00020(H&J\u0010\u0010)\u001a\u00020\r2\u0006\u0010*\u001a\u00020\u0003H&J\u0010\u0010+\u001a\u00020,2\u0006\u0010\b\u001a\u00020\u0003H&Jh\u0010-\u001a\u00020\r2\u0006\u0010\b\u001a\u00020\u00032\u0006\u0010\u000e\u001a\u00020\u00052\u0006\u0010\u000f\u001a\u00020\u00052&\u0010 \u001a\"\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0001\u0018\u00010!j\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0001\u0018\u0001`\"2\u0006\u0010\u0014\u001a\u00020\u00052\u0006\u0010\u0015\u001a\u00020\u00052\u0006\u0010.\u001a\u00020\u00052\u0006\u0010/\u001a\u00020\nH&J\u0010\u00100\u001a\u00020\r2\u0006\u0010%\u001a\u00020&H&J\u0010\u00101\u001a\u00020\u001d2\u0006\u00102\u001a\u00020\u0003H&J2\u00103\u001a\u00020\r2\b\u0010\b\u001a\u0004\u0018\u00010\u00032\u0006\u0010\u0014\u001a\u00020\u00052\u0006\u00104\u001a\u00020\u00052\u0006\u00105\u001a\u00020\u00052\u0006\u00106\u001a\u00020\u0005H&J\u0018\u00107\u001a\u00020\r2\u0006\u0010%\u001a\u00020&2\u0006\u00108\u001a\u00020\u001dH&J\n\u00109\u001a\u0004\u0018\u00010\u0005H&J\n\u0010:\u001a\u0004\u0018\u00010\u0005H&J\n\u0010;\u001a\u0004\u0018\u00010\u0005H&J\b\u0010<\u001a\u00020\u0005H&¨\u0006="}, d2 = {"Lcom/paytmbank/upgradeKyc/helper/UpgradeKycListener;", "", "getApplicationContext", "Landroid/content/Context;", "getLandingActivityClassName", "", "getBaseContext", "Landroid/content/ContextWrapper;", "context", "checkDeepLinking", "", "url", "sendNewCustomGTMEventsWithMultipleLabel", "", "category", "action", "labels", "Ljava/util/ArrayList;", "Lkotlin/collections/ArrayList;", "value", "screenName", SFMiYa.CST_NEW_FLOW_VERTICAL_ID, "sendOpenScreenWithDeviceInfo", "vertical", "getStringFromGTM", "key", "getBooleanFromGTM", "defaultValue", "getIntFromGTM", "", "sendCustomEventWithMap", "eventName", "eventMap", "Ljava/util/HashMap;", "Lkotlin/collections/HashMap;", "getEmbedWebViewClassName", "setUpBottomTabs", "activity", "Landroid/app/Activity;", "container", "Landroid/widget/LinearLayout;", "openAccountScreen", "ctx", "getSplashScreenIntent", "Landroid/content/Intent;", "sendCustomGTMEvents", "analytics", "isPulse", "openAJRAuthActivity", "getAppVersionCode", "applicationContext", "logHawkEyeEventForRootedDeviceCheck", "flowName", "errorMsg", "customMsg", "openRootedDeviceActivity", "screenFor", "getBuildConfigFlavour", "getBuildConfigBuildType", "getHostAppName", "getHostPackageName", "kyc_consumerAppRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public interface UpgradeKycListener {
    boolean checkDeepLinking(Context context, String url);

    int getAppVersionCode(Context applicationContext);

    Context getApplicationContext();

    ContextWrapper getBaseContext(Context context);

    boolean getBooleanFromGTM(String key, boolean defaultValue);

    String getBuildConfigBuildType();

    String getBuildConfigFlavour();

    String getEmbedWebViewClassName();

    String getHostAppName();

    String getHostPackageName();

    int getIntFromGTM(String key);

    String getLandingActivityClassName();

    Intent getSplashScreenIntent(Context context);

    String getStringFromGTM(String key);

    void logHawkEyeEventForRootedDeviceCheck(Context context, String screenName, String flowName, String errorMsg, String customMsg);

    void openAJRAuthActivity(Activity activity);

    void openAccountScreen(Context ctx);

    void openRootedDeviceActivity(Activity activity, int screenFor);

    void sendCustomEventWithMap(String eventName, HashMap<String, Object> eventMap, Context context);

    void sendCustomGTMEvents(Context context, String category, String action, HashMap<String, Object> eventMap, String screenName, String verticalId, String analytics, boolean isPulse);

    void sendNewCustomGTMEventsWithMultipleLabel(Context context, String category, String action, ArrayList<String> labels, String value, String screenName, String verticalId);

    void sendOpenScreenWithDeviceInfo(String screenName, String vertical, Context context);

    void setUpBottomTabs(Activity activity, LinearLayout container);
}
