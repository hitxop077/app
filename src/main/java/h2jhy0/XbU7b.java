package h2jhy0;

import android.app.KeyguardManager;
import android.content.Context;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public abstract class XbU7b {

    /* JADX INFO: compiled from: Obfuscated */
    public static class MY3jR {
        public static boolean aXYSYCVY(KeyguardManager keyguardManager) {
            return keyguardManager.isDeviceSecure();
        }

        public static KeyguardManager eszJ2B0a(Context context) {
            return (KeyguardManager) context.getSystemService(KeyguardManager.class);
        }
    }

    public static boolean aXYSYCVY(Context context) {
        KeyguardManager keyguardManagerEszJ2B0a = eszJ2B0a(context);
        if (keyguardManagerEszJ2B0a == null) {
            return false;
        }
        return MY3jR.aXYSYCVY(keyguardManagerEszJ2B0a);
    }

    public static KeyguardManager eszJ2B0a(Context context) {
        return MY3jR.eszJ2B0a(context);
    }
}
