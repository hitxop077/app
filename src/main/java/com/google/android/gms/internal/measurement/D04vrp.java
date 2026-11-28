package com.google.android.gms.internal.measurement;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.StrictMode;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class D04vrp implements MsY3Fb1M {
    public static final Map dUI84 = new androidx.collection.MY3jR();
    public final Runnable aXYSYCVY;
    public final SharedPreferences.OnSharedPreferenceChangeListener eLbhX59K;
    public final SharedPreferences eszJ2B0a;
    public volatile Map ivfTYNl;
    public final List osx7Pl0E;
    public final Object zDWsfFRp;

    public D04vrp(SharedPreferences sharedPreferences, Runnable runnable) {
        SharedPreferences.OnSharedPreferenceChangeListener onSharedPreferenceChangeListener = new SharedPreferences.OnSharedPreferenceChangeListener() { // from class: com.google.android.gms.internal.measurement.OeX8efFe
            @Override // android.content.SharedPreferences.OnSharedPreferenceChangeListener
            public final void onSharedPreferenceChanged(SharedPreferences sharedPreferences2, String str) {
                this.njNibPNp.zDWsfFRp(sharedPreferences2, str);
            }
        };
        this.eLbhX59K = onSharedPreferenceChangeListener;
        this.zDWsfFRp = new Object();
        this.osx7Pl0E = new ArrayList();
        this.eszJ2B0a = sharedPreferences;
        this.aXYSYCVY = runnable;
        sharedPreferences.registerOnSharedPreferenceChangeListener(onSharedPreferenceChangeListener);
    }

    public static D04vrp aXYSYCVY(Context context, String str, Runnable runnable) {
        D04vrp d04vrp;
        if (!((!BdD6v.eszJ2B0a() || str.startsWith("direct_boot:")) ? true : BdD6v.eLbhX59K(context))) {
            return null;
        }
        synchronized (D04vrp.class) {
            try {
                Map map = dUI84;
                d04vrp = (D04vrp) map.get(str);
                if (d04vrp == null) {
                    d04vrp = new D04vrp(eszJ2B0a(context, str), runnable);
                    map.put(str, d04vrp);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return d04vrp;
    }

    public static synchronized void eLbhX59K() {
        try {
            for (D04vrp d04vrp : dUI84.values()) {
                d04vrp.eszJ2B0a.unregisterOnSharedPreferenceChangeListener(d04vrp.eLbhX59K);
            }
            dUI84.clear();
        } catch (Throwable th2) {
            throw th2;
        }
    }

    public static SharedPreferences eszJ2B0a(Context context, String str) {
        StrictMode.ThreadPolicy threadPolicyAllowThreadDiskReads = StrictMode.allowThreadDiskReads();
        try {
            if (!str.startsWith("direct_boot:")) {
                return OhhnIqrf.eszJ2B0a(context, str, 0, Wg91SLQ.eszJ2B0a);
            }
            if (BdD6v.eszJ2B0a()) {
                context = context.createDeviceProtectedStorageContext();
            }
            return OhhnIqrf.eszJ2B0a(context, str.substring(12), 0, Wg91SLQ.eszJ2B0a);
        } finally {
            StrictMode.setThreadPolicy(threadPolicyAllowThreadDiskReads);
        }
    }

    @Override // com.google.android.gms.internal.measurement.MsY3Fb1M
    public final Object dUI84(String str) {
        Map<String, ?> map = this.ivfTYNl;
        if (map == null) {
            synchronized (this.zDWsfFRp) {
                try {
                    map = this.ivfTYNl;
                    if (map == null) {
                        StrictMode.ThreadPolicy threadPolicyAllowThreadDiskReads = StrictMode.allowThreadDiskReads();
                        try {
                            Map<String, ?> all = this.eszJ2B0a.getAll();
                            this.ivfTYNl = all;
                            StrictMode.setThreadPolicy(threadPolicyAllowThreadDiskReads);
                            map = all;
                        } catch (Throwable th2) {
                            StrictMode.setThreadPolicy(threadPolicyAllowThreadDiskReads);
                            throw th2;
                        }
                    }
                } catch (Throwable th3) {
                    throw th3;
                }
            }
        }
        if (map != null) {
            return map.get(str);
        }
        return null;
    }

    public final /* synthetic */ void zDWsfFRp(SharedPreferences sharedPreferences, String str) {
        synchronized (this.zDWsfFRp) {
            this.ivfTYNl = null;
            this.aXYSYCVY.run();
        }
        synchronized (this) {
            try {
                Iterator it2 = this.osx7Pl0E.iterator();
                if (it2.hasNext()) {
                    android.support.v4.media.MY3jR.eszJ2B0a(it2.next());
                    throw null;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }
}
