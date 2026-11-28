package com.google.firebase.messaging;

import android.R;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.content.res.Resources;
import android.graphics.Color;
import android.media.RingtoneManager;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.SystemClock;
import android.text.TextUtils;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public abstract class LNd998w {
    public static final AtomicInteger eszJ2B0a = new AtomicInteger((int) SystemClock.elapsedRealtime());

    /* JADX INFO: compiled from: Obfuscated */
    public static class MY3jR {
        public final String aXYSYCVY;
        public final int eLbhX59K;
        public final ypmo8tp.O5Z56VT6.N1vNRFSd eszJ2B0a;

        public MY3jR(ypmo8tp.O5Z56VT6.N1vNRFSd n1vNRFSd, String str, int i10) {
            this.eszJ2B0a = n1vNRFSd;
            this.aXYSYCVY = str;
            this.eLbhX59K = i10;
        }
    }

    public static PendingIntent aXYSYCVY(Context context, Context context2, AfGFIA afGFIA) {
        if (rJCQt16(afGFIA)) {
            return eLbhX59K(context, context2, new Intent("com.google.firebase.messaging.NOTIFICATION_DISMISS").putExtras(afGFIA.c1pvtY()));
        }
        return null;
    }

    public static int dUI84() {
        return eszJ2B0a.incrementAndGet();
    }

    public static PendingIntent eLbhX59K(Context context, Context context2, Intent intent) {
        return PendingIntent.getBroadcast(context, dUI84(), new Intent("com.google.android.c2dm.intent.RECEIVE").setPackage(context2.getPackageName()).putExtra("wrapped_intent", intent), q1ORKN(1073741824));
    }

    public static PendingIntent eszJ2B0a(Context context, AfGFIA afGFIA, String str, PackageManager packageManager) {
        Intent intentOsx7Pl0E = osx7Pl0E(str, afGFIA, packageManager);
        if (intentOsx7Pl0E == null) {
            return null;
        }
        intentOsx7Pl0E.addFlags(67108864);
        intentOsx7Pl0E.putExtras(afGFIA.eImdmIyv());
        if (rJCQt16(afGFIA)) {
            intentOsx7Pl0E.putExtra("gcm.n.analytics_data", afGFIA.c1pvtY());
        }
        return PendingIntent.getActivity(context, dUI84(), intentOsx7Pl0E, q1ORKN(1073741824));
    }

    public static MY3jR ivfTYNl(Context context, AfGFIA afGFIA) {
        Bundle bundleZPJpxWz = zPJpxWz(context.getPackageManager(), context.getPackageName());
        return zDWsfFRp(context, context, afGFIA, qLLw0g(context, afGFIA.qLLw0g(), bundleZPJpxWz), bundleZPJpxWz);
    }

    public static boolean mTWLV(Resources resources, int i10) {
        if (Build.VERSION.SDK_INT != 26) {
            return true;
        }
        try {
            return !RFQ3AA8.eszJ2B0a(resources.getDrawable(i10, null));
        } catch (Resources.NotFoundException unused) {
            return false;
        }
    }

    public static Integer oZ7qYn(Context context, String str, Bundle bundle) {
        if (!TextUtils.isEmpty(str)) {
            try {
                return Integer.valueOf(Color.parseColor(str));
            } catch (IllegalArgumentException unused) {
            }
        }
        int i10 = bundle.getInt("com.google.firebase.messaging.default_notification_color", 0);
        if (i10 == 0) {
            return null;
        }
        try {
            return Integer.valueOf(fc6oya3h.RFQ3AA8.eLbhX59K(context, i10));
        } catch (Resources.NotFoundException unused2) {
            return null;
        }
    }

    public static Intent osx7Pl0E(String str, AfGFIA afGFIA, PackageManager packageManager) {
        String strMTWLV = afGFIA.mTWLV("gcm.n.click_action");
        if (!TextUtils.isEmpty(strMTWLV)) {
            Intent intent = new Intent(strMTWLV);
            intent.setPackage(str);
            intent.setFlags(268435456);
            return intent;
        }
        Uri uriOsx7Pl0E = afGFIA.osx7Pl0E();
        if (uriOsx7Pl0E == null) {
            return packageManager.getLaunchIntentForPackage(str);
        }
        Intent intent2 = new Intent("android.intent.action.VIEW");
        intent2.setPackage(str);
        intent2.setData(uriOsx7Pl0E);
        return intent2;
    }

    public static int q1ORKN(int i10) {
        return i10 | 67108864;
    }

    public static String qLLw0g(Context context, String str, Bundle bundle) {
        if (Build.VERSION.SDK_INT < 26) {
            return null;
        }
        try {
            if (context.getPackageManager().getApplicationInfo(context.getPackageName(), 0).targetSdkVersion < 26) {
                return null;
            }
            NotificationManager notificationManager = (NotificationManager) context.getSystemService(NotificationManager.class);
            if (!TextUtils.isEmpty(str) && notificationManager.getNotificationChannel(str) != null) {
                return str;
            }
            String string = bundle.getString("com.google.firebase.messaging.default_notification_channel_id");
            if (!TextUtils.isEmpty(string) && notificationManager.getNotificationChannel(string) != null) {
                return string;
            }
            if (notificationManager.getNotificationChannel("fcm_fallback_notification_channel") == null) {
                int identifier = context.getResources().getIdentifier("fcm_fallback_notification_channel_label", "string", context.getPackageName());
                notificationManager.createNotificationChannel(y2bg43qq.W7Cnq5.eszJ2B0a("fcm_fallback_notification_channel", identifier == 0 ? "Misc" : context.getString(identifier), 3));
            }
            return "fcm_fallback_notification_channel";
        } catch (PackageManager.NameNotFoundException unused) {
            return null;
        }
    }

    public static boolean rJCQt16(AfGFIA afGFIA) {
        return afGFIA.eszJ2B0a("google.c.a.e");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v2, types: [int] */
    /* JADX WARN: Type inference failed for: r0v5 */
    /* JADX WARN: Type inference failed for: r0v6 */
    public static int rjljd6i(AfGFIA afGFIA) {
        boolean zEszJ2B0a = afGFIA.eszJ2B0a("gcm.n.default_sound");
        ?? r10 = zEszJ2B0a;
        if (afGFIA.eszJ2B0a("gcm.n.default_vibrate_timings")) {
            r10 = (zEszJ2B0a ? 1 : 0) | 2;
        }
        return afGFIA.eszJ2B0a("gcm.n.default_light_settings") ? r10 | 4 : r10;
    }

    public static int uTIfLNK0(PackageManager packageManager, Resources resources, String str, String str2, Bundle bundle) {
        if (!TextUtils.isEmpty(str2)) {
            int identifier = resources.getIdentifier(str2, "drawable", str);
            if (identifier != 0 && mTWLV(resources, identifier)) {
                return identifier;
            }
            int identifier2 = resources.getIdentifier(str2, "mipmap", str);
            if (identifier2 != 0 && mTWLV(resources, identifier2)) {
                return identifier2;
            }
        }
        int i10 = bundle.getInt("com.google.firebase.messaging.default_notification_icon", 0);
        if (i10 == 0 || !mTWLV(resources, i10)) {
            try {
                i10 = packageManager.getApplicationInfo(str, 0).icon;
            } catch (PackageManager.NameNotFoundException e10) {
                e10.toString();
            }
        }
        return (i10 == 0 || !mTWLV(resources, i10)) ? R.drawable.sym_def_app_icon : i10;
    }

    public static Uri uYRSwDm(String str, AfGFIA afGFIA, Resources resources) {
        String strYxejkub = afGFIA.yxejkub();
        if (TextUtils.isEmpty(strYxejkub)) {
            return null;
        }
        if ("default".equals(strYxejkub) || resources.getIdentifier(strYxejkub, "raw", str) == 0) {
            return RingtoneManager.getDefaultUri(2);
        }
        return Uri.parse("android.resource://" + str + "/raw/" + strYxejkub);
    }

    public static String yxejkub(AfGFIA afGFIA) {
        String strMTWLV = afGFIA.mTWLV("gcm.n.tag");
        if (!TextUtils.isEmpty(strMTWLV)) {
            return strMTWLV;
        }
        return "FCM-Notification:" + SystemClock.uptimeMillis();
    }

    public static MY3jR zDWsfFRp(Context context, Context context2, AfGFIA afGFIA, String str, Bundle bundle) {
        String packageName = context2.getPackageName();
        Resources resources = context2.getResources();
        PackageManager packageManager = context2.getPackageManager();
        ypmo8tp.O5Z56VT6.N1vNRFSd n1vNRFSd = new ypmo8tp.O5Z56VT6.N1vNRFSd(context2, str);
        String strUYRSwDm = afGFIA.uYRSwDm(resources, packageName, "gcm.n.title");
        if (!TextUtils.isEmpty(strUYRSwDm)) {
            n1vNRFSd.yxejkub(strUYRSwDm);
        }
        String strUYRSwDm2 = afGFIA.uYRSwDm(resources, packageName, "gcm.n.body");
        if (!TextUtils.isEmpty(strUYRSwDm2)) {
            n1vNRFSd.uYRSwDm(strUYRSwDm2);
            n1vNRFSd.ceTXybVl(new ypmo8tp.O5Z56VT6.RFQ3AA8().oZ7qYn(strUYRSwDm2));
        }
        n1vNRFSd.z3luKc(uTIfLNK0(packageManager, resources, packageName, afGFIA.mTWLV("gcm.n.icon"), bundle));
        Uri uriUYRSwDm = uYRSwDm(packageName, afGFIA, resources);
        if (uriUYRSwDm != null) {
            n1vNRFSd.egsKh(uriUYRSwDm);
        }
        n1vNRFSd.uTIfLNK0(eszJ2B0a(context, afGFIA, packageName, packageManager));
        PendingIntent pendingIntentAXYSYCVY = aXYSYCVY(context, context2, afGFIA);
        if (pendingIntentAXYSYCVY != null) {
            n1vNRFSd.oyaOvpOs(pendingIntentAXYSYCVY);
        }
        Integer numOZ7qYn = oZ7qYn(context2, afGFIA.mTWLV("gcm.n.color"), bundle);
        if (numOZ7qYn != null) {
            n1vNRFSd.zPJpxWz(numOZ7qYn.intValue());
        }
        n1vNRFSd.dUI84(!afGFIA.eszJ2B0a("gcm.n.sticky"));
        n1vNRFSd.mK94T(afGFIA.eszJ2B0a("gcm.n.local_only"));
        String strMTWLV = afGFIA.mTWLV("gcm.n.ticker");
        if (strMTWLV != null) {
            n1vNRFSd.f4bPf(strMTWLV);
        }
        Integer numUTIfLNK0 = afGFIA.uTIfLNK0();
        if (numUTIfLNK0 != null) {
            n1vNRFSd.jdF33N(numUTIfLNK0.intValue());
        }
        Integer numJAM6dcNA = afGFIA.jAM6dcNA();
        if (numJAM6dcNA != null) {
            n1vNRFSd.ydGaB1bU(numJAM6dcNA.intValue());
        }
        Integer numQ1ORKN = afGFIA.q1ORKN();
        if (numQ1ORKN != null) {
            n1vNRFSd.eTQUrp(numQ1ORKN.intValue());
        }
        Long lZPJpxWz = afGFIA.zPJpxWz("gcm.n.event_time");
        if (lZPJpxWz != null) {
            n1vNRFSd.gA0EO(true);
            n1vNRFSd.aNB31q(lZPJpxWz.longValue());
        }
        long[] jArrRJCQt16 = afGFIA.rJCQt16();
        if (jArrRJCQt16 != null) {
            n1vNRFSd.sgXstV(jArrRJCQt16);
        }
        int[] iArrIvfTYNl = afGFIA.ivfTYNl();
        if (iArrIvfTYNl != null) {
            n1vNRFSd.eImdmIyv(iArrIvfTYNl[0], iArrIvfTYNl[1], iArrIvfTYNl[2]);
        }
        n1vNRFSd.rtsRj(rjljd6i(afGFIA));
        return new MY3jR(n1vNRFSd, yxejkub(afGFIA), 0);
    }

    public static Bundle zPJpxWz(PackageManager packageManager, String str) {
        Bundle bundle;
        try {
            ApplicationInfo applicationInfo = packageManager.getApplicationInfo(str, 128);
            if (applicationInfo != null && (bundle = applicationInfo.metaData) != null) {
                return bundle;
            }
        } catch (PackageManager.NameNotFoundException e10) {
            e10.toString();
        }
        return Bundle.EMPTY;
    }
}
