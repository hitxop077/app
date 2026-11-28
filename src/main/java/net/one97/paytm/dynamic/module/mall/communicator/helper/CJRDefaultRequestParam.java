package net.one97.paytm.dynamic.module.mall.communicator.helper;

import android.content.Context;
import android.content.pm.PackageManager;
import android.net.Uri;
import android.os.Build;
import android.telephony.TelephonyManager;
import android.text.TextUtils;
import androidx.compose.ui.graphics.vector.aVy.lOwuPvixBgDWa;
import java.io.UnsupportedEncodingException;
import java.net.URLEncoder;
import java.util.HashMap;
import java.util.Map;
import net.one97.paytm.dynamic.module.mall.JarvisHelper;
import net.one97.paytm.dynamic.module.mall.communicator.util.CJRAddressProvider;
import net.one97.paytm.dynamic.module.mall.communicator.util.CJRAppCommonUtility;
import net.one97.paytm.dynamic.module.mall.communicator.util.CJRAppUtility;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.paytm.phoenix.viewmodel.pHS.gVZkz;
import net.one97.storefront.utils.SFConstants;
import p497q7.BgOcqi;
import p497q7.SFMiYa;
import p497q7.VVpVRy;
import p524r4.HicDZW;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
public class CJRDefaultRequestParam {
    private static final String ENC_UTF = "UTF-8";
    private static final String KM_TAG_CLIENT = "client";
    private static final String KM_TAG_DEVICE_IDENTIFIER = "deviceIdentifier";
    private static final String KM_TAG_DEVICE_MANUFACTURER = "deviceManufacturer";
    private static final String KM_TAG_DEVICE_NAME = "deviceName";
    private static final String KM_TAG_SSO_TOKEN = "sso_token";
    private static final String KM_TAG_VERSION = "version";
    private static String TAG = "CJRDefaultRequestParam";
    private static final String TAG_APP_LANGUAGE = "language";
    private static final String TAG_DEVICE = "device";
    private static final String TAG_IMEI = "imei";
    private static final String TAG_LANG_ID = "lang_id";
    private static final String TAG_LATITUDE = "lat";
    private static final String TAG_LATITUDE_FULL = "latitude";
    private static final String TAG_LOCALE = "locale";
    private static final String TAG_LONGITUDE = "long";
    private static final String TAG_LONGITUDE_FULL = "longitude";
    private static final String TAG_NETWORK_TYPE = "networkType";
    private static final String TAG_OS_VERSION = "osVersion";
    private static final String TAG_PINCODE = "pincode";
    private static final String TAG_PLAY_STORE_INSTALL = "playStore";
    private static final String TAG_SIM_1 = "sim1";
    private static String VALUE_CLIENT;
    private static String mDeviceIdentifier;
    private static String mDeviceManufacturer;
    private static String mDeviceName;
    private static String mSsoToken;
    private static String mVersion;

    private CJRDefaultRequestParam() {
    }

    private static void appendPincode(Context context, StringBuilder sb2) {
        String pincode = CJRAddressProvider.getPincode(context);
        if (TextUtils.isEmpty(pincode)) {
            return;
        }
        if (sb2.length() > 1) {
            sb2.append("&pincode=" + pincode);
            return;
        }
        sb2.append("pincode=" + pincode);
    }

    public static String appendWebUrlParams(Context context, String str, String str2, String str3) {
        if (str != null && str2 != null && str3 != null) {
            try {
                try {
                    mVersion = context.getPackageManager().getPackageInfo(context.getPackageName(), 0).versionName;
                } catch (Exception e10) {
                    e10.getMessage();
                }
                Uri.Builder builderAppendQueryParameter = Uri.parse(str).buildUpon().appendQueryParameter(str2, str3);
                String client = CJRAppUtility.getClient();
                if (client != null) {
                    builderAppendQueryParameter.appendQueryParameter("client", client);
                }
                String str4 = mVersion;
                if (str4 != null) {
                    builderAppendQueryParameter.appendQueryParameter("version", str4);
                }
                return builderAppendQueryParameter.build().toString();
            } catch (Exception e11) {
                e11.getMessage();
            }
        }
        return str;
    }

