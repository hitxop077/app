package p497q7;

import android.app.ActivityManager;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.provider.Settings;
import android.telephony.SubscriptionInfo;
import android.telephony.SubscriptionManager;
import android.telephony.TelephonyManager;
import com.paytm.utility.permission.VVpVRy;
import java.util.List;
import java.util.UUID;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt;
import kotlin.text.StringsKt;
import p524r4.HicDZW;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public final class XR9Xco {
    public static final XR9Xco eszJ2B0a = new XR9Xco();
    public static final String aXYSYCVY = "imei";
    public static final String eLbhX59K = "auth_keyUniqueIdType";
    public static final String zDWsfFRp = "android_id";
    public static final String ivfTYNl = "uu_id";

    public final String aXYSYCVY(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        try {
            return Settings.Secure.getString(context.getContentResolver(), "android_id");
        } catch (Exception unused) {
            return null;
        }
    }

    public final String dUI84(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        List listEszJ2B0a = eszJ2B0a(context);
        StringBuilder sb2 = new StringBuilder("");
        if (listEszJ2B0a == null) {
            String string = sb2.toString();
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            return string;
        }
        List list = listEszJ2B0a;
        if (!list.isEmpty()) {
            int size = list.size();
            for (int i10 = 0; i10 < size; i10++) {
                sb2.append(((SubscriptionInfo) listEszJ2B0a.get(i10)).getSubscriptionId());
                if (i10 < listEszJ2B0a.size() - 1) {
                    sb2.append("|");
                }
            }
        }
        String string2 = sb2.toString();
        Intrinsics.checkNotNullExpressionValue(string2, "toString(...)");
        return string2;
    }

    public final int eLbhX59K(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intent intentRegisterReceiver = context.registerReceiver(null, new IntentFilter("android.intent.action.BATTERY_CHANGED"));
        return MathKt.roundToInt(((intentRegisterReceiver != null ? intentRegisterReceiver.getIntExtra("level", -1) : -1) / (intentRegisterReceiver != null ? intentRegisterReceiver.getIntExtra("scale", -1) : -1)) * 100.0f);
    }

    public final List eszJ2B0a(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        if (!q1ORKN()) {
            return null;
        }
        Object systemService = context.getSystemService("telephony_subscription_service");
        Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.telephony.SubscriptionManager");
        SubscriptionManager subscriptionManager = (SubscriptionManager) systemService;
        if (VVpVRy.eLbhX59K(context, "android.permission.READ_PHONE_STATE")) {
            return subscriptionManager.getActiveSubscriptionInfoList();
        }
        return null;
    }

    public final String ivfTYNl(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return LNd998w.wtGiK9b(context, aXYSYCVY, "");
    }

    public final String oZ7qYn(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        String strIvfTYNl = ivfTYNl(context);
        if (!IJQvNt.aXYSYCVY(strIvfTYNl)) {
            Intrinsics.checkNotNull(strIvfTYNl);
            return strIvfTYNl;
        }
        uTIfLNK0(context);
        String strIvfTYNl2 = ivfTYNl(context);
        Intrinsics.checkNotNull(strIvfTYNl2);
        return strIvfTYNl2;
    }

    public final String osx7Pl0E(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        String strZDWsfFRp = zDWsfFRp(context);
        return StringsKt.isBlank(strZDWsfFRp) ? eszJ2B0a.dUI84(context) : strZDWsfFRp;
    }

    public final boolean q1ORKN() {
        return true;
    }

    public final boolean qLLw0g(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intent intentRegisterReceiver = context.registerReceiver(null, new IntentFilter("android.intent.action.BATTERY_CHANGED"));
        return (intentRegisterReceiver != null ? intentRegisterReceiver.getIntExtra("status", -1) : -1) == 2;
    }

    public final String rjljd6i() {
        String string = UUID.randomUUID().toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }

    public final void uTIfLNK0(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        String strAXYSYCVY = aXYSYCVY(context);
        if (strAXYSYCVY != null) {
            eszJ2B0a.uYRSwDm(context, strAXYSYCVY, zDWsfFRp);
        } else {
            uYRSwDm(context, rjljd6i(), ivfTYNl);
        }
    }

    public final void uYRSwDm(Context context, String str, String str2) {
        LNd998w.ax4dV(context, aXYSYCVY, str);
        LNd998w.ax4dV(context, eLbhX59K, str2);
    }

    public final String zDWsfFRp(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        List listEszJ2B0a = eszJ2B0a(context);
        StringBuilder sb2 = new StringBuilder("");
        if (listEszJ2B0a == null) {
            String string = sb2.toString();
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            return string;
        }
        if (q1ORKN()) {
            int size = listEszJ2B0a.size();
            for (int i10 = 0; i10 < size; i10++) {
                String iccId = ((SubscriptionInfo) listEszJ2B0a.get(i10)).getIccId();
                if (iccId != null && iccId.length() != 0) {
                    sb2.append(iccId);
                    if (i10 < listEszJ2B0a.size() - 1) {
                        sb2.append("|");
                    }
                }
            }
        } else {
            Object systemService = context.getSystemService(HicDZW.KEY_PHONE);
            Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.telephony.TelephonyManager");
            TelephonyManager telephonyManager = (TelephonyManager) systemService;
            sb2.append(telephonyManager.getSimSerialNumber() != null ? telephonyManager.getSimSerialNumber() : "");
        }
        String string2 = sb2.toString();
        Intrinsics.checkNotNullExpressionValue(string2, "toString(...)");
        return string2;
    }

    public final boolean zPJpxWz() {
        ActivityManager.RunningAppProcessInfo runningAppProcessInfo = new ActivityManager.RunningAppProcessInfo();
        ActivityManager.getMyMemoryState(runningAppProcessInfo);
        int i10 = runningAppProcessInfo.importance;
        return i10 == 100 || i10 == 200;
    }
}
