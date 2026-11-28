package fc6oya3h;

import android.content.BroadcastReceiver;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.res.ColorStateList;
import android.content.res.Configuration;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Process;
import android.text.TextUtils;
import java.io.File;
import java.util.concurrent.Executor;
import p4g65ppv.JQAVH;
import ypmo8tp.Jg4Z0Io9;
import ypmo8tp.U080F;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public abstract class RFQ3AA8 {
    public static final Object eszJ2B0a = new Object();

    /* JADX INFO: compiled from: Obfuscated */
    public static class AAnYcst {
        public static Object aXYSYCVY(Context context, Class cls) {
            return context.getSystemService(cls);
        }

        public static int eszJ2B0a(Context context, int i10) {
            return context.getColor(i10);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes7.dex */
    public static class LNd998w {
        public static ComponentName aXYSYCVY(Context context, Intent intent) {
            return context.startForegroundService(intent);
        }

        public static Intent eszJ2B0a(Context context, BroadcastReceiver broadcastReceiver, IntentFilter intentFilter, String str, Handler handler, int i10) {
            return ((i10 & 4) == 0 || str != null) ? context.registerReceiver(broadcastReceiver, intentFilter, str, handler, i10 & 1) : context.registerReceiver(broadcastReceiver, intentFilter, RFQ3AA8.uTIfLNK0(context), handler);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static class MY3jR {
        public static File aXYSYCVY(Context context) {
            return context.getNoBackupFilesDir();
        }

        public static Drawable eszJ2B0a(Context context, int i10) {
            return context.getDrawable(i10);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static class N1vNRFSd {
        public static Executor eszJ2B0a(Context context) {
            return context.getMainExecutor();
        }
    }

    /* JADX INFO: renamed from: fc6oya3h.RFQ3AA8$RFQ3AA8, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Obfuscated */
    public static class C1367RFQ3AA8 {
        public static Context eszJ2B0a(Context context) {
            return context.createDeviceProtectedStorageContext();
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static class XbU7b {
        public static Intent eszJ2B0a(Context context, BroadcastReceiver broadcastReceiver, IntentFilter intentFilter, String str, Handler handler, int i10) {
            return context.registerReceiver(broadcastReceiver, intentFilter, str, handler, i10);
        }
    }

    public static Context aXYSYCVY(Context context) {
        return C1367RFQ3AA8.eszJ2B0a(context);
    }

    public static File[] dUI84(Context context) {
        return context.getExternalCacheDirs();
    }

    public static int eLbhX59K(Context context, int i10) {
        return AAnYcst.eszJ2B0a(context, i10);
    }

    public static int eszJ2B0a(Context context, String str) {
        wodoxfe.LNd998w.zDWsfFRp(str, "permission must be non-null");
        if (Build.VERSION.SDK_INT >= 33 || !TextUtils.equals("android.permission.POST_NOTIFICATIONS", str)) {
            return context.checkPermission(str, Process.myPid(), Process.myUid());
        }
        return Jg4Z0Io9.osx7Pl0E(context).eszJ2B0a() ? 0 : -1;
    }

    public static Context ivfTYNl(Context context) {
        JQAVH jqavhEszJ2B0a = U080F.eszJ2B0a(context);
        if (Build.VERSION.SDK_INT > 32 || jqavhEszJ2B0a.ivfTYNl()) {
            return context;
        }
        Configuration configuration = new Configuration(context.getResources().getConfiguration());
        p4g65ppv.XbU7b.aXYSYCVY(configuration, jqavhEszJ2B0a);
        return context.createConfigurationContext(configuration);
    }

    public static void jAM6dcNA(Context context, Intent intent) {
        if (Build.VERSION.SDK_INT >= 26) {
            LNd998w.aXYSYCVY(context, intent);
        } else {
            context.startService(intent);
        }
    }

    public static boolean mTWLV(Context context, Intent[] intentArr, Bundle bundle) {
        context.startActivities(intentArr, bundle);
        return true;
    }

    public static File[] oZ7qYn(Context context, String str) {
        return context.getExternalFilesDirs(str);
    }

    public static Drawable osx7Pl0E(Context context, int i10) {
        return MY3jR.eszJ2B0a(context, i10);
    }

    public static Object q1ORKN(Context context, Class cls) {
        return AAnYcst.aXYSYCVY(context, cls);
    }

    public static String qLLw0g(Context context, int i10) {
        return ivfTYNl(context).getString(i10);
    }

    public static void rJCQt16(Context context, Intent intent, Bundle bundle) {
        context.startActivity(intent, bundle);
    }

    public static Executor rjljd6i(Context context) {
        return Build.VERSION.SDK_INT >= 28 ? N1vNRFSd.eszJ2B0a(context) : p4g65ppv.GU39Hcg.eszJ2B0a(new Handler(context.getMainLooper()));
    }

    public static String uTIfLNK0(Context context) {
        String str = context.getApplicationContext().getPackageName() + ".DYNAMIC_RECEIVER_NOT_EXPORTED_PERMISSION";
        if (W7Cnq5.aXYSYCVY(context, str) == 0) {
            return str;
        }
        if (Build.VERSION.SDK_INT >= 29) {
            str = context.getOpPackageName() + ".DYNAMIC_RECEIVER_NOT_EXPORTED_PERMISSION";
            if (W7Cnq5.aXYSYCVY(context, str) == 0) {
                return str;
            }
        }
        throw new RuntimeException("Permission " + str + " is required by your application to receive broadcasts, please add it to your manifest");
    }

    public static Intent uYRSwDm(Context context, BroadcastReceiver broadcastReceiver, IntentFilter intentFilter, int i10) {
        return yxejkub(context, broadcastReceiver, intentFilter, null, null, i10);
    }

    public static Intent yxejkub(Context context, BroadcastReceiver broadcastReceiver, IntentFilter intentFilter, String str, Handler handler, int i10) {
        int i11 = i10 & 1;
        if (i11 != 0 && (i10 & 4) != 0) {
            throw new IllegalArgumentException("Cannot specify both RECEIVER_VISIBLE_TO_INSTANT_APPS and RECEIVER_NOT_EXPORTED");
        }
        if (i11 != 0) {
            i10 |= 2;
        }
        int i12 = i10;
        int i13 = i12 & 2;
        if (i13 == 0 && (i12 & 4) == 0) {
            throw new IllegalArgumentException("One of either RECEIVER_EXPORTED or RECEIVER_NOT_EXPORTED is required");
        }
        if (i13 != 0 && (i12 & 4) != 0) {
            throw new IllegalArgumentException("Cannot specify both RECEIVER_EXPORTED and RECEIVER_NOT_EXPORTED");
        }
        int i14 = Build.VERSION.SDK_INT;
        if (i14 >= 33) {
            return XbU7b.eszJ2B0a(context, broadcastReceiver, intentFilter, str, handler, i12);
        }
        if (i14 >= 26) {
            return LNd998w.eszJ2B0a(context, broadcastReceiver, intentFilter, str, handler, i12);
        }
        return ((i12 & 4) == 0 || str != null) ? context.registerReceiver(broadcastReceiver, intentFilter, str, handler) : context.registerReceiver(broadcastReceiver, intentFilter, uTIfLNK0(context), handler);
    }

    public static ColorStateList zDWsfFRp(Context context, int i10) {
        return z6zhp7pd.GU39Hcg.zDWsfFRp(context.getResources(), i10, context.getTheme());
    }

    public static File zPJpxWz(Context context) {
        return MY3jR.aXYSYCVY(context);
    }
}
