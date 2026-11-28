package net.one97.paytm.nativesdk.Utils;

import android.app.Activity;
import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.content.res.Resources;
import android.graphics.Point;
import android.os.Build;
import android.telephony.SubscriptionInfo;
import android.telephony.SubscriptionManager;
import android.telephony.TelephonyManager;
import android.text.TextUtils;
import android.util.DisplayMetrics;
import android.view.Display;
import android.view.WindowManager;
import java.net.URLEncoder;
import java.util.List;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.paytm.nativesdk.MerchantBL;
import net.one97.paytm.nativesdk.PaytmSDK;
import net.one97.paytm.nativesdk.orflow.promo.utils.Constants;
import net.one97.storefront.utils.SFConstants;
import p021ai.protectt.app.security.attestation.RkpDetection;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0007\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\b\u0010\u0006\u001a\u00020\u0007H\u0007J\n\u0010\b\u001a\u0004\u0018\u00010\u0005H\u0007J\u0010\u0010\t\u001a\u00020\u00052\u0006\u0010\n\u001a\u00020\u000bH\u0007J\b\u0010\f\u001a\u00020\u0005H\u0007J\u0012\u0010\r\u001a\u0004\u0018\u00010\u00052\u0006\u0010\n\u001a\u00020\u000bH\u0007J\u0010\u0010\u000e\u001a\u00020\u00052\u0006\u0010\n\u001a\u00020\u000bH\u0007J\u0010\u0010\u000f\u001a\u00020\u00072\u0006\u0010\u0010\u001a\u00020\u0011H\u0007J\u0010\u0010\u0012\u001a\u00020\u00072\u0006\u0010\u0010\u001a\u00020\u0011H\u0007J\u0010\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0010\u001a\u00020\u0011H\u0007J\u0012\u0010\u0015\u001a\u0004\u0018\u00010\u00052\u0006\u0010\n\u001a\u00020\u000bH\u0007J\n\u0010\u0016\u001a\u0004\u0018\u00010\u0005H\u0007J\u000e\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00190\u0018H\u0007J\u0010\u0010\u001a\u001a\u00020\u00052\u0006\u0010\n\u001a\u00020\u000bH\u0007J\u0010\u0010\u001b\u001a\u00020\u00052\u0006\u0010\n\u001a\u00020\u000bH\u0007J\u0010\u0010\u001c\u001a\u00020\u001d2\u0006\u0010\n\u001a\u00020\u000bH\u0007J\u0010\u0010\u001e\u001a\u00020\u001d2\u0006\u0010\n\u001a\u00020\u000bH\u0007J\u0010\u0010\u001f\u001a\u00020\u001d2\u0006\u0010\n\u001a\u00020\u000bH\u0007J\b\u0010 \u001a\u00020\u0005H\u0007J\b\u0010!\u001a\u00020\u0007H\u0007J\u0010\u0010\"\u001a\u00020\u00052\u0006\u0010\n\u001a\u00020\u000bH\u0007J\b\u0010#\u001a\u00020\u0005H\u0007J\u0010\u0010#\u001a\u00020\u00052\u0006\u0010\n\u001a\u00020\u000bH\u0007R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000¨\u0006$"}, d2 = {"Lnet/one97/paytm/nativesdk/Utils/DeviceInfoUtils;", "", "<init>", "()V", RkpDetection.RKP_TAG, "", "getOSVersion", "", "getOSReleaseVersion", "getVersionCode", "context", "Landroid/content/Context;", "getDeviceModelName", "getAppVersionName", "getScreenResolution", "getScreenHeight", "activity", "Landroid/app/Activity;", "getScreenWidth", "getDensity", "", "getSimSerialNumber", "getIccIds", "getAvailableSimCards", "", "Landroid/telephony/SubscriptionInfo;", "getSimRegisterInfo", "getDeviceID", "isTablet", "", "isPaytmApp", "isPlayStoreInstall", "getLocale", "getDefaultLanguageId", "getLanguage", "getMobile", "nativesdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class DeviceInfoUtils {
    public static final int $stable = 0;
    public static final DeviceInfoUtils INSTANCE = new DeviceInfoUtils();
    private static final String TAG = "DeviceInfoUtils";

    private DeviceInfoUtils() {
    }

    @JvmStatic
    public static final String getAppVersionName(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        try {
            return context.getPackageManager().getPackageInfo(context.getPackageName(), 0).versionName;
        } catch (Exception e10) {
            LogUtility.e(TAG, e10.getMessage());
            return null;
        }
    }

    @JvmStatic
    public static final List<SubscriptionInfo> getAvailableSimCards() {
        Context appContext = PaytmSDK.getAppContext();
        if (!com.paytm.utility.permission.VVpVRy.eLbhX59K(appContext, "android.permission.READ_PHONE_STATE")) {
            return CollectionsKt.emptyList();
        }
        Object systemService = appContext.getSystemService("telephony_subscription_service");
        Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.telephony.SubscriptionManager");
        List<SubscriptionInfo> activeSubscriptionInfoList = ((SubscriptionManager) systemService).getActiveSubscriptionInfoList();
        return activeSubscriptionInfoList == null ? CollectionsKt.emptyList() : activeSubscriptionInfoList;
    }

    @JvmStatic
    public static final int getDefaultLanguageId() {
        String language = Locale.getDefault().getLanguage();
        if (StringsKt.equals(language, "en", true)) {
            return 1;
        }
        if (StringsKt.equals(language, "hi", true)) {
            return 2;
        }
        if (StringsKt.equals(language, "ta", true)) {
            return 8;
        }
        if (StringsKt.equals(language, "te", true)) {
            return 9;
        }
        if (StringsKt.equals(language, "kn", true)) {
            return 7;
        }
        if (StringsKt.equals(language, "pa", true)) {
            return 11;
        }
        if (StringsKt.equals(language, "mr", true)) {
            return 5;
        }
        if (StringsKt.equals(language, "gu", true)) {
            return 10;
        }
        if (StringsKt.equals(language, "bn", true)) {
            return 3;
        }
        if (StringsKt.equals(language, "ml", true)) {
            return 6;
        }
        return StringsKt.equals(language, "or", true) ? 4 : 1;
    }

    @JvmStatic
    public static final float getDensity(Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        DisplayMetrics displayMetrics = new DisplayMetrics();
        activity.getWindowManager().getDefaultDisplay().getMetrics(displayMetrics);
        return displayMetrics.density;
    }

    @JvmStatic
    public static final String getDeviceID(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        String strBaBvqf = p497q7.Lx1jI.baBvqf(context, null);
        Intrinsics.checkNotNullExpressionValue(strBaBvqf, "getDeviceIdentifier(...)");
        return strBaBvqf;
    }

    @JvmStatic
    public static final String getDeviceModelName() {
        String strEncode = Build.MODEL;
        try {
            strEncode = URLEncoder.encode(strEncode, Constants.PROTOCOL_CHARSET);
        } catch (Exception e10) {
            LogUtility.e(TAG, e10.getMessage());
        }
        Intrinsics.checkNotNull(strEncode);
        return strEncode;
    }

    @JvmStatic
    public static final String getIccIds() {
        StringBuilder sb2 = new StringBuilder();
        try {
            List<SubscriptionInfo> availableSimCards = getAvailableSimCards();
            PaytmSDK.getAppContext();
            int size = availableSimCards.size();
            for (int i10 = 0; i10 < size; i10++) {
                sb2.append(availableSimCards.get(i10).getIccId());
                if (i10 < availableSimCards.size() - 1) {
                    sb2.append(",");
                }
            }
            if (sb2.length() == 0) {
                return null;
            }
            return sb2.toString();
        } catch (Exception unused) {
            return null;
        }
    }

    @JvmStatic
    public static final String getLanguage(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        String language = Resources.getSystem().getConfiguration().locale.getLanguage();
        Intrinsics.checkNotNullExpressionValue(language, "getLanguage(...)");
        return language;
    }

    @JvmStatic
    public static final String getLocale() {
        if (getDefaultLanguageId() == 1) {
            return SDKConstants.GA_LABEL_ENG_LANG;
        }
        return Locale.getDefault().getLanguage() + "-IN";
    }

    @JvmStatic
    public static final String getMobile() {
        String ssoMobileNumber = MerchantBL.getMerchantInstance().getSsoMobileNumber();
        Intrinsics.checkNotNullExpressionValue(ssoMobileNumber, "getSsoMobileNumber(...)");
        return ssoMobileNumber;
    }

    @JvmStatic
    public static final String getOSReleaseVersion() {
        try {
            return Build.VERSION.RELEASE;
        } catch (Exception unused) {
            return null;
        }
    }

    @JvmStatic
    public static final int getOSVersion() {
        return Build.VERSION.SDK_INT;
    }

    @JvmStatic
    public static final int getScreenHeight(Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        DisplayMetrics displayMetrics = new DisplayMetrics();
        activity.getWindowManager().getDefaultDisplay().getMetrics(displayMetrics);
        return displayMetrics.heightPixels;
    }

    @JvmStatic
    public static final String getScreenResolution(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        Object systemService = context.getSystemService("window");
        Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.view.WindowManager");
        Display defaultDisplay = ((WindowManager) systemService).getDefaultDisplay();
        Point point = new Point();
        defaultDisplay.getRealSize(point);
        return point.x + "x" + point.y;
    }

    @JvmStatic
    public static final int getScreenWidth(Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        DisplayMetrics displayMetrics = new DisplayMetrics();
        activity.getWindowManager().getDefaultDisplay().getMetrics(displayMetrics);
        return displayMetrics.widthPixels;
    }

    @JvmStatic
    public static final String getSimRegisterInfo(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return p497q7.XR9Xco.eszJ2B0a.osx7Pl0E(context);
    }

    @JvmStatic
    public static final String getSimSerialNumber(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        try {
            Object systemService = context.getSystemService(p524r4.HicDZW.KEY_PHONE);
            TelephonyManager telephonyManager = systemService instanceof TelephonyManager ? (TelephonyManager) systemService : null;
            if (telephonyManager != null && com.paytm.utility.permission.VVpVRy.eLbhX59K(context, "android.permission.READ_PHONE_STATE")) {
                return telephonyManager.getSimSerialNumber();
            }
        } catch (Exception unused) {
        }
        return null;
    }

    @JvmStatic
    public static final String getVersionCode(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        try {
            PackageInfo packageInfo = context.getPackageManager().getPackageInfo(context.getPackageName(), 0);
            return Build.VERSION.SDK_INT >= 28 ? String.valueOf(packageInfo.getLongVersionCode()) : String.valueOf(packageInfo.versionCode);
        } catch (Exception e10) {
            LogUtility.printStackTrace(TAG, e10);
            return "";
        }
    }

    @JvmStatic
    public static final boolean isPaytmApp(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        try {
            return Intrinsics.areEqual("net.one97.paytm", context.getPackageName());
        } catch (Exception e10) {
            LogUtility.printStackTrace(TAG, e10);
            return false;
        }
    }

    @JvmStatic
    public static final boolean isPlayStoreInstall(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        try {
            PackageManager packageManager = context.getPackageManager();
            String installerPackageName = packageManager != null ? packageManager.getInstallerPackageName(context.getPackageName()) : null;
            return !TextUtils.isEmpty(installerPackageName) && StringsKt.equals(SFConstants.COM_ANDROID_VENDING, installerPackageName, true);
        } catch (Exception unused) {
        }
    }

    @JvmStatic
    public static final boolean isTablet(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return (context.getResources().getConfiguration().screenLayout & 15) >= 3;
    }

    @JvmStatic
    public static final String getMobile(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        String strFk0tr = p497q7.LNd998w.fk0tr(context);
        if (TextUtils.isEmpty(strFk0tr)) {
            Intrinsics.checkNotNull(strFk0tr);
            return strFk0tr;
        }
        return p497q7.Lx1jI.wsnPLH(context) + strFk0tr;
    }
}
