package org.slf4j.helpers;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
public abstract class Gyx10a {
    public static boolean aXYSYCVY = false;
    public static AAnYcst eszJ2B0a;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst extends SecurityManager {
        public AAnYcst() {
        }

        @Override // java.lang.SecurityManager
        public Class[] getClassContext() {
            return super.getClassContext();
        }
    }

    public static AAnYcst aXYSYCVY() {
        AAnYcst aAnYcst = eszJ2B0a;
        if (aAnYcst != null) {
            return aAnYcst;
        }
        if (aXYSYCVY) {
            return null;
        }
        AAnYcst aAnYcstELbhX59K = eLbhX59K();
        eszJ2B0a = aAnYcstELbhX59K;
        aXYSYCVY = true;
        return aAnYcstELbhX59K;
    }

    public static AAnYcst eLbhX59K() {
        try {
            return new AAnYcst();
        } catch (SecurityException unused) {
            return null;
        }
    }

    public static Class eszJ2B0a() {
        int i10;
        AAnYcst aAnYcstAXYSYCVY = aXYSYCVY();
        if (aAnYcstAXYSYCVY == null) {
            return null;
        }
        Class[] classContext = aAnYcstAXYSYCVY.getClassContext();
        String name = Gyx10a.class.getName();
        int i11 = 0;
        while (i11 < classContext.length && !name.equals(classContext[i11].getName())) {
            i11++;
        }
        if (i11 >= classContext.length || (i10 = i11 + 2) >= classContext.length) {
            throw new IllegalStateException("Failed to find org.slf4j.helpers.Util or its caller in the stack; this should not happen");
        }
        return classContext[i10];
    }

    public static String ivfTYNl(String str) {
        if (str == null) {
            throw new IllegalArgumentException("null input");
        }
        try {
            return System.getProperty(str);
        } catch (SecurityException unused) {
            return null;
        }
    }

    public static boolean zDWsfFRp(String str) {
        String strIvfTYNl = ivfTYNl(str);
        if (strIvfTYNl == null) {
            return false;
        }
        return strIvfTYNl.equalsIgnoreCase("true");
    }
}
