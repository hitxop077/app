package com.google.common.base;

import java.lang.reflect.Array;
import java.util.Arrays;
import java.util.Collection;
import java.util.Map;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public abstract class Lx1jI {

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst {
        public final C0866AAnYcst aXYSYCVY;
        public C0866AAnYcst eLbhX59K;
        public final String eszJ2B0a;
        public boolean ivfTYNl;
        public boolean zDWsfFRp;

        /* JADX INFO: renamed from: com.google.common.base.Lx1jI$AAnYcst$AAnYcst, reason: collision with other inner class name */
        /* JADX INFO: compiled from: Obfuscated */
        public static class C0866AAnYcst {
            public Object aXYSYCVY;
            public C0866AAnYcst eLbhX59K;
            public String eszJ2B0a;
        }

        /* JADX INFO: compiled from: Obfuscated */
        public static final class MY3jR extends C0866AAnYcst {
            public MY3jR() {
            }
        }

        public static boolean rjljd6i(Object obj) {
            if (obj instanceof CharSequence) {
                return ((CharSequence) obj).length() == 0;
            }
            if (obj instanceof Collection) {
                return ((Collection) obj).isEmpty();
            }
            if (obj instanceof Map) {
                return ((Map) obj).isEmpty();
            }
            if (obj instanceof U080F) {
                return !((U080F) obj).isPresent();
            }
            return obj.getClass().isArray() && Array.getLength(obj) == 0;
        }

        public AAnYcst aXYSYCVY(String str, Object obj) {
            return ivfTYNl(str, obj);
        }

        public final AAnYcst dUI84(String str, Object obj) {
            MY3jR mY3jROsx7Pl0E = osx7Pl0E();
            mY3jROsx7Pl0E.aXYSYCVY = obj;
            mY3jROsx7Pl0E.eszJ2B0a = (String) O5Z56VT6.uYRSwDm(str);
            return this;
        }

        public final C0866AAnYcst eLbhX59K() {
            C0866AAnYcst c0866AAnYcst = new C0866AAnYcst();
            this.eLbhX59K.eLbhX59K = c0866AAnYcst;
            this.eLbhX59K = c0866AAnYcst;
            return c0866AAnYcst;
        }

        public AAnYcst eszJ2B0a(String str, int i10) {
            return dUI84(str, String.valueOf(i10));
        }

        public final AAnYcst ivfTYNl(String str, Object obj) {
            C0866AAnYcst c0866AAnYcstELbhX59K = eLbhX59K();
            c0866AAnYcstELbhX59K.aXYSYCVY = obj;
            c0866AAnYcstELbhX59K.eszJ2B0a = (String) O5Z56VT6.uYRSwDm(str);
            return this;
        }

        public AAnYcst oZ7qYn(Object obj) {
            return zDWsfFRp(obj);
        }

        public final MY3jR osx7Pl0E() {
            MY3jR mY3jR = new MY3jR();
            this.eLbhX59K.eLbhX59K = mY3jR;
            this.eLbhX59K = mY3jR;
            return mY3jR;
        }

        /* JADX WARN: Code duplicated, block: B:12:0x0030  */
        /* JADX WARN: Code duplicated, block: B:14:0x0037  */
        /* JADX WARN: Code duplicated, block: B:16:0x0041  */
        /* JADX WARN: Code duplicated, block: B:19:0x005d  */
        public String toString() {
            String str;
            boolean z10 = this.zDWsfFRp;
            boolean z11 = this.ivfTYNl;
            StringBuilder sb2 = new StringBuilder(32);
            sb2.append(this.eszJ2B0a);
            sb2.append('{');
            String str2 = "";
            for (C0866AAnYcst c0866AAnYcst = this.aXYSYCVY.eLbhX59K; c0866AAnYcst != null; c0866AAnYcst = c0866AAnYcst.eLbhX59K) {
                Object obj = c0866AAnYcst.aXYSYCVY;
                if (c0866AAnYcst instanceof MY3jR) {
                    sb2.append(str2);
                    str = c0866AAnYcst.eszJ2B0a;
                    if (str != null) {
                        sb2.append(str);
                        sb2.append('=');
                    }
                    if (obj == null && obj.getClass().isArray()) {
                        String strDeepToString = Arrays.deepToString(new Object[]{obj});
                        sb2.append((CharSequence) strDeepToString, 1, strDeepToString.length() - 1);
                    } else {
                        sb2.append(obj);
                    }
                    str2 = ", ";
                } else if (obj == null) {
                    if (!z10) {
                        sb2.append(str2);
                        str = c0866AAnYcst.eszJ2B0a;
                        if (str != null) {
                            sb2.append(str);
                            sb2.append('=');
                        }
                        if (obj == null) {
                            sb2.append(obj);
                        } else {
                            sb2.append(obj);
                        }
                        str2 = ", ";
                    }
                } else if (!z11 || !rjljd6i(obj)) {
                    sb2.append(str2);
                    str = c0866AAnYcst.eszJ2B0a;
                    if (str != null) {
                        sb2.append(str);
                        sb2.append('=');
                    }
                    if (obj == null) {
                        sb2.append(obj);
                    } else {
                        sb2.append(obj);
                    }
                    str2 = ", ";
                }
            }
            sb2.append('}');
            return sb2.toString();
        }

        public final AAnYcst zDWsfFRp(Object obj) {
            eLbhX59K().aXYSYCVY = obj;
            return this;
        }

        public AAnYcst(String str) {
            C0866AAnYcst c0866AAnYcst = new C0866AAnYcst();
            this.aXYSYCVY = c0866AAnYcst;
            this.eLbhX59K = c0866AAnYcst;
            this.zDWsfFRp = false;
            this.ivfTYNl = false;
            this.eszJ2B0a = (String) O5Z56VT6.uYRSwDm(str);
        }
    }

    public static AAnYcst aXYSYCVY(Object obj) {
        return new AAnYcst(obj.getClass().getSimpleName());
    }

    public static Object eszJ2B0a(Object obj, Object obj2) {
        if (obj != null) {
            return obj;
        }
        if (obj2 != null) {
            return obj2;
        }
        throw new NullPointerException("Both parameters are null");
    }
}
