package Aa;

import java.util.concurrent.locks.ReentrantLock;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public final class IMpOqqn {
    public final int aXYSYCVY;
    public final int dUI84;
    public final int eLbhX59K;
    public final XR9Xco eszJ2B0a;
    public final int ivfTYNl;
    public final int oZ7qYn;
    public final long[] osx7Pl0E;
    public boolean q1ORKN;
    public IMpOqqn qLLw0g;
    public final int rjljd6i;
    public int uTIfLNK0;
    public int uYRSwDm;
    public final ReentrantLock yxejkub;
    public final int zDWsfFRp;
    public IMpOqqn zPJpxWz;

    public IMpOqqn(int i10) {
        this.eszJ2B0a = null;
        this.yxejkub = new ReentrantLock();
        this.eLbhX59K = -1;
        this.zDWsfFRp = -1;
        this.aXYSYCVY = -1;
        this.ivfTYNl = -1;
        this.osx7Pl0E = null;
        this.dUI84 = -1;
        this.oZ7qYn = 0;
        this.rjljd6i = i10;
    }

    public long aXYSYCVY() {
        if (this.uYRSwDm == 0 || !this.q1ORKN) {
            return -1L;
        }
        int iDUI84 = dUI84();
        if (iDUI84 >= 0) {
            int i10 = iDUI84 >>> 6;
            long[] jArr = this.osx7Pl0E;
            jArr[i10] = jArr[i10] | (1 << (iDUI84 & 63));
            int i11 = this.uYRSwDm - 1;
            this.uYRSwDm = i11;
            if (i11 == 0) {
                rjljd6i();
            }
            return qLLw0g(iDUI84);
        }
        rjljd6i();
        throw new AssertionError("No next available bitmap index found (bitmapIdx = " + iDUI84 + "), even though there are supposed to be (numAvail = " + this.uYRSwDm + ") out of (maxNumElems = " + this.oZ7qYn + ") available indexes.");
    }

    public final int dUI84() {
        int i10 = this.uTIfLNK0;
        if (i10 < 0) {
            return zDWsfFRp();
        }
        this.uTIfLNK0 = -1;
        return i10;
    }

    public void eLbhX59K() {
        XR9Xco xR9Xco = this.eszJ2B0a;
        if (xR9Xco != null) {
            xR9Xco.qLLw0g();
        }
    }

    public final void eszJ2B0a(IMpOqqn iMpOqqn) {
        this.zPJpxWz = iMpOqqn;
        IMpOqqn iMpOqqn2 = iMpOqqn.qLLw0g;
        this.qLLw0g = iMpOqqn2;
        iMpOqqn2.zPJpxWz = this;
        iMpOqqn.qLLw0g = this;
    }

    public final int ivfTYNl(int i10, long j10) {
        int i11 = i10 << 6;
        for (int i12 = 0; i12 < 64; i12++) {
            if ((1 & j10) == 0) {
                int i13 = i11 | i12;
                if (i13 < this.oZ7qYn) {
                    return i13;
                }
                return -1;
            }
            j10 >>>= 1;
        }
        return -1;
    }

    public void oZ7qYn() {
        this.yxejkub.lock();
    }

    public boolean osx7Pl0E(IMpOqqn iMpOqqn, int i10) {
        int i11 = i10 >>> 6;
        long[] jArr = this.osx7Pl0E;
        jArr[i11] = jArr[i11] ^ (1 << (i10 & 63));
        zPJpxWz(i10);
        int i12 = this.uYRSwDm;
        this.uYRSwDm = i12 + 1;
        if (i12 == 0) {
            eszJ2B0a(iMpOqqn);
            if (this.oZ7qYn > 1) {
                return true;
            }
        }
        if (this.uYRSwDm != this.oZ7qYn || this.zPJpxWz == this.qLLw0g) {
            return true;
        }
        this.q1ORKN = false;
        rjljd6i();
        return false;
    }

    public void q1ORKN() {
        this.yxejkub.unlock();
    }

    public final long qLLw0g(int i10) {
        return (((long) this.zDWsfFRp) << 49) | (((long) (this.ivfTYNl >> this.eLbhX59K)) << 34) | 12884901888L | ((long) i10);
    }

    public final void rjljd6i() {
        IMpOqqn iMpOqqn = this.zPJpxWz;
        iMpOqqn.qLLw0g = this.qLLw0g;
        this.qLLw0g.zPJpxWz = iMpOqqn;
        this.qLLw0g = null;
        this.zPJpxWz = null;
    }

    public String toString() {
        int i10;
        XR9Xco xR9Xco = this.eszJ2B0a;
        if (xR9Xco == null) {
            i10 = 0;
        } else {
            IMpOqqn iMpOqqn = xR9Xco.eszJ2B0a.aXYSYCVY[this.rjljd6i];
            iMpOqqn.oZ7qYn();
            try {
                boolean z10 = this.q1ORKN;
                int i11 = this.uYRSwDm;
                iMpOqqn.q1ORKN();
                if (!z10) {
                    return "(" + this.zDWsfFRp + ": not in use)";
                }
                i10 = i11;
            } catch (Throwable th2) {
                iMpOqqn.q1ORKN();
                throw th2;
            }
        }
        return "(" + this.zDWsfFRp + ": " + (this.oZ7qYn - i10) + '/' + this.oZ7qYn + ", offset: " + this.zDWsfFRp + ", length: " + this.ivfTYNl + ", elemSize: " + this.aXYSYCVY + ')';
    }

    public final int zDWsfFRp() {
        for (int i10 = 0; i10 < this.dUI84; i10++) {
            long j10 = this.osx7Pl0E[i10];
            if ((~j10) != 0) {
                return ivfTYNl(i10, j10);
            }
        }
        return -1;
    }

    public final void zPJpxWz(int i10) {
        this.uTIfLNK0 = i10;
    }

    public IMpOqqn(IMpOqqn iMpOqqn, XR9Xco xR9Xco, int i10, int i11, int i12, int i13) {
        this.rjljd6i = iMpOqqn.rjljd6i;
        this.eszJ2B0a = xR9Xco;
        this.eLbhX59K = i10;
        this.zDWsfFRp = i11;
        this.ivfTYNl = i12;
        this.aXYSYCVY = i13;
        this.q1ORKN = true;
        int i14 = i12 / i13;
        this.uYRSwDm = i14;
        this.oZ7qYn = i14;
        int i15 = i14 >>> 6;
        i15 = (i14 & 63) != 0 ? i15 + 1 : i15;
        this.dUI84 = i15;
        this.osx7Pl0E = new long[i15];
        this.uTIfLNK0 = 0;
        this.yxejkub = null;
        eszJ2B0a(iMpOqqn);
    }
}
