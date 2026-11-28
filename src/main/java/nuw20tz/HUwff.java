package nuw20tz;

import android.graphics.Matrix;
import android.graphics.Rect;
import android.util.Size;
import androidx.camera.core.impl.CkUmZ9;
import androidx.camera.core.impl.EzDLb;
import androidx.camera.core.impl.GAJbYy;
import androidx.camera.core.impl.Ncz6mJ;
import java.util.HashSet;
import java.util.Objects;
import java.util.Set;
import java.util.UUID;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class HUwff extends Sk4GIh {
    public nhyo99.UjGBKKw bsO5Vo;
    public nhyo99.FsJiNjAN c1pvtY;
    public EzDLb.RFQ3AA8 eImdmIyv;
    public RFQ3AA8 jAM6dcNA;
    public androidx.camera.core.impl.BcXKTU n84TFkA9;
    public EzDLb.AAnYcst oyaOvpOs;
    public Executor rtsRj;
    public Wl27nX2 sMxPLer;
    public static final AAnYcst mK94T = new AAnYcst();
    public static final Executor eTQUrp = dqrdahh.MY3jR.zDWsfFRp();

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst {
        public static final androidx.camera.core.impl.QeEV5ji aXYSYCVY;
        public static final AfGFIA eLbhX59K;
        public static final v2muo1.RFQ3AA8 eszJ2B0a;

        static {
            v2muo1.RFQ3AA8 rfq3aa8EszJ2B0a = new v2muo1.RFQ3AA8.MY3jR().zDWsfFRp(v2muo1.MY3jR.eLbhX59K).osx7Pl0E(v2muo1.LNd998w.eLbhX59K).eszJ2B0a();
            eszJ2B0a = rfq3aa8EszJ2B0a;
            AfGFIA afGFIA = AfGFIA.eLbhX59K;
            eLbhX59K = afGFIA;
            aXYSYCVY = new MY3jR().uYRSwDm(2).zDWsfFRp(0).osx7Pl0E(rfq3aa8EszJ2B0a).q1ORKN(true).qLLw0g(afGFIA).ivfTYNl();
        }

        public androidx.camera.core.impl.QeEV5ji eszJ2B0a() {
            return aXYSYCVY;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR implements Ncz6mJ.AAnYcst, androidx.camera.core.impl.PI2oT3rO.MY3jR {
        public final androidx.camera.core.impl.B7jyquGm eszJ2B0a;

        public MY3jR() {
            this(androidx.camera.core.impl.B7jyquGm.zlPyDfl());
        }

        public static MY3jR oZ7qYn(androidx.camera.core.impl.D4KLUvX d4KLUvX) {
            return new MY3jR(androidx.camera.core.impl.B7jyquGm.oFBLnx7(d4KLUvX));
        }

        @Override // nuw20tz.I1KGSb0S
        public androidx.camera.core.impl.MkXy0K3 aXYSYCVY() {
            return this.eszJ2B0a;
        }

        public HUwff dUI84() {
            androidx.camera.core.impl.QeEV5ji qeEV5jiIvfTYNl = ivfTYNl();
            androidx.camera.core.impl.PI2oT3rO.aNB31q(qeEV5jiIvfTYNl);
            return new HUwff(qeEV5jiIvfTYNl);
        }

        @Override // androidx.camera.core.impl.PI2oT3rO.MY3jR
        /* JADX INFO: renamed from: jAM6dcNA, reason: merged with bridge method [inline-methods] */
        public MY3jR eLbhX59K(Size size) {
            aXYSYCVY().f4bPf(androidx.camera.core.impl.PI2oT3rO.rJCQt16, size);
            return this;
        }

        public MY3jR mTWLV(Class cls) {
            aXYSYCVY().f4bPf(o6e1e5.Gyx10a.ydGaB1bU, cls);
            if (aXYSYCVY().zDWsfFRp(o6e1e5.Gyx10a.sgXstV, null) == null) {
                rJCQt16(cls.getCanonicalName() + Ac.RFQ3AA8.GTM_CONSTANTS_SEPERATER + UUID.randomUUID());
            }
            return this;
        }

        public MY3jR q1ORKN(boolean z10) {
            aXYSYCVY().f4bPf(Ncz6mJ.fk0tr, Boolean.valueOf(z10));
            return this;
        }

        public MY3jR qLLw0g(AfGFIA afGFIA) {
            aXYSYCVY().f4bPf(androidx.camera.core.impl.IDClkQ0.q1ORKN, afGFIA);
            return this;
        }

        public MY3jR rJCQt16(String str) {
            aXYSYCVY().f4bPf(o6e1e5.Gyx10a.sgXstV, str);
            return this;
        }

        @Override // androidx.camera.core.impl.Ncz6mJ.AAnYcst
        /* JADX INFO: renamed from: rjljd6i, reason: merged with bridge method [inline-methods] */
        public androidx.camera.core.impl.QeEV5ji ivfTYNl() {
            return new androidx.camera.core.impl.QeEV5ji(androidx.camera.core.impl.OTtpwH.baBvqf(this.eszJ2B0a));
        }

        @Override // androidx.camera.core.impl.PI2oT3rO.MY3jR
        /* JADX INFO: renamed from: rtsRj, reason: merged with bridge method [inline-methods] */
        public MY3jR eszJ2B0a(int i10) {
            aXYSYCVY().f4bPf(androidx.camera.core.impl.PI2oT3rO.uYRSwDm, Integer.valueOf(i10));
            aXYSYCVY().f4bPf(androidx.camera.core.impl.PI2oT3rO.yxejkub, Integer.valueOf(i10));
            return this;
        }

        @Override // androidx.camera.core.impl.PI2oT3rO.MY3jR
        /* JADX INFO: renamed from: uTIfLNK0, reason: merged with bridge method [inline-methods] */
        public MY3jR osx7Pl0E(v2muo1.RFQ3AA8 rfq3aa8) {
            aXYSYCVY().f4bPf(androidx.camera.core.impl.PI2oT3rO.n84TFkA9, rfq3aa8);
            return this;
        }

        public MY3jR uYRSwDm(int i10) {
            aXYSYCVY().f4bPf(Ncz6mJ.eTQUrp, Integer.valueOf(i10));
            return this;
        }

        @Override // androidx.camera.core.impl.PI2oT3rO.MY3jR
        /* JADX INFO: renamed from: yxejkub, reason: merged with bridge method [inline-methods] */
        public MY3jR zDWsfFRp(int i10) {
            if (i10 == -1) {
                i10 = 0;
            }
            aXYSYCVY().f4bPf(androidx.camera.core.impl.PI2oT3rO.uTIfLNK0, Integer.valueOf(i10));
            return this;
        }

        public MY3jR zPJpxWz(CkUmZ9.AAnYcst aAnYcst) {
            aXYSYCVY().f4bPf(Ncz6mJ.z3luKc, aAnYcst);
            return this;
        }

        public MY3jR(androidx.camera.core.impl.B7jyquGm b7jyquGm) {
            this.eszJ2B0a = b7jyquGm;
            Class cls = (Class) b7jyquGm.zDWsfFRp(o6e1e5.Gyx10a.ydGaB1bU, null);
            if (cls != null && !cls.equals(HUwff.class)) {
                throw new IllegalArgumentException("Invalid target class configuration for " + this + ": " + cls);
            }
            zPJpxWz(CkUmZ9.AAnYcst.PREVIEW);
            mTWLV(HUwff.class);
            androidx.camera.core.impl.D4KLUvX.MY3jR mY3jR = androidx.camera.core.impl.PI2oT3rO.mTWLV;
            if (((Integer) b7jyquGm.zDWsfFRp(mY3jR, -1)).intValue() == -1) {
                b7jyquGm.f4bPf(mY3jR, 2);
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes7.dex */
    public interface RFQ3AA8 {
        void eszJ2B0a(Wl27nX2 wl27nX2);
    }

    public HUwff(androidx.camera.core.impl.QeEV5ji qeEV5ji) {
        super(qeEV5ji);
        this.rtsRj = eTQUrp;
    }

    private void supclA() {
        EzDLb.RFQ3AA8 rfq3aa8 = this.eImdmIyv;
        if (rfq3aa8 != null) {
            rfq3aa8.aXYSYCVY();
            this.eImdmIyv = null;
        }
        androidx.camera.core.impl.BcXKTU bcXKTU = this.n84TFkA9;
        if (bcXKTU != null) {
            bcXKTU.zDWsfFRp();
            this.n84TFkA9 = null;
        }
        nhyo99.FsJiNjAN fsJiNjAN = this.c1pvtY;
        if (fsJiNjAN != null) {
            fsJiNjAN.osx7Pl0E();
            this.c1pvtY = null;
        }
        nhyo99.UjGBKKw ujGBKKw = this.bsO5Vo;
        if (ujGBKKw != null) {
            ujGBKKw.rjljd6i();
            this.bsO5Vo = null;
        }
        Wl27nX2 wl27nX2 = this.sMxPLer;
        if (wl27nX2 != null) {
            wl27nX2.q1ORKN();
        }
        this.sMxPLer = null;
    }

    public static /* synthetic */ void zlPyDfl(HUwff hUwff, EzDLb ezDLb, EzDLb.W7Cnq5 w7Cnq5) {
        if (hUwff.rjljd6i() == null) {
            return;
        }
        hUwff.pGHyP((androidx.camera.core.impl.QeEV5ji) hUwff.q1ORKN(), hUwff.dUI84());
        hUwff.myMyVU();
    }

    public final void ajI4U() {
        androidx.camera.core.impl.QChIE25g qChIE25gRjljd6i = rjljd6i();
        nhyo99.UjGBKKw ujGBKKw = this.bsO5Vo;
        if (qChIE25gRjljd6i == null || ujGBKKw == null) {
            return;
        }
        ujGBKKw.mK94T(n84TFkA9(qChIE25gRjljd6i, egsKh(qChIE25gRjljd6i)), osx7Pl0E());
    }

    public final EzDLb.AAnYcst cn2fu(androidx.camera.core.impl.QeEV5ji qeEV5ji, GAJbYy gAJbYy) {
        irvr1b.LksRT6.aXYSYCVY();
        androidx.camera.core.impl.QChIE25g qChIE25gRjljd6i = rjljd6i();
        Objects.requireNonNull(qChIE25gRjljd6i);
        androidx.camera.core.impl.QChIE25g qChIE25g = qChIE25gRjljd6i;
        supclA();
        wodoxfe.HicDZW.rjljd6i(this.bsO5Vo == null);
        Matrix matrixEImdmIyv = eImdmIyv();
        boolean zJAM6dcNA = qChIE25g.jAM6dcNA();
        Rect rectQCP0O = qCP0O(gAJbYy.osx7Pl0E());
        Objects.requireNonNull(rectQCP0O);
        this.bsO5Vo = new nhyo99.UjGBKKw(1, 34, gAJbYy, matrixEImdmIyv, zJAM6dcNA, rectQCP0O, n84TFkA9(qChIE25g, egsKh(qChIE25g)), osx7Pl0E(), rCZ0V(qChIE25g));
        uYRSwDm();
        this.bsO5Vo.ivfTYNl(new Runnable() { // from class: nuw20tz.Ctz0A
            @Override // java.lang.Runnable
            public final void run() {
                this.njNibPNp.myMyVU();
            }
        });
        Wl27nX2 wl27nX2QLLw0g = this.bsO5Vo.qLLw0g(qChIE25g);
        this.sMxPLer = wl27nX2QLLw0g;
        this.n84TFkA9 = wl27nX2QLLw0g.uYRSwDm();
        if (this.jAM6dcNA != null) {
            e13FQ6();
        }
        EzDLb.AAnYcst aAnYcstJAM6dcNA = EzDLb.AAnYcst.jAM6dcNA(qeEV5ji, gAJbYy.osx7Pl0E());
        aAnYcstJAM6dcNA.eTQUrp(gAJbYy.dUI84());
        aXYSYCVY(aAnYcstJAM6dcNA, gAJbYy);
        aAnYcstJAM6dcNA.mK94T(qeEV5ji.n84TFkA9());
        if (gAJbYy.zDWsfFRp() != null) {
            aAnYcstJAM6dcNA.dUI84(gAJbYy.zDWsfFRp());
        }
        gbFHS2(aAnYcstJAM6dcNA, gAJbYy);
        return aAnYcstJAM6dcNA;
    }

    public final void e13FQ6() {
        ajI4U();
        final RFQ3AA8 rfq3aa8 = (RFQ3AA8) wodoxfe.HicDZW.dUI84(this.jAM6dcNA);
        final Wl27nX2 wl27nX2 = (Wl27nX2) wodoxfe.HicDZW.dUI84(this.sMxPLer);
        this.rtsRj.execute(new Runnable() { // from class: nuw20tz.OhhnIqrf
            @Override // java.lang.Runnable
            public final void run() {
                rfq3aa8.eszJ2B0a(wl27nX2);
            }
        });
    }

    @Override // nuw20tz.Sk4GIh
    public void gOqrBax() {
        supclA();
    }

    public final void gbFHS2(EzDLb.AAnYcst aAnYcst, GAJbYy gAJbYy) {
        if (this.jAM6dcNA != null) {
            aAnYcst.uYRSwDm(this.n84TFkA9, gAJbYy.aXYSYCVY(), rtsRj(), rJCQt16());
        }
        EzDLb.RFQ3AA8 rfq3aa8 = this.eImdmIyv;
        if (rfq3aa8 != null) {
            rfq3aa8.aXYSYCVY();
        }
        EzDLb.RFQ3AA8 rfq3aa9 = new EzDLb.RFQ3AA8(new EzDLb.LNd998w() { // from class: nuw20tz.MCUSO
            @Override // androidx.camera.core.impl.EzDLb.LNd998w
            public final void eszJ2B0a(EzDLb ezDLb, EzDLb.W7Cnq5 w7Cnq5) {
                HUwff.zlPyDfl(this.eszJ2B0a, ezDLb, w7Cnq5);
            }
        });
        this.eImdmIyv = rfq3aa9;
        aAnYcst.n84TFkA9(rfq3aa9);
    }

    @Override // nuw20tz.Sk4GIh
    public GAJbYy hOK23P5(androidx.camera.core.impl.D4KLUvX d4KLUvX) {
        this.oyaOvpOs.dUI84(d4KLUvX);
        dhljW(vtiwnr1.W7Cnq5.eszJ2B0a(new Object[]{this.oyaOvpOs.mTWLV()}));
        return dUI84().rjljd6i().zDWsfFRp(d4KLUvX).eszJ2B0a();
    }

    public void iQPti(RFQ3AA8 rfq3aa8) {
        yRhi0ouT(eTQUrp, rfq3aa8);
    }

    @Override // nuw20tz.Sk4GIh
    public Ncz6mJ.AAnYcst jdF33N(androidx.camera.core.impl.D4KLUvX d4KLUvX) {
        return MY3jR.oZ7qYn(d4KLUvX);
    }

    @Override // nuw20tz.Sk4GIh
    public Set nyeBEo() {
        HashSet hashSet = new HashSet();
        hashSet.add(1);
        return hashSet;
    }

    @Override // nuw20tz.Sk4GIh
    public void oqgjooY(Rect rect) {
        super.oqgjooY(rect);
        ajI4U();
    }

    public final void pGHyP(androidx.camera.core.impl.QeEV5ji qeEV5ji, GAJbYy gAJbYy) {
        EzDLb.AAnYcst aAnYcstCn2fu = cn2fu(qeEV5ji, gAJbYy);
        this.oyaOvpOs = aAnYcstCn2fu;
        dhljW(vtiwnr1.W7Cnq5.eszJ2B0a(new Object[]{aAnYcstCn2fu.mTWLV()}));
    }

    public final Rect qCP0O(Size size) {
        if (gA0EO() != null) {
            return gA0EO();
        }
        if (size != null) {
            return new Rect(0, 0, size.getWidth(), size.getHeight());
        }
        return null;
    }

    public final boolean rCZ0V(androidx.camera.core.impl.QChIE25g qChIE25g) {
        return qChIE25g.jAM6dcNA() && egsKh(qChIE25g);
    }

    @Override // nuw20tz.Sk4GIh
    public Ncz6mJ sVizei(androidx.camera.core.impl.UjGBKKw ujGBKKw, Ncz6mJ.AAnYcst aAnYcst) {
        aAnYcst.aXYSYCVY().f4bPf(androidx.camera.core.impl.IDClkQ0.zPJpxWz, 34);
        return aAnYcst.ivfTYNl();
    }

    public String toString() {
        return "Preview:" + jAM6dcNA();
    }

    @Override // nuw20tz.Sk4GIh
    public Ncz6mJ uTIfLNK0(boolean z10, CkUmZ9 ckUmZ9) {
        AAnYcst aAnYcst = mK94T;
        androidx.camera.core.impl.D4KLUvX d4KLUvXEszJ2B0a = ckUmZ9.eszJ2B0a(aAnYcst.eszJ2B0a().jNLC3lHE(), 1);
        if (z10) {
            d4KLUvXEszJ2B0a = androidx.camera.core.impl.D4KLUvX.kOOHmYh(d4KLUvXEszJ2B0a, aAnYcst.eszJ2B0a());
        }
        if (d4KLUvXEszJ2B0a == null) {
            return null;
        }
        return jdF33N(d4KLUvXEszJ2B0a).ivfTYNl();
    }

    public void yRhi0ouT(Executor executor, RFQ3AA8 rfq3aa8) {
        irvr1b.LksRT6.aXYSYCVY();
        if (rfq3aa8 == null) {
            this.jAM6dcNA = null;
            f4bPf();
            return;
        }
        this.jAM6dcNA = rfq3aa8;
        this.rtsRj = executor;
        if (oZ7qYn() != null) {
            pGHyP((androidx.camera.core.impl.QeEV5ji) q1ORKN(), dUI84());
            myMyVU();
        }
        d3penA();
    }

    @Override // nuw20tz.Sk4GIh
    public GAJbYy yiLiUsMh(GAJbYy gAJbYy, GAJbYy gAJbYy2) {
        BcXKTU.eszJ2B0a("Preview", "onSuggestedStreamSpecUpdated: primaryStreamSpec = " + gAJbYy + ", secondaryStreamSpec " + gAJbYy2);
        pGHyP((androidx.camera.core.impl.QeEV5ji) q1ORKN(), gAJbYy);
        return gAJbYy;
    }
}
