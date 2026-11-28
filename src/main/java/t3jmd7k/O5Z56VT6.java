package t3jmd7k;

import android.text.TextUtils;
import android.util.Log;
import java.net.UnknownHostException;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public abstract class O5Z56VT6 {
    public static boolean eszJ2B0a = true;

    public static void dUI84(String str, String str2, Throwable th2) {
        osx7Pl0E(str, eszJ2B0a(str2, th2));
    }

    public static String eszJ2B0a(String str, Throwable th2) {
        String strIvfTYNl = ivfTYNl(th2);
        if (TextUtils.isEmpty(strIvfTYNl)) {
            return str;
        }
        String strValueOf = String.valueOf(str);
        String strReplace = strIvfTYNl.replace("\n", "\n  ");
        StringBuilder sb2 = new StringBuilder(strValueOf.length() + 4 + String.valueOf(strReplace).length());
        sb2.append(strValueOf);
        sb2.append("\n  ");
        sb2.append(strReplace);
        sb2.append('\n');
        return sb2.toString();
    }

    public static String ivfTYNl(Throwable th2) {
        if (th2 == null) {
            return null;
        }
        if (oZ7qYn(th2)) {
            return "UnknownHostException (no network)";
        }
        return !eszJ2B0a ? th2.getMessage() : Log.getStackTraceString(th2).trim().replace("\t", "    ");
    }

    public static boolean oZ7qYn(Throwable th2) {
        while (th2 != null) {
            if (th2 instanceof UnknownHostException) {
                return true;
            }
            th2 = th2.getCause();
        }
        return false;
    }

    public static void zDWsfFRp(String str, String str2, Throwable th2) {
        eLbhX59K(str, eszJ2B0a(str2, th2));
    }

    public static void zPJpxWz(String str, String str2, Throwable th2) {
        rjljd6i(str, eszJ2B0a(str2, th2));
    }

    public static void aXYSYCVY(String str, String str2) {
    }

    public static void eLbhX59K(String str, String str2) {
    }

    public static void osx7Pl0E(String str, String str2) {
    }

    public static void rjljd6i(String str, String str2) {
    }
}
