package androidx.appcompat.app;

import android.content.res.Resources;
import android.os.Build;
import android.util.LongSparseArray;
import java.lang.reflect.Field;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public abstract class JmXmcSi {
    public static boolean aXYSYCVY;
    public static Field dUI84;
    public static Class eLbhX59K;
    public static Field eszJ2B0a;
    public static Field ivfTYNl;
    public static boolean oZ7qYn;
    public static boolean osx7Pl0E;
    public static boolean zDWsfFRp;

    public static void aXYSYCVY(Resources resources) {
        Object obj;
        if (!oZ7qYn) {
            try {
                Field declaredField = Resources.class.getDeclaredField("mResourcesImpl");
                dUI84 = declaredField;
                declaredField.setAccessible(true);
            } catch (NoSuchFieldException unused) {
            }
            oZ7qYn = true;
        }
        Field field = dUI84;
        if (field == null) {
            return;
        }
        Object obj2 = null;
        try {
            obj = field.get(resources);
        } catch (IllegalAccessException unused2) {
            obj = null;
        }
        if (obj == null) {
            return;
        }
        if (!aXYSYCVY) {
            try {
                Field declaredField2 = obj.getClass().getDeclaredField("mDrawableCache");
                eszJ2B0a = declaredField2;
                declaredField2.setAccessible(true);
            } catch (NoSuchFieldException unused3) {
            }
            aXYSYCVY = true;
        }
        Field field2 = eszJ2B0a;
        if (field2 != null) {
            try {
                obj2 = field2.get(obj);
            } catch (IllegalAccessException unused4) {
            }
        }
        if (obj2 != null) {
            eLbhX59K(obj2);
        }
    }

    public static void eLbhX59K(Object obj) {
        LongSparseArray longSparseArray;
        if (!zDWsfFRp) {
            try {
                eLbhX59K = Class.forName("android.content.res.ThemedResourceCache");
            } catch (ClassNotFoundException unused) {
            }
            zDWsfFRp = true;
        }
        Class cls = eLbhX59K;
        if (cls == null) {
            return;
        }
        if (!osx7Pl0E) {
            try {
                Field declaredField = cls.getDeclaredField("mUnthemedEntries");
                ivfTYNl = declaredField;
                declaredField.setAccessible(true);
            } catch (NoSuchFieldException unused2) {
            }
            osx7Pl0E = true;
        }
        Field field = ivfTYNl;
        if (field == null) {
            return;
        }
        try {
            longSparseArray = (LongSparseArray) field.get(obj);
        } catch (IllegalAccessException unused3) {
            longSparseArray = null;
        }
        if (longSparseArray != null) {
            longSparseArray.clear();
        }
    }

    public static void eszJ2B0a(Resources resources) {
        if (Build.VERSION.SDK_INT >= 28) {
            return;
        }
        aXYSYCVY(resources);
    }
}
