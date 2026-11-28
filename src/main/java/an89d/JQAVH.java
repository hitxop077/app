package an89d;

import android.content.Context;
import android.content.pm.PackageManager;
import android.os.Build;
import net.one97.paytm.scanner.database.PaytmDbTables$ContactLogColumns;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public abstract class JQAVH {
    public static Boolean aXYSYCVY;
    public static Boolean eLbhX59K;
    public static Boolean eszJ2B0a;
    public static Boolean zDWsfFRp;

    public static boolean aXYSYCVY() {
        int i10 = uchv3v.JQAVH.eszJ2B0a;
        return PaytmDbTables$ContactLogColumns.USER.equals(Build.TYPE);
    }

    public static boolean dUI84(Context context) {
        if (eLbhX59K == null) {
            eLbhX59K = Boolean.valueOf(U080F.zPJpxWz() ? context.getPackageManager().hasSystemFeature("android.hardware.type.embedded") : context.getPackageManager().hasSystemFeature("android.hardware.type.iot"));
        }
        return eLbhX59K.booleanValue();
    }

    public static boolean eLbhX59K(Context context) {
        return ivfTYNl(context.getPackageManager());
    }

    public static boolean eszJ2B0a(Context context) {
        return oZ7qYn(context.getPackageManager());
    }

    public static boolean ivfTYNl(PackageManager packageManager) {
        if (eszJ2B0a == null) {
            eszJ2B0a = Boolean.valueOf(packageManager.hasSystemFeature("android.hardware.type.watch"));
        }
        return eszJ2B0a.booleanValue();
    }

    public static boolean oZ7qYn(PackageManager packageManager) {
        if (zDWsfFRp == null) {
            boolean z10 = false;
            if (U080F.zPJpxWz() && packageManager.hasSystemFeature("android.hardware.type.automotive")) {
                z10 = true;
            }
            zDWsfFRp = Boolean.valueOf(z10);
        }
        return zDWsfFRp.booleanValue();
    }

    public static boolean osx7Pl0E(Context context) {
        if (aXYSYCVY == null) {
            aXYSYCVY = Boolean.valueOf(context.getPackageManager().hasSystemFeature("cn.google"));
        }
        return aXYSYCVY.booleanValue();
    }

    public static boolean zDWsfFRp(Context context) {
        if (eLbhX59K(context) && !U080F.rjljd6i()) {
            return true;
        }
        if (osx7Pl0E(context)) {
            return !U080F.zPJpxWz() || U080F.uTIfLNK0();
        }
        return false;
    }
}
