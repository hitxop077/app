package com.appsflyer.internal;

import android.app.UiModeManager;
import android.content.Context;
import android.content.pm.PackageManager;
import android.media.AudioTrack;
import android.os.Build;
import android.os.Environment;
import android.os.StatFs;
import android.os.SystemClock;
import android.provider.Settings;
import android.text.TextUtils;
import com.appsflyer.AFLogger;
import com.appsflyer.AdRevenueScheme;
import com.appsflyer.AppsFlyerProperties;
import com.paytmbank.walletnew.utilitycommon.AddMoneyConstants;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.InputStreamReader;
import java.io.UnsupportedEncodingException;
import java.nio.charset.Charset;
import java.security.NoSuchAlgorithmException;
import java.security.cert.CertificateException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Properties;
import java.util.TimeZone;
import java.util.concurrent.TimeUnit;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import net.one97.paytm.common.widgets.ylg.jGfEYZZVjlBl;
import net.one97.paytm.dynamic.module.mall.communicator.util.CJRConstants;
import net.one97.paytm.nativesdk.transcation.PayUtility;
import net.one97.storefront.mapper.SFAsyncDataSourceManager;
import org.json.JSONObject;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes2.dex */
public final class AFg1qSDK implements AFg1rSDK {
    private static int $10 = 0;
    private static int $11 = 1;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static int f751i = 1;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private static int f752w;
    private final AFg1sSDK AFAdRevenueData;
    private final Lazy AFKeystoreWrapper;
    private final AFc1pSDK areAllFieldsValid;
    private final AFc1oSDK component1;
    private final AFg1vSDK component2;
    private final AFh1tSDK component3;
    private final AFi1sSDK component4;
    private final AFf1cSDK copy;
    private final Lazy copydefault;
    private final AFc1gSDK equals;
    private final AFi1lSDK getCurrencyIso4217Code;
    private final Context getMediationNetwork;
    private final AFj1pSDK getMonetizationNetwork;
    private final String getRevenue;
    private final AFg1xSDK hashCode;
    private final AFc1eSDK toString;
    private static char[] AFInAppEventType = {35909, 35928, 35921, 35926, 35927, 35903, 35904, 35924, 35933, 35910, 35931, 35879, 35908, 35905, 35911};
    private static int AFLogger = 1912311267;
    private static boolean AFInAppEventParameterName = true;
    private static boolean registerClient = true;

    public AFg1qSDK(String str, Context context, AFi1lSDK aFi1lSDK, AFg1sSDK aFg1sSDK, AFj1pSDK aFj1pSDK, AFg1vSDK aFg1vSDK, AFh1tSDK aFh1tSDK, AFc1oSDK aFc1oSDK, AFc1pSDK aFc1pSDK, AFi1sSDK aFi1sSDK, AFf1cSDK aFf1cSDK, AFc1gSDK aFc1gSDK, AFg1xSDK aFg1xSDK, AFc1eSDK aFc1eSDK) {
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(context, "");
        Intrinsics.checkNotNullParameter(aFi1lSDK, "");
        Intrinsics.checkNotNullParameter(aFg1sSDK, "");
        Intrinsics.checkNotNullParameter(aFj1pSDK, "");
        Intrinsics.checkNotNullParameter(aFg1vSDK, "");
        Intrinsics.checkNotNullParameter(aFh1tSDK, "");
        Intrinsics.checkNotNullParameter(aFc1oSDK, "");
        Intrinsics.checkNotNullParameter(aFc1pSDK, "");
        Intrinsics.checkNotNullParameter(aFi1sSDK, "");
        Intrinsics.checkNotNullParameter(aFf1cSDK, "");
        Intrinsics.checkNotNullParameter(aFc1gSDK, "");
        Intrinsics.checkNotNullParameter(aFg1xSDK, "");
        Intrinsics.checkNotNullParameter(aFc1eSDK, "");
        this.getRevenue = str;
        this.getMediationNetwork = context;
        this.getCurrencyIso4217Code = aFi1lSDK;
        this.AFAdRevenueData = aFg1sSDK;
        this.getMonetizationNetwork = aFj1pSDK;
        this.component2 = aFg1vSDK;
        this.component3 = aFh1tSDK;
        this.component1 = aFc1oSDK;
        this.areAllFieldsValid = aFc1pSDK;
        this.component4 = aFi1sSDK;
        this.copy = aFf1cSDK;
        this.equals = aFc1gSDK;
        this.hashCode = aFg1xSDK;
        this.toString = aFc1eSDK;
        this.copydefault = LazyKt.lazy(new Function0<AppsFlyerProperties>() { // from class: com.appsflyer.internal.AFg1qSDK.5
            @Override // kotlin.jvm.functions.Function0
            /* JADX INFO: renamed from: getCurrencyIso4217Code, reason: merged with bridge method [inline-methods] */
            public final AppsFlyerProperties invoke() {
                return AppsFlyerProperties.getInstance();
            }
        });
        this.AFKeystoreWrapper = LazyKt.lazy(new Function0<SimpleDateFormat>() { // from class: com.appsflyer.internal.AFg1qSDK.3
            @Override // kotlin.jvm.functions.Function0
            /* JADX INFO: renamed from: AFAdRevenueData, reason: merged with bridge method [inline-methods] */
            public final SimpleDateFormat invoke() {
                return new SimpleDateFormat("yyyy-MM-dd_HHmmssZ", Locale.US);
            }
        });
    }

    private final void AFAdRevenueData(Map<String, Object> map) {
        try {
            long jLongValue = ((Long) getMediationNetwork(new Object[]{this}, -1521351773, 1521351785, System.identityHashCode(this))).longValue();
            SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy-MM-dd_HHmmssZ", Locale.US);
            simpleDateFormat.setTimeZone(TimeZone.getTimeZone(p497q7.SFMiYa.ORDER_SUMMARY_TIME_ZONE_FORMAT));
            map.put("installDate", simpleDateFormat.format(new Date(jLongValue)));
            int i10 = f751i + 15;
            f752w = i10 % 128;
            if (i10 % 2 != 0) {
                throw null;
            }
        } catch (Exception e10) {
            AFLogger.afErrorLog("Exception while collecting install date. ", e10);
        }
    }

    private void AFInAppEventParameterName(Map<String, Object> map) {
        Intrinsics.checkNotNullParameter(map, "");
        long j10 = this.component3.hashCode;
        if (j10 != 0) {
            f752w = (f751i + 41) % 128;
            map.put("prev_session_dur", Long.valueOf(j10));
            f751i = (f752w + 31) % 128;
        }
        f752w = (f751i + 111) % 128;
    }

    private void AFInAppEventType(Map<String, Object> map) {
        getMediationNetwork(new Object[]{this, map}, -2015365334, 2015365335, System.identityHashCode(this));
    }

    private static void AFKeystoreWrapper(Map<String, Object> map) {
        int i10 = f752w + 41;
        f751i = i10 % 128;
        if (i10 % 2 == 0) {
            Intrinsics.checkNotNullParameter(map, "");
            AFa1zSDK.getMonetizationNetwork();
            AFa1zSDK.getRevenue();
            throw null;
        }
        Intrinsics.checkNotNullParameter(map, "");
        Object monetizationNetwork = AFa1zSDK.getMonetizationNetwork();
        String revenue = AFa1zSDK.getRevenue();
        if (monetizationNetwork == null || revenue == null || Integer.parseInt(revenue) <= 0) {
            return;
        }
        f752w = (f751i + 57) % 128;
        map.put("reinstallCounter", revenue);
        map.put("originalAppsflyerId", monetizationNetwork);
    }

    private void AFLogger(Map<String, Object> map) {
        Intrinsics.checkNotNullParameter(map, "");
        String string = getMonetizationNetwork().getString(AppsFlyerProperties.EXTENSION);
        if (string != null) {
            f752w = (f751i + 39) % 128;
            if (string.length() == 0) {
                return;
            }
            f752w = (f751i + 117) % 128;
            map.put(AppsFlyerProperties.EXTENSION, string);
        }
    }

