package com.google.android.gms.internal.measurement;

import android.os.Bundle;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class XaeRKn extends Wl27nX2 {
    public final AtomicReference njNibPNp = new AtomicReference();
    public boolean vo5p9AUA;

    /* JADX WARN: Code restructure failed: missing block: B:4:0x0003, code lost:
    
        r3 = r3.get("r");
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static java.lang.Object jcL6PiUV(android.os.Bundle r3, java.lang.Class r4) {
        /*
            r0 = 0
            if (r3 == 0) goto L38
            java.lang.String r1 = "r"
            java.lang.Object r3 = r3.get(r1)
            if (r3 == 0) goto L38
            java.lang.Object r3 = r4.cast(r3)     // Catch: java.lang.ClassCastException -> L10
            return r3
        L10:
            r0 = move-exception
            java.lang.String r4 = r4.getCanonicalName()
            java.lang.Class r3 = r3.getClass()
            java.lang.String r3 = r3.getCanonicalName()
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            java.lang.String r2 = "Unexpected object type. Expected, Received"
            r1.append(r2)
            java.lang.String r2 = ": %s, %s"
            r1.append(r2)
            java.lang.String r1 = r1.toString()
            java.lang.Object[] r3 = new java.lang.Object[]{r4, r3}
            java.lang.String.format(r1, r3)
            throw r0
        L38:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.measurement.XaeRKn.jcL6PiUV(android.os.Bundle, java.lang.Class):java.lang.Object");
    }

    public final Long ahxwvx7(long j10) {
        return (Long) jcL6PiUV(ouycaSm(j10), Long.class);
    }

    public final String mnnFu(long j10) {
        return (String) jcL6PiUV(ouycaSm(j10), String.class);
    }

    public final Bundle ouycaSm(long j10) {
        Bundle bundle;
        synchronized (this.njNibPNp) {
            if (!this.vo5p9AUA) {
                try {
                    this.njNibPNp.wait(j10);
                } catch (InterruptedException unused) {
                    return null;
                }
            }
            bundle = (Bundle) this.njNibPNp.get();
        }
        return bundle;
    }

    @Override // com.google.android.gms.internal.measurement.MkXy0K3
    public final void zPJpxWz(Bundle bundle) {
        synchronized (this.njNibPNp) {
            try {
                try {
                    this.njNibPNp.set(bundle);
                    this.vo5p9AUA = true;
                    this.njNibPNp.notify();
                } catch (Throwable th2) {
                    this.njNibPNp.notify();
                    throw th2;
                }
            } catch (Throwable th3) {
                throw th3;
            }
        }
    }
}
