package p096d2;

import android.content.Context;
import android.os.Build;
import fc6oya3h.RFQ3AA8;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class MY3jR {
    public static final MY3jR eszJ2B0a = new MY3jR();

    public final boolean aXYSYCVY(Context context) {
        return context != null && RFQ3AA8.eszJ2B0a(context, "android.permission.ACCESS_FINE_LOCATION") == 0 && RFQ3AA8.eszJ2B0a(context, "android.permission.ACCESS_COARSE_LOCATION") == 0;
    }

    public final boolean eszJ2B0a(Context context) {
        if (context == null) {
            return false;
        }
        if (Build.VERSION.SDK_INT < 29) {
            return aXYSYCVY(context);
        }
        return RFQ3AA8.eszJ2B0a(context, "android.permission.ACCESS_BACKGROUND_LOCATION") == 0;
    }
}
