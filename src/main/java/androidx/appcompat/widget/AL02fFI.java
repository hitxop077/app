package androidx.appcompat.widget;

import android.graphics.Insets;
import android.graphics.Rect;
import android.os.Build;
import android.view.View;
import android.view.WindowInsets;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public abstract class AL02fFI {
    public static Method aXYSYCVY;
    public static final boolean eLbhX59K;
    public static boolean eszJ2B0a;

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes7.dex */
    public static class MY3jR {
        public static void eszJ2B0a(View view, Rect rect, Rect rect2) {
            Insets systemWindowInsets = view.computeSystemWindowInsets(new WindowInsets.Builder().setSystemWindowInsets(Insets.of(rect)).build(), rect2).getSystemWindowInsets();
            rect.set(systemWindowInsets.left, systemWindowInsets.top, systemWindowInsets.right, systemWindowInsets.bottom);
        }
    }

    static {
        eLbhX59K = Build.VERSION.SDK_INT >= 27;
    }

    public static boolean aXYSYCVY(View view) {
        return view.getLayoutDirection() == 1;
    }

    public static void eLbhX59K(View view) {
        try {
            Method method = view.getClass().getMethod("makeOptionalFitsSystemWindows", null);
            if (!method.isAccessible()) {
                method.setAccessible(true);
            }
            method.invoke(view, null);
        } catch (IllegalAccessException | NoSuchMethodException | InvocationTargetException unused) {
        }
    }

    public static void eszJ2B0a(View view, Rect rect, Rect rect2) {
        if (Build.VERSION.SDK_INT >= 29) {
            MY3jR.eszJ2B0a(view, rect, rect2);
            return;
        }
        if (!eszJ2B0a) {
            eszJ2B0a = true;
            try {
                Method declaredMethod = View.class.getDeclaredMethod("computeFitSystemWindows", Rect.class, Rect.class);
                aXYSYCVY = declaredMethod;
                if (!declaredMethod.isAccessible()) {
                    aXYSYCVY.setAccessible(true);
                }
            } catch (NoSuchMethodException unused) {
            }
        }
        Method method = aXYSYCVY;
        if (method != null) {
            try {
                method.invoke(view, rect, rect2);
            } catch (Exception unused2) {
            }
        }
    }
}