    public static HashMap<String, String> getAuthDefaultHeaders(Context context) {
        HashMap<String, String> map = new HashMap<>();
        String str = Build.MANUFACTURER;
        String str2 = Build.MODEL;
        try {
            String strEncode = URLEncoder.encode(str.replace(" ", "_"), "UTF-8");
            mDeviceManufacturer = strEncode;
            if (strEncode != null) {
                map.put(KM_TAG_DEVICE_MANUFACTURER, strEncode);
            }
        } catch (UnsupportedEncodingException e10) {
            e10.getMessage();
        } catch (Exception e11) {
            e11.getMessage();
        }
        try {
            String strEncode2 = URLEncoder.encode(str2.replace(" ", "_"), "UTF-8");
            mDeviceName = strEncode2;
            if (strEncode2 != null) {
                map.put("deviceName", strEncode2);
            }
        } catch (UnsupportedEncodingException e12) {
            e12.getMessage();
        } catch (Exception e13) {
            e13.getMessage();
        }
        String imeiNumber = CJRAppCommonUtility.getImeiNumber(context);
        if (!TextUtils.isEmpty(imeiNumber)) {
            map.put("imei", imeiNumber);
        }
        String str3 = mDeviceIdentifier;
        if (str3 != null) {
            map.put(KM_TAG_DEVICE_IDENTIFIER, str3);
        }
        map.put("client", CJRAppUtility.getClient());
        String oSReleaseVersion = getOSReleaseVersion();
        if (!TextUtils.isEmpty(getOSReleaseVersion())) {
            map.put("osVersion", oSReleaseVersion);
        }
        try {
            mVersion = context.getPackageManager().getPackageInfo(context.getPackageName(), 0).versionName;
        } catch (PackageManager.NameNotFoundException e14) {
            e14.getMessage();
        }
        String str4 = mVersion;
        if (str4 != null) {
            map.put("version", str4);
        }
        String simSerialNumber = CJRAppCommonUtility.getSimSerialNumber(context);
        if (!TextUtils.isEmpty(simSerialNumber)) {
            map.put(TAG_SIM_1, simSerialNumber);
        }
        String latitude = CJRAddressProvider.getLatitude(context);
        String longitude = CJRAddressProvider.getLongitude(context);
        if (!TextUtils.isEmpty(latitude) && !TextUtils.isEmpty(longitude)) {
            map.put("lat", latitude);
            map.put("latitude", latitude);
            map.put("long", longitude);
            map.put("longitude", longitude);
        }
        putPincode(context, map);
        String networkType = CJRAppCommonUtility.getNetworkType(context);
        if (networkType != null && networkType.trim().length() > 0) {
            map.put(TAG_NETWORK_TYPE, networkType);
        }
        String appLanguage = CJRAppCommonUtility.getAppLanguage(context);
        if (appLanguage != null && appLanguage.trim().length() > 0) {
            map.put("language", appLanguage);
            map.put("applanguage", appLanguage);
        }
        return map;
    }

