package com.google.firebase.messaging;

import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Log;
import java.util.Objects;
import java.util.concurrent.ExecutionException;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public abstract class EY5bX {
    public static W.MY3jR aXYSYCVY(W.MY3jR.AAnYcst aAnYcst, Intent intent) {
        if (intent == null) {
            return null;
        }
        Bundle extras = intent.getExtras();
        if (extras == null) {
            extras = Bundle.EMPTY;
        }
        W.MY3jR.C0215MY3jR c0215MY3jROZ7qYn = W.MY3jR.mTWLV().uTIfLNK0(mTWLV(extras)).ivfTYNl(aAnYcst).osx7Pl0E(osx7Pl0E(extras)).rjljd6i(uTIfLNK0()).qLLw0g(W.MY3jR.LNd998w.ANDROID).oZ7qYn(qLLw0g(extras));
        String strOZ7qYn = oZ7qYn(extras);
        if (strOZ7qYn != null) {
            c0215MY3jROZ7qYn.dUI84(strOZ7qYn);
        }
        String strYxejkub = yxejkub(extras);
        if (strYxejkub != null) {
            c0215MY3jROZ7qYn.q1ORKN(strYxejkub);
        }
        String strELbhX59K = eLbhX59K(extras);
        if (strELbhX59K != null) {
            c0215MY3jROZ7qYn.eLbhX59K(strELbhX59K);
        }
        String strRjljd6i = rjljd6i(extras);
        if (strRjljd6i != null) {
            c0215MY3jROZ7qYn.aXYSYCVY(strRjljd6i);
        }
        String strIvfTYNl = ivfTYNl(extras);
        if (strIvfTYNl != null) {
            c0215MY3jROZ7qYn.zDWsfFRp(strIvfTYNl);
        }
        long jUYRSwDm = uYRSwDm(extras);
        if (jUYRSwDm > 0) {
            c0215MY3jROZ7qYn.zPJpxWz(jUYRSwDm);
        }
        return c0215MY3jROZ7qYn.eszJ2B0a();
    }

    public static void bsO5Vo(Intent intent) {
        if (eTQUrp(intent)) {
            c1pvtY("_nr", intent.getExtras());
        }
        if (mK94T(intent)) {
            sMxPLer(W.MY3jR.AAnYcst.MESSAGE_DELIVERED, intent, FirebaseMessaging.oyaOvpOs());
        }
    }

    public static void c1pvtY(String str, Bundle bundle) {
        try {
            p183g.W7Cnq5.uYRSwDm();
            if (bundle == null) {
                bundle = new Bundle();
            }
            Bundle bundle2 = new Bundle();
            String strZDWsfFRp = zDWsfFRp(bundle);
            if (strZDWsfFRp != null) {
                bundle2.putString("_nmid", strZDWsfFRp);
            }
            String strIvfTYNl = ivfTYNl(bundle);
            if (strIvfTYNl != null) {
                bundle2.putString("_nmn", strIvfTYNl);
            }
            String strRjljd6i = rjljd6i(bundle);
            if (!TextUtils.isEmpty(strRjljd6i)) {
                bundle2.putString("label", strRjljd6i);
            }
            String strDUI84 = dUI84(bundle);
            if (!TextUtils.isEmpty(strDUI84)) {
                bundle2.putString("message_channel", strDUI84);
            }
            String strYxejkub = yxejkub(bundle);
            if (strYxejkub != null) {
                bundle2.putString("_nt", strYxejkub);
            }
            String strZPJpxWz = zPJpxWz(bundle);
            if (strZPJpxWz != null) {
                try {
                    bundle2.putInt("_nmt", Integer.parseInt(strZPJpxWz));
                } catch (NumberFormatException unused) {
                }
            }
            String strRJCQt16 = rJCQt16(bundle);
            if (strRJCQt16 != null) {
                try {
                    bundle2.putInt("_ndt", Integer.parseInt(strRJCQt16));
                } catch (NumberFormatException unused2) {
                }
            }
            String strQ1ORKN = q1ORKN(bundle);
            if ("_nr".equals(str) || "_nf".equals(str)) {
                bundle2.putString("_nmc", strQ1ORKN);
            }
            if (Log.isLoggable("FirebaseMessaging", 3)) {
                bundle2.toString();
            }
            p306k.MY3jR mY3jR = (p306k.MY3jR) p183g.W7Cnq5.uYRSwDm().zPJpxWz(p306k.MY3jR.class);
            if (mY3jR != null) {
                mY3jR.eLbhX59K("fcm", str, bundle2);
            }
        } catch (IllegalStateException unused3) {
        }
    }

    public static String dUI84(Bundle bundle) {
        return bundle.getString("google.c.a.m_c");
    }

    public static void eImdmIyv(Bundle bundle) {
        if (bundle == null) {
            return;
        }
        if (!"1".equals(bundle.getString("google.c.a.tc"))) {
            Log.isLoggable("FirebaseMessaging", 3);
            return;
        }
        p306k.MY3jR mY3jR = (p306k.MY3jR) p183g.W7Cnq5.uYRSwDm().zPJpxWz(p306k.MY3jR.class);
        Log.isLoggable("FirebaseMessaging", 3);
        if (mY3jR != null) {
            String string = bundle.getString("google.c.a.c_id");
            mY3jR.zDWsfFRp("fcm", "_ln", string);
            Bundle bundle2 = new Bundle();
            bundle2.putString("source", "Firebase");
            bundle2.putString("medium", "notification");
            bundle2.putString("campaign", string);
            mY3jR.eLbhX59K("fcm", "_cmp", bundle2);
        }
    }

    public static String eLbhX59K(Bundle bundle) {
        return bundle.getString("collapse_key");
    }

    public static boolean eTQUrp(Intent intent) {
        if (intent == null || jAM6dcNA(intent)) {
            return false;
        }
        return nyeBEo(intent.getExtras());
    }

    public static boolean eszJ2B0a() {
        ApplicationInfo applicationInfo;
        Bundle bundle;
        try {
            p183g.W7Cnq5.uYRSwDm();
            Context contextQ1ORKN = p183g.W7Cnq5.uYRSwDm().q1ORKN();
            SharedPreferences sharedPreferences = contextQ1ORKN.getSharedPreferences("com.google.firebase.messaging", 0);
            if (sharedPreferences.contains("export_to_big_query")) {
                return sharedPreferences.getBoolean("export_to_big_query", false);
            }
            PackageManager packageManager = contextQ1ORKN.getPackageManager();
            if (packageManager != null && (applicationInfo = packageManager.getApplicationInfo(contextQ1ORKN.getPackageName(), 128)) != null && (bundle = applicationInfo.metaData) != null && bundle.containsKey("delivery_metrics_exported_to_big_query_enabled")) {
                return applicationInfo.metaData.getBoolean("delivery_metrics_exported_to_big_query_enabled", false);
            }
            return false;
        } catch (PackageManager.NameNotFoundException | IllegalStateException unused) {
        }
    }

    public static String ivfTYNl(Bundle bundle) {
        return bundle.getString("google.c.a.c_l");
    }

    public static boolean jAM6dcNA(Intent intent) {
        return "com.google.firebase.messaging.RECEIVE_DIRECT_BOOT".equals(intent.getAction());
    }

    public static boolean mK94T(Intent intent) {
        if (intent == null || jAM6dcNA(intent)) {
            return false;
        }
        return eszJ2B0a();
    }

    public static int mTWLV(Bundle bundle) {
        Object obj = bundle.get("google.ttl");
        if (obj instanceof Integer) {
            return ((Integer) obj).intValue();
        }
        if (!(obj instanceof String)) {
            return 0;
        }
        try {
            return Integer.parseInt((String) obj);
        } catch (NumberFormatException unused) {
            Objects.toString(obj);
            return 0;
        }
    }

    public static void n84TFkA9(Bundle bundle) {
        eImdmIyv(bundle);
        c1pvtY("_no", bundle);
    }

    public static boolean nyeBEo(Bundle bundle) {
        if (bundle == null) {
            return false;
        }
        return "1".equals(bundle.getString("google.c.a.e"));
    }

    public static String oZ7qYn(Bundle bundle) {
        String string = bundle.getString("google.message_id");
        return string == null ? bundle.getString("message_id") : string;
    }

    public static String osx7Pl0E(Bundle bundle) {
        String string = bundle.getString("google.to");
        if (!TextUtils.isEmpty(string)) {
            return string;
        }
        try {
            return (String) a4dh7ol.Lx1jI.eszJ2B0a(R.W7Cnq5.rJCQt16(p183g.W7Cnq5.uYRSwDm()).getId());
        } catch (InterruptedException | ExecutionException e10) {
            throw new RuntimeException(e10);
        }
    }

    public static void oyaOvpOs(Intent intent) {
        c1pvtY("_nf", intent.getExtras());
    }

    public static String q1ORKN(Bundle bundle) {
        return (bundle == null || !AfGFIA.oyaOvpOs(bundle)) ? "data" : "display";
    }

    public static W.MY3jR.RFQ3AA8 qLLw0g(Bundle bundle) {
        return (bundle == null || !AfGFIA.oyaOvpOs(bundle)) ? W.MY3jR.RFQ3AA8.DATA_MESSAGE : W.MY3jR.RFQ3AA8.DISPLAY_NOTIFICATION;
    }

    public static String rJCQt16(Bundle bundle) {
        if (bundle.containsKey("google.c.a.udt")) {
            return bundle.getString("google.c.a.udt");
        }
        return null;
    }

    public static String rjljd6i(Bundle bundle) {
        return bundle.getString("google.c.a.m_l");
    }

    public static void rtsRj(Intent intent) {
        c1pvtY("_nd", intent.getExtras());
    }

    public static void sMxPLer(W.MY3jR.AAnYcst aAnYcst, Intent intent, qszy7qz.JQAVH jqavh) {
        W.MY3jR mY3jRAXYSYCVY;
        if (jqavh == null || (mY3jRAXYSYCVY = aXYSYCVY(aAnYcst, intent)) == null) {
            return;
        }
        try {
            jqavh.eszJ2B0a("FCM_CLIENT_EVENT_LOGGING", W.AAnYcst.class, qszy7qz.RFQ3AA8.aXYSYCVY("proto"), new qszy7qz.GU39Hcg() { // from class: com.google.firebase.messaging.ZKBAd
                @Override // qszy7qz.GU39Hcg
                public final Object apply(Object obj) {
                    return ((W.AAnYcst) obj).eLbhX59K();
                }
            }).aXYSYCVY(qszy7qz.LNd998w.dUI84(W.AAnYcst.aXYSYCVY().aXYSYCVY(mY3jRAXYSYCVY).eszJ2B0a(), qszy7qz.W7Cnq5.aXYSYCVY(Integer.valueOf(intent.getIntExtra("google.product_id", 111881503)))));
        } catch (RuntimeException unused) {
        }
    }

    public static String uTIfLNK0() {
        return p183g.W7Cnq5.uYRSwDm().q1ORKN().getPackageName();
    }

    public static long uYRSwDm(Bundle bundle) {
        if (bundle.containsKey("google.c.sender.id")) {
            try {
                return Long.parseLong(bundle.getString("google.c.sender.id"));
            } catch (NumberFormatException unused) {
            }
        }
        p183g.W7Cnq5 w7Cnq5UYRSwDm = p183g.W7Cnq5.uYRSwDm();
        String strZDWsfFRp = w7Cnq5UYRSwDm.rJCQt16().zDWsfFRp();
        if (strZDWsfFRp != null) {
            try {
                return Long.parseLong(strZDWsfFRp);
            } catch (NumberFormatException unused2) {
            }
        }
        String strELbhX59K = w7Cnq5UYRSwDm.rJCQt16().eLbhX59K();
        try {
            if (!strELbhX59K.startsWith("1:")) {
                return Long.parseLong(strELbhX59K);
            }
            String[] strArrSplit = strELbhX59K.split(p497q7.SFMiYa.COLON);
            if (strArrSplit.length < 2) {
                return 0L;
            }
            String str = strArrSplit[1];
            if (str.isEmpty()) {
                return 0L;
            }
            return Long.parseLong(str);
        } catch (NumberFormatException unused3) {
            return 0L;
        }
    }

    public static String yxejkub(Bundle bundle) {
        String string = bundle.getString("from");
        if (string == null || !string.startsWith("/topics/")) {
            return null;
        }
        return string;
    }

    public static String zDWsfFRp(Bundle bundle) {
        return bundle.getString("google.c.a.c_id");
    }

    public static String zPJpxWz(Bundle bundle) {
        return bundle.getString("google.c.a.ts");
    }
}
