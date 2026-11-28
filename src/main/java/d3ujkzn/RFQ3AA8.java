package d3ujkzn;

import an89d.U080F;
import android.app.AppOpsManager;
import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageInfo;
import android.os.Binder;
import android.os.Process;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public class RFQ3AA8 {
    public final Context eszJ2B0a;

    public RFQ3AA8(Context context) {
        this.eszJ2B0a = context;
    }

    public int aXYSYCVY(String str, String str2) {
        return this.eszJ2B0a.getPackageManager().checkPermission(str, str2);
    }

    public final boolean dUI84(int i10, String str) {
        try {
            AppOpsManager appOpsManager = (AppOpsManager) this.eszJ2B0a.getSystemService("appops");
            if (appOpsManager == null) {
                throw new NullPointerException("context.getSystemService(Context.APP_OPS_SERVICE) is null");
            }
            appOpsManager.checkPackage(i10, str);
            return true;
        } catch (SecurityException unused) {
            return false;
        }
    }

    public ApplicationInfo eLbhX59K(String str, int i10) {
        return this.eszJ2B0a.getPackageManager().getApplicationInfo(str, i10);
    }

    public int eszJ2B0a(String str) {
        return this.eszJ2B0a.checkCallingOrSelfPermission(str);
    }

    public PackageInfo ivfTYNl(String str, int i10) {
        return this.eszJ2B0a.getPackageManager().getPackageInfo(str, i10);
    }

    public boolean osx7Pl0E() {
        if (Binder.getCallingUid() == Process.myUid()) {
            return MY3jR.eszJ2B0a(this.eszJ2B0a);
        }
        if (!U080F.zPJpxWz()) {
            return false;
        }
        Context context = this.eszJ2B0a;
        String nameForUid = context.getPackageManager().getNameForUid(Binder.getCallingUid());
        if (nameForUid != null) {
            return context.getPackageManager().isInstantApp(nameForUid);
        }
        return false;
    }

    public CharSequence zDWsfFRp(String str) {
        Context context = this.eszJ2B0a;
        return context.getPackageManager().getApplicationLabel(context.getPackageManager().getApplicationInfo(str, 0));
    }
}