    public static String getAuthDefaultParams() {
        Context applicationContext = JarvisHelper.getApplicationContext();
        TelephonyManager telephonyManager = (TelephonyManager) applicationContext.getSystemService(HicDZW.KEY_PHONE);
        mSsoToken = VVpVRy.zDWsfFRp(applicationContext);
        try {
            mVersion = applicationContext.getPackageManager().getPackageInfo(applicationContext.getPackageName(), 0).versionName;
        } catch (PackageManager.NameNotFoundException e10) {
            e10.getMessage();
        }
        String str = Build.MANUFACTURER;
        String str2 = Build.MODEL;
        String deviceIdentifier = CJRAppCommonUtility.getDeviceIdentifier(applicationContext, telephonyManager);
        mDeviceIdentifier = deviceIdentifier;
        try {
            mDeviceIdentifier = URLEncoder.encode(deviceIdentifier, "UTF-8");
        } catch (UnsupportedEncodingException e11) {
            e11.getMessage();
        }
        StringBuilder sb2 = new StringBuilder();
        sb2.append("?");
        if (mDeviceIdentifier != null) {
            if (sb2.length() > 1) {
                sb2.append("&deviceIdentifier=" + mDeviceIdentifier);
            } else {
                sb2.append("deviceIdentifier=" + mDeviceIdentifier);
            }
        }
        try {
            String strEncode = URLEncoder.encode(str.replace(" ", "_"), "UTF-8");
            mDeviceManufacturer = strEncode;
            if (strEncode != null) {
                if (sb2.length() > 1) {
                    sb2.append("&deviceManufacturer=" + mDeviceManufacturer);
                } else {
                    sb2.append("deviceManufacturer=" + mDeviceManufacturer);
                }
            }
        } catch (UnsupportedEncodingException e12) {
            e12.getMessage();
        } catch (Exception e13) {
            e13.getMessage();
        }
        try {
            String strEncode2 = URLEncoder.encode(str2.replace(" ", "_"), "UTF-8");
            mDeviceName = strEncode2;
            if (strEncode2 != null) {
                if (sb2.length() > 1) {
                    sb2.append("&deviceName=" + mDeviceName);
                } else {
                    sb2.append("deviceName=" + mDeviceName);
                }
            }
        } catch (UnsupportedEncodingException e14) {
            e14.getMessage();
        } catch (Exception e15) {
            e15.getMessage();
        }
        String client = CJRAppUtility.getClient();
        if (client != null) {
            if (sb2.length() > 1) {
                sb2.append("&client=" + client);
            } else {
                sb2.append("client=" + client);
            }
        }
        if (mVersion != null) {
            if (sb2.length() > 1) {
                sb2.append("&version=" + mVersion);
            } else {
                sb2.append("version=" + mVersion);
            }
        }
        if (isPlayStoreInstall(applicationContext)) {
            if (sb2.length() > 1) {
                sb2.append("&playStore=true");
            } else {
                sb2.append("playStore=true");
            }
        } else if (sb2.length() > 1) {
            sb2.append("&playStore=false");
        } else {
            sb2.append("playStore=false");
        }
        String latitude = CJRAddressProvider.getLatitude(applicationContext);
        String longitude = CJRAddressProvider.getLongitude(applicationContext);
        if (!TextUtils.isEmpty(latitude) && !TextUtils.isEmpty(longitude)) {
            if (sb2.length() > 1) {
                sb2.append("&lat=" + latitude + "&long" + SFMiYa.EQUAL_TO + longitude);
            } else {
                sb2.append("lat=" + latitude + "&long" + SFMiYa.EQUAL_TO + longitude);
            }
        }
        appendPincode(applicationContext, sb2);
        String appLanguage = CJRAppCommonUtility.getAppLanguage(applicationContext);
        if (appLanguage != null && appLanguage.trim().length() > 0) {
            if (sb2.length() > 1) {
                sb2.append("&language=" + appLanguage);
            } else {
                sb2.append("language=" + appLanguage);
            }
        }
        String networkType = CJRAppCommonUtility.getNetworkType(applicationContext);
        if (networkType != null && networkType.trim().length() > 0) {
            if (sb2.length() > 1) {
                sb2.append("&networkType=" + networkType);
            } else {
                sb2.append("networkType=" + networkType);
            }
        }
        String imeiNumber = CJRAppCommonUtility.getImeiNumber(applicationContext);
        if (!TextUtils.isEmpty(imeiNumber)) {
            if (sb2.length() > 1) {
                sb2.append("&imei=" + imeiNumber);
            } else {
                sb2.append("imei=" + imeiNumber);
            }
        }
        String oSReleaseVersion = getOSReleaseVersion();
        if (!TextUtils.isEmpty(getOSReleaseVersion())) {
            if (sb2.length() > 1) {
                sb2.append("&osVersion=" + oSReleaseVersion);
            } else {
                sb2.append("osVersion=" + oSReleaseVersion);
            }
        }
        String simSerialNumber = CJRAppCommonUtility.getSimSerialNumber(applicationContext);
        if (!TextUtils.isEmpty(simSerialNumber)) {
            if (sb2.length() > 1) {
                sb2.append("&sim1=" + simSerialNumber);
            } else {
                sb2.append("sim1=" + simSerialNumber);
            }
        }
        if (isToAddLocalInRequest()) {
            String appLanguageISOFormat = CJRAppCommonUtility.getAppLanguageISOFormat(applicationContext);
            if (TextUtils.isEmpty(appLanguageISOFormat)) {
                appLanguageISOFormat = SDKConstants.GA_LABEL_ENG_LANG;
            }
            if (appLanguageISOFormat != null && appLanguageISOFormat.trim().length() > 0) {
                if (sb2.length() > 1) {
                    sb2.append("&locale=" + appLanguageISOFormat);
                } else {
                    sb2.append("locale=" + appLanguageISOFormat);
                }
            }
        }
        return sb2.toString();
    }

