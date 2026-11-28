package t3jmd7k;

import android.os.Bundle;
import android.os.IBinder;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public abstract class AAnYcst {
    public static Method aXYSYCVY;
    public static Method eszJ2B0a;

    public static IBinder aXYSYCVY(Bundle bundle, String str) {
        Method method = eszJ2B0a;
        if (method == null) {
            try {
                Method method2 = Bundle.class.getMethod("getIBinder", String.class);
                eszJ2B0a = method2;
                method2.setAccessible(true);
                method = eszJ2B0a;
            } catch (NoSuchMethodException e10) {
                O5Z56VT6.dUI84("BundleUtil", "Failed to retrieve getIBinder method", e10);
                return null;
            }
        }
        try {
            return (IBinder) method.invoke(bundle, str);
        } catch (IllegalAccessException | IllegalArgumentException | InvocationTargetException e11) {
            O5Z56VT6.dUI84("BundleUtil", "Failed to invoke getIBinder via reflection", e11);
            return null;
        }
    }

    public static void eLbhX59K(Bundle bundle, String str, IBinder iBinder) {
        if (YcaGN.eszJ2B0a >= 18) {
            bundle.putBinder(str, iBinder);
        } else {
            zDWsfFRp(bundle, str, iBinder);
        }
    }

    public static IBinder eszJ2B0a(Bundle bundle, String str) {
        return YcaGN.eszJ2B0a >= 18 ? bundle.getBinder(str) : aXYSYCVY(bundle, str);
    }

    public static void zDWsfFRp(Bundle bundle, String str, IBinder iBinder) {
        Method method = aXYSYCVY;
        if (method == null) {
            try {
                Method method2 = Bundle.class.getMethod("putIBinder", String.class, IBinder.class);
                aXYSYCVY = method2;
                method2.setAccessible(true);
                method = aXYSYCVY;
            } catch (NoSuchMethodException e10) {
                O5Z56VT6.dUI84("BundleUtil", "Failed to retrieve putIBinder method", e10);
                return;
            }
        }
        try {
            method.invoke(bundle, str, iBinder);
        } catch (IllegalAccessException | IllegalArgumentException | InvocationTargetException e11) {
            O5Z56VT6.dUI84("BundleUtil", "Failed to invoke putIBinder via reflection", e11);
        }
    }
}