    /* JADX WARN: Code duplicated, block: B:24:0x007a  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:24:0x007a -> B:20:0x006a). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    private static void a(java.lang.String r10, java.lang.String r11, int[] r12, int r13, java.lang.Object[] r14) throws java.io.UnsupportedEncodingException {
        /*
            Method dump skipped, instruction units count: 262
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.appsflyer.internal.AFg1qSDK.a(java.lang.String, java.lang.String, int[], int, java.lang.Object[]):void");
    }

    private void afDebugLog(Map<String, Object> map) {
        String revenue;
        Intrinsics.checkNotNullParameter(map, "");
        if (getMonetizationNetwork().getBoolean(AppsFlyerProperties.COLLECT_FACEBOOK_ATTR_ID, true)) {
            f751i = (f752w + 113) % 128;
            try {
                this.getMediationNetwork.getPackageManager().getApplicationInfo("com.facebook.katana", 0);
                revenue = this.areAllFieldsValid.getRevenue(this.getMediationNetwork);
                f752w = (f751i + 105) % 128;
            } catch (Throwable unused) {
                revenue = null;
            }
            if (revenue != null) {
                f752w = (f751i + 119) % 128;
                map.put("fb", revenue);
            }
        }
    }

    private static long areAllFieldsValid() {
        f751i = (f752w + 121) % 128;
        long jCurrentTimeMillis = System.currentTimeMillis() - SystemClock.elapsedRealtime();
        f751i = (f752w + 3) % 128;
        return jCurrentTimeMillis;
    }

    private void component1(Map<String, Object> map) {
        f751i = (f752w + 53) % 128;
        Intrinsics.checkNotNullParameter(map, "");
        AFf1cSDK.getMonetizationNetwork(map, this.areAllFieldsValid);
        int i10 = f751i + 43;
        f752w = i10 % 128;
        if (i10 % 2 != 0) {
            throw null;
        }
    }

    private String component2() {
        String string = getMonetizationNetwork().getString(AppsFlyerProperties.AF_STORE_FROM_API);
        if (string == null) {
            f751i = (f752w + 75) % 128;
            string = getCurrencyIso4217Code("AF_STORE");
        }
        int i10 = f751i + 95;
        f752w = i10 % 128;
        if (i10 % 2 == 0) {
            return string;
        }
        throw null;
    }

    private static /* synthetic */ Object component3(Object[] objArr) {
        AFg1qSDK aFg1qSDK = (AFg1qSDK) objArr[0];
        Map map = (Map) objArr[1];
        String str = (String) objArr[2];
        f751i = (f752w + 85) % 128;
        Intrinsics.checkNotNullParameter(map, "");
        if (aFg1qSDK.getMonetizationNetwork().getBoolean(AppsFlyerProperties.DEVICE_TRACKING_DISABLED, false)) {
            map.put(AppsFlyerProperties.DEVICE_TRACKING_DISABLED, "true");
            return null;
        }
        String mediationNetwork = aFg1qSDK.copy.getMediationNetwork(aFg1qSDK.component1);
        if (mediationNetwork != null && mediationNetwork.length() != 0) {
            int i10 = f752w + 87;
            f751i = i10 % 128;
            if (i10 % 2 == 0) {
                map.put("imei", mediationNetwork);
                int i11 = 7 / 0;
            } else {
                map.put("imei", mediationNetwork);
            }
        }
        String revenue = aFg1qSDK.getRevenue(str);
        if (revenue != null) {
            int i12 = f752w + 43;
            f751i = i12 % 128;
            if (i12 % 2 == 0) {
                aFg1qSDK.component1.AFAdRevenueData("androidIdCached", revenue);
                map.put("android_id", revenue);
                int i13 = 37 / 0;
            } else {
                aFg1qSDK.component1.AFAdRevenueData("androidIdCached", revenue);
                map.put("android_id", revenue);
            }
        } else {
            AFLogger.afInfoLog("Android ID was not collected.");
        }
        AFb1mSDK currencyIso4217Code = AFb1kSDK.getCurrencyIso4217Code(aFg1qSDK.getMediationNetwork);
        if (currencyIso4217Code != null) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            Boolean bool = currencyIso4217Code.getMediationNetwork;
            Intrinsics.checkNotNullExpressionValue(bool, "");
            linkedHashMap.put("isManual", bool);
            String str2 = currencyIso4217Code.getCurrencyIso4217Code;
            Intrinsics.checkNotNullExpressionValue(str2, "");
            linkedHashMap.put("val", str2);
            Boolean bool2 = currencyIso4217Code.getRevenue;
            if (bool2 != null) {
                linkedHashMap.put("isLat", bool2);
            }
            map.put("oaid", linkedHashMap);
        }
        return null;
    }

    private boolean component4() {
        f752w = (f751i + 59) % 128;
        boolean z10 = Boolean.parseBoolean(this.component1.getMonetizationNetwork("sentSuccessfully", null));
        f752w = (f751i + 69) % 128;
        return z10;
    }

    private final void copy(Map<String, Object> map) {
        UiModeManager uiModeManager;
        int i10 = f752w + 19;
        f751i = i10 % 128;
        if (i10 % 2 != 0 || Build.VERSION.SDK_INT >= 117) {
            uiModeManager = (UiModeManager) this.getMediationNetwork.getSystemService(UiModeManager.class);
        } else {
            Object systemService = this.getMediationNetwork.getSystemService("uimode");
            uiModeManager = systemService instanceof UiModeManager ? (UiModeManager) systemService : null;
        }
        if (uiModeManager == null || uiModeManager.getCurrentModeType() != 4) {
            return;
        }
        map.put("tv", Boolean.TRUE);
        f751i = (f752w + 63) % 128;
    }

    private void copydefault(Map<String, Object> map) {
        long seconds;
        TimeUnit timeUnit;
        long j10;
        Intrinsics.checkNotNullParameter(map, "");
        long currencyIso4217Code = this.component1.getCurrencyIso4217Code("AppsFlyerTimePassedSincePrevLaunch", 0L);
        long jCurrentTimeMillis = System.currentTimeMillis();
        this.component1.getRevenue("AppsFlyerTimePassedSincePrevLaunch", jCurrentTimeMillis);
        if (currencyIso4217Code > 0) {
            int i10 = f752w + 121;
            f751i = i10 % 128;
            if (i10 % 2 == 0) {
                timeUnit = TimeUnit.MILLISECONDS;
                j10 = jCurrentTimeMillis % currencyIso4217Code;
            } else {
                timeUnit = TimeUnit.MILLISECONDS;
                j10 = jCurrentTimeMillis - currencyIso4217Code;
            }
            seconds = timeUnit.toSeconds(j10);
        } else {
            f752w = (f751i + 13) % 128;
            seconds = -1;
        }
        map.put("timepassedsincelastlaunch", String.valueOf(seconds));
    }

    private void d(Map<String, Object> map) {
        Intrinsics.checkNotNullParameter(map, "");
        if (this.component1.getRevenue("is_stop_tracking_used")) {
            f751i = (f752w + 49) % 128;
            map.put("istu", String.valueOf(this.component1.getMediationNetwork("is_stop_tracking_used", false)));
            f751i = (f752w + 79) % 128;
        }
        int i10 = f751i + 125;
        f752w = i10 % 128;
        if (i10 % 2 != 0) {
            throw null;
        }
    }

    /* JADX WARN: Code duplicated, block: B:11:0x005f  */
    /* JADX WARN: Code duplicated, block: B:12:0x0065  */
    /* JADX WARN: Code duplicated, block: B:9:0x0051  */
    private void e(Map<String, Object> map) {
        int i10;
        int i11 = f752w + 5;
        f751i = i11 % 128;
        if (i11 % 2 == 0) {
            Intrinsics.checkNotNullParameter(map, "");
            boolean mediationNetwork = AFg1tSDK.getMediationNetwork(this.getMediationNetwork);
            AFLogger.afDebugLog("didConfigureTokenRefreshService=" + mediationNetwork);
            int i12 = 45 / 0;
            if (!mediationNetwork) {
                i10 = f751i + 33;
                f752w = i10 % 128;
                if (i10 % 2 == 0) {
                    map.put("tokenRefreshConfigured", Boolean.FALSE);
                    throw null;
                }
                map.put("tokenRefreshConfigured", Boolean.FALSE);
            }
        } else {
            Intrinsics.checkNotNullParameter(map, "");
            boolean mediationNetwork2 = AFg1tSDK.getMediationNetwork(this.getMediationNetwork);
            AFLogger.afDebugLog("didConfigureTokenRefreshService=" + mediationNetwork2);
            if (!mediationNetwork2) {
                i10 = f751i + 33;
                f752w = i10 % 128;
                if (i10 % 2 == 0) {
                    map.put("tokenRefreshConfigured", Boolean.FALSE);
                    throw null;
                }
                map.put("tokenRefreshConfigured", Boolean.FALSE);
            }
        }
        map.put("registeredUninstall", Boolean.valueOf(AFg1tSDK.getCurrencyIso4217Code(this.component1)));
    }

    /* JADX WARN: Code duplicated, block: B:9:0x0023  */
    private final void equals(Map<String, Object> map) {
        int i10 = f752w + 85;
        f751i = i10 % 128;
        if (i10 % 2 == 0) {
            int i11 = 2 / 0;
            if (!getMonetizationNetwork().isOtherSdkStringDisabled()) {
                map.put("batteryLevel", String.valueOf(this.AFAdRevenueData.AFAdRevenueData(this.getMediationNetwork).getRevenue));
            }
        } else if (!getMonetizationNetwork().isOtherSdkStringDisabled()) {
            map.put("batteryLevel", String.valueOf(this.AFAdRevenueData.AFAdRevenueData(this.getMediationNetwork).getRevenue));
        }
        int i12 = f751i + 69;
        f752w = i12 % 128;
        if (i12 % 2 != 0) {
            throw null;
        }
    }

    private final void getCurrencyIso4217Code(Map<String, Object> map, int i10) {
        f752w = (f751i + 75) % 128;
        try {
            if (this.areAllFieldsValid.n_().versionCode > this.component1.getMediationNetwork("versionCode", 0)) {
                f752w = (f751i + 39) % 128;
                this.component1.getRevenue("versionCode", this.areAllFieldsValid.n_().versionCode);
            }
            map.put("app_version_code", String.valueOf(this.areAllFieldsValid.n_().versionCode));
            map.put("app_version_name", this.areAllFieldsValid.n_().versionName);
            map.put("targetSDKver", Integer.valueOf(this.areAllFieldsValid.getRevenue.getRevenue.getApplicationInfo().targetSdkVersion));
            map.put("date1", getMediationNetwork().format(new Date(((Long) getMediationNetwork(new Object[]{this}, -1521351773, 1521351785, System.identityHashCode(this))).longValue())));
            map.put("date2", getMediationNetwork().format(new Date(this.areAllFieldsValid.n_().lastUpdateTime)));
            Object[] objArr = new Object[1];
            a(null, "\u008d\u0085\u0087\u008c\u008b\u008a\u0089\u0088\u0087\u0086\u0085\u0084\u0083\u0082\u0081", null, 126 - TextUtils.lastIndexOf("", '0', 0), objArr);
            String strIntern = ((String) objArr[0]).intern();
            SimpleDateFormat mediationNetwork = getMediationNetwork();
            Intrinsics.checkNotNullExpressionValue(mediationNetwork, "");
            map.put(strIntern, getCurrencyIso4217Code(mediationNetwork, i10));
        } catch (Throwable th2) {
            AFLogger.afErrorLog("Exception while collecting app version data ", th2, true);
        }
    }

    /* JADX WARN: Code duplicated, block: B:18:0x0092  */
    public static /* synthetic */ Object getMediationNetwork(Object[] objArr, int i10, int i11, int i12) {
        int i13 = ~i11;
        int i14 = ~i12;
        switch ((i10 * 50) + (i11 * (-97)) + (((~(i13 | i14)) | (~(i13 | i10))) * 98) + (((~(i14 | (~i10))) | i13 | (~(i10 | i12))) * (-49)) + (((~(i10 | i11)) | (~(i12 | i13))) * 49)) {
            case 1:
                return AFAdRevenueData(objArr);
            case 2:
                return getMonetizationNetwork(objArr);
            case 3:
                return getRevenue(objArr);
            case 4:
                return getMediationNetwork(objArr);
            case 5:
                return areAllFieldsValid(objArr);
            case 6:
                return component1(objArr);
            case 7:
                return component3(objArr);
            case 8:
                return component2(objArr);
            case 9:
                return component4(objArr);
            case 10:
                return copydefault(objArr);
            case 11:
                AFg1qSDK aFg1qSDK = (AFg1qSDK) objArr[0];
                if (aFg1qSDK.getMonetizationNetwork().getBoolean(AppsFlyerProperties.COLLECT_ANDROID_ID_FORCE_BY_USER, false)) {
                    f752w = (f751i + 93) % 128;
                } else {
                    f751i = (f752w + 57) % 128;
                    if (aFg1qSDK.getMonetizationNetwork().getBoolean(AppsFlyerProperties.COLLECT_IMEI_FORCE_BY_USER, false)) {
                        f752w = (f751i + 93) % 128;
                    } else {
                        f752w = (f751i + 81) % 128;
                        AFa1uSDK.getMonetizationNetwork();
                        if (AFa1uSDK.getRevenue(aFg1qSDK.getMediationNetwork)) {
                            f751i = (f752w + 59) % 128;
                            return Boolean.FALSE;
                        }
                    }
                }
                return Boolean.TRUE;
            case 12:
                AFg1qSDK aFg1qSDK2 = (AFg1qSDK) objArr[0];
                f752w = (f751i + 83) % 128;
                Long lValueOf = Long.valueOf(aFg1qSDK2.areAllFieldsValid.n_().firstInstallTime);
                f751i = (f752w + 45) % 128;
                return lValueOf;
            default:
                return getCurrencyIso4217Code(objArr);
        }
    }

    private final AppsFlyerProperties getMonetizationNetwork() {
        int i10 = f751i + 79;
        f752w = i10 % 128;
        if (i10 % 2 == 0) {
            return (AppsFlyerProperties) this.copydefault.getValue();
        }
        int i11 = 88 / 0;
        return (AppsFlyerProperties) this.copydefault.getValue();
    }

    private void hashCode(Map<String, Object> map) {
        int i10 = f752w + 101;
        f751i = i10 % 128;
        if (i10 % 2 != 0) {
            Intrinsics.checkNotNullParameter(map, "");
            map.put("is_pc", Boolean.valueOf(this.getMediationNetwork.getApplicationContext().getPackageManager().hasSystemFeature("com.google.android.play.feature.HPE_EXPERIENCE")));
        } else {
            Intrinsics.checkNotNullParameter(map, "");
            map.put("is_pc", Boolean.valueOf(this.getMediationNetwork.getApplicationContext().getPackageManager().hasSystemFeature("com.google.android.play.feature.HPE_EXPERIENCE")));
            throw null;
        }
    }

    private void i(Map<String, Object> map) {
        AFb1mSDK aFb1mSDKL_;
        int i10 = f751i + 57;
        f752w = i10 % 128;
        if (i10 % 2 != 0) {
            Intrinsics.checkNotNullParameter(map, "");
            aFb1mSDKL_ = AFb1kSDK.l_(this.getMediationNetwork.getContentResolver());
            int i11 = 54 / 0;
            if (aFb1mSDKL_ == null) {
                return;
            }
        } else {
            Intrinsics.checkNotNullParameter(map, "");
            aFb1mSDKL_ = AFb1kSDK.l_(this.getMediationNetwork.getContentResolver());
            if (aFb1mSDKL_ == null) {
                return;
            }
        }
        f751i = (f752w + 97) % 128;
        map.put("amazon_aid", aFb1mSDKL_.getCurrencyIso4217Code);
        map.put("amazon_aid_limit", String.valueOf(aFb1mSDKL_.getRevenue));
    }

    private void registerClient(Map<String, Object> map) {
        f751i = (f752w + 51) % 128;
        Intrinsics.checkNotNullParameter(map, "");
        map.put("af_preinstalled", String.valueOf(this.areAllFieldsValid.getMediationNetwork(this.getMediationNetwork)));
        int i10 = f752w + 91;
        f751i = i10 % 128;
        if (i10 % 2 == 0) {
            throw null;
        }
    }

    private final void toString(Map<String, Object> map) {
        int i10 = f751i + 117;
        f752w = i10 % 128;
        if (i10 % 2 != 0) {
            AFg1kSDK.AFAdRevenueData(this.getMediationNetwork);
            throw null;
        }
        if (AFg1kSDK.AFAdRevenueData(this.getMediationNetwork)) {
            map.put("inst_app", Boolean.TRUE);
            f751i = (f752w + 29) % 128;
        }
    }

    private static void unregisterClient(Map<String, Object> map) {
        getMediationNetwork(new Object[]{map}, -43428876, 43428885, (int) System.currentTimeMillis());
    }

    private void w(Map<String, Object> map) {
        int i10 = f751i + 31;
        f752w = i10 % 128;
        if (i10 % 2 != 0) {
            Intrinsics.checkNotNullParameter(map, "");
            this.copy.getMediationNetwork();
            throw null;
        }
        Intrinsics.checkNotNullParameter(map, "");
        String mediationNetwork = this.copy.getMediationNetwork();
        if (mediationNetwork == null || mediationNetwork.length() == 0) {
            return;
        }
        int i11 = f752w + 83;
        f751i = i11 % 128;
        if (i11 % 2 != 0) {
            map.put("appsflyerKey", mediationNetwork);
        } else {
            map.put("appsflyerKey", mediationNetwork);
            throw null;
        }
    }

    @Override // com.appsflyer.internal.AFg1rSDK
    public final void getRevenue(Map<String, Object> map) {
        Intrinsics.checkNotNullParameter(map, "");
        AFi1pSDK aFi1pSDK = this.component4.getMediationNetwork;
        AFi1tSDK aFi1tSDKAFAdRevenueData = aFi1pSDK != null ? aFi1pSDK.AFAdRevenueData() : null;
        if (aFi1tSDKAFAdRevenueData != null) {
            map.put("network", aFi1tSDKAFAdRevenueData.getRevenue);
            map.put("ivc", Boolean.valueOf(aFi1tSDKAFAdRevenueData.getCurrencyIso4217Code()));
            if (getMonetizationNetwork().getBoolean(AppsFlyerProperties.DISABLE_NETWORK_DATA, false)) {
                f752w = (f751i + 95) % 128;
            } else {
                f752w = (f751i + 89) % 128;
                String str = aFi1tSDKAFAdRevenueData.getCurrencyIso4217Code;
                if (str != null) {
                    map.put("operator", str);
                }
                String str2 = aFi1tSDKAFAdRevenueData.getMediationNetwork;
                if (str2 != null) {
                    map.put("carrier", str2);
                    return;
                }
            }
            int i10 = f751i + 7;
            f752w = i10 % 128;
            if (i10 % 2 != 0) {
                throw null;
            }
        }
    }

    private static /* synthetic */ Object areAllFieldsValid(Object[] objArr) {
        AFg1qSDK aFg1qSDK = (AFg1qSDK) objArr[0];
        Map map = (Map) objArr[1];
        Intrinsics.checkNotNullParameter(map, "");
        AFh1tSDK aFh1tSDK = aFg1qSDK.component3;
        HashMap map2 = new HashMap(aFh1tSDK.AFAdRevenueData);
        aFh1tSDK.AFAdRevenueData.clear();
        aFh1tSDK.getCurrencyIso4217Code.getCurrencyIso4217Code("gcd");
        Intrinsics.checkNotNullExpressionValue(map2, "");
        if (map2.isEmpty()) {
            f752w = (f751i + 29) % 128;
            return null;
        }
        int i10 = (f751i + 111) % 128;
        f752w = i10;
        int i11 = i10 + 31;
        f751i = i11 % 128;
        if (i11 % 2 != 0) {
            Map<String, Object> monetizationNetwork = AFa1uSDK.getMonetizationNetwork((Map<String, Object>) map);
            Intrinsics.checkNotNullExpressionValue(monetizationNetwork, "");
            monetizationNetwork.put("gcd", map2);
            return null;
        }
        Map<String, Object> monetizationNetwork2 = AFa1uSDK.getMonetizationNetwork((Map<String, Object>) map);
        Intrinsics.checkNotNullExpressionValue(monetizationNetwork2, "");
        monetizationNetwork2.put("gcd", map2);
        int i12 = 88 / 0;
        return null;
    }

    private static /* synthetic */ Object component4(Object[] objArr) {
        Map map = (Map) objArr[0];
        int i10 = f751i + 107;
        f752w = i10 % 128;
        try {
            if (i10 % 2 != 0) {
                Intrinsics.checkNotNullParameter(map, "");
                map.put("lang", Locale.getDefault().getDisplayLanguage());
                throw null;
            }
            Intrinsics.checkNotNullParameter(map, "");
            map.put("lang", Locale.getDefault().getDisplayLanguage());
            try {
                map.put("lang_code", Locale.getDefault().getLanguage());
                f751i = (f752w + 51) % 128;
            } catch (Exception e10) {
                AFLogger.afErrorLog("Exception while collecting display language code. ", e10);
            }
            try {
                map.put(AdRevenueScheme.COUNTRY, Locale.getDefault().getCountry());
                return null;
            } catch (Exception e11) {
                AFLogger.afErrorLog("Exception while collecting country name. ", e11);
                return null;
            }
        } catch (Exception e12) {
            AFLogger.afErrorLog("Exception while collecting display language name. ", e12);
        }
    }

    @Override // com.appsflyer.internal.AFg1rSDK
    public final void getMonetizationNetwork(AFh1jSDK aFh1jSDK) {
        f752w = (f751i + 21) % 128;
        Intrinsics.checkNotNullParameter(aFh1jSDK, "");
        Map<String, Object> map = aFh1jSDK.getCurrencyIso4217Code;
        if (aFh1jSDK.getMediationNetwork()) {
            String str = aFh1jSDK.areAllFieldsValid;
            AFc1eSDK aFc1eSDK = this.toString;
            getCurrencyIso4217Code(aFh1jSDK, str, aFc1eSDK.getMonetizationNetwork, aFc1eSDK.getCurrencyIso4217Code);
        } else if (!(aFh1jSDK instanceof AFh1fSDK)) {
            Intrinsics.checkNotNullExpressionValue(map, "");
            String str2 = aFh1jSDK.component4;
            Intrinsics.checkNotNullExpressionValue(str2, "");
            getMediationNetwork(new Object[]{this, map, str2}, 1127076864, -1127076862, System.identityHashCode(this));
        }
        if (CollectionsKt.listOf((Object[]) new AFe1mSDK[]{AFe1mSDK.CONVERSION, AFe1mSDK.LAUNCH, AFe1mSDK.INAPP}).contains(aFh1jSDK.getCurrencyIso4217Code())) {
            Intrinsics.checkNotNullExpressionValue(map, "");
            hashCode(map);
        }
        if (aFh1jSDK.getMonetizationNetwork()) {
            f751i = (f752w + 29) % 128;
            Intrinsics.checkNotNullExpressionValue(map, "");
            component1(map);
            f751i = (f752w + 81) % 128;
        }
        Intrinsics.checkNotNullExpressionValue(map, "");
        w(map);
        AFKeystoreWrapper(map);
        getMediationNetwork(new Object[]{this, map}, -2015365334, 2015365335, System.identityHashCode(this));
        AFLogger(map);
        getMediationNetwork(map);
        AFAdRevenueData(map, aFh1jSDK.getMediationNetwork());
        e(map);
        d(map);
        AFAdRevenueData(map, aFh1jSDK);
        map.put("af_events_api", "1");
    }

    private static /* synthetic */ Object component2(Object[] objArr) {
        AFg1qSDK aFg1qSDK = (AFg1qSDK) objArr[0];
        f752w = (f751i + 79) % 128;
        String monetizationNetwork = aFg1qSDK.component1.getMonetizationNetwork("androidIdCached", null);
        try {
            String string = Settings.Secure.getString(aFg1qSDK.getMediationNetwork.getContentResolver(), "android_id");
            if (string != null) {
                f752w = (f751i + 13) % 128;
                return string;
            }
        } catch (Exception e10) {
            AFLogger.afErrorLog(e10.getMessage(), e10);
        }
        if (monetizationNetwork == null) {
            return null;
        }
        AFLogger.afDebugLog("use cached AndroidId: " + monetizationNetwork);
        int i10 = f752w + 3;
        f751i = i10 % 128;
        if (i10 % 2 != 0) {
            return monetizationNetwork;
        }
        throw null;
    }

    private static /* synthetic */ Object component1(Object[] objArr) {
        AFg1qSDK aFg1qSDK = (AFg1qSDK) objArr[0];
        Map map = (Map) objArr[1];
        AFg1sSDK.AFa1uSDK aFa1uSDKAFAdRevenueData = aFg1qSDK.AFAdRevenueData.AFAdRevenueData(aFg1qSDK.getMediationNetwork);
        float f10 = aFa1uSDKAFAdRevenueData.getRevenue;
        String str = aFa1uSDKAFAdRevenueData.AFAdRevenueData;
        map.put("btl", String.valueOf(f10));
        if (str != null) {
            f751i = (f752w + 95) % 128;
            map.put("btch", str);
        }
        int i10 = f751i + 31;
        f752w = i10 % 128;
        if (i10 % 2 != 0) {
            int i11 = 14 / 0;
        }
        return null;
    }

    private final String equals() {
        File fileAFAdRevenueData = AFAdRevenueData(getMediationNetwork("ro.appsflyer.preinstall.path"));
        if (getMonetizationNetwork(fileAFAdRevenueData)) {
            fileAFAdRevenueData = AFAdRevenueData(getCurrencyIso4217Code("AF_PRE_INSTALL_PATH"));
        }
        if (getMonetizationNetwork(fileAFAdRevenueData)) {
            fileAFAdRevenueData = AFAdRevenueData("/data/local/tmp/pre_install.appsflyer");
        }
        if (getMonetizationNetwork(fileAFAdRevenueData)) {
            fileAFAdRevenueData = AFAdRevenueData("/etc/pre_install.appsflyer");
            f752w = (f751i + 51) % 128;
        }
        if (getMonetizationNetwork(fileAFAdRevenueData)) {
            f751i = (f752w + 101) % 128;
            return null;
        }
        String packageName = this.getMediationNetwork.getPackageName();
        Intrinsics.checkNotNullExpressionValue(packageName, "");
        return getMonetizationNetwork(fileAFAdRevenueData, packageName);
    }

    private final boolean copy() {
        return ((Boolean) getMediationNetwork(new Object[]{this}, -932948428, 932948439, System.identityHashCode(this))).booleanValue();
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x004e, code lost:
    
        if (r1.toString.equals != null) goto L14;
     */
    /* JADX WARN: Code restructure failed: missing block: B:13:0x0062, code lost:
    
        if (r1.toString.equals != null) goto L14;
     */
    /* JADX WARN: Code restructure failed: missing block: B:14:0x0064, code lost:
    
        com.appsflyer.internal.AFg1qSDK.f752w = (com.appsflyer.internal.AFg1qSDK.f751i + 93) % 128;
        com.appsflyer.internal.AFh1ySDK.i$default(com.appsflyer.AFLogger.INSTANCE, com.appsflyer.internal.AFg1cSDK.APP_SET_ID, "App Set Id was collected, but will not be included in the payload.To prevent collection entirely, call disableAppSetId() before initializing the SDK.", false, 4, null);
     */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x0078, code lost:
    
        return null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x0079, code lost:
    
        com.appsflyer.internal.AFh1ySDK.i$default(com.appsflyer.AFLogger.INSTANCE, com.appsflyer.internal.AFg1cSDK.APP_SET_ID, "App Set ID collection is disabled. Skipping inclusion in the event payload.", false, 4, null);
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x0087, code lost:
    
        return null;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static /* synthetic */ java.lang.Object copydefault(java.lang.Object[] r18) {
        /*
            r0 = 0
            r1 = r18[r0]
            com.appsflyer.internal.AFg1qSDK r1 = (com.appsflyer.internal.AFg1qSDK) r1
            r2 = 1
            r2 = r18[r2]
            java.util.Map r2 = (java.util.Map) r2
            r3 = 2
            r4 = r18[r3]
            com.appsflyer.internal.AFe1mSDK r4 = (com.appsflyer.internal.AFe1mSDK) r4
            java.lang.String r5 = ""
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r2, r5)
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r4, r5)
            java.util.List r5 = copydefault()
            boolean r4 = r5.contains(r4)
            r5 = 0
            if (r4 != 0) goto L23
            return r5
        L23:
            com.appsflyer.internal.AFc1eSDK r4 = r1.toString
            boolean r4 = r4.getMediationNetwork()
            java.lang.String r6 = "app_set_id"
            if (r4 == 0) goto L88
            int r4 = com.appsflyer.internal.AFg1qSDK.f751i
            int r4 = r4 + 55
            int r7 = r4 % 128
            com.appsflyer.internal.AFg1qSDK.f752w = r7
            int r4 = r4 % r3
            java.lang.String r3 = "app_set_id_disabled"
            if (r4 == 0) goto L51
            java.lang.Boolean r4 = java.lang.Boolean.TRUE
            kotlin.Pair r3 = kotlin.TuplesKt.to(r3, r4)
            java.util.Map r3 = kotlin.collections.MapsKt.mapOf(r3)
            r2.put(r6, r3)
            com.appsflyer.internal.AFc1eSDK r1 = r1.toString
            com.appsflyer.internal.AFb1gSDK r1 = r1.equals
            r2 = 15
            int r2 = r2 / r0
            if (r1 == 0) goto L79
            goto L64
        L51:
            java.lang.Boolean r0 = java.lang.Boolean.TRUE
            kotlin.Pair r0 = kotlin.TuplesKt.to(r3, r0)
            java.util.Map r0 = kotlin.collections.MapsKt.mapOf(r0)
            r2.put(r6, r0)
            com.appsflyer.internal.AFc1eSDK r0 = r1.toString
            com.appsflyer.internal.AFb1gSDK r0 = r0.equals
            if (r0 == 0) goto L79
        L64:
            int r0 = com.appsflyer.internal.AFg1qSDK.f751i
            int r0 = r0 + 93
            int r0 = r0 % 128
            com.appsflyer.internal.AFg1qSDK.f752w = r0
            com.appsflyer.AFLogger r6 = com.appsflyer.AFLogger.INSTANCE
            com.appsflyer.internal.AFg1cSDK r7 = com.appsflyer.internal.AFg1cSDK.APP_SET_ID
            r10 = 4
            r11 = 0
            java.lang.String r8 = "App Set Id was collected, but will not be included in the payload.To prevent collection entirely, call disableAppSetId() before initializing the SDK."
            r9 = 0
            com.appsflyer.internal.AFh1ySDK.i$default(r6, r7, r8, r9, r10, r11)
            return r5
        L79:
            com.appsflyer.AFLogger r12 = com.appsflyer.AFLogger.INSTANCE
            com.appsflyer.internal.AFg1cSDK r13 = com.appsflyer.internal.AFg1cSDK.APP_SET_ID
            r16 = 4
            r17 = 0
            java.lang.String r14 = "App Set ID collection is disabled. Skipping inclusion in the event payload."
            r15 = 0
            com.appsflyer.internal.AFh1ySDK.i$default(r12, r13, r14, r15, r16, r17)
            return r5
        L88:
            com.appsflyer.internal.AFc1eSDK r0 = r1.toString
            com.appsflyer.internal.AFb1gSDK r0 = r0.equals
            if (r0 == 0) goto Lba
            int r1 = r0.getRevenue
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
            java.lang.String r4 = "scope"
            kotlin.Pair r1 = kotlin.TuplesKt.to(r4, r1)
            java.lang.String r4 = "id"
            java.lang.String r0 = r0.getCurrencyIso4217Code
            kotlin.Pair r0 = kotlin.TuplesKt.to(r4, r0)
            kotlin.Pair[] r0 = new kotlin.Pair[]{r1, r0}
            java.util.Map r0 = kotlin.collections.MapsKt.mapOf(r0)
            r2.put(r6, r0)
            int r0 = com.appsflyer.internal.AFg1qSDK.f751i
            int r0 = r0 + 19
            int r1 = r0 % 128
            com.appsflyer.internal.AFg1qSDK.f752w = r1
            int r0 = r0 % r3
            if (r0 != 0) goto Lb9
            return r5
        Lb9:
            throw r5
        Lba:
            int r0 = com.appsflyer.internal.AFg1qSDK.f752w
            int r0 = r0 + 103
            int r1 = r0 % 128
            com.appsflyer.internal.AFg1qSDK.f751i = r1
            int r0 = r0 % r3
            if (r0 == 0) goto Lc6
            return r5
        Lc6:
            throw r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.appsflyer.internal.AFg1qSDK.copydefault(java.lang.Object[]):java.lang.Object");
    }

    private final SimpleDateFormat getMediationNetwork() {
        f752w = (f751i + 87) % 128;
        SimpleDateFormat simpleDateFormat = (SimpleDateFormat) this.AFKeystoreWrapper.getValue();
        int i10 = f752w + 45;
        f751i = i10 % 128;
        if (i10 % 2 != 0) {
            return simpleDateFormat;
        }
        throw null;
    }

    private void component2(Map<String, ? extends Object> map) {
        getMediationNetwork(new Object[]{this, map}, -2029029470, 2029029475, System.identityHashCode(this));
    }

    @Override // com.appsflyer.internal.AFg1rSDK
    public final void AFAdRevenueData(AFh1jSDK aFh1jSDK) {
        boolean zAreEqual;
        AFd1aSDK aFd1aSDK;
        Intrinsics.checkNotNullParameter(aFh1jSDK, "");
        if (!this.areAllFieldsValid.component1()) {
            int i10 = f751i + 37;
            f752w = i10 % 128;
            if (i10 % 2 == 0) {
                Map<String, Object> monetizationNetwork = AFa1uSDK.getMonetizationNetwork(aFh1jSDK.getCurrencyIso4217Code);
                Intrinsics.checkNotNullExpressionValue(monetizationNetwork, "");
                monetizationNetwork.put("ad_ids_disabled", Boolean.TRUE);
            } else {
                Map<String, Object> monetizationNetwork2 = AFa1uSDK.getMonetizationNetwork(aFh1jSDK.getCurrencyIso4217Code);
                Intrinsics.checkNotNullExpressionValue(monetizationNetwork2, "");
                monetizationNetwork2.put("ad_ids_disabled", Boolean.TRUE);
                throw null;
            }
        } else {
            AdvertisingIdData advertisingIdData = this.areAllFieldsValid.AFAdRevenueData.component2;
            if (advertisingIdData == null) {
                f751i = (f752w + 101) % 128;
                return;
            }
            String str = advertisingIdData.gaidError;
            if (str != null && str.length() != 0) {
                aFh1jSDK.getMonetizationNetwork("gaidError", advertisingIdData.gaidError);
            }
            String str2 = advertisingIdData.advertisingId;
            if (str2 != null) {
                f751i = (f752w + 121) % 128;
                if (advertisingIdData.isEnabled != null) {
                    aFh1jSDK.getMonetizationNetwork("advertiserId", str2);
                    aFh1jSDK.getMonetizationNetwork("advertiserIdEnabled", String.valueOf(advertisingIdData.isEnabled));
                    aFh1jSDK.getMonetizationNetwork("isGaidWithGps", String.valueOf(advertisingIdData.isGaidWithGps));
                }
            }
        }
        AdvertisingIdData advertisingIdData2 = this.areAllFieldsValid.AFAdRevenueData.component2;
        if (advertisingIdData2 != null) {
            f751i = (f752w + 45) % 128;
            zAreEqual = Intrinsics.areEqual(advertisingIdData2.retry, Boolean.TRUE);
        } else {
            zAreEqual = false;
        }
        aFh1jSDK.getMonetizationNetwork("GAID_retry", String.valueOf(zAreEqual));
        if (!CollectionsKt.listOf((Object[]) new AFe1mSDK[]{AFe1mSDK.CONVERSION, AFe1mSDK.LAUNCH}).contains(aFh1jSDK.getCurrencyIso4217Code()) || (aFd1aSDK = this.toString.component4) == null) {
            return;
        }
        int i11 = f752w + 7;
        f751i = i11 % 128;
        if (i11 % 2 != 0) {
            Map<String, Object> monetizationNetwork3 = AFa1uSDK.getMonetizationNetwork(aFh1jSDK.getCurrencyIso4217Code);
            Intrinsics.checkNotNullExpressionValue(monetizationNetwork3, "");
            monetizationNetwork3.put("fetchAdIdLatency", Long.valueOf(aFd1aSDK.getRevenue));
            int i12 = f751i + 33;
            f752w = i12 % 128;
            if (i12 % 2 != 0) {
                int i13 = 92 / 0;
                return;
            }
            return;
        }
        Map<String, Object> monetizationNetwork4 = AFa1uSDK.getMonetizationNetwork(aFh1jSDK.getCurrencyIso4217Code);
        Intrinsics.checkNotNullExpressionValue(monetizationNetwork4, "");
        monetizationNetwork4.put("fetchAdIdLatency", Long.valueOf(aFd1aSDK.getRevenue));
        throw null;
    }

    @Override // com.appsflyer.internal.AFg1rSDK
    public final void getMediationNetwork(AFh1jSDK aFh1jSDK) {
        f752w = (f751i + 55) % 128;
        Intrinsics.checkNotNullParameter(aFh1jSDK, "");
        Map<String, Object> map = aFh1jSDK.getCurrencyIso4217Code;
        Intrinsics.checkNotNullExpressionValue(map, "");
        AFAdRevenueData(map);
        Map<String, Object> map2 = aFh1jSDK.getCurrencyIso4217Code;
        Intrinsics.checkNotNullExpressionValue(map2, "");
        getCurrencyIso4217Code(map2, aFh1jSDK.component1);
        Map<String, Object> map3 = aFh1jSDK.getCurrencyIso4217Code;
        Intrinsics.checkNotNullExpressionValue(map3, "");
        AFAdRevenueData(map3, aFh1jSDK.component1);
        Map<String, Object> map4 = aFh1jSDK.getCurrencyIso4217Code;
        Intrinsics.checkNotNullExpressionValue(map4, "");
        registerClient(map4);
        Map<String, Object> map5 = aFh1jSDK.getCurrencyIso4217Code;
        Intrinsics.checkNotNullExpressionValue(map5, "");
        afDebugLog(map5);
        Map<String, Object> map6 = aFh1jSDK.getCurrencyIso4217Code;
        Intrinsics.checkNotNullExpressionValue(map6, "");
        AFe1mSDK currencyIso4217Code = aFh1jSDK.getCurrencyIso4217Code();
        Intrinsics.checkNotNullExpressionValue(currencyIso4217Code, "");
        getMediationNetwork(new Object[]{this, map6, currencyIso4217Code}, -1926240735, 1926240745, System.identityHashCode(this));
        int i10 = f751i + 119;
        f752w = i10 % 128;
        if (i10 % 2 != 0) {
            throw null;
        }
    }

    private final String component1() {
        return (String) getMediationNetwork(new Object[]{this}, 969328908, -969328900, System.identityHashCode(this));
    }

    private static void areAllFieldsValid(Map<String, Object> map) throws UnsupportedEncodingException {
        f752w = (f751i + 59) % 128;
        Intrinsics.checkNotNullParameter(map, "");
        Object[] objArr = new Object[1];
        a(null, "\u008f\u0089\u0087\u0083\u008e", null, (AudioTrack.getMaxVolume() > 0.0f ? 1 : (AudioTrack.getMaxVolume() == 0.0f ? 0 : -1)) + 126, objArr);
        map.put(((String) objArr[0]).intern(), Build.BRAND);
        map.put(p497q7.SFMiYa.COUNTLY_KEY_DEVICE, Build.DEVICE);
        map.put("product", Build.PRODUCT);
        map.put("sdk", String.valueOf(Build.VERSION.SDK_INT));
        map.put("model", Build.MODEL);
        map.put("deviceType", Build.TYPE);
        f752w = (f751i + 21) % 128;
    }

    private final void component4(Map<String, Object> map) {
        getMediationNetwork(new Object[]{this, map}, -217749996, 217750002, System.identityHashCode(this));
    }

    @Override // com.appsflyer.internal.AFg1rSDK
    public final void getRevenue(AFh1jSDK aFh1jSDK) {
        int i10 = f751i + 89;
        f752w = i10 % 128;
        if (i10 % 2 == 0) {
            Intrinsics.checkNotNullParameter(aFh1jSDK, "");
            Map<String, Object> map = aFh1jSDK.getCurrencyIso4217Code;
            Intrinsics.checkNotNullExpressionValue(map, "");
            map.put("open_referrer", aFh1jSDK.getMediationNetwork);
            String str = aFh1jSDK.component2;
            if (str == null || StringsKt.isBlank(str)) {
                return;
            }
            int i11 = f751i + 41;
            f752w = i11 % 128;
            if (i11 % 2 == 0) {
                map.put("af_web_referrer", aFh1jSDK.component2);
                return;
            } else {
                map.put("af_web_referrer", aFh1jSDK.component2);
                throw null;
            }
        }
        Intrinsics.checkNotNullParameter(aFh1jSDK, "");
        Map<String, Object> map2 = aFh1jSDK.getCurrencyIso4217Code;
        Intrinsics.checkNotNullExpressionValue(map2, "");
        map2.put("open_referrer", aFh1jSDK.getMediationNetwork);
        throw null;
    }

    @Override // com.appsflyer.internal.AFg1rSDK
    public final void getCurrencyIso4217Code(AFh1jSDK aFh1jSDK) throws UnsupportedEncodingException {
        f751i = (f752w + 1) % 128;
        Intrinsics.checkNotNullParameter(aFh1jSDK, "");
        Map<String, Object> map = aFh1jSDK.getCurrencyIso4217Code;
        Intrinsics.checkNotNullExpressionValue(map, "");
        getCurrencyIso4217Code(map, aFh1jSDK.getMediationNetwork());
        areAllFieldsValid(map);
        getMediationNetwork(new Object[]{map}, -43428876, 43428885, (int) System.currentTimeMillis());
        getRevenue(map);
        getMediationNetwork(new Object[]{this, map, this.toString.AFAdRevenueData}, -361587280, 361587287, System.identityHashCode(this));
        i(map);
        map.put("cell", MapsKt.mapOf(TuplesKt.to("mcc", Integer.valueOf(this.getMediationNetwork.getResources().getConfiguration().mcc)), TuplesKt.to("mnc", Integer.valueOf(this.getMediationNetwork.getResources().getConfiguration().mnc))));
        map.put("sig", (String) getMediationNetwork(new Object[]{this}, -1875348758, 1875348758, System.identityHashCode(this)));
        map.put("last_boot_time", Long.valueOf(areAllFieldsValid()));
        map.put("disk", (String) getMediationNetwork(new Object[0], -879088668, 879088672, (int) System.currentTimeMillis()));
        f751i = (f752w + 85) % 128;
    }

    private void component3(Map<String, Object> map) {
        getMediationNetwork(new Object[]{this, map}, 1978462197, -1978462194, System.identityHashCode(this));
    }

    private static String component3() {
        return (String) getMediationNetwork(new Object[0], -879088668, 879088672, (int) System.currentTimeMillis());
    }

    private static /* synthetic */ Object getMediationNetwork(Object[] objArr) {
        StatFs statFs = new StatFs(Environment.getDataDirectory().getAbsolutePath());
        long blockSizeLong = statFs.getBlockSizeLong();
        long availableBlocksLong = statFs.getAvailableBlocksLong() * blockSizeLong;
        long blockCountLong = statFs.getBlockCountLong() * blockSizeLong;
        double dPow = Math.pow(2.0d, 20.0d);
        String str = ((long) (availableBlocksLong / dPow)) + "/" + ((long) (blockCountLong / dPow));
        int i10 = f752w + 117;
        f751i = i10 % 128;
        if (i10 % 2 != 0) {
            return str;
        }
        throw null;
    }

    @Override // com.appsflyer.internal.AFg1rSDK
    public final void getMonetizationNetwork(Map<String, Object> map) {
        Object objM429constructorimpl;
        f751i = (f752w + 27) % 128;
        Intrinsics.checkNotNullParameter(map, "");
        String str = this.toString.getMediationNetwork;
        if (str != null) {
            int i10 = f751i + 25;
            f752w = i10 % 128;
            if (i10 % 2 == 0) {
                if (map.get("af_deeplink") != null) {
                    AFLogger.afDebugLog("Skip 'af' payload as deeplink was found by path");
                } else {
                    try {
                        Result.Companion companion = Result.INSTANCE;
                        JSONObject jSONObject = new JSONObject(str);
                        jSONObject.put("isPush", "true");
                        map.put("af_deeplink", jSONObject.toString());
                        objM429constructorimpl = Result.m429constructorimpl(Unit.INSTANCE);
                    } catch (Throwable th2) {
                        Result.Companion companion2 = Result.INSTANCE;
                        objM429constructorimpl = Result.m429constructorimpl(ResultKt.createFailure(th2));
                    }
                    Throwable thM432exceptionOrNullimpl = Result.m432exceptionOrNullimpl(objM429constructorimpl);
                    if (thM432exceptionOrNullimpl != null) {
                        f751i = (f752w + 123) % 128;
                        AFh1ySDK.e$default(AFLogger.INSTANCE, AFg1cSDK.GENERAL, "Exception while trying to create JSONObject from pushPayload", thM432exceptionOrNullimpl, false, false, false, false, 120, null);
                    }
                    Result.m428boximpl(objM429constructorimpl);
                }
            } else {
                map.get("af_deeplink");
                throw null;
            }
        }
        this.toString.getMediationNetwork = null;
        f752w = (f751i + 53) % 128;
    }

    private static /* synthetic */ Object getRevenue(Object[] objArr) {
        AFg1qSDK aFg1qSDK = (AFg1qSDK) objArr[0];
        Map map = (Map) objArr[1];
        int i10 = f751i + 77;
        f752w = i10 % 128;
        if (i10 % 2 == 0) {
            Intrinsics.checkNotNullParameter(map, "");
            String string = aFg1qSDK.getMonetizationNetwork().getString(AppsFlyerProperties.ONELINK_ID);
            String string2 = aFg1qSDK.getMonetizationNetwork().getString(AppsFlyerProperties.ONELINK_VERSION);
            if (string != null) {
                map.put("onelink_id", string);
            }
            if (string2 != null) {
                map.put("onelink_ver", string2);
                f752w = (f751i + 121) % 128;
            }
            return null;
        }
        Intrinsics.checkNotNullParameter(map, "");
        aFg1qSDK.getMonetizationNetwork().getString(AppsFlyerProperties.ONELINK_ID);
        aFg1qSDK.getMonetizationNetwork().getString(AppsFlyerProperties.ONELINK_VERSION);
        throw null;
    }

    private static List<AFe1mSDK> copydefault() {
        f752w = (f751i + 103) % 128;
        List<AFe1mSDK> listListOf = CollectionsKt.listOf((Object[]) new AFe1mSDK[]{AFe1mSDK.CONVERSION, AFe1mSDK.LAUNCH, AFe1mSDK.INAPP, AFe1mSDK.MANUAL_PURCHASE_VALIDATION, AFe1mSDK.ARS_VALIDATE, AFe1mSDK.PURCHASE_VALIDATE, AFe1mSDK.ADREVENUE});
        f752w = (f751i + 67) % 128;
        return listListOf;
    }

    @Override // com.appsflyer.internal.AFg1rSDK
    public final void getMediationNetwork(Map<String, Object> map) {
        f751i = (f752w + 77) % 128;
        Intrinsics.checkNotNullParameter(map, "");
        String revenue = AFb1jSDK.getRevenue(this.areAllFieldsValid.getMonetizationNetwork);
        if (revenue != null) {
            map.put(AddMoneyConstants.KEY_UID, revenue);
            boolean mediationNetwork = this.areAllFieldsValid.getMonetizationNetwork.getMediationNetwork("CUSTOM_INSTALL_ID_APPLIED", false);
            Intrinsics.checkNotNullExpressionValue(Boolean.valueOf(mediationNetwork), "");
            if (mediationNetwork) {
                map.put("custom_install_id", Boolean.TRUE);
                return;
            }
            return;
        }
        int i10 = f752w + 93;
        f751i = i10 % 128;
        if (i10 % 2 == 0) {
            throw null;
        }
    }

    @Override // com.appsflyer.internal.AFg1rSDK
    public final void getCurrencyIso4217Code(Map<String, Object> map) {
        String[] strArr;
        f752w = (f751i + 15) % 128;
        Intrinsics.checkNotNullParameter(map, "");
        String string = getMonetizationNetwork().getString(AppsFlyerProperties.APP_ID);
        if (string != null) {
            f751i = (f752w + 53) % 128;
            map.put(AppsFlyerProperties.APP_ID, string);
        }
        String string2 = getMonetizationNetwork().getString("currencyCode");
        if (string2 != null) {
            if (string2.length() != 3) {
                StringBuilder sb2 = new StringBuilder("WARNING: currency code should be 3 characters!!! '");
                sb2.append(string2);
                sb2.append("' is not a legal value.");
                String string3 = sb2.toString();
                Intrinsics.checkNotNullExpressionValue(string3, "");
                AFLogger.afWarnLog(string3);
                f752w = (f751i + 87) % 128;
            }
            map.put(PayUtility.CURRENCY, string2);
        }
        String string4 = getMonetizationNetwork().getString(AppsFlyerProperties.IS_UPDATE);
        if (string4 != null) {
            map.put("isUpdate", string4);
        }
        String string5 = getMonetizationNetwork().getString(AppsFlyerProperties.ADDITIONAL_CUSTOM_DATA);
        if (string5 != null) {
            int i10 = f752w + 123;
            f751i = i10 % 128;
            if (i10 % 2 != 0) {
                map.put(SFAsyncDataSourceManager.DESTINATION_CUSTOM_DATA, string5);
            } else {
                map.put(SFAsyncDataSourceManager.DESTINATION_CUSTOM_DATA, string5);
                throw null;
            }
        }
        String string6 = getMonetizationNetwork().getString(AppsFlyerProperties.APP_USER_ID);
        if (string6 != null) {
            map.put("appUserId", string6);
        }
        String string7 = getMonetizationNetwork().getString(AppsFlyerProperties.USER_EMAILS);
        if (string7 != null) {
            f751i = (f752w + 39) % 128;
            map.put("user_emails", string7);
        }
        AFb1uSDK aFb1uSDK = this.toString.getRevenue;
        if (aFb1uSDK == null || (strArr = aFb1uSDK.getMediationNetwork) == null) {
            return;
        }
        int i11 = f751i + 19;
        f752w = i11 % 128;
        if (i11 % 2 == 0) {
            map.put("sharing_filter", strArr);
        } else {
            map.put("sharing_filter", strArr);
            throw null;
        }
    }

    private final String getRevenue(String str) {
        if (!getMonetizationNetwork().getBoolean(AppsFlyerProperties.COLLECT_ANDROID_ID, false) || (str != null && str.length() != 0)) {
            if (str == null) {
                return null;
            }
            f752w = (f751i + 85) % 128;
            return str;
        }
        int i10 = f752w + 39;
        f751i = i10 % 128;
        if (i10 % 2 == 0) {
            copy();
            throw null;
        }
        if (!copy()) {
            return null;
        }
        String str2 = (String) getMediationNetwork(new Object[]{this}, 969328908, -969328900, System.identityHashCode(this));
        f752w = (f751i + 55) % 128;
        return str2;
    }

    private static String getMediationNetwork(String str) {
        f752w = (f751i + 95) % 128;
        try {
            Object objInvoke = Class.forName("android.os.SystemProperties").getMethod(CJRConstants.KEY_ACTION_GET, String.class).invoke(null, str);
            Intrinsics.checkNotNull(objInvoke, "");
            String str2 = (String) objInvoke;
            int i10 = f752w + 69;
            f751i = i10 % 128;
            if (i10 % 2 != 0) {
                return str2;
            }
            throw null;
        } catch (Throwable th2) {
            AFLogger.afErrorLog(th2.getMessage(), th2);
            return null;
        }
    }

    private String getRevenue() throws NoSuchAlgorithmException, PackageManager.NameNotFoundException, CertificateException {
        return (String) getMediationNetwork(new Object[]{this}, -1875348758, 1875348758, System.identityHashCode(this));
    }

    private void getMediationNetwork(Map<String, Object> map, String str) {
        getMediationNetwork(new Object[]{this, map, str}, 1127076864, -1127076862, System.identityHashCode(this));
    }

    private static /* synthetic */ Object getMonetizationNetwork(Object[] objArr) {
        AFg1qSDK aFg1qSDK = (AFg1qSDK) objArr[0];
        Map map = (Map) objArr[1];
        String str = (String) objArr[2];
        f751i = (f752w + 81) % 128;
        Intrinsics.checkNotNullParameter(map, "");
        Intrinsics.checkNotNullParameter(str, "");
        try {
            String monetizationNetwork = aFg1qSDK.component1.getMonetizationNetwork("prev_event_name", null);
            if (monetizationNetwork != null) {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("prev_event_timestamp", aFg1qSDK.component1.getCurrencyIso4217Code("prev_event_timestamp", -1L));
                jSONObject.put("prev_event_name", monetizationNetwork);
                map.put("prev_event", jSONObject);
            }
            aFg1qSDK.component1.AFAdRevenueData("prev_event_name", str);
            aFg1qSDK.component1.getRevenue("prev_event_timestamp", System.currentTimeMillis());
            int i10 = f751i + 59;
            f752w = i10 % 128;
            if (i10 % 2 == 0) {
                return null;
            }
            throw null;
        } catch (Exception e10) {
            AFLogger.afErrorLog("Error while processing previous event.", e10);
            return null;
        }
    }

    private void AFAdRevenueData(Map<String, Object> map, boolean z10) {
        f752w = (f751i + 53) % 128;
        Intrinsics.checkNotNullParameter(map, "");
        map.put("platformextension", this.getRevenue);
        if (z10) {
            map.put("platform_extension_v2", this.getCurrencyIso4217Code.AFAdRevenueData());
            f752w = (f751i + 125) % 128;
        }
    }

    private String AFAdRevenueData(int i10) {
        String monetizationNetwork;
        f752w = (f751i + 53) % 128;
        String string = getMonetizationNetwork().getString("preInstallName");
        if (string != null) {
            int i11 = f752w + 15;
            f751i = i11 % 128;
            if (i11 % 2 == 0) {
                int i12 = 12 / 0;
            }
            return string;
        }
        if (this.component1.getRevenue("preInstallName")) {
            monetizationNetwork = this.component1.getMonetizationNetwork("preInstallName", null);
        } else {
            if (i10 <= 1) {
                int i13 = f751i + 99;
                f752w = i13 % 128;
                if (i13 % 2 == 0) {
                    String strEquals = equals();
                    if (strEquals == null) {
                        int i14 = f752w + 19;
                        f751i = i14 % 128;
                        if (i14 % 2 != 0) {
                            strEquals = getCurrencyIso4217Code("AF_PRE_INSTALL_NAME");
                        } else {
                            getCurrencyIso4217Code("AF_PRE_INSTALL_NAME");
                            throw null;
                        }
                    }
                    string = strEquals;
                } else {
                    equals();
                    throw null;
                }
            }
            if (string != null) {
                this.component1.AFAdRevenueData("preInstallName", string);
            }
            monetizationNetwork = string;
        }
        if (monetizationNetwork != null) {
            f751i = (f752w + 73) % 128;
            getMonetizationNetwork().set("preInstallName", monetizationNetwork);
        }
        return monetizationNetwork;
    }

    private String getMonetizationNetwork(int i10) {
        boolean z10;
        int i11 = f752w + 57;
        f751i = i11 % 128;
        String strComponent2 = null;
        if (i11 % 2 == 0) {
            this.component1.getRevenue("INSTALL_STORE");
            throw null;
        }
        if (this.component1.getRevenue("INSTALL_STORE")) {
            return this.component1.getMonetizationNetwork("INSTALL_STORE", null);
        }
        if (i10 <= 1) {
            z10 = true;
        } else {
            f751i = (f752w + 117) % 128;
            z10 = false;
        }
        if (!z10) {
            f752w = (f751i + 23) % 128;
        } else {
            strComponent2 = component2();
        }
        this.component1.AFAdRevenueData("INSTALL_STORE", strComponent2);
        return strComponent2;
    }

    private static void getMonetizationNetwork(Map<String, Object> map, String str) {
        f751i = (f752w + 43) % 128;
        Intrinsics.checkNotNullParameter(map, "");
        if (str != null) {
            f751i = (f752w + 77) % 128;
            map.put(p524r4.HicDZW.KEY_PHONE, str);
            f752w = (f751i + 1) % 128;
        }
    }

    private void AFAdRevenueData(Map<String, Object> map, String str) {
        boolean z10;
        int i10 = f752w + 101;
        f751i = i10 % 128;
        if (i10 % 2 != 0) {
            Intrinsics.checkNotNullParameter(map, "");
            if (str != null && str.length() != 0) {
                int i11 = f751i + 17;
                f752w = i11 % 128;
                if (i11 % 2 == 0) {
                    map.put("referrer", str);
                    f752w = (f751i + 67) % 128;
                } else {
                    map.put("referrer", str);
                    throw null;
                }
            }
            String monetizationNetwork = this.component1.getMonetizationNetwork("extraReferrers", null);
            if (monetizationNetwork != null) {
                map.put("extraReferrers", monetizationNetwork);
            }
            String referrer = getMonetizationNetwork().getReferrer(this.component1);
            if (referrer == null || referrer.length() == 0) {
                f752w = (f751i + 17) % 128;
                z10 = true;
            } else {
                z10 = false;
            }
            if (!(!z10)) {
                return;
            }
            int i12 = f752w + 67;
            f751i = i12 % 128;
            if (i12 % 2 == 0) {
                int i13 = 10 / 0;
                if (map.get("referrer") != null) {
                    return;
                }
            } else if (map.get("referrer") != null) {
                return;
            }
            map.put("referrer", referrer);
            return;
        }
        Intrinsics.checkNotNullParameter(map, "");
        throw null;
    }

    private static /* synthetic */ Object getCurrencyIso4217Code(Object[] objArr) throws NoSuchAlgorithmException, PackageManager.NameNotFoundException, CertificateException {
        AFg1qSDK aFg1qSDK = (AFg1qSDK) objArr[0];
        f751i = (f752w + 55) % 128;
        String strN_ = AFj1iSDK.N_(aFg1qSDK.getMediationNetwork.getApplicationContext().getPackageManager(), aFg1qSDK.getMediationNetwork.getApplicationContext().getPackageName());
        int i10 = f751i + 121;
        f752w = i10 % 128;
        if (i10 % 2 != 0) {
            int i11 = 27 / 0;
        }
        return strN_;
    }

    private static boolean getMonetizationNetwork(File file) {
        f752w = (f751i + 93) % 128;
        if (file == null || (!file.exists())) {
            return true;
        }
        f751i = (f752w + 39) % 128;
        return false;
    }

    @Override // com.appsflyer.internal.AFg1rSDK
    public final long getCurrencyIso4217Code() {
        f752w = (f751i + 7) % 128;
        long jCurrentTimeMillis = System.currentTimeMillis();
        f751i = (f752w + 105) % 128;
        return jCurrentTimeMillis;
    }

    /* JADX WARN: Code duplicated, block: B:11:0x007a  */
    /* JADX WARN: Code duplicated, block: B:13:0x0085  */
    /* JADX WARN: Code duplicated, block: B:14:0x008f  */
    private void getCurrencyIso4217Code(Map<String, Object> map, boolean z10) {
        int i10;
        Intrinsics.checkNotNullParameter(map, "");
        HashMap map2 = new HashMap();
        map2.put("cpu_abi", getMediationNetwork("ro.product.cpu.abi"));
        map2.put("cpu_abi2", getMediationNetwork("ro.product.cpu.abi2"));
        map2.put("arch", getMediationNetwork("os.arch"));
        map2.put("build_display_id", getMediationNetwork("ro.build.display.id"));
        if (z10) {
            int i11 = f752w + 41;
            f751i = i11 % 128;
            if (i11 % 2 == 0) {
                getMediationNetwork(new Object[]{this, map2}, -217749996, 217750002, System.identityHashCode(this));
                if (this.areAllFieldsValid.getMonetizationNetwork.getMediationNetwork("appsFlyerCount", 1) <= 5) {
                    i10 = f751i + 85;
                    f752w = i10 % 128;
                    if (i10 % 2 == 0) {
                        map2.putAll(this.getMonetizationNetwork.AFAdRevenueData());
                    } else {
                        map2.putAll(this.getMonetizationNetwork.AFAdRevenueData());
                        throw null;
                    }
                }
            } else {
                getMediationNetwork(new Object[]{this, map2}, -217749996, 217750002, System.identityHashCode(this));
                if (this.areAllFieldsValid.getMonetizationNetwork.getMediationNetwork("appsFlyerCount", 0) <= 2) {
                    i10 = f751i + 85;
                    f752w = i10 % 128;
                    if (i10 % 2 == 0) {
                        map2.putAll(this.getMonetizationNetwork.AFAdRevenueData());
                    } else {
                        map2.putAll(this.getMonetizationNetwork.AFAdRevenueData());
                        throw null;
                    }
                }
            }
        }
        map2.put("dim", this.component2.getMediationNetwork(this.getMediationNetwork));
        map.put("deviceData", map2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v1, types: [int] */
    /* JADX WARN: Type inference failed for: r1v10 */
    /* JADX WARN: Type inference failed for: r1v11 */
    /* JADX WARN: Type inference failed for: r1v12 */
    /* JADX WARN: Type inference failed for: r1v13 */
    /* JADX WARN: Type inference failed for: r1v14 */
    /* JADX WARN: Type inference failed for: r1v2 */
    /* JADX WARN: Type inference failed for: r1v3, types: [java.io.Reader] */
    /* JADX WARN: Type inference failed for: r1v4 */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:25:0x005c -> B:43:0x0084). Please report as a decompilation issue!!! */
    private static String getMonetizationNetwork(File file, String str) {
        InputStreamReader inputStreamReader;
        int i10 = f752w;
        int i11 = i10 + 87;
        f751i = i11 % 128;
        ?? r10 = i11 % 2;
        if (r10 != 0) {
            try {
                try {
                    if (file == null) {
                        int i12 = i10 + 39;
                        f751i = i12 % 128;
                        if (i12 % 2 == 0) {
                            int i13 = 58 / 0;
                        }
                        return null;
                    }
                    try {
                        Properties properties = new Properties();
                        inputStreamReader = new InputStreamReader(new FileInputStream(file), Charset.defaultCharset());
                        try {
                            properties.load(inputStreamReader);
                            AFLogger.afInfoLog("Found PreInstall property!");
                            String property = properties.getProperty(str);
                            try {
                                inputStreamReader.close();
                                return property;
                            } catch (Throwable th2) {
                                AFLogger.afErrorLog(th2.getMessage(), th2);
                                return property;
                            }
                        } catch (FileNotFoundException unused) {
                            AFLogger.afDebugLog("PreInstall file wasn't found: " + file.getAbsolutePath());
                            r10 = inputStreamReader;
                            if (inputStreamReader != null) {
                                inputStreamReader.close();
                                r10 = inputStreamReader;
                            }
                            return null;
                        } catch (Throwable th3) {
                            th = th3;
                            AFLogger.afErrorLog(th.getMessage(), th);
                            r10 = inputStreamReader;
                            if (inputStreamReader != null) {
                                inputStreamReader.close();
                                r10 = inputStreamReader;
                            }
                            return null;
                        }
                    } catch (FileNotFoundException unused2) {
                        inputStreamReader = null;
                    } catch (Throwable th4) {
                        th = th4;
                        inputStreamReader = null;
                    }
                } catch (Throwable th5) {
                    AFLogger.afErrorLog(th5.getMessage(), th5);
                    r10 = r10;
                }
            } catch (Throwable th6) {
                if (r10 != 0) {
                    try {
                        r10.close();
                    } catch (Throwable th7) {
                        AFLogger.afErrorLog(th7.getMessage(), th7);
                    }
                }
                throw th6;
            }
        } else {
            throw null;
        }
    }

    private static /* synthetic */ Object AFAdRevenueData(Object[] objArr) {
        AFg1qSDK aFg1qSDK = (AFg1qSDK) objArr[0];
        Map map = (Map) objArr[1];
        int i10 = f751i + 119;
        f752w = i10 % 128;
        if (i10 % 2 != 0) {
            Intrinsics.checkNotNullParameter(map, "");
            map.putAll(aFg1qSDK.hashCode.getCurrencyIso4217Code());
            int i11 = 68 / 0;
        } else {
            Intrinsics.checkNotNullParameter(map, "");
            map.putAll(aFg1qSDK.hashCode.getCurrencyIso4217Code());
        }
        int i12 = f751i + 53;
        f752w = i12 % 128;
        if (i12 % 2 != 0) {
            int i13 = 1 / 0;
        }
        return null;
    }

    @Override // com.appsflyer.internal.AFg1rSDK
    public final void getMonetizationNetwork(Map<String, Object> map, AFe1mSDK aFe1mSDK) {
        getMediationNetwork(new Object[]{this, map, aFe1mSDK}, -1926240735, 1926240745, System.identityHashCode(this));
    }

    @Override // com.appsflyer.internal.AFg1rSDK
    public final void getCurrencyIso4217Code(Map<String, Object> map, int i10, int i11) {
        Intrinsics.checkNotNullParameter(map, "");
        map.put("counter", String.valueOf(i10));
        map.put(jGfEYZZVjlBl.Zka, String.valueOf(i11));
        boolean z10 = true;
        if (!component4()) {
            f751i = (f752w + 115) % 128;
        } else {
            f752w = (f751i + 61) % 128;
            z10 = false;
        }
        map.put("isFirstCall", String.valueOf(z10));
        f751i = (f752w + 37) % 128;
    }

    private void AFAdRevenueData(Map<String, Object> map, int i10) {
        boolean z10;
        Intrinsics.checkNotNullParameter(map, "");
        String strAreAllFieldsValid = this.areAllFieldsValid.areAllFieldsValid();
        String strAFAdRevenueData = AFAdRevenueData(this.component1, strAreAllFieldsValid);
        boolean z11 = false;
        if (strAFAdRevenueData == null || Intrinsics.areEqual(strAFAdRevenueData, strAreAllFieldsValid)) {
            z10 = false;
        } else {
            f751i = (f752w + 17) % 128;
            z10 = true;
        }
        if (strAFAdRevenueData == null) {
            int i11 = f751i + 79;
            f752w = i11 % 128;
            if (i11 % 2 != 0) {
                throw null;
            }
            if (strAreAllFieldsValid != null) {
                z11 = true;
            }
        }
        if (z10 || z11) {
            map.put("af_latestchannel", strAreAllFieldsValid);
        }
        String monetizationNetwork = getMonetizationNetwork(i10);
        if (monetizationNetwork != null) {
            Locale locale = Locale.getDefault();
            Intrinsics.checkNotNullExpressionValue(locale, "");
            Object lowerCase = monetizationNetwork.toLowerCase(locale);
            Intrinsics.checkNotNullExpressionValue(lowerCase, "");
            map.put("af_installstore", lowerCase);
        }
        String strAFAdRevenueData2 = AFAdRevenueData(i10);
        if (strAFAdRevenueData2 != null) {
            int i12 = f751i + 11;
            f752w = i12 % 128;
            if (i12 % 2 == 0) {
                Locale locale2 = Locale.getDefault();
                Intrinsics.checkNotNullExpressionValue(locale2, "");
                Object lowerCase2 = strAFAdRevenueData2.toLowerCase(locale2);
                Intrinsics.checkNotNullExpressionValue(lowerCase2, "");
                map.put("af_preinstall_name", lowerCase2);
            } else {
                Locale locale3 = Locale.getDefault();
                Intrinsics.checkNotNullExpressionValue(locale3, "");
                Object lowerCase3 = strAFAdRevenueData2.toLowerCase(locale3);
                Intrinsics.checkNotNullExpressionValue(lowerCase3, "");
                map.put("af_preinstall_name", lowerCase3);
                throw null;
            }
        } else {
            f751i = (f752w + 77) % 128;
        }
        String strComponent2 = component2();
        if (strComponent2 != null) {
            Locale locale4 = Locale.getDefault();
            Intrinsics.checkNotNullExpressionValue(locale4, "");
            Object lowerCase4 = strComponent2.toLowerCase(locale4);
            Intrinsics.checkNotNullExpressionValue(lowerCase4, "");
            map.put("af_currentstore", lowerCase4);
        }
    }

    private String getCurrencyIso4217Code(SimpleDateFormat simpleDateFormat, int i10) {
        Intrinsics.checkNotNullParameter(simpleDateFormat, "");
        String monetizationNetwork = this.component1.getMonetizationNetwork("appsFlyerFirstInstall", null);
        if (monetizationNetwork == null) {
            int i11 = f751i + 125;
            f752w = i11 % 128;
            if (i11 % 2 == 0 ? i10 > 1 : i10 > 0) {
                monetizationNetwork = "";
            } else {
                AFLogger.afDebugLog("AppsFlyer: first launch detected");
                String str = simpleDateFormat.format(new Date());
                f752w = (f751i + 121) % 128;
                monetizationNetwork = str;
            }
            this.component1.AFAdRevenueData("appsFlyerFirstInstall", monetizationNetwork);
            f751i = (f752w + 59) % 128;
        }
        AFh1ySDK.i$default(AFLogger.INSTANCE, AFg1cSDK.GENERAL, "AppsFlyer: first launch date: " + monetizationNetwork, false, 4, null);
        Intrinsics.checkNotNullExpressionValue(monetizationNetwork, "");
        return monetizationNetwork;
    }

    private void getCurrencyIso4217Code(AFh1jSDK aFh1jSDK, String str, String str2, AFb1rSDK aFb1rSDK) {
        f751i = (f752w + 53) % 128;
        Intrinsics.checkNotNullParameter(aFh1jSDK, "");
        Map<String, Object> map = aFh1jSDK.getCurrencyIso4217Code;
        if (aFh1jSDK.getCurrencyIso4217Code() == AFe1mSDK.CONVERSION) {
            f751i = (f752w + 13) % 128;
            Intrinsics.checkNotNullExpressionValue(map, "");
            equals(map);
            copy(map);
            toString(map);
            AFa1zSDK.getMonetizationNetwork(this.equals, this.areAllFieldsValid);
            f751i = (f752w + 3) % 128;
        }
        Intrinsics.checkNotNullExpressionValue(map, "");
        copydefault(map);
        getMediationNetwork(new Object[]{this, map}, 1978462197, -1978462194, System.identityHashCode(this));
        getMediationNetwork(new Object[]{this, map}, -2029029470, 2029029475, System.identityHashCode(this));
        getMonetizationNetwork(map, str2);
        AFAdRevenueData(map, str);
        AFInAppEventParameterName(map);
        if (aFb1rSDK != null) {
            int i10 = f751i + 9;
            f752w = i10 % 128;
            if (i10 % 2 == 0) {
                aFb1rSDK.getMonetizationNetwork(map);
            } else {
                aFb1rSDK.getMonetizationNetwork(map);
                int i11 = 18 / 0;
            }
        }
    }

    private static String AFAdRevenueData(AFc1oSDK aFc1oSDK, String str) {
        f752w = (f751i + 77) % 128;
        String monetizationNetwork = aFc1oSDK.getMonetizationNetwork("CACHED_CHANNEL", null);
        if (monetizationNetwork != null) {
            f751i = (f752w + 27) % 128;
            return monetizationNetwork;
        }
        aFc1oSDK.AFAdRevenueData("CACHED_CHANNEL", str);
        return str;
    }

    private static File AFAdRevenueData(String str) {
        if (str != null) {
            try {
                if (StringsKt.trim((CharSequence) str).toString().length() > 0) {
                    return new File(StringsKt.trim((CharSequence) str).toString());
                }
                f751i = (f752w + 3) % 128;
            } catch (Throwable th2) {
                AFLogger.afErrorLog(th2.getMessage(), th2);
            }
        }
        f752w = (f751i + 5) % 128;
        return null;
    }

    private static void AFAdRevenueData(Map<String, Object> map, AFh1jSDK aFh1jSDK) {
        Intrinsics.checkNotNullParameter(map, "");
        Intrinsics.checkNotNullParameter(aFh1jSDK, "");
        String str = aFh1jSDK.component4;
        if (str != null) {
            map.put("eventName", str);
            Map map2 = aFh1jSDK.AFAdRevenueData;
            if (map2 == null) {
                map2 = new HashMap();
            }
            map.put("eventValue", new JSONObject(map2).toString());
        }
    }

    @Override // com.appsflyer.internal.AFg1rSDK
    public final Long AFAdRevenueData() {
        return (Long) getMediationNetwork(new Object[]{this}, -1521351773, 1521351785, System.identityHashCode(this));
    }

    private final String getCurrencyIso4217Code(String str) {
        f752w = (f751i + 63) % 128;
        String monetizationNetwork = this.areAllFieldsValid.getMonetizationNetwork(str);
        int i10 = f751i + 3;
        f752w = i10 % 128;
        if (i10 % 2 == 0) {
            return monetizationNetwork;
        }
        throw null;
    }

    private void getCurrencyIso4217Code(Map<String, Object> map, String str) {
        getMediationNetwork(new Object[]{this, map, str}, -361587280, 361587287, System.identityHashCode(this));
    }
}
