package com.google.android.exoplayer2;

import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.Message;
import android.os.SystemClock;
import android.util.Pair;
import com.google.android.exoplayer2.metadata.Metadata;
import com.google.common.collect.NrgHOGN;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Set;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.jvm.internal.LongCompanionObject;
import p021ai.protectt.app.security.attestation.RkpDetection;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class Ctz0A implements Handler.Callback, muq3905x.LksRT6.MY3jR, nr8mxeqi.IMpOqqn.MY3jR, B7jyquGm.LNd998w, Jg4Z0Io9.MY3jR, ANdw3bYe.MY3jR {
    public S9Hj6Bxi aunfN;
    public final long bBHqyf;
    public N1vNRFSd c7YX1WU9;
    public final Jg4Z0Io9 cOkM2;
    public final FgkUs1.AAnYcst ca3iT;
    public final HandlerThread dNE3s;
    public long dUMDR3 = -9223372036854775807L;
    public boolean egwiL;
    public final IGmZk fdmP9GD;
    public boolean gWHlGdCk;
    public final GAJbYy[] gmzPK;
    public final long gzG2nSGx;
    public boolean hPPIn;
    public final Looper i2VlO;
    public int iAc5tE;
    public IMpOqqn iKLSkMU1;
    public boolean jac3rpKK;
    public GU39Hcg jjhZYMmG;
    public final B7jyquGm kEFka3;
    public int kTQyJgB;
    public final XbU7b lw3QOa;
    public QeEV5ji lxTJQA;
    public boolean mmRtg;
    public final PI2oT3rO nhkrxQ;
    public final LV4CzgpJ[] njNibPNp;
    public long pl7gz;
    public final t3jmd7k.U080F pz7TsV;
    public final F2eIDhA8 qLTwSRg;
    public boolean qfNLGfG;
    public boolean rNBr2J6;
    public final ArrayList sRtu3PUY;
    public boolean tEbMphw;
    public boolean tsE7SX;
    public boolean unpHX;
    public final Set vo5p9AUA;
    public final ay2txtgj.N1vNRFSd vskcqLTQ;
    public int vzUOf;
    public long xDFeab8G;
    public final nr8mxeqi.PGzD6265 xINpNt2d;
    public final boolean xnFvJEz;
    public final t3jmd7k.LNd998w ytgMq;
    public final nr8mxeqi.IMpOqqn zYD7SXW6;
    public final FgkUs1.LNd998w zigsCJW;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst {
        public final muq3905x.ECK8f aXYSYCVY;
        public final int eLbhX59K;
        public final List eszJ2B0a;
        public final long zDWsfFRp;

        public /* synthetic */ AAnYcst(List list, muq3905x.ECK8f eCK8f, int i10, long j10, MY3jR mY3jR) {
            this(list, eCK8f, i10, j10);
        }

        public AAnYcst(List list, muq3905x.ECK8f eCK8f, int i10, long j10) {
            this.eszJ2B0a = list;
            this.aXYSYCVY = eCK8f;
            this.eLbhX59K = i10;
            this.zDWsfFRp = j10;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class GU39Hcg {
        public final int aXYSYCVY;
        public final long eLbhX59K;
        public final FgkUs1 eszJ2B0a;

        public GU39Hcg(FgkUs1 fgkUs1, int i10, long j10) {
            this.eszJ2B0a = fgkUs1;
            this.aXYSYCVY = i10;
            this.eLbhX59K = j10;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class LNd998w implements Comparable {
        public long gmzPK;
        public final ANdw3bYe njNibPNp;
        public int vo5p9AUA;
        public Object zYD7SXW6;

        public LNd998w(ANdw3bYe aNdw3bYe) {
            this.njNibPNp = aNdw3bYe;
        }

        @Override // java.lang.Comparable
        /* JADX INFO: renamed from: eszJ2B0a, reason: merged with bridge method [inline-methods] */
        public int compareTo(LNd998w lNd998w) {
            Object obj = this.zYD7SXW6;
            if ((obj == null) != (lNd998w.zYD7SXW6 == null)) {
                return obj != null ? -1 : 1;
            }
            if (obj == null) {
                return 0;
            }
            int i10 = this.vo5p9AUA - lNd998w.vo5p9AUA;
            return i10 != 0 ? i10 : t3jmd7k.YcaGN.uYRSwDm(this.gmzPK, lNd998w.gmzPK);
        }

        public void osx7Pl0E(int i10, long j10, Object obj) {
            this.vo5p9AUA = i10;
            this.gmzPK = j10;
            this.zYD7SXW6 = obj;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class MY3jR implements LV4CzgpJ.MY3jR {
        public MY3jR() {
        }

        @Override // com.google.android.exoplayer2.LV4CzgpJ.MY3jR
        public void aXYSYCVY(long j10) {
            if (j10 >= 2000) {
                Ctz0A.this.gWHlGdCk = true;
            }
        }

        @Override // com.google.android.exoplayer2.LV4CzgpJ.MY3jR
        public void eszJ2B0a() {
            Ctz0A.this.pz7TsV.rjljd6i(2);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class N1vNRFSd {
        public QeEV5ji aXYSYCVY;
        public int dUI84;
        public int eLbhX59K;
        public boolean eszJ2B0a;
        public int ivfTYNl;
        public boolean osx7Pl0E;
        public boolean zDWsfFRp;

        public N1vNRFSd(QeEV5ji qeEV5ji) {
            this.aXYSYCVY = qeEV5ji;
        }

        public void aXYSYCVY(int i10) {
            this.eszJ2B0a |= i10 > 0;
            this.eLbhX59K += i10;
        }

        public void eLbhX59K(int i10) {
            this.eszJ2B0a = true;
            this.osx7Pl0E = true;
            this.dUI84 = i10;
        }

        public void ivfTYNl(int i10) {
            if (this.zDWsfFRp && this.ivfTYNl != 5) {
                t3jmd7k.MY3jR.eszJ2B0a(i10 == 5);
                return;
            }
            this.eszJ2B0a = true;
            this.zDWsfFRp = true;
            this.ivfTYNl = i10;
        }

        public void zDWsfFRp(QeEV5ji qeEV5ji) {
            this.eszJ2B0a |= this.aXYSYCVY != qeEV5ji;
            this.aXYSYCVY = qeEV5ji;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static class RFQ3AA8 {
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class W7Cnq5 {
        public final long aXYSYCVY;
        public final long eLbhX59K;
        public final muq3905x.IMpOqqn.AAnYcst eszJ2B0a;
        public final boolean ivfTYNl;
        public final boolean osx7Pl0E;
        public final boolean zDWsfFRp;

        public W7Cnq5(muq3905x.IMpOqqn.AAnYcst aAnYcst, long j10, long j11, boolean z10, boolean z11, boolean z12) {
            this.eszJ2B0a = aAnYcst;
            this.aXYSYCVY = j10;
            this.eLbhX59K = j11;
            this.zDWsfFRp = z10;
            this.ivfTYNl = z11;
            this.osx7Pl0E = z12;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public interface XbU7b {
        void eszJ2B0a(N1vNRFSd n1vNRFSd);
    }

    public Ctz0A(LV4CzgpJ[] lV4CzgpJArr, nr8mxeqi.IMpOqqn iMpOqqn, nr8mxeqi.PGzD6265 pGzD6265, IGmZk iGmZk, ay2txtgj.N1vNRFSd n1vNRFSd, int i10, boolean z10, w071tq0.MY3jR mY3jR, S9Hj6Bxi s9Hj6Bxi, PI2oT3rO pI2oT3rO, long j10, boolean z11, Looper looper, t3jmd7k.LNd998w lNd998w, XbU7b xbU7b, w071tq0.CPitRVD cPitRVD) {
        this.lw3QOa = xbU7b;
        this.njNibPNp = lV4CzgpJArr;
        this.zYD7SXW6 = iMpOqqn;
        this.xINpNt2d = pGzD6265;
        this.fdmP9GD = iGmZk;
        this.vskcqLTQ = n1vNRFSd;
        this.vzUOf = i10;
        this.tsE7SX = z10;
        this.aunfN = s9Hj6Bxi;
        this.nhkrxQ = pI2oT3rO;
        this.gzG2nSGx = j10;
        this.pl7gz = j10;
        this.jac3rpKK = z11;
        this.ytgMq = lNd998w;
        this.bBHqyf = iGmZk.osx7Pl0E();
        this.xnFvJEz = iGmZk.aXYSYCVY();
        QeEV5ji qeEV5jiQLLw0g = QeEV5ji.qLLw0g(pGzD6265);
        this.lxTJQA = qeEV5jiQLLw0g;
        this.c7YX1WU9 = new N1vNRFSd(qeEV5jiQLLw0g);
        this.gmzPK = new GAJbYy[lV4CzgpJArr.length];
        for (int i11 = 0; i11 < lV4CzgpJArr.length; i11++) {
            lV4CzgpJArr[i11].gA0EO(i11, cPitRVD);
            this.gmzPK[i11] = lV4CzgpJArr[i11].eTQUrp();
        }
        this.cOkM2 = new Jg4Z0Io9(this, lNd998w);
        this.sRtu3PUY = new ArrayList();
        this.vo5p9AUA = NrgHOGN.oZ7qYn();
        this.zigsCJW = new FgkUs1.LNd998w();
        this.ca3iT = new FgkUs1.AAnYcst();
        iMpOqqn.eLbhX59K(this, n1vNRFSd);
        this.qfNLGfG = true;
        Handler handler = new Handler(looper);
        this.qLTwSRg = new F2eIDhA8(mY3jR, handler);
        this.kEFka3 = new B7jyquGm(this, mY3jR, handler, cPitRVD);
        HandlerThread handlerThread = new HandlerThread("ExoPlayer:Playback", -16);
        this.dNE3s = handlerThread;
        handlerThread.start();
        Looper looper2 = handlerThread.getLooper();
        this.i2VlO = looper2;
        this.pz7TsV = lNd998w.zDWsfFRp(looper2, this);
    }

    public static boolean aNB31q(LV4CzgpJ lV4CzgpJ) {
        return lV4CzgpJ.getState() != 0;
    }

    public static Pair asrpyB(FgkUs1 fgkUs1, GU39Hcg gU39Hcg, boolean z10, int i10, boolean z11, FgkUs1.LNd998w lNd998w, FgkUs1.AAnYcst aAnYcst) {
        Object objK1RnCK1W;
        FgkUs1 fgkUs2 = gU39Hcg.eszJ2B0a;
        if (fgkUs1.n84TFkA9()) {
            return null;
        }
        boolean zN84TFkA9 = fgkUs2.n84TFkA9();
        FgkUs1 fgkUs3 = fgkUs2;
        if (zN84TFkA9) {
            fgkUs3 = fgkUs1;
        }
        try {
            Pair pairUYRSwDm = fgkUs3.uYRSwDm(lNd998w, aAnYcst, gU39Hcg.aXYSYCVY, gU39Hcg.eLbhX59K);
            FgkUs1 fgkUs4 = fgkUs3;
            if (fgkUs1.equals(fgkUs4)) {
                return pairUYRSwDm;
            }
            if (fgkUs1.osx7Pl0E(pairUYRSwDm.first) != -1) {
                return (fgkUs4.q1ORKN(pairUYRSwDm.first, aAnYcst).fdmP9GD && fgkUs4.jAM6dcNA(aAnYcst.gmzPK, lNd998w).cOkM2 == fgkUs4.osx7Pl0E(pairUYRSwDm.first)) ? fgkUs1.uYRSwDm(lNd998w, aAnYcst, fgkUs1.q1ORKN(pairUYRSwDm.first, aAnYcst).gmzPK, gU39Hcg.eLbhX59K) : pairUYRSwDm;
            }
            if (z10 && (objK1RnCK1W = k1RnCK1W(lNd998w, aAnYcst, i10, z11, pairUYRSwDm.first, fgkUs4, fgkUs1)) != null) {
                return fgkUs1.uYRSwDm(lNd998w, aAnYcst, fgkUs1.q1ORKN(objK1RnCK1W, aAnYcst).gmzPK, -9223372036854775807L);
            }
            return null;
        } catch (IndexOutOfBoundsException unused) {
        }
    }

    public static W7Cnq5 ax4dV(FgkUs1 fgkUs1, QeEV5ji qeEV5ji, GU39Hcg gU39Hcg, F2eIDhA8 f2eIDhA8, int i10, boolean z10, FgkUs1.LNd998w lNd998w, FgkUs1.AAnYcst aAnYcst) {
        int iIvfTYNl;
        boolean z11;
        boolean z12;
        boolean z13;
        int iIvfTYNl2;
        boolean z14;
        FgkUs1 fgkUs2;
        FgkUs1.AAnYcst aAnYcst2;
        long j10;
        int i11;
        boolean z15;
        boolean z16;
        boolean z17;
        if (fgkUs1.n84TFkA9()) {
            return new W7Cnq5(QeEV5ji.q1ORKN(), 0L, -9223372036854775807L, false, true, false);
        }
        muq3905x.IMpOqqn.AAnYcst aAnYcst3 = qeEV5ji.aXYSYCVY;
        Object obj = aAnYcst3.eszJ2B0a;
        boolean zSVizei = sVizei(qeEV5ji, aAnYcst);
        long jLongValue = (qeEV5ji.aXYSYCVY.aXYSYCVY() || zSVizei) ? qeEV5ji.eLbhX59K : qeEV5ji.rtsRj;
        long j11 = -9223372036854775807L;
        boolean z18 = false;
        if (gU39Hcg != null) {
            Pair pairAsrpyB = asrpyB(fgkUs1, gU39Hcg, true, i10, z10, lNd998w, aAnYcst);
            if (pairAsrpyB == null) {
                iIvfTYNl = fgkUs1.ivfTYNl(z10);
                jLongValue = jLongValue;
                z15 = false;
                z16 = false;
                z17 = true;
            } else {
                if (gU39Hcg.eLbhX59K == -9223372036854775807L) {
                    iIvfTYNl = fgkUs1.q1ORKN(pairAsrpyB.first, aAnYcst).gmzPK;
                    jLongValue = jLongValue;
                    z15 = false;
                } else {
                    obj = pairAsrpyB.first;
                    jLongValue = ((Long) pairAsrpyB.second).longValue();
                    iIvfTYNl = -1;
                    z15 = true;
                }
                z16 = qeEV5ji.ivfTYNl == 4;
                z17 = false;
            }
            z13 = z15;
            z11 = z16;
            z12 = z17;
        } else {
            j11 = -9223372036854775807L;
            if (qeEV5ji.eszJ2B0a.n84TFkA9()) {
                iIvfTYNl = fgkUs1.ivfTYNl(z10);
            } else if (fgkUs1.osx7Pl0E(obj) == -1) {
                Object objK1RnCK1W = k1RnCK1W(lNd998w, aAnYcst, i10, z10, obj, qeEV5ji.eszJ2B0a, fgkUs1);
                if (objK1RnCK1W == null) {
                    iIvfTYNl2 = fgkUs1.ivfTYNl(z10);
                    z14 = true;
                } else {
                    iIvfTYNl2 = fgkUs1.q1ORKN(objK1RnCK1W, aAnYcst).gmzPK;
                    z14 = false;
                }
                iIvfTYNl = iIvfTYNl2;
                obj = obj;
                jLongValue = jLongValue;
                z12 = z14;
                z11 = false;
                z13 = false;
            } else if (jLongValue == -9223372036854775807L) {
                iIvfTYNl = fgkUs1.q1ORKN(obj, aAnYcst).gmzPK;
                obj = obj;
            } else if (zSVizei) {
                qeEV5ji.eszJ2B0a.q1ORKN(aAnYcst3.eszJ2B0a, aAnYcst);
                if (qeEV5ji.eszJ2B0a.jAM6dcNA(aAnYcst.gmzPK, lNd998w).cOkM2 == qeEV5ji.eszJ2B0a.osx7Pl0E(aAnYcst3.eszJ2B0a)) {
                    Pair pairUYRSwDm = fgkUs1.uYRSwDm(lNd998w, aAnYcst, fgkUs1.q1ORKN(obj, aAnYcst).gmzPK, aAnYcst.rJCQt16() + jLongValue);
                    obj = pairUYRSwDm.first;
                    jLongValue = ((Long) pairUYRSwDm.second).longValue();
                } else {
                    obj = obj;
                    jLongValue = jLongValue;
                }
                iIvfTYNl = -1;
                z11 = false;
                z12 = false;
                z13 = true;
            } else {
                obj = obj;
                iIvfTYNl = -1;
                z11 = false;
                z12 = false;
                z13 = false;
            }
            z11 = false;
            z12 = false;
            z13 = false;
        }
        if (iIvfTYNl != -1) {
            fgkUs2 = fgkUs1;
            Pair pairUYRSwDm2 = fgkUs2.uYRSwDm(lNd998w, aAnYcst, iIvfTYNl, -9223372036854775807L);
            aAnYcst2 = aAnYcst;
            obj = pairUYRSwDm2.first;
            jLongValue = ((Long) pairUYRSwDm2.second).longValue();
            j10 = j11;
        } else {
            fgkUs2 = fgkUs1;
            aAnYcst2 = aAnYcst;
            j10 = jLongValue;
        }
        muq3905x.IMpOqqn.AAnYcst aAnYcstETQUrp = f2eIDhA8.eTQUrp(fgkUs2, obj, jLongValue);
        int i12 = aAnYcstETQUrp.ivfTYNl;
        boolean z19 = i12 == -1 || ((i11 = aAnYcst3.ivfTYNl) != -1 && i12 >= i11);
        if (aAnYcst3.eszJ2B0a.equals(obj) && !aAnYcst3.aXYSYCVY() && !aAnYcstETQUrp.aXYSYCVY() && z19) {
            z18 = true;
        }
        muq3905x.IMpOqqn.AAnYcst aAnYcst4 = aAnYcstETQUrp;
        boolean zSgXstV = sgXstV(zSVizei, aAnYcst3, jLongValue, aAnYcst4, fgkUs2.q1ORKN(obj, aAnYcst2), j10);
        if (z18 || zSgXstV) {
            aAnYcst4 = aAnYcst3;
        }
        if (aAnYcst4.aXYSYCVY()) {
            if (aAnYcst4.equals(aAnYcst3)) {
                jLongValue = qeEV5ji.rtsRj;
            } else {
                fgkUs2.q1ORKN(aAnYcst4.eszJ2B0a, aAnYcst2);
                jLongValue = aAnYcst4.eLbhX59K == aAnYcst2.uYRSwDm(aAnYcst4.aXYSYCVY) ? aAnYcst2.zPJpxWz() : 0L;
            }
        }
        return new W7Cnq5(aAnYcst4, jLongValue, j10, z11, z12, z13);
    }

    public static LzHtV[] bsO5Vo(nr8mxeqi.Gyx10a gyx10a) {
        int length = gyx10a != null ? gyx10a.length() : 0;
        LzHtV[] lzHtVArr = new LzHtV[length];
        for (int i10 = 0; i10 < length; i10++) {
            lzHtVArr[i10] = gyx10a.zPJpxWz(i10);
        }
        return lzHtVArr;
    }

    public static /* synthetic */ void ivfTYNl(Ctz0A ctz0A, ANdw3bYe aNdw3bYe) {
        ctz0A.getClass();
        try {
            ctz0A.q1ORKN(aNdw3bYe);
        } catch (IMpOqqn e10) {
            t3jmd7k.O5Z56VT6.zDWsfFRp("ExoPlayerImplInternal", "Unexpected error delivering message on external thread.", e10);
            throw new RuntimeException(e10);
        }
    }

    public static Object k1RnCK1W(FgkUs1.LNd998w lNd998w, FgkUs1.AAnYcst aAnYcst, int i10, boolean z10, Object obj, FgkUs1 fgkUs1, FgkUs1 fgkUs2) {
        int iOsx7Pl0E = fgkUs1.osx7Pl0E(obj);
        int iUTIfLNK0 = fgkUs1.uTIfLNK0();
        int i11 = 0;
        int iOZ7qYn = iOsx7Pl0E;
        int iOsx7Pl0E2 = -1;
        while (i11 < iUTIfLNK0 && iOsx7Pl0E2 == -1) {
            FgkUs1.LNd998w lNd998w2 = lNd998w;
            FgkUs1.AAnYcst aAnYcst2 = aAnYcst;
            int i12 = i10;
            boolean z11 = z10;
            FgkUs1 fgkUs3 = fgkUs1;
            iOZ7qYn = fgkUs3.oZ7qYn(iOZ7qYn, aAnYcst2, lNd998w2, i12, z11);
            if (iOZ7qYn == -1) {
                break;
            }
            iOsx7Pl0E2 = fgkUs2.osx7Pl0E(fgkUs3.rJCQt16(iOZ7qYn));
            i11++;
            fgkUs1 = fgkUs3;
            aAnYcst = aAnYcst2;
            lNd998w = lNd998w2;
            i10 = i12;
            z10 = z11;
        }
        if (iOsx7Pl0E2 == -1) {
            return null;
        }
        return fgkUs2.rJCQt16(iOsx7Pl0E2);
    }

    public static boolean pGHyP(LNd998w lNd998w, FgkUs1 fgkUs1, FgkUs1 fgkUs2, int i10, boolean z10, FgkUs1.LNd998w lNd998w2, FgkUs1.AAnYcst aAnYcst) {
        Object obj = lNd998w.zYD7SXW6;
        if (obj == null) {
            Pair pairAsrpyB = asrpyB(fgkUs1, new GU39Hcg(lNd998w.njNibPNp.oZ7qYn(), lNd998w.njNibPNp.zDWsfFRp(), lNd998w.njNibPNp.osx7Pl0E() == Long.MIN_VALUE ? -9223372036854775807L : t3jmd7k.YcaGN.asrpyB(lNd998w.njNibPNp.osx7Pl0E())), false, i10, z10, lNd998w2, aAnYcst);
            if (pairAsrpyB == null) {
                return false;
            }
            lNd998w.osx7Pl0E(fgkUs1.osx7Pl0E(pairAsrpyB.first), ((Long) pairAsrpyB.second).longValue(), pairAsrpyB.first);
            if (lNd998w.njNibPNp.osx7Pl0E() == Long.MIN_VALUE) {
                rCZ0V(fgkUs1, lNd998w, lNd998w2, aAnYcst);
            }
            return true;
        }
        int iOsx7Pl0E = fgkUs1.osx7Pl0E(obj);
        if (iOsx7Pl0E == -1) {
            return false;
        }
        if (lNd998w.njNibPNp.osx7Pl0E() == Long.MIN_VALUE) {
            rCZ0V(fgkUs1, lNd998w, lNd998w2, aAnYcst);
            return true;
        }
        lNd998w.vo5p9AUA = iOsx7Pl0E;
        fgkUs2.q1ORKN(lNd998w.zYD7SXW6, aAnYcst);
        if (aAnYcst.fdmP9GD && fgkUs2.jAM6dcNA(aAnYcst.gmzPK, lNd998w2).cOkM2 == fgkUs2.osx7Pl0E(lNd998w.zYD7SXW6)) {
            Pair pairUYRSwDm = fgkUs1.uYRSwDm(lNd998w2, aAnYcst, fgkUs1.q1ORKN(lNd998w.zYD7SXW6, aAnYcst).gmzPK, lNd998w.gmzPK + aAnYcst.rJCQt16());
            lNd998w.osx7Pl0E(fgkUs1.osx7Pl0E(pairUYRSwDm.first), ((Long) pairUYRSwDm.second).longValue(), pairUYRSwDm.first);
        }
        return true;
    }

    public static void rCZ0V(FgkUs1 fgkUs1, LNd998w lNd998w, FgkUs1.LNd998w lNd998w2, FgkUs1.AAnYcst aAnYcst) {
        int i10 = fgkUs1.jAM6dcNA(fgkUs1.q1ORKN(lNd998w.zYD7SXW6, aAnYcst).gmzPK, lNd998w2).sRtu3PUY;
        Object obj = fgkUs1.qLLw0g(i10, aAnYcst, true).vo5p9AUA;
        long j10 = aAnYcst.zYD7SXW6;
        lNd998w.osx7Pl0E(i10, j10 != -9223372036854775807L ? j10 - 1 : LongCompanionObject.MAX_VALUE, obj);
    }

    public static boolean sVizei(QeEV5ji qeEV5ji, FgkUs1.AAnYcst aAnYcst) {
        muq3905x.IMpOqqn.AAnYcst aAnYcst2 = qeEV5ji.aXYSYCVY;
        FgkUs1 fgkUs1 = qeEV5ji.eszJ2B0a;
        return fgkUs1.n84TFkA9() || fgkUs1.q1ORKN(aAnYcst2.eszJ2B0a, aAnYcst).fdmP9GD;
    }

    public static boolean sgXstV(boolean z10, muq3905x.IMpOqqn.AAnYcst aAnYcst, long j10, muq3905x.IMpOqqn.AAnYcst aAnYcst2, FgkUs1.AAnYcst aAnYcst3, long j11) {
        if (!z10 && j10 == j11 && aAnYcst.eszJ2B0a.equals(aAnYcst2.eszJ2B0a)) {
            if (aAnYcst.aXYSYCVY() && aAnYcst3.oyaOvpOs(aAnYcst.aXYSYCVY)) {
                return (aAnYcst3.qLLw0g(aAnYcst.aXYSYCVY, aAnYcst.eLbhX59K) == 4 || aAnYcst3.qLLw0g(aAnYcst.aXYSYCVY, aAnYcst.eLbhX59K) == 2) ? false : true;
            }
            if (aAnYcst2.aXYSYCVY() && aAnYcst3.oyaOvpOs(aAnYcst2.aXYSYCVY)) {
                return true;
            }
        }
        return false;
    }

    /* JADX WARN: Code duplicated, block: B:24:0x00a1 A[Catch: all -> 0x00a4, TryCatch #2 {all -> 0x00a4, blocks: (B:22:0x0097, B:24:0x00a1, B:30:0x00ad, B:32:0x00b3, B:33:0x00b6, B:36:0x00be, B:40:0x00d0, B:44:0x00d8), top: B:94:0x0097 }] */
    /* JADX WARN: Code duplicated, block: B:28:0x00aa  */
    /* JADX WARN: Code duplicated, block: B:30:0x00ad A[Catch: all -> 0x00a4, TryCatch #2 {all -> 0x00a4, blocks: (B:22:0x0097, B:24:0x00a1, B:30:0x00ad, B:32:0x00b3, B:33:0x00b6, B:36:0x00be, B:40:0x00d0, B:44:0x00d8), top: B:94:0x0097 }] */
    /* JADX WARN: Code duplicated, block: B:32:0x00b3 A[Catch: all -> 0x00a4, TryCatch #2 {all -> 0x00a4, blocks: (B:22:0x0097, B:24:0x00a1, B:30:0x00ad, B:32:0x00b3, B:33:0x00b6, B:36:0x00be, B:40:0x00d0, B:44:0x00d8), top: B:94:0x0097 }] */
    /* JADX WARN: Code duplicated, block: B:36:0x00be A[Catch: all -> 0x00a4, TRY_LEAVE, TryCatch #2 {all -> 0x00a4, blocks: (B:22:0x0097, B:24:0x00a1, B:30:0x00ad, B:32:0x00b3, B:33:0x00b6, B:36:0x00be, B:40:0x00d0, B:44:0x00d8), top: B:94:0x0097 }] */
    /* JADX WARN: Code duplicated, block: B:46:0x00e1  */
    /* JADX WARN: Code duplicated, block: B:66:0x0119  */
    /* JADX WARN: Code duplicated, block: B:69:0x0122  */
    /* JADX WARN: Code duplicated, block: B:70:0x0124  */
    /* JADX WARN: Code duplicated, block: B:74:0x012d  */
    /* JADX WARN: Code duplicated, block: B:95:0x00c8 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    public final void aB0u11(GU39Hcg gU39Hcg) throws Throwable {
        long jLongValue;
        muq3905x.IMpOqqn.AAnYcst aAnYcstETQUrp;
        long j10;
        boolean z10;
        long j11;
        muq3905x.IMpOqqn.AAnYcst aAnYcst;
        long j12;
        muq3905x.IMpOqqn.AAnYcst aAnYcst2;
        C7hy1o c7hy1oMTWLV;
        long jRtsRj;
        QeEV5ji qeEV5ji;
        int i10;
        int i11;
        boolean z11;
        long j13;
        muq3905x.IMpOqqn.AAnYcst aAnYcst3;
        long j14;
        boolean z12;
        long jSgCXktTD;
        muq3905x.IMpOqqn.AAnYcst aAnYcst4;
        long j15;
        Ctz0A ctz0A = this;
        ctz0A.c7YX1WU9.aXYSYCVY(1);
        Pair pairAsrpyB = asrpyB(ctz0A.lxTJQA.eszJ2B0a, gU39Hcg, true, ctz0A.vzUOf, ctz0A.tsE7SX, ctz0A.zigsCJW, ctz0A.ca3iT);
        try {
            if (pairAsrpyB != null) {
                Object obj = pairAsrpyB.first;
                jLongValue = ((Long) pairAsrpyB.second).longValue();
                long j16 = gU39Hcg.eLbhX59K == -9223372036854775807L ? -9223372036854775807L : jLongValue;
                aAnYcstETQUrp = ctz0A.qLTwSRg.eTQUrp(ctz0A.lxTJQA.eszJ2B0a, obj, jLongValue);
                if (aAnYcstETQUrp.aXYSYCVY()) {
                    ctz0A.lxTJQA.eszJ2B0a.q1ORKN(aAnYcstETQUrp.eszJ2B0a, ctz0A.ca3iT);
                    jLongValue = ctz0A.ca3iT.uYRSwDm(aAnYcstETQUrp.aXYSYCVY) == aAnYcstETQUrp.eLbhX59K ? ctz0A.ca3iT.zPJpxWz() : 0L;
                    z10 = true;
                    j11 = j16;
                } else {
                    j10 = 0;
                    z10 = gU39Hcg.eLbhX59K == -9223372036854775807L;
                    j11 = j16;
                }
                if (ctz0A.lxTJQA.eszJ2B0a.n84TFkA9()) {
                    if (pairAsrpyB == null) {
                        if (ctz0A.lxTJQA.ivfTYNl != 1) {
                            ctz0A.jQ1un5PA(4);
                        }
                        ctz0A.ajI4U(false, true, false, true);
                    } else {
                        if (aAnYcstETQUrp.equals(ctz0A.lxTJQA.aXYSYCVY)) {
                            try {
                                c7hy1oMTWLV = ctz0A.qLTwSRg.mTWLV();
                                if (c7hy1oMTWLV == null && c7hy1oMTWLV.zDWsfFRp && jLongValue != j10) {
                                    jRtsRj = c7hy1oMTWLV.eszJ2B0a.rtsRj(jLongValue, ctz0A.aunfN);
                                } else {
                                    jRtsRj = jLongValue;
                                }
                                aAnYcst2 = aAnYcstETQUrp;
                                try {
                                    if (t3jmd7k.YcaGN.rD35B(jRtsRj) != t3jmd7k.YcaGN.rD35B(ctz0A.lxTJQA.rtsRj) && ((i10 = (qeEV5ji = ctz0A.lxTJQA).ivfTYNl) == 2 || i10 == 3)) {
                                        long j17 = qeEV5ji.rtsRj;
                                        i11 = 2;
                                        z11 = z10;
                                        j13 = j17;
                                        aAnYcst3 = aAnYcst2;
                                        j14 = j17;
                                    }
                                } catch (Throwable th2) {
                                    th = th2;
                                    z10 = z10;
                                    aAnYcst = aAnYcst2;
                                    j12 = jLongValue;
                                    ctz0A.lxTJQA = ctz0A.d3penA(aAnYcst, j12, j11, j12, z10, 2);
                                    throw th;
                                }
                            } catch (Throwable th3) {
                                th = th3;
                                z10 = z10;
                                aAnYcst2 = aAnYcstETQUrp;
                            }
                        } else {
                            aAnYcst2 = aAnYcstETQUrp;
                            jRtsRj = jLongValue;
                        }
                        try {
                            if (ctz0A.lxTJQA.ivfTYNl == 4) {
                                z12 = true;
                            } else {
                                z12 = false;
                            }
                            jSgCXktTD = ctz0A.sgCXktTD(aAnYcst2, jRtsRj, z12);
                            z10 |= jLongValue != jSgCXktTD;
                            try {
                                QeEV5ji qeEV5ji2 = ctz0A.lxTJQA;
                                FgkUs1 fgkUs1 = qeEV5ji2.eszJ2B0a;
                                aAnYcst4 = aAnYcst2;
                                j15 = j11;
                                try {
                                    ctz0A.k3b39g5(fgkUs1, aAnYcst4, fgkUs1, qeEV5ji2.aXYSYCVY, j15);
                                    aAnYcst3 = aAnYcst4;
                                    j11 = j15;
                                    j14 = jSgCXktTD;
                                    z11 = z10;
                                    i11 = 2;
                                    j13 = j14;
                                    ctz0A = this;
                                } catch (Throwable th4) {
                                    th = th4;
                                    aAnYcst = aAnYcst4;
                                    j11 = j15;
                                    z10 = z10;
                                    j12 = jSgCXktTD;
                                    ctz0A.lxTJQA = ctz0A.d3penA(aAnYcst, j12, j11, j12, z10, 2);
                                    throw th;
                                }
                            } catch (Throwable th5) {
                                th = th5;
                                aAnYcst = aAnYcst2;
                            }
                        } catch (Throwable th6) {
                            th = th6;
                            aAnYcst = aAnYcst2;
                            j12 = jLongValue;
                            ctz0A.lxTJQA = ctz0A.d3penA(aAnYcst, j12, j11, j12, z10, 2);
                            throw th;
                        }
                    }
                    ctz0A.lxTJQA = ctz0A.d3penA(aAnYcst3, j14, j11, j13, z11, i11);
                    return;
                }
                ctz0A.jjhZYMmG = gU39Hcg;
                aAnYcst3 = aAnYcstETQUrp;
                j14 = jLongValue;
                z11 = z10;
                i11 = 2;
                j13 = j14;
                ctz0A = this;
                ctz0A.lxTJQA = ctz0A.d3penA(aAnYcst3, j14, j11, j13, z11, i11);
                return;
            }
            Pair pairEImdmIyv = ctz0A.eImdmIyv(ctz0A.lxTJQA.eszJ2B0a);
            aAnYcstETQUrp = (muq3905x.IMpOqqn.AAnYcst) pairEImdmIyv.first;
            jLongValue = ((Long) pairEImdmIyv.second).longValue();
            z10 = !ctz0A.lxTJQA.eszJ2B0a.n84TFkA9();
            j11 = -9223372036854775807L;
            if (ctz0A.lxTJQA.eszJ2B0a.n84TFkA9()) {
                if (pairAsrpyB == null) {
                    if (ctz0A.lxTJQA.ivfTYNl != 1) {
                        ctz0A.jQ1un5PA(4);
                    }
                    ctz0A.ajI4U(false, true, false, true);
                } else {
                    if (aAnYcstETQUrp.equals(ctz0A.lxTJQA.aXYSYCVY)) {
                        c7hy1oMTWLV = ctz0A.qLTwSRg.mTWLV();
                        if (c7hy1oMTWLV == null) {
                            jRtsRj = jLongValue;
                        } else {
                            jRtsRj = jLongValue;
                        }
                        aAnYcst2 = aAnYcstETQUrp;
                        if (t3jmd7k.YcaGN.rD35B(jRtsRj) != t3jmd7k.YcaGN.rD35B(ctz0A.lxTJQA.rtsRj)) {
                        }
                    } else {
                        aAnYcst2 = aAnYcstETQUrp;
                        jRtsRj = jLongValue;
                    }
                    if (ctz0A.lxTJQA.ivfTYNl == 4) {
                        z12 = true;
                    } else {
                        z12 = false;
                    }
                    jSgCXktTD = ctz0A.sgCXktTD(aAnYcst2, jRtsRj, z12);
                    z10 |= jLongValue != jSgCXktTD;
                    QeEV5ji qeEV5ji3 = ctz0A.lxTJQA;
                    FgkUs1 fgkUs2 = qeEV5ji3.eszJ2B0a;
                    aAnYcst4 = aAnYcst2;
                    j15 = j11;
                    ctz0A.k3b39g5(fgkUs2, aAnYcst4, fgkUs2, qeEV5ji3.aXYSYCVY, j15);
                    aAnYcst3 = aAnYcst4;
                    j11 = j15;
                    j14 = jSgCXktTD;
                    z11 = z10;
                    i11 = 2;
                    j13 = j14;
                    ctz0A = this;
                }
                ctz0A.lxTJQA = ctz0A.d3penA(aAnYcst3, j14, j11, j13, z11, i11);
                return;
            }
            ctz0A.jjhZYMmG = gU39Hcg;
            aAnYcst3 = aAnYcstETQUrp;
            j14 = jLongValue;
            z11 = z10;
            i11 = 2;
            j13 = j14;
            ctz0A = this;
            ctz0A.lxTJQA = ctz0A.d3penA(aAnYcst3, j14, j11, j13, z11, i11);
            return;
        } catch (Throwable th7) {
            th = th7;
            z10 = z10;
            aAnYcst = aAnYcstETQUrp;
        }
        j10 = 0;
    }

    @Override // com.google.android.exoplayer2.B7jyquGm.LNd998w
    public void aXYSYCVY() {
        this.pz7TsV.rjljd6i(22);
    }

    /* JADX WARN: Code duplicated, block: B:35:0x00a3 A[PHI: r4 r5 r7
  0x00a3: PHI (r4v3 muq3905x.IMpOqqn$AAnYcst) = (r4v2 muq3905x.IMpOqqn$AAnYcst), (r4v8 muq3905x.IMpOqqn$AAnYcst) binds: [B:30:0x0078, B:32:0x009d] A[DONT_GENERATE, DONT_INLINE]
  0x00a3: PHI (r5v2 long) = (r5v1 long), (r5v5 long) binds: [B:30:0x0078, B:32:0x009d] A[DONT_GENERATE, DONT_INLINE]
  0x00a3: PHI (r7v3 long) = (r7v2 long), (r7v5 long) binds: [B:30:0x0078, B:32:0x009d] A[DONT_GENERATE, DONT_INLINE]] */
    public final void ajI4U(boolean z10, boolean z11, boolean z12, boolean z13) {
        boolean z14;
        this.pz7TsV.qLLw0g(2);
        this.iKLSkMU1 = null;
        this.hPPIn = false;
        this.cOkM2.oZ7qYn();
        this.xDFeab8G = 1000000000000L;
        for (LV4CzgpJ lV4CzgpJ : this.njNibPNp) {
            try {
                uTIfLNK0(lV4CzgpJ);
            } catch (IMpOqqn | RuntimeException e10) {
                t3jmd7k.O5Z56VT6.zDWsfFRp("ExoPlayerImplInternal", "Disable failed.", e10);
            }
        }
        if (z10) {
            for (LV4CzgpJ lV4CzgpJ2 : this.njNibPNp) {
                if (this.vo5p9AUA.remove(lV4CzgpJ2)) {
                    try {
                        lV4CzgpJ2.reset();
                    } catch (RuntimeException e11) {
                        t3jmd7k.O5Z56VT6.zDWsfFRp("ExoPlayerImplInternal", "Reset failed.", e11);
                    }
                }
            }
        }
        this.iAc5tE = 0;
        QeEV5ji qeEV5ji = this.lxTJQA;
        muq3905x.IMpOqqn.AAnYcst aAnYcst = qeEV5ji.aXYSYCVY;
        long jLongValue = qeEV5ji.rtsRj;
        long j10 = (this.lxTJQA.aXYSYCVY.aXYSYCVY() || sVizei(this.lxTJQA, this.ca3iT)) ? this.lxTJQA.eLbhX59K : this.lxTJQA.rtsRj;
        if (z11) {
            this.jjhZYMmG = null;
            Pair pairEImdmIyv = eImdmIyv(this.lxTJQA.eszJ2B0a);
            aAnYcst = (muq3905x.IMpOqqn.AAnYcst) pairEImdmIyv.first;
            jLongValue = ((Long) pairEImdmIyv.second).longValue();
            j10 = -9223372036854775807L;
            if (aAnYcst.equals(this.lxTJQA.aXYSYCVY)) {
                z14 = false;
            } else {
                z14 = true;
            }
        } else {
            z14 = false;
        }
        long j11 = jLongValue;
        muq3905x.IMpOqqn.AAnYcst aAnYcst2 = aAnYcst;
        this.qLTwSRg.osx7Pl0E();
        this.tEbMphw = false;
        QeEV5ji qeEV5ji2 = this.lxTJQA;
        FgkUs1 fgkUs1 = qeEV5ji2.eszJ2B0a;
        int i10 = qeEV5ji2.ivfTYNl;
        IMpOqqn iMpOqqn = z13 ? null : qeEV5ji2.osx7Pl0E;
        muq3905x.Db8eU7XV db8eU7XV = z14 ? muq3905x.Db8eU7XV.zYD7SXW6 : qeEV5ji2.oZ7qYn;
        nr8mxeqi.PGzD6265 pGzD6265 = z14 ? this.xINpNt2d : qeEV5ji2.rjljd6i;
        List listOf = z14 ? com.google.common.collect.UhFXwfhx.of() : qeEV5ji2.zPJpxWz;
        QeEV5ji qeEV5ji3 = this.lxTJQA;
        this.lxTJQA = new QeEV5ji(fgkUs1, aAnYcst2, j10, j11, i10, iMpOqqn, false, db8eU7XV, pGzD6265, listOf, aAnYcst2, qeEV5ji3.q1ORKN, qeEV5ji3.uTIfLNK0, qeEV5ji3.uYRSwDm, j11, 0L, j11, this.mmRtg, false);
        if (z12) {
            this.kEFka3.sMxPLer();
        }
    }

    public final void akPTh9t(RFQ3AA8 rfq3aa8) {
        this.c7YX1WU9.aXYSYCVY(1);
        throw null;
    }

    public final void bJd1xA(boolean z10) throws IMpOqqn {
        this.jac3rpKK = z10;
        yRhi0ouT();
        if (!this.egwiL || this.qLTwSRg.rJCQt16() == this.qLTwSRg.mTWLV()) {
            return;
        }
        u4hrVG5i(true);
        gA0EO(false);
    }

    public final void bYzRfh(boolean z10, boolean z11) {
        ajI4U(z10 || !this.rNBr2J6, false, true, false);
        this.c7YX1WU9.aXYSYCVY(z11 ? 1 : 0);
        this.fdmP9GD.oZ7qYn();
        jQ1un5PA(1);
    }

    public void baBvqf() {
        this.pz7TsV.eszJ2B0a(0).eszJ2B0a();
    }

    /* JADX WARN: Code duplicated, block: B:16:0x0045  */
    public final void bzHsCEa() {
        boolean z10;
        boolean z11 = false;
        while (k85yoboL()) {
            if (z11) {
                rrOpSI();
            }
            C7hy1o c7hy1o = (C7hy1o) t3jmd7k.MY3jR.ivfTYNl(this.qLTwSRg.aXYSYCVY());
            if (this.lxTJQA.aXYSYCVY.eszJ2B0a.equals(c7hy1o.osx7Pl0E.eszJ2B0a.eszJ2B0a)) {
                muq3905x.IMpOqqn.AAnYcst aAnYcst = this.lxTJQA.aXYSYCVY;
                if (aAnYcst.aXYSYCVY == -1) {
                    muq3905x.IMpOqqn.AAnYcst aAnYcst2 = c7hy1o.osx7Pl0E.eszJ2B0a;
                    if (aAnYcst2.aXYSYCVY != -1 || aAnYcst.ivfTYNl == aAnYcst2.ivfTYNl) {
                        z10 = false;
                    } else {
                        z10 = true;
                    }
                } else {
                    z10 = false;
                }
            } else {
                z10 = false;
            }
            MNBnd mNBnd = c7hy1o.osx7Pl0E;
            muq3905x.IMpOqqn.AAnYcst aAnYcst3 = mNBnd.eszJ2B0a;
            long j10 = mNBnd.aXYSYCVY;
            this.lxTJQA = d3penA(aAnYcst3, j10, mNBnd.eLbhX59K, j10, !z10, 0);
            yRhi0ouT();
            kuaYnerb();
            z11 = true;
        }
    }

    public final long c1pvtY() {
        C7hy1o c7hy1oRJCQt16 = this.qLTwSRg.rJCQt16();
        if (c7hy1oRJCQt16 == null) {
            return 0L;
        }
        long jQ1ORKN = c7hy1oRJCQt16.q1ORKN();
        if (!c7hy1oRJCQt16.zDWsfFRp) {
            return jQ1ORKN;
        }
        int i10 = 0;
        while (true) {
            LV4CzgpJ[] lV4CzgpJArr = this.njNibPNp;
            if (i10 >= lV4CzgpJArr.length) {
                return jQ1ORKN;
            }
            if (aNB31q(lV4CzgpJArr[i10]) && this.njNibPNp[i10].dUI84() == c7hy1oRJCQt16.eLbhX59K[i10]) {
                long jJAM6dcNA = this.njNibPNp[i10].jAM6dcNA();
                if (jJAM6dcNA == Long.MIN_VALUE) {
                    return Long.MIN_VALUE;
                }
                jQ1ORKN = Math.max(jJAM6dcNA, jQ1ORKN);
            }
            i10++;
        }
    }

    public void cNOKsX(FgkUs1 fgkUs1, int i10, long j10) {
        this.pz7TsV.zDWsfFRp(3, new GU39Hcg(fgkUs1, i10, j10)).eszJ2B0a();
    }

    public final void cSo0B(boolean z10) {
        if (z10 == this.mmRtg) {
            return;
        }
        this.mmRtg = z10;
        QeEV5ji qeEV5ji = this.lxTJQA;
        int i10 = qeEV5ji.ivfTYNl;
        if (z10 || i10 == 4 || i10 == 1) {
            this.lxTJQA = qeEV5ji.zDWsfFRp(z10);
        } else {
            this.pz7TsV.rjljd6i(2);
        }
    }

    public final void ceTXybVl(Xad7syi xad7syi, boolean z10) {
        egsKh(xad7syi, xad7syi.njNibPNp, true, z10);
    }

    public void cn2fu(int i10, int i11, muq3905x.ECK8f eCK8f) {
        this.pz7TsV.dUI84(20, i10, i11, eCK8f).eszJ2B0a();
    }

    public final QeEV5ji d3penA(muq3905x.IMpOqqn.AAnYcst aAnYcst, long j10, long j11, long j12, boolean z10, int i10) {
        List list;
        muq3905x.Db8eU7XV db8eU7XV;
        nr8mxeqi.PGzD6265 pGzD6265;
        this.qfNLGfG = (!this.qfNLGfG && j10 == this.lxTJQA.rtsRj && aAnYcst.equals(this.lxTJQA.aXYSYCVY)) ? false : true;
        yRhi0ouT();
        QeEV5ji qeEV5ji = this.lxTJQA;
        muq3905x.Db8eU7XV db8eU7XV2 = qeEV5ji.oZ7qYn;
        nr8mxeqi.PGzD6265 pGzD6266 = qeEV5ji.rjljd6i;
        List listOf = qeEV5ji.zPJpxWz;
        if (this.kEFka3.rtsRj()) {
            C7hy1o c7hy1oMTWLV = this.qLTwSRg.mTWLV();
            muq3905x.Db8eU7XV db8eU7XVUYRSwDm = c7hy1oMTWLV == null ? muq3905x.Db8eU7XV.zYD7SXW6 : c7hy1oMTWLV.uYRSwDm();
            nr8mxeqi.PGzD6265 pGzD6265Yxejkub = c7hy1oMTWLV == null ? this.xINpNt2d : c7hy1oMTWLV.yxejkub();
            com.google.common.collect.UhFXwfhx uhFXwfhxOyaOvpOs = oyaOvpOs(pGzD6265Yxejkub.eLbhX59K);
            if (c7hy1oMTWLV != null) {
                MNBnd mNBnd = c7hy1oMTWLV.osx7Pl0E;
                if (mNBnd.eLbhX59K != j11) {
                    c7hy1oMTWLV.osx7Pl0E = mNBnd.eszJ2B0a(j11);
                }
            }
            db8eU7XV = db8eU7XVUYRSwDm;
            pGzD6265 = pGzD6265Yxejkub;
            list = uhFXwfhxOyaOvpOs;
        } else {
            if (!aAnYcst.equals(this.lxTJQA.aXYSYCVY)) {
                db8eU7XV2 = muq3905x.Db8eU7XV.zYD7SXW6;
                pGzD6266 = this.xINpNt2d;
                listOf = com.google.common.collect.UhFXwfhx.of();
            }
            list = listOf;
            db8eU7XV = db8eU7XV2;
            pGzD6265 = pGzD6266;
        }
        if (z10) {
            this.c7YX1WU9.ivfTYNl(i10);
        }
        return this.lxTJQA.eLbhX59K(aAnYcst, j10, j11, j12, eTQUrp(), db8eU7XV, pGzD6265, list);
    }

    @Override // muq3905x.LksRT6.MY3jR
    public void dUI84(muq3905x.LksRT6 lksRT6) {
        this.pz7TsV.zDWsfFRp(8, lksRT6).eszJ2B0a();
    }

    public final void dhljW() {
        for (C7hy1o c7hy1oMTWLV = this.qLTwSRg.mTWLV(); c7hy1oMTWLV != null; c7hy1oMTWLV = c7hy1oMTWLV.zPJpxWz()) {
            for (nr8mxeqi.Gyx10a gyx10a : c7hy1oMTWLV.yxejkub().eLbhX59K) {
                if (gyx10a != null) {
                    gyx10a.rjljd6i();
                }
            }
        }
    }

    public final void e0iijGfH() {
        C7hy1o c7hy1oZPJpxWz = this.qLTwSRg.zPJpxWz();
        boolean z10 = this.tEbMphw || (c7hy1oZPJpxWz != null && c7hy1oZPJpxWz.eszJ2B0a.ivfTYNl());
        QeEV5ji qeEV5ji = this.lxTJQA;
        if (z10 != qeEV5ji.dUI84) {
            this.lxTJQA = qeEV5ji.eszJ2B0a(z10);
        }
    }

    public final void e13FQ6() throws IMpOqqn {
        int i10;
        float f10 = this.cOkM2.osx7Pl0E().njNibPNp;
        C7hy1o c7hy1oRJCQt16 = this.qLTwSRg.rJCQt16();
        boolean z10 = true;
        for (C7hy1o c7hy1oMTWLV = this.qLTwSRg.mTWLV(); c7hy1oMTWLV != null && c7hy1oMTWLV.zDWsfFRp; c7hy1oMTWLV = c7hy1oMTWLV.zPJpxWz()) {
            nr8mxeqi.PGzD6265 pGzD6265BsO5Vo = c7hy1oMTWLV.bsO5Vo(f10, this.lxTJQA.eszJ2B0a);
            if (!pGzD6265BsO5Vo.eszJ2B0a(c7hy1oMTWLV.yxejkub())) {
                if (z10) {
                    C7hy1o c7hy1oMTWLV2 = this.qLTwSRg.mTWLV();
                    boolean zEImdmIyv = this.qLTwSRg.eImdmIyv(c7hy1oMTWLV2);
                    boolean[] zArr = new boolean[this.njNibPNp.length];
                    long jAXYSYCVY = c7hy1oMTWLV2.aXYSYCVY(pGzD6265BsO5Vo, this.lxTJQA.rtsRj, zEImdmIyv, zArr);
                    QeEV5ji qeEV5ji = this.lxTJQA;
                    boolean z11 = (qeEV5ji.ivfTYNl == 4 || jAXYSYCVY == qeEV5ji.rtsRj) ? false : true;
                    QeEV5ji qeEV5ji2 = this.lxTJQA;
                    i10 = 4;
                    this.lxTJQA = d3penA(qeEV5ji2.aXYSYCVY, jAXYSYCVY, qeEV5ji2.eLbhX59K, qeEV5ji2.zDWsfFRp, z11, 5);
                    if (z11) {
                        iQPti(jAXYSYCVY);
                    }
                    boolean[] zArr2 = new boolean[this.njNibPNp.length];
                    int i11 = 0;
                    while (true) {
                        LV4CzgpJ[] lV4CzgpJArr = this.njNibPNp;
                        if (i11 >= lV4CzgpJArr.length) {
                            break;
                        }
                        LV4CzgpJ lV4CzgpJ = lV4CzgpJArr[i11];
                        boolean zANB31q = aNB31q(lV4CzgpJ);
                        zArr2[i11] = zANB31q;
                        muq3905x.FsJiNjAN fsJiNjAN = c7hy1oMTWLV2.eLbhX59K[i11];
                        if (zANB31q) {
                            if (fsJiNjAN != lV4CzgpJ.dUI84()) {
                                uTIfLNK0(lV4CzgpJ);
                            } else if (zArr[i11]) {
                                lV4CzgpJ.rtsRj(this.xDFeab8G);
                            }
                        }
                        i11++;
                    }
                    rJCQt16(zArr2);
                } else {
                    i10 = 4;
                    this.qLTwSRg.eImdmIyv(c7hy1oMTWLV);
                    if (c7hy1oMTWLV.zDWsfFRp) {
                        c7hy1oMTWLV.eszJ2B0a(pGzD6265BsO5Vo, Math.max(c7hy1oMTWLV.osx7Pl0E.aXYSYCVY, c7hy1oMTWLV.eImdmIyv(this.xDFeab8G)), false);
                    }
                }
                gA0EO(true);
                if (this.lxTJQA.ivfTYNl != i10) {
                    m7KrVcu();
                    kuaYnerb();
                    this.pz7TsV.rjljd6i(2);
                    return;
                }
                return;
            }
            if (c7hy1oMTWLV == c7hy1oRJCQt16) {
                z10 = false;
            }
        }
    }

    public final Pair eImdmIyv(FgkUs1 fgkUs1) {
        if (fgkUs1.n84TFkA9()) {
            return Pair.create(QeEV5ji.q1ORKN(), 0L);
        }
        Pair pairUYRSwDm = fgkUs1.uYRSwDm(this.zigsCJW, this.ca3iT, fgkUs1.ivfTYNl(this.tsE7SX), -9223372036854775807L);
        muq3905x.IMpOqqn.AAnYcst aAnYcstETQUrp = this.qLTwSRg.eTQUrp(fgkUs1, pairUYRSwDm.first, 0L);
        long jLongValue = ((Long) pairUYRSwDm.second).longValue();
        if (aAnYcstETQUrp.aXYSYCVY()) {
            fgkUs1.q1ORKN(aAnYcstETQUrp.eszJ2B0a, this.ca3iT);
            jLongValue = aAnYcstETQUrp.eLbhX59K == this.ca3iT.uYRSwDm(aAnYcstETQUrp.aXYSYCVY) ? this.ca3iT.zPJpxWz() : 0L;
        }
        return Pair.create(aAnYcstETQUrp, Long.valueOf(jLongValue));
    }

    @Override // com.google.android.exoplayer2.ANdw3bYe.MY3jR
    public synchronized void eLbhX59K(ANdw3bYe aNdw3bYe) {
        if (!this.unpHX && this.dNE3s.isAlive()) {
            this.pz7TsV.zDWsfFRp(14, aNdw3bYe).eszJ2B0a();
            return;
        }
        t3jmd7k.O5Z56VT6.rjljd6i("ExoPlayerImplInternal", "Ignoring messages sent after release.");
        aNdw3bYe.qLLw0g(false);
    }

    public final long eTQUrp() {
        return nyeBEo(this.lxTJQA.rJCQt16);
    }

    public final void egsKh(Xad7syi xad7syi, float f10, boolean z10, boolean z11) {
        if (z10) {
            if (z11) {
                this.c7YX1WU9.aXYSYCVY(1);
            }
            this.lxTJQA = this.lxTJQA.dUI84(xad7syi);
        }
        r1Qlf(xad7syi.njNibPNp);
        for (LV4CzgpJ lV4CzgpJ : this.njNibPNp) {
            if (lV4CzgpJ != null) {
                lV4CzgpJ.wtGiK9b(f10, xad7syi.njNibPNp);
            }
        }
    }

    public final void elpzZmY(boolean z10) throws IMpOqqn {
        this.tsE7SX = z10;
        if (!this.qLTwSRg.z3luKc(this.lxTJQA.eszJ2B0a, z10)) {
            u4hrVG5i(true);
        }
        gA0EO(false);
    }

    @Override // nr8mxeqi.IMpOqqn.MY3jR
    public void eszJ2B0a() {
        this.pz7TsV.rjljd6i(10);
    }

    public final boolean f4bPf(LV4CzgpJ lV4CzgpJ, C7hy1o c7hy1o) {
        C7hy1o c7hy1oZPJpxWz = c7hy1o.zPJpxWz();
        if (c7hy1o.osx7Pl0E.osx7Pl0E && c7hy1oZPJpxWz.zDWsfFRp) {
            return (lV4CzgpJ instanceof ce98vs.U080F) || (lV4CzgpJ instanceof com.google.android.exoplayer2.metadata.MY3jR) || lV4CzgpJ.jAM6dcNA() >= c7hy1oZPJpxWz.uTIfLNK0();
        }
        return false;
    }

    public final void fDw2PHn() {
        this.cOkM2.oZ7qYn();
        for (LV4CzgpJ lV4CzgpJ : this.njNibPNp) {
            if (aNB31q(lV4CzgpJ)) {
                jAM6dcNA(lV4CzgpJ);
            }
        }
    }

    public final boolean fIz14cTt() {
        C7hy1o c7hy1oMTWLV = this.qLTwSRg.mTWLV();
        long j10 = c7hy1oMTWLV.osx7Pl0E.ivfTYNl;
        if (c7hy1oMTWLV.zDWsfFRp) {
            return j10 == -9223372036854775807L || this.lxTJQA.rtsRj < j10 || !ixFdeR();
        }
        return false;
    }

    public final void fJF5ikJ(muq3905x.Db8eU7XV db8eU7XV, nr8mxeqi.PGzD6265 pGzD6265) {
        this.fdmP9GD.rjljd6i(this.njNibPNp, db8eU7XV, pGzD6265.eLbhX59K);
    }

    public final void fk0tr(FgkUs1 fgkUs1, boolean z10) throws Throwable {
        int i10;
        FgkUs1 fgkUs2;
        FgkUs1 fgkUs3;
        W7Cnq5 w7Cnq5Ax4dV = ax4dV(fgkUs1, this.lxTJQA, this.jjhZYMmG, this.qLTwSRg, this.vzUOf, this.tsE7SX, this.zigsCJW, this.ca3iT);
        muq3905x.IMpOqqn.AAnYcst aAnYcst = w7Cnq5Ax4dV.eszJ2B0a;
        long j10 = w7Cnq5Ax4dV.eLbhX59K;
        boolean z11 = w7Cnq5Ax4dV.zDWsfFRp;
        long jSgCXktTD = w7Cnq5Ax4dV.aXYSYCVY;
        int i11 = 1;
        boolean z12 = (this.lxTJQA.aXYSYCVY.equals(aAnYcst) && jSgCXktTD == this.lxTJQA.rtsRj) ? false : true;
        FgkUs1 fgkUs4 = null;
        try {
            if (w7Cnq5Ax4dV.ivfTYNl) {
                if (this.lxTJQA.ivfTYNl != 1) {
                    jQ1un5PA(4);
                }
                ajI4U(false, false, false, true);
            }
            try {
                if (z12) {
                    fgkUs3 = fgkUs1;
                    i11 = -1;
                    i10 = 4;
                    if (!fgkUs3.n84TFkA9()) {
                        for (C7hy1o c7hy1oMTWLV = this.qLTwSRg.mTWLV(); c7hy1oMTWLV != null; c7hy1oMTWLV = c7hy1oMTWLV.zPJpxWz()) {
                            if (c7hy1oMTWLV.osx7Pl0E.eszJ2B0a.equals(aAnYcst)) {
                                c7hy1oMTWLV.osx7Pl0E = this.qLTwSRg.jAM6dcNA(fgkUs3, c7hy1oMTWLV.osx7Pl0E);
                                c7hy1oMTWLV.eTQUrp();
                            }
                        }
                        jSgCXktTD = sgCXktTD(aAnYcst, jSgCXktTD, z11);
                    }
                } else {
                    try {
                        try {
                            i10 = 4;
                            try {
                                i11 = -1;
                                try {
                                    fgkUs3 = fgkUs1;
                                    if (!this.qLTwSRg.gA0EO(fgkUs1, this.xDFeab8G, c1pvtY())) {
                                        u4hrVG5i(false);
                                    }
                                } catch (Throwable th2) {
                                    th = th2;
                                    fgkUs4 = fgkUs1;
                                    fgkUs2 = fgkUs4;
                                    QeEV5ji qeEV5ji = this.lxTJQA;
                                    FgkUs1 fgkUs5 = qeEV5ji.eszJ2B0a;
                                    muq3905x.IMpOqqn.AAnYcst aAnYcst2 = qeEV5ji.aXYSYCVY;
                                    FgkUs1 fgkUs6 = fgkUs2;
                                    k3b39g5(fgkUs6, aAnYcst, fgkUs5, aAnYcst2, w7Cnq5Ax4dV.osx7Pl0E ? jSgCXktTD : -9223372036854775807L);
                                    if (z12 || j10 != this.lxTJQA.eLbhX59K) {
                                        QeEV5ji qeEV5ji2 = this.lxTJQA;
                                        Object obj = qeEV5ji2.aXYSYCVY.eszJ2B0a;
                                        FgkUs1 fgkUs7 = qeEV5ji2.eszJ2B0a;
                                        this.lxTJQA = d3penA(aAnYcst, jSgCXktTD, j10, this.lxTJQA.zDWsfFRp, z12 && z10 && !fgkUs7.n84TFkA9() && !fgkUs7.q1ORKN(obj, this.ca3iT).fdmP9GD, fgkUs6.osx7Pl0E(obj) == i11 ? i10 : 3);
                                    }
                                    yRhi0ouT();
                                    zgyCN88q(fgkUs6, this.lxTJQA.eszJ2B0a);
                                    this.lxTJQA = this.lxTJQA.zPJpxWz(fgkUs6);
                                    if (!fgkUs6.n84TFkA9()) {
                                        this.jjhZYMmG = null;
                                    }
                                    gA0EO(false);
                                    throw th;
                                }
                            } catch (Throwable th3) {
                                th = th3;
                                fgkUs4 = fgkUs1;
                                i11 = -1;
                            }
                        } catch (Throwable th4) {
                            th = th4;
                            fgkUs4 = fgkUs1;
                            i11 = -1;
                            i10 = 4;
                        }
                    } catch (Throwable th5) {
                        th = th5;
                        fgkUs4 = fgkUs1;
                        i11 = -1;
                        i10 = 4;
                    }
                }
                QeEV5ji qeEV5ji3 = this.lxTJQA;
                k3b39g5(fgkUs3, aAnYcst, qeEV5ji3.eszJ2B0a, qeEV5ji3.aXYSYCVY, w7Cnq5Ax4dV.osx7Pl0E ? jSgCXktTD : -9223372036854775807L);
                if (z12 || j10 != this.lxTJQA.eLbhX59K) {
                    QeEV5ji qeEV5ji4 = this.lxTJQA;
                    Object obj2 = qeEV5ji4.aXYSYCVY.eszJ2B0a;
                    FgkUs1 fgkUs8 = qeEV5ji4.eszJ2B0a;
                    this.lxTJQA = d3penA(aAnYcst, jSgCXktTD, j10, this.lxTJQA.zDWsfFRp, z12 && z10 && !fgkUs8.n84TFkA9() && !fgkUs8.q1ORKN(obj2, this.ca3iT).fdmP9GD, fgkUs3.osx7Pl0E(obj2) == i11 ? i10 : 3);
                }
                yRhi0ouT();
                zgyCN88q(fgkUs3, this.lxTJQA.eszJ2B0a);
                this.lxTJQA = this.lxTJQA.zPJpxWz(fgkUs3);
                if (!fgkUs3.n84TFkA9()) {
                    this.jjhZYMmG = null;
                }
                gA0EO(false);
            } catch (Throwable th6) {
                th = th6;
            }
        } catch (Throwable th7) {
            th = th7;
            i11 = -1;
            i10 = 4;
            fgkUs2 = fgkUs1;
        }
    }

    public void g6RGH0() {
        this.pz7TsV.eszJ2B0a(6).eszJ2B0a();
    }

    public final void gA0EO(boolean z10) {
        C7hy1o c7hy1oZPJpxWz = this.qLTwSRg.zPJpxWz();
        muq3905x.IMpOqqn.AAnYcst aAnYcst = c7hy1oZPJpxWz == null ? this.lxTJQA.aXYSYCVY : c7hy1oZPJpxWz.osx7Pl0E.eszJ2B0a;
        boolean zEquals = this.lxTJQA.qLLw0g.equals(aAnYcst);
        if (!zEquals) {
            this.lxTJQA = this.lxTJQA.aXYSYCVY(aAnYcst);
        }
        QeEV5ji qeEV5ji = this.lxTJQA;
        qeEV5ji.rJCQt16 = c7hy1oZPJpxWz == null ? qeEV5ji.rtsRj : c7hy1oZPJpxWz.rjljd6i();
        this.lxTJQA.jAM6dcNA = eTQUrp();
        if ((!zEquals || z10) && c7hy1oZPJpxWz != null && c7hy1oZPJpxWz.zDWsfFRp) {
            fJF5ikJ(c7hy1oZPJpxWz.uYRSwDm(), c7hy1oZPJpxWz.yxejkub());
        }
    }

    public final void gGesuy64(long j10) {
        for (LV4CzgpJ lV4CzgpJ : this.njNibPNp) {
            if (lV4CzgpJ.dUI84() != null) {
                jwHWK(lV4CzgpJ, j10);
            }
        }
    }

    public final void gOqrBax() {
        MNBnd mNBndYxejkub;
        this.qLTwSRg.c1pvtY(this.xDFeab8G);
        if (this.qLTwSRg.wtGiK9b() && (mNBndYxejkub = this.qLTwSRg.yxejkub(this.xDFeab8G, this.lxTJQA)) != null) {
            C7hy1o c7hy1oDUI84 = this.qLTwSRg.dUI84(this.gmzPK, this.zYD7SXW6, this.fdmP9GD.eszJ2B0a(), this.kEFka3, mNBndYxejkub, this.xINpNt2d);
            c7hy1oDUI84.eszJ2B0a.oZ7qYn(this, mNBndYxejkub.aXYSYCVY);
            if (this.qLTwSRg.mTWLV() == c7hy1oDUI84) {
                iQPti(mNBndYxejkub.aXYSYCVY);
            }
            gA0EO(false);
        }
        if (!this.tEbMphw) {
            m7KrVcu();
        } else {
            this.tEbMphw = ydGaB1bU();
            e0iijGfH();
        }
    }

    public final void gbFHS2() {
        ajI4U(true, false, true, false);
        this.fdmP9GD.zDWsfFRp();
        jQ1un5PA(1);
        this.dNE3s.quit();
        synchronized (this) {
            this.unpHX = true;
            notifyAll();
        }
    }

    public final void h50zL1N(Xad7syi xad7syi) {
        this.cOkM2.ivfTYNl(xad7syi);
        ceTXybVl(this.cOkM2.osx7Pl0E(), true);
    }

    public void hFmLjv(boolean z10) {
        this.pz7TsV.osx7Pl0E(12, z10 ? 1 : 0, 0).eszJ2B0a();
    }

    public final boolean hOK23P5(long j10, long j11) {
        if (this.mmRtg && this.gWHlGdCk) {
            return false;
        }
        pIeOLUO0(j10, j11);
        return true;
    }

    @Override // android.os.Handler.Callback
    public boolean handleMessage(Message message) throws Throwable {
        C7hy1o c7hy1oRJCQt16;
        int i10;
        int i11 = 1000;
        try {
            switch (message.what) {
                case 0:
                    zlPyDfl();
                    break;
                case 1:
                    rD35B(message.arg1 != 0, message.arg2, true, 1);
                    break;
                case 2:
                    uYRSwDm();
                    break;
                case 3:
                    aB0u11((GU39Hcg) message.obj);
                    break;
                case 4:
                    h50zL1N((Xad7syi) message.obj);
                    break;
                case 5:
                    sxIF4R1((S9Hj6Bxi) message.obj);
                    break;
                case 6:
                    bYzRfh(false, true);
                    break;
                case 7:
                    gbFHS2();
                    return true;
                case 8:
                    z3luKc((muq3905x.LksRT6) message.obj);
                    break;
                case 9:
                    wtGiK9b((muq3905x.LksRT6) message.obj);
                    break;
                case 10:
                    e13FQ6();
                    break;
                case 11:
                    tV9jQB5(message.arg1);
                    break;
                case 12:
                    elpzZmY(message.arg1 != 0);
                    break;
                case 13:
                    r5PETn(message.arg1 != 0, (AtomicBoolean) message.obj);
                    break;
                case 14:
                    nZaGFW((ANdw3bYe) message.obj);
                    break;
                case 15:
                    oG3PNj((ANdw3bYe) message.obj);
                    break;
                case 16:
                    ceTXybVl((Xad7syi) message.obj, false);
                    break;
                case 17:
                    pfHToxF((AAnYcst) message.obj);
                    break;
                case 18:
                    zPJpxWz((AAnYcst) message.obj, message.arg1);
                    break;
                case 19:
                    android.support.v4.media.MY3jR.eszJ2B0a(message.obj);
                    akPTh9t(null);
                    break;
                case 20:
                    supclA(message.arg1, message.arg2, (muq3905x.ECK8f) message.obj);
                    break;
                case 21:
                    rxiMtKDl((muq3905x.ECK8f) message.obj);
                    break;
                case 22:
                    wZvYQ();
                    break;
                case 23:
                    bJd1xA(message.arg1 != 0);
                    break;
                case 24:
                    cSo0B(message.arg1 == 1);
                    break;
                case 25:
                    qLLw0g();
                    break;
                default:
                    return false;
            }
        } catch (ay2txtgj.U080F e10) {
            jdF33N(e10, e10.reason);
        } catch (IGWlX e11) {
            int i12 = e11.dataType;
            if (i12 == 1) {
                i10 = e11.contentIsMalformed ? OTtpwH.ERROR_CODE_PARSING_CONTAINER_MALFORMED : OTtpwH.ERROR_CODE_PARSING_CONTAINER_UNSUPPORTED;
            } else {
                if (i12 == 4) {
                    i10 = e11.contentIsMalformed ? OTtpwH.ERROR_CODE_PARSING_MANIFEST_MALFORMED : OTtpwH.ERROR_CODE_PARSING_MANIFEST_UNSUPPORTED;
                }
                jdF33N(e11, i11);
            }
            i11 = i10;
            jdF33N(e11, i11);
        } catch (IMpOqqn e12) {
            e = e12;
            if (e.type == 1 && (c7hy1oRJCQt16 = this.qLTwSRg.rJCQt16()) != null) {
                e = e.copyWithMediaPeriodId(c7hy1oRJCQt16.osx7Pl0E.eszJ2B0a);
            }
            if (e.isRecoverable && this.iKLSkMU1 == null) {
                t3jmd7k.O5Z56VT6.zPJpxWz("ExoPlayerImplInternal", "Recoverable renderer error", e);
                this.iKLSkMU1 = e;
                t3jmd7k.U080F u080f = this.pz7TsV;
                u080f.aXYSYCVY(u080f.zDWsfFRp(25, e));
            } else {
                IMpOqqn iMpOqqn = this.iKLSkMU1;
                if (iMpOqqn != null) {
                    iMpOqqn.addSuppressed(e);
                    e = this.iKLSkMU1;
                }
                t3jmd7k.O5Z56VT6.zDWsfFRp("ExoPlayerImplInternal", "Playback error", e);
                bYzRfh(true, false);
                this.lxTJQA = this.lxTJQA.osx7Pl0E(e);
            }
        } catch (com.google.android.exoplayer2.drm.LNd998w.MY3jR e13) {
            jdF33N(e13, e13.errorCode);
        } catch (RuntimeException e14) {
            IMpOqqn iMpOqqnCreateForUnexpected = IMpOqqn.createForUnexpected(e14, ((e14 instanceof IllegalStateException) || (e14 instanceof IllegalArgumentException)) ? 1004 : 1000);
            t3jmd7k.O5Z56VT6.zDWsfFRp("ExoPlayerImplInternal", "Playback error", iMpOqqnCreateForUnexpected);
            bYzRfh(true, false);
            this.lxTJQA = this.lxTJQA.osx7Pl0E(iMpOqqnCreateForUnexpected);
        } catch (muq3905x.AAnYcst e15) {
            jdF33N(e15, 1002);
        } catch (IOException e16) {
            jdF33N(e16, 2000);
        }
        rrOpSI();
        return true;
    }

    public final void htsFy(boolean z10) {
        for (C7hy1o c7hy1oMTWLV = this.qLTwSRg.mTWLV(); c7hy1oMTWLV != null; c7hy1oMTWLV = c7hy1oMTWLV.zPJpxWz()) {
            for (nr8mxeqi.Gyx10a gyx10a : c7hy1oMTWLV.yxejkub().eLbhX59K) {
                if (gyx10a != null) {
                    gyx10a.q1ORKN(z10);
                }
            }
        }
    }

    public final synchronized void iQJlO(com.google.common.base.RkdvoZ rkdvoZ, long j10) {
        long jEszJ2B0a = this.ytgMq.eszJ2B0a() + j10;
        boolean z10 = false;
        while (!((Boolean) rkdvoZ.get()).booleanValue() && j10 > 0) {
            try {
                this.ytgMq.eLbhX59K();
                wait(j10);
            } catch (InterruptedException unused) {
                z10 = true;
            }
            j10 = jEszJ2B0a - this.ytgMq.eszJ2B0a();
        }
        if (z10) {
            Thread.currentThread().interrupt();
        }
    }

    public final void iQPti(long j10) {
        C7hy1o c7hy1oMTWLV = this.qLTwSRg.mTWLV();
        long jMK94T = c7hy1oMTWLV == null ? j10 + 1000000000000L : c7hy1oMTWLV.mK94T(j10);
        this.xDFeab8G = jMK94T;
        this.cOkM2.eLbhX59K(jMK94T);
        for (LV4CzgpJ lV4CzgpJ : this.njNibPNp) {
            if (aNB31q(lV4CzgpJ)) {
                lV4CzgpJ.rtsRj(this.xDFeab8G);
            }
        }
        oqgjooY();
    }

    public final boolean ixFdeR() {
        QeEV5ji qeEV5ji = this.lxTJQA;
        return qeEV5ji.q1ORKN && qeEV5ji.uTIfLNK0 == 0;
    }

    public final void jAM6dcNA(LV4CzgpJ lV4CzgpJ) {
        if (lV4CzgpJ.getState() == 2) {
            lV4CzgpJ.stop();
        }
    }

    public final void jNLC3lHE() {
        C7hy1o c7hy1oRJCQt16 = this.qLTwSRg.rJCQt16();
        if (c7hy1oRJCQt16 != null) {
            int i10 = 0;
            if (c7hy1oRJCQt16.zPJpxWz() == null || this.egwiL) {
                if (!c7hy1oRJCQt16.osx7Pl0E.rjljd6i && !this.egwiL) {
                    return;
                }
                while (true) {
                    LV4CzgpJ[] lV4CzgpJArr = this.njNibPNp;
                    if (i10 >= lV4CzgpJArr.length) {
                        return;
                    }
                    LV4CzgpJ lV4CzgpJ = lV4CzgpJArr[i10];
                    muq3905x.FsJiNjAN fsJiNjAN = c7hy1oRJCQt16.eLbhX59K[i10];
                    if (fsJiNjAN != null && lV4CzgpJ.dUI84() == fsJiNjAN && lV4CzgpJ.zPJpxWz()) {
                        long j10 = c7hy1oRJCQt16.osx7Pl0E.ivfTYNl;
                        jwHWK(lV4CzgpJ, (j10 == -9223372036854775807L || j10 == Long.MIN_VALUE) ? -9223372036854775807L : c7hy1oRJCQt16.q1ORKN() + c7hy1oRJCQt16.osx7Pl0E.ivfTYNl);
                    }
                    i10++;
                }
            } else if (myMyVU() && (c7hy1oRJCQt16.zPJpxWz().zDWsfFRp || this.xDFeab8G >= c7hy1oRJCQt16.zPJpxWz().uTIfLNK0())) {
                nr8mxeqi.PGzD6265 pGzD6265Yxejkub = c7hy1oRJCQt16.yxejkub();
                C7hy1o c7hy1oELbhX59K = this.qLTwSRg.eLbhX59K();
                nr8mxeqi.PGzD6265 pGzD6265Yxejkub2 = c7hy1oELbhX59K.yxejkub();
                FgkUs1 fgkUs1 = this.lxTJQA.eszJ2B0a;
                k3b39g5(fgkUs1, c7hy1oELbhX59K.osx7Pl0E.eszJ2B0a, fgkUs1, c7hy1oRJCQt16.osx7Pl0E.eszJ2B0a, -9223372036854775807L);
                if (c7hy1oELbhX59K.zDWsfFRp && c7hy1oELbhX59K.eszJ2B0a.qLLw0g() != -9223372036854775807L) {
                    gGesuy64(c7hy1oELbhX59K.uTIfLNK0());
                    return;
                }
                for (int i11 = 0; i11 < this.njNibPNp.length; i11++) {
                    boolean zELbhX59K = pGzD6265Yxejkub.eLbhX59K(i11);
                    boolean zELbhX59K2 = pGzD6265Yxejkub2.eLbhX59K(i11);
                    if (zELbhX59K && !this.njNibPNp[i11].uTIfLNK0()) {
                        boolean z10 = this.gmzPK[i11].rjljd6i() == -2;
                        PxxW8Q1 pxxW8Q1 = pGzD6265Yxejkub.aXYSYCVY[i11];
                        PxxW8Q1 pxxW8Q2 = pGzD6265Yxejkub2.aXYSYCVY[i11];
                        if (!zELbhX59K2 || !pxxW8Q2.equals(pxxW8Q1) || z10) {
                            jwHWK(this.njNibPNp[i11], c7hy1oELbhX59K.uTIfLNK0());
                        }
                    }
                }
            }
        }
    }

    public final void jQ1un5PA(int i10) {
        QeEV5ji qeEV5ji = this.lxTJQA;
        if (qeEV5ji.ivfTYNl != i10) {
            if (i10 != 2) {
                this.dUMDR3 = -9223372036854775807L;
            }
            this.lxTJQA = qeEV5ji.oZ7qYn(i10);
        }
    }

    public final void jdF33N(IOException iOException, int i10) {
        IMpOqqn iMpOqqnCreateForSource = IMpOqqn.createForSource(iOException, i10);
        C7hy1o c7hy1oMTWLV = this.qLTwSRg.mTWLV();
        if (c7hy1oMTWLV != null) {
            iMpOqqnCreateForSource = iMpOqqnCreateForSource.copyWithMediaPeriodId(c7hy1oMTWLV.osx7Pl0E.eszJ2B0a);
        }
        t3jmd7k.O5Z56VT6.zDWsfFRp("ExoPlayerImplInternal", "Playback error", iMpOqqnCreateForSource);
        bYzRfh(false, false);
        this.lxTJQA = this.lxTJQA.osx7Pl0E(iMpOqqnCreateForSource);
    }

    public final void jwHWK(LV4CzgpJ lV4CzgpJ, long j10) {
        lV4CzgpJ.sMxPLer();
        if (lV4CzgpJ instanceof ce98vs.U080F) {
            ((ce98vs.U080F) lV4CzgpJ).zlPyDfl(j10);
        }
    }

    public final void k3b39g5(FgkUs1 fgkUs1, muq3905x.IMpOqqn.AAnYcst aAnYcst, FgkUs1 fgkUs2, muq3905x.IMpOqqn.AAnYcst aAnYcst2, long j10) {
        if (!nCkWf(fgkUs1, aAnYcst)) {
            Xad7syi xad7syi = aAnYcst.aXYSYCVY() ? Xad7syi.zYD7SXW6 : this.lxTJQA.uYRSwDm;
            if (this.cOkM2.osx7Pl0E().equals(xad7syi)) {
                return;
            }
            this.cOkM2.ivfTYNl(xad7syi);
            return;
        }
        fgkUs1.jAM6dcNA(fgkUs1.q1ORKN(aAnYcst.eszJ2B0a, this.ca3iT).gmzPK, this.zigsCJW);
        this.nhkrxQ.eszJ2B0a((HUx1xD.W7Cnq5) t3jmd7k.YcaGN.zPJpxWz(this.zigsCJW.zigsCJW));
        if (j10 != -9223372036854775807L) {
            this.nhkrxQ.ivfTYNl(sMxPLer(fgkUs1, aAnYcst.eszJ2B0a, j10));
            return;
        }
        if (t3jmd7k.YcaGN.eLbhX59K(!fgkUs2.n84TFkA9() ? fgkUs2.jAM6dcNA(fgkUs2.q1ORKN(aAnYcst2.eszJ2B0a, this.ca3iT).gmzPK, this.zigsCJW).njNibPNp : null, this.zigsCJW.njNibPNp)) {
            return;
        }
        this.nhkrxQ.ivfTYNl(-9223372036854775807L);
    }

    public final boolean k85yoboL() {
        C7hy1o c7hy1oMTWLV;
        C7hy1o c7hy1oZPJpxWz;
        return ixFdeR() && !this.egwiL && (c7hy1oMTWLV = this.qLTwSRg.mTWLV()) != null && (c7hy1oZPJpxWz = c7hy1oMTWLV.zPJpxWz()) != null && this.xDFeab8G >= c7hy1oZPJpxWz.uTIfLNK0() && c7hy1oZPJpxWz.dUI84;
    }

    public final void kOOHmYh() throws IMpOqqn {
        C7hy1o c7hy1oRJCQt16 = this.qLTwSRg.rJCQt16();
        if (c7hy1oRJCQt16 == null || this.qLTwSRg.mTWLV() == c7hy1oRJCQt16 || c7hy1oRJCQt16.dUI84 || !qCP0O()) {
            return;
        }
        mTWLV();
    }

    public final void kuaYnerb() {
        C7hy1o c7hy1oMTWLV = this.qLTwSRg.mTWLV();
        if (c7hy1oMTWLV == null) {
            return;
        }
        long jQLLw0g = c7hy1oMTWLV.zDWsfFRp ? c7hy1oMTWLV.eszJ2B0a.qLLw0g() : -9223372036854775807L;
        if (jQLLw0g != -9223372036854775807L) {
            iQPti(jQLLw0g);
            if (jQLLw0g != this.lxTJQA.rtsRj) {
                QeEV5ji qeEV5ji = this.lxTJQA;
                long j10 = jQLLw0g;
                this.lxTJQA = d3penA(qeEV5ji.aXYSYCVY, j10, qeEV5ji.eLbhX59K, j10, true, 5);
            }
        } else {
            long jRjljd6i = this.cOkM2.rjljd6i(c7hy1oMTWLV != this.qLTwSRg.rJCQt16());
            this.xDFeab8G = jRjljd6i;
            long jEImdmIyv = c7hy1oMTWLV.eImdmIyv(jRjljd6i);
            yiLiUsMh(this.lxTJQA.rtsRj, jEImdmIyv);
            this.lxTJQA.rtsRj = jEImdmIyv;
        }
        this.lxTJQA.rJCQt16 = this.qLTwSRg.zPJpxWz().rjljd6i();
        this.lxTJQA.jAM6dcNA = eTQUrp();
        QeEV5ji qeEV5ji2 = this.lxTJQA;
        if (qeEV5ji2.q1ORKN && qeEV5ji2.ivfTYNl == 3 && nCkWf(qeEV5ji2.eszJ2B0a, qeEV5ji2.aXYSYCVY) && this.lxTJQA.uYRSwDm.njNibPNp == 1.0f) {
            float fAXYSYCVY = this.nhkrxQ.aXYSYCVY(n84TFkA9(), eTQUrp());
            if (this.cOkM2.osx7Pl0E().njNibPNp != fAXYSYCVY) {
                this.cOkM2.ivfTYNl(this.lxTJQA.uYRSwDm.zDWsfFRp(fAXYSYCVY));
                egsKh(this.lxTJQA.uYRSwDm, this.cOkM2.osx7Pl0E().njNibPNp, false, false);
            }
        }
    }

    public final void m7KrVcu() {
        boolean zPjLCAo = pjLCAo();
        this.tEbMphw = zPjLCAo;
        if (zPjLCAo) {
            this.qLTwSRg.zPJpxWz().zDWsfFRp(this.xDFeab8G);
        }
        e0iijGfH();
    }

    public Looper mK94T() {
        return this.i2VlO;
    }

    public final void mTWLV() throws IMpOqqn {
        rJCQt16(new boolean[this.njNibPNp.length]);
    }

    public final boolean myMyVU() {
        C7hy1o c7hy1oRJCQt16 = this.qLTwSRg.rJCQt16();
        if (!c7hy1oRJCQt16.zDWsfFRp) {
            return false;
        }
        int i10 = 0;
        while (true) {
            LV4CzgpJ[] lV4CzgpJArr = this.njNibPNp;
            if (i10 >= lV4CzgpJArr.length) {
                return true;
            }
            LV4CzgpJ lV4CzgpJ = lV4CzgpJArr[i10];
            muq3905x.FsJiNjAN fsJiNjAN = c7hy1oRJCQt16.eLbhX59K[i10];
            if (lV4CzgpJ.dUI84() != fsJiNjAN || (fsJiNjAN != null && !lV4CzgpJ.zPJpxWz() && !f4bPf(lV4CzgpJ, c7hy1oRJCQt16))) {
                return false;
            }
            i10++;
        }
    }

    public final long n84TFkA9() {
        QeEV5ji qeEV5ji = this.lxTJQA;
        return sMxPLer(qeEV5ji.eszJ2B0a, qeEV5ji.aXYSYCVY.eszJ2B0a, qeEV5ji.rtsRj);
    }

    public final boolean nCkWf(FgkUs1 fgkUs1, muq3905x.IMpOqqn.AAnYcst aAnYcst) {
        if (!aAnYcst.aXYSYCVY() && !fgkUs1.n84TFkA9()) {
            fgkUs1.jAM6dcNA(fgkUs1.q1ORKN(aAnYcst.eszJ2B0a, this.ca3iT).gmzPK, this.zigsCJW);
            if (this.zigsCJW.rjljd6i()) {
                FgkUs1.LNd998w lNd998w = this.zigsCJW;
                if (lNd998w.dNE3s && lNd998w.fdmP9GD != -9223372036854775807L) {
                    return true;
                }
            }
        }
        return false;
    }

    public final void nZaGFW(ANdw3bYe aNdw3bYe) {
        if (aNdw3bYe.osx7Pl0E() == -9223372036854775807L) {
            rE2D9ww(aNdw3bYe);
            return;
        }
        if (this.lxTJQA.eszJ2B0a.n84TFkA9()) {
            this.sRtu3PUY.add(new LNd998w(aNdw3bYe));
            return;
        }
        LNd998w lNd998w = new LNd998w(aNdw3bYe);
        FgkUs1 fgkUs1 = this.lxTJQA.eszJ2B0a;
        if (!pGHyP(lNd998w, fgkUs1, fgkUs1, this.vzUOf, this.tsE7SX, this.zigsCJW, this.ca3iT)) {
            aNdw3bYe.qLLw0g(false);
        } else {
            this.sRtu3PUY.add(lNd998w);
            Collections.sort(this.sRtu3PUY);
        }
    }

    public final long nyeBEo(long j10) {
        C7hy1o c7hy1oZPJpxWz = this.qLTwSRg.zPJpxWz();
        if (c7hy1oZPJpxWz == null) {
            return 0L;
        }
        return Math.max(0L, j10 - c7hy1oZPJpxWz.eImdmIyv(this.xDFeab8G));
    }

    public void o2Yc6s8(List list, int i10, long j10, muq3905x.ECK8f eCK8f) {
        this.pz7TsV.zDWsfFRp(17, new AAnYcst(list, eCK8f, i10, j10, null)).eszJ2B0a();
    }

    public synchronized boolean oFBLnx7() {
        if (!this.unpHX && this.dNE3s.isAlive()) {
            this.pz7TsV.rjljd6i(7);
            iQJlO(new com.google.common.base.RkdvoZ() { // from class: com.google.android.exoplayer2.ZIAa4n
                @Override // com.google.common.base.RkdvoZ
                public final Object get() {
                    return Boolean.valueOf(this.njNibPNp.unpHX);
                }
            }, this.gzG2nSGx);
            return this.unpHX;
        }
        return true;
    }

    public final void oG3PNj(final ANdw3bYe aNdw3bYe) {
        Looper looperELbhX59K = aNdw3bYe.eLbhX59K();
        if (looperELbhX59K.getThread().isAlive()) {
            this.ytgMq.zDWsfFRp(looperELbhX59K, null).oZ7qYn(new Runnable() { // from class: com.google.android.exoplayer2.FjjWA4N
                @Override // java.lang.Runnable
                public final void run() {
                    Ctz0A.ivfTYNl(this.njNibPNp, aNdw3bYe);
                }
            });
        } else {
            t3jmd7k.O5Z56VT6.rjljd6i(RkpDetection.RKP_TAG, "Trying to send message on a dead thread.");
            aNdw3bYe.qLLw0g(false);
        }
    }

    public void oZuW0(boolean z10, int i10) {
        this.pz7TsV.osx7Pl0E(1, z10 ? 1 : 0, i10).eszJ2B0a();
    }

    @Override // com.google.android.exoplayer2.Jg4Z0Io9.MY3jR
    public void onPlaybackParametersChanged(Xad7syi xad7syi) {
        this.pz7TsV.zDWsfFRp(16, xad7syi).eszJ2B0a();
    }

    public final void oqgjooY() {
        for (C7hy1o c7hy1oMTWLV = this.qLTwSRg.mTWLV(); c7hy1oMTWLV != null; c7hy1oMTWLV = c7hy1oMTWLV.zPJpxWz()) {
            for (nr8mxeqi.Gyx10a gyx10a : c7hy1oMTWLV.yxejkub().eLbhX59K) {
                if (gyx10a != null) {
                    gyx10a.eLbhX59K();
                }
            }
        }
    }

    public final com.google.common.collect.UhFXwfhx oyaOvpOs(nr8mxeqi.Gyx10a[] gyx10aArr) {
        com.google.common.collect.UhFXwfhx.MY3jR mY3jR = new com.google.common.collect.UhFXwfhx.MY3jR();
        boolean z10 = false;
        for (nr8mxeqi.Gyx10a gyx10a : gyx10aArr) {
            if (gyx10a != null) {
                Metadata metadata = gyx10a.zPJpxWz(0).i2VlO;
                if (metadata == null) {
                    mY3jR.eszJ2B0a(new Metadata(new Metadata.Entry[0]));
                } else {
                    mY3jR.eszJ2B0a(metadata);
                    z10 = true;
                }
            }
        }
        return z10 ? mY3jR.ivfTYNl() : com.google.common.collect.UhFXwfhx.of();
    }

    public final void pIeOLUO0(long j10, long j11) {
        this.pz7TsV.qLLw0g(2);
        this.pz7TsV.zPJpxWz(2, j10 + j11);
    }

    @Override // muq3905x.Kuh1mAB7.MY3jR
    /* JADX INFO: renamed from: pXVfQS, reason: merged with bridge method [inline-methods] */
    public void osx7Pl0E(muq3905x.LksRT6 lksRT6) {
        this.pz7TsV.zDWsfFRp(9, lksRT6).eszJ2B0a();
    }

    public final void pfHToxF(AAnYcst aAnYcst) throws Throwable {
        this.c7YX1WU9.aXYSYCVY(1);
        if (aAnYcst.eLbhX59K != -1) {
            this.jjhZYMmG = new GU39Hcg(new EzDLb(aAnYcst.eszJ2B0a, aAnYcst.aXYSYCVY), aAnYcst.eLbhX59K, aAnYcst.zDWsfFRp);
        }
        fk0tr(this.kEFka3.eTQUrp(aAnYcst.eszJ2B0a, aAnYcst.aXYSYCVY), false);
    }

    public final boolean pjLCAo() {
        if (!ydGaB1bU()) {
            return false;
        }
        C7hy1o c7hy1oZPJpxWz = this.qLTwSRg.zPJpxWz();
        return this.fdmP9GD.ivfTYNl(c7hy1oZPJpxWz == this.qLTwSRg.mTWLV() ? c7hy1oZPJpxWz.eImdmIyv(this.xDFeab8G) : c7hy1oZPJpxWz.eImdmIyv(this.xDFeab8G) - c7hy1oZPJpxWz.osx7Pl0E.aXYSYCVY, nyeBEo(c7hy1oZPJpxWz.qLLw0g()), this.cOkM2.osx7Pl0E().njNibPNp);
    }

    public final long pv6OM(muq3905x.IMpOqqn.AAnYcst aAnYcst, long j10, boolean z10, boolean z11) throws IMpOqqn {
        fDw2PHn();
        this.hPPIn = false;
        if (z11 || this.lxTJQA.ivfTYNl == 3) {
            jQ1un5PA(2);
        }
        C7hy1o c7hy1oMTWLV = this.qLTwSRg.mTWLV();
        C7hy1o c7hy1oZPJpxWz = c7hy1oMTWLV;
        while (c7hy1oZPJpxWz != null && !aAnYcst.equals(c7hy1oZPJpxWz.osx7Pl0E.eszJ2B0a)) {
            c7hy1oZPJpxWz = c7hy1oZPJpxWz.zPJpxWz();
        }
        if (z10 || c7hy1oMTWLV != c7hy1oZPJpxWz || (c7hy1oZPJpxWz != null && c7hy1oZPJpxWz.mK94T(j10) < 0)) {
            for (LV4CzgpJ lV4CzgpJ : this.njNibPNp) {
                uTIfLNK0(lV4CzgpJ);
            }
            if (c7hy1oZPJpxWz != null) {
                while (this.qLTwSRg.mTWLV() != c7hy1oZPJpxWz) {
                    this.qLTwSRg.aXYSYCVY();
                }
                this.qLTwSRg.eImdmIyv(c7hy1oZPJpxWz);
                c7hy1oZPJpxWz.c1pvtY(1000000000000L);
                mTWLV();
            }
        }
        if (c7hy1oZPJpxWz != null) {
            this.qLTwSRg.eImdmIyv(c7hy1oZPJpxWz);
            if (!c7hy1oZPJpxWz.zDWsfFRp) {
                c7hy1oZPJpxWz.osx7Pl0E = c7hy1oZPJpxWz.osx7Pl0E.aXYSYCVY(j10);
            } else if (c7hy1oZPJpxWz.ivfTYNl) {
                j10 = c7hy1oZPJpxWz.eszJ2B0a.rjljd6i(j10);
                c7hy1oZPJpxWz.eszJ2B0a.n84TFkA9(j10 - this.bBHqyf, this.xnFvJEz);
            }
            iQPti(j10);
            m7KrVcu();
        } else {
            this.qLTwSRg.osx7Pl0E();
            iQPti(j10);
        }
        gA0EO(false);
        this.pz7TsV.rjljd6i(2);
        return j10;
    }

    public void pwNLHN6(Xad7syi xad7syi) {
        this.pz7TsV.zDWsfFRp(4, xad7syi).eszJ2B0a();
    }

    public final void q1ORKN(ANdw3bYe aNdw3bYe) {
        if (aNdw3bYe.zPJpxWz()) {
            return;
        }
        try {
            aNdw3bYe.dUI84().q1ORKN(aNdw3bYe.rjljd6i(), aNdw3bYe.ivfTYNl());
        } finally {
            aNdw3bYe.qLLw0g(true);
        }
    }

    public final boolean qCP0O() {
        C7hy1o c7hy1oRJCQt16 = this.qLTwSRg.rJCQt16();
        nr8mxeqi.PGzD6265 pGzD6265Yxejkub = c7hy1oRJCQt16.yxejkub();
        int i10 = 0;
        boolean z10 = false;
        while (true) {
            LV4CzgpJ[] lV4CzgpJArr = this.njNibPNp;
            if (i10 >= lV4CzgpJArr.length) {
                return !z10;
            }
            LV4CzgpJ lV4CzgpJ = lV4CzgpJArr[i10];
            if (aNB31q(lV4CzgpJ)) {
                boolean z11 = lV4CzgpJ.dUI84() != c7hy1oRJCQt16.eLbhX59K[i10];
                if (!pGzD6265Yxejkub.eLbhX59K(i10) || z11) {
                    if (!lV4CzgpJ.uTIfLNK0()) {
                        lV4CzgpJ.yxejkub(bsO5Vo(pGzD6265Yxejkub.eLbhX59K[i10]), c7hy1oRJCQt16.eLbhX59K[i10], c7hy1oRJCQt16.uTIfLNK0(), c7hy1oRJCQt16.q1ORKN());
                    } else if (lV4CzgpJ.eLbhX59K()) {
                        uTIfLNK0(lV4CzgpJ);
                    } else {
                        z10 = true;
                    }
                }
            }
            i10++;
        }
    }

    public final void qLLw0g() throws IMpOqqn {
        u4hrVG5i(true);
    }

    public final void r1Qlf(float f10) {
        for (C7hy1o c7hy1oMTWLV = this.qLTwSRg.mTWLV(); c7hy1oMTWLV != null; c7hy1oMTWLV = c7hy1oMTWLV.zPJpxWz()) {
            for (nr8mxeqi.Gyx10a gyx10a : c7hy1oMTWLV.yxejkub().eLbhX59K) {
                if (gyx10a != null) {
                    gyx10a.qLLw0g(f10);
                }
            }
        }
    }

    public final void r5PETn(boolean z10, AtomicBoolean atomicBoolean) {
        if (this.rNBr2J6 != z10) {
            this.rNBr2J6 = z10;
            if (!z10) {
                for (LV4CzgpJ lV4CzgpJ : this.njNibPNp) {
                    if (!aNB31q(lV4CzgpJ) && this.vo5p9AUA.remove(lV4CzgpJ)) {
                        lV4CzgpJ.reset();
                    }
                }
            }
        }
        if (atomicBoolean != null) {
            synchronized (this) {
                atomicBoolean.set(true);
                notifyAll();
            }
        }
    }

    public final void rD35B(boolean z10, int i10, boolean z11, int i11) {
        this.c7YX1WU9.aXYSYCVY(z11 ? 1 : 0);
        this.c7YX1WU9.eLbhX59K(i11);
        this.lxTJQA = this.lxTJQA.ivfTYNl(z10, i10);
        this.hPPIn = false;
        htsFy(z10);
        if (!ixFdeR()) {
            fDw2PHn();
            kuaYnerb();
            return;
        }
        int i12 = this.lxTJQA.ivfTYNl;
        if (i12 == 3) {
            wzitIAJ8();
            this.pz7TsV.rjljd6i(2);
        } else if (i12 == 2) {
            this.pz7TsV.rjljd6i(2);
        }
    }

    public final void rE2D9ww(ANdw3bYe aNdw3bYe) {
        if (aNdw3bYe.eLbhX59K() != this.i2VlO) {
            this.pz7TsV.zDWsfFRp(15, aNdw3bYe).eszJ2B0a();
            return;
        }
        q1ORKN(aNdw3bYe);
        int i10 = this.lxTJQA.ivfTYNl;
        if (i10 == 3 || i10 == 2) {
            this.pz7TsV.rjljd6i(2);
        }
    }

    public final void rJCQt16(boolean[] zArr) throws IMpOqqn {
        C7hy1o c7hy1oRJCQt16 = this.qLTwSRg.rJCQt16();
        nr8mxeqi.PGzD6265 pGzD6265Yxejkub = c7hy1oRJCQt16.yxejkub();
        for (int i10 = 0; i10 < this.njNibPNp.length; i10++) {
            if (!pGzD6265Yxejkub.eLbhX59K(i10) && this.vo5p9AUA.remove(this.njNibPNp[i10])) {
                this.njNibPNp[i10].reset();
            }
        }
        for (int i11 = 0; i11 < this.njNibPNp.length; i11++) {
            if (pGzD6265Yxejkub.eLbhX59K(i11)) {
                yxejkub(i11, zArr[i11]);
            }
        }
        c7hy1oRJCQt16.dUI84 = true;
    }

    public final void rrOpSI() {
        this.c7YX1WU9.zDWsfFRp(this.lxTJQA);
        if (this.c7YX1WU9.eszJ2B0a) {
            this.lw3QOa.eszJ2B0a(this.c7YX1WU9);
            this.c7YX1WU9 = new N1vNRFSd(this.lxTJQA);
        }
    }

    public void rtsRj(long j10) {
        this.pl7gz = j10;
    }

    public final void rxiMtKDl(muq3905x.ECK8f eCK8f) throws Throwable {
        this.c7YX1WU9.aXYSYCVY(1);
        fk0tr(this.kEFka3.nyeBEo(eCK8f), false);
    }

    public final long sMxPLer(FgkUs1 fgkUs1, Object obj, long j10) {
        fgkUs1.jAM6dcNA(fgkUs1.q1ORKN(obj, this.ca3iT).gmzPK, this.zigsCJW);
        FgkUs1.LNd998w lNd998w = this.zigsCJW;
        if (lNd998w.fdmP9GD != -9223372036854775807L && lNd998w.rjljd6i()) {
            FgkUs1.LNd998w lNd998w2 = this.zigsCJW;
            if (lNd998w2.dNE3s) {
                return t3jmd7k.YcaGN.asrpyB(lNd998w2.zDWsfFRp() - this.zigsCJW.fdmP9GD) - (j10 + this.ca3iT.rJCQt16());
            }
        }
        return -9223372036854775807L;
    }

    public final long sgCXktTD(muq3905x.IMpOqqn.AAnYcst aAnYcst, long j10, boolean z10) {
        return pv6OM(aAnYcst, j10, this.qLTwSRg.mTWLV() != this.qLTwSRg.rJCQt16(), z10);
    }

    public final void supclA(int i10, int i11, muq3905x.ECK8f eCK8f) throws Throwable {
        this.c7YX1WU9.aXYSYCVY(1);
        fk0tr(this.kEFka3.eImdmIyv(i10, i11, eCK8f), false);
    }

    public final void sxIF4R1(S9Hj6Bxi s9Hj6Bxi) {
        this.aunfN = s9Hj6Bxi;
    }

    public final void tV9jQB5(int i10) throws IMpOqqn {
        this.vzUOf = i10;
        if (!this.qLTwSRg.fk0tr(this.lxTJQA.eszJ2B0a, i10)) {
            u4hrVG5i(true);
        }
        gA0EO(false);
    }

    public final void u4hrVG5i(boolean z10) throws IMpOqqn {
        muq3905x.IMpOqqn.AAnYcst aAnYcst = this.qLTwSRg.mTWLV().osx7Pl0E.eszJ2B0a;
        long jPv6OM = pv6OM(aAnYcst, this.lxTJQA.rtsRj, true, false);
        if (jPv6OM != this.lxTJQA.rtsRj) {
            QeEV5ji qeEV5ji = this.lxTJQA;
            this.lxTJQA = d3penA(aAnYcst, jPv6OM, qeEV5ji.eLbhX59K, qeEV5ji.zDWsfFRp, z10, 5);
        }
    }

    public final void uTIfLNK0(LV4CzgpJ lV4CzgpJ) {
        if (aNB31q(lV4CzgpJ)) {
            this.cOkM2.eszJ2B0a(lV4CzgpJ);
            jAM6dcNA(lV4CzgpJ);
            lV4CzgpJ.zDWsfFRp();
            this.iAc5tE--;
        }
    }

    /* JADX WARN: Code duplicated, block: B:115:0x01a0  */
    public final void uYRSwDm() throws IMpOqqn {
        boolean z10;
        boolean z11;
        boolean z12;
        int i10;
        boolean zHOK23P5;
        boolean z13;
        long jAXYSYCVY = this.ytgMq.aXYSYCVY();
        xtDvlagA();
        int i11 = this.lxTJQA.ivfTYNl;
        boolean z14 = true;
        if (i11 == 1 || i11 == 4) {
            this.pz7TsV.qLLw0g(2);
            return;
        }
        C7hy1o c7hy1oMTWLV = this.qLTwSRg.mTWLV();
        if (c7hy1oMTWLV == null) {
            pIeOLUO0(jAXYSYCVY, 10L);
            return;
        }
        t3jmd7k.UvR31Td.eszJ2B0a("doSomeWork");
        kuaYnerb();
        if (c7hy1oMTWLV.zDWsfFRp) {
            long jElapsedRealtime = SystemClock.elapsedRealtime() * 1000;
            c7hy1oMTWLV.eszJ2B0a.n84TFkA9(this.lxTJQA.rtsRj - this.bBHqyf, this.xnFvJEz);
            z11 = true;
            z12 = true;
            int i12 = 0;
            while (true) {
                LV4CzgpJ[] lV4CzgpJArr = this.njNibPNp;
                if (i12 >= lV4CzgpJArr.length) {
                    break;
                }
                LV4CzgpJ lV4CzgpJ = lV4CzgpJArr[i12];
                if (aNB31q(lV4CzgpJ)) {
                    z13 = z14;
                    lV4CzgpJ.rJCQt16(this.xDFeab8G, jElapsedRealtime);
                    z11 = (z11 && lV4CzgpJ.eLbhX59K()) ? z13 : false;
                    boolean z15 = c7hy1oMTWLV.eLbhX59K[i12] != lV4CzgpJ.dUI84() ? z13 : false;
                    boolean z16 = (z15 || ((z15 || !lV4CzgpJ.zPJpxWz()) ? false : z13) || lV4CzgpJ.eszJ2B0a() || lV4CzgpJ.eLbhX59K()) ? z13 : false;
                    z12 = (z12 && z16) ? z13 : false;
                    if (!z16) {
                        lV4CzgpJ.mK94T();
                    }
                } else {
                    z13 = z14;
                }
                i12++;
                z14 = z13;
            }
            z10 = z14;
        } else {
            z10 = true;
            c7hy1oMTWLV.eszJ2B0a.oyaOvpOs();
            z11 = true;
            z12 = true;
        }
        long j10 = c7hy1oMTWLV.osx7Pl0E.ivfTYNl;
        boolean z17 = (z11 && c7hy1oMTWLV.zDWsfFRp && (j10 == -9223372036854775807L || j10 <= this.lxTJQA.rtsRj)) ? z10 : false;
        if (z17 && this.egwiL) {
            this.egwiL = false;
            rD35B(false, this.lxTJQA.uTIfLNK0, false, 5);
        }
        if (z17 && c7hy1oMTWLV.osx7Pl0E.rjljd6i) {
            jQ1un5PA(4);
            fDw2PHn();
        } else if (this.lxTJQA.ivfTYNl == 2 && yeAakhkZ(z12)) {
            jQ1un5PA(3);
            this.iKLSkMU1 = null;
            if (ixFdeR()) {
                wzitIAJ8();
            }
        } else if (this.lxTJQA.ivfTYNl == 3 && (this.iAc5tE != 0 ? !z12 : !fIz14cTt())) {
            this.hPPIn = ixFdeR();
            jQ1un5PA(2);
            if (this.hPPIn) {
                dhljW();
                this.nhkrxQ.zDWsfFRp();
            }
            fDw2PHn();
        }
        if (this.lxTJQA.ivfTYNl == 2) {
            int i13 = 0;
            while (true) {
                LV4CzgpJ[] lV4CzgpJArr2 = this.njNibPNp;
                if (i13 >= lV4CzgpJArr2.length) {
                    break;
                }
                if (aNB31q(lV4CzgpJArr2[i13]) && this.njNibPNp[i13].dUI84() == c7hy1oMTWLV.eLbhX59K[i13]) {
                    this.njNibPNp[i13].mK94T();
                }
                i13++;
            }
            QeEV5ji qeEV5ji = this.lxTJQA;
            if (qeEV5ji.dUI84 || qeEV5ji.jAM6dcNA >= 500000 || !ydGaB1bU()) {
                this.dUMDR3 = -9223372036854775807L;
            } else if (this.dUMDR3 == -9223372036854775807L) {
                this.dUMDR3 = this.ytgMq.eszJ2B0a();
            } else if (this.ytgMq.eszJ2B0a() - this.dUMDR3 >= 4000) {
                throw new IllegalStateException("Playback stuck buffering and not loading");
            }
        } else {
            this.dUMDR3 = -9223372036854775807L;
        }
        boolean z18 = this.mmRtg;
        QeEV5ji qeEV5ji2 = this.lxTJQA;
        if (z18 != qeEV5ji2.yxejkub) {
            this.lxTJQA = qeEV5ji2.zDWsfFRp(z18);
        }
        if ((ixFdeR() && this.lxTJQA.ivfTYNl == 3) || (i10 = this.lxTJQA.ivfTYNl) == 2) {
            zHOK23P5 = hOK23P5(jAXYSYCVY, 10L) ^ z10;
        } else {
            if (this.iAc5tE == 0 || i10 == 4) {
                this.pz7TsV.qLLw0g(2);
            } else {
                pIeOLUO0(jAXYSYCVY, 1000L);
            }
            zHOK23P5 = false;
        }
        QeEV5ji qeEV5ji3 = this.lxTJQA;
        if (qeEV5ji3.mTWLV != zHOK23P5) {
            this.lxTJQA = qeEV5ji3.rjljd6i(zHOK23P5);
        }
        this.gWHlGdCk = false;
        t3jmd7k.UvR31Td.eLbhX59K();
    }

    public final void wZvYQ() throws Throwable {
        fk0tr(this.kEFka3.rjljd6i(), true);
    }

    public final void wtGiK9b(muq3905x.LksRT6 lksRT6) {
        if (this.qLTwSRg.bsO5Vo(lksRT6)) {
            this.qLTwSRg.c1pvtY(this.xDFeab8G);
            m7KrVcu();
        }
    }

    public final void wzitIAJ8() {
        this.hPPIn = false;
        this.cOkM2.dUI84();
        for (LV4CzgpJ lV4CzgpJ : this.njNibPNp) {
            if (aNB31q(lV4CzgpJ)) {
                lV4CzgpJ.start();
            }
        }
    }

    public void xAepMXB(int i10) {
        this.pz7TsV.osx7Pl0E(11, i10, 0).eszJ2B0a();
    }

    public final void xtDvlagA() throws IMpOqqn {
        if (this.lxTJQA.eszJ2B0a.n84TFkA9() || !this.kEFka3.rtsRj()) {
            return;
        }
        gOqrBax();
        jNLC3lHE();
        kOOHmYh();
        bzHsCEa();
    }

    public final void yRhi0ouT() {
        C7hy1o c7hy1oMTWLV = this.qLTwSRg.mTWLV();
        this.egwiL = c7hy1oMTWLV != null && c7hy1oMTWLV.osx7Pl0E.oZ7qYn && this.jac3rpKK;
    }

    public final boolean ydGaB1bU() {
        C7hy1o c7hy1oZPJpxWz = this.qLTwSRg.zPJpxWz();
        return (c7hy1oZPJpxWz == null || c7hy1oZPJpxWz.qLLw0g() == Long.MIN_VALUE) ? false : true;
    }

    public final boolean yeAakhkZ(boolean z10) {
        if (this.iAc5tE == 0) {
            return fIz14cTt();
        }
        if (!z10) {
            return false;
        }
        QeEV5ji qeEV5ji = this.lxTJQA;
        if (!qeEV5ji.dUI84) {
            return true;
        }
        long jELbhX59K = nCkWf(qeEV5ji.eszJ2B0a, this.qLTwSRg.mTWLV().osx7Pl0E.eszJ2B0a) ? this.nhkrxQ.eLbhX59K() : -9223372036854775807L;
        C7hy1o c7hy1oZPJpxWz = this.qLTwSRg.zPJpxWz();
        return (c7hy1oZPJpxWz.rJCQt16() && c7hy1oZPJpxWz.osx7Pl0E.rjljd6i) || (c7hy1oZPJpxWz.osx7Pl0E.eszJ2B0a.aXYSYCVY() && !c7hy1oZPJpxWz.zDWsfFRp) || this.fdmP9GD.dUI84(eTQUrp(), this.cOkM2.osx7Pl0E().njNibPNp, this.hPPIn, jELbhX59K);
    }

    /* JADX WARN: Code restructure failed: missing block: B:72:0x0079, code lost:
    
        r3 = null;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void yiLiUsMh(long r9, long r11) {
        /*
            Method dump skipped, instruction units count: 253
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.exoplayer2.Ctz0A.yiLiUsMh(long, long):void");
    }

    public final void yxejkub(int i10, boolean z10) throws IMpOqqn {
        LV4CzgpJ lV4CzgpJ = this.njNibPNp[i10];
        if (aNB31q(lV4CzgpJ)) {
            return;
        }
        C7hy1o c7hy1oRJCQt16 = this.qLTwSRg.rJCQt16();
        boolean z11 = c7hy1oRJCQt16 == this.qLTwSRg.mTWLV();
        nr8mxeqi.PGzD6265 pGzD6265Yxejkub = c7hy1oRJCQt16.yxejkub();
        PxxW8Q1 pxxW8Q1 = pGzD6265Yxejkub.aXYSYCVY[i10];
        LzHtV[] lzHtVArrBsO5Vo = bsO5Vo(pGzD6265Yxejkub.eLbhX59K[i10]);
        boolean z12 = ixFdeR() && this.lxTJQA.ivfTYNl == 3;
        boolean z13 = !z10 && z12;
        this.iAc5tE++;
        this.vo5p9AUA.add(lV4CzgpJ);
        lV4CzgpJ.fk0tr(pxxW8Q1, lzHtVArrBsO5Vo, c7hy1oRJCQt16.eLbhX59K[i10], this.xDFeab8G, z13, z11, c7hy1oRJCQt16.uTIfLNK0(), c7hy1oRJCQt16.q1ORKN());
        lV4CzgpJ.q1ORKN(11, new MY3jR());
        this.cOkM2.aXYSYCVY(lV4CzgpJ);
        if (z12) {
            lV4CzgpJ.start();
        }
    }

    public final void z3luKc(muq3905x.LksRT6 lksRT6) throws IMpOqqn {
        if (this.qLTwSRg.bsO5Vo(lksRT6)) {
            C7hy1o c7hy1oZPJpxWz = this.qLTwSRg.zPJpxWz();
            c7hy1oZPJpxWz.mTWLV(this.cOkM2.osx7Pl0E().njNibPNp, this.lxTJQA.eszJ2B0a);
            fJF5ikJ(c7hy1oZPJpxWz.uYRSwDm(), c7hy1oZPJpxWz.yxejkub());
            if (c7hy1oZPJpxWz == this.qLTwSRg.mTWLV()) {
                iQPti(c7hy1oZPJpxWz.osx7Pl0E.aXYSYCVY);
                mTWLV();
                QeEV5ji qeEV5ji = this.lxTJQA;
                muq3905x.IMpOqqn.AAnYcst aAnYcst = qeEV5ji.aXYSYCVY;
                long j10 = c7hy1oZPJpxWz.osx7Pl0E.aXYSYCVY;
                this.lxTJQA = d3penA(aAnYcst, j10, qeEV5ji.eLbhX59K, j10, false, 5);
            }
            m7KrVcu();
        }
    }

    public final void zPJpxWz(AAnYcst aAnYcst, int i10) throws Throwable {
        this.c7YX1WU9.aXYSYCVY(1);
        B7jyquGm b7jyquGm = this.kEFka3;
        if (i10 == -1) {
            i10 = b7jyquGm.rJCQt16();
        }
        fk0tr(b7jyquGm.osx7Pl0E(i10, aAnYcst.eszJ2B0a, aAnYcst.aXYSYCVY), false);
    }

    public final void zgyCN88q(FgkUs1 fgkUs1, FgkUs1 fgkUs2) {
        if (fgkUs1.n84TFkA9() && fgkUs2.n84TFkA9()) {
            return;
        }
        int size = this.sRtu3PUY.size() - 1;
        while (size >= 0) {
            FgkUs1 fgkUs3 = fgkUs1;
            FgkUs1 fgkUs4 = fgkUs2;
            if (!pGHyP((LNd998w) this.sRtu3PUY.get(size), fgkUs3, fgkUs4, this.vzUOf, this.tsE7SX, this.zigsCJW, this.ca3iT)) {
                ((LNd998w) this.sRtu3PUY.get(size)).njNibPNp.qLLw0g(false);
                this.sRtu3PUY.remove(size);
            }
            size--;
            fgkUs1 = fgkUs3;
            fgkUs2 = fgkUs4;
        }
        Collections.sort(this.sRtu3PUY);
    }

    public final void zlPyDfl() {
        this.c7YX1WU9.aXYSYCVY(1);
        ajI4U(false, false, false, true);
        this.fdmP9GD.eLbhX59K();
        jQ1un5PA(this.lxTJQA.eszJ2B0a.n84TFkA9() ? 4 : 2);
        this.kEFka3.n84TFkA9(this.vskcqLTQ.osx7Pl0E());
        this.pz7TsV.rjljd6i(2);
    }
}
