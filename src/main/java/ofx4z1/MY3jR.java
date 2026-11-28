package ofx4z1;

import android.os.Build;
import android.util.Log;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public abstract class MY3jR {
    public static void aXYSYCVY(String str, String str2, Object obj) {
        if (Log.isLoggable(ivfTYNl(str), 3)) {
            String.format(str2, obj);
        }
    }

    public static void dUI84(String str, String str2, Object obj) {
        if (Log.isLoggable(ivfTYNl(str), 5)) {
            String.format(str2, obj);
        }
    }

    public static void eLbhX59K(String str, String str2, Object... objArr) {
        if (Log.isLoggable(ivfTYNl(str), 3)) {
            String.format(str2, objArr);
        }
    }

    public static String eszJ2B0a(String str, String str2) {
        String str3 = str + str2;
        return str3.length() > 23 ? str3.substring(0, 23) : str3;
    }

    public static String ivfTYNl(String str) {
        if (Build.VERSION.SDK_INT < 26) {
            return eszJ2B0a("TRuntime.", str);
        }
        return "TRuntime." + str;
    }

    public static void osx7Pl0E(String str, String str2, Object obj) {
        if (Log.isLoggable(ivfTYNl(str), 4)) {
            String.format(str2, obj);
        }
    }

    public static void zDWsfFRp(String str, String str2, Throwable th2) {
        Log.isLoggable(ivfTYNl(str), 6);
    }
}
