package net.one97.paytm.dynamic.module.mall.communicator.helper;

import android.content.Context;
import android.os.Handler;
import android.provider.Settings;
import android.telephony.TelephonyManager;
import android.text.TextUtils;
import android.util.Base64;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import net.one97.paytm.dynamic.module.mall.JarvisHelper;
import net.one97.paytm.dynamic.module.mall.communicator.util.CJRAppCommonUtility;
import net.one97.paytm.dynamic.module.mall.communicator.util.CJRAppUtility;
import net.one97.paytm.dynamic.module.mall.communicator.util.CJRConstants;
import net.one97.paytm.dynamic.module.mall.communicator.util.CJRServerUtility;
import net.one97.paytm.dynamic.module.mall.communicator.util.MallSecuredPrefUtil;
import net.one97.paytm.phoenix.viewmodel.pHS.gVZkz;
import p497q7.SFMiYa;
import p524r4.HicDZW;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
public class MallSendGTMTag {
    private static final String CUSTOMER_ID_STRING = "Customer_Id";
    private static final String CUSTOM_EVENT = "customEvent";
    private static final String ECOMMERCE = "ecommerce";
    private static final String EVENT = "event";
    private static final String EVENT_CUSTOM_EVENTS_SCREEN_NAME = "screen_name";
    private static final String OPEN_SCREEN = "openScreen";
    private static final String PRODUCT_CLICK_STRING = "productClick";
    private static final String SCREEN_NAME = "screenName";
    private static String TAG_LOG = "MallSendGTMTag";
    private static Handler backgroundHandler;

    public static void addDeviceInfoMap(Map<String, Object> map, Context context) {
        net.one97.paytm.gtm.LNd998w.fIz14cTt(map, context);
    }

    public static /* synthetic */ void eszJ2B0a(String str, String str2, String str3, String str4, Context context, String str5, String str6) {
        try {
            HashMap map = new HashMap();
            map.put("event_category", getProperString(str));
            map.put("event_action", getProperString(str2));
            map.put("event_label", getProperString(str3));
            map.put("event_value", getProperInt(str4));
            String customerId = getCustomerId(context);
            if (!TextUtils.isEmpty(customerId)) {
                map.put("user_id", customerId);
            }
            if (!TextUtils.isEmpty(str5)) {
                map.put("screenName", str5);
            }
            if (!TextUtils.isEmpty(str6)) {
                map.put("VERTICAL_NAME".toLowerCase(), str6);
            }
            pushCustomEventWithMap("custom_event", map);
        } catch (Exception e10) {
            e10.getMessage();
        }
    }

    private static void flushDataLayer() {
        HashMap map = new HashMap();
        map.put("screenName", "");
        map.put("VERTICAL_NAME", "");
        map.put("Device_Brand", "");
        map.put("Device_Name", "");
        map.put("Advertising_ID", "");
        map.put("IMEI", "");
        map.put("Custom_Device_ID", "");
        map.put("Customer_Id", "");
        map.put("Contact_Number", "");
        map.put(SFMiYa.USER_EMAIL, "");
        map.put("Channel_ID", "");
        map.put(ECOMMERCE, "");
        pushCustomEventMap(map);
    }

    private static Map<String, Object> getClonedMap(Map<String, Object> map) {
        try {
            Gson gson = new Gson();
            return (Map) gson.fromJson(gson.toJson(map), new TypeToken<Map<String, Object>>() { // from class: net.one97.paytm.dynamic.module.mall.communicator.helper.MallSendGTMTag.1
            }.getType());
        } catch (Exception e10) {
            e10.getMessage();
            return null;
        }
    }

    public static String getCustomerId(Context context) {
        return !TextUtils.isEmpty(CJRServerUtility.getSSOToken(context)) ? CJRAppUtility.getUserId() : "";
    }

    private static String getProperInt(String str) {
        return TextUtils.isEmpty(str) ? "0" : str;
    }

    private static String getProperString(String str) {
        return TextUtils.isEmpty(str) ? "" : str;
    }

    private static String getUniqueAndroidDeviceId(Context context) {
        try {
            try {
                return Settings.System.getString(context.getContentResolver(), "android_id");
            } catch (Exception unused) {
                return null;
            }
        } catch (Exception unused2) {
            return Settings.System.getString(context.getContentResolver(), "android_id");
        }
    }

