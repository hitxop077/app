package com.google.android.exoplayer2;

import android.util.Pair;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public abstract class MY3jR extends FgkUs1 {
    public final int gmzPK;
    public final boolean xINpNt2d;
    public final muq3905x.ECK8f zYD7SXW6;

    public MY3jR(boolean z10, muq3905x.ECK8f eCK8f) {
        this.xINpNt2d = z10;
        this.zYD7SXW6 = eCK8f;
        this.gmzPK = eCK8f.getLength();
    }

    public static Object gA0EO(Object obj, Object obj2) {
        return Pair.create(obj, obj2);
    }

    public static Object nyeBEo(Object obj) {
        return ((Pair) obj).second;
    }

    public static Object wtGiK9b(Object obj) {
        return ((Pair) obj).first;
    }

    public final int ceTXybVl(int i10, boolean z10) {
        if (z10) {
            return this.zYD7SXW6.eszJ2B0a(i10);
        }
        if (i10 > 0) {
            return i10 - 1;
        }
        return -1;
    }

    public abstract FgkUs1 d3penA(int i10);

    @Override // com.google.android.exoplayer2.FgkUs1
    public int dUI84(boolean z10) {
        int i10 = this.gmzPK;
        if (i10 == 0) {
            return -1;
        }
        if (this.xINpNt2d) {
            z10 = false;
        }
        int iELbhX59K = z10 ? this.zYD7SXW6.eLbhX59K() : i10 - 1;
        while (d3penA(iELbhX59K).n84TFkA9()) {
            iELbhX59K = ceTXybVl(iELbhX59K, z10);
            if (iELbhX59K == -1) {
                return -1;
            }
        }
        return z3luKc(iELbhX59K) + d3penA(iELbhX59K).dUI84(z10);
    }

    public abstract int eImdmIyv(Object obj);

    public abstract int eTQUrp(int i10);

    public final int egsKh(int i10, boolean z10) {
        if (z10) {
            return this.zYD7SXW6.aXYSYCVY(i10);
        }
        if (i10 < this.gmzPK - 1) {
            return i10 + 1;
        }
        return -1;
    }

    public abstract int fk0tr(int i10);

    @Override // com.google.android.exoplayer2.FgkUs1
    public int ivfTYNl(boolean z10) {
        if (this.gmzPK == 0) {
            return -1;
        }
        if (this.xINpNt2d) {
            z10 = false;
        }
        int iIvfTYNl = z10 ? this.zYD7SXW6.ivfTYNl() : 0;
        while (d3penA(iIvfTYNl).n84TFkA9()) {
            iIvfTYNl = egsKh(iIvfTYNl, z10);
            if (iIvfTYNl == -1) {
                return -1;
            }
        }
        return z3luKc(iIvfTYNl) + d3penA(iIvfTYNl).ivfTYNl(z10);
    }

    public abstract Object jdF33N(int i10);

    public abstract int mK94T(int i10);

    @Override // com.google.android.exoplayer2.FgkUs1
    public int mTWLV(int i10, int i11, boolean z10) {
        if (this.xINpNt2d) {
            if (i11 == 1) {
                i11 = 2;
            }
            z10 = false;
        }
        int iETQUrp = eTQUrp(i10);
        int iZ3luKc = z3luKc(iETQUrp);
        int iMTWLV = d3penA(iETQUrp).mTWLV(i10 - iZ3luKc, i11 != 2 ? i11 : 0, z10);
        if (iMTWLV != -1) {
            return iZ3luKc + iMTWLV;
        }
        int iCeTXybVl = ceTXybVl(iETQUrp, z10);
        while (iCeTXybVl != -1 && d3penA(iCeTXybVl).n84TFkA9()) {
            iCeTXybVl = ceTXybVl(iCeTXybVl, z10);
        }
        if (iCeTXybVl != -1) {
            return z3luKc(iCeTXybVl) + d3penA(iCeTXybVl).dUI84(z10);
        }
        if (i11 == 2) {
            return dUI84(z10);
        }
        return -1;
    }

    @Override // com.google.android.exoplayer2.FgkUs1
    public final int osx7Pl0E(Object obj) {
        int iOsx7Pl0E;
        if (!(obj instanceof Pair)) {
            return -1;
        }
        Object objWtGiK9b = wtGiK9b(obj);
        Object objNyeBEo = nyeBEo(obj);
        int iEImdmIyv = eImdmIyv(objWtGiK9b);
        if (iEImdmIyv == -1 || (iOsx7Pl0E = d3penA(iEImdmIyv).osx7Pl0E(objNyeBEo)) == -1) {
            return -1;
        }
        return fk0tr(iEImdmIyv) + iOsx7Pl0E;
    }

    @Override // com.google.android.exoplayer2.FgkUs1
    public final FgkUs1.AAnYcst q1ORKN(Object obj, FgkUs1.AAnYcst aAnYcst) {
        Object objWtGiK9b = wtGiK9b(obj);
        Object objNyeBEo = nyeBEo(obj);
        int iEImdmIyv = eImdmIyv(objWtGiK9b);
        int iZ3luKc = z3luKc(iEImdmIyv);
        d3penA(iEImdmIyv).q1ORKN(objNyeBEo, aAnYcst);
        aAnYcst.gmzPK += iZ3luKc;
        aAnYcst.vo5p9AUA = obj;
        return aAnYcst;
    }

    @Override // com.google.android.exoplayer2.FgkUs1
    public final FgkUs1.AAnYcst qLLw0g(int i10, FgkUs1.AAnYcst aAnYcst, boolean z10) {
        int iMK94T = mK94T(i10);
        int iZ3luKc = z3luKc(iMK94T);
        d3penA(iMK94T).qLLw0g(i10 - fk0tr(iMK94T), aAnYcst, z10);
        aAnYcst.gmzPK += iZ3luKc;
        if (z10) {
            aAnYcst.vo5p9AUA = gA0EO(jdF33N(iMK94T), t3jmd7k.MY3jR.ivfTYNl(aAnYcst.vo5p9AUA));
        }
        return aAnYcst;
    }

    @Override // com.google.android.exoplayer2.FgkUs1
    public final Object rJCQt16(int i10) {
        int iMK94T = mK94T(i10);
        return gA0EO(jdF33N(iMK94T), d3penA(iMK94T).rJCQt16(i10 - fk0tr(iMK94T)));
    }

    @Override // com.google.android.exoplayer2.FgkUs1
    public int rjljd6i(int i10, int i11, boolean z10) {
        if (this.xINpNt2d) {
            if (i11 == 1) {
                i11 = 2;
            }
            z10 = false;
        }
        int iETQUrp = eTQUrp(i10);
        int iZ3luKc = z3luKc(iETQUrp);
        int iRjljd6i = d3penA(iETQUrp).rjljd6i(i10 - iZ3luKc, i11 != 2 ? i11 : 0, z10);
        if (iRjljd6i != -1) {
            return iZ3luKc + iRjljd6i;
        }
        int iEgsKh = egsKh(iETQUrp, z10);
        while (iEgsKh != -1 && d3penA(iEgsKh).n84TFkA9()) {
            iEgsKh = egsKh(iEgsKh, z10);
        }
        if (iEgsKh != -1) {
            return z3luKc(iEgsKh) + d3penA(iEgsKh).ivfTYNl(z10);
        }
        if (i11 == 2) {
            return ivfTYNl(z10);
        }
        return -1;
    }

    @Override // com.google.android.exoplayer2.FgkUs1
    public final FgkUs1.LNd998w rtsRj(int i10, FgkUs1.LNd998w lNd998w, long j10) {
        int iETQUrp = eTQUrp(i10);
        int iZ3luKc = z3luKc(iETQUrp);
        int iFk0tr = fk0tr(iETQUrp);
        d3penA(iETQUrp).rtsRj(i10 - iZ3luKc, lNd998w, j10);
        Object objJdF33N = jdF33N(iETQUrp);
        if (!FgkUs1.LNd998w.lw3QOa.equals(lNd998w.njNibPNp)) {
            objJdF33N = gA0EO(objJdF33N, lNd998w.njNibPNp);
        }
        lNd998w.njNibPNp = objJdF33N;
        lNd998w.cOkM2 += iFk0tr;
        lNd998w.sRtu3PUY += iFk0tr;
        return lNd998w;
    }

    public abstract int z3luKc(int i10);
}
