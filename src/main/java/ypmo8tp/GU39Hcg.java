package ypmo8tp;

import android.app.AppOpsManager;
import android.content.Context;
import android.os.Binder;
import android.os.Build;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public abstract class GU39Hcg {

    /* JADX INFO: compiled from: Obfuscated */
    public static class AAnYcst {
        public static String aXYSYCVY(Context context) {
            return context.getOpPackageName();
        }

        public static AppOpsManager eLbhX59K(Context context) {
            return (AppOpsManager) context.getSystemService(AppOpsManager.class);
        }

        public static int eszJ2B0a(AppOpsManager appOpsManager, String str, int i10, String str2) {
            if (appOpsManager == null) {
                return 1;
            }
            return appOpsManager.checkOpNoThrow(str, i10, str2);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static class MY3jR {
        public static int aXYSYCVY(AppOpsManager appOpsManager, String str, String str2) {
            return appOpsManager.noteProxyOpNoThrow(str, str2);
        }

        public static String eLbhX59K(String str) {
            return AppOpsManager.permissionToOp(str);
        }

        public static Object eszJ2B0a(Context context, Class cls) {
            return context.getSystemService(cls);
        }
    }

    public static int aXYSYCVY(Context context, String str, String str2) {
        return MY3jR.aXYSYCVY((AppOpsManager) MY3jR.eszJ2B0a(context, AppOpsManager.class), str, str2);
    }

    public static String eLbhX59K(String str) {
        return MY3jR.eLbhX59K(str);
    }

    public static int eszJ2B0a(Context context, int i10, String str, String str2) {
        if (Build.VERSION.SDK_INT < 29) {
            return aXYSYCVY(context, str, str2);
        }
        AppOpsManager appOpsManagerELbhX59K = AAnYcst.eLbhX59K(context);
        int iEszJ2B0a = AAnYcst.eszJ2B0a(appOpsManagerELbhX59K, str, Binder.getCallingUid(), str2);
        return iEszJ2B0a != 0 ? iEszJ2B0a : AAnYcst.eszJ2B0a(appOpsManagerELbhX59K, str, i10, AAnYcst.aXYSYCVY(context));
    }
}
