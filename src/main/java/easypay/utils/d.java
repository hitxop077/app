package easypay.utils;

import android.app.Activity;
import android.content.Context;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.os.Build;
import android.text.TextUtils;
import android.util.DisplayMetrics;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import com.paytm.utility.permission.JQAVH;
import com.paytm.utility.permission.VVpVRy;
import easypay.manager.AssistMerchantDetails;
import easypay.manager.Constants;
import java.lang.reflect.Type;
import java.net.InetAddress;
import java.net.NetworkInterface;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Locale;
import java.util.Map;
import java.util.TimeZone;
import net.one97.paytm.nativesdk.Constants.SDKConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public abstract class d {
    public static final byte[] eszJ2B0a = {64, 64, 64, 64, 38, 38, 38, 38, 35, 35, 35, 35, 36, 36, 36, 36};

    /* JADX INFO: compiled from: Obfuscated */
    public class b extends TypeToken<HashMap<String, ArrayList<String>>> {
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class c extends TypeToken<HashMap<String, ArrayList<String>>> {
    }

    /* JADX INFO: renamed from: easypay.utils.d$d, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Obfuscated */
    public class RunnableC1347d implements Runnable {
        public final /* synthetic */ String gmzPK;
        public final /* synthetic */ Context njNibPNp;
        public final /* synthetic */ String vo5p9AUA;

        /* JADX INFO: renamed from: easypay.utils.d$d$a */
        /* JADX INFO: compiled from: Obfuscated */
        public class a extends TypeToken<HashMap<String, ArrayList<String>>> {
            public a() {
            }
        }

        public RunnableC1347d(Context context, String str, String str2) {
            this.njNibPNp = context;
            this.vo5p9AUA = str;
            this.gmzPK = str2;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                RFQ3AA8 rfq3aa8 = new RFQ3AA8(this.njNibPNp, "PaytmAsist");
                RFQ3AA8.MY3jR mY3jREdit = rfq3aa8.edit();
                String string = rfq3aa8.getString(Constants.USER_ID_NET_BANK_KEY, "");
                Type type = new a().getType();
                Gson gson = new Gson();
                HashMap map = (HashMap) gson.fromJson(string, type);
                if (map != null) {
                    ArrayList arrayList = (ArrayList) map.get(this.vo5p9AUA);
                    if (arrayList != null) {
                        if (arrayList.contains(this.gmzPK)) {
                            arrayList.remove(this.gmzPK);
                        } else if (arrayList.size() == 3) {
                            arrayList.remove(0);
                        }
                        arrayList.add(this.gmzPK);
                    } else {
                        arrayList = new ArrayList();
                        arrayList.add(this.gmzPK);
                    }
                    map.put(this.vo5p9AUA, arrayList);
                } else {
                    map = new HashMap();
                    ArrayList arrayList2 = new ArrayList();
                    arrayList2.add(this.gmzPK);
                    map.put(this.vo5p9AUA, arrayList2);
                }
                mY3jREdit.putString(Constants.USER_ID_NET_BANK_KEY, gson.toJson(map));
                mY3jREdit.apply();
            } catch (Exception e10) {
                AssistLogs.printError("EXCEPTION", "EasyPayUtils", e10);
            }
        }
    }

    public static String aXYSYCVY(boolean z10) {
        try {
            Iterator it2 = Collections.list(NetworkInterface.getNetworkInterfaces()).iterator();
            while (it2.hasNext()) {
                for (InetAddress inetAddress : Collections.list(((NetworkInterface) it2.next()).getInetAddresses())) {
                    if (!inetAddress.isLoopbackAddress()) {
                        String hostAddress = inetAddress.getHostAddress();
                        if (hostAddress.indexOf(58) >= 0) {
                            int iIndexOf = hostAddress.indexOf(37);
                            return iIndexOf < 0 ? hostAddress.toUpperCase() : hostAddress.substring(0, iIndexOf).toUpperCase();
                        }
                        if (z10) {
                            return hostAddress;
                        }
                    }
                }
            }
            return "";
        } catch (Exception e10) {
            AssistLogs.printError("getIPAddress failed", "EasyPayUtils", e10);
            return "";
        }
    }

    public static int dUI84(Context context, String str, String str2) {
        if (TextUtils.isEmpty(str)) {
            return 0;
        }
        AssistLogs.printLog("Saved ID called", context);
        new Thread(new RunnableC1347d(context, str2, str)).start();
        return 0;
    }

    public static Map eLbhX59K(Context context) {
        AssistLogs.printLog("inside fetch USerID before run", context);
        String string = new RFQ3AA8(context, "PaytmAsist").getString(Constants.USER_ID_NET_BANK_KEY, "");
        AssistLogs.printLog("inside fetch USerID" + string, context);
        try {
            return (HashMap) new Gson().fromJson(string, new c().getType());
        } catch (Exception e10) {
            AssistLogs.printError("EXCEPTION", "EasyPayUtils", e10);
            return null;
        }
    }

    public static int eszJ2B0a(Context context, String str, String str2) {
        ArrayList arrayList;
        try {
            AssistLogs.printLog("Delete ID called", context);
            RFQ3AA8 rfq3aa8 = new RFQ3AA8(context, "PaytmAsist");
            RFQ3AA8.MY3jR mY3jREdit = rfq3aa8.edit();
            HashMap map = (HashMap) new Gson().fromJson(rfq3aa8.getString(Constants.USER_ID_NET_BANK_KEY, ""), new b().getType());
            new Gson().toJson(map);
            if (map == null || (arrayList = (ArrayList) map.get(str)) == null || !arrayList.contains(str2)) {
                return 1;
            }
            if (arrayList.size() == 1) {
                map.remove(str);
            } else {
                arrayList.remove(str2);
                map.put(str, arrayList);
            }
            mY3jREdit.putString(Constants.USER_ID_NET_BANK_KEY, new Gson().toJson(map));
            mY3jREdit.apply();
            return 0;
        } catch (Exception e10) {
            AssistLogs.printError("EXCEPTION", "EasyPayUtils", e10);
            return 1;
        }
    }

    public static void ivfTYNl(Activity activity) {
        if (activity != null) {
            try {
                VVpVRy.osx7Pl0E(activity, "android.permission.READ_SMS", VVpVRy.MY3jR.SMS, Constants.KEY_VERTICAL_NAME, Constants.KEY_SCREEN_NAME, "otp", new MY3jR());
            } catch (Exception e10) {
                AssistLogs.printError(e10.getMessage(), "EasyPayUtils", e10);
            }
        }
    }

    public static DisplayMetrics oZ7qYn(Context context) {
        DisplayMetrics displayMetrics = new DisplayMetrics();
        ((Activity) context).getWindowManager().getDefaultDisplay().getMetrics(displayMetrics);
        return displayMetrics;
    }

    public static boolean osx7Pl0E() {
        if (AssistMerchantDetails.getInstance().getContext() != null) {
            return VVpVRy.eLbhX59K(AssistMerchantDetails.getInstance().getContext(), "android.permission.RECEIVE_SMS");
        }
        return false;
    }

    public static String q1ORKN() {
        return Build.MANUFACTURER + "|" + Build.MODEL + "|" + Build.DEVICE + "|" + Build.BRAND;
    }

    public static String qLLw0g(Context context) {
        try {
            ConnectivityManager connectivityManager = (ConnectivityManager) context.getSystemService("connectivity");
            NetworkInfo activeNetworkInfo = connectivityManager != null ? connectivityManager.getActiveNetworkInfo() : null;
            if (activeNetworkInfo != null && activeNetworkInfo.isConnected()) {
                if (activeNetworkInfo.getType() == 1) {
                    return "WIFI";
                }
                if (activeNetworkInfo.getType() == 0) {
                    switch (activeNetworkInfo.getSubtype()) {
                        case 1:
                        case 2:
                        case 4:
                        case 7:
                        case 11:
                            return "2G";
                        case 3:
                        case 5:
                        case 6:
                        case 8:
                        case 9:
                        case 10:
                        case 12:
                        case 14:
                        case 15:
                            return "3G";
                        case 13:
                            return "4G";
                        default:
                            return SDKConstants.UI_LOGGER_TRANACTION_STATUS_UNKNOWN;
                    }
                }
            }
            return null;
        } catch (Exception e10) {
            AssistLogs.printError("EXCEPTION", "EasyPayUtils", e10);
            return null;
        }
    }

    public static String rjljd6i() {
        return new SimpleDateFormat("yyyy-MM-DD'T'hh:mm:ssZ", Locale.getDefault()).format(Calendar.getInstance(TimeZone.getTimeZone("GMT"), Locale.getDefault()).getTime());
    }

    public static boolean uTIfLNK0(Context context) {
        if (context != null) {
            return VVpVRy.eLbhX59K(context, "android.permission.READ_SMS");
        }
        return false;
    }

    public static Map zDWsfFRp(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, String str11) {
        HashMap map = new HashMap();
        if (!TextUtils.isEmpty(str)) {
            map.put("event_category", str);
        }
        if (!TextUtils.isEmpty(str2)) {
            map.put("event_action", str2);
        }
        if (!TextUtils.isEmpty(str3)) {
            map.put("event_label", str3);
        }
        if (!TextUtils.isEmpty(str4)) {
            map.put("event_label2", str4);
        }
        if (!TextUtils.isEmpty(str5)) {
            map.put("event_label3", str5);
        }
        if (!TextUtils.isEmpty(str6)) {
            map.put("event_label4", str6);
        }
        if (!TextUtils.isEmpty(str7)) {
            map.put("event_label5", str7);
        }
        if (!TextUtils.isEmpty(str8)) {
            map.put("event_label6", str8);
        }
        if (!TextUtils.isEmpty(str8)) {
            map.put("event_label7", str9);
        }
        if (!TextUtils.isEmpty(str8)) {
            map.put("event_label8", str10);
        }
        if (!TextUtils.isEmpty(str8)) {
            map.put("event_label9", str11);
        }
        return map;
    }

    public static String zPJpxWz() {
        return String.valueOf(System.currentTimeMillis());
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class MY3jR extends JQAVH {
        @Override // com.paytm.utility.permission.JQAVH
        public void onGranted(Context context, ArrayList arrayList) {
        }
    }
}
