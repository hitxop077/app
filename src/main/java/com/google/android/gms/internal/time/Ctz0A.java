package com.google.android.gms.internal.time;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.concurrent.TimeUnit;
import java.util.logging.Level;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public abstract class Ctz0A {
    public final O4Wup9pT eszJ2B0a;

    public Ctz0A(O4Wup9pT o4Wup9pT) {
        this.eszJ2B0a = o4Wup9pT;
    }

    public static void aXYSYCVY(String str, JnxaAci jnxaAci) {
        StringBuilder sb2 = new StringBuilder();
        sb2.append(new SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ss.SSSZ").format(new Date(TimeUnit.NANOSECONDS.toMillis(jnxaAci.eLbhX59K()))));
        sb2.append(": logging error [");
        DfHk7.eszJ2B0a(1, jnxaAci.zDWsfFRp(), sb2);
        sb2.append("]: ");
        sb2.append(str);
        System.err.getClass();
        System.err.flush();
    }

    public final F2eIDhA8 eLbhX59K() {
        return eszJ2B0a(Level.WARNING);
    }

    public abstract F2eIDhA8 eszJ2B0a(Level level);

    public final boolean ivfTYNl(Level level) {
        return this.eszJ2B0a.eLbhX59K(level);
    }

    public final void zDWsfFRp(JnxaAci jnxaAci) {
        try {
            BUkEd bUkEdOsx7Pl0E = BUkEd.osx7Pl0E();
            try {
                if (bUkEdOsx7Pl0E.ivfTYNl() <= 100) {
                    this.eszJ2B0a.aXYSYCVY(jnxaAci);
                } else {
                    aXYSYCVY("unbounded recursion in log statement", jnxaAci);
                }
                bUkEdOsx7Pl0E.close();
            } catch (Throwable th2) {
                if (bUkEdOsx7Pl0E != null) {
                    try {
                        bUkEdOsx7Pl0E.close();
                    } catch (Throwable th3) {
                        th2.addSuppressed(th3);
                    }
                }
                throw th2;
            }
        } catch (RuntimeException e10) {
            try {
                this.eszJ2B0a.eszJ2B0a(e10, jnxaAci);
            } catch (RuntimeException e11) {
                aXYSYCVY(e11.getClass().getName() + ": " + e11.getMessage(), jnxaAci);
                try {
                    e11.printStackTrace(System.err);
                } catch (RuntimeException unused) {
                }
            }
        }
    }
}
