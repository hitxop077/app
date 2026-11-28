package an89d;

import android.content.Context;
import android.content.pm.PackageManager;
import android.util.Log;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public abstract class O5Z56VT6 {
    public static boolean aXYSYCVY(Context context, int i10, String str) {
        return d3ujkzn.LNd998w.eszJ2B0a(context).dUI84(i10, str);
    }

    public static boolean eszJ2B0a(Context context, int i10) {
        if (!aXYSYCVY(context, i10, "com.google.android.gms")) {
            return false;
        }
        try {
            return uchv3v.Bv3FS.eszJ2B0a(context).aXYSYCVY(context.getPackageManager().getPackageInfo("com.google.android.gms", 64));
        } catch (PackageManager.NameNotFoundException unused) {
            Log.isLoggable("UidVerifier", 3);
            return false;
        }
    }
}
