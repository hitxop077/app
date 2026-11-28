package p276j0;

import android.content.Context;
import com.google.firebase.perf.util.HicDZW;
import com.google.firebase.perf.util.RFQ3AA8;
import com.google.firebase.perf.util.SFMiYa;
import com.google.firebase.perf.util.Timer;
import java.util.List;
import java.util.Random;
import java.util.concurrent.TimeUnit;
import p307k0.Bv3FS;
import p307k0.Lx1jI;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class LNd998w {
    public final double aXYSYCVY;
    public final double eLbhX59K;
    public final p004a0.MY3jR eszJ2B0a;
    public MY3jR ivfTYNl;
    public boolean osx7Pl0E;
    public MY3jR zDWsfFRp;

    /* JADX INFO: compiled from: Obfuscated */
    public static class MY3jR {
        public final boolean aXYSYCVY;
        public HicDZW dUI84;
        public Timer eLbhX59K;
        public final com.google.firebase.perf.util.MY3jR eszJ2B0a;
        public long ivfTYNl;
        public HicDZW oZ7qYn;
        public double osx7Pl0E;
        public long rjljd6i;
        public HicDZW zDWsfFRp;
        public long zPJpxWz;
        public static final p094d0.MY3jR qLLw0g = p094d0.MY3jR.ivfTYNl();
        public static final long q1ORKN = TimeUnit.SECONDS.toMicros(1);

        public MY3jR(HicDZW hicDZW, long j10, com.google.firebase.perf.util.MY3jR mY3jR, p004a0.MY3jR mY3jR2, String str, boolean z10) {
            this.eszJ2B0a = mY3jR;
            this.ivfTYNl = j10;
            this.zDWsfFRp = hicDZW;
            this.osx7Pl0E = j10;
            this.eLbhX59K = mY3jR.eszJ2B0a();
            dUI84(mY3jR2, str, z10);
            this.aXYSYCVY = z10;
        }

        public static long eLbhX59K(p004a0.MY3jR mY3jR, String str) {
            return str == "Trace" ? mY3jR.gA0EO() : mY3jR.rJCQt16();
        }

        public static long ivfTYNl(p004a0.MY3jR mY3jR, String str) {
            return str == "Trace" ? mY3jR.fk0tr() : mY3jR.jAM6dcNA();
        }

        public static long osx7Pl0E(p004a0.MY3jR mY3jR, String str) {
            return str == "Trace" ? mY3jR.oyaOvpOs() : mY3jR.oyaOvpOs();
        }

        public static long zDWsfFRp(p004a0.MY3jR mY3jR, String str) {
            return str == "Trace" ? mY3jR.oyaOvpOs() : mY3jR.oyaOvpOs();
        }

        public synchronized boolean aXYSYCVY(p307k0.HicDZW hicDZW) {
            try {
                Timer timerEszJ2B0a = this.eszJ2B0a.eszJ2B0a();
                double dZDWsfFRp = (this.eLbhX59K.zDWsfFRp(timerEszJ2B0a) * this.zDWsfFRp.eszJ2B0a()) / q1ORKN;
                if (dZDWsfFRp > 0.0d) {
                    this.osx7Pl0E = Math.min(this.osx7Pl0E + dZDWsfFRp, this.ivfTYNl);
                    this.eLbhX59K = timerEszJ2B0a;
                }
                double d10 = this.osx7Pl0E;
                if (d10 >= 1.0d) {
                    this.osx7Pl0E = d10 - 1.0d;
                    return true;
                }
                if (this.aXYSYCVY) {
                    qLLw0g.zPJpxWz("Exceeded log rate limit, dropping the log.");
                }
                return false;
            } catch (Throwable th2) {
                throw th2;
            }
        }

        public final void dUI84(p004a0.MY3jR mY3jR, String str, boolean z10) {
            long jOsx7Pl0E = osx7Pl0E(mY3jR, str);
            long jIvfTYNl = ivfTYNl(mY3jR, str);
            TimeUnit timeUnit = TimeUnit.SECONDS;
            HicDZW hicDZW = new HicDZW(jIvfTYNl, jOsx7Pl0E, timeUnit);
            this.dUI84 = hicDZW;
            this.rjljd6i = jIvfTYNl;
            if (z10) {
                qLLw0g.aXYSYCVY("Foreground %s logging rate:%f, burst capacity:%d", str, hicDZW, Long.valueOf(jIvfTYNl));
            }
            long jZDWsfFRp = zDWsfFRp(mY3jR, str);
            long jELbhX59K = eLbhX59K(mY3jR, str);
            HicDZW hicDZW2 = new HicDZW(jELbhX59K, jZDWsfFRp, timeUnit);
            this.oZ7qYn = hicDZW2;
            this.zPJpxWz = jELbhX59K;
            if (z10) {
                qLLw0g.aXYSYCVY("Background %s logging rate:%f, capacity:%d", str, hicDZW2, Long.valueOf(jELbhX59K));
            }
        }

        public synchronized void eszJ2B0a(boolean z10) {
            try {
                this.zDWsfFRp = z10 ? this.dUI84 : this.oZ7qYn;
                this.ivfTYNl = z10 ? this.rjljd6i : this.zPJpxWz;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public LNd998w(Context context, HicDZW hicDZW, long j10) {
        this(hicDZW, j10, new com.google.firebase.perf.util.MY3jR(), aXYSYCVY(), aXYSYCVY(), p004a0.MY3jR.dUI84());
        this.osx7Pl0E = SFMiYa.aXYSYCVY(context);
    }

    public static double aXYSYCVY() {
        return new Random().nextDouble();
    }

    public boolean dUI84(p307k0.HicDZW hicDZW) {
        if (!zPJpxWz(hicDZW)) {
            return false;
        }
        if (hicDZW.rjljd6i()) {
            return !this.ivfTYNl.aXYSYCVY(hicDZW);
        }
        if (hicDZW.zPJpxWz()) {
            return !this.zDWsfFRp.aXYSYCVY(hicDZW);
        }
        return true;
    }

    public final boolean eLbhX59K(List list) {
        return list.size() > 0 && ((Lx1jI) list.get(0)).pXVfQS() > 0 && ((Lx1jI) list.get(0)).dhljW(0) == Bv3FS.GAUGES_AND_SYSTEM_EVENTS;
    }

    public void eszJ2B0a(boolean z10) {
        this.zDWsfFRp.eszJ2B0a(z10);
        this.ivfTYNl.eszJ2B0a(z10);
    }

    public final boolean ivfTYNl() {
        return this.aXYSYCVY < this.eszJ2B0a.rtsRj();
    }

    public boolean oZ7qYn(p307k0.HicDZW hicDZW) {
        if (hicDZW.zPJpxWz() && !osx7Pl0E() && !eLbhX59K(hicDZW.uTIfLNK0().cNOKsX())) {
            return false;
        }
        if (!rjljd6i(hicDZW) || zDWsfFRp() || eLbhX59K(hicDZW.uTIfLNK0().cNOKsX())) {
            return !hicDZW.rjljd6i() || ivfTYNl() || eLbhX59K(hicDZW.zDWsfFRp().ax4dV());
        }
        return false;
    }

    public final boolean osx7Pl0E() {
        return this.aXYSYCVY < this.eszJ2B0a.z3luKc();
    }

    public boolean rjljd6i(p307k0.HicDZW hicDZW) {
        return hicDZW.zPJpxWz() && hicDZW.uTIfLNK0().pIeOLUO0().startsWith("_st_") && hicDZW.uTIfLNK0().e13FQ6("Hosting_activity");
    }

    public final boolean zDWsfFRp() {
        return this.eLbhX59K < this.eszJ2B0a.osx7Pl0E();
    }

    public boolean zPJpxWz(p307k0.HicDZW hicDZW) {
        return (!hicDZW.zPJpxWz() || (!(hicDZW.uTIfLNK0().pIeOLUO0().equals(RFQ3AA8.FOREGROUND_TRACE_NAME.toString()) || hicDZW.uTIfLNK0().pIeOLUO0().equals(RFQ3AA8.BACKGROUND_TRACE_NAME.toString())) || hicDZW.uTIfLNK0().iQPti() <= 0)) && !hicDZW.oZ7qYn();
    }

    public LNd998w(HicDZW hicDZW, long j10, com.google.firebase.perf.util.MY3jR mY3jR, double d10, double d11, p004a0.MY3jR mY3jR2) {
        this.zDWsfFRp = null;
        this.ivfTYNl = null;
        boolean z10 = false;
        this.osx7Pl0E = false;
        SFMiYa.eszJ2B0a(0.0d <= d10 && d10 < 1.0d, "Sampling bucket ID should be in range [0.0, 1.0).");
        if (0.0d <= d11 && d11 < 1.0d) {
            z10 = true;
        }
        SFMiYa.eszJ2B0a(z10, "Fragment sampling bucket ID should be in range [0.0, 1.0).");
        this.aXYSYCVY = d10;
        this.eLbhX59K = d11;
        this.eszJ2B0a = mY3jR2;
        this.zDWsfFRp = new MY3jR(hicDZW, j10, mY3jR, mY3jR2, "Trace", this.osx7Pl0E);
        this.ivfTYNl = new MY3jR(hicDZW, j10, mY3jR, mY3jR2, "Network", this.osx7Pl0E);
    }
}
