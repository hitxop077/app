package p383me;

import fc6oya3h.RFQ3AA8;
import net.one97.paytm.app.CJRJarvisApplication;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public abstract class AAnYcst {
    public static boolean eszJ2B0a() {
        CJRJarvisApplication appContext = CJRJarvisApplication.getAppContext();
        return RFQ3AA8.eszJ2B0a(appContext, "android.permission.ACCESS_FINE_LOCATION") == 0 && RFQ3AA8.eszJ2B0a(appContext, "android.permission.ACCESS_COARSE_LOCATION") == 0;
    }
}