    public static String getDefaultParams(Context context, boolean z10) {
        String str;
        TelephonyManager telephonyManager = (TelephonyManager) context.getSystemService(HicDZW.KEY_PHONE);
        mSsoToken = VVpVRy.zDWsfFRp(context);
        try {
            mVersion = context.getPackageManager().getPackageInfo(context.getPackageName(), 0).versionName;
        } catch (PackageManager.NameNotFoundException e10) {
            e10.getMessage();
        }
        String str2 = Build.MANUFACTURER;
        String str3 = Build.MODEL;
        String deviceIdentifier = CJRAppCommonUtility.getDeviceIdentifier(context, telephonyManager);
        mDeviceIdentifier = deviceIdentifier;
        try {
            mDeviceIdentifier = URLEncoder.encode(deviceIdentifier, "UTF-8");
        } catch (UnsupportedEncodingException e11) {
            e11.getMessage();
        }
        StringBuilder sb2 = new StringBuilder();
        sb2.append("?");
        if (z10 && (str = mSsoToken) != null && str.length() > 0) {
            sb2.append("sso_token=" + mSsoToken);
        }
        if (mDeviceIdentifier != null) {
            if (sb2.length() > 1) {
                sb2.append("&deviceIdentifier=" + mDeviceIdentifier);
            } else {
                sb2.append("deviceIdentifier=" + mDeviceIdentifier);
            }
        }
        try {
            String strEncode = URLEncoder.encode(str2.replace(" ", "_"), "UTF-8");
            mDeviceManufacturer = strEncode;
            if (strEncode != null) {
                if (sb2.length() > 1) {
                    sb2.append("&deviceManufacturer=" + mDeviceManufacturer);
                } else {
                    sb2.append("deviceManufacturer=" + mDeviceManufacturer);
                }
            }
        } catch (UnsupportedEncodingException e12) {
            e12.getMessage();
        } catch (Exception e13) {
            e13.getMessage();
        }
        try {
            String strEncode2 = URLEncoder.encode(str3.replace(" ", "_"), "UTF-8");
            mDeviceName = strEncode2;
            if (strEncode2 != null) {
                if (sb2.length() > 1) {
                    sb2.append("&deviceName=" + mDeviceName);
                } else {
                    sb2.append("deviceName=" + mDeviceName);
                }
            }
        } catch (UnsupportedEncodingException e14) {
            e14.getMessage();
        } catch (Exception e15) {
            e15.getMessage();
        }
        String str4 = VALUE_CLIENT;
        if (str4 != null) {
            if (sb2.length() > 1) {
                sb2.append("&client=" + str4);
            } else {
                sb2.append("client=" + str4);
            }
        }
        if (mVersion != null) {
            if (sb2.length() > 1) {
                sb2.append("&version=" + mVersion);
            } else {
                sb2.append("version=" + mVersion);
            }
        }
        if (isPlayStoreInstall(context)) {
            if (sb2.length() > 1) {
                sb2.append("&playStore=true");
            } else {
                sb2.append("playStore=true");
            }
        } else if (sb2.length() > 1) {
            sb2.append("&playStore=false");
        } else {
            sb2.append("playStore=false");
        }
        String latitude = CJRAddressProvider.getLatitude(context);
        String longitude = CJRAddressProvider.getLongitude(context);
        if (!TextUtils.isEmpty(latitude) && !TextUtils.isEmpty(longitude)) {
            if (sb2.length() > 1) {
                sb2.append("&lat=" + latitude + "&long" + SFMiYa.EQUAL_TO + longitude);
            } else {
                sb2.append("lat=" + latitude + "&long" + SFMiYa.EQUAL_TO + longitude);
            }
        }
        appendPincode(context, sb2);
        String appLanguage = CJRAppCommonUtility.getAppLanguage(context);
        if (appLanguage != null && appLanguage.trim().length() > 0) {
            if (sb2.length() > 1) {
                sb2.append("&language=" + appLanguage);
            } else {
                sb2.append("language=" + appLanguage);
            }
        }
        String networkType = CJRAppCommonUtility.getNetworkType(context);
        if (networkType != null && networkType.trim().length() > 0) {
            if (sb2.length() > 1) {
                sb2.append("&networkType=" + networkType);
            } else {
                sb2.append("networkType=" + networkType);
            }
        }
        String imeiNumber = CJRAppCommonUtility.getImeiNumber(context);
        if (!TextUtils.isEmpty(imeiNumber)) {
            if (sb2.length() > 1) {
                sb2.append("&imei=" + imeiNumber);
            } else {
                sb2.append("imei=" + imeiNumber);
            }
        }
        String oSReleaseVersion = getOSReleaseVersion();
        if (!TextUtils.isEmpty(getOSReleaseVersion())) {
            if (sb2.length() > 1) {
                sb2.append("&osVersion=" + oSReleaseVersion);
            } else {
                sb2.append("osVersion=" + oSReleaseVersion);
            }
        }
        String strELbhX59K = BgOcqi.eLbhX59K(context);
        if (strELbhX59K != null) {
            int iIntValue = getLanguageMapID().get(strELbhX59K).intValue();
            if (iIntValue == 0) {
                iIntValue = 1;
            }
            sb2.append("&lang_id=" + iIntValue);
        }
        if (isToAddLocalInRequest()) {
            String appLanguageISOFormat = CJRAppCommonUtility.getAppLanguageISOFormat(context);
            if (TextUtils.isEmpty(appLanguageISOFormat)) {
                appLanguageISOFormat = SDKConstants.GA_LABEL_ENG_LANG;
            }
            if (appLanguageISOFormat != null && appLanguageISOFormat.trim().length() > 0) {
                if (sb2.length() > 1) {
                    sb2.append("&locale=" + appLanguageISOFormat);
                } else {
                    sb2.append("locale=" + appLanguageISOFormat);
                }
            }
        }
        return sb2.toString();
    }

