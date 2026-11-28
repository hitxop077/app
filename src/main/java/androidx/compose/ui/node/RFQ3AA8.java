package androidx.compose.ui.node;

import java.util.HashSet;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class RFQ3AA8 extends androidx.compose.ui.JQAVH.RFQ3AA8 implements PGzD6265, NUIvmoc, OhhnIqrf, Wg91SLQ, androidx.compose.ui.modifier.GU39Hcg, androidx.compose.ui.modifier.Lx1jI, CPitRVD, IMpOqqn, AXWzg4r, androidx.compose.ui.focus.W7Cnq5, androidx.compose.ui.focus.JmXmcSi, androidx.compose.ui.focus.IMpOqqn, VaiTyLF, androidx.compose.ui.draw.LNd998w {
    public boolean cOkM2;
    public androidx.compose.ui.layout.Jg4Z0Io9 lw3QOa;
    public androidx.compose.ui.modifier.MY3jR sRtu3PUY;
    public androidx.compose.ui.JQAVH.AAnYcst xnFvJEz;
    public HashSet ytgMq;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst extends Lambda implements Function0 {
        public AAnYcst() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Object invoke() {
            m216invoke();
            return Unit.INSTANCE;
        }

        /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
        public final void m216invoke() {
            androidx.compose.ui.JQAVH.AAnYcst aAnYcstMbqfW = RFQ3AA8.this.mbqfW();
            Intrinsics.checkNotNull(aAnYcstMbqfW, "null cannot be cast to non-null type androidx.compose.ui.modifier.ModifierLocalConsumer");
            ((androidx.compose.ui.modifier.LNd998w) aAnYcstMbqfW).oZ7qYn(RFQ3AA8.this);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR extends Lambda implements Function0 {
        public MY3jR() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Object invoke() {
            m217invoke();
            return Unit.INSTANCE;
        }

        /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
        public final void m217invoke() {
            RFQ3AA8.this.xtQACAHT();
        }
    }

    public RFQ3AA8(androidx.compose.ui.JQAVH.AAnYcst aAnYcst) {
        o8XBpFs(TPlO3.osx7Pl0E(aAnYcst));
        this.xnFvJEz = aAnYcst;
        this.cOkM2 = true;
        this.ytgMq = new HashSet();
    }

    public final HashSet aJzbOa5L() {
        return this.ytgMq;
    }

    @Override // androidx.compose.ui.node.Wg91SLQ
    public void ax4dV() {
        androidx.compose.ui.JQAVH.AAnYcst aAnYcst = this.xnFvJEz;
        Intrinsics.checkNotNull(aAnYcst, "null cannot be cast to non-null type androidx.compose.ui.input.pointer.PointerInputModifier");
        ((androidx.compose.ui.input.pointer.Qq2TyU2J) aAnYcst).rjljd6i().zDWsfFRp();
    }

    @Override // androidx.compose.ui.node.PGzD6265
    public int bsO5Vo(androidx.compose.ui.layout.NUIvmoc nUIvmoc, androidx.compose.ui.layout.Gyx10a gyx10a, int i10) {
        androidx.compose.ui.JQAVH.AAnYcst aAnYcst = this.xnFvJEz;
        Intrinsics.checkNotNull(aAnYcst, "null cannot be cast to non-null type androidx.compose.ui.layout.LayoutModifier");
        return ((androidx.compose.ui.layout.AliKj1I) aAnYcst).bsO5Vo(nUIvmoc, gyx10a, i10);
    }

    @Override // androidx.compose.ui.modifier.GU39Hcg
    public androidx.compose.ui.modifier.W7Cnq5 bzHsCEa() {
        androidx.compose.ui.modifier.MY3jR mY3jR = this.sRtu3PUY;
        return mY3jR != null ? mY3jR : androidx.compose.ui.modifier.HicDZW.eszJ2B0a();
    }

    @Override // androidx.compose.ui.node.VaiTyLF
    public boolean cn2fu() {
        return aaT6EaG();
    }

    @Override // androidx.compose.ui.node.PGzD6265
    public int eImdmIyv(androidx.compose.ui.layout.NUIvmoc nUIvmoc, androidx.compose.ui.layout.Gyx10a gyx10a, int i10) {
        androidx.compose.ui.JQAVH.AAnYcst aAnYcst = this.xnFvJEz;
        Intrinsics.checkNotNull(aAnYcst, "null cannot be cast to non-null type androidx.compose.ui.layout.LayoutModifier");
        return ((androidx.compose.ui.layout.AliKj1I) aAnYcst).eImdmIyv(nUIvmoc, gyx10a, i10);
    }

    @Override // androidx.compose.ui.node.AXWzg4r
    public void egsKh(androidx.compose.ui.layout.Jg4Z0Io9 jg4Z0Io9) {
        androidx.compose.ui.JQAVH.AAnYcst aAnYcst = this.xnFvJEz;
        Intrinsics.checkNotNull(aAnYcst, "null cannot be cast to non-null type androidx.compose.ui.layout.OnGloballyPositionedModifier");
        ((androidx.compose.ui.layout.ZQB7k) aAnYcst).egsKh(jg4Z0Io9);
    }

    @Override // androidx.compose.ui.draw.LNd998w
    public long eszJ2B0a() {
        return fxz8mb.O5Z56VT6.ivfTYNl(Lx1jI.oZ7qYn(this, Db8eU7XV.eszJ2B0a(128)).aXYSYCVY());
    }

    @Override // androidx.compose.ui.node.CPitRVD
    public Object fk0tr(fxz8mb.LNd998w lNd998w, Object obj) {
        androidx.compose.ui.JQAVH.AAnYcst aAnYcst = this.xnFvJEz;
        Intrinsics.checkNotNull(aAnYcst, "null cannot be cast to non-null type androidx.compose.ui.layout.ParentDataModifier");
        return ((androidx.compose.ui.layout.Db8eU7XV) aAnYcst).fk0tr(lNd998w, obj);
    }

    @Override // androidx.compose.ui.node.PGzD6265
    public int gA0EO(androidx.compose.ui.layout.NUIvmoc nUIvmoc, androidx.compose.ui.layout.Gyx10a gyx10a, int i10) {
        androidx.compose.ui.JQAVH.AAnYcst aAnYcst = this.xnFvJEz;
        Intrinsics.checkNotNull(aAnYcst, "null cannot be cast to non-null type androidx.compose.ui.layout.LayoutModifier");
        return ((androidx.compose.ui.layout.AliKj1I) aAnYcst).gA0EO(nUIvmoc, gyx10a, i10);
    }

    @Override // androidx.compose.ui.draw.LNd998w
    public fxz8mb.LNd998w getDensity() {
        return Lx1jI.uTIfLNK0(this).ydGaB1bU();
    }

    @Override // androidx.compose.ui.draw.LNd998w
    public fxz8mb.AXWzg4r getLayoutDirection() {
        return Lx1jI.uTIfLNK0(this).getLayoutDirection();
    }

    @Override // androidx.compose.ui.node.Wg91SLQ
    public boolean hOK23P5() {
        androidx.compose.ui.JQAVH.AAnYcst aAnYcst = this.xnFvJEz;
        Intrinsics.checkNotNull(aAnYcst, "null cannot be cast to non-null type androidx.compose.ui.input.pointer.PointerInputModifier");
        return ((androidx.compose.ui.input.pointer.Qq2TyU2J) aAnYcst).rjljd6i().eszJ2B0a();
    }

    public final void j7Fl83(androidx.compose.ui.modifier.JQAVH jqavh) {
        androidx.compose.ui.modifier.MY3jR mY3jR = this.sRtu3PUY;
        if (mY3jR != null && mY3jR.eszJ2B0a(jqavh.getKey())) {
            mY3jR.zDWsfFRp(jqavh);
            Lx1jI.uYRSwDm(this).getModifierLocalManager().osx7Pl0E(this, jqavh.getKey());
        } else {
            this.sRtu3PUY = new androidx.compose.ui.modifier.MY3jR(jqavh);
            if (LNd998w.zDWsfFRp(this)) {
                Lx1jI.uYRSwDm(this).getModifierLocalManager().eszJ2B0a(this, jqavh.getKey());
            }
        }
    }

    @Override // androidx.compose.ui.node.NUIvmoc
    public void jAM6dcNA(androidx.compose.ui.graphics.drawscope.RFQ3AA8 rfq3aa8) {
        androidx.compose.ui.JQAVH.AAnYcst aAnYcst = this.xnFvJEz;
        Intrinsics.checkNotNull(aAnYcst, "null cannot be cast to non-null type androidx.compose.ui.draw.DrawModifier");
        ((androidx.compose.ui.draw.JQAVH) aAnYcst).jAM6dcNA(rfq3aa8);
    }

    @Override // androidx.compose.ui.node.Wg91SLQ
    public void k85yoboL(androidx.compose.ui.input.pointer.U080F u080f, androidx.compose.ui.input.pointer.Gyx10a gyx10a, long j10) {
        androidx.compose.ui.JQAVH.AAnYcst aAnYcst = this.xnFvJEz;
        Intrinsics.checkNotNull(aAnYcst, "null cannot be cast to non-null type androidx.compose.ui.input.pointer.PointerInputModifier");
        ((androidx.compose.ui.input.pointer.Qq2TyU2J) aAnYcst).rjljd6i().ivfTYNl(u080f, gyx10a, j10);
    }

    @Override // androidx.compose.ui.JQAVH.RFQ3AA8
    public void lJEvO() {
        mtvoSHYx();
    }

    @Override // androidx.compose.ui.JQAVH.RFQ3AA8
    public void m8rcW6() {
        ygu2r(true);
    }

    public final androidx.compose.ui.JQAVH.AAnYcst mbqfW() {
        return this.xnFvJEz;
    }

    public final void mpAwBV() {
        this.cOkM2 = true;
        O5Z56VT6.eszJ2B0a(this);
    }

    public final void mtvoSHYx() {
        if (!aaT6EaG()) {
            hery3p.MY3jR.aXYSYCVY("unInitializeModifier called on unattached node");
        }
        androidx.compose.ui.JQAVH.AAnYcst aAnYcst = this.xnFvJEz;
        if ((Db8eU7XV.eszJ2B0a(32) & lRish()) != 0) {
            if (aAnYcst instanceof androidx.compose.ui.modifier.JQAVH) {
                Lx1jI.uYRSwDm(this).getModifierLocalManager().zDWsfFRp(this, ((androidx.compose.ui.modifier.JQAVH) aAnYcst).getKey());
            }
            if (aAnYcst instanceof androidx.compose.ui.modifier.LNd998w) {
                ((androidx.compose.ui.modifier.LNd998w) aAnYcst).oZ7qYn(LNd998w.eszJ2B0a);
            }
        }
        if ((Db8eU7XV.eszJ2B0a(8) & lRish()) != 0) {
            Lx1jI.uYRSwDm(this).c1pvtY();
        }
    }

    @Override // androidx.compose.ui.focus.W7Cnq5
    public void o2Yc6s8(androidx.compose.ui.focus.ItX6BnZf itX6BnZf) {
        androidx.compose.ui.JQAVH.AAnYcst aAnYcst = this.xnFvJEz;
        hery3p.MY3jR.aXYSYCVY("onFocusEvent called on wrong node");
        android.support.v4.media.MY3jR.eszJ2B0a(aAnYcst);
        throw null;
    }

    @Override // androidx.compose.ui.node.PGzD6265
    public androidx.compose.ui.layout.O0DWnU osx7Pl0E(androidx.compose.ui.layout.QLaNltKD qLaNltKD, androidx.compose.ui.layout.QChIE25g qChIE25g, long j10) {
        androidx.compose.ui.JQAVH.AAnYcst aAnYcst = this.xnFvJEz;
        Intrinsics.checkNotNull(aAnYcst, "null cannot be cast to non-null type androidx.compose.ui.layout.LayoutModifier");
        return ((androidx.compose.ui.layout.AliKj1I) aAnYcst).osx7Pl0E(qLaNltKD, qChIE25g, j10);
    }

    @Override // androidx.compose.ui.node.PGzD6265
    public int oyaOvpOs(androidx.compose.ui.layout.NUIvmoc nUIvmoc, androidx.compose.ui.layout.Gyx10a gyx10a, int i10) {
        androidx.compose.ui.JQAVH.AAnYcst aAnYcst = this.xnFvJEz;
        Intrinsics.checkNotNull(aAnYcst, "null cannot be cast to non-null type androidx.compose.ui.layout.LayoutModifier");
        return ((androidx.compose.ui.layout.AliKj1I) aAnYcst).oyaOvpOs(nUIvmoc, gyx10a, i10);
    }

    @Override // androidx.compose.ui.node.NUIvmoc
    public void pIeOLUO0() {
        this.cOkM2 = true;
        O5Z56VT6.eszJ2B0a(this);
    }

    @Override // androidx.compose.ui.node.OhhnIqrf
    public void pYrsb(androidx.compose.ui.semantics.XR9Xco xR9Xco) {
        androidx.compose.ui.JQAVH.AAnYcst aAnYcst = this.xnFvJEz;
        Intrinsics.checkNotNull(aAnYcst, "null cannot be cast to non-null type androidx.compose.ui.semantics.SemanticsModifier");
        androidx.compose.ui.semantics.JQAVH jqavhZPJpxWz = ((androidx.compose.ui.semantics.Bv3FS) aAnYcst).zPJpxWz();
        Intrinsics.checkNotNull(xR9Xco, "null cannot be cast to non-null type androidx.compose.ui.semantics.SemanticsConfiguration");
        ((androidx.compose.ui.semantics.JQAVH) xR9Xco).ivfTYNl(jqavhZPJpxWz);
    }

    @Override // androidx.compose.ui.focus.JmXmcSi
    public void tLvuDX9(androidx.compose.ui.focus.NUIvmoc nUIvmoc) {
        androidx.compose.ui.JQAVH.AAnYcst aAnYcst = this.xnFvJEz;
        hery3p.MY3jR.aXYSYCVY("applyFocusProperties called on wrong node");
        android.support.v4.media.MY3jR.eszJ2B0a(aAnYcst);
        new androidx.compose.ui.focus.U080F(nUIvmoc);
        throw null;
    }

    public String toString() {
        return this.xnFvJEz.toString();
    }

    @Override // androidx.compose.ui.node.Wg91SLQ
    public boolean vZ7b2() {
        androidx.compose.ui.JQAVH.AAnYcst aAnYcst = this.xnFvJEz;
        Intrinsics.checkNotNull(aAnYcst, "null cannot be cast to non-null type androidx.compose.ui.input.pointer.PointerInputModifier");
        return ((androidx.compose.ui.input.pointer.Qq2TyU2J) aAnYcst).rjljd6i().eLbhX59K();
    }

    public final void xtQACAHT() {
        if (aaT6EaG()) {
            this.ytgMq.clear();
            Lx1jI.uYRSwDm(this).getSnapshotObserver().rjljd6i(this, LNd998w.eLbhX59K, new AAnYcst());
        }
    }

    @Override // androidx.compose.ui.node.IMpOqqn
    public void ydGaB1bU(androidx.compose.ui.layout.Jg4Z0Io9 jg4Z0Io9) {
        this.lw3QOa = jg4Z0Io9;
    }

    public final void ygu2r(boolean z10) {
        if (!aaT6EaG()) {
            hery3p.MY3jR.aXYSYCVY("initializeModifier called on unattached node");
        }
        androidx.compose.ui.JQAVH.AAnYcst aAnYcst = this.xnFvJEz;
        if ((Db8eU7XV.eszJ2B0a(32) & lRish()) != 0) {
            if (aAnYcst instanceof androidx.compose.ui.modifier.LNd998w) {
                ahxwvx7(new MY3jR());
            }
            if (aAnYcst instanceof androidx.compose.ui.modifier.JQAVH) {
                j7Fl83((androidx.compose.ui.modifier.JQAVH) aAnYcst);
            }
        }
        if ((Db8eU7XV.eszJ2B0a(4) & lRish()) != 0 && !z10) {
            GMtmhHQ.eszJ2B0a(this);
        }
        if ((Db8eU7XV.eszJ2B0a(2) & lRish()) != 0) {
            if (LNd998w.zDWsfFRp(this)) {
                DrXCNOo9 drXCNOo9XaBTL6e = xaBTL6e();
                Intrinsics.checkNotNull(drXCNOo9XaBTL6e);
                ((AliKj1I) drXCNOo9XaBTL6e).yTRok27e(this);
                drXCNOo9XaBTL6e.smw6jwGK();
            }
            if (!z10) {
                GMtmhHQ.eszJ2B0a(this);
                Lx1jI.uTIfLNK0(this).jwHWK();
            }
        }
        if (aAnYcst instanceof androidx.compose.ui.layout.KpPYc30) {
            ((androidx.compose.ui.layout.KpPYc30) aAnYcst).dUI84(Lx1jI.uTIfLNK0(this));
        }
        Db8eU7XV.eszJ2B0a(128);
        lRish();
        if ((Db8eU7XV.eszJ2B0a(256) & lRish()) != 0 && (aAnYcst instanceof androidx.compose.ui.layout.ZQB7k) && LNd998w.zDWsfFRp(this)) {
            Lx1jI.uTIfLNK0(this).jwHWK();
        }
        if ((Db8eU7XV.eszJ2B0a(16) & lRish()) != 0 && (aAnYcst instanceof androidx.compose.ui.input.pointer.Qq2TyU2J)) {
            ((androidx.compose.ui.input.pointer.Qq2TyU2J) aAnYcst).rjljd6i().osx7Pl0E(xaBTL6e());
        }
        if ((Db8eU7XV.eszJ2B0a(8) & lRish()) != 0) {
            Lx1jI.uYRSwDm(this).c1pvtY();
        }
    }

    public final void ytuWpJ(androidx.compose.ui.JQAVH.AAnYcst aAnYcst) {
        if (aaT6EaG()) {
            mtvoSHYx();
        }
        this.xnFvJEz = aAnYcst;
        o8XBpFs(TPlO3.osx7Pl0E(aAnYcst));
        if (aaT6EaG()) {
            ygu2r(false);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v10, types: [androidx.compose.ui.JQAVH$RFQ3AA8] */
    /* JADX WARN: Type inference failed for: r3v11, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r3v12 */
    /* JADX WARN: Type inference failed for: r3v13 */
    /* JADX WARN: Type inference failed for: r3v14 */
    /* JADX WARN: Type inference failed for: r3v15 */
    /* JADX WARN: Type inference failed for: r3v16 */
    /* JADX WARN: Type inference failed for: r3v17 */
    /* JADX WARN: Type inference failed for: r3v6 */
    /* JADX WARN: Type inference failed for: r3v7, types: [androidx.compose.ui.JQAVH$RFQ3AA8] */
    /* JADX WARN: Type inference failed for: r3v9 */
    /* JADX WARN: Type inference failed for: r5v0 */
    /* JADX WARN: Type inference failed for: r5v1 */
    /* JADX WARN: Type inference failed for: r5v10 */
    /* JADX WARN: Type inference failed for: r5v11 */
    /* JADX WARN: Type inference failed for: r5v2 */
    /* JADX WARN: Type inference failed for: r5v3, types: [androidx.compose.runtime.collection.AAnYcst] */
    /* JADX WARN: Type inference failed for: r5v4 */
    /* JADX WARN: Type inference failed for: r5v5 */
    /* JADX WARN: Type inference failed for: r5v6, types: [androidx.compose.runtime.collection.AAnYcst] */
    /* JADX WARN: Type inference failed for: r5v8 */
    /* JADX WARN: Type inference failed for: r5v9 */
    /* JADX WARN: Type inference failed for: r6v6 */
    @Override // androidx.compose.ui.modifier.GU39Hcg, androidx.compose.ui.modifier.Lx1jI
    public Object yxejkub(androidx.compose.ui.modifier.RFQ3AA8 rfq3aa8) {
        VX4rr vX4rrE13FQ6;
        this.ytgMq.add(rfq3aa8);
        int iEszJ2B0a = Db8eU7XV.eszJ2B0a(32);
        if (!wtGiK9b().aaT6EaG()) {
            throw new IllegalStateException("visitAncestors called on an unattached node");
        }
        androidx.compose.ui.JQAVH.RFQ3AA8 rfq3aa8ROicYIrx = wtGiK9b().rOicYIrx();
        EY5bX eY5bXUTIfLNK0 = Lx1jI.uTIfLNK0(this);
        while (eY5bXUTIfLNK0 != null) {
            if ((eY5bXUTIfLNK0.e13FQ6().qLLw0g().zY0gbzI() & iEszJ2B0a) != 0) {
                while (rfq3aa8ROicYIrx != null) {
                    if ((rfq3aa8ROicYIrx.lRish() & iEszJ2B0a) != 0) {
                        ?? DUI84 = rfq3aa8ROicYIrx;
                        ?? aAnYcst = 0;
                        while (DUI84 != 0) {
                            if (DUI84 instanceof androidx.compose.ui.modifier.GU39Hcg) {
                                androidx.compose.ui.modifier.GU39Hcg gU39Hcg = (androidx.compose.ui.modifier.GU39Hcg) DUI84;
                                if (gU39Hcg.bzHsCEa().eszJ2B0a(rfq3aa8)) {
                                    return gU39Hcg.bzHsCEa().aXYSYCVY(rfq3aa8);
                                }
                            } else if ((DUI84.lRish() & iEszJ2B0a) != 0 && (DUI84 instanceof VVpVRy)) {
                                androidx.compose.ui.JQAVH.RFQ3AA8 rfq3aa8AJzbOa5L = ((VVpVRy) DUI84).aJzbOa5L();
                                int i10 = 0;
                                DUI84 = DUI84;
                                aAnYcst = aAnYcst;
                                while (rfq3aa8AJzbOa5L != null) {
                                    if ((rfq3aa8AJzbOa5L.lRish() & iEszJ2B0a) != 0) {
                                        i10++;
                                        aAnYcst = aAnYcst;
                                        if (i10 == 1) {
                                            DUI84 = rfq3aa8AJzbOa5L;
                                        } else {
                                            if (aAnYcst == 0) {
                                                aAnYcst = new androidx.compose.runtime.collection.AAnYcst(new androidx.compose.ui.JQAVH.RFQ3AA8[16], 0);
                                            }
                                            if (DUI84 != 0) {
                                                aAnYcst.eLbhX59K(DUI84);
                                                DUI84 = 0;
                                            }
                                            aAnYcst.eLbhX59K(rfq3aa8AJzbOa5L);
                                        }
                                    }
                                    rfq3aa8AJzbOa5L = rfq3aa8AJzbOa5L.fxjjp3L();
                                    DUI84 = DUI84;
                                    aAnYcst = aAnYcst;
                                }
                                if (i10 == 1) {
                                }
                            }
                            DUI84 = Lx1jI.dUI84(aAnYcst);
                        }
                    }
                    rfq3aa8ROicYIrx = rfq3aa8ROicYIrx.rOicYIrx();
                }
            }
            eY5bXUTIfLNK0 = eY5bXUTIfLNK0.rCZ0V();
            rfq3aa8ROicYIrx = (eY5bXUTIfLNK0 == null || (vX4rrE13FQ6 = eY5bXUTIfLNK0.e13FQ6()) == null) ? null : vX4rrE13FQ6.mTWLV();
        }
        return rfq3aa8.eszJ2B0a().invoke();
    }

    @Override // androidx.compose.ui.node.IMpOqqn
    public void hFmLjv(long j10) {
    }
}
