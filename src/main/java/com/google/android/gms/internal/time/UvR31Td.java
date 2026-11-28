package com.google.android.gms.internal.time;

import android.os.SystemClock;
import java.util.Objects;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class UvR31Td implements cfjx7a8d.LNd998w {
    public final ZQB7k aXYSYCVY;
    public final Object eLbhX59K = new Object();
    public final cfjx7a8d.LNd998w eszJ2B0a;
    public QChIE25g zDWsfFRp;

    public UvR31Td(cfjx7a8d.LNd998w lNd998w, ZQB7k zQB7k) {
        Objects.requireNonNull(lNd998w);
        this.eszJ2B0a = lNd998w;
        Objects.requireNonNull(zQB7k);
        this.aXYSYCVY = zQB7k;
    }

    public final QChIE25g aXYSYCVY(cuinv0ii.AAnYcst aAnYcst) {
        QChIE25g qChIE25g;
        synchronized (this.eLbhX59K) {
            try {
                QChIE25g qChIE25g2 = this.zDWsfFRp;
                if (qChIE25g2 == null || !aAnYcst.equals(qChIE25g2.eLbhX59K())) {
                    this.zDWsfFRp = new QChIE25g(aAnYcst, this.aXYSYCVY);
                }
                qChIE25g = this.zDWsfFRp;
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return qChIE25g;
    }

    @Override // cfjx7a8d.LNd998w
    public final cuinv0ii.AAnYcst eszJ2B0a() {
        cfjx7a8d.LNd998w lNd998w = this.eszJ2B0a;
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        long jCurrentTimeMillis = System.currentTimeMillis();
        cuinv0ii.AAnYcst aAnYcstEszJ2B0a = lNd998w.eszJ2B0a();
        QChIE25g qChIE25gAXYSYCVY = aAnYcstEszJ2B0a != null ? aXYSYCVY(aAnYcstEszJ2B0a) : null;
        this.aXYSYCVY.eLbhX59K(29804, qChIE25gAXYSYCVY != null ? 2 : 1, jCurrentTimeMillis, System.currentTimeMillis(), (int) (SystemClock.elapsedRealtime() - jElapsedRealtime));
        return qChIE25gAXYSYCVY;
    }

    public final String toString() {
        ZQB7k zQB7k = this.aXYSYCVY;
        return "TelemetryTrustedTimeClientImpl{delegate=" + String.valueOf(this.eszJ2B0a) + ", trustedTimeTelemetryLogger=" + String.valueOf(zQB7k) + "}";
    }
}