    public static String getDefaultParamsForProductDetail(String str, Context context) {
        Object systemService = context.getSystemService(HicDZW.KEY_PHONE);
        if (systemService == null) {
            String deviceIdentifier = CJRAppCommonUtility.getDeviceIdentifier(context, (TelephonyManager) systemService);
            mDeviceIdentifier = deviceIdentifier;
            try {
                mDeviceIdentifier = URLEncoder.encode(deviceIdentifier, "UTF-8");
            } catch (UnsupportedEncodingException e10) {
                e10.getMessage();
            }
        } else {
            String deviceIdentifier2 = CJRAppCommonUtility.getDeviceIdentifier(context, (TelephonyManager) context.getSystemService(HicDZW.KEY_PHONE));
            mDeviceIdentifier = deviceIdentifier2;
            try {
                mDeviceIdentifier = URLEncoder.encode(deviceIdentifier2, "UTF-8");
            } catch (UnsupportedEncodingException e11) {
                e11.getMessage();
            }
        }
        mSsoToken = VVpVRy.zDWsfFRp(context);
        try {
            mVersion = context.getPackageManager().getPackageInfo(context.getPackageName(), 0).versionName;
        } catch (PackageManager.NameNotFoundException e12) {
            e12.getMessage();
        }
        String str2 = Build.MANUFACTURER;
        String str3 = Build.MODEL;
        StringBuilder sb2 = new StringBuilder();
        Uri uri = Uri.parse(str);
        sb2.append(str);
        if (uri != null) {
            if (uri.getQuery() != null) {
                sb2.append("&");
            } else {
                sb2.append("?");
            }
        }
        String str4 = mSsoToken;
        if (str4 != null && !str4.equalsIgnoreCase("")) {
            sb2.append("sso_token=" + mSsoToken + "&");
        }
        if (mDeviceIdentifier != null) {
            if (sb2.length() > 1) {
                sb2.append("&deviceIdentifier=" + mDeviceIdentifier);
            } else {
                sb2.append("deviceIdentifier=" + mDeviceIdentifier);
            }
        }
        try {
            String strEncode = URLEncoder.encode(str2.replace(" ", "_"), "UTF-8");
            mDeviceManufacturer = strEncode;
            if (strEncode != null) {
                if (sb2.length() > 1) {
                    sb2.append("&deviceManufacturer=" + mDeviceManufacturer);
                } else {
                    sb2.append("deviceManufacturer=" + mDeviceManufacturer);
                }
            }
        } catch (UnsupportedEncodingException e13) {
            e13.getMessage();
        } catch (Exception e14) {
            e14.getMessage();
        }
        try {
            String strEncode2 = URLEncoder.encode(str3.replace(" ", "_"), "UTF-8");
            mDeviceName = strEncode2;
            if (strEncode2 != null) {
                if (sb2.length() > 1) {
                    sb2.append("&deviceName=" + mDeviceName);
                } else {
                    sb2.append("deviceName=" + mDeviceName);
                }
            }
        } catch (UnsupportedEncodingException e15) {
            e15.getMessage();
        } catch (Exception e16) {
            e16.getMessage();
        }
        String client = CJRAppUtility.getClient();
        if (client != null) {
            if (sb2.length() > 1) {
                sb2.append("&client=" + client);
            } else {
                sb2.append("client=" + client);
            }
        }
        if (mVersion != null) {
            if (sb2.length() > 1) {
                sb2.append("&version=" + mVersion);
            } else {
                sb2.append("version=" + mVersion);
            }
        }
        if (isPlayStoreInstall(context)) {
            if (sb2.length() > 1) {
                sb2.append("&playStore=true");
            } else {
                sb2.append("playStore=true");
            }
        } else if (sb2.length() > 1) {
            sb2.append("&playStore=false");
        } else {
            sb2.append("playStore=false");
        }
        String latitude = CJRAddressProvider.getLatitude(context);
        String longitude = CJRAddressProvider.getLongitude(context);
        if (!TextUtils.isEmpty(latitude) && !TextUtils.isEmpty(longitude)) {
            if (sb2.length() > 1) {
                sb2.append("&lat=" + latitude + "&long" + SFMiYa.EQUAL_TO + longitude);
            } else {
                sb2.append("lat=" + latitude + "&long" + SFMiYa.EQUAL_TO + longitude);
            }
        }
        appendPincode(context, sb2);
        String appLanguage = CJRAppCommonUtility.getAppLanguage(context);
        if (appLanguage != null && appLanguage.trim().length() > 0) {
            if (sb2.length() > 1) {
                sb2.append("&language=" + appLanguage);
            } else {
                sb2.append("language=" + appLanguage);
            }
        }
        String networkType = CJRAppCommonUtility.getNetworkType(context);
        if (networkType != null && networkType.trim().length() > 0) {
            if (sb2.length() > 1) {
                sb2.append("&networkType=" + networkType);
            } else {
                sb2.append("networkType=" + networkType);
            }
        }
        String imeiNumber = CJRAppCommonUtility.getImeiNumber(context);
        if (!TextUtils.isEmpty(imeiNumber)) {
            if (sb2.length() > 1) {
                sb2.append("&imei=" + imeiNumber);
            } else {
                sb2.append("imei=" + imeiNumber);
            }
        }
        String oSReleaseVersion = getOSReleaseVersion();
        if (!TextUtils.isEmpty(getOSReleaseVersion())) {
            if (sb2.length() > 1) {
                sb2.append("&osVersion=" + oSReleaseVersion);
            } else {
                sb2.append("osVersion=" + oSReleaseVersion);
            }
        }
        if (isToAddLocalInRequest()) {
            String locale = CJRAppCommonUtility.getLocale();
            if (!TextUtils.isEmpty(locale)) {
                if (sb2.length() > 1) {
                    sb2.append("&locale=" + locale);
                } else {
                    sb2.append("locale=" + locale);
                }
            }
        }
        return sb2.toString();
    }

