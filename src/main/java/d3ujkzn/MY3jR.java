package d3ujkzn;

import an89d.U080F;
import android.content.Context;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public abstract class MY3jR {
    public static Boolean aXYSYCVY;
    public static Context eszJ2B0a;

    public static synchronized boolean eszJ2B0a(Context context) {
        Boolean bool;
        Context applicationContext = context.getApplicationContext();
        Context context2 = eszJ2B0a;
        if (context2 != null && (bool = aXYSYCVY) != null && context2 == applicationContext) {
            return bool.booleanValue();
        }
        aXYSYCVY = null;
        if (U080F.zPJpxWz()) {
            aXYSYCVY = Boolean.valueOf(applicationContext.getPackageManager().isInstantApp());
        } else {
            try {
                context.getClassLoader().loadClass("com.google.android.instantapps.supervisor.InstantAppsRuntime");
                aXYSYCVY = Boolean.TRUE;
            } catch (ClassNotFoundException unused) {
                aXYSYCVY = Boolean.FALSE;
            }
        }
        eszJ2B0a = applicationContext;
        return aXYSYCVY.booleanValue();
    }
}
