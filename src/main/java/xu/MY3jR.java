package xu;

import android.content.Context;
import android.content.pm.PackageInfo;
import kotlin.jvm.internal.Intrinsics;
import tf9n8a5.O4Wup9pT;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
public final class MY3jR {
    public final LNd998w aXYSYCVY;
    public final Context eszJ2B0a;

    public MY3jR(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.eszJ2B0a = context;
        this.aXYSYCVY = new LNd998w();
    }

    public static final String eszJ2B0a(MY3jR mY3jR, PackageInfo packageInfo) {
        mY3jR.getClass();
        O4Wup9pT o4Wup9pT = O4Wup9pT.eszJ2B0a;
        Context context = mY3jR.eszJ2B0a;
        String packageName = packageInfo.packageName;
        Intrinsics.checkNotNullExpressionValue(packageName, "packageName");
        String strZDWsfFRp = O4Wup9pT.zDWsfFRp(context, packageName, packageInfo.applicationInfo, Long.valueOf(packageInfo.lastUpdateTime));
        if (strZDWsfFRp != null) {
            return strZDWsfFRp;
        }
        String packageName2 = packageInfo.packageName;
        Intrinsics.checkNotNullExpressionValue(packageName2, "packageName");
        return packageName2;
    }
}
