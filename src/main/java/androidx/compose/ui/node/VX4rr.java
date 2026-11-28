package androidx.compose.ui.node;

import java.util.List;
import kotlin.KotlinNothingValueException;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class VX4rr {
    public final XR9Xco aXYSYCVY;
    public androidx.compose.runtime.collection.AAnYcst dUI84;
    public DrXCNOo9 eLbhX59K;
    public final EY5bX eszJ2B0a;
    public androidx.compose.ui.JQAVH.RFQ3AA8 ivfTYNl;
    public MY3jR oZ7qYn;
    public androidx.compose.runtime.collection.AAnYcst osx7Pl0E;
    public final androidx.compose.ui.JQAVH.RFQ3AA8 zDWsfFRp;

    /* JADX INFO: compiled from: Obfuscated */
    public interface AAnYcst {
    }

    /* JADX INFO: compiled from: Obfuscated */
    public final class MY3jR implements VI3TfJlk {
        public int aXYSYCVY;
        public androidx.compose.runtime.collection.AAnYcst eLbhX59K;
        public androidx.compose.ui.JQAVH.RFQ3AA8 eszJ2B0a;
        public boolean ivfTYNl;
        public androidx.compose.runtime.collection.AAnYcst zDWsfFRp;

        public MY3jR(androidx.compose.ui.JQAVH.RFQ3AA8 rfq3aa8, int i10, androidx.compose.runtime.collection.AAnYcst aAnYcst, androidx.compose.runtime.collection.AAnYcst aAnYcst2, boolean z10) {
            this.eszJ2B0a = rfq3aa8;
            this.aXYSYCVY = i10;
            this.eLbhX59K = aAnYcst;
            this.zDWsfFRp = aAnYcst2;
            this.ivfTYNl = z10;
        }

        @Override // androidx.compose.ui.node.VI3TfJlk
        public boolean aXYSYCVY(int i10, int i11) {
            return ZnYtB8l.zDWsfFRp((androidx.compose.ui.JQAVH.AAnYcst) this.eLbhX59K.oyaOvpOs()[this.aXYSYCVY + i10], (androidx.compose.ui.JQAVH.AAnYcst) this.zDWsfFRp.oyaOvpOs()[this.aXYSYCVY + i11]) != 0;
        }

        public final void dUI84(androidx.compose.ui.JQAVH.RFQ3AA8 rfq3aa8) {
            this.eszJ2B0a = rfq3aa8;
        }

        @Override // androidx.compose.ui.node.VI3TfJlk
        public void eLbhX59K(int i10) {
            int i11 = this.aXYSYCVY + i10;
            this.eszJ2B0a = VX4rr.this.dUI84((androidx.compose.ui.JQAVH.AAnYcst) this.zDWsfFRp.oyaOvpOs()[i11], this.eszJ2B0a);
            VX4rr.zDWsfFRp(VX4rr.this);
            if (!this.ivfTYNl) {
                this.eszJ2B0a.uGNMI(true);
                return;
            }
            androidx.compose.ui.JQAVH.RFQ3AA8 rfq3aa8Fxjjp3L = this.eszJ2B0a.fxjjp3L();
            Intrinsics.checkNotNull(rfq3aa8Fxjjp3L);
            DrXCNOo9 drXCNOo9XaBTL6e = rfq3aa8Fxjjp3L.xaBTL6e();
            Intrinsics.checkNotNull(drXCNOo9XaBTL6e);
            PGzD6265 pGzD6265ZDWsfFRp = Lx1jI.zDWsfFRp(this.eszJ2B0a);
            if (pGzD6265ZDWsfFRp != null) {
                AliKj1I aliKj1I = new AliKj1I(VX4rr.this.uTIfLNK0(), pGzD6265ZDWsfFRp);
                this.eszJ2B0a.mnnFu(aliKj1I);
                VX4rr.this.sMxPLer(this.eszJ2B0a, aliKj1I);
                aliKj1I.jHZuq(drXCNOo9XaBTL6e.e6rmnLZn());
                aliKj1I.vOPeUOp(drXCNOo9XaBTL6e);
                drXCNOo9XaBTL6e.jHZuq(aliKj1I);
            } else {
                this.eszJ2B0a.mnnFu(drXCNOo9XaBTL6e);
            }
            this.eszJ2B0a.cS1hSU();
            this.eszJ2B0a.gUh8W();
            TPlO3.eszJ2B0a(this.eszJ2B0a);
        }

        @Override // androidx.compose.ui.node.VI3TfJlk
        public void eszJ2B0a(int i10, int i11) {
            androidx.compose.ui.JQAVH.RFQ3AA8 rfq3aa8Fxjjp3L = this.eszJ2B0a.fxjjp3L();
            Intrinsics.checkNotNull(rfq3aa8Fxjjp3L);
            VX4rr.zDWsfFRp(VX4rr.this);
            if ((Db8eU7XV.eszJ2B0a(2) & rfq3aa8Fxjjp3L.lRish()) != 0) {
                DrXCNOo9 drXCNOo9XaBTL6e = rfq3aa8Fxjjp3L.xaBTL6e();
                Intrinsics.checkNotNull(drXCNOo9XaBTL6e);
                DrXCNOo9 drXCNOo9E6rmnLZn = drXCNOo9XaBTL6e.e6rmnLZn();
                DrXCNOo9 drXCNOo9RoOlr = drXCNOo9XaBTL6e.roOlr();
                Intrinsics.checkNotNull(drXCNOo9RoOlr);
                if (drXCNOo9E6rmnLZn != null) {
                    drXCNOo9E6rmnLZn.vOPeUOp(drXCNOo9RoOlr);
                }
                drXCNOo9RoOlr.jHZuq(drXCNOo9E6rmnLZn);
                VX4rr.this.sMxPLer(this.eszJ2B0a, drXCNOo9RoOlr);
            }
            this.eszJ2B0a = VX4rr.this.oZ7qYn(rfq3aa8Fxjjp3L);
        }

        public final void ivfTYNl(androidx.compose.runtime.collection.AAnYcst aAnYcst) {
            this.zDWsfFRp = aAnYcst;
        }

        public final void oZ7qYn(int i10) {
            this.aXYSYCVY = i10;
        }

        public final void osx7Pl0E(androidx.compose.runtime.collection.AAnYcst aAnYcst) {
            this.eLbhX59K = aAnYcst;
        }

        public final void rjljd6i(boolean z10) {
            this.ivfTYNl = z10;
        }

        @Override // androidx.compose.ui.node.VI3TfJlk
        public void zDWsfFRp(int i10, int i11) {
            androidx.compose.ui.JQAVH.RFQ3AA8 rfq3aa8Fxjjp3L = this.eszJ2B0a.fxjjp3L();
            Intrinsics.checkNotNull(rfq3aa8Fxjjp3L);
            this.eszJ2B0a = rfq3aa8Fxjjp3L;
            androidx.compose.runtime.collection.AAnYcst aAnYcst = this.eLbhX59K;
            androidx.compose.ui.JQAVH.AAnYcst aAnYcst2 = (androidx.compose.ui.JQAVH.AAnYcst) aAnYcst.oyaOvpOs()[this.aXYSYCVY + i10];
            androidx.compose.runtime.collection.AAnYcst aAnYcst3 = this.zDWsfFRp;
            androidx.compose.ui.JQAVH.AAnYcst aAnYcst4 = (androidx.compose.ui.JQAVH.AAnYcst) aAnYcst3.oyaOvpOs()[this.aXYSYCVY + i11];
            if (Intrinsics.areEqual(aAnYcst2, aAnYcst4)) {
                VX4rr.zDWsfFRp(VX4rr.this);
            } else {
                VX4rr.this.z3luKc(aAnYcst2, aAnYcst4, this.eszJ2B0a);
                VX4rr.zDWsfFRp(VX4rr.this);
            }
        }
    }

    public VX4rr(EY5bX eY5bX) {
        this.eszJ2B0a = eY5bX;
        XR9Xco xR9Xco = new XR9Xco(eY5bX);
        this.aXYSYCVY = xR9Xco;
        this.eLbhX59K = xR9Xco;
        LzHtV lzHtVDPwO8aR = xR9Xco.yFlnvGrD();
        this.zDWsfFRp = lzHtVDPwO8aR;
        this.ivfTYNl = lzHtVDPwO8aR;
    }

    public static final /* synthetic */ AAnYcst zDWsfFRp(VX4rr vX4rr) {
        vX4rr.getClass();
        return null;
    }

    public final androidx.compose.ui.JQAVH.RFQ3AA8 bsO5Vo() {
        if (!(this.ivfTYNl != ZnYtB8l.eszJ2B0a)) {
            hery3p.MY3jR.aXYSYCVY("padChain called on already padded chain");
        }
        androidx.compose.ui.JQAVH.RFQ3AA8 rfq3aa8 = this.ivfTYNl;
        rfq3aa8.ouycaSm(ZnYtB8l.eszJ2B0a);
        ZnYtB8l.eszJ2B0a.eeGvX4e(rfq3aa8);
        return ZnYtB8l.eszJ2B0a;
    }

    public final androidx.compose.ui.JQAVH.RFQ3AA8 c1pvtY(androidx.compose.ui.JQAVH.RFQ3AA8 rfq3aa8) {
        androidx.compose.ui.JQAVH.RFQ3AA8 rfq3aa8Fxjjp3L = rfq3aa8.fxjjp3L();
        androidx.compose.ui.JQAVH.RFQ3AA8 rfq3aa8ROicYIrx = rfq3aa8.rOicYIrx();
        if (rfq3aa8Fxjjp3L != null) {
            rfq3aa8Fxjjp3L.ouycaSm(rfq3aa8ROicYIrx);
            rfq3aa8.eeGvX4e(null);
        }
        if (rfq3aa8ROicYIrx != null) {
            rfq3aa8ROicYIrx.eeGvX4e(rfq3aa8Fxjjp3L);
            rfq3aa8.ouycaSm(null);
        }
        Intrinsics.checkNotNull(rfq3aa8ROicYIrx);
        return rfq3aa8ROicYIrx;
    }

    public final androidx.compose.ui.JQAVH.RFQ3AA8 dUI84(androidx.compose.ui.JQAVH.AAnYcst aAnYcst, androidx.compose.ui.JQAVH.RFQ3AA8 rfq3aa8) {
        androidx.compose.ui.JQAVH.RFQ3AA8 rfq3aa9;
        if (aAnYcst instanceof Kuh1mAB7) {
            rfq3aa9 = ((Kuh1mAB7) aAnYcst).zDWsfFRp();
            rfq3aa9.o8XBpFs(TPlO3.oZ7qYn(rfq3aa9));
        } else {
            rfq3aa9 = new RFQ3AA8(aAnYcst);
        }
        if (rfq3aa9.aaT6EaG()) {
            hery3p.MY3jR.aXYSYCVY("A ModifierNodeElement cannot return an already attached node from create() ");
        }
        rfq3aa9.uGNMI(true);
        return rtsRj(rfq3aa9, rfq3aa8);
    }

    public final void eImdmIyv() {
        for (androidx.compose.ui.JQAVH.RFQ3AA8 rfq3aa8MTWLV = mTWLV(); rfq3aa8MTWLV != null; rfq3aa8MTWLV = rfq3aa8MTWLV.rOicYIrx()) {
            if (rfq3aa8MTWLV.aaT6EaG()) {
                rfq3aa8MTWLV.rJZoEBN();
            }
        }
        eTQUrp();
        n84TFkA9();
    }

    public final void eTQUrp() {
        for (androidx.compose.ui.JQAVH.RFQ3AA8 rfq3aa8MTWLV = mTWLV(); rfq3aa8MTWLV != null; rfq3aa8MTWLV = rfq3aa8MTWLV.rOicYIrx()) {
            if (rfq3aa8MTWLV.aaT6EaG()) {
                rfq3aa8MTWLV.kYt7w();
            }
        }
    }

    public final void fk0tr(androidx.compose.ui.JQAVH jqavh) {
        VX4rr vX4rr;
        androidx.compose.ui.JQAVH.RFQ3AA8 rfq3aa8BsO5Vo = bsO5Vo();
        androidx.compose.runtime.collection.AAnYcst aAnYcst = this.osx7Pl0E;
        int i10 = 0;
        int iBsO5Vo = aAnYcst != null ? aAnYcst.bsO5Vo() : 0;
        androidx.compose.runtime.collection.AAnYcst aAnYcst2 = this.dUI84;
        if (aAnYcst2 == null) {
            aAnYcst2 = new androidx.compose.runtime.collection.AAnYcst(new androidx.compose.ui.JQAVH.AAnYcst[16], 0);
        }
        androidx.compose.runtime.collection.AAnYcst aAnYcstIvfTYNl = ZnYtB8l.ivfTYNl(jqavh, aAnYcst2);
        androidx.compose.runtime.collection.AAnYcst aAnYcst3 = null;
        if (aAnYcstIvfTYNl.bsO5Vo() == iBsO5Vo) {
            androidx.compose.ui.JQAVH.RFQ3AA8 rfq3aa8Fxjjp3L = rfq3aa8BsO5Vo.fxjjp3L();
            int i11 = 0;
            while (rfq3aa8Fxjjp3L != null && i11 < iBsO5Vo) {
                if (aAnYcst == null) {
                    hery3p.MY3jR.eLbhX59K("expected prior modifier list to be non-empty");
                    throw new KotlinNothingValueException();
                }
                androidx.compose.ui.JQAVH.AAnYcst aAnYcst4 = (androidx.compose.ui.JQAVH.AAnYcst) aAnYcst.oyaOvpOs()[i11];
                androidx.compose.ui.JQAVH.AAnYcst aAnYcst5 = (androidx.compose.ui.JQAVH.AAnYcst) aAnYcstIvfTYNl.oyaOvpOs()[i11];
                int iZDWsfFRp = ZnYtB8l.zDWsfFRp(aAnYcst4, aAnYcst5);
                if (iZDWsfFRp == 0) {
                    rfq3aa8Fxjjp3L = rfq3aa8Fxjjp3L.rOicYIrx();
                    break;
                }
                if (iZDWsfFRp == 1) {
                    z3luKc(aAnYcst4, aAnYcst5, rfq3aa8Fxjjp3L);
                }
                rfq3aa8Fxjjp3L = rfq3aa8Fxjjp3L.fxjjp3L();
                i11++;
            }
            androidx.compose.ui.JQAVH.RFQ3AA8 rfq3aa8 = rfq3aa8Fxjjp3L;
            if (i11 >= iBsO5Vo) {
                vX4rr = this;
            } else {
                if (aAnYcst == null) {
                    hery3p.MY3jR.eLbhX59K("expected prior modifier list to be non-empty");
                    throw new KotlinNothingValueException();
                }
                if (rfq3aa8 == null) {
                    hery3p.MY3jR.eLbhX59K("structuralUpdate requires a non-null tail");
                    throw new KotlinNothingValueException();
                }
                vX4rr = this;
                vX4rr.nyeBEo(i11, aAnYcst, aAnYcstIvfTYNl, rfq3aa8, !this.eszJ2B0a.z3luKc());
                i10 = 1;
            }
        } else {
            vX4rr = this;
            if (vX4rr.eszJ2B0a.z3luKc() && iBsO5Vo == 0) {
                androidx.compose.ui.JQAVH.RFQ3AA8 rfq3aa8DUI84 = rfq3aa8BsO5Vo;
                while (i10 < aAnYcstIvfTYNl.bsO5Vo()) {
                    rfq3aa8DUI84 = dUI84((androidx.compose.ui.JQAVH.AAnYcst) aAnYcstIvfTYNl.oyaOvpOs()[i10], rfq3aa8DUI84);
                    i10++;
                }
                wtGiK9b();
            } else if (aAnYcstIvfTYNl.bsO5Vo() != 0) {
                if (aAnYcst == null) {
                    aAnYcst = new androidx.compose.runtime.collection.AAnYcst(new androidx.compose.ui.JQAVH.AAnYcst[16], 0);
                }
                androidx.compose.runtime.collection.AAnYcst aAnYcst6 = aAnYcst;
                vX4rr.nyeBEo(0, aAnYcst6, aAnYcstIvfTYNl, rfq3aa8BsO5Vo, !vX4rr.eszJ2B0a.z3luKc());
                vX4rr = vX4rr;
                aAnYcst = aAnYcst6;
            } else {
                if (aAnYcst == null) {
                    hery3p.MY3jR.eLbhX59K("expected prior modifier list to be non-empty");
                    throw new KotlinNothingValueException();
                }
                androidx.compose.ui.JQAVH.RFQ3AA8 rfq3aa8Fxjjp3L2 = rfq3aa8BsO5Vo.fxjjp3L();
                for (int i12 = 0; rfq3aa8Fxjjp3L2 != null && i12 < aAnYcst.bsO5Vo(); i12++) {
                    rfq3aa8Fxjjp3L2 = oZ7qYn(rfq3aa8Fxjjp3L2).fxjjp3L();
                }
                XR9Xco xR9Xco = vX4rr.aXYSYCVY;
                EY5bX eY5bXRCZ0V = vX4rr.eszJ2B0a.rCZ0V();
                xR9Xco.jHZuq(eY5bXRCZ0V != null ? eY5bXRCZ0V.m7KrVcu() : null);
                vX4rr.eLbhX59K = vX4rr.aXYSYCVY;
            }
            i10 = 1;
        }
        vX4rr.osx7Pl0E = aAnYcstIvfTYNl;
        if (aAnYcst != null) {
            aAnYcst.q1ORKN();
            aAnYcst3 = aAnYcst;
        }
        vX4rr.dUI84 = aAnYcst3;
        vX4rr.ivfTYNl = gA0EO(rfq3aa8BsO5Vo);
        if (i10 != 0) {
            jdF33N();
        }
    }

    public final androidx.compose.ui.JQAVH.RFQ3AA8 gA0EO(androidx.compose.ui.JQAVH.RFQ3AA8 rfq3aa8) {
        if (!(rfq3aa8 == ZnYtB8l.eszJ2B0a)) {
            hery3p.MY3jR.aXYSYCVY("trimChain called on already trimmed chain");
        }
        androidx.compose.ui.JQAVH.RFQ3AA8 rfq3aa8Fxjjp3L = ZnYtB8l.eszJ2B0a.fxjjp3L();
        if (rfq3aa8Fxjjp3L == null) {
            rfq3aa8Fxjjp3L = this.zDWsfFRp;
        }
        rfq3aa8Fxjjp3L.ouycaSm(null);
        ZnYtB8l.eszJ2B0a.eeGvX4e(null);
        ZnYtB8l.eszJ2B0a.eGN7m5(-1);
        ZnYtB8l.eszJ2B0a.mnnFu(null);
        if (!(rfq3aa8Fxjjp3L != ZnYtB8l.eszJ2B0a)) {
            hery3p.MY3jR.aXYSYCVY("trimChain did not update the head");
        }
        return rfq3aa8Fxjjp3L;
    }

    public final boolean jAM6dcNA(int i10) {
        return (i10 & rjljd6i()) != 0;
    }

    public final void jdF33N() {
        DrXCNOo9 aliKj1I;
        DrXCNOo9 drXCNOo9 = this.aXYSYCVY;
        for (androidx.compose.ui.JQAVH.RFQ3AA8 rfq3aa8ROicYIrx = this.zDWsfFRp.rOicYIrx(); rfq3aa8ROicYIrx != null; rfq3aa8ROicYIrx = rfq3aa8ROicYIrx.rOicYIrx()) {
            PGzD6265 pGzD6265ZDWsfFRp = Lx1jI.zDWsfFRp(rfq3aa8ROicYIrx);
            if (pGzD6265ZDWsfFRp != null) {
                if (rfq3aa8ROicYIrx.xaBTL6e() != null) {
                    DrXCNOo9 drXCNOo9XaBTL6e = rfq3aa8ROicYIrx.xaBTL6e();
                    Intrinsics.checkNotNull(drXCNOo9XaBTL6e, "null cannot be cast to non-null type androidx.compose.ui.node.LayoutModifierNodeCoordinator");
                    aliKj1I = (AliKj1I) drXCNOo9XaBTL6e;
                    PGzD6265 pGzD6265F65E22u = aliKj1I.f65E22u();
                    aliKj1I.yTRok27e(pGzD6265ZDWsfFRp);
                    if (pGzD6265F65E22u != rfq3aa8ROicYIrx) {
                        aliKj1I.smw6jwGK();
                    }
                } else {
                    aliKj1I = new AliKj1I(this.eszJ2B0a, pGzD6265ZDWsfFRp);
                    rfq3aa8ROicYIrx.mnnFu(aliKj1I);
                }
                drXCNOo9.jHZuq(aliKj1I);
                aliKj1I.vOPeUOp(drXCNOo9);
                drXCNOo9 = aliKj1I;
            } else {
                rfq3aa8ROicYIrx.mnnFu(drXCNOo9);
            }
        }
        EY5bX eY5bXRCZ0V = this.eszJ2B0a.rCZ0V();
        drXCNOo9.jHZuq(eY5bXRCZ0V != null ? eY5bXRCZ0V.m7KrVcu() : null);
        this.eLbhX59K = drXCNOo9;
    }

    public final void mK94T() {
        for (androidx.compose.ui.JQAVH.RFQ3AA8 rfq3aa8QLLw0g = qLLw0g(); rfq3aa8QLLw0g != null; rfq3aa8QLLw0g = rfq3aa8QLLw0g.fxjjp3L()) {
            rfq3aa8QLLw0g.gUh8W();
            if (rfq3aa8QLLw0g.lLajV96G()) {
                TPlO3.eszJ2B0a(rfq3aa8QLLw0g);
            }
            if (rfq3aa8QLLw0g.rGuJugJ()) {
                TPlO3.ivfTYNl(rfq3aa8QLLw0g);
            }
            rfq3aa8QLLw0g.uGNMI(false);
            rfq3aa8QLLw0g.jcL6PiUV(false);
        }
    }

    public final androidx.compose.ui.JQAVH.RFQ3AA8 mTWLV() {
        return this.zDWsfFRp;
    }

    public final void n84TFkA9() {
        for (androidx.compose.ui.JQAVH.RFQ3AA8 rfq3aa8MTWLV = mTWLV(); rfq3aa8MTWLV != null; rfq3aa8MTWLV = rfq3aa8MTWLV.rOicYIrx()) {
            if (rfq3aa8MTWLV.aaT6EaG()) {
                rfq3aa8MTWLV.hOufK();
            }
        }
    }

    public final void nyeBEo(int i10, androidx.compose.runtime.collection.AAnYcst aAnYcst, androidx.compose.runtime.collection.AAnYcst aAnYcst2, androidx.compose.ui.JQAVH.RFQ3AA8 rfq3aa8, boolean z10) {
        ZQB7k.ivfTYNl(aAnYcst.bsO5Vo() - i10, aAnYcst2.bsO5Vo() - i10, zPJpxWz(rfq3aa8, i10, aAnYcst, aAnYcst2, z10));
        wtGiK9b();
    }

    public final androidx.compose.ui.JQAVH.RFQ3AA8 oZ7qYn(androidx.compose.ui.JQAVH.RFQ3AA8 rfq3aa8) {
        if (rfq3aa8.aaT6EaG()) {
            TPlO3.zDWsfFRp(rfq3aa8);
            rfq3aa8.kYt7w();
            rfq3aa8.hOufK();
        }
        return c1pvtY(rfq3aa8);
    }

    public final void oyaOvpOs() {
        for (androidx.compose.ui.JQAVH.RFQ3AA8 rfq3aa8QLLw0g = qLLw0g(); rfq3aa8QLLw0g != null; rfq3aa8QLLw0g = rfq3aa8QLLw0g.fxjjp3L()) {
            rfq3aa8QLLw0g.cS1hSU();
        }
    }

    public final XR9Xco q1ORKN() {
        return this.aXYSYCVY;
    }

    public final androidx.compose.ui.JQAVH.RFQ3AA8 qLLw0g() {
        return this.ivfTYNl;
    }

    public final boolean rJCQt16(int i10) {
        return (i10 & rjljd6i()) != 0;
    }

    public final int rjljd6i() {
        return this.ivfTYNl.zY0gbzI();
    }

    public final androidx.compose.ui.JQAVH.RFQ3AA8 rtsRj(androidx.compose.ui.JQAVH.RFQ3AA8 rfq3aa8, androidx.compose.ui.JQAVH.RFQ3AA8 rfq3aa9) {
        androidx.compose.ui.JQAVH.RFQ3AA8 rfq3aa8Fxjjp3L = rfq3aa9.fxjjp3L();
        if (rfq3aa8Fxjjp3L != null) {
            rfq3aa8Fxjjp3L.ouycaSm(rfq3aa8);
            rfq3aa8.eeGvX4e(rfq3aa8Fxjjp3L);
        }
        rfq3aa9.eeGvX4e(rfq3aa8);
        rfq3aa8.ouycaSm(rfq3aa9);
        return rfq3aa8;
    }

    public final void sMxPLer(androidx.compose.ui.JQAVH.RFQ3AA8 rfq3aa8, DrXCNOo9 drXCNOo9) {
        for (androidx.compose.ui.JQAVH.RFQ3AA8 rfq3aa8ROicYIrx = rfq3aa8.rOicYIrx(); rfq3aa8ROicYIrx != null; rfq3aa8ROicYIrx = rfq3aa8ROicYIrx.rOicYIrx()) {
            if (rfq3aa8ROicYIrx == ZnYtB8l.eszJ2B0a) {
                EY5bX eY5bXRCZ0V = this.eszJ2B0a.rCZ0V();
                drXCNOo9.jHZuq(eY5bXRCZ0V != null ? eY5bXRCZ0V.m7KrVcu() : null);
                this.eLbhX59K = drXCNOo9;
                return;
            } else {
                if ((Db8eU7XV.eszJ2B0a(2) & rfq3aa8ROicYIrx.lRish()) != 0) {
                    return;
                }
                rfq3aa8ROicYIrx.mnnFu(drXCNOo9);
            }
        }
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append("[");
        if (this.ivfTYNl == this.zDWsfFRp) {
            sb2.append("]");
        } else {
            for (androidx.compose.ui.JQAVH.RFQ3AA8 rfq3aa8QLLw0g = qLLw0g(); rfq3aa8QLLw0g != null && rfq3aa8QLLw0g != mTWLV(); rfq3aa8QLLw0g = rfq3aa8QLLw0g.fxjjp3L()) {
                sb2.append(String.valueOf(rfq3aa8QLLw0g));
                if (rfq3aa8QLLw0g.fxjjp3L() == this.zDWsfFRp) {
                    sb2.append("]");
                    break;
                }
                sb2.append(",");
            }
        }
        String string = sb2.toString();
        Intrinsics.checkNotNullExpressionValue(string, "StringBuilder().apply(builderAction).toString()");
        return string;
    }

    public final EY5bX uTIfLNK0() {
        return this.eszJ2B0a;
    }

    public final List uYRSwDm() {
        androidx.compose.runtime.collection.AAnYcst aAnYcst = this.osx7Pl0E;
        if (aAnYcst == null) {
            return CollectionsKt.emptyList();
        }
        int i10 = 0;
        androidx.compose.runtime.collection.AAnYcst aAnYcst2 = new androidx.compose.runtime.collection.AAnYcst(new androidx.compose.ui.layout.BgOcqi[aAnYcst.bsO5Vo()], 0);
        androidx.compose.ui.JQAVH.RFQ3AA8 rfq3aa8QLLw0g = qLLw0g();
        while (rfq3aa8QLLw0g != null && rfq3aa8QLLw0g != mTWLV()) {
            DrXCNOo9 drXCNOo9XaBTL6e = rfq3aa8QLLw0g.xaBTL6e();
            if (drXCNOo9XaBTL6e == null) {
                throw new IllegalArgumentException("getModifierInfo called on node with no coordinator");
            }
            FtRxP0tp ftRxP0tpRFPiQv6 = drXCNOo9XaBTL6e.rFPiQv6();
            FtRxP0tp ftRxP0tpRFPiQv7 = this.aXYSYCVY.rFPiQv6();
            androidx.compose.ui.JQAVH.RFQ3AA8 rfq3aa8Fxjjp3L = rfq3aa8QLLw0g.fxjjp3L();
            if (rfq3aa8Fxjjp3L != this.zDWsfFRp || rfq3aa8QLLw0g.xaBTL6e() == rfq3aa8Fxjjp3L.xaBTL6e()) {
                ftRxP0tpRFPiQv7 = null;
            }
            if (ftRxP0tpRFPiQv6 == null) {
                ftRxP0tpRFPiQv6 = ftRxP0tpRFPiQv7;
            }
            aAnYcst2.eLbhX59K(new androidx.compose.ui.layout.BgOcqi((androidx.compose.ui.JQAVH) aAnYcst.oyaOvpOs()[i10], drXCNOo9XaBTL6e, ftRxP0tpRFPiQv6));
            rfq3aa8QLLw0g = rfq3aa8QLLw0g.fxjjp3L();
            i10++;
        }
        return aAnYcst2.qLLw0g();
    }

    public final void wtGiK9b() {
        int iLRish = 0;
        for (androidx.compose.ui.JQAVH.RFQ3AA8 rfq3aa8ROicYIrx = this.zDWsfFRp.rOicYIrx(); rfq3aa8ROicYIrx != null && rfq3aa8ROicYIrx != ZnYtB8l.eszJ2B0a; rfq3aa8ROicYIrx = rfq3aa8ROicYIrx.rOicYIrx()) {
            iLRish |= rfq3aa8ROicYIrx.lRish();
            rfq3aa8ROicYIrx.eGN7m5(iLRish);
        }
    }

    public final DrXCNOo9 yxejkub() {
        return this.eLbhX59K;
    }

    public final void z3luKc(androidx.compose.ui.JQAVH.AAnYcst aAnYcst, androidx.compose.ui.JQAVH.AAnYcst aAnYcst2, androidx.compose.ui.JQAVH.RFQ3AA8 rfq3aa8) {
        if ((aAnYcst instanceof Kuh1mAB7) && (aAnYcst2 instanceof Kuh1mAB7)) {
            ZnYtB8l.osx7Pl0E((Kuh1mAB7) aAnYcst2, rfq3aa8);
            if (rfq3aa8.aaT6EaG()) {
                TPlO3.ivfTYNl(rfq3aa8);
                return;
            } else {
                rfq3aa8.jcL6PiUV(true);
                return;
            }
        }
        if (!(rfq3aa8 instanceof RFQ3AA8)) {
            throw new IllegalStateException("Unknown Modifier.Node type");
        }
        ((RFQ3AA8) rfq3aa8).ytuWpJ(aAnYcst2);
        if (rfq3aa8.aaT6EaG()) {
            TPlO3.ivfTYNl(rfq3aa8);
        } else {
            rfq3aa8.jcL6PiUV(true);
        }
    }

    public final MY3jR zPJpxWz(androidx.compose.ui.JQAVH.RFQ3AA8 rfq3aa8, int i10, androidx.compose.runtime.collection.AAnYcst aAnYcst, androidx.compose.runtime.collection.AAnYcst aAnYcst2, boolean z10) {
        MY3jR mY3jR = this.oZ7qYn;
        if (mY3jR == null) {
            MY3jR mY3jR2 = new MY3jR(rfq3aa8, i10, aAnYcst, aAnYcst2, z10);
            this.oZ7qYn = mY3jR2;
            return mY3jR2;
        }
        mY3jR.dUI84(rfq3aa8);
        mY3jR.oZ7qYn(i10);
        mY3jR.osx7Pl0E(aAnYcst);
        mY3jR.ivfTYNl(aAnYcst2);
        mY3jR.rjljd6i(z10);
        return mY3jR;
    }
}
