package h2jhy0;

import android.content.Context;
import android.content.pm.PackageManager;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public abstract class W7Cnq5 {

    /* JADX INFO: compiled from: Obfuscated */
    public static class MY3jR {
        public static boolean eszJ2B0a(PackageManager packageManager) {
            return packageManager.hasSystemFeature("android.hardware.fingerprint");
        }
    }

    public static boolean eszJ2B0a(Context context) {
        return (context == null || context.getPackageManager() == null || !MY3jR.eszJ2B0a(context.getPackageManager())) ? false : true;
    }
}
