package iwt6f;

import android.content.Context;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.Arrays;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class VVpVRy {
    public static final VVpVRy eszJ2B0a = new VVpVRy();

    public static final Class aXYSYCVY(Context context, String className) {
        if (btgy23u.MY3jR.zDWsfFRp(VVpVRy.class)) {
            return null;
        }
        try {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(className, "className");
            try {
                return context.getClassLoader().loadClass(className);
            } catch (ClassNotFoundException unused) {
                return null;
            }
        } catch (Throwable th2) {
            btgy23u.MY3jR.aXYSYCVY(th2, VVpVRy.class);
            return null;
        }
    }

    public static final Method eLbhX59K(Class clazz, String methodName, Class... args) {
        if (btgy23u.MY3jR.zDWsfFRp(VVpVRy.class)) {
            return null;
        }
        try {
            Intrinsics.checkNotNullParameter(clazz, "clazz");
            Intrinsics.checkNotNullParameter(methodName, "methodName");
            Intrinsics.checkNotNullParameter(args, "args");
            try {
                return clazz.getDeclaredMethod(methodName, (Class[]) Arrays.copyOf(args, args.length));
            } catch (NoSuchMethodException unused) {
                return null;
            }
        } catch (Throwable th2) {
            btgy23u.MY3jR.aXYSYCVY(th2, VVpVRy.class);
            return null;
        }
    }

    public static final Class eszJ2B0a(String className) {
        if (btgy23u.MY3jR.zDWsfFRp(VVpVRy.class)) {
            return null;
        }
        try {
            Intrinsics.checkNotNullParameter(className, "className");
            try {
                return Class.forName(className);
            } catch (ClassNotFoundException unused) {
                return null;
            }
        } catch (Throwable th2) {
            btgy23u.MY3jR.aXYSYCVY(th2, VVpVRy.class);
            return null;
        }
    }

    public static final Object ivfTYNl(Class clazz, Method method, Object obj, Object... args) {
        if (btgy23u.MY3jR.zDWsfFRp(VVpVRy.class)) {
            return null;
        }
        try {
            Intrinsics.checkNotNullParameter(clazz, "clazz");
            Intrinsics.checkNotNullParameter(method, "method");
            Intrinsics.checkNotNullParameter(args, "args");
            if (obj != null) {
                obj = clazz.cast(obj);
            }
            try {
                return method.invoke(obj, Arrays.copyOf(args, args.length));
            } catch (IllegalAccessException | InvocationTargetException unused) {
                return null;
            }
        } catch (Throwable th2) {
            btgy23u.MY3jR.aXYSYCVY(th2, VVpVRy.class);
            return null;
        }
    }

    public static final Method zDWsfFRp(Class clazz, String methodName, Class... args) {
        if (btgy23u.MY3jR.zDWsfFRp(VVpVRy.class)) {
            return null;
        }
        try {
            Intrinsics.checkNotNullParameter(clazz, "clazz");
            Intrinsics.checkNotNullParameter(methodName, "methodName");
            Intrinsics.checkNotNullParameter(args, "args");
            try {
                return clazz.getMethod(methodName, (Class[]) Arrays.copyOf(args, args.length));
            } catch (NoSuchMethodException unused) {
                return null;
            }
        } catch (Throwable th2) {
            btgy23u.MY3jR.aXYSYCVY(th2, VVpVRy.class);
            return null;
        }
    }
}
