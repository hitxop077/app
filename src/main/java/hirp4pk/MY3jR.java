package hirp4pk;

import android.content.pm.PackageManager;
import android.os.Build;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public abstract class MY3jR {
    public static final List eszJ2B0a = Arrays.asList("com.google.android.apps.chrome", "org.chromium.chrome", "com.chrome.canary", "com.chrome.dev", "com.chrome.beta", "com.android.chrome");
    public static final List aXYSYCVY = Arrays.asList("com.chrome.beta", "com.android.chrome");
    public static final List eLbhX59K = Arrays.asList("com.google.android.apps.chrome", "org.chromium.chrome");

    public static int aXYSYCVY(PackageManager packageManager, String str) {
        try {
            return Build.VERSION.SDK_INT >= 28 ? (int) packageManager.getPackageInfo(str, 0).getLongVersionCode() : packageManager.getPackageInfo(str, 0).versionCode;
        } catch (PackageManager.NameNotFoundException unused) {
            return 0;
        }
    }

    public static boolean dUI84(PackageManager packageManager, String str) {
        if (eszJ2B0a.contains(str)) {
            return eszJ2B0a(packageManager, str, 362600000);
        }
        return false;
    }

    public static boolean eLbhX59K(PackageManager packageManager, String str) {
        if (eszJ2B0a.contains(str)) {
            return eszJ2B0a(packageManager, str, 368300000);
        }
        return true;
    }

    public static boolean eszJ2B0a(PackageManager packageManager, String str, int i10) {
        return eLbhX59K.contains(str) || aXYSYCVY(packageManager, str) >= i10;
    }

    public static boolean ivfTYNl(PackageManager packageManager, String str) {
        if (eszJ2B0a.contains(str)) {
            return eszJ2B0a(packageManager, str, 380900000);
        }
        return false;
    }

    public static boolean oZ7qYn(String str) {
        return eszJ2B0a.contains(str);
    }

    public static boolean osx7Pl0E(PackageManager packageManager, String str) {
        return dUI84(packageManager, str);
    }

    public static boolean zDWsfFRp(PackageManager packageManager, String str) {
        if (eszJ2B0a.contains(str)) {
            return eszJ2B0a(packageManager, str, 389000000);
        }
        return false;
    }
}
