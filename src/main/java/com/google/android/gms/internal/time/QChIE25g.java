package com.google.android.gms.internal.time;

import android.os.SystemClock;
import java.util.Objects;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class QChIE25g implements cuinv0ii.AAnYcst {
    public final ZQB7k aXYSYCVY;
    public final cuinv0ii.AAnYcst eszJ2B0a;

    public QChIE25g(cuinv0ii.AAnYcst aAnYcst, ZQB7k zQB7k) {
        Objects.requireNonNull(aAnYcst);
        this.eszJ2B0a = aAnYcst;
        Objects.requireNonNull(zQB7k);
        this.aXYSYCVY = zQB7k;
    }

    @Override // cuinv0ii.AAnYcst
    public final cuinv0ii.MY3jR aXYSYCVY() {
        QChIE25g qChIE25g;
        cuinv0ii.MY3jR mY3jR;
        cuinv0ii.AAnYcst aAnYcst = this.eszJ2B0a;
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        long jCurrentTimeMillis = System.currentTimeMillis();
        cuinv0ii.MY3jR mY3jRAXYSYCVY = aAnYcst.aXYSYCVY();
        if (mY3jRAXYSYCVY != null) {
            mY3jR = new cuinv0ii.MY3jR(this, mY3jRAXYSYCVY.aXYSYCVY(), mY3jRAXYSYCVY.eszJ2B0a(), mY3jRAXYSYCVY.eLbhX59K());
            qChIE25g = this;
        } else {
            qChIE25g = this;
            mY3jR = null;
        }
        cuinv0ii.MY3jR mY3jR2 = mY3jR;
        qChIE25g.aXYSYCVY.eLbhX59K(29817, 2, jCurrentTimeMillis, System.currentTimeMillis(), (int) (SystemClock.elapsedRealtime() - jElapsedRealtime));
        return mY3jR2;
    }

    public final cuinv0ii.AAnYcst eLbhX59K() {
        return this.eszJ2B0a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof QChIE25g) {
            return Objects.equals(this.eszJ2B0a, ((QChIE25g) obj).eszJ2B0a);
        }
        return false;
    }

    @Override // cuinv0ii.AAnYcst
    public final cfjx7a8d.AAnYcst eszJ2B0a() {
        this.aXYSYCVY.eLbhX59K(29821, 2, System.currentTimeMillis(), System.currentTimeMillis(), -1);
        return this.eszJ2B0a.eszJ2B0a();
    }

    public final int hashCode() {
        return Objects.hash(this.eszJ2B0a);
    }

    public final String toString() {
        ZQB7k zQB7k = this.aXYSYCVY;
        return "TelemetryTimeSignal{delegate=" + String.valueOf(this.eszJ2B0a) + ", trustedTimeTelemetryLogger=" + String.valueOf(zQB7k) + "}";
    }
}