    public static String getDefaultParamsForProductDetailWithoutSSO(String str, Context context) {
        return getDefaultParamsForProductDetailWithoutSSO(str, context, false);
    }

    private static Map<String, Integer> getLanguageMapID() {
        HashMap map = new HashMap();
        map.put("en", 1);
        map.put("ml", 6);
        map.put("te", 9);
        map.put("ta", 8);
        map.put("or", 4);
        map.put("mr", 5);
        map.put("gu", 10);
        map.put("pa", 11);
        map.put("bn", 3);
        map.put("hi", 2);
        map.put("kn", 7);
        map.put("en_US", 1);
        map.put("hi_Latn", 12);
        return map;
    }

    public static String getOSReleaseVersion() {
        try {
            return Build.VERSION.RELEASE;
        } catch (Exception unused) {
            return null;
        }
    }

    public static boolean isPlayStoreInstall(Context context) {
        try {
            PackageManager packageManager = context.getPackageManager();
            if (packageManager == null) {
                return false;
            }
            String installerPackageName = packageManager.getInstallerPackageName(context.getPackageName());
            if (TextUtils.isEmpty(installerPackageName)) {
                return false;
            }
            return SFConstants.COM_ANDROID_VENDING.equalsIgnoreCase(installerPackageName);
        } catch (Exception e10) {
            e10.getMessage();
            return false;
        }
    }

    public static boolean isToAddLocalInRequest() {
        return true;
    }

    private static void putPincode(Context context, HashMap<String, String> map) {
        String pincode = CJRAddressProvider.getPincode(context);
        if (TextUtils.isEmpty(pincode)) {
            return;
        }
        map.put("pincode", pincode);
    }

