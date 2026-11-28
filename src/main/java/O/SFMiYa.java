package O;

import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import java.util.List;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public class SFMiYa {
    public String aXYSYCVY;
    public String eLbhX59K;
    public final Context eszJ2B0a;
    public int ivfTYNl = 0;
    public int zDWsfFRp;

    public SFMiYa(Context context) {
        this.eszJ2B0a = context;
    }

    public static String eLbhX59K(p183g.W7Cnq5 w7Cnq5) {
        String strZDWsfFRp = w7Cnq5.rJCQt16().zDWsfFRp();
        if (strZDWsfFRp != null) {
            return strZDWsfFRp;
        }
        String strELbhX59K = w7Cnq5.rJCQt16().eLbhX59K();
        if (!strELbhX59K.startsWith("1:")) {
            return strELbhX59K;
        }
        String[] strArrSplit = strELbhX59K.split(p497q7.SFMiYa.COLON);
        if (strArrSplit.length < 2) {
            return null;
        }
        String str = strArrSplit[1];
        if (str.isEmpty()) {
            return null;
        }
        return str;
    }

    public synchronized String aXYSYCVY() {
        try {
            if (this.eLbhX59K == null) {
                oZ7qYn();
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return this.eLbhX59K;
    }

    public boolean dUI84() {
        return ivfTYNl() != 0;
    }

    public synchronized String eszJ2B0a() {
        try {
            if (this.aXYSYCVY == null) {
                oZ7qYn();
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return this.aXYSYCVY;
    }

    public synchronized int ivfTYNl() {
        int i10 = this.ivfTYNl;
        if (i10 != 0) {
            return i10;
        }
        PackageManager packageManager = this.eszJ2B0a.getPackageManager();
        if (packageManager.checkPermission("com.google.android.c2dm.permission.SEND", "com.google.android.gms") == -1) {
            return 0;
        }
        int i11 = 1;
        if (!an89d.U080F.zPJpxWz()) {
            Intent intent = new Intent("com.google.android.c2dm.intent.REGISTER");
            intent.setPackage("com.google.android.gms");
            List<ResolveInfo> listQueryIntentServices = packageManager.queryIntentServices(intent, 0);
            if (listQueryIntentServices != null && listQueryIntentServices.size() > 0) {
                this.ivfTYNl = 1;
                return 1;
            }
        }
        Intent intent2 = new Intent("com.google.iid.TOKEN_REQUEST");
        intent2.setPackage("com.google.android.gms");
        List<ResolveInfo> listQueryBroadcastReceivers = packageManager.queryBroadcastReceivers(intent2, 0);
        if (listQueryBroadcastReceivers != null && listQueryBroadcastReceivers.size() > 0) {
            this.ivfTYNl = 2;
            return 2;
        }
        if (an89d.U080F.zPJpxWz()) {
            this.ivfTYNl = 2;
            i11 = 2;
        } else {
            this.ivfTYNl = 1;
        }
        return i11;
    }

    public final synchronized void oZ7qYn() {
        PackageInfo packageInfoOsx7Pl0E = osx7Pl0E(this.eszJ2B0a.getPackageName());
        if (packageInfoOsx7Pl0E != null) {
            this.aXYSYCVY = Integer.toString(packageInfoOsx7Pl0E.versionCode);
            this.eLbhX59K = packageInfoOsx7Pl0E.versionName;
        }
    }

    public final PackageInfo osx7Pl0E(String str) {
        try {
            return this.eszJ2B0a.getPackageManager().getPackageInfo(str, 0);
        } catch (PackageManager.NameNotFoundException e10) {
            new StringBuilder(String.valueOf(e10).length() + 23);
            return null;
        }
    }

    public synchronized int zDWsfFRp() {
        PackageInfo packageInfoOsx7Pl0E;
        try {
            if (this.zDWsfFRp == 0 && (packageInfoOsx7Pl0E = osx7Pl0E("com.google.android.gms")) != null) {
                this.zDWsfFRp = packageInfoOsx7Pl0E.versionCode;
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return this.zDWsfFRp;
    }
}
