package muq3905x;

import com.google.android.exoplayer2.ANa7XE;
import com.google.android.exoplayer2.LzHtV;
import com.google.android.exoplayer2.S9Hj6Bxi;
import kotlin.jvm.internal.LongCompanionObject;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class LNd998w implements LksRT6, LksRT6.MY3jR {
    public long fdmP9GD;
    public MY3jR[] gmzPK = new MY3jR[0];
    public final LksRT6 njNibPNp;
    public LksRT6.MY3jR vo5p9AUA;
    public N1vNRFSd.AAnYcst vskcqLTQ;
    public long xINpNt2d;
    public long zYD7SXW6;

    /* JADX INFO: compiled from: Obfuscated */
    public final class MY3jR implements FsJiNjAN {
        public boolean aXYSYCVY;
        public final FsJiNjAN eszJ2B0a;

        public MY3jR(FsJiNjAN fsJiNjAN) {
            this.eszJ2B0a = fsJiNjAN;
        }

        @Override // muq3905x.FsJiNjAN
        public void aXYSYCVY() {
            this.eszJ2B0a.aXYSYCVY();
        }

        @Override // muq3905x.FsJiNjAN
        public int eLbhX59K(ANa7XE aNa7XE, btej7.W7Cnq5 w7Cnq5, int i10) {
            if (LNd998w.this.q1ORKN()) {
                return -3;
            }
            if (this.aXYSYCVY) {
                w7Cnq5.jAM6dcNA(4);
                return -4;
            }
            int iELbhX59K = this.eszJ2B0a.eLbhX59K(aNa7XE, w7Cnq5, i10);
            if (iELbhX59K == -5) {
                LzHtV lzHtV = (LzHtV) t3jmd7k.MY3jR.ivfTYNl(aNa7XE.aXYSYCVY);
                int i11 = lzHtV.egwiL;
                if (i11 != 0 || lzHtV.hPPIn != 0) {
                    LNd998w lNd998w = LNd998w.this;
                    if (lNd998w.xINpNt2d != 0) {
                        i11 = 0;
                    }
                    aNa7XE.aXYSYCVY = lzHtV.aXYSYCVY().ydGaB1bU(i11).aNB31q(lNd998w.fdmP9GD == Long.MIN_VALUE ? lzHtV.hPPIn : 0).gA0EO();
                }
                return -5;
            }
            LNd998w lNd998w2 = LNd998w.this;
            long j10 = lNd998w2.fdmP9GD;
            if (j10 == Long.MIN_VALUE || ((iELbhX59K != -4 || w7Cnq5.xINpNt2d < j10) && !(iELbhX59K == -3 && lNd998w2.aXYSYCVY() == Long.MIN_VALUE && !w7Cnq5.zYD7SXW6))) {
                return iELbhX59K;
            }
            w7Cnq5.zPJpxWz();
            w7Cnq5.jAM6dcNA(4);
            this.aXYSYCVY = true;
            return -4;
        }

        @Override // muq3905x.FsJiNjAN
        public boolean eszJ2B0a() {
            return !LNd998w.this.q1ORKN() && this.eszJ2B0a.eszJ2B0a();
        }

        public void ivfTYNl() {
            this.aXYSYCVY = false;
        }

        @Override // muq3905x.FsJiNjAN
        public int zDWsfFRp(long j10) {
            if (LNd998w.this.q1ORKN()) {
                return -3;
            }
            return this.eszJ2B0a.zDWsfFRp(j10);
        }
    }

    public LNd998w(LksRT6 lksRT6, boolean z10, long j10, long j11) {
        this.njNibPNp = lksRT6;
        this.zYD7SXW6 = z10 ? j10 : -9223372036854775807L;
        this.xINpNt2d = j10;
        this.fdmP9GD = j11;
    }

    public static boolean rJCQt16(long j10, nr8mxeqi.Gyx10a[] gyx10aArr) {
        if (j10 != 0) {
            for (nr8mxeqi.Gyx10a gyx10a : gyx10aArr) {
                if (gyx10a != null) {
                    LzHtV lzHtVOZ7qYn = gyx10a.oZ7qYn();
                    if (!t3jmd7k.XR9Xco.eszJ2B0a(lzHtVOZ7qYn.ca3iT, lzHtVOZ7qYn.dNE3s)) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    @Override // muq3905x.LksRT6, muq3905x.Kuh1mAB7
    public long aXYSYCVY() {
        long jAXYSYCVY = this.njNibPNp.aXYSYCVY();
        if (jAXYSYCVY != Long.MIN_VALUE) {
            long j10 = this.fdmP9GD;
            if (j10 == Long.MIN_VALUE || jAXYSYCVY < j10) {
                return jAXYSYCVY;
            }
        }
        return Long.MIN_VALUE;
    }

    @Override // muq3905x.LksRT6.MY3jR
    public void dUI84(LksRT6 lksRT6) {
        if (this.vskcqLTQ != null) {
            return;
        }
        ((LksRT6.MY3jR) t3jmd7k.MY3jR.ivfTYNl(this.vo5p9AUA)).dUI84(this);
    }

    @Override // muq3905x.LksRT6, muq3905x.Kuh1mAB7
    public void eLbhX59K(long j10) {
        this.njNibPNp.eLbhX59K(j10);
    }

    @Override // muq3905x.LksRT6, muq3905x.Kuh1mAB7
    public boolean eszJ2B0a(long j10) {
        return this.njNibPNp.eszJ2B0a(j10);
    }

    @Override // muq3905x.LksRT6, muq3905x.Kuh1mAB7
    public boolean ivfTYNl() {
        return this.njNibPNp.ivfTYNl();
    }

    public void jAM6dcNA(long j10, long j11) {
        this.xINpNt2d = j10;
        this.fdmP9GD = j11;
    }

    @Override // muq3905x.LksRT6
    public Db8eU7XV mTWLV() {
        return this.njNibPNp.mTWLV();
    }

    @Override // muq3905x.LksRT6
    public void n84TFkA9(long j10, boolean z10) {
        this.njNibPNp.n84TFkA9(j10, z10);
    }

    @Override // muq3905x.LksRT6
    public void oZ7qYn(LksRT6.MY3jR mY3jR, long j10) {
        this.vo5p9AUA = mY3jR;
        this.njNibPNp.oZ7qYn(this, j10);
    }

    @Override // muq3905x.LksRT6
    public void oyaOvpOs() throws N1vNRFSd.AAnYcst {
        N1vNRFSd.AAnYcst aAnYcst = this.vskcqLTQ;
        if (aAnYcst != null) {
            throw aAnYcst;
        }
        this.njNibPNp.oyaOvpOs();
    }

    public boolean q1ORKN() {
        return this.zYD7SXW6 != -9223372036854775807L;
    }

    @Override // muq3905x.LksRT6
    public long qLLw0g() {
        if (q1ORKN()) {
            long j10 = this.zYD7SXW6;
            this.zYD7SXW6 = -9223372036854775807L;
            long jQLLw0g = qLLw0g();
            return jQLLw0g != -9223372036854775807L ? jQLLw0g : j10;
        }
        long jQLLw0g2 = this.njNibPNp.qLLw0g();
        if (jQLLw0g2 == -9223372036854775807L) {
            return -9223372036854775807L;
        }
        t3jmd7k.MY3jR.osx7Pl0E(jQLLw0g2 >= this.xINpNt2d);
        long j11 = this.fdmP9GD;
        t3jmd7k.MY3jR.osx7Pl0E(j11 == Long.MIN_VALUE || jQLLw0g2 <= j11);
        return jQLLw0g2;
    }

    /* JADX WARN: Code duplicated, block: B:16:0x0034  */
    @Override // muq3905x.LksRT6
    public long rjljd6i(long j10) {
        this.zYD7SXW6 = -9223372036854775807L;
        boolean z10 = false;
        for (MY3jR mY3jR : this.gmzPK) {
            if (mY3jR != null) {
                mY3jR.ivfTYNl();
            }
        }
        long jRjljd6i = this.njNibPNp.rjljd6i(j10);
        if (jRjljd6i == j10) {
            z10 = true;
        } else if (jRjljd6i >= this.xINpNt2d) {
            long j11 = this.fdmP9GD;
            if (j11 == Long.MIN_VALUE || jRjljd6i <= j11) {
                z10 = true;
            }
        }
        t3jmd7k.MY3jR.osx7Pl0E(z10);
        return jRjljd6i;
    }

    @Override // muq3905x.LksRT6
    public long rtsRj(long j10, S9Hj6Bxi s9Hj6Bxi) {
        long j11 = this.xINpNt2d;
        if (j10 == j11) {
            return j11;
        }
        return this.njNibPNp.rtsRj(j10, zPJpxWz(j10, s9Hj6Bxi));
    }

    @Override // muq3905x.Kuh1mAB7.MY3jR
    /* JADX INFO: renamed from: uTIfLNK0, reason: merged with bridge method [inline-methods] */
    public void osx7Pl0E(LksRT6 lksRT6) {
        ((LksRT6.MY3jR) t3jmd7k.MY3jR.ivfTYNl(this.vo5p9AUA)).osx7Pl0E(this);
    }

    public void uYRSwDm(N1vNRFSd.AAnYcst aAnYcst) {
        this.vskcqLTQ = aAnYcst;
    }

    /* JADX WARN: Code duplicated, block: B:16:0x003d  */
    /* JADX WARN: Code duplicated, block: B:27:0x005d  */
    @Override // muq3905x.LksRT6
    public long yxejkub(nr8mxeqi.Gyx10a[] gyx10aArr, boolean[] zArr, FsJiNjAN[] fsJiNjANArr, boolean[] zArr2, long j10) {
        long j11;
        boolean z10;
        this.gmzPK = new MY3jR[fsJiNjANArr.length];
        FsJiNjAN[] fsJiNjANArr2 = new FsJiNjAN[fsJiNjANArr.length];
        int i10 = 0;
        while (true) {
            FsJiNjAN fsJiNjAN = null;
            if (i10 >= fsJiNjANArr.length) {
                break;
            }
            MY3jR[] mY3jRArr = this.gmzPK;
            MY3jR mY3jR = (MY3jR) fsJiNjANArr[i10];
            mY3jRArr[i10] = mY3jR;
            if (mY3jR != null) {
                fsJiNjAN = mY3jR.eszJ2B0a;
            }
            fsJiNjANArr2[i10] = fsJiNjAN;
            i10++;
        }
        long jYxejkub = this.njNibPNp.yxejkub(gyx10aArr, zArr, fsJiNjANArr2, zArr2, j10);
        if (q1ORKN()) {
            long j12 = this.xINpNt2d;
            if (j10 == j12 && rJCQt16(j12, gyx10aArr)) {
                j11 = jYxejkub;
            } else {
                j11 = -9223372036854775807L;
            }
        } else {
            j11 = -9223372036854775807L;
        }
        this.zYD7SXW6 = j11;
        if (jYxejkub != j10) {
            if (jYxejkub >= this.xINpNt2d) {
                long j13 = this.fdmP9GD;
                z10 = j13 == Long.MIN_VALUE || jYxejkub <= j13;
            }
        }
        t3jmd7k.MY3jR.osx7Pl0E(z10);
        for (int i11 = 0; i11 < fsJiNjANArr.length; i11++) {
            FsJiNjAN fsJiNjAN2 = fsJiNjANArr2[i11];
            if (fsJiNjAN2 == null) {
                this.gmzPK[i11] = null;
            } else {
                MY3jR[] mY3jRArr2 = this.gmzPK;
                MY3jR mY3jR2 = mY3jRArr2[i11];
                if (mY3jR2 == null || mY3jR2.eszJ2B0a != fsJiNjAN2) {
                    mY3jRArr2[i11] = new MY3jR(fsJiNjAN2);
                }
            }
            fsJiNjANArr[i11] = this.gmzPK[i11];
        }
        return jYxejkub;
    }

    @Override // muq3905x.LksRT6, muq3905x.Kuh1mAB7
    public long zDWsfFRp() {
        long jZDWsfFRp = this.njNibPNp.zDWsfFRp();
        if (jZDWsfFRp != Long.MIN_VALUE) {
            long j10 = this.fdmP9GD;
            if (j10 == Long.MIN_VALUE || jZDWsfFRp < j10) {
                return jZDWsfFRp;
            }
        }
        return Long.MIN_VALUE;
    }

    public final S9Hj6Bxi zPJpxWz(long j10, S9Hj6Bxi s9Hj6Bxi) {
        long jRJCQt16 = t3jmd7k.YcaGN.rJCQt16(s9Hj6Bxi.eszJ2B0a, 0L, j10 - this.xINpNt2d);
        long j11 = s9Hj6Bxi.aXYSYCVY;
        long j12 = this.fdmP9GD;
        long jRJCQt17 = t3jmd7k.YcaGN.rJCQt16(j11, 0L, j12 == Long.MIN_VALUE ? LongCompanionObject.MAX_VALUE : j12 - j10);
        return (jRJCQt16 == s9Hj6Bxi.eszJ2B0a && jRJCQt17 == s9Hj6Bxi.aXYSYCVY) ? s9Hj6Bxi : new S9Hj6Bxi(jRJCQt16, jRJCQt17);
    }
}
