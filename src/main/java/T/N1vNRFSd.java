package T;

import R.VI3TfJlk;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public class N1vNRFSd {
    public long aXYSYCVY;
    public int eLbhX59K;
    public final VI3TfJlk eszJ2B0a = VI3TfJlk.eLbhX59K();
    public static final long zDWsfFRp = TimeUnit.HOURS.toMillis(24);
    public static final long ivfTYNl = TimeUnit.MINUTES.toMillis(30);

    public static boolean eLbhX59K(int i10) {
        if (i10 != 429) {
            return i10 >= 500 && i10 < 600;
        }
        return true;
    }

    public static boolean zDWsfFRp(int i10) {
        return (i10 >= 200 && i10 < 300) || i10 == 401 || i10 == 404;
    }

    public synchronized boolean aXYSYCVY() {
        return this.eLbhX59K == 0 || this.eszJ2B0a.eszJ2B0a() > this.aXYSYCVY;
    }

    public final synchronized long eszJ2B0a(int i10) {
        if (eLbhX59K(i10)) {
            return (long) Math.min(Math.pow(2.0d, this.eLbhX59K) + this.eszJ2B0a.ivfTYNl(), ivfTYNl);
        }
        return zDWsfFRp;
    }

    public final synchronized void ivfTYNl() {
        this.eLbhX59K = 0;
    }

    public synchronized void osx7Pl0E(int i10) {
        if (zDWsfFRp(i10)) {
            ivfTYNl();
            return;
        }
        this.eLbhX59K++;
        this.aXYSYCVY = this.eszJ2B0a.eszJ2B0a() + eszJ2B0a(i10);
    }
}
