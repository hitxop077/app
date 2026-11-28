package hirp4pk;

import android.content.Context;
import android.content.pm.PackageManager;
import android.widget.Toast;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public abstract class RFQ3AA8 {
    public static void aXYSYCVY(Context context, String str) {
        if (MY3jR.aXYSYCVY.contains(str) && eszJ2B0a(context.getPackageManager(), str)) {
            eLbhX59K(context, "string/update_chrome_toast");
        }
    }

    public static void eLbhX59K(Context context, String str) {
        int identifier = context.getResources().getIdentifier(str, null, context.getPackageName());
        if (identifier == 0) {
            return;
        }
        Toast.makeText(context, identifier, 1).show();
    }

    public static boolean eszJ2B0a(PackageManager packageManager, String str) {
        int iAXYSYCVY = MY3jR.aXYSYCVY(packageManager, str);
        return iAXYSYCVY != 0 && iAXYSYCVY < 362600000;
    }
}
