package Ct;

import android.os.Trace;
import p497q7.SFMiYa;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public class MY3jR implements AutoCloseable {
    public MY3jR(String str) {
        if (str.length() > 127) {
            str = str.substring(0, 124) + SFMiYa.ELLIPSIZE;
        }
        Trace.beginSection(str);
    }

    public static MY3jR eszJ2B0a(String str) {
        return new MY3jR(str);
    }

    @Override // java.lang.AutoCloseable
    public void close() {
        Trace.endSection();
    }
}
