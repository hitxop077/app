package muq3905x;

import com.google.android.exoplayer2.ANa7XE;
import com.google.android.exoplayer2.LzHtV;
import com.google.android.exoplayer2.drm.DrmInitData;
import kotlin.jvm.internal.LongCompanionObject;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public class BgOcqi implements l1vhbl.LksRT6 {
    public LzHtV dUI84;
    public LzHtV eTQUrp;
    public final YcaGN eszJ2B0a;
    public long fk0tr;
    public boolean gA0EO;
    public final com.google.android.exoplayer2.drm.N1vNRFSd.MY3jR ivfTYNl;
    public int jAM6dcNA;
    public boolean jdF33N;
    public boolean mK94T;
    public int mTWLV;
    public LzHtV nyeBEo;
    public com.google.android.exoplayer2.drm.LNd998w oZ7qYn;
    public LNd998w osx7Pl0E;
    public int rJCQt16;
    public int rtsRj;
    public boolean sMxPLer;
    public int wtGiK9b;
    public boolean z3luKc;
    public final com.google.android.exoplayer2.drm.XbU7b zDWsfFRp;
    public final AAnYcst aXYSYCVY = new AAnYcst();
    public int rjljd6i = 1000;
    public int[] zPJpxWz = new int[1000];
    public long[] qLLw0g = new long[1000];
    public long[] uYRSwDm = new long[1000];
    public int[] uTIfLNK0 = new int[1000];
    public int[] q1ORKN = new int[1000];
    public l1vhbl.LksRT6.MY3jR[] yxejkub = new l1vhbl.LksRT6.MY3jR[1000];
    public final VX4rr eLbhX59K = new VX4rr(new t3jmd7k.GU39Hcg() { // from class: muq3905x.CWlPQz9u
        @Override // t3jmd7k.GU39Hcg
        public final void accept(Object obj) {
            ((BgOcqi.RFQ3AA8) obj).aXYSYCVY.release();
        }
    });
    public long oyaOvpOs = Long.MIN_VALUE;
    public long n84TFkA9 = Long.MIN_VALUE;
    public long bsO5Vo = Long.MIN_VALUE;
    public boolean eImdmIyv = true;
    public boolean c1pvtY = true;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst {
        public long aXYSYCVY;
        public l1vhbl.LksRT6.MY3jR eLbhX59K;
        public int eszJ2B0a;
    }

    /* JADX INFO: compiled from: Obfuscated */
    public interface LNd998w {
        void dUI84(LzHtV lzHtV);
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class RFQ3AA8 {
        public final com.google.android.exoplayer2.drm.XbU7b.AAnYcst aXYSYCVY;
        public final LzHtV eszJ2B0a;

        public RFQ3AA8(LzHtV lzHtV, com.google.android.exoplayer2.drm.XbU7b.AAnYcst aAnYcst) {
            this.eszJ2B0a = lzHtV;
            this.aXYSYCVY = aAnYcst;
        }
    }

    public BgOcqi(ay2txtgj.AAnYcst aAnYcst, com.google.android.exoplayer2.drm.XbU7b xbU7b, com.google.android.exoplayer2.drm.N1vNRFSd.MY3jR mY3jR) {
        this.zDWsfFRp = xbU7b;
        this.ivfTYNl = mY3jR;
        this.eszJ2B0a = new YcaGN(aAnYcst);
    }

    public static BgOcqi qLLw0g(ay2txtgj.AAnYcst aAnYcst, com.google.android.exoplayer2.drm.XbU7b xbU7b, com.google.android.exoplayer2.drm.N1vNRFSd.MY3jR mY3jR) {
        return new BgOcqi(aAnYcst, (com.google.android.exoplayer2.drm.XbU7b) t3jmd7k.MY3jR.ivfTYNl(xbU7b), (com.google.android.exoplayer2.drm.N1vNRFSd.MY3jR) t3jmd7k.MY3jR.ivfTYNl(mY3jR));
    }

    public final synchronized void aNB31q() {
        this.rtsRj = 0;
        this.eszJ2B0a.uYRSwDm();
    }

    @Override // l1vhbl.LksRT6
    public final void aXYSYCVY(LzHtV lzHtV) {
        LzHtV lzHtVRtsRj = rtsRj(lzHtV);
        this.mK94T = false;
        this.eTQUrp = lzHtV;
        boolean zM7KrVcu = m7KrVcu(lzHtVRtsRj);
        LNd998w lNd998w = this.osx7Pl0E;
        if (lNd998w == null || !zM7KrVcu) {
            return;
        }
        lNd998w.dUI84(lzHtVRtsRj);
    }

    public final long bsO5Vo(int i10) {
        long jMax = Long.MIN_VALUE;
        if (i10 == 0) {
            return Long.MIN_VALUE;
        }
        int iC1pvtY = c1pvtY(i10 - 1);
        for (int i11 = 0; i11 < i10; i11++) {
            jMax = Math.max(jMax, this.uYRSwDm[iC1pvtY]);
            if ((this.uTIfLNK0[iC1pvtY] & 1) != 0) {
                return jMax;
            }
            iC1pvtY--;
            if (iC1pvtY == -1) {
                iC1pvtY = this.rjljd6i - 1;
            }
        }
        return jMax;
    }

    public final int c1pvtY(int i10) {
        int i11 = this.jAM6dcNA + i10;
        int i12 = this.rjljd6i;
        return i11 < i12 ? i11 : i11 - i12;
    }

    public void ceTXybVl() {
        mTWLV();
        myMyVU();
    }

    public int d3penA(ANa7XE aNa7XE, btej7.W7Cnq5 w7Cnq5, int i10, boolean z10) {
        int iEgsKh = egsKh(aNa7XE, w7Cnq5, (i10 & 2) != 0, z10, this.aXYSYCVY);
        if (iEgsKh == -4 && !w7Cnq5.yxejkub()) {
            boolean z11 = (i10 & 1) != 0;
            if ((i10 & 4) == 0) {
                if (z11) {
                    this.eszJ2B0a.ivfTYNl(w7Cnq5, this.aXYSYCVY);
                } else {
                    this.eszJ2B0a.q1ORKN(w7Cnq5, this.aXYSYCVY);
                }
            }
            if (!z11) {
                this.rtsRj++;
            }
        }
        return iEgsKh;
    }

    public final synchronized int eImdmIyv(long j10, boolean z10) throws Throwable {
        Throwable th2;
        try {
            try {
                int iC1pvtY = c1pvtY(this.rtsRj);
                if (!nyeBEo() || j10 < this.uYRSwDm[iC1pvtY]) {
                    return 0;
                }
                if (j10 <= this.bsO5Vo || !z10) {
                    int iJAM6dcNA = jAM6dcNA(iC1pvtY, this.mTWLV - this.rtsRj, j10, true);
                    if (iJAM6dcNA == -1) {
                        return 0;
                    }
                    return iJAM6dcNA;
                }
                try {
                    return this.mTWLV - this.rtsRj;
                } catch (Throwable th3) {
                    th2 = th3;
                }
            } catch (Throwable th4) {
                th = th4;
                th2 = th;
            }
        } catch (Throwable th5) {
            th = th5;
        }
        throw th2;
    }

    public final int eTQUrp() {
        return this.rJCQt16 + this.mTWLV;
    }

    public final synchronized int egsKh(ANa7XE aNa7XE, btej7.W7Cnq5 w7Cnq5, boolean z10, boolean z11, AAnYcst aAnYcst) {
        try {
            w7Cnq5.zYD7SXW6 = false;
            if (!nyeBEo()) {
                if (!z11 && !this.sMxPLer) {
                    LzHtV lzHtV = this.nyeBEo;
                    if (lzHtV == null || (!z10 && lzHtV == this.dUI84)) {
                        return -3;
                    }
                    z3luKc((LzHtV) t3jmd7k.MY3jR.ivfTYNl(lzHtV), aNa7XE);
                    return -5;
                }
                w7Cnq5.jAM6dcNA(4);
                return -4;
            }
            LzHtV lzHtV2 = ((RFQ3AA8) this.eLbhX59K.ivfTYNl(sMxPLer())).eszJ2B0a;
            if (!z10 && lzHtV2 == this.dUI84) {
                int iC1pvtY = c1pvtY(this.rtsRj);
                if (!gA0EO(iC1pvtY)) {
                    w7Cnq5.zYD7SXW6 = true;
                    return -3;
                }
                w7Cnq5.jAM6dcNA(this.uTIfLNK0[iC1pvtY]);
                long j10 = this.uYRSwDm[iC1pvtY];
                w7Cnq5.xINpNt2d = j10;
                if (j10 < this.oyaOvpOs) {
                    w7Cnq5.rjljd6i(Integer.MIN_VALUE);
                }
                aAnYcst.eszJ2B0a = this.q1ORKN[iC1pvtY];
                aAnYcst.aXYSYCVY = this.qLLw0g[iC1pvtY];
                aAnYcst.eLbhX59K = this.yxejkub[iC1pvtY];
                return -4;
            }
            z3luKc(lzHtV2, aNa7XE);
            return -5;
        } catch (Throwable th2) {
            throw th2;
        }
    }

    @Override // l1vhbl.LksRT6
    public final int eszJ2B0a(ay2txtgj.Bv3FS bv3FS, int i10, boolean z10, int i11) {
        return this.eszJ2B0a.yxejkub(bv3FS, i10, z10);
    }

    public void f4bPf() {
        ydGaB1bU(true);
        myMyVU();
    }

    public final synchronized boolean fIz14cTt(long j10, boolean z10) throws Throwable {
        try {
            try {
                aNB31q();
                int iC1pvtY = c1pvtY(this.rtsRj);
                if (!nyeBEo() || j10 < this.uYRSwDm[iC1pvtY] || (j10 > this.bsO5Vo && !z10)) {
                    return false;
                }
                int iJAM6dcNA = jAM6dcNA(iC1pvtY, this.mTWLV - this.rtsRj, j10, true);
                if (iJAM6dcNA == -1) {
                    return false;
                }
                this.oyaOvpOs = j10;
                this.rtsRj += iJAM6dcNA;
                return true;
            } catch (Throwable th2) {
                th = th2;
                throw th;
            }
        } catch (Throwable th3) {
            th = th3;
        }
    }

    public void fk0tr() throws com.google.android.exoplayer2.drm.LNd998w.MY3jR {
        com.google.android.exoplayer2.drm.LNd998w lNd998w = this.oZ7qYn;
        if (lNd998w != null && lNd998w.getState() == 1) {
            throw ((com.google.android.exoplayer2.drm.LNd998w.MY3jR) t3jmd7k.MY3jR.ivfTYNl(this.oZ7qYn.aXYSYCVY()));
        }
    }

    public final boolean gA0EO(int i10) {
        com.google.android.exoplayer2.drm.LNd998w lNd998w = this.oZ7qYn;
        if (lNd998w == null || lNd998w.getState() == 4) {
            return true;
        }
        return (this.uTIfLNK0[i10] & 1073741824) == 0 && this.oZ7qYn.eLbhX59K();
    }

    /* JADX WARN: Code duplicated, block: B:9:0x000e  */
    public final synchronized void hOK23P5(int i10) {
        boolean z10;
        if (i10 >= 0) {
            try {
                if (this.rtsRj + i10 <= this.mTWLV) {
                    z10 = true;
                } else {
                    z10 = false;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        } else {
            z10 = false;
        }
        t3jmd7k.MY3jR.eszJ2B0a(z10);
        this.rtsRj += i10;
    }

    public final int jAM6dcNA(int i10, int i11, long j10, boolean z10) {
        int i12 = -1;
        for (int i13 = 0; i13 < i11; i13++) {
            long j11 = this.uYRSwDm[i10];
            if (j11 > j10) {
                break;
            }
            if (!z10 || (this.uTIfLNK0[i10] & 1) != 0) {
                if (j11 == j10) {
                    return i13;
                }
                i12 = i13;
            }
            i10++;
            if (i10 == this.rjljd6i) {
                i10 = 0;
            }
        }
        return i12;
    }

    public synchronized boolean jdF33N(boolean z10) {
        LzHtV lzHtV;
        boolean z11 = true;
        if (nyeBEo()) {
            if (((RFQ3AA8) this.eLbhX59K.ivfTYNl(sMxPLer())).eszJ2B0a != this.dUI84) {
                return true;
            }
            return gA0EO(c1pvtY(this.rtsRj));
        }
        if (!z10 && !this.sMxPLer && ((lzHtV = this.nyeBEo) == null || lzHtV == this.dUI84)) {
            z11 = false;
        }
        return z11;
    }

    public final synchronized boolean m7KrVcu(LzHtV lzHtV) {
        try {
            this.eImdmIyv = false;
            if (t3jmd7k.YcaGN.eLbhX59K(lzHtV, this.nyeBEo)) {
                return false;
            }
            if (this.eLbhX59K.dUI84() || !((RFQ3AA8) this.eLbhX59K.osx7Pl0E()).eszJ2B0a.equals(lzHtV)) {
                this.nyeBEo = lzHtV;
            } else {
                this.nyeBEo = ((RFQ3AA8) this.eLbhX59K.osx7Pl0E()).eszJ2B0a;
            }
            LzHtV lzHtV2 = this.nyeBEo;
            this.jdF33N = t3jmd7k.XR9Xco.eszJ2B0a(lzHtV2.ca3iT, lzHtV2.dNE3s);
            this.gA0EO = false;
            return true;
        } catch (Throwable th2) {
            throw th2;
        }
    }

    public final synchronized LzHtV mK94T() {
        return this.eImdmIyv ? null : this.nyeBEo;
    }

    public final void mTWLV() {
        this.eszJ2B0a.aXYSYCVY(uTIfLNK0());
    }

    public final void myMyVU() {
        com.google.android.exoplayer2.drm.LNd998w lNd998w = this.oZ7qYn;
        if (lNd998w != null) {
            lNd998w.eszJ2B0a(this.ivfTYNl);
            this.oZ7qYn = null;
            this.dUI84 = null;
        }
    }

    public final synchronized long n84TFkA9() {
        return Math.max(this.n84TFkA9, bsO5Vo(this.rtsRj));
    }

    public final boolean nyeBEo() {
        return this.rtsRj != this.mTWLV;
    }

    public final synchronized boolean oZ7qYn(long j10) {
        if (this.mTWLV == 0) {
            return j10 > this.n84TFkA9;
        }
        if (n84TFkA9() >= j10) {
            return false;
        }
        rJCQt16(this.rJCQt16 + zPJpxWz(j10));
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:24:0x005d  */
    @Override // l1vhbl.LksRT6
    public void osx7Pl0E(long j10, int i10, int i11, int i12, l1vhbl.LksRT6.MY3jR mY3jR) {
        int i13;
        if (this.mK94T) {
            aXYSYCVY((LzHtV) t3jmd7k.MY3jR.oZ7qYn(this.eTQUrp));
        }
        int i14 = i10 & 1;
        boolean z10 = i14 != 0;
        if (this.c1pvtY) {
            if (!z10) {
                return;
            } else {
                this.c1pvtY = false;
            }
        }
        long j11 = this.fk0tr + j10;
        if (!this.jdF33N) {
            i13 = i10;
        } else {
            if (j11 < this.oyaOvpOs) {
                return;
            }
            if (i14 == 0) {
                if (!this.gA0EO) {
                    String strValueOf = String.valueOf(this.nyeBEo);
                    StringBuilder sb2 = new StringBuilder(strValueOf.length() + 50);
                    sb2.append("Overriding unexpected non-sync sample for format: ");
                    sb2.append(strValueOf);
                    t3jmd7k.O5Z56VT6.rjljd6i("SampleQueue", sb2.toString());
                    this.gA0EO = true;
                }
                i13 = i10 | 1;
            } else {
                i13 = i10;
            }
        }
        if (this.z3luKc) {
            if (!z10 || !oZ7qYn(j11)) {
                return;
            } else {
                this.z3luKc = false;
            }
        }
        rjljd6i(j11, i13, (this.eszJ2B0a.zDWsfFRp() - ((long) i11)) - ((long) i12), i11, mY3jR);
    }

    public final synchronized long oyaOvpOs() {
        return this.bsO5Vo;
    }

    public final synchronized long q1ORKN(long j10, boolean z10, boolean z11) throws Throwable {
        Throwable th2;
        try {
            try {
                int i10 = this.mTWLV;
                if (i10 != 0) {
                    long[] jArr = this.uYRSwDm;
                    int i11 = this.jAM6dcNA;
                    if (j10 >= jArr[i11]) {
                        if (z11) {
                            try {
                                int i12 = this.rtsRj;
                                if (i12 != i10) {
                                    i10 = i12 + 1;
                                }
                            } catch (Throwable th3) {
                                th2 = th3;
                                throw th2;
                            }
                        }
                        int iJAM6dcNA = jAM6dcNA(i11, i10, j10, z10);
                        if (iJAM6dcNA == -1) {
                            return -1L;
                        }
                        return uYRSwDm(iJAM6dcNA);
                    }
                }
                return -1L;
            } catch (Throwable th4) {
                th = th4;
                th2 = th;
                throw th2;
            }
        } catch (Throwable th5) {
            th = th5;
            th2 = th;
            throw th2;
        }
    }

    public final long rJCQt16(int i10) {
        int iETQUrp = eTQUrp() - i10;
        boolean z10 = false;
        t3jmd7k.MY3jR.eszJ2B0a(iETQUrp >= 0 && iETQUrp <= this.mTWLV - this.rtsRj);
        int i11 = this.mTWLV - iETQUrp;
        this.mTWLV = i11;
        this.bsO5Vo = Math.max(this.n84TFkA9, bsO5Vo(i11));
        if (iETQUrp == 0 && this.sMxPLer) {
            z10 = true;
        }
        this.sMxPLer = z10;
        this.eLbhX59K.eLbhX59K(i10);
        int i12 = this.mTWLV;
        if (i12 == 0) {
            return 0L;
        }
        int iC1pvtY = c1pvtY(i12 - 1);
        return this.qLLw0g[iC1pvtY] + ((long) this.q1ORKN[iC1pvtY]);
    }

    public final synchronized void rjljd6i(long j10, int i10, long j11, int i11, l1vhbl.LksRT6.MY3jR mY3jR) {
        try {
            int i12 = this.mTWLV;
            if (i12 > 0) {
                int iC1pvtY = c1pvtY(i12 - 1);
                t3jmd7k.MY3jR.eszJ2B0a(this.qLLw0g[iC1pvtY] + ((long) this.q1ORKN[iC1pvtY]) <= j11);
            }
            this.sMxPLer = (536870912 & i10) != 0;
            this.bsO5Vo = Math.max(this.bsO5Vo, j10);
            int iC1pvtY2 = c1pvtY(this.mTWLV);
            this.uYRSwDm[iC1pvtY2] = j10;
            this.qLLw0g[iC1pvtY2] = j11;
            this.q1ORKN[iC1pvtY2] = i11;
            this.uTIfLNK0[iC1pvtY2] = i10;
            this.yxejkub[iC1pvtY2] = mY3jR;
            this.zPJpxWz[iC1pvtY2] = this.wtGiK9b;
            if (this.eLbhX59K.dUI84() || !((RFQ3AA8) this.eLbhX59K.osx7Pl0E()).eszJ2B0a.equals(this.nyeBEo)) {
                com.google.android.exoplayer2.drm.XbU7b xbU7b = this.zDWsfFRp;
                this.eLbhX59K.eszJ2B0a(eTQUrp(), new RFQ3AA8((LzHtV) t3jmd7k.MY3jR.ivfTYNl(this.nyeBEo), xbU7b != null ? xbU7b.eLbhX59K(this.ivfTYNl, this.nyeBEo) : com.google.android.exoplayer2.drm.XbU7b.AAnYcst.eszJ2B0a));
            }
            int i13 = this.mTWLV + 1;
            this.mTWLV = i13;
            int i14 = this.rjljd6i;
            if (i13 == i14) {
                int i15 = i14 + 1000;
                int[] iArr = new int[i15];
                long[] jArr = new long[i15];
                long[] jArr2 = new long[i15];
                int[] iArr2 = new int[i15];
                int[] iArr3 = new int[i15];
                l1vhbl.LksRT6.MY3jR[] mY3jRArr = new l1vhbl.LksRT6.MY3jR[i15];
                int i16 = this.jAM6dcNA;
                int i17 = i14 - i16;
                System.arraycopy(this.qLLw0g, i16, jArr, 0, i17);
                System.arraycopy(this.uYRSwDm, this.jAM6dcNA, jArr2, 0, i17);
                System.arraycopy(this.uTIfLNK0, this.jAM6dcNA, iArr2, 0, i17);
                System.arraycopy(this.q1ORKN, this.jAM6dcNA, iArr3, 0, i17);
                System.arraycopy(this.yxejkub, this.jAM6dcNA, mY3jRArr, 0, i17);
                System.arraycopy(this.zPJpxWz, this.jAM6dcNA, iArr, 0, i17);
                int i18 = this.jAM6dcNA;
                System.arraycopy(this.qLLw0g, 0, jArr, i17, i18);
                System.arraycopy(this.uYRSwDm, 0, jArr2, i17, i18);
                System.arraycopy(this.uTIfLNK0, 0, iArr2, i17, i18);
                System.arraycopy(this.q1ORKN, 0, iArr3, i17, i18);
                System.arraycopy(this.yxejkub, 0, mY3jRArr, i17, i18);
                System.arraycopy(this.zPJpxWz, 0, iArr, i17, i18);
                this.qLLw0g = jArr;
                this.uYRSwDm = jArr2;
                this.uTIfLNK0 = iArr2;
                this.q1ORKN = iArr3;
                this.yxejkub = mY3jRArr;
                this.zPJpxWz = iArr;
                this.jAM6dcNA = 0;
                this.rjljd6i = i15;
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }

    public final void rrOpSI(LNd998w lNd998w) {
        this.osx7Pl0E = lNd998w;
    }

    public LzHtV rtsRj(LzHtV lzHtV) {
        return (this.fk0tr == 0 || lzHtV.sRtu3PUY == LongCompanionObject.MAX_VALUE) ? lzHtV : lzHtV.aXYSYCVY().gbFHS2(lzHtV.sRtu3PUY + this.fk0tr).gA0EO();
    }

    public final int sMxPLer() {
        return this.rJCQt16 + this.rtsRj;
    }

    public final void sVizei(long j10) {
        this.oyaOvpOs = j10;
    }

    public final void sgXstV() {
        ydGaB1bU(false);
    }

    public final synchronized long uTIfLNK0() {
        int i10 = this.mTWLV;
        if (i10 == 0) {
            return -1L;
        }
        return uYRSwDm(i10);
    }

    public final long uYRSwDm(int i10) {
        this.n84TFkA9 = Math.max(this.n84TFkA9, bsO5Vo(i10));
        this.mTWLV -= i10;
        int i11 = this.rJCQt16 + i10;
        this.rJCQt16 = i11;
        int i12 = this.jAM6dcNA + i10;
        this.jAM6dcNA = i12;
        int i13 = this.rjljd6i;
        if (i12 >= i13) {
            this.jAM6dcNA = i12 - i13;
        }
        int i14 = this.rtsRj - i10;
        this.rtsRj = i14;
        if (i14 < 0) {
            this.rtsRj = 0;
        }
        this.eLbhX59K.zDWsfFRp(i11);
        if (this.mTWLV != 0) {
            return this.qLLw0g[this.jAM6dcNA];
        }
        int i15 = this.jAM6dcNA;
        if (i15 == 0) {
            i15 = this.rjljd6i;
        }
        int i16 = i15 - 1;
        return this.qLLw0g[i16] + ((long) this.q1ORKN[i16]);
    }

    public final synchronized boolean wtGiK9b() {
        return this.sMxPLer;
    }

    public void ydGaB1bU(boolean z10) {
        this.eszJ2B0a.uTIfLNK0();
        this.mTWLV = 0;
        this.rJCQt16 = 0;
        this.jAM6dcNA = 0;
        this.rtsRj = 0;
        this.c1pvtY = true;
        this.oyaOvpOs = Long.MIN_VALUE;
        this.n84TFkA9 = Long.MIN_VALUE;
        this.bsO5Vo = Long.MIN_VALUE;
        this.sMxPLer = false;
        this.eLbhX59K.aXYSYCVY();
        if (z10) {
            this.eTQUrp = null;
            this.nyeBEo = null;
            this.eImdmIyv = true;
        }
    }

    public final void yxejkub(long j10, boolean z10, boolean z11) {
        this.eszJ2B0a.aXYSYCVY(q1ORKN(j10, z10, z11));
    }

    public final void z3luKc(LzHtV lzHtV, ANa7XE aNa7XE) {
        LzHtV lzHtV2 = this.dUI84;
        boolean z10 = lzHtV2 == null;
        DrmInitData drmInitData = z10 ? null : lzHtV2.cOkM2;
        this.dUI84 = lzHtV;
        DrmInitData drmInitData2 = lzHtV.cOkM2;
        com.google.android.exoplayer2.drm.XbU7b xbU7b = this.zDWsfFRp;
        aNa7XE.aXYSYCVY = xbU7b != null ? lzHtV.eLbhX59K(xbU7b.zDWsfFRp(lzHtV)) : lzHtV;
        aNa7XE.eszJ2B0a = this.oZ7qYn;
        if (this.zDWsfFRp == null) {
            return;
        }
        if (z10 || !t3jmd7k.YcaGN.eLbhX59K(drmInitData, drmInitData2)) {
            com.google.android.exoplayer2.drm.LNd998w lNd998w = this.oZ7qYn;
            com.google.android.exoplayer2.drm.LNd998w lNd998wAXYSYCVY = this.zDWsfFRp.aXYSYCVY(this.ivfTYNl, lzHtV);
            this.oZ7qYn = lNd998wAXYSYCVY;
            aNa7XE.eszJ2B0a = lNd998wAXYSYCVY;
            if (lNd998w != null) {
                lNd998w.eszJ2B0a(this.ivfTYNl);
            }
        }
    }

    @Override // l1vhbl.LksRT6
    public final void zDWsfFRp(t3jmd7k.ZKBAd zKBAd, int i10, int i11) {
        this.eszJ2B0a.mTWLV(zKBAd, i10);
    }

    public final int zPJpxWz(long j10) {
        int i10 = this.mTWLV;
        int iC1pvtY = c1pvtY(i10 - 1);
        while (i10 > this.rtsRj && this.uYRSwDm[iC1pvtY] >= j10) {
            i10--;
            iC1pvtY--;
            if (iC1pvtY == -1) {
                iC1pvtY = this.rjljd6i - 1;
            }
        }
        return i10;
    }
}
