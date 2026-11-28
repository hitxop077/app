package net.one97.paytm.upgradeKyc.helper;

import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.Intent;
import android.view.ContextThemeWrapper;
import android.widget.LinearLayout;
import com.paytmbank.commontools.appmanager.BankAppManager;
import com.paytmbank.erroranalytics.network.PBHawkeyeErrorHandler;
import com.paytmbank.paymentsBank.activity.RootedDeviceActivity;
import com.paytmbank.paymentsBank.utils.PBUtils;
import com.paytmbank.upgradeKyc.helper.UpgradeKycHelper;
import com.paytmbank.upgradeKyc.helper.UpgradeKycListener;
import java.util.ArrayList;
import java.util.HashMap;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.AJREmbedWebView;
import net.one97.paytm.app.CJRJarvisApplication;
import net.one97.paytm.auth.activity.AJRAuthActivity;
import net.one97.paytm.deeplink.Gyx10a;
import net.one97.paytm.gtm.LNd998w;
import net.one97.paytm.landingpage.activity.AJRMainActivity;
import net.one97.paytm.utils.PGzD6265;
import net.one97.paytm.utils.YcaGN;
import p563se.W7Cnq5;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public final class MY3jR implements UpgradeKycListener {
    public static MY3jR aXYSYCVY;
    public static final C2040MY3jR eszJ2B0a = new C2040MY3jR(null);

    /* JADX INFO: renamed from: net.one97.paytm.upgradeKyc.helper.MY3jR$MY3jR, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Obfuscated */
    public static final class C2040MY3jR {
        public /* synthetic */ C2040MY3jR(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final void eszJ2B0a() {
            if (MY3jR.aXYSYCVY == null) {
                MY3jR.aXYSYCVY = new MY3jR();
                UpgradeKycHelper.Companion companion = UpgradeKycHelper.INSTANCE;
                MY3jR mY3jR = MY3jR.aXYSYCVY;
                Intrinsics.checkNotNull(mY3jR);
                companion.initialize(mY3jR);
            }
        }

        public C2040MY3jR() {
        }
    }

    @Override // com.paytmbank.upgradeKyc.helper.UpgradeKycListener
    public boolean checkDeepLinking(Context context, String url) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(url, "url");
        return Gyx10a.MY3jR.qLLw0g(Gyx10a.eszJ2B0a, context, url, null, null, 8, null);
    }

    public final String eLbhX59K(String str) {
        return PBUtils.INSTANCE.checkAndGetCorrectVerticalName(str, true);
    }

    @Override // com.paytmbank.upgradeKyc.helper.UpgradeKycListener
    public int getAppVersionCode(Context applicationContext) {
        Intrinsics.checkNotNullParameter(applicationContext, "applicationContext");
        return 722046;
    }

    @Override // com.paytmbank.upgradeKyc.helper.UpgradeKycListener
    public Context getApplicationContext() {
        return CJRJarvisApplication.INSTANCE.aXYSYCVY();
    }

    @Override // com.paytmbank.upgradeKyc.helper.UpgradeKycListener
    public ContextWrapper getBaseContext(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        ContextThemeWrapper contextThemeWrapperOsx7Pl0E = W7Cnq5.osx7Pl0E(context);
        Intrinsics.checkNotNullExpressionValue(contextThemeWrapperOsx7Pl0E, "wrapContext(...)");
        return contextThemeWrapperOsx7Pl0E;
    }

    @Override // com.paytmbank.upgradeKyc.helper.UpgradeKycListener
    public boolean getBooleanFromGTM(String key, boolean z10) {
        Intrinsics.checkNotNullParameter(key, "key");
        return BankAppManager.INSTANCE.aXYSYCVY().getBoolean(key, z10);
    }

    @Override // com.paytmbank.upgradeKyc.helper.UpgradeKycListener
    public String getBuildConfigBuildType() {
        return p480pl.MY3jR.eLbhX59K();
    }

    @Override // com.paytmbank.upgradeKyc.helper.UpgradeKycListener
    public String getBuildConfigFlavour() {
        return "paytm";
    }

    @Override // com.paytmbank.upgradeKyc.helper.UpgradeKycListener
    public String getEmbedWebViewClassName() {
        String name = AJREmbedWebView.class.getName();
        Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
        return name;
    }

    @Override // com.paytmbank.upgradeKyc.helper.UpgradeKycListener
    public String getHostAppName() {
        return "";
    }

    @Override // com.paytmbank.upgradeKyc.helper.UpgradeKycListener
    public String getHostPackageName() {
        return "net.one97.paytm";
    }

    @Override // com.paytmbank.upgradeKyc.helper.UpgradeKycListener
    public int getIntFromGTM(String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        return BankAppManager.getInteger$default(BankAppManager.INSTANCE.aXYSYCVY(), key, 0, 2, null);
    }

    @Override // com.paytmbank.upgradeKyc.helper.UpgradeKycListener
    public String getLandingActivityClassName() {
        String name = AJRMainActivity.class.getName();
        Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
        return name;
    }

    @Override // com.paytmbank.upgradeKyc.helper.UpgradeKycListener
    public Intent getSplashScreenIntent(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return YcaGN.eszJ2B0a.zDWsfFRp(context);
    }

    @Override // com.paytmbank.upgradeKyc.helper.UpgradeKycListener
    public String getStringFromGTM(String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        return BankAppManager.getString$default(BankAppManager.INSTANCE.aXYSYCVY(), key, null, 2, null);
    }

    @Override // com.paytmbank.upgradeKyc.helper.UpgradeKycListener
    public void logHawkEyeEventForRootedDeviceCheck(Context context, String screenName, String flowName, String errorMsg, String customMsg) {
        Intrinsics.checkNotNullParameter(screenName, "screenName");
        Intrinsics.checkNotNullParameter(flowName, "flowName");
        Intrinsics.checkNotNullParameter(errorMsg, "errorMsg");
        Intrinsics.checkNotNullParameter(customMsg, "customMsg");
        if (context != null) {
            PBHawkeyeErrorHandler.PBHawkEyePayload pBHawkEyePayload = new PBHawkeyeErrorHandler.PBHawkEyePayload();
            pBHawkEyePayload.setVerticalName("PB_KYC");
            pBHawkEyePayload.setScreenName(screenName);
            pBHawkEyePayload.setFlownName(flowName);
            pBHawkEyePayload.setErrorMsg(errorMsg);
            pBHawkEyePayload.setCustomMessage(customMsg);
            pBHawkEyePayload.setUserFacing("None");
            PBHawkeyeErrorHandler.INSTANCE.sendEventToPaytmBankErrorAnalytics(pBHawkEyePayload, PBHawkeyeErrorHandler.EventType.LocalError.getStringValue(), context, true);
        }
    }

    @Override // com.paytmbank.upgradeKyc.helper.UpgradeKycListener
    public void openAJRAuthActivity(Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intent intent = new Intent(activity, (Class<?>) AJRAuthActivity.class);
        intent.putExtra("authError", true);
        intent.setFlags(67108864);
        activity.startActivity(intent);
        activity.finish();
    }

    @Override // com.paytmbank.upgradeKyc.helper.UpgradeKycListener
    public void openAccountScreen(Context ctx) {
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        Gyx10a.MY3jR.qLLw0g(Gyx10a.eszJ2B0a, ctx, "paytmmp://mini-app?aId=c16ff022b4bd1378ca02214ec26e41250ed5b542&data=eyJwYXJhbXMiOiI/IiwicGF0aCI6Ii9oNS1zZXR0aW5nc3Z1ZS92Mi9pbmRleC5odG1sIy9oNS1zZXR0aW5ncy9wcm9maWxlLXNldHRpbmdzP2xhbmRpbmc9dHJ1ZSIsInNwYXJhbXMiOnsicHVsbFJlZnJlc2giOmZhbHNlLCJjYW5QdWxsRG93biI6ZmFsc2UsInNob3dUaXRsZUJhciI6dHJ1ZSwic2hvd0Nyb3NzQnV0dG9uIjpmYWxzZSwiY2xvc2VCdXR0b25WaXNpYmxlIjpmYWxzZSwicGF5dG1DaGFuZ2VCYWNrQnV0dG9uQ29sb3IiOiIjMDAwMDAwIiwiZGVmYXVsdFRpdGxlIjoiICJ9fQ==", null, null, 8, null);
    }

    @Override // com.paytmbank.upgradeKyc.helper.UpgradeKycListener
    public void openRootedDeviceActivity(Activity activity, int i10) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intent intent = new Intent(activity, (Class<?>) RootedDeviceActivity.class);
        intent.putExtra("screenFor", i10);
        activity.startActivity(intent);
        activity.finish();
    }

    @Override // com.paytmbank.upgradeKyc.helper.UpgradeKycListener
    public void sendCustomEventWithMap(String eventName, HashMap eventMap, Context context) {
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        Intrinsics.checkNotNullParameter(eventMap, "eventMap");
        Intrinsics.checkNotNullParameter(context, "context");
        if (!eventMap.containsKey("vertical_name") || eventMap.get("vertical_name") == null) {
            eventMap.put("vertical_name", eLbhX59K(""));
        } else {
            eventMap.put("vertical_name", eLbhX59K(String.valueOf(eventMap.get("vertical_name"))));
        }
        LNd998w.jwHWK(eventName, eventMap, context);
    }

    @Override // com.paytmbank.upgradeKyc.helper.UpgradeKycListener
    public void sendCustomGTMEvents(Context context, String category, String action, HashMap map, String screenName, String verticalId, String analytics, boolean z10) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(category, "category");
        Intrinsics.checkNotNullParameter(action, "action");
        Intrinsics.checkNotNullParameter(screenName, "screenName");
        Intrinsics.checkNotNullParameter(verticalId, "verticalId");
        Intrinsics.checkNotNullParameter(analytics, "analytics");
        LNd998w.h50zL1N(context, category, action, map, screenName, eLbhX59K(verticalId), analytics, true);
    }

    @Override // com.paytmbank.upgradeKyc.helper.UpgradeKycListener
    public void sendNewCustomGTMEventsWithMultipleLabel(Context context, String category, String action, ArrayList labels, String value, String screenName, String verticalId) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(category, "category");
        Intrinsics.checkNotNullParameter(action, "action");
        Intrinsics.checkNotNullParameter(labels, "labels");
        Intrinsics.checkNotNullParameter(value, "value");
        Intrinsics.checkNotNullParameter(screenName, "screenName");
        Intrinsics.checkNotNullParameter(verticalId, "verticalId");
        LNd998w.iH2Sq1o7(context, category, action, labels, value, screenName, eLbhX59K(verticalId));
    }

    @Override // com.paytmbank.upgradeKyc.helper.UpgradeKycListener
    public void sendOpenScreenWithDeviceInfo(String screenName, String vertical, Context context) {
        Intrinsics.checkNotNullParameter(screenName, "screenName");
        Intrinsics.checkNotNullParameter(vertical, "vertical");
        Intrinsics.checkNotNullParameter(context, "context");
        LNd998w.wsnPLH(screenName, eLbhX59K(vertical), context);
    }

    @Override // com.paytmbank.upgradeKyc.helper.UpgradeKycListener
    public void setUpBottomTabs(Activity activity, LinearLayout container) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(container, "container");
        PGzD6265.f4bPf(activity, container);
    }
}
