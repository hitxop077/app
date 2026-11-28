package p669w;

import android.content.Context;
import android.content.pm.PackageInfo;
import android.os.Build;
import com.paytm.network.utils.CJRNetworkConstants;
import java.util.List;
import p579t.XbU7b;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public class MY3jR {
    public final String aXYSYCVY;
    public final String dUI84;
    public final List eLbhX59K;
    public final String eszJ2B0a;
    public final String ivfTYNl;
    public final XbU7b oZ7qYn;
    public final String osx7Pl0E;
    public final String zDWsfFRp;

    public MY3jR(String str, String str2, List list, String str3, String str4, String str5, String str6, XbU7b xbU7b) {
        this.eszJ2B0a = str;
        this.aXYSYCVY = str2;
        this.eLbhX59K = list;
        this.zDWsfFRp = str3;
        this.ivfTYNl = str4;
        this.osx7Pl0E = str5;
        this.dUI84 = str6;
        this.oZ7qYn = xbU7b;
    }

    public static String aXYSYCVY(PackageInfo packageInfo) {
        return Build.VERSION.SDK_INT >= 28 ? Long.toString(packageInfo.getLongVersionCode()) : Integer.toString(packageInfo.versionCode);
    }

    public static MY3jR eszJ2B0a(Context context, I1KGSb0S i1KGSb0S, String str, String str2, List list, XbU7b xbU7b) {
        String packageName = context.getPackageName();
        String strDUI84 = i1KGSb0S.dUI84();
        PackageInfo packageInfo = context.getPackageManager().getPackageInfo(packageName, 0);
        String strAXYSYCVY = aXYSYCVY(packageInfo);
        String str3 = packageInfo.versionName;
        if (str3 == null) {
            str3 = CJRNetworkConstants.LOCATION_DEFAULT_VALUE;
        }
        return new MY3jR(str, str2, list, strDUI84, packageName, strAXYSYCVY, str3, xbU7b);
    }
}
