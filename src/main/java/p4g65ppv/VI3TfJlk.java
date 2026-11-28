package p4g65ppv;

import android.os.Build;
import android.os.Trace;
import java.lang.reflect.Method;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public abstract class VI3TfJlk {
    public static Method aXYSYCVY;
    public static Method eLbhX59K;
    public static long eszJ2B0a;
    public static Method ivfTYNl;
    public static Method zDWsfFRp;

    static {
        if (Build.VERSION.SDK_INT < 29) {
            try {
                eszJ2B0a = Trace.class.getField("TRACE_TAG_APP").getLong(null);
                Class cls = Long.TYPE;
                aXYSYCVY = Trace.class.getMethod("isTagEnabled", cls);
                Class cls2 = Integer.TYPE;
                eLbhX59K = Trace.class.getMethod("asyncTraceBegin", cls, String.class, cls2);
                zDWsfFRp = Trace.class.getMethod("asyncTraceEnd", cls, String.class, cls2);
                ivfTYNl = Trace.class.getMethod("traceCounter", cls, String.class, cls2);
            } catch (Exception unused) {
            }
        }
    }

    public static void aXYSYCVY() {
        Trace.endSection();
    }

    public static void eszJ2B0a(String str) {
        Trace.beginSection(str);
    }
}
