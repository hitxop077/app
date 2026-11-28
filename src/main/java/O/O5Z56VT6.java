package O;

import android.content.Context;
import android.util.Log;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public class O5Z56VT6 {
    public static O5Z56VT6 eLbhX59K;
    public Boolean eszJ2B0a = null;
    public Boolean aXYSYCVY = null;

    public static synchronized O5Z56VT6 eszJ2B0a() {
        try {
            if (eLbhX59K == null) {
                eLbhX59K = new O5Z56VT6();
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return eLbhX59K;
    }

    public boolean aXYSYCVY(Context context) {
        if (this.aXYSYCVY == null) {
            this.aXYSYCVY = Boolean.valueOf(context.checkCallingOrSelfPermission("android.permission.ACCESS_NETWORK_STATE") == 0);
        }
        if (!this.eszJ2B0a.booleanValue()) {
            Log.isLoggable("FirebaseInstanceId", 3);
        }
        return this.aXYSYCVY.booleanValue();
    }

    public boolean eLbhX59K(Context context) {
        if (this.eszJ2B0a == null) {
            this.eszJ2B0a = Boolean.valueOf(context.checkCallingOrSelfPermission("android.permission.WAKE_LOCK") == 0);
        }
        if (!this.eszJ2B0a.booleanValue()) {
            Log.isLoggable("FirebaseInstanceId", 3);
        }
        return this.eszJ2B0a.booleanValue();
    }
}
