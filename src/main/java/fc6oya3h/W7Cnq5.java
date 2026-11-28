package fc6oya3h;

import android.content.Context;
import android.os.Process;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public abstract class W7Cnq5 {
    public static int aXYSYCVY(Context context, String str) {
        return eszJ2B0a(context, str, Process.myPid(), Process.myUid(), context.getPackageName());
    }

    public static int eszJ2B0a(Context context, String str, int i10, int i11, String str2) {
        if (context.checkPermission(str, i10, i11) == -1) {
            return -1;
        }
        String strELbhX59K = ypmo8tp.GU39Hcg.eLbhX59K(str);
        if (strELbhX59K == null) {
            return 0;
        }
        if (str2 == null) {
            String[] packagesForUid = context.getPackageManager().getPackagesForUid(i11);
            if (packagesForUid == null || packagesForUid.length <= 0) {
                return -1;
            }
            str2 = packagesForUid[0];
        }
        return ((Process.myUid() != i11 || !wodoxfe.LNd998w.eszJ2B0a(context.getPackageName(), str2)) ? ypmo8tp.GU39Hcg.aXYSYCVY(context, strELbhX59K, str2) : ypmo8tp.GU39Hcg.eszJ2B0a(context, i11, strELbhX59K, str2)) == 0 ? 0 : -2;
    }
}
