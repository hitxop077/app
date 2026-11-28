package net.one97.paytm.dynamic.module.money;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import android.webkit.URLUtil;
import com.paytmmoney.lite.mod.helper.CJRConstants;
import com.paytmmoney.lite.mod.helper.IMoneyListener;
import com.paytmmoney.lite.mod.util.MoneyUtils;
import com.paytmmoney.lite.mod.util.PMConstants;
import java.util.HashMap;
import java.util.Objects;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.auth.activity.AJRAuthActivity;
import net.one97.paytm.deeplink.UjGBKKw;
import net.one97.paytm.gtm.GTMLoader;
import net.one97.paytm.passbook.tags.v3.TxnTagBottomSheetV3;
import net.one97.paytm.scanner.utils.ScanNPayPaymentsConstants;
import p480pl.MY3jR;
import p497q7.LNd998w;
import p497q7.Lx1jI;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0000\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u000e\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\b\u0010\u0007\u001a\u00020\u0005H\u0016J\b\u0010\b\u001a\u00020\u0005H\u0016J\u0014\u0010\t\u001a\u0004\u0018\u00010\u00052\b\u0010\n\u001a\u0004\u0018\u00010\u000bH\u0016J\u0012\u0010\f\u001a\u00020\r2\b\u0010\n\u001a\u0004\u0018\u00010\u000bH\u0016J\n\u0010\u000e\u001a\u0004\u0018\u00010\u0005H\u0016J\u0012\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012H\u0002J\u001a\u0010\u0013\u001a\u00020\r2\b\u0010\u0011\u001a\u0004\u0018\u00010\u00122\u0006\u0010\u0014\u001a\u00020\u0005H\u0002J\u0012\u0010\u0015\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012H\u0016J\u0012\u0010\u0016\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012H\u0016J\u001e\u0010\u0017\u001a\u0004\u0018\u00010\u00182\b\u0010\n\u001a\u0004\u0018\u00010\u000b2\b\u0010\u0019\u001a\u0004\u0018\u00010\u0005H\u0016J\b\u0010\u001a\u001a\u00020\u0005H\u0016JD\u0010\u001b\u001a\u00020\u00102\b\u0010\n\u001a\u0004\u0018\u00010\u00122\b\u0010\u001c\u001a\u0004\u0018\u00010\u00052\b\u0010\u001d\u001a\u0004\u0018\u00010\u00052\b\u0010\u001e\u001a\u0004\u0018\u00010\u00052\b\u0010\u001f\u001a\u0004\u0018\u00010\u00052\b\u0010 \u001a\u0004\u0018\u00010!H\u0016J\u0012\u0010\"\u001a\u00020\u00052\b\u0010\n\u001a\u0004\u0018\u00010\u000bH\u0016J\u0012\u0010#\u001a\u00020\u00052\b\u0010\n\u001a\u0004\u0018\u00010\u000bH\u0016J\u0010\u0010$\u001a\u00020\u00052\u0006\u0010\u001e\u001a\u00020\u0005H\u0002JB\u0010%\u001a\u00020\u00102\b\u0010\n\u001a\u0004\u0018\u00010\u000b2\u0006\u0010&\u001a\u00020\u00052\u0006\u0010'\u001a\u00020\u00052\u0006\u0010(\u001a\u00020\u00052\u0006\u0010)\u001a\u00020\u00052\u0006\u0010*\u001a\u00020\u00052\u0006\u0010+\u001a\u00020\u0005H\u0016J\u001e\u0010,\u001a\u0004\u0018\u00010\u00052\b\u0010-\u001a\u0004\u0018\u00010\u00122\b\u0010.\u001a\u0004\u0018\u00010\u0005H\u0016R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000¨\u0006/"}, d2 = {"Lnet/one97/paytm/dynamic/module/money/PaytmMoneyModuleHelper;", "Lcom/paytmmoney/lite/mod/helper/IMoneyListener;", "<init>", "()V", "CLIENT_ID", "", "MINI_BUNDLE_VER", "getClientId", "getBuildType", "getUserId", "context", "Landroid/content/Context;", "isUserSignedIn", "", "getAppVersion", "openSmartLinkUrl", "", "activity", "Landroid/app/Activity;", "openPaytmMoneyNativeApp", "deepLinkData", "openHomePage", "openPaytmAuth", "getGtmValue", "", "key", "getAuthValue", "loadPage", "verticalName", "appUniqueId", "url", "deepLinkUri", ScanNPayPaymentsConstants.KEY_BUNDLE, "Landroid/os/Bundle;", "getSSOToken", "getUserPancard", "getGenericRequestParams", "sendAnalytics", "screenName", TxnTagBottomSheetV3.EVENT_CATEGORY, "eventAction", "eventLabel", "eventLabel2", "eventLabel3", "loadh5Deeplink", "p0", "p1", "Jarvis_paytmRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class PaytmMoneyModuleHelper implements IMoneyListener {
    public static final int $stable = 0;
    private static final String CLIENT_ID = "Paytm";
    public static final PaytmMoneyModuleHelper INSTANCE = new PaytmMoneyModuleHelper();
    private static final String MINI_BUNDLE_VER = "1";

    private PaytmMoneyModuleHelper() {
    }

    private final String getGenericRequestParams(String url) {
        String string = Uri.parse(url).buildUpon().appendQueryParameter("ver", "1").appendQueryParameter("origin", "paytm").build().toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }

    private final boolean openPaytmMoneyNativeApp(Activity activity, String deepLinkData) {
        if (Lx1jI.lAA5v0F(activity, PMConstants.PAYTM_MONEY_NATIVE_PACKAGE_NAME)) {
            try {
                Intent intent = new Intent();
                if (deepLinkData != null && deepLinkData.length() != 0) {
                    String deepLinkUriForNative = MoneyUtils.getDeepLinkUriForNative(Uri.parse(deepLinkData));
                    if (!TextUtils.isEmpty(deepLinkUriForNative)) {
                        intent.setAction("android.intent.action.VIEW");
                        intent.setData(Uri.parse(deepLinkUriForNative));
                    }
                }
                intent.addFlags(268435456);
                if (activity != null) {
                    activity.startActivity(intent);
                }
                if (activity == null) {
                    return true;
                }
                activity.finish();
                return true;
            } catch (Exception unused) {
            }
        }
        return false;
    }

    private final void openSmartLinkUrl(Activity activity) {
        Intent intent = new Intent("android.intent.action.VIEW", Uri.parse(PMConstants.PAYTM_MONEY_SMART_LINK));
        if (activity != null) {
            activity.startActivity(intent);
        }
        if (activity != null) {
            activity.finish();
        }
    }

    @Override // com.paytmmoney.lite.mod.helper.IMoneyListener
    public String getAppVersion() {
        return "10.86.13";
    }

    @Override // com.paytmmoney.lite.mod.helper.IMoneyListener
    public String getAuthValue() {
        return "Basic bWFya2V0LWFwcDo5YTA3MTc2Mi1hNDk5LTRiZDktOTE0YS00MzYxZTdjM2Y0YmM=";
    }

    @Override // com.paytmmoney.lite.mod.helper.IMoneyListener
    public String getBuildType() {
        String strELbhX59K = MY3jR.eLbhX59K();
        Intrinsics.checkNotNullExpressionValue(strELbhX59K, "getBuildType(...)");
        return strELbhX59K;
    }

    @Override // com.paytmmoney.lite.mod.helper.IMoneyListener
    public String getClientId() {
        return "Paytm";
    }

    @Override // com.paytmmoney.lite.mod.helper.IMoneyListener
    public Object getGtmValue(Context context, String key) {
        if (Intrinsics.areEqual(key, CJRConstants.GTM_H5_BUNDLE_KEY)) {
            return GTMLoader.pGHyP().yRhi0ouT();
        }
        if (Intrinsics.areEqual(key, CJRConstants.GTM_IS_LITE_ON_KEY)) {
            return Boolean.valueOf(GTMLoader.pGHyP().ajI4U());
        }
        return null;
    }

    @Override // com.paytmmoney.lite.mod.helper.IMoneyListener
    public String getSSOToken(Context context) {
        String strD3penA = LNd998w.d3penA(context);
        Intrinsics.checkNotNullExpressionValue(strD3penA, "getSSOToken(...)");
        return strD3penA;
    }

    @Override // com.paytmmoney.lite.mod.helper.IMoneyListener
    public String getUserId(Context context) {
        return LNd998w.gOqrBax(context);
    }

    @Override // com.paytmmoney.lite.mod.helper.IMoneyListener
    public String getUserPancard(Context context) {
        return "";
    }

    @Override // com.paytmmoney.lite.mod.helper.IMoneyListener
    public boolean isUserSignedIn(Context context) {
        return LNd998w.iQPti(context);
    }

    @Override // com.paytmmoney.lite.mod.helper.IMoneyListener
    public void loadPage(Activity context, String verticalName, String appUniqueId, String url, String deepLinkUri, Bundle bundle) {
        Objects.toString(context);
        Objects.toString(bundle);
        String genericRequestParams = url != null ? INSTANCE.getGenericRequestParams(url) : null;
        if (!URLUtil.isValidUrl(genericRequestParams)) {
            if (deepLinkUri == null || !INSTANCE.openPaytmMoneyNativeApp(context, deepLinkUri)) {
                openSmartLinkUrl(context);
                return;
            }
            return;
        }
        if (genericRequestParams == null || verticalName == null || appUniqueId == null) {
            return;
        }
        UjGBKKw.qLLw0g().n84TFkA9(verticalName, appUniqueId, genericRequestParams, bundle, deepLinkUri, false, context);
    }

    @Override // com.paytmmoney.lite.mod.helper.IMoneyListener
    public String loadh5Deeplink(Activity p10, String p11) {
        return "";
    }

    @Override // com.paytmmoney.lite.mod.helper.IMoneyListener
    public void openPaytmAuth(Activity activity) {
        Intent intent = new Intent(activity, (Class<?>) AJRAuthActivity.class);
        if (activity != null) {
            activity.startActivityForResult(intent, 3);
        }
    }

    @Override // com.paytmmoney.lite.mod.helper.IMoneyListener
    public void sendAnalytics(Context context, String screenName, String eventCategory, String eventAction, String eventLabel, String eventLabel2, String eventLabel3) {
        Intrinsics.checkNotNullParameter(screenName, "screenName");
        Intrinsics.checkNotNullParameter(eventCategory, "eventCategory");
        Intrinsics.checkNotNullParameter(eventAction, "eventAction");
        Intrinsics.checkNotNullParameter(eventLabel, "eventLabel");
        Intrinsics.checkNotNullParameter(eventLabel2, "eventLabel2");
        Intrinsics.checkNotNullParameter(eventLabel3, "eventLabel3");
        HashMap map = new HashMap();
        map.put("event_category", eventCategory);
        map.put("event_action", eventAction);
        map.put("event_label", eventLabel);
        map.put("event_label2", eventLabel2);
        map.put("event_label3", eventLabel3);
        net.one97.paytm.gtm.LNd998w.oZuW0(context, "", "custom_event", screenName, map, "PaytmMoneyModuleHelper sendAnalytics");
    }

    @Override // com.paytmmoney.lite.mod.helper.IMoneyListener
    public void openHomePage(Activity activity) {
    }
}
