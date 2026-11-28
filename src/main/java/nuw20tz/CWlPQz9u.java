package nuw20tz;

import android.graphics.Matrix;
import android.graphics.Rect;
import android.util.Size;
import androidx.camera.core.impl.CkUmZ9;
import androidx.camera.core.impl.EzDLb;
import androidx.camera.core.impl.GAJbYy;
import androidx.camera.core.impl.Ncz6mJ;
import androidx.camera.core.internal.compat.quirk.OnePixelShiftQuirk;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.UUID;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class CWlPQz9u extends Sk4GIh {
    public static final LNd998w eTQUrp = new LNd998w();
    public static final Boolean nyeBEo = null;
    public Rect bsO5Vo;
    public EzDLb.AAnYcst c1pvtY;
    public androidx.camera.core.impl.BcXKTU eImdmIyv;
    public final Object jAM6dcNA;
    public EzDLb.RFQ3AA8 mK94T;
    public MY3jR n84TFkA9;
    public Executor oyaOvpOs;
    public Kuh1mAB7 rtsRj;
    public Matrix sMxPLer;

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes7.dex */
    @Retention(RetentionPolicy.SOURCE)
    public @interface AAnYcst {
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class LNd998w {
        public static final AfGFIA aXYSYCVY;
        public static final v2muo1.RFQ3AA8 eLbhX59K;
        public static final Size eszJ2B0a;
        public static final androidx.camera.core.impl.CpUzy zDWsfFRp;

        static {
            Size size = new Size(640, 480);
            eszJ2B0a = size;
            AfGFIA afGFIA = AfGFIA.zDWsfFRp;
            aXYSYCVY = afGFIA;
            v2muo1.RFQ3AA8 rfq3aa8EszJ2B0a = new v2muo1.RFQ3AA8.MY3jR().zDWsfFRp(v2muo1.MY3jR.eLbhX59K).osx7Pl0E(new v2muo1.LNd998w(jo3h9.LNd998w.eLbhX59K, 1)).eszJ2B0a();
            eLbhX59K = rfq3aa8EszJ2B0a;
            zDWsfFRp = new RFQ3AA8().uTIfLNK0(size).jAM6dcNA(1).zDWsfFRp(0).osx7Pl0E(rfq3aa8EszJ2B0a).uYRSwDm(afGFIA).ivfTYNl();
        }

        public androidx.camera.core.impl.CpUzy eszJ2B0a() {
            return zDWsfFRp;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes7.dex */
    @Retention(RetentionPolicy.SOURCE)
    public @interface N1vNRFSd {
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class RFQ3AA8 implements androidx.camera.core.impl.PI2oT3rO.MY3jR, Ncz6mJ.AAnYcst {
        public final androidx.camera.core.impl.B7jyquGm eszJ2B0a;

        public RFQ3AA8() {
            this(androidx.camera.core.impl.B7jyquGm.zlPyDfl());
        }

        public static RFQ3AA8 oZ7qYn(androidx.camera.core.impl.D4KLUvX d4KLUvX) {
            return new RFQ3AA8(androidx.camera.core.impl.B7jyquGm.oFBLnx7(d4KLUvX));
        }

        @Override // nuw20tz.I1KGSb0S
        public androidx.camera.core.impl.MkXy0K3 aXYSYCVY() {
            return this.eszJ2B0a;
        }

        @Override // androidx.camera.core.impl.PI2oT3rO.MY3jR
        /* JADX INFO: renamed from: bsO5Vo, reason: merged with bridge method [inline-methods] */
        public RFQ3AA8 eLbhX59K(Size size) {
            aXYSYCVY().f4bPf(androidx.camera.core.impl.PI2oT3rO.rJCQt16, size);
            return this;
        }

        public CWlPQz9u dUI84() {
            androidx.camera.core.impl.CpUzy cpUzyIvfTYNl = ivfTYNl();
            androidx.camera.core.impl.PI2oT3rO.aNB31q(cpUzyIvfTYNl);
            return new CWlPQz9u(cpUzyIvfTYNl);
        }

        public RFQ3AA8 jAM6dcNA(int i10) {
            aXYSYCVY().f4bPf(Ncz6mJ.eTQUrp, Integer.valueOf(i10));
            return this;
        }

        public RFQ3AA8 mTWLV(int i10) {
            aXYSYCVY().f4bPf(androidx.camera.core.impl.CpUzy.hOK23P5, Integer.valueOf(i10));
            return this;
        }

        public RFQ3AA8 n84TFkA9(String str) {
            aXYSYCVY().f4bPf(o6e1e5.Gyx10a.sgXstV, str);
            return this;
        }

        public RFQ3AA8 oyaOvpOs(Class cls) {
            aXYSYCVY().f4bPf(o6e1e5.Gyx10a.ydGaB1bU, cls);
            if (aXYSYCVY().zDWsfFRp(o6e1e5.Gyx10a.sgXstV, null) == null) {
                n84TFkA9(cls.getCanonicalName() + Ac.RFQ3AA8.GTM_CONSTANTS_SEPERATER + UUID.randomUUID());
            }
            return this;
        }

        public RFQ3AA8 q1ORKN(CkUmZ9.AAnYcst aAnYcst) {
            aXYSYCVY().f4bPf(Ncz6mJ.z3luKc, aAnYcst);
            return this;
        }

        public RFQ3AA8 qLLw0g(int i10) {
            aXYSYCVY().f4bPf(androidx.camera.core.impl.CpUzy.sVizei, Integer.valueOf(i10));
            return this;
        }

        @Override // androidx.camera.core.impl.PI2oT3rO.MY3jR
        /* JADX INFO: renamed from: rJCQt16, reason: merged with bridge method [inline-methods] */
        public RFQ3AA8 osx7Pl0E(v2muo1.RFQ3AA8 rfq3aa8) {
            aXYSYCVY().f4bPf(androidx.camera.core.impl.PI2oT3rO.n84TFkA9, rfq3aa8);
            return this;
        }

        @Override // androidx.camera.core.impl.Ncz6mJ.AAnYcst
        /* JADX INFO: renamed from: rjljd6i, reason: merged with bridge method [inline-methods] */
        public androidx.camera.core.impl.CpUzy ivfTYNl() {
            return new androidx.camera.core.impl.CpUzy(androidx.camera.core.impl.OTtpwH.baBvqf(this.eszJ2B0a));
        }

        @Override // androidx.camera.core.impl.PI2oT3rO.MY3jR
        /* JADX INFO: renamed from: rtsRj, reason: merged with bridge method [inline-methods] */
        public RFQ3AA8 zDWsfFRp(int i10) {
            if (i10 == -1) {
                i10 = 0;
            }
            aXYSYCVY().f4bPf(androidx.camera.core.impl.PI2oT3rO.uTIfLNK0, Integer.valueOf(i10));
            return this;
        }

        @Override // androidx.camera.core.impl.PI2oT3rO.MY3jR
        /* JADX INFO: renamed from: sMxPLer, reason: merged with bridge method [inline-methods] */
        public RFQ3AA8 eszJ2B0a(int i10) {
            aXYSYCVY().f4bPf(androidx.camera.core.impl.PI2oT3rO.uYRSwDm, Integer.valueOf(i10));
            return this;
        }

        public RFQ3AA8 uTIfLNK0(Size size) {
            aXYSYCVY().f4bPf(androidx.camera.core.impl.PI2oT3rO.jAM6dcNA, size);
            return this;
        }

        public RFQ3AA8 uYRSwDm(AfGFIA afGFIA) {
            if (!Objects.equals(AfGFIA.zDWsfFRp, afGFIA)) {
                throw new UnsupportedOperationException("ImageAnalysis currently only supports SDR");
            }
            aXYSYCVY().f4bPf(androidx.camera.core.impl.IDClkQ0.q1ORKN, afGFIA);
            return this;
        }

        public RFQ3AA8 yxejkub(int i10) {
            aXYSYCVY().f4bPf(androidx.camera.core.impl.CpUzy.m7KrVcu, Integer.valueOf(i10));
            return this;
        }

        public RFQ3AA8 zPJpxWz(Executor executor) {
            aXYSYCVY().f4bPf(o6e1e5.NUIvmoc.aNB31q, executor);
            return this;
        }

        public RFQ3AA8(androidx.camera.core.impl.B7jyquGm b7jyquGm) {
            this.eszJ2B0a = b7jyquGm;
            Class cls = (Class) b7jyquGm.zDWsfFRp(o6e1e5.Gyx10a.ydGaB1bU, null);
            if (cls == null || cls.equals(CWlPQz9u.class)) {
                q1ORKN(CkUmZ9.AAnYcst.IMAGE_ANALYSIS);
                oyaOvpOs(CWlPQz9u.class);
                return;
            }
            throw new IllegalArgumentException("Invalid target class configuration for " + this + ": " + cls);
        }
    }

    public CWlPQz9u(androidx.camera.core.impl.CpUzy cpUzy) {
        super(cpUzy);
        this.jAM6dcNA = new Object();
    }

    public static /* synthetic */ void oFBLnx7(CWlPQz9u cWlPQz9u, Kuh1mAB7 kuh1mAB7, EzDLb ezDLb, EzDLb.W7Cnq5 w7Cnq5) {
        if (cWlPQz9u.rjljd6i() == null) {
            return;
        }
        cWlPQz9u.cn2fu();
        kuh1mAB7.osx7Pl0E();
        EzDLb.AAnYcst aAnYcstQCP0O = cWlPQz9u.qCP0O(cWlPQz9u.qLLw0g(), (androidx.camera.core.impl.CpUzy) cWlPQz9u.q1ORKN(), (GAJbYy) wodoxfe.HicDZW.dUI84(cWlPQz9u.dUI84()));
        cWlPQz9u.c1pvtY = aAnYcstQCP0O;
        cWlPQz9u.dhljW(vtiwnr1.W7Cnq5.eszJ2B0a(new Object[]{aAnYcstQCP0O.mTWLV()}));
        cWlPQz9u.myMyVU();
    }

    public static /* synthetic */ List supclA(Size size, List list, int i10) {
        ArrayList arrayList = new ArrayList(list);
        if (arrayList.contains(size)) {
            arrayList.remove(size);
            arrayList.add(0, size);
        }
        return arrayList;
    }

    public static /* synthetic */ void zlPyDfl(androidx.camera.core.XbU7b xbU7b, androidx.camera.core.XbU7b xbU7b2) {
        xbU7b.zPJpxWz();
        if (xbU7b2 != null) {
            xbU7b2.zPJpxWz();
        }
    }

    public int ajI4U() {
        return ((androidx.camera.core.impl.CpUzy) q1ORKN()).pXVfQS(6);
    }

    public void asrpyB(int i10) {
        if (akPTh9t(i10)) {
            k1RnCK1W();
        }
    }

    public void ax4dV(Executor executor, final MY3jR mY3jR) {
        synchronized (this.jAM6dcNA) {
            try {
                Kuh1mAB7 kuh1mAB7 = this.rtsRj;
                if (kuh1mAB7 != null) {
                    kuh1mAB7.yxejkub(executor, new MY3jR() { // from class: nuw20tz.QLaNltKD
                        @Override // nuw20tz.CWlPQz9u.MY3jR
                        public final void zDWsfFRp(androidx.camera.core.LNd998w lNd998w) {
                            mY3jR.zDWsfFRp(lNd998w);
                        }
                    });
                }
                if (this.n84TFkA9 == null) {
                    d3penA();
                }
                this.oyaOvpOs = executor;
                this.n84TFkA9 = mY3jR;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public void cn2fu() {
        irvr1b.LksRT6.aXYSYCVY();
        EzDLb.RFQ3AA8 rfq3aa8 = this.mK94T;
        if (rfq3aa8 != null) {
            rfq3aa8.aXYSYCVY();
            this.mK94T = null;
        }
        androidx.camera.core.impl.BcXKTU bcXKTU = this.eImdmIyv;
        if (bcXKTU != null) {
            bcXKTU.zDWsfFRp();
            this.eImdmIyv = null;
        }
    }

    public int e13FQ6() {
        return ((androidx.camera.core.impl.CpUzy) q1ORKN()).dhljW(0);
    }

    @Override // nuw20tz.Sk4GIh
    public void gOqrBax() {
        cn2fu();
        synchronized (this.jAM6dcNA) {
            this.rtsRj.rjljd6i();
            this.rtsRj = null;
        }
    }

    @Override // nuw20tz.Sk4GIh
    public GAJbYy hOK23P5(androidx.camera.core.impl.D4KLUvX d4KLUvX) {
        this.c1pvtY.dUI84(d4KLUvX);
        dhljW(vtiwnr1.W7Cnq5.eszJ2B0a(new Object[]{this.c1pvtY.mTWLV()}));
        return dUI84().rjljd6i().zDWsfFRp(d4KLUvX).eszJ2B0a();
    }

    public int iQPti() {
        return ((androidx.camera.core.impl.CpUzy) q1ORKN()).oFBLnx7(1);
    }

    @Override // nuw20tz.Sk4GIh
    public Ncz6mJ.AAnYcst jdF33N(androidx.camera.core.impl.D4KLUvX d4KLUvX) {
        return RFQ3AA8.oZ7qYn(d4KLUvX);
    }

    public final void k1RnCK1W() {
        synchronized (this.jAM6dcNA) {
            try {
                androidx.camera.core.impl.QChIE25g qChIE25gRjljd6i = rjljd6i();
                if (qChIE25gRjljd6i != null) {
                    this.rtsRj.oyaOvpOs(oyaOvpOs(qChIE25gRjljd6i));
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // nuw20tz.Sk4GIh
    public void oqgjooY(Rect rect) {
        super.oqgjooY(rect);
        synchronized (this.jAM6dcNA) {
            try {
                Kuh1mAB7 kuh1mAB7 = this.rtsRj;
                if (kuh1mAB7 != null) {
                    kuh1mAB7.bsO5Vo(rect);
                }
                this.bsO5Vo = rect;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public boolean pGHyP() {
        return ((androidx.camera.core.impl.CpUzy) q1ORKN()).gbFHS2(Boolean.FALSE).booleanValue();
    }

    public EzDLb.AAnYcst qCP0O(String str, androidx.camera.core.impl.CpUzy cpUzy, GAJbYy gAJbYy) {
        final Kuh1mAB7 kuh1mAB7;
        irvr1b.LksRT6.aXYSYCVY();
        Size sizeOsx7Pl0E = gAJbYy.osx7Pl0E();
        Executor executor = (Executor) wodoxfe.HicDZW.dUI84(cpUzy.z3luKc(dqrdahh.MY3jR.aXYSYCVY()));
        boolean z10 = true;
        int iAjI4U = e13FQ6() == 1 ? ajI4U() : 4;
        cpUzy.baBvqf();
        final androidx.camera.core.XbU7b xbU7b = new androidx.camera.core.XbU7b(PNhZ1c.eszJ2B0a(sizeOsx7Pl0E.getWidth(), sizeOsx7Pl0E.getHeight(), mTWLV(), iAjI4U));
        synchronized (this.jAM6dcNA) {
            zgyCN88q();
            kuh1mAB7 = this.rtsRj;
        }
        boolean zRCZ0V = rjljd6i() != null ? rCZ0V(rjljd6i()) : false;
        int height = zRCZ0V ? sizeOsx7Pl0E.getHeight() : sizeOsx7Pl0E.getWidth();
        int width = zRCZ0V ? sizeOsx7Pl0E.getWidth() : sizeOsx7Pl0E.getHeight();
        int i10 = iQPti() == 2 ? 1 : 35;
        boolean z11 = mTWLV() == 35 && iQPti() == 2;
        boolean z12 = mTWLV() == 35 && iQPti() == 3;
        if (mTWLV() != 35 || ((rjljd6i() == null || oyaOvpOs(rjljd6i()) == 0) && !Boolean.TRUE.equals(yRhi0ouT()))) {
            z10 = false;
        }
        final androidx.camera.core.XbU7b xbU7b2 = (z11 || (z10 && !z12)) ? new androidx.camera.core.XbU7b(PNhZ1c.eszJ2B0a(height, width, i10, xbU7b.aXYSYCVY())) : null;
        if (xbU7b2 != null) {
            kuh1mAB7.rtsRj(xbU7b2);
        }
        k1RnCK1W();
        xbU7b.dUI84(kuh1mAB7, executor);
        EzDLb.AAnYcst aAnYcstJAM6dcNA = EzDLb.AAnYcst.jAM6dcNA(cpUzy, gAJbYy.osx7Pl0E());
        if (gAJbYy.zDWsfFRp() != null) {
            aAnYcstJAM6dcNA.dUI84(gAJbYy.zDWsfFRp());
        }
        androidx.camera.core.impl.BcXKTU bcXKTU = this.eImdmIyv;
        if (bcXKTU != null) {
            bcXKTU.zDWsfFRp();
        }
        androidx.camera.core.impl.FtzTzIH2 ftzTzIH2 = new androidx.camera.core.impl.FtzTzIH2(xbU7b.getSurface(), sizeOsx7Pl0E, mTWLV());
        this.eImdmIyv = ftzTzIH2;
        ftzTzIH2.qLLw0g().yxejkub(new Runnable() { // from class: nuw20tz.UvR31Td
            @Override // java.lang.Runnable
            public final void run() {
                CWlPQz9u.zlPyDfl(xbU7b, xbU7b2);
            }
        }, dqrdahh.MY3jR.zDWsfFRp());
        aAnYcstJAM6dcNA.eTQUrp(gAJbYy.dUI84());
        aXYSYCVY(aAnYcstJAM6dcNA, gAJbYy);
        aAnYcstJAM6dcNA.uYRSwDm(this.eImdmIyv, gAJbYy.aXYSYCVY(), null, -1);
        EzDLb.RFQ3AA8 rfq3aa8 = this.mK94T;
        if (rfq3aa8 != null) {
            rfq3aa8.aXYSYCVY();
        }
        EzDLb.RFQ3AA8 rfq3aa9 = new EzDLb.RFQ3AA8(new EzDLb.LNd998w() { // from class: nuw20tz.O0DWnU
            @Override // androidx.camera.core.impl.EzDLb.LNd998w
            public final void eszJ2B0a(EzDLb ezDLb, EzDLb.W7Cnq5 w7Cnq5) {
                CWlPQz9u.oFBLnx7(this.eszJ2B0a, kuh1mAB7, ezDLb, w7Cnq5);
            }
        });
        this.mK94T = rfq3aa9;
        aAnYcstJAM6dcNA.n84TFkA9(rfq3aa9);
        return aAnYcstJAM6dcNA;
    }

    public final boolean rCZ0V(androidx.camera.core.impl.QChIE25g qChIE25g) {
        return pGHyP() && oyaOvpOs(qChIE25g) % 180 != 0;
    }

    @Override // nuw20tz.Sk4GIh
    public Ncz6mJ sVizei(androidx.camera.core.impl.UjGBKKw ujGBKKw, Ncz6mJ.AAnYcst aAnYcst) {
        final Size sizeAXYSYCVY;
        synchronized (this.jAM6dcNA) {
            try {
                MY3jR mY3jR = this.n84TFkA9;
                sizeAXYSYCVY = mY3jR != null ? mY3jR.aXYSYCVY() : null;
            } catch (Throwable th2) {
                throw th2;
            }
        }
        if (sizeAXYSYCVY == null) {
            return aAnYcst.ivfTYNl();
        }
        if (ujGBKKw.q1ORKN(((Integer) aAnYcst.aXYSYCVY().zDWsfFRp(androidx.camera.core.impl.PI2oT3rO.uYRSwDm, 0)).intValue()) % 180 == 90) {
            sizeAXYSYCVY = new Size(sizeAXYSYCVY.getHeight(), sizeAXYSYCVY.getWidth());
        }
        Ncz6mJ ncz6mJIvfTYNl = aAnYcst.ivfTYNl();
        androidx.camera.core.impl.D4KLUvX.MY3jR mY3jR2 = androidx.camera.core.impl.PI2oT3rO.rJCQt16;
        if (!ncz6mJIvfTYNl.ivfTYNl(mY3jR2)) {
            aAnYcst.aXYSYCVY().f4bPf(mY3jR2, sizeAXYSYCVY);
        }
        Ncz6mJ ncz6mJIvfTYNl2 = aAnYcst.ivfTYNl();
        androidx.camera.core.impl.D4KLUvX.MY3jR mY3jR3 = androidx.camera.core.impl.PI2oT3rO.n84TFkA9;
        if (ncz6mJIvfTYNl2.ivfTYNl(mY3jR3)) {
            v2muo1.RFQ3AA8 rfq3aa8 = (v2muo1.RFQ3AA8) ivfTYNl().zDWsfFRp(mY3jR3, null);
            v2muo1.RFQ3AA8.MY3jR mY3jR4 = rfq3aa8 == null ? new v2muo1.RFQ3AA8.MY3jR() : v2muo1.RFQ3AA8.MY3jR.aXYSYCVY(rfq3aa8);
            if (rfq3aa8 == null || rfq3aa8.zDWsfFRp() == null) {
                mY3jR4.osx7Pl0E(new v2muo1.LNd998w(sizeAXYSYCVY, 1));
            }
            if (rfq3aa8 == null) {
                mY3jR4.ivfTYNl(new v2muo1.AAnYcst() { // from class: nuw20tz.YcaGN
                    @Override // v2muo1.AAnYcst
                    public final List eszJ2B0a(List list, int i10) {
                        return CWlPQz9u.supclA(sizeAXYSYCVY, list, i10);
                    }
                });
            }
            aAnYcst.aXYSYCVY().f4bPf(mY3jR3, mY3jR4.eszJ2B0a());
        }
        return aAnYcst.ivfTYNl();
    }

    public String toString() {
        return "ImageAnalysis:" + jAM6dcNA();
    }

    @Override // nuw20tz.Sk4GIh
    public Ncz6mJ uTIfLNK0(boolean z10, CkUmZ9 ckUmZ9) {
        LNd998w lNd998w = eTQUrp;
        androidx.camera.core.impl.D4KLUvX d4KLUvXEszJ2B0a = ckUmZ9.eszJ2B0a(lNd998w.eszJ2B0a().jNLC3lHE(), 1);
        if (z10) {
            d4KLUvXEszJ2B0a = androidx.camera.core.impl.D4KLUvX.kOOHmYh(d4KLUvXEszJ2B0a, lNd998w.eszJ2B0a());
        }
        if (d4KLUvXEszJ2B0a == null) {
            return null;
        }
        return jdF33N(d4KLUvXEszJ2B0a).ivfTYNl();
    }

    @Override // nuw20tz.Sk4GIh
    public void wZvYQ(Matrix matrix) {
        super.wZvYQ(matrix);
        synchronized (this.jAM6dcNA) {
            try {
                Kuh1mAB7 kuh1mAB7 = this.rtsRj;
                if (kuh1mAB7 != null) {
                    kuh1mAB7.n84TFkA9(matrix);
                }
                this.sMxPLer = matrix;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public Boolean yRhi0ouT() {
        return ((androidx.camera.core.impl.CpUzy) q1ORKN()).zlPyDfl(nyeBEo);
    }

    @Override // nuw20tz.Sk4GIh
    public GAJbYy yiLiUsMh(GAJbYy gAJbYy, GAJbYy gAJbYy2) {
        BcXKTU.eszJ2B0a("ImageAnalysis", "onSuggestedStreamSpecUpdated: primaryStreamSpec = " + gAJbYy + ", secondaryStreamSpec " + gAJbYy2);
        EzDLb.AAnYcst aAnYcstQCP0O = qCP0O(qLLw0g(), (androidx.camera.core.impl.CpUzy) q1ORKN(), gAJbYy);
        this.c1pvtY = aAnYcstQCP0O;
        dhljW(vtiwnr1.W7Cnq5.eszJ2B0a(new Object[]{aAnYcstQCP0O.mTWLV()}));
        return gAJbYy;
    }

    public final void zgyCN88q() {
        MY3jR mY3jR;
        synchronized (this.jAM6dcNA) {
            try {
                androidx.camera.core.impl.CpUzy cpUzy = (androidx.camera.core.impl.CpUzy) q1ORKN();
                if (cpUzy.dhljW(0) == 1) {
                    this.rtsRj = new ECK8f();
                } else {
                    this.rtsRj = new androidx.camera.core.RFQ3AA8(cpUzy.z3luKc(dqrdahh.MY3jR.aXYSYCVY()));
                }
                this.rtsRj.rJCQt16(iQPti());
                this.rtsRj.jAM6dcNA(pGHyP());
                androidx.camera.core.impl.QChIE25g qChIE25gRjljd6i = rjljd6i();
                Boolean boolYRhi0ouT = yRhi0ouT();
                boolean zEszJ2B0a = qChIE25gRjljd6i != null ? qChIE25gRjljd6i.osx7Pl0E().rtsRj().eszJ2B0a(OnePixelShiftQuirk.class) : false;
                Kuh1mAB7 kuh1mAB7 = this.rtsRj;
                if (boolYRhi0ouT != null) {
                    zEszJ2B0a = boolYRhi0ouT.booleanValue();
                }
                kuh1mAB7.mTWLV(zEszJ2B0a);
                if (qChIE25gRjljd6i != null) {
                    this.rtsRj.oyaOvpOs(oyaOvpOs(qChIE25gRjljd6i));
                }
                Rect rect = this.bsO5Vo;
                if (rect != null) {
                    this.rtsRj.bsO5Vo(rect);
                }
                Matrix matrix = this.sMxPLer;
                if (matrix != null) {
                    this.rtsRj.n84TFkA9(matrix);
                }
                Executor executor = this.oyaOvpOs;
                if (executor != null && (mY3jR = this.n84TFkA9) != null) {
                    this.rtsRj.yxejkub(executor, mY3jR);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes7.dex */
    public interface MY3jR {
        default Size aXYSYCVY() {
            return null;
        }

        default int eLbhX59K() {
            return 0;
        }

        void zDWsfFRp(androidx.camera.core.LNd998w lNd998w);

        default void eszJ2B0a(Matrix matrix) {
        }
    }
}
