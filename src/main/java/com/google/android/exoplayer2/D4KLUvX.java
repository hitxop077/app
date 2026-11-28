package com.google.android.exoplayer2;

import android.content.Context;
import android.graphics.Rect;
import android.graphics.SurfaceTexture;
import android.media.AudioTrack;
import android.media.MediaFormat;
import android.media.metrics.LogSessionId;
import android.os.Handler;
import android.os.Looper;
import android.util.Pair;
import android.view.Surface;
import android.view.SurfaceHolder;
import android.view.SurfaceView;
import android.view.TextureView;
import com.google.android.exoplayer2.metadata.Metadata;
import com.google.android.exoplayer2.video.spherical.SphericalGLSurfaceView;
import com.google.android.gms.dynamite.descriptors.com.google.mlkit.dynamite.barcode.ModuleDescriptor;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArraySet;
import java.util.concurrent.TimeoutException;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class D4KLUvX extends SFMiYa implements PGzD6265 {
    public MHwrO.AAnYcst aNB31q;
    public final nr8mxeqi.PGzD6265 aXYSYCVY;
    public boolean ajI4U;
    public int akPTh9t;
    public int asrpyB;
    public int ax4dV;
    public btej7.N1vNRFSd baBvqf;
    public final long bsO5Vo;
    public SurfaceHolder bzHsCEa;
    public final RFQ3AA8 c1pvtY;
    public int ceTXybVl;
    public List cn2fu;
    public boolean d3penA;
    public final LV4CzgpJ[] dUI84;
    public int dhljW;
    public boolean e13FQ6;
    public final LNd998w eImdmIyv;
    public final MHwrO.AAnYcst eLbhX59K;
    public final VVpVRy eTQUrp;
    public int egsKh;
    public int f4bPf;
    public FOuNY fIz14cTt;
    public int fk0tr;
    public final long gA0EO;
    public Surface gOqrBax;
    public float gbFHS2;
    public AudioTrack hOK23P5;
    public int htsFy;
    public LksRT6 iQPti;
    public final Context ivfTYNl;
    public final w071tq0.MY3jR jAM6dcNA;
    public SphericalGLSurfaceView jNLC3lHE;
    public final JyjRhy jdF33N;
    public long k1RnCK1W;
    public boolean kOOHmYh;
    public LzHtV m7KrVcu;
    public final com.google.android.exoplayer2.AAnYcst mK94T;
    public final boolean mTWLV;
    public S9Hj6Bxi myMyVU;
    public final long n84TFkA9;
    public final DfHk7 nyeBEo;
    public q57uv07c.N1vNRFSd oFBLnx7;
    public final nr8mxeqi.IMpOqqn oZ7qYn;
    public int oqgjooY;
    public final MHwrO osx7Pl0E;
    public final ay2txtgj.N1vNRFSd oyaOvpOs;
    public FOuNY pGHyP;
    public btej7.N1vNRFSd pXVfQS;
    public final t3jmd7k.NUIvmoc q1ORKN;
    public boolean qCP0O;
    public final Ctz0A qLLw0g;
    public tbabm.RkdvoZ rCZ0V;
    public final muq3905x.IMpOqqn.MY3jR rJCQt16;
    public final t3jmd7k.U080F rjljd6i;
    public LzHtV rrOpSI;
    public final Looper rtsRj;
    public final t3jmd7k.LNd998w sMxPLer;
    public FOuNY sVizei;
    public muq3905x.ECK8f sgXstV;
    public boolean supclA;
    public final CopyOnWriteArraySet uTIfLNK0;
    public final FgkUs1.AAnYcst uYRSwDm;
    public TextureView wZvYQ;
    public final QwG7ExJ wtGiK9b;
    public boolean yRhi0ouT;
    public boolean ydGaB1bU;
    public Object yiLiUsMh;
    public final List yxejkub;
    public boolean z3luKc;
    public final t3jmd7k.W7Cnq5 zDWsfFRp;
    public final Ctz0A.XbU7b zPJpxWz;
    public QeEV5ji zgyCN88q;
    public int zlPyDfl;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst {
        public static w071tq0.CPitRVD eszJ2B0a() {
            return new w071tq0.CPitRVD(LogSessionId.LOG_SESSION_ID_NONE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class LNd998w implements tbabm.JQAVH, qukrtz9r.MY3jR, ANdw3bYe.AAnYcst {
        public tbabm.JQAVH gmzPK;
        public tbabm.JQAVH njNibPNp;
        public qukrtz9r.MY3jR vo5p9AUA;
        public qukrtz9r.MY3jR zYD7SXW6;

        public LNd998w() {
        }

        @Override // tbabm.JQAVH
        public void aXYSYCVY(long j10, long j11, LzHtV lzHtV, MediaFormat mediaFormat) {
            long j12;
            long j13;
            LzHtV lzHtV2;
            MediaFormat mediaFormat2;
            tbabm.JQAVH jqavh = this.gmzPK;
            if (jqavh != null) {
                jqavh.aXYSYCVY(j10, j11, lzHtV, mediaFormat);
                mediaFormat2 = mediaFormat;
                lzHtV2 = lzHtV;
                j13 = j11;
                j12 = j10;
            } else {
                j12 = j10;
                j13 = j11;
                lzHtV2 = lzHtV;
                mediaFormat2 = mediaFormat;
            }
            tbabm.JQAVH jqavh2 = this.njNibPNp;
            if (jqavh2 != null) {
                jqavh2.aXYSYCVY(j12, j13, lzHtV2, mediaFormat2);
            }
        }

        @Override // qukrtz9r.MY3jR
        public void ivfTYNl(long j10, float[] fArr) {
            qukrtz9r.MY3jR mY3jR = this.zYD7SXW6;
            if (mY3jR != null) {
                mY3jR.ivfTYNl(j10, fArr);
            }
            qukrtz9r.MY3jR mY3jR2 = this.vo5p9AUA;
            if (mY3jR2 != null) {
                mY3jR2.ivfTYNl(j10, fArr);
            }
        }

        @Override // qukrtz9r.MY3jR
        public void osx7Pl0E() {
            qukrtz9r.MY3jR mY3jR = this.zYD7SXW6;
            if (mY3jR != null) {
                mY3jR.osx7Pl0E();
            }
            qukrtz9r.MY3jR mY3jR2 = this.vo5p9AUA;
            if (mY3jR2 != null) {
                mY3jR2.osx7Pl0E();
            }
        }

        @Override // com.google.android.exoplayer2.ANdw3bYe.AAnYcst
        public void q1ORKN(int i10, Object obj) {
            if (i10 == 7) {
                this.njNibPNp = (tbabm.JQAVH) obj;
                return;
            }
            if (i10 == 8) {
                this.vo5p9AUA = (qukrtz9r.MY3jR) obj;
                return;
            }
            if (i10 != 10000) {
                return;
            }
            SphericalGLSurfaceView sphericalGLSurfaceView = (SphericalGLSurfaceView) obj;
            if (sphericalGLSurfaceView == null) {
                this.gmzPK = null;
                this.zYD7SXW6 = null;
            } else {
                this.gmzPK = sphericalGLSurfaceView.getVideoFrameMetadataListener();
                this.zYD7SXW6 = sphericalGLSurfaceView.getCameraMotionListener();
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class N1vNRFSd implements CadWAic {
        public FgkUs1 aXYSYCVY;
        public final Object eszJ2B0a;

        public N1vNRFSd(Object obj, FgkUs1 fgkUs1) {
            this.eszJ2B0a = obj;
            this.aXYSYCVY = fgkUs1;
        }

        @Override // com.google.android.exoplayer2.CadWAic
        public FgkUs1 aXYSYCVY() {
            return this.aXYSYCVY;
        }

        @Override // com.google.android.exoplayer2.CadWAic
        public Object eszJ2B0a() {
            return this.eszJ2B0a;
        }
    }

    static {
        OhhnIqrf.eszJ2B0a("goog.exo.exoplayer");
    }

    public D4KLUvX(PGzD6265.AAnYcst aAnYcst, MHwrO mHwrO) {
        boolean z10;
        t3jmd7k.W7Cnq5 w7Cnq5 = new t3jmd7k.W7Cnq5();
        this.zDWsfFRp = w7Cnq5;
        try {
            String hexString = Integer.toHexString(System.identityHashCode(this));
            String str = t3jmd7k.YcaGN.ivfTYNl;
            StringBuilder sb2 = new StringBuilder(String.valueOf(hexString).length() + 30 + String.valueOf(str).length());
            sb2.append("Init ");
            sb2.append(hexString);
            sb2.append(" [");
            sb2.append("ExoPlayerLib/2.17.1");
            sb2.append("] [");
            sb2.append(str);
            sb2.append("]");
            t3jmd7k.O5Z56VT6.osx7Pl0E("ExoPlayerImpl", sb2.toString());
            Context applicationContext = aAnYcst.eszJ2B0a.getApplicationContext();
            this.ivfTYNl = applicationContext;
            w071tq0.MY3jR mY3jR = (w071tq0.MY3jR) aAnYcst.rjljd6i.apply(aAnYcst.aXYSYCVY);
            this.jAM6dcNA = mY3jR;
            this.oFBLnx7 = aAnYcst.qLLw0g;
            this.akPTh9t = aAnYcst.mTWLV;
            this.oqgjooY = aAnYcst.rJCQt16;
            this.supclA = aAnYcst.yxejkub;
            this.gA0EO = aAnYcst.c1pvtY;
            RFQ3AA8 rfq3aa8 = new RFQ3AA8();
            this.c1pvtY = rfq3aa8;
            LNd998w lNd998w = new LNd998w();
            this.eImdmIyv = lNd998w;
            Handler handler = new Handler(aAnYcst.zPJpxWz);
            LV4CzgpJ[] lV4CzgpJArrEszJ2B0a = ((KPH7ZX6) aAnYcst.zDWsfFRp.get()).eszJ2B0a(handler, rfq3aa8, rfq3aa8, rfq3aa8, rfq3aa8);
            this.dUI84 = lV4CzgpJArrEszJ2B0a;
            t3jmd7k.MY3jR.osx7Pl0E(lV4CzgpJArrEszJ2B0a.length > 0);
            nr8mxeqi.IMpOqqn iMpOqqn = (nr8mxeqi.IMpOqqn) aAnYcst.osx7Pl0E.get();
            this.oZ7qYn = iMpOqqn;
            this.rJCQt16 = (muq3905x.IMpOqqn.MY3jR) aAnYcst.ivfTYNl.get();
            ay2txtgj.N1vNRFSd n1vNRFSd = (ay2txtgj.N1vNRFSd) aAnYcst.oZ7qYn.get();
            this.oyaOvpOs = n1vNRFSd;
            this.mTWLV = aAnYcst.jAM6dcNA;
            this.myMyVU = aAnYcst.rtsRj;
            this.n84TFkA9 = aAnYcst.oyaOvpOs;
            this.bsO5Vo = aAnYcst.n84TFkA9;
            this.ydGaB1bU = aAnYcst.eImdmIyv;
            Looper looper = aAnYcst.zPJpxWz;
            this.rtsRj = looper;
            t3jmd7k.LNd998w lNd998w2 = aAnYcst.aXYSYCVY;
            this.sMxPLer = lNd998w2;
            MHwrO mHwrO2 = mHwrO == null ? this : mHwrO;
            this.osx7Pl0E = mHwrO2;
            this.q1ORKN = new t3jmd7k.NUIvmoc(looper, lNd998w2, new t3jmd7k.NUIvmoc.AAnYcst() { // from class: com.google.android.exoplayer2.CWlPQz9u
                @Override // t3jmd7k.NUIvmoc.AAnYcst
                public final void eszJ2B0a(Object obj, t3jmd7k.VVpVRy vVpVRy) {
                    ((MHwrO.LNd998w) obj).onEvents(this.eszJ2B0a.osx7Pl0E, new MHwrO.RFQ3AA8(vVpVRy));
                }
            });
            this.uTIfLNK0 = new CopyOnWriteArraySet();
            this.yxejkub = new ArrayList();
            this.sgXstV = new muq3905x.ECK8f.MY3jR(0);
            nr8mxeqi.PGzD6265 pGzD6265 = new nr8mxeqi.PGzD6265(new PxxW8Q1[lV4CzgpJArrEszJ2B0a.length], new nr8mxeqi.Gyx10a[lV4CzgpJArrEszJ2B0a.length], Kb9URZ.vo5p9AUA, null);
            this.aXYSYCVY = pGzD6265;
            this.uYRSwDm = new FgkUs1.AAnYcst();
            MHwrO.AAnYcst aAnYcstIvfTYNl = new MHwrO.AAnYcst.MY3jR().eLbhX59K(1, 2, 3, 13, 14, 15, 16, 17, 18, 19, 20, 30, 21, 22, 23, 24, 25, 26, 27, 28).zDWsfFRp(29, iMpOqqn.ivfTYNl()).ivfTYNl();
            this.eLbhX59K = aAnYcstIvfTYNl;
            this.aNB31q = new MHwrO.AAnYcst.MY3jR().aXYSYCVY(aAnYcstIvfTYNl).eszJ2B0a(4).eszJ2B0a(10).ivfTYNl();
            this.rjljd6i = lNd998w2.zDWsfFRp(looper, null);
            Ctz0A.XbU7b xbU7b = new Ctz0A.XbU7b() { // from class: com.google.android.exoplayer2.BgOcqi
                @Override // com.google.android.exoplayer2.Ctz0A.XbU7b
                public final void eszJ2B0a(Ctz0A.N1vNRFSd n1vNRFSd2) {
                    D4KLUvX d4KLUvX = this.eszJ2B0a;
                    d4KLUvX.rjljd6i.oZ7qYn(new Runnable() { // from class: com.google.android.exoplayer2.ZQB7k
                        @Override // java.lang.Runnable
                        public final void run() {
                            d4KLUvX.bbHLTg0(n1vNRFSd2);
                        }
                    });
                }
            };
            this.zPJpxWz = xbU7b;
            this.zgyCN88q = QeEV5ji.qLLw0g(pGzD6265);
            mY3jR.n84TFkA9(mHwrO2, looper);
            int i10 = t3jmd7k.YcaGN.eszJ2B0a;
            Ctz0A ctz0A = new Ctz0A(lV4CzgpJArrEszJ2B0a, iMpOqqn, pGzD6265, (IGmZk) aAnYcst.dUI84.get(), n1vNRFSd, this.fk0tr, this.z3luKc, mY3jR, this.myMyVU, aAnYcst.bsO5Vo, aAnYcst.sMxPLer, this.ydGaB1bU, looper, lNd998w2, xbU7b, i10 < 31 ? new w071tq0.CPitRVD() : AAnYcst.eszJ2B0a());
            this.qLLw0g = ctz0A;
            this.gbFHS2 = 1.0f;
            this.fk0tr = 0;
            FOuNY fOuNY = FOuNY.gWHlGdCk;
            this.fIz14cTt = fOuNY;
            this.sVizei = fOuNY;
            this.pGHyP = fOuNY;
            this.ax4dV = -1;
            if (i10 < 21) {
                z10 = false;
                this.zlPyDfl = znIff(0);
            } else {
                z10 = false;
                this.zlPyDfl = t3jmd7k.YcaGN.wtGiK9b(applicationContext);
            }
            this.cn2fu = com.google.common.collect.UhFXwfhx.of();
            this.qCP0O = true;
            dhljW(mY3jR);
            n1vNRFSd.eLbhX59K(new Handler(looper), mY3jR);
            jAMNa31d(rfq3aa8);
            long j10 = aAnYcst.eLbhX59K;
            if (j10 > 0) {
                ctz0A.rtsRj(j10);
            }
            com.google.android.exoplayer2.AAnYcst aAnYcst2 = new com.google.android.exoplayer2.AAnYcst(aAnYcst.eszJ2B0a, handler, rfq3aa8);
            this.mK94T = aAnYcst2;
            aAnYcst2.aXYSYCVY(aAnYcst.uYRSwDm);
            VVpVRy vVpVRy = new VVpVRy(aAnYcst.eszJ2B0a, handler, rfq3aa8);
            this.eTQUrp = vVpVRy;
            vVpVRy.uTIfLNK0(aAnYcst.q1ORKN ? this.oFBLnx7 : null);
            DfHk7 dfHk7 = new DfHk7(aAnYcst.eszJ2B0a, handler, rfq3aa8);
            this.nyeBEo = dfHk7;
            dfHk7.oZ7qYn(t3jmd7k.YcaGN.akPTh9t(this.oFBLnx7.gmzPK));
            QwG7ExJ qwG7ExJ = new QwG7ExJ(aAnYcst.eszJ2B0a);
            this.wtGiK9b = qwG7ExJ;
            qwG7ExJ.eszJ2B0a(aAnYcst.uTIfLNK0 != 0 ? true : z10);
            JyjRhy jyjRhy = new JyjRhy(aAnYcst.eszJ2B0a);
            this.jdF33N = jyjRhy;
            jyjRhy.eszJ2B0a(aAnYcst.uTIfLNK0 == 2 ? true : z10);
            this.iQPti = hdY4U1I(dfHk7);
            this.rCZ0V = tbabm.RkdvoZ.xINpNt2d;
            vtWRdB6(1, 10, Integer.valueOf(this.zlPyDfl));
            vtWRdB6(2, 10, Integer.valueOf(this.zlPyDfl));
            vtWRdB6(1, 3, this.oFBLnx7);
            vtWRdB6(2, 4, Integer.valueOf(this.akPTh9t));
            vtWRdB6(2, 5, Integer.valueOf(this.oqgjooY));
            vtWRdB6(1, 9, Boolean.valueOf(this.supclA));
            vtWRdB6(2, 7, lNd998w);
            vtWRdB6(6, 8, lNd998w);
            w7Cnq5.ivfTYNl();
        } catch (Throwable th2) {
            this.zDWsfFRp.ivfTYNl();
            throw th2;
        }
    }

    public static /* synthetic */ void hFmLjv(QeEV5ji qeEV5ji, MHwrO.LNd998w lNd998w) {
        lNd998w.onLoadingChanged(qeEV5ji.dUI84);
        lNd998w.onIsLoadingChanged(qeEV5ji.dUI84);
    }

    public static LksRT6 hdY4U1I(DfHk7 dfHk7) {
        return new LksRT6(0, dfHk7.zDWsfFRp(), dfHk7.eLbhX59K());
    }

    public static boolean mO2eijT(QeEV5ji qeEV5ji) {
        return qeEV5ji.ivfTYNl == 3 && qeEV5ji.q1ORKN && qeEV5ji.uTIfLNK0 == 0;
    }

    public static /* synthetic */ void o2Yc6s8(int i10, MHwrO.N1vNRFSd n1vNRFSd, MHwrO.N1vNRFSd n1vNRFSd2, MHwrO.LNd998w lNd998w) {
        lNd998w.onPositionDiscontinuity(i10);
        lNd998w.onPositionDiscontinuity(n1vNRFSd, n1vNRFSd2, i10);
    }

    public static long t6NhO2(QeEV5ji qeEV5ji) {
        FgkUs1.LNd998w lNd998w = new FgkUs1.LNd998w();
        FgkUs1.AAnYcst aAnYcst = new FgkUs1.AAnYcst();
        qeEV5ji.eszJ2B0a.q1ORKN(qeEV5ji.aXYSYCVY.eszJ2B0a, aAnYcst);
        return qeEV5ji.eLbhX59K == -9223372036854775807L ? qeEV5ji.eszJ2B0a.jAM6dcNA(aAnYcst.gmzPK, lNd998w).osx7Pl0E() : aAnYcst.rJCQt16() + qeEV5ji.eLbhX59K;
    }

    public static int vZ7b2(boolean z10, int i10) {
        return (!z10 || i10 == 1) ? 1 : 2;
    }

    @Override // com.google.android.exoplayer2.MHwrO
    public List aNB31q() {
        kwniG();
        return this.cn2fu;
    }

    @Override // com.google.android.exoplayer2.MHwrO
    public long aXYSYCVY() {
        kwniG();
        if (!qLLw0g()) {
            return ajI4U();
        }
        QeEV5ji qeEV5ji = this.zgyCN88q;
        muq3905x.IMpOqqn.AAnYcst aAnYcst = qeEV5ji.aXYSYCVY;
        qeEV5ji.eszJ2B0a.q1ORKN(aAnYcst.eszJ2B0a, this.uYRSwDm);
        return t3jmd7k.YcaGN.rD35B(this.uYRSwDm.ivfTYNl(aAnYcst.aXYSYCVY, aAnYcst.eLbhX59K));
    }

    public final void aaT6EaG(SurfaceHolder surfaceHolder) {
        this.kOOHmYh = false;
        this.bzHsCEa = surfaceHolder;
        surfaceHolder.addCallback(this.c1pvtY);
        Surface surface = this.bzHsCEa.getSurface();
        if (surface == null || !surface.isValid()) {
            fxjjp3L(0, 0);
        } else {
            Rect surfaceFrame = this.bzHsCEa.getSurfaceFrame();
            fxjjp3L(surfaceFrame.width(), surfaceFrame.height());
        }
    }

    @Override // com.google.android.exoplayer2.MHwrO
    public float akPTh9t() {
        kwniG();
        return this.gbFHS2;
    }

    @Override // com.google.android.exoplayer2.MHwrO
    public int baBvqf() {
        kwniG();
        int iVY04b = vY04b();
        if (iVY04b == -1) {
            return 0;
        }
        return iVY04b;
    }

    public final void bbHLTg0(Ctz0A.N1vNRFSd n1vNRFSd) {
        long jXaBTL6e;
        int i10 = this.egsKh - n1vNRFSd.eLbhX59K;
        this.egsKh = i10;
        boolean z10 = true;
        if (n1vNRFSd.zDWsfFRp) {
            this.ceTXybVl = n1vNRFSd.ivfTYNl;
            this.d3penA = true;
        }
        if (n1vNRFSd.osx7Pl0E) {
            this.f4bPf = n1vNRFSd.dUI84;
        }
        if (i10 == 0) {
            FgkUs1 fgkUs1 = n1vNRFSd.aXYSYCVY.eszJ2B0a;
            if (!this.zgyCN88q.eszJ2B0a.n84TFkA9() && fgkUs1.n84TFkA9()) {
                this.ax4dV = -1;
                this.k1RnCK1W = 0L;
                this.asrpyB = 0;
            }
            if (!fgkUs1.n84TFkA9()) {
                List listF4bPf = ((EzDLb) fgkUs1).f4bPf();
                t3jmd7k.MY3jR.osx7Pl0E(listF4bPf.size() == this.yxejkub.size());
                for (int i11 = 0; i11 < listF4bPf.size(); i11++) {
                    ((N1vNRFSd) this.yxejkub.get(i11)).aXYSYCVY = (FgkUs1) listF4bPf.get(i11);
                }
            }
            long j10 = -9223372036854775807L;
            if (this.d3penA) {
                if (n1vNRFSd.aXYSYCVY.aXYSYCVY.equals(this.zgyCN88q.aXYSYCVY) && n1vNRFSd.aXYSYCVY.zDWsfFRp == this.zgyCN88q.rtsRj) {
                    z10 = false;
                }
                if (z10) {
                    if (fgkUs1.n84TFkA9() || n1vNRFSd.aXYSYCVY.aXYSYCVY.aXYSYCVY()) {
                        jXaBTL6e = n1vNRFSd.aXYSYCVY.zDWsfFRp;
                    } else {
                        QeEV5ji qeEV5ji = n1vNRFSd.aXYSYCVY;
                        jXaBTL6e = xaBTL6e(fgkUs1, qeEV5ji.aXYSYCVY, qeEV5ji.zDWsfFRp);
                    }
                    j10 = jXaBTL6e;
                }
            } else {
                z10 = false;
            }
            long j11 = j10;
            this.d3penA = false;
            gUh8W(n1vNRFSd.aXYSYCVY, 1, this.f4bPf, false, z10, this.ceTXybVl, j11, -1);
        }
    }

    @Override // com.google.android.exoplayer2.MHwrO
    public nr8mxeqi.RkdvoZ bsO5Vo() {
        kwniG();
        return this.oZ7qYn.aXYSYCVY();
    }

    @Override // com.google.android.exoplayer2.MHwrO
    public void bzHsCEa(int i10, long j10) {
        kwniG();
        this.jAM6dcNA.jdF33N();
        FgkUs1 fgkUs1 = this.zgyCN88q.eszJ2B0a;
        if (i10 < 0 || (!fgkUs1.n84TFkA9() && i10 >= fgkUs1.oyaOvpOs())) {
            throw new IDClkQ0(fgkUs1, i10, j10);
        }
        this.egsKh++;
        if (qLLw0g()) {
            t3jmd7k.O5Z56VT6.rjljd6i("ExoPlayerImpl", "seekTo ignored because an ad is playing");
            Ctz0A.N1vNRFSd n1vNRFSd = new Ctz0A.N1vNRFSd(this.zgyCN88q);
            n1vNRFSd.aXYSYCVY(1);
            this.zPJpxWz.eszJ2B0a(n1vNRFSd);
            return;
        }
        int i11 = oZ7qYn() != 1 ? 2 : 1;
        int iBaBvqf = baBvqf();
        QeEV5ji qeEV5jiKHUok5hr = kHUok5hr(this.zgyCN88q.oZ7qYn(i11), fgkUs1, zY0gbzI(fgkUs1, i10, j10));
        this.qLLw0g.cNOKsX(fgkUs1, i10, t3jmd7k.YcaGN.asrpyB(j10));
        gUh8W(qeEV5jiKHUok5hr, 0, 1, true, true, 1, ueK9oLv(qeEV5jiKHUok5hr), iBaBvqf);
    }

    @Override // com.google.android.exoplayer2.MHwrO
    public void c1pvtY(final boolean z10) {
        kwniG();
        if (this.z3luKc != z10) {
            this.z3luKc = z10;
            this.qLLw0g.hFmLjv(z10);
            this.q1ORKN.oZ7qYn(9, new t3jmd7k.NUIvmoc.MY3jR() { // from class: com.google.android.exoplayer2.ZTkvew3
                @Override // t3jmd7k.NUIvmoc.MY3jR
                public final void invoke(Object obj) {
                    ((MHwrO.LNd998w) obj).onShuffleModeEnabledChanged(z10);
                }
            });
            nTsRtF9();
            this.q1ORKN.osx7Pl0E();
        }
    }

    public final void cS1hSU(SurfaceTexture surfaceTexture) {
        Surface surface = new Surface(surfaceTexture);
        hOufK(surface);
        this.gOqrBax = surface;
    }

    @Override // com.google.android.exoplayer2.MHwrO
    public long ceTXybVl() {
        kwniG();
        return t3jmd7k.YcaGN.rD35B(ueK9oLv(this.zgyCN88q));
    }

    public void dQccS3(List list, boolean z10) {
        kwniG();
        rGuJugJ(list, -1, -9223372036854775807L, z10);
    }

    @Override // com.google.android.exoplayer2.MHwrO
    public void dUI84() {
        kwniG();
        boolean zSMxPLer = sMxPLer();
        int iMTWLV = this.eTQUrp.mTWLV(zSMxPLer, 2);
        rJZoEBN(zSMxPLer, iMTWLV, vZ7b2(zSMxPLer, iMTWLV));
        QeEV5ji qeEV5ji = this.zgyCN88q;
        if (qeEV5ji.ivfTYNl != 1) {
            return;
        }
        QeEV5ji qeEV5jiOsx7Pl0E = qeEV5ji.osx7Pl0E(null);
        QeEV5ji qeEV5jiOZ7qYn = qeEV5jiOsx7Pl0E.oZ7qYn(qeEV5jiOsx7Pl0E.eszJ2B0a.n84TFkA9() ? 4 : 2);
        this.egsKh++;
        this.qLLw0g.baBvqf();
        gUh8W(qeEV5jiOZ7qYn, 1, 1, false, false, 5, -9223372036854775807L, -1);
    }

    @Override // com.google.android.exoplayer2.MHwrO
    public void dhljW(MHwrO.LNd998w lNd998w) {
        t3jmd7k.MY3jR.ivfTYNl(lNd998w);
        this.q1ORKN.eLbhX59K(lNd998w);
    }

    @Override // com.google.android.exoplayer2.MHwrO
    public long e13FQ6() {
        kwniG();
        return this.n84TFkA9;
    }

    public final void eGN7m5() {
        int iOZ7qYn = oZ7qYn();
        if (iOZ7qYn != 1) {
            if (iOZ7qYn == 2 || iOZ7qYn == 3) {
                this.wtGiK9b.aXYSYCVY(sMxPLer() && !n40GqHTQ());
                this.jdF33N.aXYSYCVY(sMxPLer());
                return;
            } else if (iOZ7qYn != 4) {
                throw new IllegalStateException();
            }
        }
        this.wtGiK9b.aXYSYCVY(false);
        this.jdF33N.aXYSYCVY(false);
    }

    @Override // com.google.android.exoplayer2.MHwrO
    public long eImdmIyv() {
        kwniG();
        return p497q7.SFMiYa.ANIM_VIEWPAGER_DELAY;
    }

    @Override // com.google.android.exoplayer2.PGzD6265
    public void eLbhX59K(w071tq0.AAnYcst aAnYcst) {
        this.jAM6dcNA.z3luKc(aAnYcst);
    }

    @Override // com.google.android.exoplayer2.MHwrO
    public void eTQUrp(TextureView textureView) {
        kwniG();
        if (textureView == null || textureView != this.wZvYQ) {
            return;
        }
        ksKCnVS();
    }

    @Override // com.google.android.exoplayer2.MHwrO
    public int fk0tr() {
        kwniG();
        return this.fk0tr;
    }

    public final void fxjjp3L(final int i10, final int i11) {
        if (i10 == this.htsFy && i11 == this.dhljW) {
            return;
        }
        this.htsFy = i10;
        this.dhljW = i11;
        this.q1ORKN.qLLw0g(24, new t3jmd7k.NUIvmoc.MY3jR() { // from class: com.google.android.exoplayer2.ECK8f
            @Override // t3jmd7k.NUIvmoc.MY3jR
            public final void invoke(Object obj) {
                ((MHwrO.LNd998w) obj).onSurfaceSizeChanged(i10, i11);
            }
        });
    }

    @Override // com.google.android.exoplayer2.MHwrO
    public void gOqrBax(TextureView textureView) {
        kwniG();
        if (textureView == null) {
            ksKCnVS();
            return;
        }
        lRish();
        this.wZvYQ = textureView;
        if (textureView.getSurfaceTextureListener() != null) {
            t3jmd7k.O5Z56VT6.rjljd6i("ExoPlayerImpl", "Replacing existing SurfaceTextureListener.");
        }
        textureView.setSurfaceTextureListener(this.c1pvtY);
        SurfaceTexture surfaceTexture = textureView.isAvailable() ? textureView.getSurfaceTexture() : null;
        if (surfaceTexture == null) {
            hOufK(null);
            fxjjp3L(0, 0);
        } else {
            cS1hSU(surfaceTexture);
            fxjjp3L(textureView.getWidth(), textureView.getHeight());
        }
    }

    public final void gUh8W(final QeEV5ji qeEV5ji, final int i10, final int i11, boolean z10, boolean z11, final int i12, long j10, int i13) {
        QeEV5ji qeEV5ji2 = this.zgyCN88q;
        this.zgyCN88q = qeEV5ji;
        Pair pairPRC4y = pRC4y(qeEV5ji, qeEV5ji2, z11, i12, !qeEV5ji2.eszJ2B0a.equals(qeEV5ji.eszJ2B0a));
        boolean zBooleanValue = ((Boolean) pairPRC4y.first).booleanValue();
        final int iIntValue = ((Integer) pairPRC4y.second).intValue();
        FOuNY fOuNYHykDcAq = this.fIz14cTt;
        final HUx1xD hUx1xD = null;
        if (zBooleanValue) {
            if (!qeEV5ji.eszJ2B0a.n84TFkA9()) {
                hUx1xD = qeEV5ji.eszJ2B0a.jAM6dcNA(qeEV5ji.eszJ2B0a.q1ORKN(qeEV5ji.aXYSYCVY.eszJ2B0a, this.uYRSwDm).gmzPK, this.eszJ2B0a).gmzPK;
            }
            this.pGHyP = FOuNY.gWHlGdCk;
        }
        if (zBooleanValue || !qeEV5ji2.zPJpxWz.equals(qeEV5ji.zPJpxWz)) {
            this.pGHyP = this.pGHyP.aXYSYCVY().f4bPf(qeEV5ji.zPJpxWz).z3luKc();
            fOuNYHykDcAq = hykDcAq();
        }
        boolean zEquals = fOuNYHykDcAq.equals(this.fIz14cTt);
        this.fIz14cTt = fOuNYHykDcAq;
        boolean z12 = qeEV5ji2.q1ORKN != qeEV5ji.q1ORKN;
        boolean z13 = qeEV5ji2.ivfTYNl != qeEV5ji.ivfTYNl;
        if (z13 || z12) {
            eGN7m5();
        }
        boolean z14 = qeEV5ji2.dUI84;
        boolean z15 = qeEV5ji.dUI84;
        boolean z16 = z14 != z15;
        if (z16) {
            kYt7w(z15);
        }
        if (!qeEV5ji2.eszJ2B0a.equals(qeEV5ji.eszJ2B0a)) {
            this.q1ORKN.oZ7qYn(0, new t3jmd7k.NUIvmoc.MY3jR() { // from class: com.google.android.exoplayer2.ZnYtB8l
                @Override // t3jmd7k.NUIvmoc.MY3jR
                public final void invoke(Object obj) {
                    MHwrO.LNd998w lNd998w = (MHwrO.LNd998w) obj;
                    lNd998w.onTimelineChanged(qeEV5ji.eszJ2B0a, i10);
                }
            });
        }
        if (z11) {
            final MHwrO.N1vNRFSd n1vNRFSdPYrsb = pYrsb(i12, qeEV5ji2, i13);
            final MHwrO.N1vNRFSd n1vNRFSdP5ixf7A = p5ixf7A(j10);
            this.q1ORKN.oZ7qYn(11, new t3jmd7k.NUIvmoc.MY3jR() { // from class: com.google.android.exoplayer2.IJQvNt
                @Override // t3jmd7k.NUIvmoc.MY3jR
                public final void invoke(Object obj) {
                    D4KLUvX.o2Yc6s8(i12, n1vNRFSdPYrsb, n1vNRFSdP5ixf7A, (MHwrO.LNd998w) obj);
                }
            });
        }
        if (zBooleanValue) {
            this.q1ORKN.oZ7qYn(1, new t3jmd7k.NUIvmoc.MY3jR() { // from class: com.google.android.exoplayer2.RNKsLmd
                @Override // t3jmd7k.NUIvmoc.MY3jR
                public final void invoke(Object obj) {
                    ((MHwrO.LNd998w) obj).onMediaItemTransition(hUx1xD, iIntValue);
                }
            });
        }
        if (qeEV5ji2.osx7Pl0E != qeEV5ji.osx7Pl0E) {
            this.q1ORKN.oZ7qYn(10, new t3jmd7k.NUIvmoc.MY3jR() { // from class: com.google.android.exoplayer2.I1KGSb0S
                @Override // t3jmd7k.NUIvmoc.MY3jR
                public final void invoke(Object obj) {
                    ((MHwrO.LNd998w) obj).onPlayerErrorChanged(qeEV5ji.osx7Pl0E);
                }
            });
            if (qeEV5ji.osx7Pl0E != null) {
                this.q1ORKN.oZ7qYn(10, new t3jmd7k.NUIvmoc.MY3jR() { // from class: com.google.android.exoplayer2.UjGBKKw
                    @Override // t3jmd7k.NUIvmoc.MY3jR
                    public final void invoke(Object obj) {
                        ((MHwrO.LNd998w) obj).onPlayerError(qeEV5ji.osx7Pl0E);
                    }
                });
            }
        }
        nr8mxeqi.PGzD6265 pGzD6265 = qeEV5ji2.rjljd6i;
        nr8mxeqi.PGzD6265 pGzD6266 = qeEV5ji.rjljd6i;
        if (pGzD6265 != pGzD6266) {
            this.oZ7qYn.osx7Pl0E(pGzD6266.ivfTYNl);
            final nr8mxeqi.JmXmcSi jmXmcSi = new nr8mxeqi.JmXmcSi(qeEV5ji.rjljd6i.eLbhX59K);
            this.q1ORKN.oZ7qYn(2, new t3jmd7k.NUIvmoc.MY3jR() { // from class: com.google.android.exoplayer2.QChIE25g
                @Override // t3jmd7k.NUIvmoc.MY3jR
                public final void invoke(Object obj) {
                    MHwrO.LNd998w lNd998w = (MHwrO.LNd998w) obj;
                    lNd998w.onTracksChanged(qeEV5ji.oZ7qYn, jmXmcSi);
                }
            });
            this.q1ORKN.oZ7qYn(2, new t3jmd7k.NUIvmoc.MY3jR() { // from class: com.google.android.exoplayer2.UvR31Td
                @Override // t3jmd7k.NUIvmoc.MY3jR
                public final void invoke(Object obj) {
                    ((MHwrO.LNd998w) obj).onTracksInfoChanged(qeEV5ji.rjljd6i.zDWsfFRp);
                }
            });
        }
        if (!zEquals) {
            final FOuNY fOuNY = this.fIz14cTt;
            this.q1ORKN.oZ7qYn(14, new t3jmd7k.NUIvmoc.MY3jR() { // from class: com.google.android.exoplayer2.O0DWnU
                @Override // t3jmd7k.NUIvmoc.MY3jR
                public final void invoke(Object obj) {
                    ((MHwrO.LNd998w) obj).onMediaMetadataChanged(fOuNY);
                }
            });
        }
        if (z16) {
            this.q1ORKN.oZ7qYn(3, new t3jmd7k.NUIvmoc.MY3jR() { // from class: com.google.android.exoplayer2.QLaNltKD
                @Override // t3jmd7k.NUIvmoc.MY3jR
                public final void invoke(Object obj) {
                    D4KLUvX.hFmLjv(qeEV5ji, (MHwrO.LNd998w) obj);
                }
            });
        }
        if (z13 || z12) {
            this.q1ORKN.oZ7qYn(-1, new t3jmd7k.NUIvmoc.MY3jR() { // from class: com.google.android.exoplayer2.YcaGN
                @Override // t3jmd7k.NUIvmoc.MY3jR
                public final void invoke(Object obj) {
                    QeEV5ji qeEV5ji3 = qeEV5ji;
                    ((MHwrO.LNd998w) obj).onPlayerStateChanged(qeEV5ji3.q1ORKN, qeEV5ji3.ivfTYNl);
                }
            });
        }
        if (z13) {
            this.q1ORKN.oZ7qYn(4, new t3jmd7k.NUIvmoc.MY3jR() { // from class: com.google.android.exoplayer2.DrXCNOo9
                @Override // t3jmd7k.NUIvmoc.MY3jR
                public final void invoke(Object obj) {
                    ((MHwrO.LNd998w) obj).onPlaybackStateChanged(qeEV5ji.ivfTYNl);
                }
            });
        }
        if (z12) {
            this.q1ORKN.oZ7qYn(5, new t3jmd7k.NUIvmoc.MY3jR() { // from class: com.google.android.exoplayer2.B7egvu
                @Override // t3jmd7k.NUIvmoc.MY3jR
                public final void invoke(Object obj) {
                    MHwrO.LNd998w lNd998w = (MHwrO.LNd998w) obj;
                    lNd998w.onPlayWhenReadyChanged(qeEV5ji.q1ORKN, i11);
                }
            });
        }
        if (qeEV5ji2.uTIfLNK0 != qeEV5ji.uTIfLNK0) {
            this.q1ORKN.oZ7qYn(6, new t3jmd7k.NUIvmoc.MY3jR() { // from class: com.google.android.exoplayer2.Db8eU7XV
                @Override // t3jmd7k.NUIvmoc.MY3jR
                public final void invoke(Object obj) {
                    ((MHwrO.LNd998w) obj).onPlaybackSuppressionReasonChanged(qeEV5ji.uTIfLNK0);
                }
            });
        }
        if (mO2eijT(qeEV5ji2) != mO2eijT(qeEV5ji)) {
            this.q1ORKN.oZ7qYn(7, new t3jmd7k.NUIvmoc.MY3jR() { // from class: com.google.android.exoplayer2.TPlO3
                @Override // t3jmd7k.NUIvmoc.MY3jR
                public final void invoke(Object obj) {
                    ((MHwrO.LNd998w) obj).onIsPlayingChanged(D4KLUvX.mO2eijT(qeEV5ji));
                }
            });
        }
        if (!qeEV5ji2.uYRSwDm.equals(qeEV5ji.uYRSwDm)) {
            this.q1ORKN.oZ7qYn(12, new t3jmd7k.NUIvmoc.MY3jR() { // from class: com.google.android.exoplayer2.Q5YIo
                @Override // t3jmd7k.NUIvmoc.MY3jR
                public final void invoke(Object obj) {
                    ((MHwrO.LNd998w) obj).onPlaybackParametersChanged(qeEV5ji.uYRSwDm);
                }
            });
        }
        if (z10) {
            this.q1ORKN.oZ7qYn(-1, new t3jmd7k.NUIvmoc.MY3jR() { // from class: com.google.android.exoplayer2.CuakH3s9
                @Override // t3jmd7k.NUIvmoc.MY3jR
                public final void invoke(Object obj) {
                    ((MHwrO.LNd998w) obj).onSeekProcessed();
                }
            });
        }
        nTsRtF9();
        this.q1ORKN.osx7Pl0E();
        if (qeEV5ji2.yxejkub != qeEV5ji.yxejkub) {
            Iterator it2 = this.uTIfLNK0.iterator();
            while (it2.hasNext()) {
                ((PGzD6265.MY3jR) it2.next()).wtGiK9b(qeEV5ji.yxejkub);
            }
        }
        if (qeEV5ji2.mTWLV != qeEV5ji.mTWLV) {
            Iterator it3 = this.uTIfLNK0.iterator();
            while (it3.hasNext()) {
                ((PGzD6265.MY3jR) it3.next()).oyaOvpOs(qeEV5ji.mTWLV);
            }
        }
    }

    @Override // com.google.android.exoplayer2.PGzD6265
    public ANdw3bYe gbFHS2(ANdw3bYe.AAnYcst aAnYcst) {
        kwniG();
        return mdZSo(aAnYcst);
    }

    @Override // com.google.android.exoplayer2.MHwrO
    public Looper hOK23P5() {
        return this.rtsRj;
    }

    public final void hOufK(Object obj) {
        boolean z10;
        ArrayList arrayList = new ArrayList();
        LV4CzgpJ[] lV4CzgpJArr = this.dUI84;
        int length = lV4CzgpJArr.length;
        int i10 = 0;
        while (true) {
            z10 = true;
            if (i10 >= length) {
                break;
            }
            LV4CzgpJ lV4CzgpJ = lV4CzgpJArr[i10];
            if (lV4CzgpJ.rjljd6i() == 2) {
                arrayList.add(mdZSo(lV4CzgpJ).rJCQt16(1).yxejkub(obj).q1ORKN());
            }
            i10++;
        }
        Object obj2 = this.yiLiUsMh;
        if (obj2 == null || obj2 == obj) {
            z10 = false;
        } else {
            try {
                Iterator it2 = arrayList.iterator();
                while (it2.hasNext()) {
                    ((ANdw3bYe) it2.next()).eszJ2B0a(this.gA0EO);
                }
            } catch (InterruptedException unused) {
                Thread.currentThread().interrupt();
            } catch (TimeoutException unused2) {
            }
            z10 = false;
            Object obj3 = this.yiLiUsMh;
            Surface surface = this.gOqrBax;
            if (obj3 == surface) {
                surface.release();
                this.gOqrBax = null;
            }
        }
        this.yiLiUsMh = obj;
        if (z10) {
            lJEvO(false, IMpOqqn.createForUnexpected(new MCUSO(3), 1003));
        }
    }

    @Override // com.google.android.exoplayer2.MHwrO
    /* JADX INFO: renamed from: hk3cm, reason: merged with bridge method [inline-methods] */
    public IMpOqqn rJCQt16() {
        kwniG();
        return this.zgyCN88q.osx7Pl0E;
    }

    @Override // com.google.android.exoplayer2.MHwrO
    public long htsFy() {
        kwniG();
        if (!qLLw0g()) {
            return ceTXybVl();
        }
        QeEV5ji qeEV5ji = this.zgyCN88q;
        qeEV5ji.eszJ2B0a.q1ORKN(qeEV5ji.aXYSYCVY.eszJ2B0a, this.uYRSwDm);
        QeEV5ji qeEV5ji2 = this.zgyCN88q;
        return qeEV5ji2.eLbhX59K == -9223372036854775807L ? qeEV5ji2.eszJ2B0a.jAM6dcNA(baBvqf(), this.eszJ2B0a).ivfTYNl() : this.uYRSwDm.mTWLV() + t3jmd7k.YcaGN.rD35B(this.zgyCN88q.eLbhX59K);
    }

    public final FOuNY hykDcAq() {
        FgkUs1 fgkUs1RrOpSI = rrOpSI();
        if (fgkUs1RrOpSI.n84TFkA9()) {
            return this.pGHyP;
        }
        return this.pGHyP.aXYSYCVY().ceTXybVl(fgkUs1RrOpSI.jAM6dcNA(baBvqf(), this.eszJ2B0a).gmzPK.xINpNt2d).z3luKc();
    }

    public final Pair i8UtiT(FgkUs1 fgkUs1, FgkUs1 fgkUs2) {
        long jHtsFy = htsFy();
        if (fgkUs1.n84TFkA9() || fgkUs2.n84TFkA9()) {
            boolean z10 = !fgkUs1.n84TFkA9() && fgkUs2.n84TFkA9();
            int iVY04b = z10 ? -1 : vY04b();
            if (z10) {
                jHtsFy = -9223372036854775807L;
            }
            return zY0gbzI(fgkUs2, iVY04b, jHtsFy);
        }
        Pair pairUYRSwDm = fgkUs1.uYRSwDm(this.eszJ2B0a, this.uYRSwDm, baBvqf(), t3jmd7k.YcaGN.asrpyB(jHtsFy));
        Object obj = ((Pair) t3jmd7k.YcaGN.zPJpxWz(pairUYRSwDm)).first;
        if (fgkUs2.osx7Pl0E(obj) != -1) {
            return pairUYRSwDm;
        }
        Object objK1RnCK1W = Ctz0A.k1RnCK1W(this.eszJ2B0a, this.uYRSwDm, this.fk0tr, this.z3luKc, obj, fgkUs1, fgkUs2);
        if (objK1RnCK1W == null) {
            return zY0gbzI(fgkUs2, -1, -9223372036854775807L);
        }
        fgkUs2.q1ORKN(objK1RnCK1W, this.uYRSwDm);
        int i10 = this.uYRSwDm.gmzPK;
        return zY0gbzI(fgkUs2, i10, fgkUs2.jAM6dcNA(i10, this.eszJ2B0a).ivfTYNl());
    }

    public final List iH2Sq1o7(int i10, List list) {
        ArrayList arrayList = new ArrayList();
        for (int i11 = 0; i11 < list.size(); i11++) {
            B7jyquGm.RFQ3AA8 rfq3aa8 = new B7jyquGm.RFQ3AA8((muq3905x.IMpOqqn) list.get(i11), this.mTWLV);
            arrayList.add(rfq3aa8);
            this.yxejkub.add(i11 + i10, new N1vNRFSd(rfq3aa8.aXYSYCVY, rfq3aa8.eszJ2B0a.f4bPf()));
        }
        this.sgXstV = this.sgXstV.dUI84(i10, arrayList.size());
        return arrayList;
    }

    @Override // com.google.android.exoplayer2.MHwrO
    public void ivfTYNl(Xad7syi xad7syi) {
        kwniG();
        if (xad7syi == null) {
            xad7syi = Xad7syi.zYD7SXW6;
        }
        if (this.zgyCN88q.uYRSwDm.equals(xad7syi)) {
            return;
        }
        QeEV5ji qeEV5jiDUI84 = this.zgyCN88q.dUI84(xad7syi);
        this.egsKh++;
        this.qLLw0g.pwNLHN6(xad7syi);
        gUh8W(qeEV5jiDUI84, 0, 1, false, false, 5, -9223372036854775807L, -1);
    }

    public void jAMNa31d(PGzD6265.MY3jR mY3jR) {
        this.uTIfLNK0.add(mY3jR);
    }

    @Override // com.google.android.exoplayer2.MHwrO
    public MHwrO.AAnYcst jNLC3lHE() {
        kwniG();
        return this.aNB31q;
    }

    public final QeEV5ji kHUok5hr(QeEV5ji qeEV5ji, FgkUs1 fgkUs1, Pair pair) {
        t3jmd7k.MY3jR.eszJ2B0a(fgkUs1.n84TFkA9() || pair != null);
        FgkUs1 fgkUs2 = qeEV5ji.eszJ2B0a;
        QeEV5ji qeEV5jiZPJpxWz = qeEV5ji.zPJpxWz(fgkUs1);
        if (fgkUs1.n84TFkA9()) {
            muq3905x.IMpOqqn.AAnYcst aAnYcstQ1ORKN = QeEV5ji.q1ORKN();
            long jAsrpyB = t3jmd7k.YcaGN.asrpyB(this.k1RnCK1W);
            QeEV5ji qeEV5jiAXYSYCVY = qeEV5jiZPJpxWz.eLbhX59K(aAnYcstQ1ORKN, jAsrpyB, jAsrpyB, jAsrpyB, 0L, muq3905x.Db8eU7XV.zYD7SXW6, this.aXYSYCVY, com.google.common.collect.UhFXwfhx.of()).aXYSYCVY(aAnYcstQ1ORKN);
            qeEV5jiAXYSYCVY.rJCQt16 = qeEV5jiAXYSYCVY.rtsRj;
            return qeEV5jiAXYSYCVY;
        }
        Object obj = qeEV5jiZPJpxWz.aXYSYCVY.eszJ2B0a;
        boolean zEquals = obj.equals(((Pair) t3jmd7k.YcaGN.zPJpxWz(pair)).first);
        muq3905x.IMpOqqn.AAnYcst aAnYcst = !zEquals ? new muq3905x.IMpOqqn.AAnYcst(pair.first) : qeEV5jiZPJpxWz.aXYSYCVY;
        long jLongValue = ((Long) pair.second).longValue();
        long jAsrpyB2 = t3jmd7k.YcaGN.asrpyB(htsFy());
        if (!fgkUs2.n84TFkA9()) {
            jAsrpyB2 -= fgkUs2.q1ORKN(obj, this.uYRSwDm).rJCQt16();
        }
        if (!zEquals || jLongValue < jAsrpyB2) {
            muq3905x.IMpOqqn.AAnYcst aAnYcst2 = aAnYcst;
            t3jmd7k.MY3jR.osx7Pl0E(!aAnYcst2.aXYSYCVY());
            QeEV5ji qeEV5jiAXYSYCVY2 = qeEV5jiZPJpxWz.eLbhX59K(aAnYcst2, jLongValue, jLongValue, jLongValue, 0L, !zEquals ? muq3905x.Db8eU7XV.zYD7SXW6 : qeEV5jiZPJpxWz.oZ7qYn, !zEquals ? this.aXYSYCVY : qeEV5jiZPJpxWz.rjljd6i, !zEquals ? com.google.common.collect.UhFXwfhx.of() : qeEV5jiZPJpxWz.zPJpxWz).aXYSYCVY(aAnYcst2);
            qeEV5jiAXYSYCVY2.rJCQt16 = jLongValue;
            return qeEV5jiAXYSYCVY2;
        }
        if (jLongValue != jAsrpyB2) {
            muq3905x.IMpOqqn.AAnYcst aAnYcst3 = aAnYcst;
            t3jmd7k.MY3jR.osx7Pl0E(!aAnYcst3.aXYSYCVY());
            long jMax = Math.max(0L, qeEV5jiZPJpxWz.jAM6dcNA - (jLongValue - jAsrpyB2));
            long j10 = qeEV5jiZPJpxWz.rJCQt16;
            if (qeEV5jiZPJpxWz.qLLw0g.equals(qeEV5jiZPJpxWz.aXYSYCVY)) {
                j10 = jLongValue + jMax;
            }
            QeEV5ji qeEV5jiELbhX59K = qeEV5jiZPJpxWz.eLbhX59K(aAnYcst3, jLongValue, jLongValue, jLongValue, jMax, qeEV5jiZPJpxWz.oZ7qYn, qeEV5jiZPJpxWz.rjljd6i, qeEV5jiZPJpxWz.zPJpxWz);
            qeEV5jiELbhX59K.rJCQt16 = j10;
            return qeEV5jiELbhX59K;
        }
        int iOsx7Pl0E = fgkUs1.osx7Pl0E(qeEV5jiZPJpxWz.qLLw0g.eszJ2B0a);
        if (iOsx7Pl0E != -1 && fgkUs1.zPJpxWz(iOsx7Pl0E, this.uYRSwDm).gmzPK == fgkUs1.q1ORKN(aAnYcst.eszJ2B0a, this.uYRSwDm).gmzPK) {
            return qeEV5jiZPJpxWz;
        }
        fgkUs1.q1ORKN(aAnYcst.eszJ2B0a, this.uYRSwDm);
        long jIvfTYNl = aAnYcst.aXYSYCVY() ? this.uYRSwDm.ivfTYNl(aAnYcst.aXYSYCVY, aAnYcst.eLbhX59K) : this.uYRSwDm.zYD7SXW6;
        muq3905x.IMpOqqn.AAnYcst aAnYcst4 = aAnYcst;
        QeEV5ji qeEV5jiAXYSYCVY3 = qeEV5jiZPJpxWz.eLbhX59K(aAnYcst4, qeEV5jiZPJpxWz.rtsRj, qeEV5jiZPJpxWz.rtsRj, qeEV5jiZPJpxWz.zDWsfFRp, jIvfTYNl - qeEV5jiZPJpxWz.rtsRj, qeEV5jiZPJpxWz.oZ7qYn, qeEV5jiZPJpxWz.rjljd6i, qeEV5jiZPJpxWz.zPJpxWz).aXYSYCVY(aAnYcst4);
        qeEV5jiAXYSYCVY3.rJCQt16 = jIvfTYNl;
        return qeEV5jiAXYSYCVY3;
    }

    public void ksKCnVS() {
        kwniG();
        lRish();
        hOufK(null);
        fxjjp3L(0, 0);
    }

    public final void kwniG() {
        this.zDWsfFRp.aXYSYCVY();
        if (Thread.currentThread() != hOK23P5().getThread()) {
            String strMK94T = t3jmd7k.YcaGN.mK94T("Player is accessed on the wrong thread.\nCurrent thread: '%s'\nExpected thread: '%s'\nSee https://exoplayer.dev/issues/player-accessed-on-wrong-thread", Thread.currentThread().getName(), hOK23P5().getThread().getName());
            if (this.qCP0O) {
                throw new IllegalStateException(strMK94T);
            }
            t3jmd7k.O5Z56VT6.zPJpxWz("ExoPlayerImpl", strMK94T, this.e13FQ6 ? null : new IllegalStateException());
            this.e13FQ6 = true;
        }
    }

    public final QeEV5ji lAA5v0F(int i10, int i11) {
        t3jmd7k.MY3jR.eszJ2B0a(i10 >= 0 && i11 >= i10 && i11 <= this.yxejkub.size());
        int iBaBvqf = baBvqf();
        FgkUs1 fgkUs1RrOpSI = rrOpSI();
        int size = this.yxejkub.size();
        this.egsKh++;
        lLajV96G(i10, i11);
        FgkUs1 fgkUs1Q621agW = q621agW();
        QeEV5ji qeEV5jiKHUok5hr = kHUok5hr(this.zgyCN88q, fgkUs1Q621agW, i8UtiT(fgkUs1RrOpSI, fgkUs1Q621agW));
        int i12 = qeEV5jiKHUok5hr.ivfTYNl;
        if (i12 != 1 && i12 != 4 && i10 < i11 && i11 == size && iBaBvqf >= qeEV5jiKHUok5hr.eszJ2B0a.oyaOvpOs()) {
            qeEV5jiKHUok5hr = qeEV5jiKHUok5hr.oZ7qYn(4);
        }
        this.qLLw0g.cn2fu(i10, i11, this.sgXstV);
        return qeEV5jiKHUok5hr;
    }

    public final void lJEvO(boolean z10, IMpOqqn iMpOqqn) {
        QeEV5ji qeEV5jiAXYSYCVY;
        if (z10) {
            qeEV5jiAXYSYCVY = lAA5v0F(0, this.yxejkub.size()).osx7Pl0E(null);
        } else {
            QeEV5ji qeEV5ji = this.zgyCN88q;
            qeEV5jiAXYSYCVY = qeEV5ji.aXYSYCVY(qeEV5ji.aXYSYCVY);
            qeEV5jiAXYSYCVY.rJCQt16 = qeEV5jiAXYSYCVY.rtsRj;
            qeEV5jiAXYSYCVY.jAM6dcNA = 0L;
        }
        QeEV5ji qeEV5jiOZ7qYn = qeEV5jiAXYSYCVY.oZ7qYn(1);
        if (iMpOqqn != null) {
            qeEV5jiOZ7qYn = qeEV5jiOZ7qYn.osx7Pl0E(iMpOqqn);
        }
        QeEV5ji qeEV5ji2 = qeEV5jiOZ7qYn;
        this.egsKh++;
        this.qLLw0g.g6RGH0();
        gUh8W(qeEV5ji2, 0, 1, false, qeEV5ji2.eszJ2B0a.n84TFkA9() && !this.zgyCN88q.eszJ2B0a.n84TFkA9(), 4, ueK9oLv(qeEV5ji2), -1);
    }

    public final void lLajV96G(int i10, int i11) {
        for (int i12 = i11 - 1; i12 >= i10; i12--) {
            this.yxejkub.remove(i12);
        }
        this.sgXstV = this.sgXstV.osx7Pl0E(i10, i11);
    }

    public final void lRish() {
        if (this.jNLC3lHE != null) {
            mdZSo(this.eImdmIyv).rJCQt16(ModuleDescriptor.MODULE_VERSION).yxejkub(null).q1ORKN();
            this.jNLC3lHE.dUI84(this.c1pvtY);
            this.jNLC3lHE = null;
        }
        TextureView textureView = this.wZvYQ;
        if (textureView != null) {
            if (textureView.getSurfaceTextureListener() != this.c1pvtY) {
                t3jmd7k.O5Z56VT6.rjljd6i("ExoPlayerImpl", "SurfaceTextureListener already unset or replaced.");
            } else {
                this.wZvYQ.setSurfaceTextureListener(null);
            }
            this.wZvYQ = null;
        }
        SurfaceHolder surfaceHolder = this.bzHsCEa;
        if (surfaceHolder != null) {
            surfaceHolder.removeCallback(this.c1pvtY);
            this.bzHsCEa = null;
        }
    }

    @Override // com.google.android.exoplayer2.MHwrO
    public Kb9URZ m7KrVcu() {
        kwniG();
        return this.zgyCN88q.rjljd6i.zDWsfFRp;
    }

    public void m8rcW6(SurfaceHolder surfaceHolder) {
        kwniG();
        if (surfaceHolder == null) {
            ksKCnVS();
            return;
        }
        lRish();
        this.kOOHmYh = true;
        this.bzHsCEa = surfaceHolder;
        surfaceHolder.addCallback(this.c1pvtY);
        Surface surface = surfaceHolder.getSurface();
        if (surface == null || !surface.isValid()) {
            hOufK(null);
            fxjjp3L(0, 0);
        } else {
            hOufK(surface);
            Rect surfaceFrame = surfaceHolder.getSurfaceFrame();
            fxjjp3L(surfaceFrame.width(), surfaceFrame.height());
        }
    }

    @Override // com.google.android.exoplayer2.MHwrO
    public int mK94T() {
        kwniG();
        if (this.zgyCN88q.eszJ2B0a.n84TFkA9()) {
            return this.asrpyB;
        }
        QeEV5ji qeEV5ji = this.zgyCN88q;
        return qeEV5ji.eszJ2B0a.osx7Pl0E(qeEV5ji.aXYSYCVY.eszJ2B0a);
    }

    @Override // com.google.android.exoplayer2.MHwrO
    public void mTWLV(int i10, int i11) {
        kwniG();
        QeEV5ji qeEV5jiLAA5v0F = lAA5v0F(i10, Math.min(i11, this.yxejkub.size()));
        gUh8W(qeEV5jiLAA5v0F, 0, 1, false, !qeEV5jiLAA5v0F.aXYSYCVY.eszJ2B0a.equals(this.zgyCN88q.aXYSYCVY.eszJ2B0a), 4, ueK9oLv(qeEV5jiLAA5v0F), -1);
    }

    public final ANdw3bYe mdZSo(ANdw3bYe.AAnYcst aAnYcst) {
        int iVY04b = vY04b();
        Ctz0A ctz0A = this.qLLw0g;
        FgkUs1 fgkUs1 = this.zgyCN88q.eszJ2B0a;
        if (iVY04b == -1) {
            iVY04b = 0;
        }
        return new ANdw3bYe(ctz0A, aAnYcst, fgkUs1, iVY04b, this.sMxPLer, ctz0A.mK94T());
    }

    public boolean n40GqHTQ() {
        kwniG();
        return this.zgyCN88q.mTWLV;
    }

    @Override // com.google.android.exoplayer2.MHwrO
    public void n84TFkA9(final nr8mxeqi.RkdvoZ rkdvoZ) {
        kwniG();
        if (!this.oZ7qYn.ivfTYNl() || rkdvoZ.equals(this.oZ7qYn.aXYSYCVY())) {
            return;
        }
        this.oZ7qYn.oZ7qYn(rkdvoZ);
        this.q1ORKN.qLLw0g(19, new t3jmd7k.NUIvmoc.MY3jR() { // from class: com.google.android.exoplayer2.VX4rr
            @Override // t3jmd7k.NUIvmoc.MY3jR
            public final void invoke(Object obj) {
                ((MHwrO.LNd998w) obj).onTrackSelectionParametersChanged(rkdvoZ);
            }
        });
    }

    public final void nTsRtF9() {
        MHwrO.AAnYcst aAnYcst = this.aNB31q;
        MHwrO.AAnYcst aAnYcstGA0EO = t3jmd7k.YcaGN.gA0EO(this.osx7Pl0E, this.eLbhX59K);
        this.aNB31q = aAnYcstGA0EO;
        if (aAnYcstGA0EO.equals(aAnYcst)) {
            return;
        }
        this.q1ORKN.oZ7qYn(13, new t3jmd7k.NUIvmoc.MY3jR() { // from class: com.google.android.exoplayer2.AL02fFI
            @Override // t3jmd7k.NUIvmoc.MY3jR
            public final void invoke(Object obj) {
                ((MHwrO.LNd998w) obj).onAvailableCommandsChanged(this.eszJ2B0a.aNB31q);
            }
        });
    }

    @Override // com.google.android.exoplayer2.MHwrO
    public int nyeBEo() {
        kwniG();
        if (qLLw0g()) {
            return this.zgyCN88q.aXYSYCVY.eLbhX59K;
        }
        return -1;
    }

    @Override // com.google.android.exoplayer2.MHwrO
    public void oFBLnx7(SurfaceView surfaceView) {
        kwniG();
        vBYu1(surfaceView == null ? null : surfaceView.getHolder());
    }

    @Override // com.google.android.exoplayer2.MHwrO
    public int oZ7qYn() {
        kwniG();
        return this.zgyCN88q.ivfTYNl;
    }

    @Override // com.google.android.exoplayer2.MHwrO
    public Xad7syi osx7Pl0E() {
        kwniG();
        return this.zgyCN88q.uYRSwDm;
    }

    public final MHwrO.N1vNRFSd p5ixf7A(long j10) {
        Object obj;
        int iOsx7Pl0E;
        HUx1xD hUx1xD;
        Object obj2;
        int iBaBvqf = baBvqf();
        if (this.zgyCN88q.eszJ2B0a.n84TFkA9()) {
            obj = null;
            iOsx7Pl0E = -1;
            hUx1xD = null;
            obj2 = null;
        } else {
            QeEV5ji qeEV5ji = this.zgyCN88q;
            Object obj3 = qeEV5ji.aXYSYCVY.eszJ2B0a;
            qeEV5ji.eszJ2B0a.q1ORKN(obj3, this.uYRSwDm);
            iOsx7Pl0E = this.zgyCN88q.eszJ2B0a.osx7Pl0E(obj3);
            obj2 = obj3;
            obj = this.zgyCN88q.eszJ2B0a.jAM6dcNA(iBaBvqf, this.eszJ2B0a).njNibPNp;
            hUx1xD = this.eszJ2B0a.gmzPK;
        }
        int i10 = iOsx7Pl0E;
        long jRD35B = t3jmd7k.YcaGN.rD35B(j10);
        long jRD35B2 = this.zgyCN88q.aXYSYCVY.aXYSYCVY() ? t3jmd7k.YcaGN.rD35B(t6NhO2(this.zgyCN88q)) : jRD35B;
        muq3905x.IMpOqqn.AAnYcst aAnYcst = this.zgyCN88q.aXYSYCVY;
        return new MHwrO.N1vNRFSd(obj, iBaBvqf, hUx1xD, obj2, i10, jRD35B, jRD35B2, aAnYcst.aXYSYCVY, aAnYcst.eLbhX59K);
    }

    public final Pair pRC4y(QeEV5ji qeEV5ji, QeEV5ji qeEV5ji2, boolean z10, int i10, boolean z11) {
        FgkUs1 fgkUs1 = qeEV5ji2.eszJ2B0a;
        FgkUs1 fgkUs2 = qeEV5ji.eszJ2B0a;
        if (fgkUs2.n84TFkA9() && fgkUs1.n84TFkA9()) {
            return new Pair(Boolean.FALSE, -1);
        }
        int i11 = 3;
        if (fgkUs2.n84TFkA9() != fgkUs1.n84TFkA9()) {
            return new Pair(Boolean.TRUE, 3);
        }
        if (fgkUs1.jAM6dcNA(fgkUs1.q1ORKN(qeEV5ji2.aXYSYCVY.eszJ2B0a, this.uYRSwDm).gmzPK, this.eszJ2B0a).njNibPNp.equals(fgkUs2.jAM6dcNA(fgkUs2.q1ORKN(qeEV5ji.aXYSYCVY.eszJ2B0a, this.uYRSwDm).gmzPK, this.eszJ2B0a).njNibPNp)) {
            return (z10 && i10 == 0 && qeEV5ji2.aXYSYCVY.zDWsfFRp < qeEV5ji.aXYSYCVY.zDWsfFRp) ? new Pair(Boolean.TRUE, 0) : new Pair(Boolean.FALSE, -1);
        }
        if (z10 && i10 == 0) {
            i11 = 1;
        } else if (z10 && i10 == 1) {
            i11 = 2;
        } else if (!z11) {
            throw new IllegalStateException();
        }
        return new Pair(Boolean.TRUE, Integer.valueOf(i11));
    }

    @Override // com.google.android.exoplayer2.PGzD6265
    public void pXVfQS(w071tq0.AAnYcst aAnYcst) {
        t3jmd7k.MY3jR.ivfTYNl(aAnYcst);
        this.jAM6dcNA.gA0EO(aAnYcst);
    }

    public final MHwrO.N1vNRFSd pYrsb(int i10, QeEV5ji qeEV5ji, int i11) {
        int i12;
        Object obj;
        HUx1xD hUx1xD;
        Object obj2;
        int i13;
        long jT6NhO2;
        long jT6NhO3;
        FgkUs1.AAnYcst aAnYcst = new FgkUs1.AAnYcst();
        if (qeEV5ji.eszJ2B0a.n84TFkA9()) {
            i12 = i11;
            obj = null;
            hUx1xD = null;
            obj2 = null;
            i13 = -1;
        } else {
            Object obj3 = qeEV5ji.aXYSYCVY.eszJ2B0a;
            qeEV5ji.eszJ2B0a.q1ORKN(obj3, aAnYcst);
            int i14 = aAnYcst.gmzPK;
            int iOsx7Pl0E = qeEV5ji.eszJ2B0a.osx7Pl0E(obj3);
            Object obj4 = qeEV5ji.eszJ2B0a.jAM6dcNA(i14, this.eszJ2B0a).njNibPNp;
            hUx1xD = this.eszJ2B0a.gmzPK;
            obj2 = obj3;
            i13 = iOsx7Pl0E;
            obj = obj4;
            i12 = i14;
        }
        if (i10 == 0) {
            if (qeEV5ji.aXYSYCVY.aXYSYCVY()) {
                muq3905x.IMpOqqn.AAnYcst aAnYcst2 = qeEV5ji.aXYSYCVY;
                jT6NhO2 = aAnYcst.ivfTYNl(aAnYcst2.aXYSYCVY, aAnYcst2.eLbhX59K);
                jT6NhO3 = t6NhO2(qeEV5ji);
            } else {
                jT6NhO2 = qeEV5ji.aXYSYCVY.ivfTYNl != -1 ? t6NhO2(this.zgyCN88q) : aAnYcst.xINpNt2d + aAnYcst.zYD7SXW6;
                jT6NhO3 = jT6NhO2;
            }
        } else if (qeEV5ji.aXYSYCVY.aXYSYCVY()) {
            jT6NhO2 = qeEV5ji.rtsRj;
            jT6NhO3 = t6NhO2(qeEV5ji);
        } else {
            jT6NhO2 = aAnYcst.xINpNt2d + qeEV5ji.rtsRj;
            jT6NhO3 = jT6NhO2;
        }
        long jRD35B = t3jmd7k.YcaGN.rD35B(jT6NhO2);
        long jRD35B2 = t3jmd7k.YcaGN.rD35B(jT6NhO3);
        muq3905x.IMpOqqn.AAnYcst aAnYcst3 = qeEV5ji.aXYSYCVY;
        return new MHwrO.N1vNRFSd(obj, i12, hUx1xD, obj2, i13, jRD35B, jRD35B2, aAnYcst3.aXYSYCVY, aAnYcst3.eLbhX59K);
    }

    @Override // com.google.android.exoplayer2.MHwrO
    public long q1ORKN() {
        kwniG();
        return t3jmd7k.YcaGN.rD35B(this.zgyCN88q.jAM6dcNA);
    }

    public final FgkUs1 q621agW() {
        return new EzDLb(this.yxejkub, this.sgXstV);
    }

    @Override // com.google.android.exoplayer2.MHwrO
    public FOuNY qCP0O() {
        kwniG();
        return this.fIz14cTt;
    }

    @Override // com.google.android.exoplayer2.MHwrO
    public boolean qLLw0g() {
        kwniG();
        return this.zgyCN88q.aXYSYCVY.aXYSYCVY();
    }

    /* JADX WARN: Code duplicated, block: B:28:0x0077  */
    /* JADX WARN: Code duplicated, block: B:34:0x00a3  */
    public final void rGuJugJ(List list, int i10, long j10, boolean z10) {
        long j11;
        int i11;
        int i12;
        QeEV5ji qeEV5jiOZ7qYn;
        boolean z11;
        int iIvfTYNl = i10;
        int iVY04b = vY04b();
        long jCeTXybVl = ceTXybVl();
        this.egsKh++;
        if (!this.yxejkub.isEmpty()) {
            lLajV96G(0, this.yxejkub.size());
        }
        List listIH2Sq1o7 = iH2Sq1o7(0, list);
        FgkUs1 fgkUs1Q621agW = q621agW();
        if (!fgkUs1Q621agW.n84TFkA9() && iIvfTYNl >= fgkUs1Q621agW.oyaOvpOs()) {
            throw new IDClkQ0(fgkUs1Q621agW, iIvfTYNl, j10);
        }
        if (!z10) {
            if (iIvfTYNl == -1) {
                i11 = iVY04b;
                j11 = jCeTXybVl;
            } else {
                j11 = j10;
            }
            QeEV5ji qeEV5jiKHUok5hr = kHUok5hr(this.zgyCN88q, fgkUs1Q621agW, zY0gbzI(fgkUs1Q621agW, i11, j11));
            i12 = qeEV5jiKHUok5hr.ivfTYNl;
            if (i11 != -1 && i12 != 1) {
                if (!fgkUs1Q621agW.n84TFkA9() || i11 >= fgkUs1Q621agW.oyaOvpOs()) {
                    i12 = 4;
                } else {
                    i12 = 2;
                }
            }
            qeEV5jiOZ7qYn = qeEV5jiKHUok5hr.oZ7qYn(i12);
            this.qLLw0g.o2Yc6s8(listIH2Sq1o7, i11, t3jmd7k.YcaGN.asrpyB(j11), this.sgXstV);
            if (!this.zgyCN88q.aXYSYCVY.eszJ2B0a.equals(qeEV5jiOZ7qYn.aXYSYCVY.eszJ2B0a) || this.zgyCN88q.eszJ2B0a.n84TFkA9()) {
                z11 = false;
            } else {
                z11 = true;
            }
            gUh8W(qeEV5jiOZ7qYn, 0, 1, false, z11, 4, ueK9oLv(qeEV5jiOZ7qYn), -1);
        }
        iIvfTYNl = fgkUs1Q621agW.ivfTYNl(this.z3luKc);
        j11 = -9223372036854775807L;
        i11 = iIvfTYNl;
        QeEV5ji qeEV5jiKHUok5hr2 = kHUok5hr(this.zgyCN88q, fgkUs1Q621agW, zY0gbzI(fgkUs1Q621agW, i11, j11));
        i12 = qeEV5jiKHUok5hr2.ivfTYNl;
        if (i11 != -1) {
            if (fgkUs1Q621agW.n84TFkA9()) {
                i12 = 4;
            } else {
                i12 = 4;
            }
        }
        qeEV5jiOZ7qYn = qeEV5jiKHUok5hr2.oZ7qYn(i12);
        this.qLLw0g.o2Yc6s8(listIH2Sq1o7, i11, t3jmd7k.YcaGN.asrpyB(j11), this.sgXstV);
        if (this.zgyCN88q.aXYSYCVY.eszJ2B0a.equals(qeEV5jiOZ7qYn.aXYSYCVY.eszJ2B0a)) {
            z11 = false;
        } else {
            z11 = false;
        }
        gUh8W(qeEV5jiOZ7qYn, 0, 1, false, z11, 4, ueK9oLv(qeEV5jiOZ7qYn), -1);
    }

    public final void rJZoEBN(boolean z10, int i10, int i11) {
        int i12 = 0;
        boolean z11 = z10 && i10 != -1;
        if (z11 && i10 != 1) {
            i12 = 1;
        }
        QeEV5ji qeEV5ji = this.zgyCN88q;
        if (qeEV5ji.q1ORKN == z11 && qeEV5ji.uTIfLNK0 == i12) {
            return;
        }
        this.egsKh++;
        QeEV5ji qeEV5jiIvfTYNl = qeEV5ji.ivfTYNl(z11, i12);
        this.qLLw0g.oZuW0(z11, i12);
        gUh8W(qeEV5jiIvfTYNl, 0, i11, false, false, 5, -9223372036854775807L, -1);
    }

    public final void rOicYIrx() {
        vtWRdB6(1, 2, Float.valueOf(this.gbFHS2 * this.eTQUrp.dUI84()));
    }

    @Override // com.google.android.exoplayer2.MHwrO
    public void release() {
        AudioTrack audioTrack;
        String hexString = Integer.toHexString(System.identityHashCode(this));
        String str = t3jmd7k.YcaGN.ivfTYNl;
        String strAXYSYCVY = OhhnIqrf.aXYSYCVY();
        StringBuilder sb2 = new StringBuilder(String.valueOf(hexString).length() + 36 + String.valueOf(str).length() + String.valueOf(strAXYSYCVY).length());
        sb2.append("Release ");
        sb2.append(hexString);
        sb2.append(" [");
        sb2.append("ExoPlayerLib/2.17.1");
        sb2.append("] [");
        sb2.append(str);
        sb2.append("] [");
        sb2.append(strAXYSYCVY);
        sb2.append("]");
        t3jmd7k.O5Z56VT6.osx7Pl0E("ExoPlayerImpl", sb2.toString());
        kwniG();
        if (t3jmd7k.YcaGN.eszJ2B0a < 21 && (audioTrack = this.hOK23P5) != null) {
            audioTrack.release();
            this.hOK23P5 = null;
        }
        this.mK94T.aXYSYCVY(false);
        this.nyeBEo.dUI84();
        this.wtGiK9b.aXYSYCVY(false);
        this.jdF33N.aXYSYCVY(false);
        this.eTQUrp.rjljd6i();
        if (!this.qLLw0g.oFBLnx7()) {
            this.q1ORKN.qLLw0g(10, new t3jmd7k.NUIvmoc.MY3jR() { // from class: com.google.android.exoplayer2.AfGFIA
                @Override // t3jmd7k.NUIvmoc.MY3jR
                public final void invoke(Object obj) {
                    ((MHwrO.LNd998w) obj).onPlayerError(IMpOqqn.createForUnexpected(new MCUSO(1), 1003));
                }
            });
        }
        this.q1ORKN.rjljd6i();
        this.rjljd6i.ivfTYNl(null);
        this.oyaOvpOs.dUI84(this.jAM6dcNA);
        QeEV5ji qeEV5jiOZ7qYn = this.zgyCN88q.oZ7qYn(1);
        this.zgyCN88q = qeEV5jiOZ7qYn;
        QeEV5ji qeEV5jiAXYSYCVY = qeEV5jiOZ7qYn.aXYSYCVY(qeEV5jiOZ7qYn.aXYSYCVY);
        this.zgyCN88q = qeEV5jiAXYSYCVY;
        qeEV5jiAXYSYCVY.rJCQt16 = qeEV5jiAXYSYCVY.rtsRj;
        this.zgyCN88q.jAM6dcNA = 0L;
        this.jAM6dcNA.release();
        lRish();
        Surface surface = this.gOqrBax;
        if (surface != null) {
            surface.release();
            this.gOqrBax = null;
        }
        if (this.ajI4U) {
            android.support.v4.media.MY3jR.eszJ2B0a(t3jmd7k.MY3jR.ivfTYNl(null));
            throw null;
        }
        this.cn2fu = com.google.common.collect.UhFXwfhx.of();
        this.yRhi0ouT = true;
    }

    @Override // com.google.android.exoplayer2.MHwrO
    public FgkUs1 rrOpSI() {
        kwniG();
        return this.zgyCN88q.eszJ2B0a;
    }

    @Override // com.google.android.exoplayer2.MHwrO
    public int rtsRj() {
        kwniG();
        if (qLLw0g()) {
            return this.zgyCN88q.aXYSYCVY.aXYSYCVY;
        }
        return -1;
    }

    @Override // com.google.android.exoplayer2.MHwrO
    public boolean sMxPLer() {
        kwniG();
        return this.zgyCN88q.q1ORKN;
    }

    @Override // com.google.android.exoplayer2.MHwrO
    public int sVizei() {
        kwniG();
        return this.zgyCN88q.uTIfLNK0;
    }

    @Override // com.google.android.exoplayer2.MHwrO
    public boolean supclA() {
        kwniG();
        return this.z3luKc;
    }

    @Override // com.google.android.exoplayer2.MHwrO
    public void uTIfLNK0(MHwrO.LNd998w lNd998w) {
        t3jmd7k.MY3jR.ivfTYNl(lNd998w);
        this.q1ORKN.zPJpxWz(lNd998w);
    }

    @Override // com.google.android.exoplayer2.MHwrO
    public void uYRSwDm(List list, boolean z10) {
        kwniG();
        dQccS3(wsnPLH(list), z10);
    }

    public final long ueK9oLv(QeEV5ji qeEV5ji) {
        if (qeEV5ji.eszJ2B0a.n84TFkA9()) {
            return t3jmd7k.YcaGN.asrpyB(this.k1RnCK1W);
        }
        return qeEV5ji.aXYSYCVY.aXYSYCVY() ? qeEV5ji.rtsRj : xaBTL6e(qeEV5ji.eszJ2B0a, qeEV5ji.aXYSYCVY, qeEV5ji.rtsRj);
    }

    public void vBYu1(SurfaceHolder surfaceHolder) {
        kwniG();
        if (surfaceHolder == null || surfaceHolder != this.bzHsCEa) {
            return;
        }
        ksKCnVS();
    }

    public final int vY04b() {
        if (this.zgyCN88q.eszJ2B0a.n84TFkA9()) {
            return this.ax4dV;
        }
        QeEV5ji qeEV5ji = this.zgyCN88q;
        return qeEV5ji.eszJ2B0a.q1ORKN(qeEV5ji.aXYSYCVY.eszJ2B0a, this.uYRSwDm).gmzPK;
    }

    public final void vtWRdB6(int i10, int i11, Object obj) {
        for (LV4CzgpJ lV4CzgpJ : this.dUI84) {
            if (lV4CzgpJ.rjljd6i() == i10) {
                mdZSo(lV4CzgpJ).rJCQt16(i11).yxejkub(obj).q1ORKN();
            }
        }
    }

    @Override // com.google.android.exoplayer2.MHwrO
    public tbabm.RkdvoZ wZvYQ() {
        kwniG();
        return this.rCZ0V;
    }

    public final List wsnPLH(List list) {
        ArrayList arrayList = new ArrayList();
        for (int i10 = 0; i10 < list.size(); i10++) {
            arrayList.add(this.rJCQt16.eLbhX59K((HUx1xD) list.get(i10)));
        }
        return arrayList;
    }

    @Override // com.google.android.exoplayer2.MHwrO
    public long wtGiK9b() {
        kwniG();
        return this.bsO5Vo;
    }

    public final long xaBTL6e(FgkUs1 fgkUs1, muq3905x.IMpOqqn.AAnYcst aAnYcst, long j10) {
        fgkUs1.q1ORKN(aAnYcst.eszJ2B0a, this.uYRSwDm);
        return j10 + this.uYRSwDm.rJCQt16();
    }

    @Override // com.google.android.exoplayer2.MHwrO
    public void ydGaB1bU(boolean z10) {
        kwniG();
        int iMTWLV = this.eTQUrp.mTWLV(z10, oZ7qYn());
        rJZoEBN(z10, iMTWLV, vZ7b2(z10, iMTWLV));
    }

    @Override // com.google.android.exoplayer2.MHwrO
    public void yxejkub(SurfaceView surfaceView) {
        kwniG();
        if (surfaceView instanceof tbabm.HicDZW) {
            lRish();
            hOufK(surfaceView);
            aaT6EaG(surfaceView.getHolder());
        } else {
            if (!(surfaceView instanceof SphericalGLSurfaceView)) {
                m8rcW6(surfaceView == null ? null : surfaceView.getHolder());
                return;
            }
            lRish();
            this.jNLC3lHE = (SphericalGLSurfaceView) surfaceView;
            mdZSo(this.eImdmIyv).rJCQt16(ModuleDescriptor.MODULE_VERSION).yxejkub(this.jNLC3lHE).q1ORKN();
            this.jNLC3lHE.zDWsfFRp(this.c1pvtY);
            hOufK(this.jNLC3lHE.getVideoSurface());
            aaT6EaG(surfaceView.getHolder());
        }
    }

    @Override // com.google.android.exoplayer2.MHwrO
    public long z3luKc() {
        kwniG();
        if (this.zgyCN88q.eszJ2B0a.n84TFkA9()) {
            return this.k1RnCK1W;
        }
        QeEV5ji qeEV5ji = this.zgyCN88q;
        if (qeEV5ji.qLLw0g.zDWsfFRp != qeEV5ji.aXYSYCVY.zDWsfFRp) {
            return qeEV5ji.eszJ2B0a.jAM6dcNA(baBvqf(), this.eszJ2B0a).dUI84();
        }
        long j10 = qeEV5ji.rJCQt16;
        if (this.zgyCN88q.qLLw0g.aXYSYCVY()) {
            QeEV5ji qeEV5ji2 = this.zgyCN88q;
            FgkUs1.AAnYcst aAnYcstQ1ORKN = qeEV5ji2.eszJ2B0a.q1ORKN(qeEV5ji2.qLLw0g.eszJ2B0a, this.uYRSwDm);
            long jRjljd6i = aAnYcstQ1ORKN.rjljd6i(this.zgyCN88q.qLLw0g.aXYSYCVY);
            j10 = jRjljd6i == Long.MIN_VALUE ? aAnYcstQ1ORKN.zYD7SXW6 : jRjljd6i;
        }
        QeEV5ji qeEV5ji3 = this.zgyCN88q;
        return t3jmd7k.YcaGN.rD35B(xaBTL6e(qeEV5ji3.eszJ2B0a, qeEV5ji3.qLLw0g, j10));
    }

    @Override // com.google.android.exoplayer2.MHwrO
    public void zPJpxWz(float f10) {
        kwniG();
        final float fYxejkub = t3jmd7k.YcaGN.yxejkub(f10, 0.0f, 1.0f);
        if (this.gbFHS2 == fYxejkub) {
            return;
        }
        this.gbFHS2 = fYxejkub;
        rOicYIrx();
        this.q1ORKN.qLLw0g(22, new t3jmd7k.NUIvmoc.MY3jR() { // from class: com.google.android.exoplayer2.FsJiNjAN
            @Override // t3jmd7k.NUIvmoc.MY3jR
            public final void invoke(Object obj) {
                ((MHwrO.LNd998w) obj).onVolumeChanged(fYxejkub);
            }
        });
    }

    public final Pair zY0gbzI(FgkUs1 fgkUs1, int i10, long j10) {
        if (fgkUs1.n84TFkA9()) {
            this.ax4dV = i10;
            if (j10 == -9223372036854775807L) {
                j10 = 0;
            }
            this.k1RnCK1W = j10;
            this.asrpyB = 0;
            return null;
        }
        if (i10 == -1 || i10 >= fgkUs1.oyaOvpOs()) {
            i10 = fgkUs1.ivfTYNl(this.z3luKc);
            j10 = fgkUs1.jAM6dcNA(i10, this.eszJ2B0a).ivfTYNl();
        }
        return fgkUs1.uYRSwDm(this.eszJ2B0a, this.uYRSwDm, i10, t3jmd7k.YcaGN.asrpyB(j10));
    }

    @Override // com.google.android.exoplayer2.MHwrO
    public void zlPyDfl(final int i10) {
        kwniG();
        if (this.fk0tr != i10) {
            this.fk0tr = i10;
            this.qLLw0g.xAepMXB(i10);
            this.q1ORKN.oZ7qYn(8, new t3jmd7k.NUIvmoc.MY3jR() { // from class: com.google.android.exoplayer2.Kuh1mAB7
                @Override // t3jmd7k.NUIvmoc.MY3jR
                public final void invoke(Object obj) {
                    ((MHwrO.LNd998w) obj).onRepeatModeChanged(i10);
                }
            });
            nTsRtF9();
            this.q1ORKN.osx7Pl0E();
        }
    }

    public final int znIff(int i10) {
        AudioTrack audioTrack = this.hOK23P5;
        if (audioTrack != null && audioTrack.getAudioSessionId() != i10) {
            this.hOK23P5.release();
            this.hOK23P5 = null;
        }
        if (this.hOK23P5 == null) {
            this.hOK23P5 = new AudioTrack(3, 4000, 4, 2, 2, 0, i10);
        }
        return this.hOK23P5.getAudioSessionId();
    }

    /* JADX INFO: compiled from: Obfuscated */
    public final class RFQ3AA8 implements tbabm.H8UuVVi, q57uv07c.AXWzg4r, ce98vs.SFMiYa, zo31g.LNd998w, SurfaceHolder.Callback, TextureView.SurfaceTextureListener, SphericalGLSurfaceView.AAnYcst, VVpVRy.AAnYcst, com.google.android.exoplayer2.AAnYcst.InterfaceC0840AAnYcst, DfHk7.AAnYcst, PGzD6265.MY3jR {
        public RFQ3AA8() {
        }

        @Override // tbabm.H8UuVVi
        public void aXYSYCVY(String str) {
            D4KLUvX.this.jAM6dcNA.aXYSYCVY(str);
        }

        @Override // com.google.android.exoplayer2.video.spherical.SphericalGLSurfaceView.AAnYcst
        public void bsO5Vo(Surface surface) {
            D4KLUvX.this.hOufK(null);
        }

        @Override // com.google.android.exoplayer2.DfHk7.AAnYcst
        public void c1pvtY(final int i10, final boolean z10) {
            D4KLUvX.this.q1ORKN.qLLw0g(30, new t3jmd7k.NUIvmoc.MY3jR() { // from class: com.google.android.exoplayer2.ROakya
                @Override // t3jmd7k.NUIvmoc.MY3jR
                public final void invoke(Object obj) {
                    ((MHwrO.LNd998w) obj).onDeviceVolumeChanged(i10, z10);
                }
            });
        }

        @Override // tbabm.H8UuVVi
        public void dUI84(long j10, int i10) {
            D4KLUvX.this.jAM6dcNA.dUI84(j10, i10);
        }

        @Override // q57uv07c.AXWzg4r
        public void eLbhX59K(String str) {
            D4KLUvX.this.jAM6dcNA.eLbhX59K(str);
        }

        @Override // com.google.android.exoplayer2.VVpVRy.AAnYcst
        public void eTQUrp(int i10) {
            boolean zSMxPLer = D4KLUvX.this.sMxPLer();
            D4KLUvX.this.rJZoEBN(zSMxPLer, i10, D4KLUvX.vZ7b2(zSMxPLer, i10));
        }

        @Override // q57uv07c.AXWzg4r
        public void eszJ2B0a(Exception exc) {
            D4KLUvX.this.jAM6dcNA.eszJ2B0a(exc);
        }

        @Override // tbabm.H8UuVVi
        public void ivfTYNl(int i10, long j10) {
            D4KLUvX.this.jAM6dcNA.ivfTYNl(i10, j10);
        }

        @Override // q57uv07c.AXWzg4r
        public void jAM6dcNA(int i10, long j10, long j11) {
            D4KLUvX.this.jAM6dcNA.jAM6dcNA(i10, j10, j11);
        }

        @Override // com.google.android.exoplayer2.VVpVRy.AAnYcst
        public void mK94T(float f10) {
            D4KLUvX.this.rOicYIrx();
        }

        @Override // tbabm.H8UuVVi
        public void mTWLV(Object obj, long j10) {
            D4KLUvX.this.jAM6dcNA.mTWLV(obj, j10);
            if (D4KLUvX.this.yiLiUsMh == obj) {
                D4KLUvX.this.q1ORKN.qLLw0g(26, new t3jmd7k.NUIvmoc.MY3jR() { // from class: com.google.android.exoplayer2.BcXKTU
                    @Override // t3jmd7k.NUIvmoc.MY3jR
                    public final void invoke(Object obj2) {
                        ((MHwrO.LNd998w) obj2).onRenderedFirstFrame();
                    }
                });
            }
        }

        @Override // com.google.android.exoplayer2.DfHk7.AAnYcst
        public void n84TFkA9(int i10) {
            final LksRT6 lksRT6HdY4U1I = D4KLUvX.hdY4U1I(D4KLUvX.this.nyeBEo);
            if (lksRT6HdY4U1I.equals(D4KLUvX.this.iQPti)) {
                return;
            }
            D4KLUvX.this.iQPti = lksRT6HdY4U1I;
            D4KLUvX.this.q1ORKN.qLLw0g(29, new t3jmd7k.NUIvmoc.MY3jR() { // from class: com.google.android.exoplayer2.CPitRVD
                @Override // t3jmd7k.NUIvmoc.MY3jR
                public final void invoke(Object obj) {
                    ((MHwrO.LNd998w) obj).onDeviceInfoChanged(lksRT6HdY4U1I);
                }
            });
        }

        @Override // tbabm.H8UuVVi
        public void oZ7qYn(btej7.N1vNRFSd n1vNRFSd) {
            D4KLUvX.this.jAM6dcNA.oZ7qYn(n1vNRFSd);
            D4KLUvX.this.m7KrVcu = null;
            D4KLUvX.this.pXVfQS = null;
        }

        @Override // ce98vs.SFMiYa
        public void onCues(final List list) {
            D4KLUvX.this.cn2fu = list;
            D4KLUvX.this.q1ORKN.qLLw0g(27, new t3jmd7k.NUIvmoc.MY3jR() { // from class: com.google.android.exoplayer2.FtRxP0tp
                @Override // t3jmd7k.NUIvmoc.MY3jR
                public final void invoke(Object obj) {
                    ((MHwrO.LNd998w) obj).onCues(list);
                }
            });
        }

        @Override // zo31g.LNd998w
        public void onMetadata(final Metadata metadata) {
            D4KLUvX d4KLUvX = D4KLUvX.this;
            d4KLUvX.pGHyP = d4KLUvX.pGHyP.aXYSYCVY().d3penA(metadata).z3luKc();
            FOuNY fOuNYHykDcAq = D4KLUvX.this.hykDcAq();
            if (!fOuNYHykDcAq.equals(D4KLUvX.this.fIz14cTt)) {
                D4KLUvX.this.fIz14cTt = fOuNYHykDcAq;
                D4KLUvX.this.q1ORKN.oZ7qYn(14, new t3jmd7k.NUIvmoc.MY3jR() { // from class: com.google.android.exoplayer2.PNhZ1c
                    @Override // t3jmd7k.NUIvmoc.MY3jR
                    public final void invoke(Object obj) {
                        ((MHwrO.LNd998w) obj).onMediaMetadataChanged(D4KLUvX.this.fIz14cTt);
                    }
                });
            }
            D4KLUvX.this.q1ORKN.oZ7qYn(28, new t3jmd7k.NUIvmoc.MY3jR() { // from class: com.google.android.exoplayer2.VaiTyLF
                @Override // t3jmd7k.NUIvmoc.MY3jR
                public final void invoke(Object obj) {
                    ((MHwrO.LNd998w) obj).onMetadata(metadata);
                }
            });
            D4KLUvX.this.q1ORKN.osx7Pl0E();
        }

        @Override // q57uv07c.AXWzg4r
        public void onSkipSilenceEnabledChanged(final boolean z10) {
            if (D4KLUvX.this.supclA == z10) {
                return;
            }
            D4KLUvX.this.supclA = z10;
            D4KLUvX.this.q1ORKN.qLLw0g(23, new t3jmd7k.NUIvmoc.MY3jR() { // from class: com.google.android.exoplayer2.Wg91SLQ
                @Override // t3jmd7k.NUIvmoc.MY3jR
                public final void invoke(Object obj) {
                    ((MHwrO.LNd998w) obj).onSkipSilenceEnabledChanged(z10);
                }
            });
        }

        @Override // android.view.TextureView.SurfaceTextureListener
        public void onSurfaceTextureAvailable(SurfaceTexture surfaceTexture, int i10, int i11) {
            D4KLUvX.this.cS1hSU(surfaceTexture);
            D4KLUvX.this.fxjjp3L(i10, i11);
        }

        @Override // android.view.TextureView.SurfaceTextureListener
        public boolean onSurfaceTextureDestroyed(SurfaceTexture surfaceTexture) {
            D4KLUvX.this.hOufK(null);
            D4KLUvX.this.fxjjp3L(0, 0);
            return true;
        }

        @Override // android.view.TextureView.SurfaceTextureListener
        public void onSurfaceTextureSizeChanged(SurfaceTexture surfaceTexture, int i10, int i11) {
            D4KLUvX.this.fxjjp3L(i10, i11);
        }

        @Override // tbabm.H8UuVVi
        public void onVideoSizeChanged(final tbabm.RkdvoZ rkdvoZ) {
            D4KLUvX.this.rCZ0V = rkdvoZ;
            D4KLUvX.this.q1ORKN.qLLw0g(25, new t3jmd7k.NUIvmoc.MY3jR() { // from class: com.google.android.exoplayer2.AjKBk
                @Override // t3jmd7k.NUIvmoc.MY3jR
                public final void invoke(Object obj) {
                    ((MHwrO.LNd998w) obj).onVideoSizeChanged(rkdvoZ);
                }
            });
        }

        @Override // q57uv07c.AXWzg4r
        public void osx7Pl0E(Exception exc) {
            D4KLUvX.this.jAM6dcNA.osx7Pl0E(exc);
        }

        @Override // com.google.android.exoplayer2.PGzD6265.MY3jR
        public void oyaOvpOs(boolean z10) {
            D4KLUvX.this.eGN7m5();
        }

        @Override // q57uv07c.AXWzg4r
        public void q1ORKN(long j10) {
            D4KLUvX.this.jAM6dcNA.q1ORKN(j10);
        }

        @Override // q57uv07c.AXWzg4r
        public void qLLw0g(btej7.N1vNRFSd n1vNRFSd) {
            D4KLUvX.this.jAM6dcNA.qLLw0g(n1vNRFSd);
            D4KLUvX.this.rrOpSI = null;
            D4KLUvX.this.baBvqf = null;
        }

        @Override // q57uv07c.AXWzg4r
        public void rJCQt16(btej7.N1vNRFSd n1vNRFSd) {
            D4KLUvX.this.baBvqf = n1vNRFSd;
            D4KLUvX.this.jAM6dcNA.rJCQt16(n1vNRFSd);
        }

        @Override // tbabm.H8UuVVi
        public void rjljd6i(String str, long j10, long j11) {
            D4KLUvX.this.jAM6dcNA.rjljd6i(str, j10, j11);
        }

        @Override // tbabm.H8UuVVi
        public void rtsRj(LzHtV lzHtV, btej7.HicDZW hicDZW) {
            D4KLUvX.this.m7KrVcu = lzHtV;
            D4KLUvX.this.jAM6dcNA.rtsRj(lzHtV, hicDZW);
        }

        @Override // com.google.android.exoplayer2.video.spherical.SphericalGLSurfaceView.AAnYcst
        public void sMxPLer(Surface surface) {
            D4KLUvX.this.hOufK(surface);
        }

        @Override // android.view.SurfaceHolder.Callback
        public void surfaceChanged(SurfaceHolder surfaceHolder, int i10, int i11, int i12) {
            D4KLUvX.this.fxjjp3L(i11, i12);
        }

        @Override // android.view.SurfaceHolder.Callback
        public void surfaceCreated(SurfaceHolder surfaceHolder) {
            if (D4KLUvX.this.kOOHmYh) {
                D4KLUvX.this.hOufK(surfaceHolder.getSurface());
            }
        }

        @Override // android.view.SurfaceHolder.Callback
        public void surfaceDestroyed(SurfaceHolder surfaceHolder) {
            if (D4KLUvX.this.kOOHmYh) {
                D4KLUvX.this.hOufK(null);
            }
            D4KLUvX.this.fxjjp3L(0, 0);
        }

        @Override // tbabm.H8UuVVi
        public void uTIfLNK0(Exception exc) {
            D4KLUvX.this.jAM6dcNA.uTIfLNK0(exc);
        }

        @Override // q57uv07c.AXWzg4r
        public void uYRSwDm(LzHtV lzHtV, btej7.HicDZW hicDZW) {
            D4KLUvX.this.rrOpSI = lzHtV;
            D4KLUvX.this.jAM6dcNA.uYRSwDm(lzHtV, hicDZW);
        }

        @Override // com.google.android.exoplayer2.AAnYcst.InterfaceC0840AAnYcst
        public void yxejkub() {
            D4KLUvX.this.rJZoEBN(false, -1, 3);
        }

        @Override // q57uv07c.AXWzg4r
        public void zDWsfFRp(String str, long j10, long j11) {
            D4KLUvX.this.jAM6dcNA.zDWsfFRp(str, j10, j11);
        }

        @Override // tbabm.H8UuVVi
        public void zPJpxWz(btej7.N1vNRFSd n1vNRFSd) {
            D4KLUvX.this.pXVfQS = n1vNRFSd;
            D4KLUvX.this.jAM6dcNA.zPJpxWz(n1vNRFSd);
        }

        @Override // android.view.TextureView.SurfaceTextureListener
        public void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
        }
    }

    public final void kYt7w(boolean z10) {
    }
}
