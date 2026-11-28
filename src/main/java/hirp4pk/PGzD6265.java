package hirp4pk;

import android.content.Context;
import android.content.SharedPreferences;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public class PGzD6265 {
    public final SharedPreferences eszJ2B0a;

    public PGzD6265(Context context) {
        this.eszJ2B0a = context.getSharedPreferences("TrustedWebActivityLauncherPrefs", 0);
    }

    public void aXYSYCVY(String str) {
        this.eszJ2B0a.edit().putString("KEY_PROVIDER_PACKAGE", str).apply();
    }

    public String eszJ2B0a() {
        return this.eszJ2B0a.getString("KEY_PROVIDER_PACKAGE", null);
    }
}
