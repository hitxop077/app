package muq3905x;

import com.google.android.exoplayer2.FgkUs1;
import com.google.android.exoplayer2.HUx1xD;
import java.io.IOException;
import java.util.ArrayList;
import net.one97.paytm.nativesdk.Constants.SDKConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class N1vNRFSd extends W7Cnq5 {
    public long bsO5Vo;
    public final FgkUs1.LNd998w jAM6dcNA;
    public final boolean mTWLV;
    public long n84TFkA9;
    public AAnYcst oyaOvpOs;
    public final long q1ORKN;
    public final IMpOqqn qLLw0g;
    public final ArrayList rJCQt16;
    public MY3jR rtsRj;
    public final long uTIfLNK0;
    public final boolean uYRSwDm;
    public final boolean yxejkub;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst extends IOException {
        public static final int REASON_INVALID_PERIOD_COUNT = 0;
        public static final int REASON_NOT_SEEKABLE_TO_START = 1;
        public static final int REASON_START_EXCEEDS_END = 2;
        public final int reason;

        /* JADX WARN: Illegal instructions before constructor call */
        public AAnYcst(int i10) {
            String strValueOf = String.valueOf(getReasonDescription(i10));
            super(strValueOf.length() != 0 ? "Illegal clipping: ".concat(strValueOf) : new String("Illegal clipping: "));
            this.reason = i10;
        }

        private static String getReasonDescription(int i10) {
            if (i10 == 0) {
                return "invalid period count";
            }
            if (i10 != 1) {
                return i10 != 2 ? SDKConstants.UNKNOWN : "start exceeds end";
            }
            return "not seekable to start";
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR extends O5Z56VT6 {
        public final long fdmP9GD;
        public final boolean vskcqLTQ;
        public final long xINpNt2d;
        public final long zYD7SXW6;

        public MY3jR(FgkUs1 fgkUs1, long j10, long j11) throws AAnYcst {
            super(fgkUs1);
            boolean z10 = false;
            if (fgkUs1.uTIfLNK0() != 1) {
                throw new AAnYcst(0);
            }
            FgkUs1.LNd998w lNd998wJAM6dcNA = fgkUs1.jAM6dcNA(0, new FgkUs1.LNd998w());
            long jMax = Math.max(0L, j10);
            if (!lNd998wJAM6dcNA.ca3iT && jMax != 0 && !lNd998wJAM6dcNA.pz7TsV) {
                throw new AAnYcst(1);
            }
            long jMax2 = j11 == Long.MIN_VALUE ? lNd998wJAM6dcNA.xnFvJEz : Math.max(0L, j11);
            long j12 = lNd998wJAM6dcNA.xnFvJEz;
            if (j12 != -9223372036854775807L) {
                jMax2 = jMax2 > j12 ? j12 : jMax2;
                if (jMax > jMax2) {
                    throw new AAnYcst(2);
                }
            }
            this.zYD7SXW6 = jMax;
            this.xINpNt2d = jMax2;
            this.fdmP9GD = jMax2 == -9223372036854775807L ? -9223372036854775807L : jMax2 - jMax;
            if (lNd998wJAM6dcNA.dNE3s && (jMax2 == -9223372036854775807L || (j12 != -9223372036854775807L && jMax2 == j12))) {
                z10 = true;
            }
            this.vskcqLTQ = z10;
        }

        @Override // muq3905x.O5Z56VT6, com.google.android.exoplayer2.FgkUs1
        public FgkUs1.AAnYcst qLLw0g(int i10, FgkUs1.AAnYcst aAnYcst, boolean z10) {
            this.gmzPK.qLLw0g(0, aAnYcst, z10);
            long jRJCQt16 = aAnYcst.rJCQt16() - this.zYD7SXW6;
            long j10 = this.fdmP9GD;
            return aAnYcst.bsO5Vo(aAnYcst.njNibPNp, aAnYcst.vo5p9AUA, 0, j10 != -9223372036854775807L ? j10 - jRJCQt16 : -9223372036854775807L, jRJCQt16);
        }

        @Override // muq3905x.O5Z56VT6, com.google.android.exoplayer2.FgkUs1
        public FgkUs1.LNd998w rtsRj(int i10, FgkUs1.LNd998w lNd998w, long j10) {
            this.gmzPK.rtsRj(0, lNd998w, 0L);
            long j11 = lNd998w.ytgMq;
            long j12 = this.zYD7SXW6;
            lNd998w.ytgMq = j11 + j12;
            lNd998w.xnFvJEz = this.fdmP9GD;
            lNd998w.dNE3s = this.vskcqLTQ;
            long j13 = lNd998w.bBHqyf;
            if (j13 != -9223372036854775807L) {
                long jMax = Math.max(j13, j12);
                lNd998w.bBHqyf = jMax;
                long j14 = this.xINpNt2d;
                if (j14 != -9223372036854775807L) {
                    jMax = Math.min(jMax, j14);
                }
                lNd998w.bBHqyf = jMax - this.zYD7SXW6;
            }
            long jRD35B = t3jmd7k.YcaGN.rD35B(this.zYD7SXW6);
            long j15 = lNd998w.xINpNt2d;
            if (j15 != -9223372036854775807L) {
                lNd998w.xINpNt2d = j15 + jRD35B;
            }
            long j16 = lNd998w.fdmP9GD;
            if (j16 != -9223372036854775807L) {
                lNd998w.fdmP9GD = j16 + jRD35B;
            }
            return lNd998w;
        }
    }

    public N1vNRFSd(IMpOqqn iMpOqqn, long j10, long j11, boolean z10, boolean z11, boolean z12) {
        t3jmd7k.MY3jR.eszJ2B0a(j10 >= 0);
        this.qLLw0g = (IMpOqqn) t3jmd7k.MY3jR.ivfTYNl(iMpOqqn);
        this.q1ORKN = j10;
        this.uTIfLNK0 = j11;
        this.uYRSwDm = z10;
        this.yxejkub = z11;
        this.mTWLV = z12;
        this.rJCQt16 = new ArrayList();
        this.jAM6dcNA = new FgkUs1.LNd998w();
    }

    @Override // muq3905x.IMpOqqn
    public HUx1xD aXYSYCVY() {
        return this.qLLw0g.aXYSYCVY();
    }

    @Override // muq3905x.W7Cnq5, muq3905x.MY3jR
    public void c1pvtY(ay2txtgj.I1KGSb0S i1KGSb0S) {
        super.c1pvtY(i1KGSb0S);
        fk0tr(null, this.qLLw0g);
    }

    public final void egsKh(FgkUs1 fgkUs1) {
        long j10;
        fgkUs1.jAM6dcNA(0, this.jAM6dcNA);
        long jOZ7qYn = this.jAM6dcNA.oZ7qYn();
        long j11 = Long.MIN_VALUE;
        if (this.rtsRj == null || this.rJCQt16.isEmpty() || this.yxejkub) {
            j10 = this.q1ORKN;
            long j12 = this.uTIfLNK0;
            if (this.mTWLV) {
                long jOsx7Pl0E = this.jAM6dcNA.osx7Pl0E();
                j10 += jOsx7Pl0E;
                j12 += jOsx7Pl0E;
            }
            this.n84TFkA9 = jOZ7qYn + j10;
            this.bsO5Vo = this.uTIfLNK0 != Long.MIN_VALUE ? jOZ7qYn + j12 : Long.MIN_VALUE;
            int size = this.rJCQt16.size();
            for (int i10 = 0; i10 < size; i10++) {
                ((LNd998w) this.rJCQt16.get(i10)).jAM6dcNA(this.n84TFkA9, this.bsO5Vo);
            }
            j11 = j12;
        } else {
            j10 = this.n84TFkA9 - jOZ7qYn;
            if (this.uTIfLNK0 != Long.MIN_VALUE) {
                j11 = this.bsO5Vo - jOZ7qYn;
            }
        }
        try {
            MY3jR mY3jR = new MY3jR(fgkUs1, j10, j11);
            this.rtsRj = mY3jR;
            eImdmIyv(mY3jR);
        } catch (AAnYcst e10) {
            this.oyaOvpOs = e10;
            for (int i11 = 0; i11 < this.rJCQt16.size(); i11++) {
                ((LNd998w) this.rJCQt16.get(i11)).uYRSwDm(this.oyaOvpOs);
            }
        }
    }

    @Override // muq3905x.IMpOqqn
    public LksRT6 eszJ2B0a(IMpOqqn.AAnYcst aAnYcst, ay2txtgj.AAnYcst aAnYcst2, long j10) {
        LNd998w lNd998w = new LNd998w(this.qLLw0g.eszJ2B0a(aAnYcst, aAnYcst2, j10), this.uYRSwDm, this.n84TFkA9, this.bsO5Vo);
        this.rJCQt16.add(lNd998w);
        return lNd998w;
    }

    @Override // muq3905x.W7Cnq5, muq3905x.MY3jR
    public void mK94T() {
        super.mK94T();
        this.oyaOvpOs = null;
        this.rtsRj = null;
    }

    @Override // muq3905x.IMpOqqn
    public void oZ7qYn(LksRT6 lksRT6) {
        t3jmd7k.MY3jR.osx7Pl0E(this.rJCQt16.remove(lksRT6));
        this.qLLw0g.oZ7qYn(((LNd998w) lksRT6).njNibPNp);
        if (!this.rJCQt16.isEmpty() || this.yxejkub) {
            return;
        }
        egsKh(((MY3jR) t3jmd7k.MY3jR.ivfTYNl(this.rtsRj)).gmzPK);
    }

    @Override // muq3905x.W7Cnq5, muq3905x.IMpOqqn
    public void osx7Pl0E() throws AAnYcst {
        AAnYcst aAnYcst = this.oyaOvpOs;
        if (aAnYcst != null) {
            throw aAnYcst;
        }
        super.osx7Pl0E();
    }

    @Override // muq3905x.W7Cnq5
    /* JADX INFO: renamed from: z3luKc, reason: merged with bridge method [inline-methods] */
    public void gA0EO(Void r10, IMpOqqn iMpOqqn, FgkUs1 fgkUs1) {
        if (this.oyaOvpOs != null) {
            return;
        }
        egsKh(fgkUs1);
    }
}
