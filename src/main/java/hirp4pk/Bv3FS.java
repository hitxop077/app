package hirp4pk;

import android.content.Context;
import android.content.SharedPreferences;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public abstract class Bv3FS {
    public static boolean aXYSYCVY(Context context) {
        return eszJ2B0a(context).getBoolean("HAS_REQUESTED_NOTIFICATION_PERMISSION", false);
    }

    public static void eLbhX59K(Context context) {
        eszJ2B0a(context).edit().putBoolean("HAS_REQUESTED_NOTIFICATION_PERMISSION", true).apply();
    }

    public static SharedPreferences eszJ2B0a(Context context) {
        return context.getApplicationContext().getSharedPreferences("com.google.androidbrowserhelper", 0);
    }
}
