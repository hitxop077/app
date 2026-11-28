package Pq;

import net.one97.paytm.homepage.helper.LE.lqJkkIVotwJU;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes2.dex */
public final class MY3jR {
    public long aXYSYCVY;
    public long eLbhX59K;
    public final int eszJ2B0a;

    public MY3jR(int i10) {
        this.eszJ2B0a = i10;
    }

    public static /* synthetic */ void eLbhX59K(MY3jR mY3jR, long j10, long j11, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            j10 = 0;
        }
        if ((i10 & 2) != 0) {
            j11 = 0;
        }
        mY3jR.aXYSYCVY(j10, j11);
    }

    public final synchronized void aXYSYCVY(long j10, long j11) {
        try {
            if (j10 < 0) {
                throw new IllegalStateException("Check failed.");
            }
            if (j11 < 0) {
                throw new IllegalStateException("Check failed.");
            }
            long j12 = this.aXYSYCVY + j10;
            this.aXYSYCVY = j12;
            long j13 = this.eLbhX59K + j11;
            this.eLbhX59K = j13;
            if (j13 > j12) {
                throw new IllegalStateException("Check failed.");
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }

    public final synchronized long eszJ2B0a() {
        return this.aXYSYCVY - this.eLbhX59K;
    }

    public String toString() {
        return "WindowCounter(streamId=" + this.eszJ2B0a + lqJkkIVotwJU.ZCRFItT + this.aXYSYCVY + ", acknowledged=" + this.eLbhX59K + ", unacknowledged=" + eszJ2B0a() + ')';
    }
}
