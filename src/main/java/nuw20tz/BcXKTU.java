package nuw20tz;

import android.os.Build;
import android.util.Log;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public abstract class BcXKTU {
    public static int eszJ2B0a = 3;

    public static void aXYSYCVY(String str, String str2, Throwable th2) {
        dUI84(qLLw0g(str), 3);
    }

    public static boolean dUI84(String str, int i10) {
        return eszJ2B0a <= i10 || Log.isLoggable(str, i10);
    }

    public static void eLbhX59K(String str, String str2) {
        dUI84(qLLw0g(str), 6);
    }

    public static void eszJ2B0a(String str, String str2) {
        dUI84(qLLw0g(str), 3);
    }

    public static void ivfTYNl(String str, String str2) {
        dUI84(qLLw0g(str), 4);
    }

    public static boolean oZ7qYn(String str) {
        return dUI84(qLLw0g(str), 2);
    }

    public static boolean osx7Pl0E(String str) {
        return dUI84(qLLw0g(str), 3);
    }

    public static void q1ORKN(String str, String str2) {
        dUI84(qLLw0g(str), 5);
    }

    public static String qLLw0g(String str) {
        return (Build.VERSION.SDK_INT > 25 || 23 >= str.length()) ? str : str.substring(0, 23);
    }

    public static void rjljd6i() {
        eszJ2B0a = 3;
    }

    public static void uTIfLNK0(String str, String str2, Throwable th2) {
        dUI84(qLLw0g(str), 5);
    }

    public static void zDWsfFRp(String str, String str2, Throwable th2) {
        dUI84(qLLw0g(str), 6);
    }

    public static void zPJpxWz(int i10) {
        eszJ2B0a = i10;
    }
}
