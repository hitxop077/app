package p269io.netty.util.internal;

import java.lang.reflect.AccessibleObject;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public abstract class Jg4Z0Io9 {
    public static Throwable aXYSYCVY(AccessibleObject accessibleObject, boolean z10) {
        if (z10 && !VI3TfJlk.m7KrVcu()) {
            return new UnsupportedOperationException("Reflective setAccessible(true) disabled");
        }
        try {
            accessibleObject.setAccessible(true);
            return null;
        } catch (SecurityException e10) {
            return e10;
        } catch (RuntimeException e11) {
            return eszJ2B0a(e11);
        }
    }

    public static RuntimeException eszJ2B0a(RuntimeException runtimeException) {
        if ("java.lang.reflect.InaccessibleObjectException".equals(runtimeException.getClass().getName())) {
            return runtimeException;
        }
        throw runtimeException;
    }
}
