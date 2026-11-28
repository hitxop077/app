package Aa;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public final class JmXmcSi {
    public int eLbhX59K;
    public final long ivfTYNl;
    public long zDWsfFRp;
    public long[] aXYSYCVY = new long[32];
    public int eszJ2B0a = 31;

    public JmXmcSi(long j10) {
        this.ivfTYNl = j10;
        this.zDWsfFRp = j10;
        eszJ2B0a();
    }

    public final void aXYSYCVY() {
        long[] jArr = this.aXYSYCVY;
        this.aXYSYCVY = new long[jArr.length * 2];
        eszJ2B0a();
        for (int i10 = 0; i10 < jArr.length; i10 += 2) {
            long j10 = jArr[i10];
            if (j10 != 0) {
                ivfTYNl(j10, jArr[i10 + 1]);
            }
        }
    }

    public long eLbhX59K(long j10) {
        if (j10 == 0) {
            return this.zDWsfFRp;
        }
        int iZDWsfFRp = zDWsfFRp(j10);
        for (int i10 = 0; i10 < this.eLbhX59K; i10++) {
            long[] jArr = this.aXYSYCVY;
            if (jArr[iZDWsfFRp] == j10) {
                return jArr[iZDWsfFRp + 1];
            }
            iZDWsfFRp = (iZDWsfFRp + 2) & this.eszJ2B0a;
        }
        return this.ivfTYNl;
    }

    public final void eszJ2B0a() {
        int length = this.aXYSYCVY.length;
        this.eszJ2B0a = (length - 1) & (-2);
        this.eLbhX59K = (int) Math.log(length);
    }

    public long ivfTYNl(long j10, long j11) {
        int iZDWsfFRp;
        int i10;
        long[] jArr;
        long j12;
        if (j10 == 0) {
            long j13 = this.zDWsfFRp;
            this.zDWsfFRp = j11;
            return j13;
        }
        loop0: while (true) {
            iZDWsfFRp = zDWsfFRp(j10);
            i10 = 0;
            while (i10 < this.eLbhX59K) {
                jArr = this.aXYSYCVY;
                j12 = jArr[iZDWsfFRp];
                if (j12 == j10 || j12 == 0) {
                    break loop0;
                }
                iZDWsfFRp = (iZDWsfFRp + 2) & this.eszJ2B0a;
                i10++;
            }
            aXYSYCVY();
        }
        long j14 = j12 == 0 ? this.ivfTYNl : jArr[iZDWsfFRp + 1];
        jArr[iZDWsfFRp] = j10;
        jArr[iZDWsfFRp + 1] = j11;
        while (i10 < this.eLbhX59K) {
            iZDWsfFRp = (iZDWsfFRp + 2) & this.eszJ2B0a;
            long[] jArr2 = this.aXYSYCVY;
            if (jArr2[iZDWsfFRp] == j10) {
                jArr2[iZDWsfFRp] = 0;
                return jArr2[iZDWsfFRp + 1];
            }
            i10++;
        }
        return j14;
    }

    public void osx7Pl0E(long j10) {
        if (j10 == 0) {
            this.zDWsfFRp = this.ivfTYNl;
            return;
        }
        int iZDWsfFRp = zDWsfFRp(j10);
        for (int i10 = 0; i10 < this.eLbhX59K; i10++) {
            long[] jArr = this.aXYSYCVY;
            if (jArr[iZDWsfFRp] == j10) {
                jArr[iZDWsfFRp] = 0;
                return;
            }
            iZDWsfFRp = (iZDWsfFRp + 2) & this.eszJ2B0a;
        }
    }

    public final int zDWsfFRp(long j10) {
        long j11 = (j10 ^ (j10 >>> 33)) * (-49064778989728563L);
        long j12 = (j11 ^ (j11 >>> 33)) * (-4265267296055464877L);
        return ((int) (j12 ^ (j12 >>> 33))) & this.eszJ2B0a;
    }
}
