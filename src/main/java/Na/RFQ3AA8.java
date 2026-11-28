package Na;

import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import sun.misc.Unsafe;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public abstract class RFQ3AA8 {
    public static final Unsafe eLbhX59K = aXYSYCVY();
    public static final boolean eszJ2B0a = zDWsfFRp();
    public static final boolean aXYSYCVY = eLbhX59K();

    public static Unsafe aXYSYCVY() {
        try {
            try {
                Field declaredField = Unsafe.class.getDeclaredField("theUnsafe");
                declaredField.setAccessible(true);
                return (Unsafe) declaredField.get(null);
            } catch (Exception unused) {
                Constructor declaredConstructor = Unsafe.class.getDeclaredConstructor(null);
                declaredConstructor.setAccessible(true);
                return (Unsafe) declaredConstructor.newInstance(null);
            }
        } catch (Exception e10) {
            throw new RuntimeException(e10);
        }
    }

    public static boolean eLbhX59K() {
        try {
            Class cls = Long.TYPE;
            Unsafe.class.getMethod("getAndAddLong", Object.class, cls, cls);
            return true;
        } catch (Exception unused) {
            return false;
        }
    }

    public static long eszJ2B0a(Class cls, String str) {
        try {
            return eLbhX59K.objectFieldOffset(cls.getDeclaredField(str));
        } catch (NoSuchFieldException e10) {
            throw new RuntimeException(e10);
        }
    }

    public static boolean zDWsfFRp() {
        try {
            Unsafe.class.getMethod("getAndSetObject", Object.class, Long.TYPE, Object.class);
            return true;
        } catch (Exception unused) {
            return false;
        }
    }
}
