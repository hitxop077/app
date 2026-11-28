package p004a0;

import android.content.Context;
import android.content.SharedPreferences;
import com.google.firebase.perf.util.W7Cnq5;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import p094d0.MY3jR;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public class H8UuVVi {
    public static final MY3jR eLbhX59K = MY3jR.ivfTYNl();
    public static H8UuVVi zDWsfFRp;
    public final ExecutorService aXYSYCVY;
    public volatile SharedPreferences eszJ2B0a;

    public H8UuVVi(ExecutorService executorService) {
        this.aXYSYCVY = executorService;
    }

    public static /* synthetic */ void eszJ2B0a(H8UuVVi h8UuVVi, Context context) {
        if (h8UuVVi.eszJ2B0a != null || context == null) {
            return;
        }
        h8UuVVi.eszJ2B0a = context.getSharedPreferences("FirebasePerfSharedPrefs", 0);
    }

    public static synchronized H8UuVVi ivfTYNl() {
        try {
            if (zDWsfFRp == null) {
                zDWsfFRp = new H8UuVVi(Executors.newSingleThreadExecutor());
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return zDWsfFRp;
    }

    public W7Cnq5 aXYSYCVY(String str) {
        if (str == null) {
            eLbhX59K.eszJ2B0a("Key is null when getting boolean value on device cache.");
            return W7Cnq5.eszJ2B0a();
        }
        if (this.eszJ2B0a == null) {
            oZ7qYn(zDWsfFRp());
            if (this.eszJ2B0a == null) {
                return W7Cnq5.eszJ2B0a();
            }
        }
        if (!this.eszJ2B0a.contains(str)) {
            return W7Cnq5.eszJ2B0a();
        }
        try {
            return W7Cnq5.ivfTYNl(Boolean.valueOf(this.eszJ2B0a.getBoolean(str, false)));
        } catch (ClassCastException e10) {
            eLbhX59K.aXYSYCVY("Key %s from sharedPreferences has type other than long: %s", str, e10.getMessage());
            return W7Cnq5.eszJ2B0a();
        }
    }

    public W7Cnq5 dUI84(String str) {
        if (str == null) {
            eLbhX59K.eszJ2B0a("Key is null when getting String value on device cache.");
            return W7Cnq5.eszJ2B0a();
        }
        if (this.eszJ2B0a == null) {
            oZ7qYn(zDWsfFRp());
            if (this.eszJ2B0a == null) {
                return W7Cnq5.eszJ2B0a();
            }
        }
        if (!this.eszJ2B0a.contains(str)) {
            return W7Cnq5.eszJ2B0a();
        }
        try {
            return W7Cnq5.ivfTYNl(this.eszJ2B0a.getString(str, ""));
        } catch (ClassCastException e10) {
            eLbhX59K.aXYSYCVY("Key %s from sharedPreferences has type other than String: %s", str, e10.getMessage());
            return W7Cnq5.eszJ2B0a();
        }
    }

    public W7Cnq5 eLbhX59K(String str) {
        if (str == null) {
            eLbhX59K.eszJ2B0a("Key is null when getting double value on device cache.");
            return W7Cnq5.eszJ2B0a();
        }
        if (this.eszJ2B0a == null) {
            oZ7qYn(zDWsfFRp());
            if (this.eszJ2B0a == null) {
                return W7Cnq5.eszJ2B0a();
            }
        }
        if (!this.eszJ2B0a.contains(str)) {
            return W7Cnq5.eszJ2B0a();
        }
        try {
            try {
                return W7Cnq5.ivfTYNl(Double.valueOf(Double.longBitsToDouble(this.eszJ2B0a.getLong(str, 0L))));
            } catch (ClassCastException e10) {
                eLbhX59K.aXYSYCVY("Key %s from sharedPreferences has type other than double: %s", str, e10.getMessage());
                return W7Cnq5.eszJ2B0a();
            }
        } catch (ClassCastException unused) {
            return W7Cnq5.ivfTYNl(Double.valueOf(Float.valueOf(this.eszJ2B0a.getFloat(str, 0.0f)).doubleValue()));
        }
    }

    public synchronized void oZ7qYn(final Context context) {
        if (this.eszJ2B0a == null && context != null) {
            this.aXYSYCVY.execute(new Runnable() { // from class: a0.XR9Xco
                @Override // java.lang.Runnable
                public final void run() {
                    H8UuVVi.eszJ2B0a(this.njNibPNp, context);
                }
            });
        }
    }

    public W7Cnq5 osx7Pl0E(String str) {
        if (str == null) {
            eLbhX59K.eszJ2B0a("Key is null when getting long value on device cache.");
            return W7Cnq5.eszJ2B0a();
        }
        if (this.eszJ2B0a == null) {
            oZ7qYn(zDWsfFRp());
            if (this.eszJ2B0a == null) {
                return W7Cnq5.eszJ2B0a();
            }
        }
        if (!this.eszJ2B0a.contains(str)) {
            return W7Cnq5.eszJ2B0a();
        }
        try {
            return W7Cnq5.ivfTYNl(Long.valueOf(this.eszJ2B0a.getLong(str, 0L)));
        } catch (ClassCastException e10) {
            eLbhX59K.aXYSYCVY("Key %s from sharedPreferences has type other than long: %s", str, e10.getMessage());
            return W7Cnq5.eszJ2B0a();
        }
    }

    public boolean q1ORKN(String str, boolean z10) {
        if (str == null) {
            eLbhX59K.eszJ2B0a("Key is null when setting boolean value on device cache.");
            return false;
        }
        if (this.eszJ2B0a == null) {
            oZ7qYn(zDWsfFRp());
            if (this.eszJ2B0a == null) {
                return false;
            }
        }
        this.eszJ2B0a.edit().putBoolean(str, z10).apply();
        return true;
    }

    public boolean qLLw0g(String str, String str2) {
        if (str == null) {
            eLbhX59K.eszJ2B0a("Key is null when setting String value on device cache.");
            return false;
        }
        if (this.eszJ2B0a == null) {
            oZ7qYn(zDWsfFRp());
            if (this.eszJ2B0a == null) {
                return false;
            }
        }
        if (str2 == null) {
            this.eszJ2B0a.edit().remove(str).apply();
            return true;
        }
        this.eszJ2B0a.edit().putString(str, str2).apply();
        return true;
    }

    public boolean rjljd6i(String str, double d10) {
        if (str == null) {
            eLbhX59K.eszJ2B0a("Key is null when setting double value on device cache.");
            return false;
        }
        if (this.eszJ2B0a == null) {
            oZ7qYn(zDWsfFRp());
            if (this.eszJ2B0a == null) {
                return false;
            }
        }
        this.eszJ2B0a.edit().putLong(str, Double.doubleToRawLongBits(d10)).apply();
        return true;
    }

    public final Context zDWsfFRp() {
        try {
            p183g.W7Cnq5.uYRSwDm();
            return p183g.W7Cnq5.uYRSwDm().q1ORKN();
        } catch (IllegalStateException unused) {
            return null;
        }
    }

    public boolean zPJpxWz(String str, long j10) {
        if (str == null) {
            eLbhX59K.eszJ2B0a("Key is null when setting long value on device cache.");
            return false;
        }
        if (this.eszJ2B0a == null) {
            oZ7qYn(zDWsfFRp());
            if (this.eszJ2B0a == null) {
                return false;
            }
        }
        this.eszJ2B0a.edit().putLong(str, j10).apply();
        return true;
    }
}
