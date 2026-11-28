package com.google.android.exoplayer2;

import kotlin.jvm.internal.LongCompanionObject;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public abstract class U080F implements LV4CzgpJ, GAJbYy {
    public boolean bBHqyf;
    public boolean ca3iT;
    public long dNE3s;
    public int fdmP9GD;
    public PxxW8Q1 gmzPK;
    public long i2VlO;
    public final int njNibPNp;
    public LzHtV[] pz7TsV;
    public muq3905x.FsJiNjAN vskcqLTQ;
    public w071tq0.CPitRVD xINpNt2d;
    public int zYD7SXW6;
    public final ANa7XE vo5p9AUA = new ANa7XE();
    public long zigsCJW = Long.MIN_VALUE;

    public U080F(int i10) {
        this.njNibPNp = i10;
    }

    public abstract void aNB31q();

    public final void bzHsCEa(long j10, boolean z10) {
        this.ca3iT = false;
        this.i2VlO = j10;
        this.zigsCJW = j10;
        sVizei(j10, z10);
    }

    public final PxxW8Q1 ceTXybVl() {
        return (PxxW8Q1) t3jmd7k.MY3jR.ivfTYNl(this.gmzPK);
    }

    public final ANa7XE d3penA() {
        this.vo5p9AUA.eszJ2B0a();
        return this.vo5p9AUA;
    }

    @Override // com.google.android.exoplayer2.LV4CzgpJ
    public final muq3905x.FsJiNjAN dUI84() {
        return this.vskcqLTQ;
    }

    public final IMpOqqn egsKh(Throwable th2, LzHtV lzHtV, boolean z10, int i10) {
        int iN84TFkA9;
        if (lzHtV == null || this.bBHqyf) {
            iN84TFkA9 = 4;
        } else {
            this.bBHqyf = true;
            try {
                iN84TFkA9 = GAJbYy.n84TFkA9(aXYSYCVY(lzHtV));
                this.bBHqyf = false;
            } catch (IMpOqqn unused) {
                this.bBHqyf = false;
                iN84TFkA9 = 4;
            } catch (Throwable th3) {
                this.bBHqyf = false;
                throw th3;
            }
        }
        return IMpOqqn.createForRenderer(th2, getName(), f4bPf(), lzHtV, iN84TFkA9, z10, i10);
    }

    public final int f4bPf() {
        return this.zYD7SXW6;
    }

    @Override // com.google.android.exoplayer2.LV4CzgpJ
    public final void fk0tr(PxxW8Q1 pxxW8Q1, LzHtV[] lzHtVArr, muq3905x.FsJiNjAN fsJiNjAN, long j10, boolean z10, boolean z11, long j11, long j12) {
        t3jmd7k.MY3jR.osx7Pl0E(this.fdmP9GD == 0);
        this.gmzPK = pxxW8Q1;
        this.fdmP9GD = 1;
        fIz14cTt(z10, z11);
        yxejkub(lzHtVArr, fsJiNjAN, j11, j12);
        bzHsCEa(j10, z10);
    }

    @Override // com.google.android.exoplayer2.LV4CzgpJ
    public final void gA0EO(int i10, w071tq0.CPitRVD cPitRVD) {
        this.zYD7SXW6 = i10;
        this.xINpNt2d = cPitRVD;
    }

    public final int gOqrBax(ANa7XE aNa7XE, btej7.W7Cnq5 w7Cnq5, int i10) {
        int iELbhX59K = ((muq3905x.FsJiNjAN) t3jmd7k.MY3jR.ivfTYNl(this.vskcqLTQ)).eLbhX59K(aNa7XE, w7Cnq5, i10);
        if (iELbhX59K != -4) {
            if (iELbhX59K == -5) {
                LzHtV lzHtV = (LzHtV) t3jmd7k.MY3jR.ivfTYNl(aNa7XE.aXYSYCVY);
                if (lzHtV.sRtu3PUY != LongCompanionObject.MAX_VALUE) {
                    aNa7XE.aXYSYCVY = lzHtV.aXYSYCVY().gbFHS2(lzHtV.sRtu3PUY + this.dNE3s).gA0EO();
                }
            }
            return iELbhX59K;
        }
        if (w7Cnq5.yxejkub()) {
            this.zigsCJW = Long.MIN_VALUE;
            return this.ca3iT ? -4 : -3;
        }
        long j10 = w7Cnq5.xINpNt2d + this.dNE3s;
        w7Cnq5.xINpNt2d = j10;
        this.zigsCJW = Math.max(this.zigsCJW, j10);
        return iELbhX59K;
    }

    @Override // com.google.android.exoplayer2.LV4CzgpJ
    public final int getState() {
        return this.fdmP9GD;
    }

    @Override // com.google.android.exoplayer2.LV4CzgpJ
    public final long jAM6dcNA() {
        return this.zigsCJW;
    }

    public int jNLC3lHE(long j10) {
        return ((muq3905x.FsJiNjAN) t3jmd7k.MY3jR.ivfTYNl(this.vskcqLTQ)).zDWsfFRp(j10 - this.dNE3s);
    }

    public int jdF33N() {
        return 0;
    }

    @Override // com.google.android.exoplayer2.LV4CzgpJ
    public final void mK94T() {
        ((muq3905x.FsJiNjAN) t3jmd7k.MY3jR.ivfTYNl(this.vskcqLTQ)).aXYSYCVY();
    }

    public final w071tq0.CPitRVD myMyVU() {
        return (w071tq0.CPitRVD) t3jmd7k.MY3jR.ivfTYNl(this.xINpNt2d);
    }

    @Override // com.google.android.exoplayer2.LV4CzgpJ
    public t3jmd7k.JmXmcSi oyaOvpOs() {
        return null;
    }

    @Override // com.google.android.exoplayer2.LV4CzgpJ
    public final void reset() {
        t3jmd7k.MY3jR.osx7Pl0E(this.fdmP9GD == 0);
        this.vo5p9AUA.eszJ2B0a();
        m7KrVcu();
    }

    @Override // com.google.android.exoplayer2.LV4CzgpJ, com.google.android.exoplayer2.GAJbYy
    public final int rjljd6i() {
        return this.njNibPNp;
    }

    @Override // com.google.android.exoplayer2.LV4CzgpJ
    public final void rtsRj(long j10) {
        bzHsCEa(j10, false);
    }

    @Override // com.google.android.exoplayer2.LV4CzgpJ
    public final void sMxPLer() {
        this.ca3iT = true;
    }

    public abstract void sVizei(long j10, boolean z10);

    public final LzHtV[] sgXstV() {
        return (LzHtV[]) t3jmd7k.MY3jR.ivfTYNl(this.pz7TsV);
    }

    @Override // com.google.android.exoplayer2.LV4CzgpJ
    public final void start() {
        t3jmd7k.MY3jR.osx7Pl0E(this.fdmP9GD == 1);
        this.fdmP9GD = 2;
        rrOpSI();
    }

    @Override // com.google.android.exoplayer2.LV4CzgpJ
    public final void stop() {
        t3jmd7k.MY3jR.osx7Pl0E(this.fdmP9GD == 2);
        this.fdmP9GD = 1;
        hOK23P5();
    }

    @Override // com.google.android.exoplayer2.LV4CzgpJ
    public final boolean uTIfLNK0() {
        return this.ca3iT;
    }

    public final boolean ydGaB1bU() {
        return zPJpxWz() ? this.ca3iT : ((muq3905x.FsJiNjAN) t3jmd7k.MY3jR.ivfTYNl(this.vskcqLTQ)).eszJ2B0a();
    }

    public abstract void yiLiUsMh(LzHtV[] lzHtVArr, long j10, long j11);

    @Override // com.google.android.exoplayer2.LV4CzgpJ
    public final void yxejkub(LzHtV[] lzHtVArr, muq3905x.FsJiNjAN fsJiNjAN, long j10, long j11) {
        t3jmd7k.MY3jR.osx7Pl0E(!this.ca3iT);
        this.vskcqLTQ = fsJiNjAN;
        if (this.zigsCJW == Long.MIN_VALUE) {
            this.zigsCJW = j10;
        }
        this.pz7TsV = lzHtVArr;
        this.dNE3s = j11;
        yiLiUsMh(lzHtVArr, j10, j11);
    }

    public final IMpOqqn z3luKc(Throwable th2, LzHtV lzHtV, int i10) {
        return egsKh(th2, lzHtV, false, i10);
    }

    @Override // com.google.android.exoplayer2.LV4CzgpJ
    public final void zDWsfFRp() {
        t3jmd7k.MY3jR.osx7Pl0E(this.fdmP9GD == 1);
        this.vo5p9AUA.eszJ2B0a();
        this.fdmP9GD = 0;
        this.vskcqLTQ = null;
        this.pz7TsV = null;
        this.ca3iT = false;
        aNB31q();
    }

    @Override // com.google.android.exoplayer2.LV4CzgpJ
    public final boolean zPJpxWz() {
        return this.zigsCJW == Long.MIN_VALUE;
    }

    @Override // com.google.android.exoplayer2.LV4CzgpJ
    public final GAJbYy eTQUrp() {
        return this;
    }

    public void hOK23P5() {
    }

    public void m7KrVcu() {
    }

    public void rrOpSI() {
    }

    public void fIz14cTt(boolean z10, boolean z11) {
    }

    @Override // com.google.android.exoplayer2.ANdw3bYe.AAnYcst
    public void q1ORKN(int i10, Object obj) {
    }
}
