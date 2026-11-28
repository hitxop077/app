package com.google.android.exoplayer2;

import android.os.Handler;
import android.util.Pair;
import kotlin.jvm.internal.LongCompanionObject;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class F2eIDhA8 {
    public boolean dUI84;
    public final w071tq0.MY3jR eLbhX59K;
    public long ivfTYNl;
    public C7hy1o oZ7qYn;
    public int osx7Pl0E;
    public Object q1ORKN;
    public int qLLw0g;
    public C7hy1o rjljd6i;
    public long uTIfLNK0;
    public final Handler zDWsfFRp;
    public C7hy1o zPJpxWz;
    public final FgkUs1.AAnYcst eszJ2B0a = new FgkUs1.AAnYcst();
    public final FgkUs1.LNd998w aXYSYCVY = new FgkUs1.LNd998w();

    public F2eIDhA8(w071tq0.MY3jR mY3jR, Handler handler) {
        this.eLbhX59K = mY3jR;
        this.zDWsfFRp = handler;
    }

    public static muq3905x.IMpOqqn.AAnYcst mK94T(FgkUs1 fgkUs1, Object obj, long j10, long j11, FgkUs1.LNd998w lNd998w, FgkUs1.AAnYcst aAnYcst) {
        fgkUs1.q1ORKN(obj, aAnYcst);
        fgkUs1.jAM6dcNA(aAnYcst.gmzPK, lNd998w);
        int iOsx7Pl0E = fgkUs1.osx7Pl0E(obj);
        while (aAnYcst.zYD7SXW6 == 0 && aAnYcst.osx7Pl0E() > 0 && aAnYcst.oyaOvpOs(aAnYcst.jAM6dcNA()) && aAnYcst.oZ7qYn(0L) == -1) {
            int i10 = iOsx7Pl0E + 1;
            if (iOsx7Pl0E >= lNd998w.sRtu3PUY) {
                break;
            }
            fgkUs1.qLLw0g(i10, aAnYcst, true);
            obj = t3jmd7k.MY3jR.ivfTYNl(aAnYcst.vo5p9AUA);
            iOsx7Pl0E = i10;
        }
        fgkUs1.q1ORKN(obj, aAnYcst);
        int iOZ7qYn = aAnYcst.oZ7qYn(j10);
        return iOZ7qYn == -1 ? new muq3905x.IMpOqqn.AAnYcst(obj, j11, aAnYcst.dUI84(j10)) : new muq3905x.IMpOqqn.AAnYcst(obj, iOZ7qYn, aAnYcst.uYRSwDm(iOZ7qYn), j11);
    }

    public C7hy1o aXYSYCVY() {
        C7hy1o c7hy1o = this.oZ7qYn;
        if (c7hy1o == null) {
            return null;
        }
        if (c7hy1o == this.rjljd6i) {
            this.rjljd6i = c7hy1o.zPJpxWz();
        }
        this.oZ7qYn.oyaOvpOs();
        int i10 = this.qLLw0g - 1;
        this.qLLw0g = i10;
        if (i10 == 0) {
            this.zPJpxWz = null;
            C7hy1o c7hy1o2 = this.oZ7qYn;
            this.q1ORKN = c7hy1o2.aXYSYCVY;
            this.uTIfLNK0 = c7hy1o2.osx7Pl0E.eszJ2B0a.zDWsfFRp;
        }
        this.oZ7qYn = this.oZ7qYn.zPJpxWz();
        sMxPLer();
        return this.oZ7qYn;
    }

    public boolean bsO5Vo(muq3905x.LksRT6 lksRT6) {
        C7hy1o c7hy1o = this.zPJpxWz;
        return c7hy1o != null && c7hy1o.eszJ2B0a == lksRT6;
    }

    public void c1pvtY(long j10) {
        C7hy1o c7hy1o = this.zPJpxWz;
        if (c7hy1o != null) {
            c7hy1o.rtsRj(j10);
        }
    }

    public C7hy1o dUI84(GAJbYy[] gAJbYyArr, nr8mxeqi.IMpOqqn iMpOqqn, ay2txtgj.AAnYcst aAnYcst, B7jyquGm b7jyquGm, MNBnd mNBnd, nr8mxeqi.PGzD6265 pGzD6265) {
        MNBnd mNBnd2;
        long jQ1ORKN;
        C7hy1o c7hy1o = this.zPJpxWz;
        if (c7hy1o == null) {
            jQ1ORKN = 1000000000000L;
            mNBnd2 = mNBnd;
        } else {
            mNBnd2 = mNBnd;
            jQ1ORKN = (c7hy1o.q1ORKN() + this.zPJpxWz.osx7Pl0E.ivfTYNl) - mNBnd2.aXYSYCVY;
        }
        C7hy1o c7hy1o2 = new C7hy1o(gAJbYyArr, jQ1ORKN, iMpOqqn, aAnYcst, b7jyquGm, mNBnd2, pGzD6265);
        C7hy1o c7hy1o3 = this.zPJpxWz;
        if (c7hy1o3 != null) {
            c7hy1o3.sMxPLer(c7hy1o2);
        } else {
            this.oZ7qYn = c7hy1o2;
            this.rjljd6i = c7hy1o2;
        }
        this.q1ORKN = null;
        this.zPJpxWz = c7hy1o2;
        this.qLLw0g++;
        sMxPLer();
        return c7hy1o2;
    }

    public boolean eImdmIyv(C7hy1o c7hy1o) {
        boolean z10 = false;
        t3jmd7k.MY3jR.osx7Pl0E(c7hy1o != null);
        if (c7hy1o.equals(this.zPJpxWz)) {
            return false;
        }
        this.zPJpxWz = c7hy1o;
        while (c7hy1o.zPJpxWz() != null) {
            c7hy1o = c7hy1o.zPJpxWz();
            if (c7hy1o == this.rjljd6i) {
                this.rjljd6i = this.oZ7qYn;
                z10 = true;
            }
            c7hy1o.oyaOvpOs();
            this.qLLw0g--;
        }
        this.zPJpxWz.sMxPLer(null);
        sMxPLer();
        return z10;
    }

    public C7hy1o eLbhX59K() {
        C7hy1o c7hy1o = this.rjljd6i;
        t3jmd7k.MY3jR.osx7Pl0E((c7hy1o == null || c7hy1o.zPJpxWz() == null) ? false : true);
        this.rjljd6i = this.rjljd6i.zPJpxWz();
        sMxPLer();
        return this.rjljd6i;
    }

    public muq3905x.IMpOqqn.AAnYcst eTQUrp(FgkUs1 fgkUs1, Object obj, long j10) {
        long jNyeBEo = nyeBEo(fgkUs1, obj);
        fgkUs1.q1ORKN(obj, this.eszJ2B0a);
        fgkUs1.jAM6dcNA(this.eszJ2B0a.gmzPK, this.aXYSYCVY);
        boolean z10 = false;
        for (int iOsx7Pl0E = fgkUs1.osx7Pl0E(obj); iOsx7Pl0E >= this.aXYSYCVY.cOkM2; iOsx7Pl0E--) {
            fgkUs1.qLLw0g(iOsx7Pl0E, this.eszJ2B0a, true);
            boolean z11 = this.eszJ2B0a.osx7Pl0E() > 0;
            z10 |= z11;
            FgkUs1.AAnYcst aAnYcst = this.eszJ2B0a;
            if (aAnYcst.oZ7qYn(aAnYcst.zYD7SXW6) != -1) {
                obj = t3jmd7k.MY3jR.ivfTYNl(this.eszJ2B0a.vo5p9AUA);
            }
            if (z10 && (!z11 || this.eszJ2B0a.zYD7SXW6 != 0)) {
                break;
            }
        }
        return mK94T(fgkUs1, obj, j10, jNyeBEo, this.aXYSYCVY, this.eszJ2B0a);
    }

    public boolean fk0tr(FgkUs1 fgkUs1, int i10) {
        this.osx7Pl0E = i10;
        return jdF33N(fgkUs1);
    }

    public boolean gA0EO(FgkUs1 fgkUs1, long j10, long j11) {
        MNBnd mNBndJAM6dcNA;
        C7hy1o c7hy1oZPJpxWz = this.oZ7qYn;
        C7hy1o c7hy1o = null;
        while (c7hy1oZPJpxWz != null) {
            MNBnd mNBnd = c7hy1oZPJpxWz.osx7Pl0E;
            if (c7hy1o == null) {
                mNBndJAM6dcNA = jAM6dcNA(fgkUs1, mNBnd);
            } else {
                MNBnd mNBndRjljd6i = rjljd6i(fgkUs1, c7hy1o, j10);
                if (mNBndRjljd6i == null) {
                    return !eImdmIyv(c7hy1o);
                }
                if (!ivfTYNl(mNBnd, mNBndRjljd6i)) {
                    return !eImdmIyv(c7hy1o);
                }
                mNBndJAM6dcNA = mNBndRjljd6i;
            }
            c7hy1oZPJpxWz.osx7Pl0E = mNBndJAM6dcNA.eszJ2B0a(mNBnd.eLbhX59K);
            if (!zDWsfFRp(mNBnd.ivfTYNl, mNBndJAM6dcNA.ivfTYNl)) {
                c7hy1oZPJpxWz.eTQUrp();
                long j12 = mNBndJAM6dcNA.ivfTYNl;
                return (eImdmIyv(c7hy1oZPJpxWz) || (c7hy1oZPJpxWz == this.rjljd6i && !c7hy1oZPJpxWz.osx7Pl0E.osx7Pl0E && ((j11 > Long.MIN_VALUE ? 1 : (j11 == Long.MIN_VALUE ? 0 : -1)) == 0 || (j11 > ((j12 > (-9223372036854775807L) ? 1 : (j12 == (-9223372036854775807L) ? 0 : -1)) == 0 ? LongCompanionObject.MAX_VALUE : c7hy1oZPJpxWz.mK94T(j12)) ? 1 : (j11 == ((j12 > (-9223372036854775807L) ? 1 : (j12 == (-9223372036854775807L) ? 0 : -1)) == 0 ? LongCompanionObject.MAX_VALUE : c7hy1oZPJpxWz.mK94T(j12)) ? 0 : -1)) >= 0))) ? false : true;
            }
            c7hy1o = c7hy1oZPJpxWz;
            c7hy1oZPJpxWz = c7hy1oZPJpxWz.zPJpxWz();
        }
        return true;
    }

    public final boolean ivfTYNl(MNBnd mNBnd, MNBnd mNBnd2) {
        return mNBnd.aXYSYCVY == mNBnd2.aXYSYCVY && mNBnd.eszJ2B0a.equals(mNBnd2.eszJ2B0a);
    }

    /* JADX WARN: Code duplicated, block: B:22:0x0060  */
    /* JADX WARN: Code duplicated, block: B:24:0x006a  */
    /* JADX WARN: Code duplicated, block: B:29:0x0078  */
    public MNBnd jAM6dcNA(FgkUs1 fgkUs1, MNBnd mNBnd) {
        long jUTIfLNK0;
        long j10;
        int i10;
        boolean zOyaOvpOs;
        int i11;
        muq3905x.IMpOqqn.AAnYcst aAnYcst = mNBnd.eszJ2B0a;
        boolean zRtsRj = rtsRj(aAnYcst);
        boolean zN84TFkA9 = n84TFkA9(fgkUs1, aAnYcst);
        boolean zOyaOvpOs2 = oyaOvpOs(fgkUs1, aAnYcst, zRtsRj);
        fgkUs1.q1ORKN(mNBnd.eszJ2B0a.eszJ2B0a, this.eszJ2B0a);
        long jRjljd6i = (aAnYcst.aXYSYCVY() || (i11 = aAnYcst.ivfTYNl) == -1) ? -9223372036854775807L : this.eszJ2B0a.rjljd6i(i11);
        if (!aAnYcst.aXYSYCVY()) {
            if (jRjljd6i == -9223372036854775807L || jRjljd6i == Long.MIN_VALUE) {
                jUTIfLNK0 = this.eszJ2B0a.uTIfLNK0();
            } else {
                j10 = jRjljd6i;
            }
            if (aAnYcst.aXYSYCVY()) {
                zOyaOvpOs = this.eszJ2B0a.oyaOvpOs(aAnYcst.aXYSYCVY);
            } else {
                i10 = aAnYcst.ivfTYNl;
                if (i10 == -1 && this.eszJ2B0a.oyaOvpOs(i10)) {
                    zOyaOvpOs = true;
                } else {
                    zOyaOvpOs = false;
                }
            }
            return new MNBnd(aAnYcst, mNBnd.aXYSYCVY, mNBnd.eLbhX59K, jRjljd6i, j10, zOyaOvpOs, zRtsRj, zN84TFkA9, zOyaOvpOs2);
        }
        jUTIfLNK0 = this.eszJ2B0a.ivfTYNl(aAnYcst.aXYSYCVY, aAnYcst.eLbhX59K);
        j10 = jUTIfLNK0;
        if (aAnYcst.aXYSYCVY()) {
            zOyaOvpOs = this.eszJ2B0a.oyaOvpOs(aAnYcst.aXYSYCVY);
        } else {
            i10 = aAnYcst.ivfTYNl;
            if (i10 == -1) {
                zOyaOvpOs = false;
            } else {
                zOyaOvpOs = false;
            }
        }
        return new MNBnd(aAnYcst, mNBnd.aXYSYCVY, mNBnd.eLbhX59K, jRjljd6i, j10, zOyaOvpOs, zRtsRj, zN84TFkA9, zOyaOvpOs2);
    }

    public final boolean jdF33N(FgkUs1 fgkUs1) {
        FgkUs1 fgkUs2;
        C7hy1o c7hy1oZPJpxWz = this.oZ7qYn;
        if (c7hy1oZPJpxWz == null) {
            return true;
        }
        int iOsx7Pl0E = fgkUs1.osx7Pl0E(c7hy1oZPJpxWz.aXYSYCVY);
        while (true) {
            fgkUs2 = fgkUs1;
            iOsx7Pl0E = fgkUs2.oZ7qYn(iOsx7Pl0E, this.eszJ2B0a, this.aXYSYCVY, this.osx7Pl0E, this.dUI84);
            while (c7hy1oZPJpxWz.zPJpxWz() != null && !c7hy1oZPJpxWz.osx7Pl0E.dUI84) {
                c7hy1oZPJpxWz = c7hy1oZPJpxWz.zPJpxWz();
            }
            C7hy1o c7hy1oZPJpxWz2 = c7hy1oZPJpxWz.zPJpxWz();
            if (iOsx7Pl0E == -1 || c7hy1oZPJpxWz2 == null || fgkUs2.osx7Pl0E(c7hy1oZPJpxWz2.aXYSYCVY) != iOsx7Pl0E) {
                break;
            }
            c7hy1oZPJpxWz = c7hy1oZPJpxWz2;
            fgkUs1 = fgkUs2;
        }
        boolean zEImdmIyv = eImdmIyv(c7hy1oZPJpxWz);
        c7hy1oZPJpxWz.osx7Pl0E = jAM6dcNA(fgkUs2, c7hy1oZPJpxWz.osx7Pl0E);
        return !zEImdmIyv;
    }

    public C7hy1o mTWLV() {
        return this.oZ7qYn;
    }

    public final boolean n84TFkA9(FgkUs1 fgkUs1, muq3905x.IMpOqqn.AAnYcst aAnYcst) {
        if (rtsRj(aAnYcst)) {
            return fgkUs1.jAM6dcNA(fgkUs1.q1ORKN(aAnYcst.eszJ2B0a, this.eszJ2B0a).gmzPK, this.aXYSYCVY).sRtu3PUY == fgkUs1.osx7Pl0E(aAnYcst.eszJ2B0a);
        }
        return false;
    }

    public final long nyeBEo(FgkUs1 fgkUs1, Object obj) {
        int iOsx7Pl0E;
        int i10 = fgkUs1.q1ORKN(obj, this.eszJ2B0a).gmzPK;
        Object obj2 = this.q1ORKN;
        if (obj2 != null && (iOsx7Pl0E = fgkUs1.osx7Pl0E(obj2)) != -1 && fgkUs1.zPJpxWz(iOsx7Pl0E, this.eszJ2B0a).gmzPK == i10) {
            return this.uTIfLNK0;
        }
        for (C7hy1o c7hy1oZPJpxWz = this.oZ7qYn; c7hy1oZPJpxWz != null; c7hy1oZPJpxWz = c7hy1oZPJpxWz.zPJpxWz()) {
            if (c7hy1oZPJpxWz.aXYSYCVY.equals(obj)) {
                return c7hy1oZPJpxWz.osx7Pl0E.eszJ2B0a.zDWsfFRp;
            }
        }
        for (C7hy1o c7hy1oZPJpxWz2 = this.oZ7qYn; c7hy1oZPJpxWz2 != null; c7hy1oZPJpxWz2 = c7hy1oZPJpxWz2.zPJpxWz()) {
            int iOsx7Pl0E2 = fgkUs1.osx7Pl0E(c7hy1oZPJpxWz2.aXYSYCVY);
            if (iOsx7Pl0E2 != -1 && fgkUs1.zPJpxWz(iOsx7Pl0E2, this.eszJ2B0a).gmzPK == i10) {
                return c7hy1oZPJpxWz2.osx7Pl0E.eszJ2B0a.zDWsfFRp;
            }
        }
        long j10 = this.ivfTYNl;
        this.ivfTYNl = 1 + j10;
        if (this.oZ7qYn == null) {
            this.q1ORKN = obj;
            this.uTIfLNK0 = j10;
        }
        return j10;
    }

    public final MNBnd oZ7qYn(QeEV5ji qeEV5ji) {
        return qLLw0g(qeEV5ji.eszJ2B0a, qeEV5ji.aXYSYCVY, qeEV5ji.eLbhX59K, qeEV5ji.rtsRj);
    }

    public void osx7Pl0E() {
        if (this.qLLw0g == 0) {
            return;
        }
        C7hy1o c7hy1oZPJpxWz = (C7hy1o) t3jmd7k.MY3jR.oZ7qYn(this.oZ7qYn);
        this.q1ORKN = c7hy1oZPJpxWz.aXYSYCVY;
        this.uTIfLNK0 = c7hy1oZPJpxWz.osx7Pl0E.eszJ2B0a.zDWsfFRp;
        while (c7hy1oZPJpxWz != null) {
            c7hy1oZPJpxWz.oyaOvpOs();
            c7hy1oZPJpxWz = c7hy1oZPJpxWz.zPJpxWz();
        }
        this.oZ7qYn = null;
        this.zPJpxWz = null;
        this.rjljd6i = null;
        this.qLLw0g = 0;
        sMxPLer();
    }

    public final boolean oyaOvpOs(FgkUs1 fgkUs1, muq3905x.IMpOqqn.AAnYcst aAnYcst, boolean z10) {
        int iOsx7Pl0E = fgkUs1.osx7Pl0E(aAnYcst.eszJ2B0a);
        return !fgkUs1.jAM6dcNA(fgkUs1.zPJpxWz(iOsx7Pl0E, this.eszJ2B0a).gmzPK, this.aXYSYCVY).dNE3s && fgkUs1.bsO5Vo(iOsx7Pl0E, this.eszJ2B0a, this.aXYSYCVY, this.osx7Pl0E, this.dUI84) && z10;
    }

    public final MNBnd q1ORKN(FgkUs1 fgkUs1, Object obj, int i10, int i11, long j10, long j11) {
        muq3905x.IMpOqqn.AAnYcst aAnYcst = new muq3905x.IMpOqqn.AAnYcst(obj, i10, i11, j11);
        long jIvfTYNl = fgkUs1.q1ORKN(aAnYcst.eszJ2B0a, this.eszJ2B0a).ivfTYNl(aAnYcst.aXYSYCVY, aAnYcst.eLbhX59K);
        long jZPJpxWz = i11 == this.eszJ2B0a.uYRSwDm(i10) ? this.eszJ2B0a.zPJpxWz() : 0L;
        boolean zOyaOvpOs = this.eszJ2B0a.oyaOvpOs(aAnYcst.aXYSYCVY);
        if (jIvfTYNl != -9223372036854775807L && jZPJpxWz >= jIvfTYNl) {
            jZPJpxWz = Math.max(0L, jIvfTYNl - 1);
        }
        return new MNBnd(aAnYcst, jZPJpxWz, j10, -9223372036854775807L, jIvfTYNl, zOyaOvpOs, false, false, false);
    }

    public final MNBnd qLLw0g(FgkUs1 fgkUs1, muq3905x.IMpOqqn.AAnYcst aAnYcst, long j10, long j11) {
        fgkUs1.q1ORKN(aAnYcst.eszJ2B0a, this.eszJ2B0a);
        return aAnYcst.aXYSYCVY() ? q1ORKN(fgkUs1, aAnYcst.eszJ2B0a, aAnYcst.aXYSYCVY, aAnYcst.eLbhX59K, j10, aAnYcst.zDWsfFRp) : uTIfLNK0(fgkUs1, aAnYcst.eszJ2B0a, j11, j10, aAnYcst.zDWsfFRp);
    }

    public C7hy1o rJCQt16() {
        return this.rjljd6i;
    }

    public final MNBnd rjljd6i(FgkUs1 fgkUs1, C7hy1o c7hy1o, long j10) {
        FgkUs1 fgkUs2;
        Object obj;
        long j11;
        MNBnd mNBnd = c7hy1o.osx7Pl0E;
        long jQ1ORKN = (c7hy1o.q1ORKN() + mNBnd.ivfTYNl) - j10;
        boolean z10 = false;
        if (!mNBnd.dUI84) {
            muq3905x.IMpOqqn.AAnYcst aAnYcst = mNBnd.eszJ2B0a;
            fgkUs1.q1ORKN(aAnYcst.eszJ2B0a, this.eszJ2B0a);
            if (!aAnYcst.aXYSYCVY()) {
                int iUYRSwDm = this.eszJ2B0a.uYRSwDm(aAnYcst.ivfTYNl);
                if (this.eszJ2B0a.oyaOvpOs(aAnYcst.ivfTYNl) && this.eszJ2B0a.qLLw0g(aAnYcst.ivfTYNl, iUYRSwDm) == 3) {
                    z10 = true;
                }
                if (iUYRSwDm != this.eszJ2B0a.zDWsfFRp(aAnYcst.ivfTYNl) && !z10) {
                    return q1ORKN(fgkUs1, aAnYcst.eszJ2B0a, aAnYcst.ivfTYNl, iUYRSwDm, mNBnd.ivfTYNl, aAnYcst.zDWsfFRp);
                }
                return uTIfLNK0(fgkUs1, aAnYcst.eszJ2B0a, uYRSwDm(fgkUs1, aAnYcst.eszJ2B0a, aAnYcst.ivfTYNl), mNBnd.ivfTYNl, aAnYcst.zDWsfFRp);
            }
            int i10 = aAnYcst.aXYSYCVY;
            int iZDWsfFRp = this.eszJ2B0a.zDWsfFRp(i10);
            if (iZDWsfFRp == -1) {
                return null;
            }
            int iYxejkub = this.eszJ2B0a.yxejkub(i10, aAnYcst.eLbhX59K);
            if (iYxejkub < iZDWsfFRp) {
                return q1ORKN(fgkUs1, aAnYcst.eszJ2B0a, i10, iYxejkub, mNBnd.eLbhX59K, aAnYcst.zDWsfFRp);
            }
            long jLongValue = mNBnd.eLbhX59K;
            if (jLongValue == -9223372036854775807L) {
                FgkUs1.LNd998w lNd998w = this.aXYSYCVY;
                FgkUs1.AAnYcst aAnYcst2 = this.eszJ2B0a;
                Pair pairYxejkub = fgkUs1.yxejkub(lNd998w, aAnYcst2, aAnYcst2.gmzPK, -9223372036854775807L, Math.max(0L, jQ1ORKN));
                fgkUs2 = fgkUs1;
                if (pairYxejkub == null) {
                    return null;
                }
                jLongValue = ((Long) pairYxejkub.second).longValue();
            } else {
                fgkUs2 = fgkUs1;
            }
            return uTIfLNK0(fgkUs1, aAnYcst.eszJ2B0a, Math.max(uYRSwDm(fgkUs2, aAnYcst.eszJ2B0a, aAnYcst.aXYSYCVY), jLongValue), mNBnd.eLbhX59K, aAnYcst.zDWsfFRp);
        }
        long j12 = 0;
        int iOZ7qYn = fgkUs1.oZ7qYn(fgkUs1.osx7Pl0E(mNBnd.eszJ2B0a.eszJ2B0a), this.eszJ2B0a, this.aXYSYCVY, this.osx7Pl0E, this.dUI84);
        if (iOZ7qYn == -1) {
            return null;
        }
        int i11 = fgkUs1.qLLw0g(iOZ7qYn, this.eszJ2B0a, true).gmzPK;
        Object objIvfTYNl = t3jmd7k.MY3jR.ivfTYNl(this.eszJ2B0a.vo5p9AUA);
        long j13 = mNBnd.eszJ2B0a.zDWsfFRp;
        if (fgkUs1.jAM6dcNA(i11, this.aXYSYCVY).cOkM2 == iOZ7qYn) {
            Pair pairYxejkub2 = fgkUs1.yxejkub(this.aXYSYCVY, this.eszJ2B0a, i11, -9223372036854775807L, Math.max(0L, jQ1ORKN));
            if (pairYxejkub2 == null) {
                return null;
            }
            Object obj2 = pairYxejkub2.first;
            long jLongValue2 = ((Long) pairYxejkub2.second).longValue();
            C7hy1o c7hy1oZPJpxWz = c7hy1o.zPJpxWz();
            if (c7hy1oZPJpxWz == null || !c7hy1oZPJpxWz.aXYSYCVY.equals(obj2)) {
                j13 = this.ivfTYNl;
                this.ivfTYNl = 1 + j13;
            } else {
                j13 = c7hy1oZPJpxWz.osx7Pl0E.eszJ2B0a.zDWsfFRp;
            }
            obj = obj2;
            j11 = jLongValue2;
            j12 = -9223372036854775807L;
        } else {
            obj = objIvfTYNl;
            j11 = 0;
        }
        muq3905x.IMpOqqn.AAnYcst aAnYcstMK94T = mK94T(fgkUs1, obj, j11, j13, this.aXYSYCVY, this.eszJ2B0a);
        if (j12 != -9223372036854775807L && mNBnd.eLbhX59K != -9223372036854775807L) {
            if (fgkUs1.q1ORKN(mNBnd.eszJ2B0a.eszJ2B0a, this.eszJ2B0a).osx7Pl0E() > 0) {
                FgkUs1.AAnYcst aAnYcst3 = this.eszJ2B0a;
                if (aAnYcst3.oyaOvpOs(aAnYcst3.jAM6dcNA())) {
                    z10 = true;
                }
            }
            if (aAnYcstMK94T.aXYSYCVY() && z10) {
                j12 = mNBnd.eLbhX59K;
            } else if (z10) {
                j11 = mNBnd.eLbhX59K;
            }
        }
        return qLLw0g(fgkUs1, aAnYcstMK94T, j12, j11);
    }

    public final boolean rtsRj(muq3905x.IMpOqqn.AAnYcst aAnYcst) {
        return !aAnYcst.aXYSYCVY() && aAnYcst.ivfTYNl == -1;
    }

    public final void sMxPLer() {
        final com.google.common.collect.UhFXwfhx.MY3jR mY3jRBuilder = com.google.common.collect.UhFXwfhx.builder();
        for (C7hy1o c7hy1oZPJpxWz = this.oZ7qYn; c7hy1oZPJpxWz != null; c7hy1oZPJpxWz = c7hy1oZPJpxWz.zPJpxWz()) {
            mY3jRBuilder.eszJ2B0a(c7hy1oZPJpxWz.osx7Pl0E.eszJ2B0a);
        }
        C7hy1o c7hy1o = this.rjljd6i;
        final muq3905x.IMpOqqn.AAnYcst aAnYcst = c7hy1o == null ? null : c7hy1o.osx7Pl0E.eszJ2B0a;
        this.zDWsfFRp.post(new Runnable() { // from class: com.google.android.exoplayer2.XaeRKn
            @Override // java.lang.Runnable
            public final void run() {
                this.njNibPNp.eLbhX59K.wtGiK9b(mY3jRBuilder.ivfTYNl(), aAnYcst);
            }
        });
    }

    /* JADX WARN: Code duplicated, block: B:16:0x004d  */
    /* JADX WARN: Code duplicated, block: B:36:0x0097  */
    public final MNBnd uTIfLNK0(FgkUs1 fgkUs1, Object obj, long j10, long j11, long j12) {
        boolean z10;
        long j13;
        long jRjljd6i;
        long j14;
        long jMax = j10;
        fgkUs1.q1ORKN(obj, this.eszJ2B0a);
        int iDUI84 = this.eszJ2B0a.dUI84(jMax);
        if (iDUI84 == -1) {
            if (this.eszJ2B0a.osx7Pl0E() > 0) {
                FgkUs1.AAnYcst aAnYcst = this.eszJ2B0a;
                if (aAnYcst.oyaOvpOs(aAnYcst.jAM6dcNA())) {
                    z10 = true;
                } else {
                    z10 = false;
                }
            } else {
                z10 = false;
            }
        } else if (this.eszJ2B0a.oyaOvpOs(iDUI84)) {
            long jRjljd6i2 = this.eszJ2B0a.rjljd6i(iDUI84);
            FgkUs1.AAnYcst aAnYcst2 = this.eszJ2B0a;
            if (jRjljd6i2 == aAnYcst2.zYD7SXW6 && aAnYcst2.rtsRj(iDUI84)) {
                z10 = true;
                iDUI84 = -1;
            } else {
                z10 = false;
            }
        } else {
            z10 = false;
        }
        muq3905x.IMpOqqn.AAnYcst aAnYcst3 = new muq3905x.IMpOqqn.AAnYcst(obj, j12, iDUI84);
        boolean zRtsRj = rtsRj(aAnYcst3);
        boolean zN84TFkA9 = n84TFkA9(fgkUs1, aAnYcst3);
        boolean zOyaOvpOs = oyaOvpOs(fgkUs1, aAnYcst3, zRtsRj);
        boolean z11 = iDUI84 != -1 && this.eszJ2B0a.oyaOvpOs(iDUI84);
        if (iDUI84 == -1) {
            if (z10) {
                jRjljd6i = this.eszJ2B0a.zYD7SXW6;
            } else {
                j13 = -9223372036854775807L;
            }
            if (j13 != -9223372036854775807L || j13 == Long.MIN_VALUE) {
                j14 = this.eszJ2B0a.zYD7SXW6;
            } else {
                j14 = j13;
            }
            if (j14 != -9223372036854775807L && jMax >= j14) {
                jMax = Math.max(0L, j14 - 1);
            }
            return new MNBnd(aAnYcst3, jMax, j11, j13, j14, z11, zRtsRj, zN84TFkA9, zOyaOvpOs);
        }
        jRjljd6i = this.eszJ2B0a.rjljd6i(iDUI84);
        j13 = jRjljd6i;
        if (j13 != -9223372036854775807L) {
            j14 = this.eszJ2B0a.zYD7SXW6;
        } else {
            j14 = this.eszJ2B0a.zYD7SXW6;
        }
        if (j14 != -9223372036854775807L) {
            jMax = Math.max(0L, j14 - 1);
        }
        return new MNBnd(aAnYcst3, jMax, j11, j13, j14, z11, zRtsRj, zN84TFkA9, zOyaOvpOs);
    }

    public final long uYRSwDm(FgkUs1 fgkUs1, Object obj, int i10) {
        fgkUs1.q1ORKN(obj, this.eszJ2B0a);
        long jRjljd6i = this.eszJ2B0a.rjljd6i(i10);
        return jRjljd6i == Long.MIN_VALUE ? this.eszJ2B0a.zYD7SXW6 : jRjljd6i + this.eszJ2B0a.q1ORKN(i10);
    }

    public boolean wtGiK9b() {
        C7hy1o c7hy1o = this.zPJpxWz;
        if (c7hy1o != null) {
            return !c7hy1o.osx7Pl0E.rjljd6i && c7hy1o.rJCQt16() && this.zPJpxWz.osx7Pl0E.ivfTYNl != -9223372036854775807L && this.qLLw0g < 100;
        }
        return true;
    }

    public MNBnd yxejkub(long j10, QeEV5ji qeEV5ji) {
        C7hy1o c7hy1o = this.zPJpxWz;
        return c7hy1o == null ? oZ7qYn(qeEV5ji) : rjljd6i(qeEV5ji.eszJ2B0a, c7hy1o, j10);
    }

    public boolean z3luKc(FgkUs1 fgkUs1, boolean z10) {
        this.dUI84 = z10;
        return jdF33N(fgkUs1);
    }

    public final boolean zDWsfFRp(long j10, long j11) {
        return j10 == -9223372036854775807L || j10 == j11;
    }

    public C7hy1o zPJpxWz() {
        return this.zPJpxWz;
    }
}