    public static Map<String, String> getDefaultParamsAsMap(boolean z10) {
        String str;
        String str2 = gVZkz.QZM;
        Context applicationContext = JarvisHelper.getApplicationContext();
        TelephonyManager telephonyManager = (TelephonyManager) applicationContext.getSystemService(HicDZW.KEY_PHONE);
        mSsoToken = VVpVRy.zDWsfFRp(applicationContext);
        try {
            mVersion = applicationContext.getPackageManager().getPackageInfo(applicationContext.getPackageName(), 0).versionName;
        } catch (PackageManager.NameNotFoundException e10) {
            e10.getMessage();
        }
        String str3 = Build.MANUFACTURER;
        String str4 = Build.MODEL;
        String deviceIdentifier = CJRAppCommonUtility.getDeviceIdentifier(applicationContext, telephonyManager);
        mDeviceIdentifier = deviceIdentifier;
        try {
            mDeviceIdentifier = URLEncoder.encode(deviceIdentifier, "UTF-8");
        } catch (UnsupportedEncodingException e11) {
            e11.getMessage();
        }
        HashMap map = new HashMap();
        if (z10 && (str = mSsoToken) != null && str.length() > 0) {
            map.put("sso_token", mSsoToken);
        }
        String str5 = mDeviceIdentifier;
        if (str5 != null) {
            map.put(KM_TAG_DEVICE_IDENTIFIER, str5);
        }
        try {
            String strEncode = URLEncoder.encode(str3.replace(" ", str2), "UTF-8");
            mDeviceManufacturer = strEncode;
            if (strEncode != null) {
                map.put(KM_TAG_DEVICE_MANUFACTURER, strEncode);
            }
        } catch (UnsupportedEncodingException e12) {
            e12.getMessage();
        } catch (Exception e13) {
            e13.getMessage();
        }
        try {
            String strEncode2 = URLEncoder.encode(str4.replace(" ", str2), "UTF-8");
            mDeviceName = strEncode2;
            if (strEncode2 != null) {
                map.put("deviceName", strEncode2);
            }
        } catch (UnsupportedEncodingException e14) {
            e14.getMessage();
        } catch (Exception e15) {
            e15.getMessage();
        }
        String client = CJRAppUtility.getClient();
        if (client != null) {
            map.put("client", client);
        }
        String str6 = mVersion;
        if (str6 != null) {
            map.put("version", str6);
        }
        if (isPlayStoreInstall(applicationContext)) {
            map.put(TAG_PLAY_STORE_INSTALL, String.valueOf(true));
        } else {
            map.put(TAG_PLAY_STORE_INSTALL, String.valueOf(false));
        }
        String latitude = CJRAddressProvider.getLatitude(applicationContext);
        String longitude = CJRAddressProvider.getLongitude(applicationContext);
        if (!TextUtils.isEmpty(latitude) && !TextUtils.isEmpty(longitude)) {
            map.put("lat", latitude);
            map.put("long", longitude);
        }
        putPincode(applicationContext, map);
        String appLanguage = CJRAppCommonUtility.getAppLanguage(applicationContext);
        if (appLanguage != null && appLanguage.trim().length() > 0) {
            map.put("language", appLanguage);
        }
        String networkType = CJRAppCommonUtility.getNetworkType(applicationContext);
        if (networkType != null && networkType.trim().length() > 0) {
            map.put(TAG_NETWORK_TYPE, networkType);
        }
        String imeiNumber = CJRAppCommonUtility.getImeiNumber(applicationContext);
        if (!TextUtils.isEmpty(imeiNumber)) {
            map.put("imei", imeiNumber);
        }
        String oSReleaseVersion = getOSReleaseVersion();
        if (!TextUtils.isEmpty(oSReleaseVersion)) {
            map.put("osVersion", oSReleaseVersion);
        }
        String strELbhX59K = BgOcqi.eLbhX59K(applicationContext);
        if (!TextUtils.isEmpty(strELbhX59K)) {
            int iIntValue = getLanguageMapID().get(strELbhX59K).intValue();
            map.put("lang_id", String.valueOf(iIntValue != 0 ? iIntValue : 1));
        }
        map.put("device", "android");
        return map;
    }

