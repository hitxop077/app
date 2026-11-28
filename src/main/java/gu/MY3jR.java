package gu;

import p497q7.SFMiYa;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
public abstract class MY3jR {
    public static void aXYSYCVY(String str, Object obj, Object obj2) {
        if (oZ7qYn(obj, obj2)) {
            zPJpxWz(str, obj2);
        }
    }

    public static void dUI84(String str, boolean z10) {
        if (z10) {
            return;
        }
        rjljd6i(str);
    }

    public static void eLbhX59K(String str, Object obj) {
        dUI84(str, obj != null);
    }

    public static void eszJ2B0a(String str, Object obj, Object obj2) {
        if (oZ7qYn(obj, obj2)) {
            return;
        }
        if (!(obj instanceof String) || !(obj2 instanceof String)) {
            qLLw0g(str, obj, obj2);
        } else {
            if (str == null) {
                str = "";
            }
            throw new AAnYcst(str, (String) obj, (String) obj2);
        }
    }

    public static void ivfTYNl(String str, Object obj) {
        if (obj == null) {
            return;
        }
        q1ORKN(str, obj);
    }

    public static String mTWLV(Object obj, String str) {
        return (obj == null ? SFMiYa.ORDER_SUMMARY_STATUS_NULL : obj.getClass().getName()) + "<" + str + ">";
    }

    public static boolean oZ7qYn(Object obj, Object obj2) {
        if (obj == null) {
            return obj2 == null;
        }
        return rJCQt16(obj, obj2);
    }

    public static void osx7Pl0E(String str, Object obj, Object obj2) {
        if (obj == obj2) {
            return;
        }
        uTIfLNK0(str, obj, obj2);
    }

    public static void q1ORKN(String str, Object obj) {
        String str2;
        if (str != null) {
            str2 = str + " ";
        } else {
            str2 = "";
        }
        rjljd6i(str2 + "expected null, but was:<" + obj + ">");
    }

    public static void qLLw0g(String str, Object obj, Object obj2) {
        rjljd6i(yxejkub(str, obj, obj2));
    }

    public static boolean rJCQt16(Object obj, Object obj2) {
        return obj.equals(obj2);
    }

    public static void rjljd6i(String str) {
        if (str != null) {
            throw new AssertionError(str);
        }
        throw new AssertionError();
    }

    public static void uTIfLNK0(String str, Object obj, Object obj2) {
        String str2;
        if (str != null) {
            str2 = str + " ";
        } else {
            str2 = "";
        }
        rjljd6i(str2 + "expected same:<" + obj + "> was not:<" + obj2 + ">");
    }

    public static void uYRSwDm(String str) {
        String str2;
        if (str != null) {
            str2 = str + " ";
        } else {
            str2 = "";
        }
        rjljd6i(str2 + "expected not same");
    }

    public static String yxejkub(String str, Object obj, Object obj2) {
        String str2 = "";
        if (str != null && !"".equals(str)) {
            str2 = str + " ";
        }
        String strValueOf = String.valueOf(obj);
        String strValueOf2 = String.valueOf(obj2);
        if (oZ7qYn(strValueOf, strValueOf2)) {
            return str2 + "expected: " + mTWLV(obj, strValueOf) + " but was: " + mTWLV(obj2, strValueOf2);
        }
        return str2 + "expected:<" + strValueOf + "> but was:<" + strValueOf2 + ">";
    }

    public static void zDWsfFRp(String str, Object obj, Object obj2) {
        if (obj == obj2) {
            uYRSwDm(str);
        }
    }

    public static void zPJpxWz(String str, Object obj) {
        String str2;
        if (str != null) {
            str2 = str + ". ";
        } else {
            str2 = "Values should be different. ";
        }
        rjljd6i(str2 + "Actual: " + obj);
    }
}
