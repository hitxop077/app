package irvr1b;

import android.app.Application;
import android.content.Context;
import android.content.ContextWrapper;
import android.os.Build;
import java.util.Objects;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public abstract class N1vNRFSd {

    /* JADX INFO: compiled from: Obfuscated */
    public static class AAnYcst {
        public static int aXYSYCVY(Context context) {
            return context.getDeviceId();
        }

        public static Context eszJ2B0a(Context context, int i10) {
            return context.createDeviceContext(i10);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static class MY3jR {
        public static String aXYSYCVY(Context context) {
            return context.getAttributionTag();
        }

        public static Context eszJ2B0a(Context context, String str) {
            return context.createAttributionContext(str);
        }
    }

    public static Application aXYSYCVY(Context context) {
        for (Context contextEszJ2B0a = eszJ2B0a(context); contextEszJ2B0a instanceof ContextWrapper; contextEszJ2B0a = ((ContextWrapper) contextEszJ2B0a).getBaseContext()) {
            if (contextEszJ2B0a instanceof Application) {
                return (Application) contextEszJ2B0a;
            }
        }
        return null;
    }

    public static Context eszJ2B0a(Context context) {
        int iAXYSYCVY;
        Context applicationContext = context.getApplicationContext();
        int i10 = Build.VERSION.SDK_INT;
        if (i10 >= 34 && (iAXYSYCVY = AAnYcst.aXYSYCVY(context)) != AAnYcst.aXYSYCVY(applicationContext)) {
            applicationContext = AAnYcst.eszJ2B0a(applicationContext, iAXYSYCVY);
        }
        if (i10 >= 30) {
            String strAXYSYCVY = MY3jR.aXYSYCVY(context);
            if (!Objects.equals(strAXYSYCVY, MY3jR.aXYSYCVY(applicationContext))) {
                return MY3jR.eszJ2B0a(applicationContext, strAXYSYCVY);
            }
        }
        return applicationContext;
    }
}
