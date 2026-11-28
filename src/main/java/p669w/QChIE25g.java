package p669w;

import android.content.Context;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public class QChIE25g {
    public String eszJ2B0a;

    public static String aXYSYCVY(Context context) {
        String installerPackageName = context.getPackageManager().getInstallerPackageName(context.getPackageName());
        return installerPackageName == null ? "" : installerPackageName;
    }

    public synchronized String eszJ2B0a(Context context) {
        try {
            if (this.eszJ2B0a == null) {
                this.eszJ2B0a = aXYSYCVY(context);
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return "".equals(this.eszJ2B0a) ? null : this.eszJ2B0a;
    }
}
