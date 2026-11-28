package ypmo8tp;

import android.app.LocaleManager;
import android.content.Context;
import android.os.Build;
import android.os.LocaleList;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public abstract class U080F {

    /* JADX INFO: compiled from: Obfuscated */
    public static class MY3jR {
        public static LocaleList eszJ2B0a(Object obj) {
            return ((LocaleManager) obj).getApplicationLocales();
        }
    }

    public static Object aXYSYCVY(Context context) {
        return context.getSystemService("locale");
    }

    public static p4g65ppv.JQAVH eszJ2B0a(Context context) {
        if (Build.VERSION.SDK_INT < 33) {
            return p4g65ppv.JQAVH.aXYSYCVY(W7Cnq5.aXYSYCVY(context));
        }
        Object objAXYSYCVY = aXYSYCVY(context);
        return objAXYSYCVY != null ? p4g65ppv.JQAVH.rjljd6i(MY3jR.eszJ2B0a(objAXYSYCVY)) : p4g65ppv.JQAVH.zDWsfFRp();
    }
}
