package V;

import M.RFQ3AA8;
import android.content.Context;
import android.content.SharedPreferences;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.os.Bundle;
import com.google.android.exoplayer2.WRf.SMGb;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes2.dex */
public class MY3jR {
    public final SharedPreferences aXYSYCVY;
    public final RFQ3AA8 eLbhX59K;
    public final Context eszJ2B0a;
    public boolean zDWsfFRp;

    public MY3jR(Context context, String str, RFQ3AA8 rfq3aa8) {
        Context contextEszJ2B0a = eszJ2B0a(context);
        this.eszJ2B0a = contextEszJ2B0a;
        this.aXYSYCVY = contextEszJ2B0a.getSharedPreferences("com.google.firebase.common.prefs:" + str, 0);
        this.eLbhX59K = rfq3aa8;
        this.zDWsfFRp = eLbhX59K();
    }

    public static Context eszJ2B0a(Context context) {
        return fc6oya3h.RFQ3AA8.aXYSYCVY(context);
    }

    public synchronized boolean aXYSYCVY() {
        return this.zDWsfFRp;
    }

    public final boolean eLbhX59K() {
        return this.aXYSYCVY.contains("firebase_data_collection_default_enabled") ? this.aXYSYCVY.getBoolean("firebase_data_collection_default_enabled", true) : zDWsfFRp();
    }

    public final boolean zDWsfFRp() {
        ApplicationInfo applicationInfo;
        Bundle bundle;
        String str = SMGb.nlSbqqrrh;
        try {
            PackageManager packageManager = this.eszJ2B0a.getPackageManager();
            if (packageManager == null || (applicationInfo = packageManager.getApplicationInfo(this.eszJ2B0a.getPackageName(), 128)) == null || (bundle = applicationInfo.metaData) == null || !bundle.containsKey(str)) {
                return true;
            }
            return applicationInfo.metaData.getBoolean(str);
        } catch (PackageManager.NameNotFoundException unused) {
            return true;
        }
    }
}
