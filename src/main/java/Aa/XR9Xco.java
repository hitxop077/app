package Aa;

import java.nio.ByteBuffer;
import java.util.ArrayDeque;
import java.util.Deque;
import java.util.concurrent.locks.ReentrantLock;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public final class XR9Xco implements RkdvoZ {
    public final Object aXYSYCVY;
    public final ReentrantLock dUI84;
    public final Object eLbhX59K;
    public final Jg4Z0Io9 eszJ2B0a;
    public final JmXmcSi ivfTYNl;
    public XR9Xco jAM6dcNA;
    public H8UuVVi mTWLV;
    public final IMpOqqn[] oZ7qYn;
    public final AXWzg4r[] osx7Pl0E;
    public final int q1ORKN;
    public final int qLLw0g;
    public XR9Xco rJCQt16;
    public final p269io.netty.util.internal.HicDZW rjljd6i;
    public final int uTIfLNK0;
    public final Deque uYRSwDm;
    public int yxejkub;
    public final boolean zDWsfFRp;
    public final int zPJpxWz;

    public XR9Xco(Jg4Z0Io9 jg4Z0Io9, Object obj, Object obj2, int i10, int i11, int i12, int i13) {
        this.rjljd6i = p269io.netty.util.internal.U080F.iQPti();
        this.zDWsfFRp = false;
        this.eszJ2B0a = jg4Z0Io9;
        this.aXYSYCVY = obj;
        this.eLbhX59K = obj2;
        this.zPJpxWz = i10;
        this.qLLw0g = i11;
        this.q1ORKN = i12;
        this.uTIfLNK0 = i13;
        this.yxejkub = i12;
        this.osx7Pl0E = n84TFkA9(i13);
        this.dUI84 = new ReentrantLock();
        this.ivfTYNl = new JmXmcSi(-1L);
        int i14 = i12 >> i11;
        this.oZ7qYn = new IMpOqqn[i14];
        rJCQt16(0, i14, ((long) i14) << 34);
        this.uYRSwDm = new ArrayDeque(8);
    }

    public static int eImdmIyv(long j10) {
        return (int) (j10 >> 49);
    }

    public static int eTQUrp(int i10, long j10) {
        return mK94T(j10) << i10;
    }

    public static int ivfTYNl(long j10) {
        return (int) j10;
    }

    public static int mK94T(long j10) {
        return (int) ((j10 >> 34) & 32767);
    }

    public static AXWzg4r[] n84TFkA9(int i10) {
        AXWzg4r[] aXWzg4rArr = new AXWzg4r[i10];
        for (int i11 = 0; i11 < i10; i11++) {
            aXWzg4rArr[i11] = new AXWzg4r();
        }
        return aXWzg4rArr;
    }

    public static int oyaOvpOs(int i10, int i11) {
        return (i10 + i11) - 1;
    }

    public static boolean rtsRj(long j10) {
        return ((j10 >> 32) & 1) == 1;
    }

    public static long wtGiK9b(int i10, int i11, int i12) {
        return (((long) i11) << 34) | (((long) i10) << 49) | (((long) i12) << 33);
    }

    public boolean aXYSYCVY(AliKj1I aliKj1I, int i10, int i11, PGzD6265 pGzD6265) {
        long jELbhX59K;
        Jg4Z0Io9 jg4Z0Io9 = this.eszJ2B0a;
        UvR31Td uvR31Td = jg4Z0Io9.rtsRj;
        if (i11 <= uvR31Td.rjljd6i) {
            IMpOqqn iMpOqqn = jg4Z0Io9.aXYSYCVY[i11];
            iMpOqqn.oZ7qYn();
            try {
                IMpOqqn iMpOqqn2 = iMpOqqn.qLLw0g;
                if (iMpOqqn2 != iMpOqqn) {
                    iMpOqqn2.eszJ2B0a.mTWLV(aliKj1I, null, iMpOqqn2.aXYSYCVY(), i10, pGzD6265);
                    iMpOqqn.q1ORKN();
                    return true;
                }
                jELbhX59K = zDWsfFRp(i11, iMpOqqn);
                if (jELbhX59K < 0) {
                    iMpOqqn.q1ORKN();
                    return false;
                }
                iMpOqqn.q1ORKN();
            } catch (Throwable th2) {
                iMpOqqn.q1ORKN();
                throw th2;
            }
        } else {
            jELbhX59K = eLbhX59K(uvR31Td.uTIfLNK0(i11));
            if (jELbhX59K < 0) {
                return false;
            }
        }
        long j10 = jELbhX59K;
        Deque deque = this.uYRSwDm;
        yxejkub(aliKj1I, deque != null ? (ByteBuffer) deque.pollLast() : null, j10, i10, pGzD6265);
        return true;
    }

    public final void bsO5Vo(long j10) {
        this.osx7Pl0E[this.eszJ2B0a.rtsRj.qLLw0g(mK94T(j10))].ivfTYNl((int) (j10 >> 32));
        sMxPLer(j10);
    }

    public final int c1pvtY(int i10) {
        if (this.yxejkub == this.q1ORKN) {
            return this.eszJ2B0a.rtsRj.dUI84 - 1;
        }
        while (i10 < this.eszJ2B0a.rtsRj.dUI84) {
            AXWzg4r aXWzg4r = this.osx7Pl0E[i10];
            if (aXWzg4r != null && !aXWzg4r.eszJ2B0a()) {
                return i10;
            }
            i10++;
        }
        return -1;
    }

    public final long dUI84(long j10) {
        while (true) {
            int iEImdmIyv = eImdmIyv(j10);
            int iMK94T = mK94T(j10);
            int i10 = iEImdmIyv + iMK94T;
            long jUTIfLNK0 = uTIfLNK0(i10);
            if (jUTIfLNK0 == -1) {
                break;
            }
            int iEImdmIyv2 = eImdmIyv(jUTIfLNK0);
            int iMK94T2 = mK94T(jUTIfLNK0);
            if (jUTIfLNK0 == j10 || i10 != iEImdmIyv2) {
                break;
            }
            bsO5Vo(jUTIfLNK0);
            j10 = wtGiK9b(iEImdmIyv, iMK94T + iMK94T2, 0);
        }
        return j10;
    }

    public final long eLbhX59K(int i10) {
        int i11 = i10 >> this.qLLw0g;
        int iRjljd6i = this.eszJ2B0a.rtsRj.rjljd6i(i11);
        this.dUI84.lock();
        try {
            int iC1pvtY = c1pvtY(iRjljd6i);
            if (iC1pvtY == -1) {
                return -1L;
            }
            long jZDWsfFRp = ((long) this.osx7Pl0E[iC1pvtY].zDWsfFRp()) << 32;
            sMxPLer(jZDWsfFRp);
            long jNyeBEo = nyeBEo(jZDWsfFRp, i11);
            this.yxejkub -= eTQUrp(this.qLLw0g, jNyeBEo);
            return jNyeBEo;
        } finally {
            this.dUI84.unlock();
        }
    }

    @Override // Aa.RkdvoZ
    public int eszJ2B0a() {
        return this.q1ORKN;
    }

    public final void jAM6dcNA(int i10, long j10) {
        this.ivfTYNl.ivfTYNl(i10, j10);
    }

    public final int jdF33N(int i10) {
        if (i10 == 0) {
            return 100;
        }
        int i11 = (int) ((((long) i10) * 100) / ((long) this.q1ORKN));
        if (i11 == 0) {
            return 99;
        }
        return 100 - i11;
    }

    public void mTWLV(AliKj1I aliKj1I, ByteBuffer byteBuffer, long j10, int i10, PGzD6265 pGzD6265) {
        int iEImdmIyv = eImdmIyv(j10);
        int iIvfTYNl = ivfTYNl(j10);
        IMpOqqn iMpOqqn = this.oZ7qYn[iEImdmIyv];
        int i11 = iEImdmIyv << this.qLLw0g;
        int i12 = iMpOqqn.aXYSYCVY;
        aliKj1I.ixFdeR(this, byteBuffer, j10, i11 + (iIvfTYNl * i12), i10, i12, pGzD6265);
    }

    public final long nyeBEo(long j10, int i10) {
        int iMK94T = mK94T(j10) - i10;
        if (iMK94T <= 0) {
            return j10 | 8589934592L;
        }
        int iEImdmIyv = eImdmIyv(j10);
        int i11 = iEImdmIyv + i10;
        rJCQt16(i11, iMK94T, wtGiK9b(i11, iMK94T, 0));
        return wtGiK9b(iEImdmIyv, i10, 1);
    }

    public final long oZ7qYn(long j10) {
        while (true) {
            int iEImdmIyv = eImdmIyv(j10);
            int iMK94T = mK94T(j10);
            long jUTIfLNK0 = uTIfLNK0(iEImdmIyv - 1);
            if (jUTIfLNK0 == -1) {
                break;
            }
            int iEImdmIyv2 = eImdmIyv(jUTIfLNK0);
            int iMK94T2 = mK94T(jUTIfLNK0);
            if (jUTIfLNK0 == j10 || iEImdmIyv2 + iMK94T2 != iEImdmIyv) {
                break;
            }
            bsO5Vo(jUTIfLNK0);
            j10 = wtGiK9b(iEImdmIyv2, iMK94T2 + iMK94T, 0);
        }
        return j10;
    }

    public final int osx7Pl0E(int i10) {
        int i11;
        int i12 = 1 << (this.qLLw0g - 4);
        int iUTIfLNK0 = this.eszJ2B0a.rtsRj.uTIfLNK0(i10);
        int i13 = 0;
        do {
            i13 += this.zPJpxWz;
            i11 = i13 / iUTIfLNK0;
            if (i11 >= i12) {
                break;
            }
        } while (i13 != i11 * iUTIfLNK0);
        while (i11 > i12) {
            i13 -= this.zPJpxWz;
            i11 = i13 / iUTIfLNK0;
        }
        return i13;
    }

    public void q1ORKN(long j10, int i10, ByteBuffer byteBuffer) {
        Deque deque;
        if (rtsRj(j10)) {
            int iEImdmIyv = eImdmIyv(j10);
            IMpOqqn iMpOqqn = this.oZ7qYn[iEImdmIyv];
            IMpOqqn iMpOqqn2 = iMpOqqn.eszJ2B0a.eszJ2B0a.aXYSYCVY[iMpOqqn.rjljd6i];
            iMpOqqn2.oZ7qYn();
            try {
                if (iMpOqqn.osx7Pl0E(iMpOqqn2, ivfTYNl(j10))) {
                    iMpOqqn2.q1ORKN();
                    return;
                } else {
                    this.oZ7qYn[iEImdmIyv] = null;
                    iMpOqqn2.q1ORKN();
                }
            } catch (Throwable th2) {
                iMpOqqn2.q1ORKN();
                throw th2;
            }
        }
        int iETQUrp = eTQUrp(this.qLLw0g, j10);
        this.dUI84.lock();
        try {
            long jRjljd6i = rjljd6i(j10) & (-12884901889L);
            rJCQt16(eImdmIyv(jRjljd6i), mK94T(jRjljd6i), jRjljd6i);
            this.yxejkub += iETQUrp;
            this.dUI84.unlock();
            if (byteBuffer == null || (deque = this.uYRSwDm) == null || deque.size() >= ItX6BnZf.c1pvtY) {
                return;
            }
            this.uYRSwDm.offer(byteBuffer);
        } catch (Throwable th3) {
            this.dUI84.unlock();
            throw th3;
        }
    }

    public void qLLw0g() {
        this.eszJ2B0a.dUI84(this);
    }

    public final void rJCQt16(int i10, int i11, long j10) {
        this.osx7Pl0E[this.eszJ2B0a.rtsRj.qLLw0g(i11)].eLbhX59K((int) (j10 >> 32));
        jAM6dcNA(i10, j10);
        if (i11 > 1) {
            jAM6dcNA(oyaOvpOs(i10, i11), j10);
        }
    }

    public final long rjljd6i(long j10) {
        return dUI84(oZ7qYn(j10));
    }

    public final void sMxPLer(long j10) {
        int iEImdmIyv = eImdmIyv(j10);
        int iMK94T = mK94T(j10);
        this.ivfTYNl.osx7Pl0E(iEImdmIyv);
        if (iMK94T > 1) {
            this.ivfTYNl.osx7Pl0E(oyaOvpOs(iEImdmIyv, iMK94T));
        }
    }

    public String toString() {
        int i10;
        if (this.zDWsfFRp) {
            i10 = this.yxejkub;
        } else {
            this.dUI84.lock();
            try {
                i10 = this.yxejkub;
                this.dUI84.unlock();
            } catch (Throwable th2) {
                this.dUI84.unlock();
                throw th2;
            }
        }
        return "Chunk(" + Integer.toHexString(System.identityHashCode(this)) + ": " + jdF33N(i10) + "%, " + (this.q1ORKN - i10) + '/' + this.q1ORKN + ')';
    }

    public final long uTIfLNK0(int i10) {
        return this.ivfTYNl.eLbhX59K(i10);
    }

    public void uYRSwDm(int i10) {
        this.rjljd6i.add(i10);
    }

    public void yxejkub(AliKj1I aliKj1I, ByteBuffer byteBuffer, long j10, int i10, PGzD6265 pGzD6265) {
        if (rtsRj(j10)) {
            mTWLV(aliKj1I, byteBuffer, j10, i10, pGzD6265);
        } else {
            aliKj1I.ixFdeR(this, byteBuffer, j10, eImdmIyv(j10) << this.qLLw0g, i10, eTQUrp(this.qLLw0g, j10), this.eszJ2B0a.eszJ2B0a.oyaOvpOs());
        }
    }

    public final long zDWsfFRp(int i10, IMpOqqn iMpOqqn) {
        long jELbhX59K = eLbhX59K(osx7Pl0E(i10));
        if (jELbhX59K < 0) {
            return -1L;
        }
        int iEImdmIyv = eImdmIyv(jELbhX59K);
        int iUTIfLNK0 = this.eszJ2B0a.rtsRj.uTIfLNK0(i10);
        int i11 = this.qLLw0g;
        IMpOqqn iMpOqqn2 = new IMpOqqn(iMpOqqn, this, i11, iEImdmIyv, eTQUrp(i11, jELbhX59K), iUTIfLNK0);
        this.oZ7qYn[iEImdmIyv] = iMpOqqn2;
        return iMpOqqn2.aXYSYCVY();
    }

    public void zPJpxWz(int i10) {
        this.rjljd6i.add(-i10);
    }

    public XR9Xco(Jg4Z0Io9 jg4Z0Io9, Object obj, Object obj2, int i10) {
        this.rjljd6i = p269io.netty.util.internal.U080F.iQPti();
        this.zDWsfFRp = true;
        this.eszJ2B0a = jg4Z0Io9;
        this.aXYSYCVY = obj;
        this.eLbhX59K = obj2;
        this.zPJpxWz = 0;
        this.qLLw0g = 0;
        this.uTIfLNK0 = 0;
        this.ivfTYNl = null;
        this.osx7Pl0E = null;
        this.dUI84 = null;
        this.oZ7qYn = null;
        this.q1ORKN = i10;
        this.uYRSwDm = null;
    }
}
