package zsspz4;

import android.os.Trace;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public abstract class RFQ3AA8 {
    public static void aXYSYCVY(String str, int i10) {
        Trace.endAsyncSection(str, i10);
    }

    public static boolean eLbhX59K() {
        return Trace.isEnabled();
    }

    public static void eszJ2B0a(String str, int i10) {
        Trace.beginAsyncSection(str, i10);
    }

    public static void zDWsfFRp(String str, int i10) {
        Trace.setCounter(str, i10);
    }
}
