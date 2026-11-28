package androidx.compose.ui.graphics;

import android.graphics.Canvas;
import android.os.Build;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class Ctz0A {
    public static Method aXYSYCVY;
    public static Method eLbhX59K;
    public static final Ctz0A eszJ2B0a = new Ctz0A();
    public static boolean zDWsfFRp;

    public final void eszJ2B0a(Canvas canvas, boolean z10) {
        Method method;
        int i10 = Build.VERSION.SDK_INT;
        if (i10 >= 29) {
            HUwff.eszJ2B0a.eszJ2B0a(canvas, z10);
            return;
        }
        if (!zDWsfFRp) {
            try {
                if (i10 == 28) {
                    Method declaredMethod = Class.class.getDeclaredMethod("getDeclaredMethod", String.class, new Class[0].getClass());
                    aXYSYCVY = (Method) declaredMethod.invoke(Canvas.class, "insertReorderBarrier", new Class[0]);
                    eLbhX59K = (Method) declaredMethod.invoke(Canvas.class, "insertInorderBarrier", new Class[0]);
                } else {
                    aXYSYCVY = Canvas.class.getDeclaredMethod("insertReorderBarrier", null);
                    eLbhX59K = Canvas.class.getDeclaredMethod("insertInorderBarrier", null);
                }
                Method method2 = aXYSYCVY;
                if (method2 != null) {
                    method2.setAccessible(true);
                }
                Method method3 = eLbhX59K;
                if (method3 != null) {
                    method3.setAccessible(true);
                }
            } catch (IllegalAccessException | NoSuchMethodException | InvocationTargetException unused) {
            }
            zDWsfFRp = true;
        }
        if (z10) {
            try {
                Method method4 = aXYSYCVY;
                if (method4 != null) {
                    Intrinsics.checkNotNull(method4);
                    method4.invoke(canvas, null);
                }
            } catch (IllegalAccessException | InvocationTargetException unused2) {
                return;
            }
        }
        if (z10 || (method = eLbhX59K) == null) {
            return;
        }
        Intrinsics.checkNotNull(method);
        method.invoke(canvas, null);
    }
}
