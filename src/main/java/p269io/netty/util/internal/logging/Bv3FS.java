package p269io.netty.util.internal.logging;

import java.io.PrintStream;
import java.util.HashSet;
import java.util.Set;
import p497q7.SFMiYa;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public abstract class Bv3FS {
    public static void aXYSYCVY(StringBuilder sb2, boolean[] zArr) {
        if (zArr.length == 0) {
            return;
        }
        sb2.append(zArr[0]);
        for (int i10 = 1; i10 < zArr.length; i10++) {
            sb2.append(", ");
            sb2.append(zArr[i10]);
        }
    }

    public static void dUI84(StringBuilder sb2, float[] fArr) {
        if (fArr.length == 0) {
            return;
        }
        sb2.append(fArr[0]);
        for (int i10 = 1; i10 < fArr.length; i10++) {
            sb2.append(", ");
            sb2.append(fArr[i10]);
        }
    }

    public static void eLbhX59K(StringBuilder sb2, byte[] bArr) {
        if (bArr.length == 0) {
            return;
        }
        sb2.append((int) bArr[0]);
        for (int i10 = 1; i10 < bArr.length; i10++) {
            sb2.append(", ");
            sb2.append((int) bArr[i10]);
        }
    }

    public static AAnYcst eszJ2B0a(String str, Object[] objArr) {
        if (objArr == null || objArr.length == 0) {
            return new AAnYcst(str, null);
        }
        int length = objArr.length - 1;
        Object obj = objArr[length];
        Throwable th2 = obj instanceof Throwable ? (Throwable) obj : null;
        if (str == null) {
            return new AAnYcst(null, th2);
        }
        int iIndexOf = str.indexOf("{}");
        if (iIndexOf == -1) {
            return new AAnYcst(str, th2);
        }
        StringBuilder sb2 = new StringBuilder(str.length() + 50);
        int i10 = 0;
        int i11 = 0;
        do {
            boolean z10 = iIndexOf == 0 || str.charAt(iIndexOf + (-1)) != '\\';
            if (z10) {
                sb2.append((CharSequence) str, i10, iIndexOf);
            } else {
                sb2.append((CharSequence) str, i10, iIndexOf - 1);
                z10 = iIndexOf >= 2 && str.charAt(iIndexOf + (-2)) == '\\';
            }
            i10 = iIndexOf + 2;
            if (z10) {
                ivfTYNl(sb2, objArr[i11], null);
                i11++;
                if (i11 <= length) {
                    break;
                }
                break;
            }
            sb2.append("{}");
            iIndexOf = str.indexOf("{}", i10);
        } while (iIndexOf != -1);
        sb2.append((CharSequence) str, i10, str.length());
        return new AAnYcst(sb2.toString(), i11 <= length ? th2 : null);
    }

    public static void ivfTYNl(StringBuilder sb2, Object obj, Set set) {
        if (obj == null) {
            sb2.append(SFMiYa.ORDER_SUMMARY_STATUS_NULL);
            return;
        }
        Class<?> cls = obj.getClass();
        if (!cls.isArray()) {
            if (!Number.class.isAssignableFrom(cls)) {
                uTIfLNK0(sb2, obj);
                return;
            }
            if (cls == Long.class) {
                sb2.append(((Long) obj).longValue());
                return;
            }
            if (cls == Integer.class || cls == Short.class || cls == Byte.class) {
                sb2.append(((Number) obj).intValue());
                return;
            }
            if (cls == Double.class) {
                sb2.append(((Double) obj).doubleValue());
                return;
            } else if (cls == Float.class) {
                sb2.append(((Float) obj).floatValue());
                return;
            } else {
                uTIfLNK0(sb2, obj);
                return;
            }
        }
        sb2.append('[');
        if (cls == boolean[].class) {
            aXYSYCVY(sb2, (boolean[]) obj);
        } else if (cls == byte[].class) {
            eLbhX59K(sb2, (byte[]) obj);
        } else if (cls == char[].class) {
            zDWsfFRp(sb2, (char[]) obj);
        } else if (cls == short[].class) {
            uYRSwDm(sb2, (short[]) obj);
        } else if (cls == int[].class) {
            zPJpxWz(sb2, (int[]) obj);
        } else if (cls == long[].class) {
            qLLw0g(sb2, (long[]) obj);
        } else if (cls == float[].class) {
            dUI84(sb2, (float[]) obj);
        } else if (cls == double[].class) {
            osx7Pl0E(sb2, (double[]) obj);
        } else {
            q1ORKN(sb2, (Object[]) obj, set);
        }
        sb2.append(']');
    }

    public static AAnYcst oZ7qYn(String str, Object obj) {
        return eszJ2B0a(str, new Object[]{obj});
    }

    public static void osx7Pl0E(StringBuilder sb2, double[] dArr) {
        if (dArr.length == 0) {
            return;
        }
        sb2.append(dArr[0]);
        for (int i10 = 1; i10 < dArr.length; i10++) {
            sb2.append(", ");
            sb2.append(dArr[i10]);
        }
    }

    public static void q1ORKN(StringBuilder sb2, Object[] objArr, Set set) {
        if (objArr.length == 0) {
            return;
        }
        if (set == null) {
            set = new HashSet(objArr.length);
        }
        if (!set.add(objArr)) {
            sb2.append(SFMiYa.ELLIPSIZE);
            return;
        }
        ivfTYNl(sb2, objArr[0], set);
        for (int i10 = 1; i10 < objArr.length; i10++) {
            sb2.append(", ");
            ivfTYNl(sb2, objArr[i10], set);
        }
        set.remove(objArr);
    }

    public static void qLLw0g(StringBuilder sb2, long[] jArr) {
        if (jArr.length == 0) {
            return;
        }
        sb2.append(jArr[0]);
        for (int i10 = 1; i10 < jArr.length; i10++) {
            sb2.append(", ");
            sb2.append(jArr[i10]);
        }
    }

    public static AAnYcst rjljd6i(String str, Object obj, Object obj2) {
        return eszJ2B0a(str, new Object[]{obj, obj2});
    }

    public static void uTIfLNK0(StringBuilder sb2, Object obj) {
        try {
            sb2.append(obj.toString());
        } catch (Throwable th2) {
            PrintStream printStream = System.err;
            obj.getClass();
            printStream.getClass();
            th2.printStackTrace();
            sb2.append("[FAILED toString()]");
        }
    }

    public static void uYRSwDm(StringBuilder sb2, short[] sArr) {
        if (sArr.length == 0) {
            return;
        }
        sb2.append((int) sArr[0]);
        for (int i10 = 1; i10 < sArr.length; i10++) {
            sb2.append(", ");
            sb2.append((int) sArr[i10]);
        }
    }

    public static void zDWsfFRp(StringBuilder sb2, char[] cArr) {
        if (cArr.length == 0) {
            return;
        }
        sb2.append(cArr[0]);
        for (int i10 = 1; i10 < cArr.length; i10++) {
            sb2.append(", ");
            sb2.append(cArr[i10]);
        }
    }

    public static void zPJpxWz(StringBuilder sb2, int[] iArr) {
        if (iArr.length == 0) {
            return;
        }
        sb2.append(iArr[0]);
        for (int i10 = 1; i10 < iArr.length; i10++) {
            sb2.append(", ");
            sb2.append(iArr[i10]);
        }
    }
}
