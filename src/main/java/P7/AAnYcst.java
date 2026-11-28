package P7;

import android.os.SystemClock;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public class AAnYcst {
    public MY3jR eszJ2B0a = null;

    public final boolean aXYSYCVY() {
        return this.eszJ2B0a == null;
    }

    public void eLbhX59K(MY3jR mY3jR) {
        this.eszJ2B0a = mY3jR;
    }

    public void eszJ2B0a(N1vNRFSd n1vNRFSd) {
        if (aXYSYCVY()) {
            return;
        }
        long jIvfTYNl = n1vNRFSd.ivfTYNl();
        long jZDWsfFRp = n1vNRFSd.zDWsfFRp();
        long j10 = jIvfTYNl - jZDWsfFRp;
        String.format("Caching true time info to disk sntp [%s] device [%s] boot [%s]", Long.valueOf(jIvfTYNl), Long.valueOf(jZDWsfFRp), Long.valueOf(j10));
        this.eszJ2B0a.aXYSYCVY("com.instacart.library.truetime.cached_boot_time_new", j10);
        this.eszJ2B0a.aXYSYCVY("com.instacart.library.truetime.cached_device_uptime_new", jZDWsfFRp);
        this.eszJ2B0a.aXYSYCVY("com.instacart.library.truetime.cached_sntp_time_new", jIvfTYNl);
    }

    public long ivfTYNl() {
        if (aXYSYCVY()) {
            return 0L;
        }
        return this.eszJ2B0a.eszJ2B0a("com.instacart.library.truetime.cached_sntp_time_new", 0L);
    }

    public boolean osx7Pl0E() {
        if (aXYSYCVY() || this.eszJ2B0a.eszJ2B0a("com.instacart.library.truetime.cached_boot_time_new", 0L) == 0) {
            return false;
        }
        return !(SystemClock.elapsedRealtime() < zDWsfFRp());
    }

    public long zDWsfFRp() {
        if (aXYSYCVY()) {
            return 0L;
        }
        return this.eszJ2B0a.eszJ2B0a("com.instacart.library.truetime.cached_device_uptime_new", 0L);
    }
}
