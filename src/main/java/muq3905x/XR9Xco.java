package muq3905x;

import android.util.Pair;
import com.google.android.exoplayer2.FgkUs1;
import com.google.android.exoplayer2.HUx1xD;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class XR9Xco extends W7Cnq5 {
    public boolean jAM6dcNA;
    public Jg4Z0Io9 mTWLV;
    public final boolean q1ORKN;
    public final IMpOqqn qLLw0g;
    public boolean rJCQt16;
    public boolean rtsRj;
    public final FgkUs1.LNd998w uTIfLNK0;
    public final FgkUs1.AAnYcst uYRSwDm;
    public MY3jR yxejkub;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst extends FgkUs1 {
        public final HUx1xD gmzPK;

        public AAnYcst(HUx1xD hUx1xD) {
            this.gmzPK = hUx1xD;
        }

        @Override // com.google.android.exoplayer2.FgkUs1
        public int osx7Pl0E(Object obj) {
            return obj == MY3jR.fdmP9GD ? 0 : -1;
        }

        @Override // com.google.android.exoplayer2.FgkUs1
        public int oyaOvpOs() {
            return 1;
        }

        @Override // com.google.android.exoplayer2.FgkUs1
        public FgkUs1.AAnYcst qLLw0g(int i10, FgkUs1.AAnYcst aAnYcst, boolean z10) {
            aAnYcst.sMxPLer(z10 ? 0 : null, z10 ? MY3jR.fdmP9GD : null, 0, -9223372036854775807L, 0L, p7ui0u6.RFQ3AA8.vskcqLTQ, true);
            return aAnYcst;
        }

        @Override // com.google.android.exoplayer2.FgkUs1
        public Object rJCQt16(int i10) {
            return MY3jR.fdmP9GD;
        }

        @Override // com.google.android.exoplayer2.FgkUs1
        public FgkUs1.LNd998w rtsRj(int i10, FgkUs1.LNd998w lNd998w, long j10) {
            lNd998w.qLLw0g(FgkUs1.LNd998w.lw3QOa, this.gmzPK, null, -9223372036854775807L, -9223372036854775807L, -9223372036854775807L, false, true, null, 0L, -9223372036854775807L, 0, 0, 0L);
            lNd998w.ca3iT = true;
            return lNd998w;
        }

        @Override // com.google.android.exoplayer2.FgkUs1
        public int uTIfLNK0() {
            return 1;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR extends O5Z56VT6 {
        public static final Object fdmP9GD = new Object();
        public final Object xINpNt2d;
        public final Object zYD7SXW6;

        public MY3jR(FgkUs1 fgkUs1, Object obj, Object obj2) {
            super(fgkUs1);
            this.zYD7SXW6 = obj;
            this.xINpNt2d = obj2;
        }

        public static MY3jR eTQUrp(HUx1xD hUx1xD) {
            return new MY3jR(new AAnYcst(hUx1xD), FgkUs1.LNd998w.lw3QOa, fdmP9GD);
        }

        public static MY3jR nyeBEo(FgkUs1 fgkUs1, Object obj, Object obj2) {
            return new MY3jR(fgkUs1, obj, obj2);
        }

        public MY3jR mK94T(FgkUs1 fgkUs1) {
            return new MY3jR(fgkUs1, this.zYD7SXW6, this.xINpNt2d);
        }

        @Override // muq3905x.O5Z56VT6, com.google.android.exoplayer2.FgkUs1
        public int osx7Pl0E(Object obj) {
            Object obj2;
            FgkUs1 fgkUs1 = this.gmzPK;
            if (fdmP9GD.equals(obj) && (obj2 = this.xINpNt2d) != null) {
                obj = obj2;
            }
            return fgkUs1.osx7Pl0E(obj);
        }

        @Override // muq3905x.O5Z56VT6, com.google.android.exoplayer2.FgkUs1
        public FgkUs1.AAnYcst qLLw0g(int i10, FgkUs1.AAnYcst aAnYcst, boolean z10) {
            this.gmzPK.qLLw0g(i10, aAnYcst, z10);
            if (t3jmd7k.YcaGN.eLbhX59K(aAnYcst.vo5p9AUA, this.xINpNt2d) && z10) {
                aAnYcst.vo5p9AUA = fdmP9GD;
            }
            return aAnYcst;
        }

        @Override // muq3905x.O5Z56VT6, com.google.android.exoplayer2.FgkUs1
        public Object rJCQt16(int i10) {
            Object objRJCQt16 = this.gmzPK.rJCQt16(i10);
            return t3jmd7k.YcaGN.eLbhX59K(objRJCQt16, this.xINpNt2d) ? fdmP9GD : objRJCQt16;
        }

        @Override // muq3905x.O5Z56VT6, com.google.android.exoplayer2.FgkUs1
        public FgkUs1.LNd998w rtsRj(int i10, FgkUs1.LNd998w lNd998w, long j10) {
            this.gmzPK.rtsRj(i10, lNd998w, j10);
            if (t3jmd7k.YcaGN.eLbhX59K(lNd998w.njNibPNp, this.zYD7SXW6)) {
                lNd998w.njNibPNp = FgkUs1.LNd998w.lw3QOa;
            }
            return lNd998w;
        }
    }

    public XR9Xco(IMpOqqn iMpOqqn, boolean z10) {
        this.qLLw0g = iMpOqqn;
        this.q1ORKN = z10 && iMpOqqn.uYRSwDm();
        this.uTIfLNK0 = new FgkUs1.LNd998w();
        this.uYRSwDm = new FgkUs1.AAnYcst();
        FgkUs1 fgkUs1DUI84 = iMpOqqn.dUI84();
        if (fgkUs1DUI84 == null) {
            this.yxejkub = MY3jR.eTQUrp(iMpOqqn.aXYSYCVY());
        } else {
            this.yxejkub = MY3jR.nyeBEo(fgkUs1DUI84, null, null);
            this.rtsRj = true;
        }
    }

    @Override // muq3905x.IMpOqqn
    public HUx1xD aXYSYCVY() {
        return this.qLLw0g.aXYSYCVY();
    }

    @Override // muq3905x.W7Cnq5, muq3905x.MY3jR
    public void c1pvtY(ay2txtgj.I1KGSb0S i1KGSb0S) {
        super.c1pvtY(i1KGSb0S);
        if (this.q1ORKN) {
            return;
        }
        this.rJCQt16 = true;
        fk0tr(null, this.qLLw0g);
    }

    public final Object ceTXybVl(Object obj) {
        return (this.yxejkub.xINpNt2d == null || !obj.equals(MY3jR.fdmP9GD)) ? obj : this.yxejkub.xINpNt2d;
    }

    @Override // muq3905x.W7Cnq5
    /* JADX INFO: renamed from: d3penA, reason: merged with bridge method [inline-methods] */
    public IMpOqqn.AAnYcst nyeBEo(Void r10, IMpOqqn.AAnYcst aAnYcst) {
        return aAnYcst.eLbhX59K(egsKh(aAnYcst.eszJ2B0a));
    }

    public final Object egsKh(Object obj) {
        return (this.yxejkub.xINpNt2d == null || !this.yxejkub.xINpNt2d.equals(obj)) ? obj : MY3jR.fdmP9GD;
    }

    public FgkUs1 f4bPf() {
        return this.yxejkub;
    }

    @Override // muq3905x.W7Cnq5, muq3905x.MY3jR
    public void mK94T() {
        this.jAM6dcNA = false;
        this.rJCQt16 = false;
        super.mK94T();
    }

    /* JADX WARN: Code duplicated, block: B:19:0x0074  */
    /* JADX WARN: Code duplicated, block: B:30:0x00bb  */
    /* JADX WARN: Code duplicated, block: B:32:? A[RETURN, SYNTHETIC] */
    @Override // muq3905x.W7Cnq5
    /* JADX INFO: renamed from: myMyVU, reason: merged with bridge method [inline-methods] */
    public void gA0EO(Void r13, IMpOqqn iMpOqqn, FgkUs1 fgkUs1) {
        long j10;
        IMpOqqn.AAnYcst aAnYcstELbhX59K;
        if (this.jAM6dcNA) {
            this.yxejkub = this.yxejkub.mK94T(fgkUs1);
            Jg4Z0Io9 jg4Z0Io9 = this.mTWLV;
            if (jg4Z0Io9 != null) {
                sgXstV(jg4Z0Io9.q1ORKN());
            }
        } else {
            if (!fgkUs1.n84TFkA9()) {
                fgkUs1.jAM6dcNA(0, this.uTIfLNK0);
                long jOsx7Pl0E = this.uTIfLNK0.osx7Pl0E();
                Object obj = this.uTIfLNK0.njNibPNp;
                Jg4Z0Io9 jg4Z0Io10 = this.mTWLV;
                if (jg4Z0Io10 != null) {
                    long jUTIfLNK0 = jg4Z0Io10.uTIfLNK0();
                    this.yxejkub.q1ORKN(this.mTWLV.njNibPNp.eszJ2B0a, this.uYRSwDm);
                    long jRJCQt16 = this.uYRSwDm.rJCQt16() + jUTIfLNK0;
                    if (jRJCQt16 != this.yxejkub.jAM6dcNA(0, this.uTIfLNK0).osx7Pl0E()) {
                        j10 = jRJCQt16;
                    } else {
                        j10 = jOsx7Pl0E;
                    }
                } else {
                    j10 = jOsx7Pl0E;
                }
                Pair pairUYRSwDm = fgkUs1.uYRSwDm(this.uTIfLNK0, this.uYRSwDm, 0, j10);
                Object obj2 = pairUYRSwDm.first;
                long jLongValue = ((Long) pairUYRSwDm.second).longValue();
                this.yxejkub = this.rtsRj ? this.yxejkub.mK94T(fgkUs1) : MY3jR.nyeBEo(fgkUs1, obj, obj2);
                Jg4Z0Io9 jg4Z0Io11 = this.mTWLV;
                if (jg4Z0Io11 != null) {
                    sgXstV(jLongValue);
                    IMpOqqn.AAnYcst aAnYcst = jg4Z0Io11.njNibPNp;
                    aAnYcstELbhX59K = aAnYcst.eLbhX59K(ceTXybVl(aAnYcst.eszJ2B0a));
                }
                this.rtsRj = true;
                this.jAM6dcNA = true;
                eImdmIyv(this.yxejkub);
                if (aAnYcstELbhX59K != null) {
                    ((Jg4Z0Io9) t3jmd7k.MY3jR.ivfTYNl(this.mTWLV)).zPJpxWz(aAnYcstELbhX59K);
                }
            }
            this.yxejkub = this.rtsRj ? this.yxejkub.mK94T(fgkUs1) : MY3jR.nyeBEo(fgkUs1, FgkUs1.LNd998w.lw3QOa, MY3jR.fdmP9GD);
        }
        aAnYcstELbhX59K = null;
        this.rtsRj = true;
        this.jAM6dcNA = true;
        eImdmIyv(this.yxejkub);
        if (aAnYcstELbhX59K != null) {
            ((Jg4Z0Io9) t3jmd7k.MY3jR.ivfTYNl(this.mTWLV)).zPJpxWz(aAnYcstELbhX59K);
        }
    }

    @Override // muq3905x.IMpOqqn
    public void oZ7qYn(LksRT6 lksRT6) {
        ((Jg4Z0Io9) lksRT6).bsO5Vo();
        if (lksRT6 == this.mTWLV) {
            this.mTWLV = null;
        }
    }

    public final void sgXstV(long j10) {
        Jg4Z0Io9 jg4Z0Io9 = this.mTWLV;
        int iOsx7Pl0E = this.yxejkub.osx7Pl0E(jg4Z0Io9.njNibPNp.eszJ2B0a);
        if (iOsx7Pl0E == -1) {
            return;
        }
        long j11 = this.yxejkub.zPJpxWz(iOsx7Pl0E, this.uYRSwDm).zYD7SXW6;
        if (j11 != -9223372036854775807L && j10 >= j11) {
            j10 = Math.max(0L, j11 - 1);
        }
        jg4Z0Io9.jAM6dcNA(j10);
    }

    @Override // muq3905x.IMpOqqn
    /* JADX INFO: renamed from: z3luKc, reason: merged with bridge method [inline-methods] */
    public Jg4Z0Io9 eszJ2B0a(IMpOqqn.AAnYcst aAnYcst, ay2txtgj.AAnYcst aAnYcst2, long j10) {
        Jg4Z0Io9 jg4Z0Io9 = new Jg4Z0Io9(aAnYcst, aAnYcst2, j10);
        jg4Z0Io9.sMxPLer(this.qLLw0g);
        if (this.jAM6dcNA) {
            jg4Z0Io9.zPJpxWz(aAnYcst.eLbhX59K(ceTXybVl(aAnYcst.eszJ2B0a)));
            return jg4Z0Io9;
        }
        this.mTWLV = jg4Z0Io9;
        if (!this.rJCQt16) {
            this.rJCQt16 = true;
            fk0tr(null, this.qLLw0g);
        }
        return jg4Z0Io9;
    }

    @Override // muq3905x.W7Cnq5, muq3905x.IMpOqqn
    public void osx7Pl0E() {
    }
}