    public static String getDefaultParamsForProductDetailWithoutSSO(String str, Context context, boolean z10) {
        String client;
        if (str == null) {
            return str;
        }
        Object systemService = context.getSystemService(HicDZW.KEY_PHONE);
        if (systemService == null) {
            String deviceIdentifier = CJRAppCommonUtility.getDeviceIdentifier(context, (TelephonyManager) systemService);
            mDeviceIdentifier = deviceIdentifier;
            try {
                mDeviceIdentifier = URLEncoder.encode(deviceIdentifier, "UTF-8");
            } catch (UnsupportedEncodingException e10) {
                e10.getMessage();
            }
        } else {
            String deviceIdentifier2 = CJRAppCommonUtility.getDeviceIdentifier(context, (TelephonyManager) context.getSystemService(HicDZW.KEY_PHONE));
            mDeviceIdentifier = deviceIdentifier2;
            try {
                mDeviceIdentifier = URLEncoder.encode(deviceIdentifier2, "UTF-8");
            } catch (UnsupportedEncodingException e11) {
                e11.getMessage();
            }
        }
        try {
            mVersion = context.getPackageManager().getPackageInfo(context.getPackageName(), 0).versionName;
        } catch (PackageManager.NameNotFoundException e12) {
            e12.getMessage();
        }
        String str2 = Build.MANUFACTURER;
        String str3 = Build.MODEL;
        StringBuilder sb2 = new StringBuilder();
        try {
            Uri uri = Uri.parse(str);
            sb2.append(str);
            if (uri != null) {
                if (uri.getQuery() != null) {
                    sb2.append("&");
                } else {
                    sb2.append("?");
                }
            }
        } catch (Exception e13) {
            e13.getMessage();
        }
        if (mDeviceIdentifier != null) {
            if (sb2.length() > 1) {
                sb2.append("&deviceIdentifier=" + mDeviceIdentifier);
            } else {
                sb2.append("deviceIdentifier=" + mDeviceIdentifier);
            }
        }
        try {
            String strEncode = URLEncoder.encode(str2.replace(" ", "_"), "UTF-8");
            mDeviceManufacturer = strEncode;
            if (strEncode != null) {
                if (sb2.length() > 1) {
                    sb2.append("&deviceManufacturer=" + mDeviceManufacturer);
                } else {
                    sb2.append("deviceManufacturer=" + mDeviceManufacturer);
                }
            }
        } catch (UnsupportedEncodingException e14) {
            e14.getMessage();
        } catch (Exception e15) {
            e15.getMessage();
        }
        try {
            String strEncode2 = URLEncoder.encode(str3.replace(" ", "_"), "UTF-8");
            mDeviceName = strEncode2;
            if (strEncode2 != null) {
                if (sb2.length() > 1) {
                    sb2.append("&deviceName=" + mDeviceName);
                } else {
                    sb2.append("deviceName=" + mDeviceName);
                }
            }
        } catch (UnsupportedEncodingException e16) {
            e16.getMessage();
        } catch (Exception e17) {
            e17.getMessage();
        }
        if (!str.contains("client") && (client = CJRAppUtility.getClient()) != null) {
            if (sb2.length() > 1) {
                sb2.append("&client=" + client);
            } else {
                sb2.append("client=" + client);
            }
        }
        if (!str.contains("?version") && !str.contains("&version") && mVersion != null) {
            if (sb2.length() > 1) {
                sb2.append("&version=" + mVersion);
            } else {
                sb2.append("version=" + mVersion);
            }
        }
        if (isPlayStoreInstall(context)) {
            if (sb2.length() > 1) {
                sb2.append("&playStore=true");
            } else {
                sb2.append("playStore=true");
            }
        } else if (sb2.length() > 1) {
            sb2.append("&playStore=false");
        } else {
            sb2.append("playStore=false");
        }
        String latitude = CJRAddressProvider.getLatitude(context);
        String longitude = CJRAddressProvider.getLongitude(context);
        if (!TextUtils.isEmpty(latitude) && !TextUtils.isEmpty(longitude)) {
            if (sb2.length() > 1) {
                sb2.append("&lat=" + latitude + "&long" + SFMiYa.EQUAL_TO + longitude);
            } else {
                sb2.append("lat=" + latitude + "&long" + SFMiYa.EQUAL_TO + longitude);
            }
        }
        appendPincode(context, sb2);
        String appLanguage = CJRAppCommonUtility.getAppLanguage(context);
        if (appLanguage != null && appLanguage.trim().length() > 0) {
            if (sb2.length() > 1) {
                sb2.append("&language=" + appLanguage);
            } else {
                sb2.append("language=" + appLanguage);
            }
        }
        String networkType = CJRAppCommonUtility.getNetworkType(context);
        if (networkType != null && networkType.trim().length() > 0) {
            if (sb2.length() > 1) {
                sb2.append("&networkType=" + networkType);
            } else {
                sb2.append("networkType=" + networkType);
            }
        }
        String imeiNumber = CJRAppCommonUtility.getImeiNumber(context);
        if (!TextUtils.isEmpty(imeiNumber)) {
            if (sb2.length() > 1) {
                sb2.append("&imei=" + imeiNumber);
            } else {
                sb2.append("imei=" + imeiNumber);
            }
        }
        String oSReleaseVersion = getOSReleaseVersion();
        if (!TextUtils.isEmpty(getOSReleaseVersion())) {
            if (sb2.length() > 1) {
                sb2.append("&osVersion=" + oSReleaseVersion);
            } else {
                sb2.append("osVersion=" + oSReleaseVersion);
            }
        }
        if (isToAddLocalInRequest()) {
            String locale = CJRAppCommonUtility.getLocale();
            if (!TextUtils.isEmpty(locale)) {
                if (sb2.length() > 1) {
                    sb2.append("&locale=" + locale);
                } else {
                    sb2.append("locale=" + locale);
                }
            }
        }
        return sb2.toString();
    }

    public static void setValuesInConstants(Map<String, String> map) {
        VALUE_CLIENT = map.get(lOwuPvixBgDWa.VrXQldR);
    }
}
