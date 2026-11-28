package eti6s88;

import android.os.Build;
import android.webkit.WebView;
import java.lang.reflect.InvocationHandler;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import org.chromium.support_lib_boundary.WebViewProviderFactoryBoundaryInterface;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public abstract class U080F {

    /* JADX INFO: compiled from: Obfuscated */
    public static class MY3jR {
        public static final Gyx10a eszJ2B0a = U080F.eszJ2B0a();
    }

    public static InvocationHandler aXYSYCVY() {
        return (InvocationHandler) Class.forName("org.chromium.support_lib_glue.SupportLibReflectionUtil", false, zDWsfFRp()).getDeclaredMethod("createWebViewProviderFactory", null).invoke(null, null);
    }

    public static Gyx10a eLbhX59K() {
        return MY3jR.eszJ2B0a;
    }

    public static Gyx10a eszJ2B0a() {
        try {
            return new NUIvmoc((WebViewProviderFactoryBoundaryInterface) Ht.MY3jR.eszJ2B0a(WebViewProviderFactoryBoundaryInterface.class, aXYSYCVY()));
        } catch (ClassNotFoundException unused) {
            return new W7Cnq5();
        } catch (IllegalAccessException | NoSuchMethodException | InvocationTargetException e10) {
            throw new RuntimeException(e10);
        }
    }

    public static Object ivfTYNl() {
        try {
            Method declaredMethod = WebView.class.getDeclaredMethod("getFactory", null);
            declaredMethod.setAccessible(true);
            return declaredMethod.invoke(null, null);
        } catch (IllegalAccessException | NoSuchMethodException | InvocationTargetException e10) {
            throw new RuntimeException(e10);
        }
    }

    public static ClassLoader zDWsfFRp() {
        return Build.VERSION.SDK_INT >= 28 ? N1vNRFSd.eszJ2B0a() : ivfTYNl().getClass().getClassLoader();
    }
}
