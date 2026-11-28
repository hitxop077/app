package r0kc3;

import android.content.Context;
import android.content.SharedPreferences;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public abstract class XbU7b {
    public static SharedPreferences eszJ2B0a;

    public static SharedPreferences eszJ2B0a(Context context) {
        SharedPreferences sharedPreferences;
        synchronized (SharedPreferences.class) {
            try {
                if (eszJ2B0a == null) {
                    eszJ2B0a = (SharedPreferences) rm5okpa.LNd998w.eszJ2B0a(new N1vNRFSd(context));
                }
                sharedPreferences = eszJ2B0a;
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return sharedPreferences;
    }
}
