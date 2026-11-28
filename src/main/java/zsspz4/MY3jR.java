package zsspz4;

import android.os.Build;
import android.os.Trace;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public abstract class MY3jR {
    public static Method aXYSYCVY;
    public static Method eLbhX59K;
    public static long eszJ2B0a;
    public static Method ivfTYNl;
    public static Method zDWsfFRp;

    public static void aXYSYCVY(String str, int i10) {
        try {
            if (eLbhX59K == null) {
                eLbhX59K = Trace.class.getMethod("asyncTraceBegin", Long.TYPE, String.class, Integer.TYPE);
            }
            eLbhX59K.invoke(null, Long.valueOf(eszJ2B0a), str, Integer.valueOf(i10));
        } catch (Exception e10) {
            dUI84("asyncTraceBegin", e10);
        }
    }

    public static void dUI84(String str, Exception exc) {
        if (exc instanceof InvocationTargetException) {
            Throwable cause = exc.getCause();
            if (!(cause instanceof RuntimeException)) {
                throw new RuntimeException(cause);
            }
            throw ((RuntimeException) cause);
        }
    }

    public static void eLbhX59K(String str) {
        AAnYcst.eszJ2B0a(q1ORKN(str));
    }

    public static void eszJ2B0a(String str, int i10) {
        if (Build.VERSION.SDK_INT >= 29) {
            RFQ3AA8.eszJ2B0a(q1ORKN(str), i10);
        } else {
            aXYSYCVY(q1ORKN(str), i10);
        }
    }

    public static void ivfTYNl(String str, int i10) {
        try {
            if (zDWsfFRp == null) {
                zDWsfFRp = Trace.class.getMethod("asyncTraceEnd", Long.TYPE, String.class, Integer.TYPE);
            }
            zDWsfFRp.invoke(null, Long.valueOf(eszJ2B0a), str, Integer.valueOf(i10));
        } catch (Exception e10) {
            dUI84("asyncTraceEnd", e10);
        }
    }

    public static boolean oZ7qYn() {
        return Build.VERSION.SDK_INT >= 29 ? RFQ3AA8.eLbhX59K() : rjljd6i();
    }

    public static void osx7Pl0E() {
        AAnYcst.aXYSYCVY();
    }

    public static String q1ORKN(String str) {
        return str.length() <= 127 ? str : str.substring(0, 127);
    }

    public static void qLLw0g(String str, int i10) {
        try {
            if (ivfTYNl == null) {
                ivfTYNl = Trace.class.getMethod("traceCounter", Long.TYPE, String.class, Integer.TYPE);
            }
            ivfTYNl.invoke(null, Long.valueOf(eszJ2B0a), str, Integer.valueOf(i10));
        } catch (Exception e10) {
            dUI84("traceCounter", e10);
        }
    }

    public static boolean rjljd6i() {
        try {
            if (aXYSYCVY == null) {
                eszJ2B0a = Trace.class.getField("TRACE_TAG_APP").getLong(null);
                aXYSYCVY = Trace.class.getMethod("isTagEnabled", Long.TYPE);
            }
            return ((Boolean) aXYSYCVY.invoke(null, Long.valueOf(eszJ2B0a))).booleanValue();
        } catch (Exception e10) {
            dUI84("isTagEnabled", e10);
            return false;
        }
    }

    public static void zDWsfFRp(String str, int i10) {
        if (Build.VERSION.SDK_INT >= 29) {
            RFQ3AA8.aXYSYCVY(q1ORKN(str), i10);
        } else {
            ivfTYNl(q1ORKN(str), i10);
        }
    }

    public static void zPJpxWz(String str, int i10) {
        if (Build.VERSION.SDK_INT >= 29) {
            RFQ3AA8.zDWsfFRp(q1ORKN(str), i10);
        } else {
            qLLw0g(q1ORKN(str), i10);
        }
    }
}
