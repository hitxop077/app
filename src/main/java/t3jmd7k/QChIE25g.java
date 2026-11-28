package t3jmd7k;

import kotlin.jvm.internal.LongCompanionObject;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class QChIE25g {
    public long aXYSYCVY;
    public long eLbhX59K;
    public long eszJ2B0a;
    public final ThreadLocal zDWsfFRp = new ThreadLocal();

    public QChIE25g(long j10) {
        dUI84(j10);
    }

    public static long oZ7qYn(long j10) {
        return (j10 * 90000) / 1000000;
    }

    public static long osx7Pl0E(long j10) {
        return (j10 * 1000000) / 90000;
    }

    public synchronized long aXYSYCVY(long j10) {
        if (j10 == -9223372036854775807L) {
            return -9223372036854775807L;
        }
        try {
            long j11 = this.eLbhX59K;
            if (j11 != -9223372036854775807L) {
                long jOZ7qYn = oZ7qYn(j11);
                long j12 = (4294967296L + jOZ7qYn) / 8589934592L;
                long j13 = ((j12 - 1) * 8589934592L) + j10;
                j10 += j12 * 8589934592L;
                if (Math.abs(j13 - jOZ7qYn) < Math.abs(j10 - jOZ7qYn)) {
                    j10 = j13;
                }
            }
            return eszJ2B0a(osx7Pl0E(j10));
        } catch (Throwable th2) {
            throw th2;
        }
    }

    public synchronized void dUI84(long j10) {
        this.eszJ2B0a = j10;
        this.aXYSYCVY = j10 == LongCompanionObject.MAX_VALUE ? 0L : -9223372036854775807L;
        this.eLbhX59K = -9223372036854775807L;
    }

    public synchronized long eLbhX59K() {
        long j10;
        j10 = this.eszJ2B0a;
        if (j10 == LongCompanionObject.MAX_VALUE || j10 == 9223372036854775806L) {
            j10 = -9223372036854775807L;
        }
        return j10;
    }

    public synchronized long eszJ2B0a(long j10) {
        if (j10 == -9223372036854775807L) {
            return -9223372036854775807L;
        }
        try {
            if (this.aXYSYCVY == -9223372036854775807L) {
                long jLongValue = this.eszJ2B0a;
                if (jLongValue == 9223372036854775806L) {
                    jLongValue = ((Long) MY3jR.ivfTYNl((Long) this.zDWsfFRp.get())).longValue();
                }
                this.aXYSYCVY = jLongValue - j10;
                notifyAll();
            }
            this.eLbhX59K = j10;
            return j10 + this.aXYSYCVY;
        } catch (Throwable th2) {
            throw th2;
        }
    }

    public synchronized long ivfTYNl() {
        return this.aXYSYCVY;
    }

    public synchronized long zDWsfFRp() {
        long j10;
        try {
            j10 = this.eLbhX59K;
        } catch (Throwable th2) {
            throw th2;
        }
        return j10 != -9223372036854775807L ? j10 + this.aXYSYCVY : eLbhX59K();
    }
}
