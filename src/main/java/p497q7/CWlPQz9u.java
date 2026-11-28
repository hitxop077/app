package p497q7;

import android.app.ActivityManager;
import android.app.usage.StorageStats;
import android.app.usage.StorageStatsManager;
import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.net.ConnectivityManager;
import android.net.Network;
import android.os.Build;
import android.os.Process;
import android.telephony.SubscriptionManager;
import android.telephony.TelephonyManager;
import fc6oya3h.RFQ3AA8;
import java.text.SimpleDateFormat;
import java.time.Instant;
import java.time.ZoneId;
import java.time.ZonedDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Locale;
import java.util.TimeZone;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import p524r4.HicDZW;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public final class CWlPQz9u {
    public static boolean aXYSYCVY;
    public static Context ivfTYNl;
    public static final CWlPQz9u eszJ2B0a = new CWlPQz9u();
    public static String eLbhX59K = "";
    public static String zDWsfFRp = "";
    public static final ConnectivityManager.NetworkCallback osx7Pl0E = new MY3jR();
    public static final int dUI84 = 8;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR extends ConnectivityManager.NetworkCallback {
        @Override // android.net.ConnectivityManager.NetworkCallback
        public void onAvailable(Network network) {
            Intrinsics.checkNotNullParameter(network, "network");
            CWlPQz9u cWlPQz9u = CWlPQz9u.eszJ2B0a;
            Context context = null;
            if (cWlPQz9u.dUI84().length() == 0) {
                Context context2 = CWlPQz9u.ivfTYNl;
                if (context2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("context");
                } else {
                    context = context2;
                }
                cWlPQz9u.yxejkub(cWlPQz9u.zDWsfFRp(context));
                return;
            }
            String strDUI84 = cWlPQz9u.dUI84();
            Context context3 = CWlPQz9u.ivfTYNl;
            if (context3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("context");
            } else {
                context = context3;
            }
            cWlPQz9u.yxejkub(strDUI84 + "|" + cWlPQz9u.zDWsfFRp(context));
        }

        @Override // android.net.ConnectivityManager.NetworkCallback
        public void onLost(Network network) {
            Intrinsics.checkNotNullParameter(network, "network");
        }
    }

    public final String dUI84() {
        return zDWsfFRp;
    }

    public final int eLbhX59K(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        Object systemService = context.getSystemService("telephony_subscription_service");
        Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.telephony.SubscriptionManager");
        SubscriptionManager subscriptionManager = (SubscriptionManager) systemService;
        if (RFQ3AA8.eszJ2B0a(context, "android.permission.READ_PHONE_STATE") == 0) {
            return subscriptionManager.getActiveSubscriptionInfoCount();
        }
        return -1;
    }

    public final float ivfTYNl(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        Object systemService = context.getSystemService("activity");
        Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.app.ActivityManager");
        ActivityManager.MemoryInfo memoryInfo = new ActivityManager.MemoryInfo();
        ((ActivityManager) systemService).getMemoryInfo(memoryInfo);
        return memoryInfo.availMem / 1000000;
    }

    public final List oZ7qYn(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        String packageName = context.getPackageName();
        if (Build.VERSION.SDK_INT >= 26) {
            Object systemService = context.getSystemService("storagestats");
            Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.app.usage.StorageStatsManager");
            StorageStatsManager storageStatsManagerEszJ2B0a = AfGFIA.eszJ2B0a(systemService);
            try {
                ApplicationInfo applicationInfo = context.getPackageManager().getApplicationInfo(packageName, 0);
                Intrinsics.checkNotNullExpressionValue(applicationInfo, "getApplicationInfo(...)");
                StorageStats storageStatsQueryStatsForUid = storageStatsManagerEszJ2B0a.queryStatsForUid(applicationInfo.storageUuid, applicationInfo.uid);
                Intrinsics.checkNotNullExpressionValue(storageStatsQueryStatsForUid, "queryStatsForUid(...)");
                double d10 = 1000000;
                return CollectionsKt.listOf((Object[]) new Double[]{Double.valueOf(storageStatsQueryStatsForUid.getAppBytes() / d10), Double.valueOf((storageStatsQueryStatsForUid.getDataBytes() - storageStatsQueryStatsForUid.getCacheBytes()) / d10), Double.valueOf(storageStatsQueryStatsForUid.getCacheBytes() / d10)});
            } catch (Exception e10) {
                e10.getMessage();
            }
        }
        return new ArrayList();
    }

    public final String osx7Pl0E() {
        String str;
        if (aXYSYCVY) {
            return eLbhX59K;
        }
        try {
            SimpleDateFormat simpleDateFormat = new SimpleDateFormat("EEE, dd MMM yyyy HH:mm:ss z", Locale.US);
            simpleDateFormat.setTimeZone(TimeZone.getTimeZone("GMT"));
            if (Build.VERSION.SDK_INT >= 26) {
                DateTimeFormatter dateTimeFormatterOfPattern = DateTimeFormatter.ofPattern("EEE, dd MMM yyyy HH:mm:ss z");
                Instant instantOfEpochMilli = Instant.ofEpochMilli(Build.TIME);
                ZoneId zoneIdOf = ZoneId.of(TimeZone.getTimeZone("GMT").getID());
                Intrinsics.checkNotNullExpressionValue(zoneIdOf, "of(...)");
                str = dateTimeFormatterOfPattern.format(EY5bX.eszJ2B0a(ZonedDateTime.ofInstant(instantOfEpochMilli, zoneIdOf)));
            } else {
                str = simpleDateFormat.format(new Date(Build.TIME));
            }
            eLbhX59K = str;
        } catch (Throwable unused) {
            eLbhX59K = "";
        }
        aXYSYCVY = true;
        return eLbhX59K;
    }

    public final int q1ORKN() {
        return Thread.activeCount();
    }

    public final float qLLw0g(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        Object systemService = context.getSystemService("activity");
        Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.app.ActivityManager");
        ActivityManager.MemoryInfo memoryInfo = new ActivityManager.MemoryInfo();
        ((ActivityManager) systemService).getMemoryInfo(memoryInfo);
        return (memoryInfo.availMem / memoryInfo.totalMem) * 100;
    }

    public final String rjljd6i(int i10) {
        if (i10 == 100) {
            return "STATE_FOREGROUND";
        }
        if (i10 == 125) {
            return "STATE_FOREGROUND_SERVICE";
        }
        if (i10 == 200) {
            return "STATE_VISIBLE";
        }
        if (i10 == 300) {
            return "STATE_SERVICE";
        }
        if (i10 != 325) {
            return i10 != 400 ? "STATE_GONE" : "STATE_CACHED";
        }
        return "STATE_TOP_SLEEPING";
    }

    public final int uTIfLNK0(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        Object systemService = context.getSystemService(HicDZW.KEY_PHONE);
        Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.telephony.TelephonyManager");
        TelephonyManager telephonyManager = (TelephonyManager) systemService;
        return Build.VERSION.SDK_INT >= 30 ? telephonyManager.getSupportedModemCount() : telephonyManager.getPhoneCount();
    }

    public final boolean uYRSwDm(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return LNd998w.qCP0O(context);
    }

    public final void yxejkub(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        zDWsfFRp = str;
    }

    public final String zDWsfFRp(Context context) {
        return RFQ3AA8.eszJ2B0a(context, "android.permission.ACCESS_NETWORK_STATE") == 0 ? FsJiNjAN.eszJ2B0a.eLbhX59K(context) : "UNKNOWN";
    }

    public final String zPJpxWz(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        int iMyPid = Process.myPid();
        Object systemService = context.getSystemService("activity");
        Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.app.ActivityManager");
        List<ActivityManager.RunningAppProcessInfo> runningAppProcesses = ((ActivityManager) systemService).getRunningAppProcesses();
        Intrinsics.checkNotNullExpressionValue(runningAppProcesses, "getRunningAppProcesses(...)");
        for (ActivityManager.RunningAppProcessInfo runningAppProcessInfo : runningAppProcesses) {
            if (runningAppProcessInfo.pid == iMyPid) {
                return eszJ2B0a.rjljd6i(runningAppProcessInfo.importance);
            }
        }
        return rjljd6i(1000);
    }
}
