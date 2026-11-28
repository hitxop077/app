package com.google.android.exoplayer2;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class C7hy1o {
    public final Object aXYSYCVY;
    public boolean dUI84;
    public final muq3905x.FsJiNjAN[] eLbhX59K;
    public final muq3905x.LksRT6 eszJ2B0a;
    public boolean ivfTYNl;
    public final boolean[] oZ7qYn;
    public MNBnd osx7Pl0E;
    public C7hy1o q1ORKN;
    public final B7jyquGm qLLw0g;
    public final GAJbYy[] rjljd6i;
    public muq3905x.Db8eU7XV uTIfLNK0;
    public nr8mxeqi.PGzD6265 uYRSwDm;
    public long yxejkub;
    public boolean zDWsfFRp;
    public final nr8mxeqi.IMpOqqn zPJpxWz;

    public C7hy1o(GAJbYy[] gAJbYyArr, long j10, nr8mxeqi.IMpOqqn iMpOqqn, ay2txtgj.AAnYcst aAnYcst, B7jyquGm b7jyquGm, MNBnd mNBnd, nr8mxeqi.PGzD6265 pGzD6265) {
        this.rjljd6i = gAJbYyArr;
        this.yxejkub = j10;
        this.zPJpxWz = iMpOqqn;
        this.qLLw0g = b7jyquGm;
        muq3905x.IMpOqqn.AAnYcst aAnYcst2 = mNBnd.eszJ2B0a;
        this.aXYSYCVY = aAnYcst2.eszJ2B0a;
        this.osx7Pl0E = mNBnd;
        this.uTIfLNK0 = muq3905x.Db8eU7XV.zYD7SXW6;
        this.uYRSwDm = pGzD6265;
        this.eLbhX59K = new muq3905x.FsJiNjAN[gAJbYyArr.length];
        this.oZ7qYn = new boolean[gAJbYyArr.length];
        this.eszJ2B0a = ivfTYNl(aAnYcst2, b7jyquGm, aAnYcst, mNBnd.aXYSYCVY, mNBnd.zDWsfFRp);
    }

    public static muq3905x.LksRT6 ivfTYNl(muq3905x.IMpOqqn.AAnYcst aAnYcst, B7jyquGm b7jyquGm, ay2txtgj.AAnYcst aAnYcst2, long j10, long j11) {
        muq3905x.LksRT6 lksRT6OZ7qYn = b7jyquGm.oZ7qYn(aAnYcst, aAnYcst2, j10);
        return j11 != -9223372036854775807L ? new muq3905x.LNd998w(lksRT6OZ7qYn, true, 0L, j11) : lksRT6OZ7qYn;
    }

    public static void n84TFkA9(B7jyquGm b7jyquGm, muq3905x.LksRT6 lksRT6) {
        try {
            if (lksRT6 instanceof muq3905x.LNd998w) {
                b7jyquGm.c1pvtY(((muq3905x.LNd998w) lksRT6).njNibPNp);
            } else {
                b7jyquGm.c1pvtY(lksRT6);
            }
        } catch (RuntimeException e10) {
            t3jmd7k.O5Z56VT6.zDWsfFRp("MediaPeriodHolder", "Period release failed.", e10);
        }
    }

    public long aXYSYCVY(nr8mxeqi.PGzD6265 pGzD6265, long j10, boolean z10, boolean[] zArr) {
        int i10 = 0;
        while (true) {
            boolean z11 = true;
            if (i10 >= pGzD6265.eszJ2B0a) {
                break;
            }
            boolean[] zArr2 = this.oZ7qYn;
            if (z10 || !pGzD6265.aXYSYCVY(this.uYRSwDm, i10)) {
                z11 = false;
            }
            zArr2[i10] = z11;
            i10++;
        }
        dUI84(this.eLbhX59K);
        osx7Pl0E();
        this.uYRSwDm = pGzD6265;
        oZ7qYn();
        long jYxejkub = this.eszJ2B0a.yxejkub(pGzD6265.eLbhX59K, this.oZ7qYn, this.eLbhX59K, zArr, j10);
        eLbhX59K(this.eLbhX59K);
        this.ivfTYNl = false;
        int i11 = 0;
        while (true) {
            muq3905x.FsJiNjAN[] fsJiNjANArr = this.eLbhX59K;
            if (i11 >= fsJiNjANArr.length) {
                return jYxejkub;
            }
            if (fsJiNjANArr[i11] != null) {
                t3jmd7k.MY3jR.osx7Pl0E(pGzD6265.eLbhX59K(i11));
                if (this.rjljd6i[i11].rjljd6i() != -2) {
                    this.ivfTYNl = true;
                }
            } else {
                t3jmd7k.MY3jR.osx7Pl0E(pGzD6265.eLbhX59K[i11] == null);
            }
            i11++;
        }
    }

    public nr8mxeqi.PGzD6265 bsO5Vo(float f10, FgkUs1 fgkUs1) {
        nr8mxeqi.PGzD6265 pGzD6265DUI84 = this.zPJpxWz.dUI84(this.rjljd6i, uYRSwDm(), this.osx7Pl0E.eszJ2B0a, fgkUs1);
        for (nr8mxeqi.Gyx10a gyx10a : pGzD6265DUI84.eLbhX59K) {
            if (gyx10a != null) {
                gyx10a.qLLw0g(f10);
            }
        }
        return pGzD6265DUI84;
    }

    public void c1pvtY(long j10) {
        this.yxejkub = j10;
    }

    public final void dUI84(muq3905x.FsJiNjAN[] fsJiNjANArr) {
        int i10 = 0;
        while (true) {
            GAJbYy[] gAJbYyArr = this.rjljd6i;
            if (i10 >= gAJbYyArr.length) {
                return;
            }
            if (gAJbYyArr[i10].rjljd6i() == -2) {
                fsJiNjANArr[i10] = null;
            }
            i10++;
        }
    }

    public long eImdmIyv(long j10) {
        return j10 - q1ORKN();
    }

    public final void eLbhX59K(muq3905x.FsJiNjAN[] fsJiNjANArr) {
        int i10 = 0;
        while (true) {
            GAJbYy[] gAJbYyArr = this.rjljd6i;
            if (i10 >= gAJbYyArr.length) {
                return;
            }
            if (gAJbYyArr[i10].rjljd6i() == -2 && this.uYRSwDm.eLbhX59K(i10)) {
                fsJiNjANArr[i10] = new muq3905x.NUIvmoc();
            }
            i10++;
        }
    }

    public void eTQUrp() {
        muq3905x.LksRT6 lksRT6 = this.eszJ2B0a;
        if (lksRT6 instanceof muq3905x.LNd998w) {
            long j10 = this.osx7Pl0E.zDWsfFRp;
            if (j10 == -9223372036854775807L) {
                j10 = Long.MIN_VALUE;
            }
            ((muq3905x.LNd998w) lksRT6).jAM6dcNA(0L, j10);
        }
    }

    public long eszJ2B0a(nr8mxeqi.PGzD6265 pGzD6265, long j10, boolean z10) {
        return aXYSYCVY(pGzD6265, j10, z10, new boolean[this.rjljd6i.length]);
    }

    public final boolean jAM6dcNA() {
        return this.q1ORKN == null;
    }

    public long mK94T(long j10) {
        return j10 + q1ORKN();
    }

    public void mTWLV(float f10, FgkUs1 fgkUs1) {
        this.zDWsfFRp = true;
        this.uTIfLNK0 = this.eszJ2B0a.mTWLV();
        nr8mxeqi.PGzD6265 pGzD6265BsO5Vo = bsO5Vo(f10, fgkUs1);
        MNBnd mNBnd = this.osx7Pl0E;
        long jMax = mNBnd.aXYSYCVY;
        long j10 = mNBnd.ivfTYNl;
        if (j10 != -9223372036854775807L && jMax >= j10) {
            jMax = Math.max(0L, j10 - 1);
        }
        long jEszJ2B0a = eszJ2B0a(pGzD6265BsO5Vo, jMax, false);
        long j11 = this.yxejkub;
        MNBnd mNBnd2 = this.osx7Pl0E;
        this.yxejkub = j11 + (mNBnd2.aXYSYCVY - jEszJ2B0a);
        this.osx7Pl0E = mNBnd2.aXYSYCVY(jEszJ2B0a);
    }

    public final void oZ7qYn() {
        if (!jAM6dcNA()) {
            return;
        }
        int i10 = 0;
        while (true) {
            nr8mxeqi.PGzD6265 pGzD6265 = this.uYRSwDm;
            if (i10 >= pGzD6265.eszJ2B0a) {
                return;
            }
            boolean zELbhX59K = pGzD6265.eLbhX59K(i10);
            nr8mxeqi.Gyx10a gyx10a = this.uYRSwDm.eLbhX59K[i10];
            if (zELbhX59K && gyx10a != null) {
                gyx10a.dUI84();
            }
            i10++;
        }
    }

    public final void osx7Pl0E() {
        if (!jAM6dcNA()) {
            return;
        }
        int i10 = 0;
        while (true) {
            nr8mxeqi.PGzD6265 pGzD6265 = this.uYRSwDm;
            if (i10 >= pGzD6265.eszJ2B0a) {
                return;
            }
            boolean zELbhX59K = pGzD6265.eLbhX59K(i10);
            nr8mxeqi.Gyx10a gyx10a = this.uYRSwDm.eLbhX59K[i10];
            if (zELbhX59K && gyx10a != null) {
                gyx10a.zDWsfFRp();
            }
            i10++;
        }
    }

    public void oyaOvpOs() {
        osx7Pl0E();
        n84TFkA9(this.qLLw0g, this.eszJ2B0a);
    }

    public long q1ORKN() {
        return this.yxejkub;
    }

    public long qLLw0g() {
        if (this.zDWsfFRp) {
            return this.eszJ2B0a.zDWsfFRp();
        }
        return 0L;
    }

    public boolean rJCQt16() {
        if (this.zDWsfFRp) {
            return !this.ivfTYNl || this.eszJ2B0a.aXYSYCVY() == Long.MIN_VALUE;
        }
        return false;
    }

    public long rjljd6i() {
        if (!this.zDWsfFRp) {
            return this.osx7Pl0E.aXYSYCVY;
        }
        long jAXYSYCVY = this.ivfTYNl ? this.eszJ2B0a.aXYSYCVY() : Long.MIN_VALUE;
        return jAXYSYCVY == Long.MIN_VALUE ? this.osx7Pl0E.ivfTYNl : jAXYSYCVY;
    }

    public void rtsRj(long j10) {
        t3jmd7k.MY3jR.osx7Pl0E(jAM6dcNA());
        if (this.zDWsfFRp) {
            this.eszJ2B0a.eLbhX59K(eImdmIyv(j10));
        }
    }

    public void sMxPLer(C7hy1o c7hy1o) {
        if (c7hy1o == this.q1ORKN) {
            return;
        }
        osx7Pl0E();
        this.q1ORKN = c7hy1o;
        oZ7qYn();
    }

    public long uTIfLNK0() {
        return this.osx7Pl0E.aXYSYCVY + this.yxejkub;
    }

    public muq3905x.Db8eU7XV uYRSwDm() {
        return this.uTIfLNK0;
    }

    public nr8mxeqi.PGzD6265 yxejkub() {
        return this.uYRSwDm;
    }

    public void zDWsfFRp(long j10) {
        t3jmd7k.MY3jR.osx7Pl0E(jAM6dcNA());
        this.eszJ2B0a.eszJ2B0a(eImdmIyv(j10));
    }

    public C7hy1o zPJpxWz() {
        return this.q1ORKN;
    }
}
