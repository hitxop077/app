package f5zilcb;

import android.content.Context;
import android.content.pm.PackageManager;
import android.os.Bundle;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public abstract class Kuh1mAB7 {
    public static boolean aXYSYCVY;
    public static String eLbhX59K;
    public static final Object eszJ2B0a = new Object();
    public static int zDWsfFRp;

    public static void aXYSYCVY(Context context) {
        synchronized (eszJ2B0a) {
            try {
                if (aXYSYCVY) {
                    return;
                }
                aXYSYCVY = true;
                try {
                    Bundle bundle = d3ujkzn.LNd998w.eszJ2B0a(context).eLbhX59K(context.getPackageName(), 128).metaData;
                    if (bundle == null) {
                        return;
                    }
                    eLbhX59K = bundle.getString("com.google.app.id");
                    zDWsfFRp = bundle.getInt("com.google.android.gms.version");
                } catch (PackageManager.NameNotFoundException unused) {
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public static int eszJ2B0a(Context context) {
        aXYSYCVY(context);
        return zDWsfFRp;
    }
}
