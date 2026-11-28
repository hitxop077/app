package muq3905x;

import com.google.android.exoplayer2.FgkUs1;
import com.google.android.exoplayer2.HUx1xD;
import com.google.common.collect.CkUmZ9;
import com.google.common.collect.Ncz6mJ;
import java.io.IOException;
import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class AfGFIA extends W7Cnq5 {
    public static final HUx1xD bsO5Vo = new HUx1xD.RFQ3AA8().zDWsfFRp("MergingMediaSource").eszJ2B0a();
    public final Ncz6mJ jAM6dcNA;
    public final HicDZW mTWLV;
    public AAnYcst n84TFkA9;
    public long[][] oyaOvpOs;
    public final boolean q1ORKN;
    public final boolean qLLw0g;
    public final Map rJCQt16;
    public int rtsRj;
    public final IMpOqqn[] uTIfLNK0;
    public final FgkUs1[] uYRSwDm;
    public final ArrayList yxejkub;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst extends IOException {
        public static final int REASON_PERIOD_COUNT_MISMATCH = 0;
        public final int reason;

        public AAnYcst(int i10) {
            this.reason = i10;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR extends O5Z56VT6 {
        public final long[] xINpNt2d;
        public final long[] zYD7SXW6;

        public MY3jR(FgkUs1 fgkUs1, Map map) {
            super(fgkUs1);
            int iOyaOvpOs = fgkUs1.oyaOvpOs();
            this.xINpNt2d = new long[fgkUs1.oyaOvpOs()];
            FgkUs1.LNd998w lNd998w = new FgkUs1.LNd998w();
            for (int i10 = 0; i10 < iOyaOvpOs; i10++) {
                this.xINpNt2d[i10] = fgkUs1.jAM6dcNA(i10, lNd998w).xnFvJEz;
            }
            int iUTIfLNK0 = fgkUs1.uTIfLNK0();
            this.zYD7SXW6 = new long[iUTIfLNK0];
            FgkUs1.AAnYcst aAnYcst = new FgkUs1.AAnYcst();
            for (int i11 = 0; i11 < iUTIfLNK0; i11++) {
                fgkUs1.qLLw0g(i11, aAnYcst, true);
                long jLongValue = ((Long) t3jmd7k.MY3jR.ivfTYNl((Long) map.get(aAnYcst.vo5p9AUA))).longValue();
                long[] jArr = this.zYD7SXW6;
                jLongValue = jLongValue == Long.MIN_VALUE ? aAnYcst.zYD7SXW6 : jLongValue;
                jArr[i11] = jLongValue;
                long j10 = aAnYcst.zYD7SXW6;
                if (j10 != -9223372036854775807L) {
                    long[] jArr2 = this.xINpNt2d;
                    int i12 = aAnYcst.gmzPK;
                    jArr2[i12] = jArr2[i12] - (j10 - jLongValue);
                }
            }
        }

        @Override // muq3905x.O5Z56VT6, com.google.android.exoplayer2.FgkUs1
        public FgkUs1.AAnYcst qLLw0g(int i10, FgkUs1.AAnYcst aAnYcst, boolean z10) {
            super.qLLw0g(i10, aAnYcst, z10);
            aAnYcst.zYD7SXW6 = this.zYD7SXW6[i10];
            return aAnYcst;
        }

        /* JADX WARN: Code duplicated, block: B:8:0x001e  */
        @Override // muq3905x.O5Z56VT6, com.google.android.exoplayer2.FgkUs1
        public FgkUs1.LNd998w rtsRj(int i10, FgkUs1.LNd998w lNd998w, long j10) {
            long jMin;
            super.rtsRj(i10, lNd998w, j10);
            long j11 = this.xINpNt2d[i10];
            lNd998w.xnFvJEz = j11;
            if (j11 != -9223372036854775807L) {
                long j12 = lNd998w.bBHqyf;
                if (j12 == -9223372036854775807L) {
                    jMin = lNd998w.bBHqyf;
                } else {
                    jMin = Math.min(j12, j11);
                }
            } else {
                jMin = lNd998w.bBHqyf;
            }
            lNd998w.bBHqyf = jMin;
            return lNd998w;
        }
    }

    public AfGFIA(IMpOqqn... iMpOqqnArr) {
        this(false, iMpOqqnArr);
    }

    @Override // muq3905x.IMpOqqn
    public HUx1xD aXYSYCVY() {
        IMpOqqn[] iMpOqqnArr = this.uTIfLNK0;
        return iMpOqqnArr.length > 0 ? iMpOqqnArr[0].aXYSYCVY() : bsO5Vo;
    }

    @Override // muq3905x.W7Cnq5, muq3905x.MY3jR
    public void c1pvtY(ay2txtgj.I1KGSb0S i1KGSb0S) {
        super.c1pvtY(i1KGSb0S);
        for (int i10 = 0; i10 < this.uTIfLNK0.length; i10++) {
            fk0tr(Integer.valueOf(i10), this.uTIfLNK0[i10]);
        }
    }

    @Override // muq3905x.W7Cnq5
    /* JADX INFO: renamed from: ceTXybVl, reason: merged with bridge method [inline-methods] */
    public void gA0EO(Integer num, IMpOqqn iMpOqqn, FgkUs1 fgkUs1) {
        if (this.n84TFkA9 != null) {
            return;
        }
        if (this.rtsRj == -1) {
            this.rtsRj = fgkUs1.uTIfLNK0();
        } else if (fgkUs1.uTIfLNK0() != this.rtsRj) {
            this.n84TFkA9 = new AAnYcst(0);
            return;
        }
        if (this.oyaOvpOs.length == 0) {
            this.oyaOvpOs = (long[][]) Array.newInstance((Class<?>) Long.TYPE, this.rtsRj, this.uYRSwDm.length);
        }
        this.yxejkub.remove(iMpOqqn);
        this.uYRSwDm[num.intValue()] = fgkUs1;
        if (this.yxejkub.isEmpty()) {
            if (this.qLLw0g) {
                z3luKc();
            }
            FgkUs1 mY3jR = this.uYRSwDm[0];
            if (this.q1ORKN) {
                d3penA();
                mY3jR = new MY3jR(mY3jR, this.rJCQt16);
            }
            eImdmIyv(mY3jR);
        }
    }

    public final void d3penA() {
        FgkUs1[] fgkUs1Arr;
        FgkUs1.AAnYcst aAnYcst = new FgkUs1.AAnYcst();
        for (int i10 = 0; i10 < this.rtsRj; i10++) {
            int i11 = 0;
            long j10 = Long.MIN_VALUE;
            while (true) {
                fgkUs1Arr = this.uYRSwDm;
                if (i11 >= fgkUs1Arr.length) {
                    break;
                }
                long jUTIfLNK0 = fgkUs1Arr[i11].zPJpxWz(i10, aAnYcst).uTIfLNK0();
                if (jUTIfLNK0 != -9223372036854775807L) {
                    long j11 = jUTIfLNK0 + this.oyaOvpOs[i10][i11];
                    if (j10 == Long.MIN_VALUE || j11 < j10) {
                        j10 = j11;
                    }
                }
                i11++;
            }
            Object objRJCQt16 = fgkUs1Arr[0].rJCQt16(i10);
            this.rJCQt16.put(objRJCQt16, Long.valueOf(j10));
            Iterator it2 = this.jAM6dcNA.get(objRJCQt16).iterator();
            while (it2.hasNext()) {
                ((LNd998w) it2.next()).jAM6dcNA(0L, j10);
            }
        }
    }

    @Override // muq3905x.W7Cnq5
    /* JADX INFO: renamed from: egsKh, reason: merged with bridge method [inline-methods] */
    public IMpOqqn.AAnYcst nyeBEo(Integer num, IMpOqqn.AAnYcst aAnYcst) {
        if (num.intValue() == 0) {
            return aAnYcst;
        }
        return null;
    }

    @Override // muq3905x.IMpOqqn
    public LksRT6 eszJ2B0a(IMpOqqn.AAnYcst aAnYcst, ay2txtgj.AAnYcst aAnYcst2, long j10) {
        int length = this.uTIfLNK0.length;
        LksRT6[] lksRT6Arr = new LksRT6[length];
        int iOsx7Pl0E = this.uYRSwDm[0].osx7Pl0E(aAnYcst.eszJ2B0a);
        for (int i10 = 0; i10 < length; i10++) {
            lksRT6Arr[i10] = this.uTIfLNK0[i10].eszJ2B0a(aAnYcst.eLbhX59K(this.uYRSwDm[i10].rJCQt16(iOsx7Pl0E)), aAnYcst2, j10 - this.oyaOvpOs[iOsx7Pl0E][i10]);
        }
        Qq2TyU2J qq2TyU2J = new Qq2TyU2J(this.mTWLV, this.oyaOvpOs[iOsx7Pl0E], lksRT6Arr);
        if (!this.q1ORKN) {
            return qq2TyU2J;
        }
        LNd998w lNd998w = new LNd998w(qq2TyU2J, true, 0L, ((Long) t3jmd7k.MY3jR.ivfTYNl((Long) this.rJCQt16.get(aAnYcst.eszJ2B0a))).longValue());
        this.jAM6dcNA.put(aAnYcst.eszJ2B0a, lNd998w);
        return lNd998w;
    }

    @Override // muq3905x.W7Cnq5, muq3905x.MY3jR
    public void mK94T() {
        super.mK94T();
        Arrays.fill(this.uYRSwDm, (Object) null);
        this.rtsRj = -1;
        this.n84TFkA9 = null;
        this.yxejkub.clear();
        Collections.addAll(this.yxejkub, this.uTIfLNK0);
    }

    @Override // muq3905x.IMpOqqn
    public void oZ7qYn(LksRT6 lksRT6) {
        if (this.q1ORKN) {
            LNd998w lNd998w = (LNd998w) lksRT6;
            for (Map.Entry entry : this.jAM6dcNA.entries()) {
                if (((LNd998w) entry.getValue()).equals(lNd998w)) {
                    this.jAM6dcNA.remove(entry.getKey(), entry.getValue());
                    break;
                }
            }
            lksRT6 = lNd998w.njNibPNp;
        }
        Qq2TyU2J qq2TyU2J = (Qq2TyU2J) lksRT6;
        int i10 = 0;
        while (true) {
            IMpOqqn[] iMpOqqnArr = this.uTIfLNK0;
            if (i10 >= iMpOqqnArr.length) {
                return;
            }
            iMpOqqnArr[i10].oZ7qYn(qq2TyU2J.zPJpxWz(i10));
            i10++;
        }
    }

    @Override // muq3905x.W7Cnq5, muq3905x.IMpOqqn
    public void osx7Pl0E() throws AAnYcst {
        AAnYcst aAnYcst = this.n84TFkA9;
        if (aAnYcst != null) {
            throw aAnYcst;
        }
        super.osx7Pl0E();
    }

    public final void z3luKc() {
        FgkUs1.AAnYcst aAnYcst = new FgkUs1.AAnYcst();
        for (int i10 = 0; i10 < this.rtsRj; i10++) {
            long j10 = -this.uYRSwDm[0].zPJpxWz(i10, aAnYcst).rJCQt16();
            int i11 = 1;
            while (true) {
                FgkUs1[] fgkUs1Arr = this.uYRSwDm;
                if (i11 < fgkUs1Arr.length) {
                    this.oyaOvpOs[i10][i11] = j10 - (-fgkUs1Arr[i11].zPJpxWz(i10, aAnYcst).rJCQt16());
                    i11++;
                }
            }
        }
    }

    public AfGFIA(boolean z10, IMpOqqn... iMpOqqnArr) {
        this(z10, false, iMpOqqnArr);
    }

    public AfGFIA(boolean z10, boolean z11, IMpOqqn... iMpOqqnArr) {
        this(z10, z11, new JQAVH(), iMpOqqnArr);
    }

    public AfGFIA(boolean z10, boolean z11, HicDZW hicDZW, IMpOqqn... iMpOqqnArr) {
        this.qLLw0g = z10;
        this.q1ORKN = z11;
        this.uTIfLNK0 = iMpOqqnArr;
        this.mTWLV = hicDZW;
        this.yxejkub = new ArrayList(Arrays.asList(iMpOqqnArr));
        this.rtsRj = -1;
        this.uYRSwDm = new FgkUs1[iMpOqqnArr.length];
        this.oyaOvpOs = new long[0][];
        this.rJCQt16 = new HashMap();
        this.jAM6dcNA = CkUmZ9.eszJ2B0a().eszJ2B0a().dUI84();
    }
}
