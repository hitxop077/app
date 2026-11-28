package an89d;

import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public abstract class N1vNRFSd {
    public static boolean aXYSYCVY() {
        return false;
    }

    public static PackageInfo eszJ2B0a(Context context, String str) {
        try {
            return d3ujkzn.LNd998w.eszJ2B0a(context).ivfTYNl(str, 128);
        } catch (PackageManager.NameNotFoundException unused) {
            return null;
        }
    }
}
