package androidx.fragment.app;

import java.lang.reflect.InvocationTargetException;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public abstract class Jg4Z0Io9 {
    public static final androidx.collection.ZQB7k eszJ2B0a = new androidx.collection.ZQB7k();

    public static boolean aXYSYCVY(ClassLoader classLoader, String str) {
        try {
            return Fragment.class.isAssignableFrom(eLbhX59K(classLoader, str));
        } catch (ClassNotFoundException unused) {
            return false;
        }
    }

    public static Class eLbhX59K(ClassLoader classLoader, String str) throws ClassNotFoundException {
        androidx.collection.ZQB7k zQB7k = eszJ2B0a;
        androidx.collection.ZQB7k zQB7k2 = (androidx.collection.ZQB7k) zQB7k.get(classLoader);
        if (zQB7k2 == null) {
            zQB7k2 = new androidx.collection.ZQB7k();
            zQB7k.put(classLoader, zQB7k2);
        }
        Class cls = (Class) zQB7k2.get(str);
        if (cls != null) {
            return cls;
        }
        Class<?> cls2 = Class.forName(str, false, classLoader);
        zQB7k2.put(str, cls2);
        return cls2;
    }

    public static Class zDWsfFRp(ClassLoader classLoader, String str) {
        try {
            return eLbhX59K(classLoader, str);
        } catch (ClassCastException e10) {
            throw new Fragment.Bv3FS("Unable to instantiate fragment " + str + ": make sure class is a valid subclass of Fragment", e10);
        } catch (ClassNotFoundException e11) {
            throw new Fragment.Bv3FS("Unable to instantiate fragment " + str + ": make sure class name exists", e11);
        }
    }

    public Fragment eszJ2B0a(ClassLoader classLoader, String str) {
        try {
            return (Fragment) zDWsfFRp(classLoader, str).getConstructor(null).newInstance(null);
        } catch (IllegalAccessException e10) {
            throw new Fragment.Bv3FS("Unable to instantiate fragment " + str + ": make sure class name exists, is public, and has an empty constructor that is public", e10);
        } catch (InstantiationException e11) {
            throw new Fragment.Bv3FS("Unable to instantiate fragment " + str + ": make sure class name exists, is public, and has an empty constructor that is public", e11);
        } catch (NoSuchMethodException e12) {
            throw new Fragment.Bv3FS("Unable to instantiate fragment " + str + ": could not find Fragment constructor", e12);
        } catch (InvocationTargetException e13) {
            throw new Fragment.Bv3FS("Unable to instantiate fragment " + str + ": calling Fragment constructor caused an exception", e13);
        }
    }
}
