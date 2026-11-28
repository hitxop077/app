package net.one97.paytm.dynamic.module.gold;

import android.app.Activity;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import android.webkit.URLUtil;
import java.util.Locale;
import java.util.Set;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import net.one97.paytm.deeplink.DeepLinkData;
import net.one97.paytm.deeplink.UjGBKKw;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.paytm.scanner.utils.ScanNPayPaymentsConstants;
import net.one97.storefront.utils.SFConstants;
import p480pl.MY3jR;
import p497q7.SFMiYa;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\b\bÇ\u0002\u0018\u00002\u00020\u0001:\u0001\u001bB\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J0\u0010\b\u001a\u00020\t2\b\u0010\n\u001a\u0004\u0018\u00010\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\u00052\b\u0010\r\u001a\u0004\u0018\u00010\u00072\b\u0010\u000e\u001a\u0004\u0018\u00010\u000fH\u0002J\u001a\u0010\u0010\u001a\u00020\t2\b\u0010\u0011\u001a\u0004\u0018\u00010\u000b2\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007J\u0018\u0010\u0012\u001a\u00020\t2\u0006\u0010\u0011\u001a\u00020\u000b2\u0006\u0010\u0013\u001a\u00020\u0014H\u0002J\u0010\u0010\u0015\u001a\u00020\t2\u0006\u0010\u0016\u001a\u00020\u0014H\u0002J\u0010\u0010\u0017\u001a\u00020\t2\u0006\u0010\u0011\u001a\u00020\u000bH\u0002J\n\u0010\u0018\u001a\u0004\u0018\u00010\u000fH\u0002J\n\u0010\u0019\u001a\u0004\u0018\u00010\u0005H\u0003J\b\u0010\u001a\u001a\u00020\u0005H\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u0010\u0010\u0006\u001a\u0004\u0018\u00010\u0007X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u001c"}, d2 = {"Lnet/one97/paytm/dynamic/module/gold/GoldModuleHelper;", "", "<init>", "()V", "jsBundleVersion", "", "deepLinkData", "Lnet/one97/paytm/deeplink/DeepLinkData;", "loadPage", "", "context", "Landroid/app/Activity;", "url", "deepLinkUri", ScanNPayPaymentsConstants.KEY_BUNDLE, "Landroid/os/Bundle;", "loadGoldControllerActivity", "activity", "openH5InitActivity", "pageIntent", "Landroid/content/Intent;", "checkForDeepLinkIntent", SDKConstants.PUSH_FROM_INTENT, "launchH5Page", "getH5ParamsBundle", "getBundleUrl", "getBuildType", "GoldConstant", "Jarvis_paytmRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class GoldModuleHelper {
    private static DeepLinkData deepLinkData = null;
    private static final String jsBundleVersion = "3";
    public static final GoldModuleHelper INSTANCE = new GoldModuleHelper();
    public static final int $stable = 8;

    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\b"}, d2 = {"Lnet/one97/paytm/dynamic/module/gold/GoldModuleHelper$GoldConstant;", "", "<init>", "()V", "EXTRA_DEEP_LINK_DATA", "", "GOLD_VERTICAL_NAME", "GOLD_UNIQUE_ID", "Jarvis_paytmRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class GoldConstant {
        public static final int $stable = 0;
        public static final String EXTRA_DEEP_LINK_DATA = "EXTRA_DEEP_LINK_DATA";
        public static final String GOLD_UNIQUE_ID = "e9cb11f8ff1da1ee4eaa7b2d4c33f89a983175ca";
        public static final String GOLD_VERTICAL_NAME = "gold";
        public static final GoldConstant INSTANCE = new GoldConstant();

        private GoldConstant() {
        }
    }

    private GoldModuleHelper() {
    }

    private final void checkForDeepLinkIntent(Intent intent) {
        if (intent.getExtras() == null || !intent.hasExtra("EXTRA_DEEP_LINK_DATA")) {
            return;
        }
        deepLinkData = (DeepLinkData) intent.getParcelableExtra("EXTRA_DEEP_LINK_DATA");
    }

    private final String getBuildType() {
        String strELbhX59K = MY3jR.eLbhX59K();
        Intrinsics.checkNotNullExpressionValue(strELbhX59K, "getBuildType(...)");
        return strELbhX59K;
    }

    private final String getBundleUrl() {
        String str = (TextUtils.isEmpty(getBuildType()) || !getBuildType().equals(SDKConstants.KEY_STAGING_API)) ? "https://paytm.com/digitalgoldV2" : "https://staging.paytm.com/digitalgoldV2";
        DeepLinkData deepLinkData2 = deepLinkData;
        String str2 = "&ver=3";
        if (deepLinkData2 != null) {
            Intrinsics.checkNotNull(deepLinkData2);
            if (deepLinkData2.getMDeepLinkUri() != null) {
                DeepLinkData deepLinkData3 = deepLinkData;
                Intrinsics.checkNotNull(deepLinkData3);
                String[] strArr = (String[]) new Regex("\\?").split(String.valueOf(deepLinkData3.getMDeepLinkUri()), 0).toArray(new String[0]);
                if (strArr.length == 2) {
                    str2 = "&ver=3&" + strArr[1];
                }
            }
            DeepLinkData deepLinkData4 = deepLinkData;
            Intrinsics.checkNotNull(deepLinkData4);
            if (!TextUtils.isEmpty(deepLinkData4.getUrlType())) {
                DeepLinkData deepLinkData5 = deepLinkData;
                Intrinsics.checkNotNull(deepLinkData5);
                if (!StringsKt.equals(deepLinkData5.getUrlType(), SFMiYa.URL_TYPE_GOLD, true)) {
                    DeepLinkData deepLinkData6 = deepLinkData;
                    Intrinsics.checkNotNull(deepLinkData6);
                    if (!StringsKt.equals(deepLinkData6.getUrlType(), "gold", true)) {
                        DeepLinkData deepLinkData7 = deepLinkData;
                        Intrinsics.checkNotNull(deepLinkData7);
                        str2 = str2 + "&pageName=" + deepLinkData7.getUrlType();
                    }
                }
            }
            try {
                DeepLinkData deepLinkData8 = deepLinkData;
                Intrinsics.checkNotNull(deepLinkData8);
                Uri uriBuild = Uri.parse(deepLinkData8.getMDeepLinkUrl()).buildUpon().build();
                Intrinsics.checkNotNullExpressionValue(uriBuild, "build(...)");
                Set<String> queryParameterNames = uriBuild.getQueryParameterNames();
                Intrinsics.checkNotNullExpressionValue(queryParameterNames, "getQueryParameterNames(...)");
                if (queryParameterNames.size() > 0) {
                    String str3 = uriBuild.getQueryParameters("order_id").get(0);
                    Intrinsics.checkNotNullExpressionValue(str3, "get(...)");
                    String str4 = str3;
                    String str5 = uriBuild.getQueryParameters(SFMiYa.ORDER_SUMMARY_TYPE).get(0);
                    Intrinsics.checkNotNullExpressionValue(str5, "get(...)");
                    String str6 = str5;
                    if (!TextUtils.isEmpty(str4) && !TextUtils.isEmpty(str6)) {
                        String lowerCase = str6.toLowerCase(Locale.ROOT);
                        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
                        if (Intrinsics.areEqual(lowerCase, "gold")) {
                            str2 = str2 + "&orderId=" + str4;
                            str = str + "/orderConfirmation";
                        }
                    }
                }
            } catch (Exception unused) {
            }
        }
        return str + "?os=android" + str2;
    }

    private final Bundle getH5ParamsBundle() {
        Bundle bundle = new Bundle();
        bundle.putBoolean("canPullDown", false);
        bundle.putBoolean("pullRefresh", false);
        bundle.putBoolean("paytmShowTitleBar", false);
        bundle.putBoolean("titleVerticalDivider", false);
        bundle.putString("paytmChangeStatusBarColor", SFConstants.SF_WHITE_COLOR_CONSTANT);
        bundle.putString("paytmChangeBackButtonColor", "#000000");
        bundle.putString("showProgress", "NO");
        bundle.putString("showLoading", "YES");
        bundle.putInt("statusBarStyle", 1);
        return bundle;
    }

    private final void launchH5Page(Activity activity) {
        String bundleUrl = getBundleUrl();
        if (URLUtil.isValidUrl(bundleUrl)) {
            loadPage(activity, bundleUrl, deepLinkData, getH5ParamsBundle());
        }
    }

    private final void loadPage(Activity context, String url, DeepLinkData deepLinkUri, Bundle bundle) {
        if (URLUtil.isValidUrl(url)) {
            if (url != null) {
                UjGBKKw.qLLw0g().n84TFkA9("gold", GoldConstant.GOLD_UNIQUE_ID, url, bundle, deepLinkUri != null ? deepLinkUri.getMDeepLinkUrl() : null, false, context);
            }
        } else if (context != null) {
            context.finish();
        }
    }

    private final void openH5InitActivity(Activity activity, Intent pageIntent) {
        checkForDeepLinkIntent(pageIntent);
        launchH5Page(activity);
    }

    public final void loadGoldControllerActivity(Activity activity, DeepLinkData deepLinkData2) {
        if (activity != null) {
            Intent intent = new Intent();
            intent.putExtra("EXTRA_DEEP_LINK_DATA", deepLinkData2);
            INSTANCE.openH5InitActivity(activity, intent);
            activity.finish();
        }
    }
}