    private static String getUniqueDeviceId(Context context) {
        if (context != null) {
            return CJRAppCommonUtility.getUniqueDeviceId(context, (TelephonyManager) context.getSystemService(HicDZW.KEY_PHONE));
        }
        return null;
    }

    public static /* synthetic */ void ivfTYNl(String str, String str2) {
        try {
            HashMap map = new HashMap();
            map.put("event", str);
            map.put("screenName", str2);
            net.one97.paytm.gtm.LNd998w.g6RGH0(map, "screen_name", false, true, true);
        } catch (Exception e10) {
            e10.getMessage();
        }
    }

    public static /* synthetic */ void osx7Pl0E(String str, String str2) {
        try {
            HashMap map = new HashMap();
            map.put("event", str);
            map.put("screenName", str2);
            net.one97.paytm.gtm.LNd998w.g6RGH0(map, "screen_name", false, true, true);
        } catch (Exception e10) {
            e10.getMessage();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void pushCustomEventMap(Map<String, Object> map) {
        try {
            HashMap map2 = new HashMap();
            if (map != null) {
                Iterator<Map.Entry<String, Object>> it2 = map.entrySet().iterator();
                while (it2.hasNext()) {
                    map2.put(it2.next().getKey(), "");
                }
            }
        } catch (Exception e10) {
            e10.getMessage();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void pushCustomEventWithMap(String str, Map<String, Object> map) {
        try {
            JarvisHelper.getApplicationContext();
            HashMap map2 = new HashMap();
            map2.put(str, "");
            if (map != null) {
                Iterator<Map.Entry<String, Object>> it2 = map.entrySet().iterator();
                while (it2.hasNext()) {
                    map2.put(it2.next().getKey(), "");
                }
            }
            net.one97.paytm.gtm.LNd998w.g6RGH0(map2, "customEvent", true, true, true);
        } catch (Exception e10) {
            e10.getMessage();
        }
    }

    public static void sendCustomEventMap(Map<String, Object> map) {
        final Map<String, Object> clonedMap;
        if (backgroundHandler != null && map != null && (clonedMap = getClonedMap(map)) != null) {
            backgroundHandler.post(new Runnable() { // from class: net.one97.paytm.dynamic.module.mall.communicator.helper.XbU7b
                @Override // java.lang.Runnable
                public final void run() {
                    MallSendGTMTag.pushCustomEventMap(clonedMap);
                }
            });
        }
        net.one97.paytm.gtm.LNd998w.g6RGH0(map, "customEvent", true, true, true);
    }

    public static void sendCustomEventScreenWithMap(final String str, final String str2, String str3, String str4, Context context) {
        Handler handler = backgroundHandler;
        if (handler != null) {
            handler.post(new Runnable() { // from class: net.one97.paytm.dynamic.module.mall.communicator.helper.N1vNRFSd
                @Override // java.lang.Runnable
                public final void run() {
                    MallSendGTMTag.ivfTYNl(str, str2);
                }
            });
        }
    }

    public static void sendCustomEventWithMap(final String str, Map<String, Object> map) {
        final Map<String, Object> clonedMap;
        if (backgroundHandler != null && map != null && (clonedMap = getClonedMap(map)) != null) {
            backgroundHandler.post(new Runnable() { // from class: net.one97.paytm.dynamic.module.mall.communicator.helper.AAnYcst
                @Override // java.lang.Runnable
                public final void run() {
                    MallSendGTMTag.pushCustomEventWithMap(str, clonedMap);
                }
            });
        }
        net.one97.paytm.gtm.LNd998w.g6RGH0(map, "customEvent", true, true, true);
    }

    public static void sendCustomEventsWithScreenName(final String str, final String str2, Context context) {
        Handler handler = backgroundHandler;
        if (handler != null) {
            handler.post(new Runnable() { // from class: net.one97.paytm.dynamic.module.mall.communicator.helper.LNd998w
                @Override // java.lang.Runnable
                public final void run() {
                    MallSendGTMTag.osx7Pl0E(str, str2);
                }
            });
        }
    }

    public static void sendCustomGTMEvents(final Context context, final String str, final String str2, final String str3, final String str4, final String str5, final String str6) {
        Handler handler = backgroundHandler;
        if (handler != null) {
            handler.post(new Runnable() { // from class: net.one97.paytm.dynamic.module.mall.communicator.helper.RFQ3AA8
                @Override // java.lang.Runnable
                public final void run() {
                    MallSendGTMTag.eszJ2B0a(str, str2, str3, str4, context, str5, str6);
                }
            });
        }
    }

    public static void sendOpenScreenWithDeviceInfo(final String str, final String str2, final Context context) {
        Handler handler = backgroundHandler;
        if (handler != null) {
            handler.post(new Runnable() { // from class: net.one97.paytm.dynamic.module.mall.communicator.helper.W7Cnq5
                @Override // java.lang.Runnable
                public final void run() {
                    MallSendGTMTag.zDWsfFRp(context, str, str2);
                }
            });
        }
    }

    public static void sendPluginCustomPulse(String str, String str2) {
        try {
            HashMap map = new HashMap();
            map.put("event_action", "mall_h5_bridge_called");
            map.put("event_category", str);
            map.put("event_label", str2);
            map.put("event", "custom_event");
            map.put("screenName", "marketplace");
            map.put("vertical_name", "marketplace");
            net.one97.paytm.gtm.LNd998w.xtDvlagA("custom_event", map, JarvisHelper.getApplicationContext(), 5, false);
        } catch (Exception e10) {
            e10.getMessage();
        }
    }

    public static /* synthetic */ void zDWsfFRp(Context context, String str, String str2) {
        if (context == null) {
            return;
        }
        try {
            HashMap map = new HashMap();
            map.put("event", "openScreen");
            map.put("screenName", str);
            map.put("VERTICAL_NAME", str2);
            map.put("Device_Brand", CJRAppCommonUtility.getDeviceName());
            map.put("Device_Name", CJRAppCommonUtility.getDeviceModelName());
            getAdvertisingID(context, map);
            String uniqueDeviceId = getUniqueDeviceId(context);
            if (uniqueDeviceId != null) {
                map.put("IMEI", Base64.encodeToString(uniqueDeviceId.getBytes(), 0));
            }
            String uniqueAndroidDeviceId = getUniqueAndroidDeviceId(context);
            if (uniqueAndroidDeviceId != null) {
                map.put("Custom_Device_ID", Base64.encodeToString(uniqueAndroidDeviceId.getBytes(), 0));
            }
            if (!TextUtils.isEmpty(CJRServerUtility.getSSOToken(context))) {
                if (!TextUtils.isEmpty(CJRAppCommonUtility.getUserId(context))) {
                    map.put("Customer_Id", CJRAppCommonUtility.getUserId(context));
                }
                String mobile = CJRAppCommonUtility.getMobile(context);
                if (!TextUtils.isEmpty(mobile)) {
                    map.put("Contact_Number", Base64.encodeToString(mobile.getBytes(), 0));
                }
                String email = CJRAppCommonUtility.getEmail(context);
                if (!TextUtils.isEmpty(email)) {
                    map.put(SFMiYa.USER_EMAIL, Base64.encodeToString(email.getBytes(), 0));
                }
            }
            pushCustomEventMap(map);
            net.one97.paytm.gtm.LNd998w.g6RGH0(map, CJRConstants.EVENT_OPEN_SCREEN_WITH_DEVICE, false, true, true);
            flushDataLayer();
        } catch (Exception e10) {
            e10.getMessage();
        }
    }

    private static void getAdvertisingID(Context context, Map<String, Object> map) {
        String strBsO5Vo = MallSecuredPrefUtil.getPref(context.getApplicationContext()).bsO5Vo(SFMiYa.KEY_ADVERTISING_ID, "", false);
        if (!TextUtils.isEmpty(strBsO5Vo)) {
            map.put(gVZkz.GDGuQXVtuIeoW, strBsO5Vo);
        }
    }

    public static void sendCustomEventWithMap(final String str, final Map<String, Object> map, Context context) {
        Handler handler = backgroundHandler;
        if (handler != null) {
            handler.post(new Runnable() { // from class: net.one97.paytm.dynamic.module.mall.communicator.helper.MallSendGTMTag.2
                @Override // java.lang.Runnable
                public void run() {
                    try {
                        HashMap map2 = new HashMap();
                        map2.put(str, "");
                        Map map3 = map;
                        if (map3 != null) {
                            Iterator it2 = map3.entrySet().iterator();
                            while (it2.hasNext()) {
                                map2.put((String) ((Map.Entry) it2.next()).getKey(), "");
                            }
                        }
                    } catch (Exception e10) {
                        String unused = MallSendGTMTag.TAG_LOG;
                        e10.getMessage();
                    }
                }
            });
        }
    }
}
