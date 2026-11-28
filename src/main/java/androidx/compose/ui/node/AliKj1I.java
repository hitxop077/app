package androidx.compose.ui.node;

import androidx.compose.ui.graphics.Jgaqro;
import androidx.compose.ui.graphics.PEHS84h;
import java.util.Map;
import kotlin.io.ConstantsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class AliKj1I extends DrXCNOo9 {
    public static final PEHS84h lMYBjm1Z;
    public static final MY3jR x7Pg0Y = new MY3jR(null);
    public YcaGN jG3Kcwxd;
    public androidx.compose.ui.layout.W7Cnq5 pLwVUFgf;
    public PGzD6265 rIHX3;
    public fxz8mb.AAnYcst rVVCuD;

    /* JADX INFO: compiled from: Obfuscated */
    public final class AAnYcst extends YcaGN {
        public AAnYcst() {
            super(AliKj1I.this);
        }

        @Override // androidx.compose.ui.node.YcaGN, androidx.compose.ui.layout.Gyx10a
        public int ax4dV(int i10) {
            PGzD6265 pGzD6265F65E22u = AliKj1I.this.f65E22u();
            YcaGN ycaGNLfkSI = AliKj1I.this.tsmgBj0M().lfkSI();
            Intrinsics.checkNotNull(ycaGNLfkSI);
            return pGzD6265F65E22u.bsO5Vo(this, ycaGNLfkSI, i10);
        }

        @Override // androidx.compose.ui.node.YcaGN, androidx.compose.ui.layout.Gyx10a
        public int gOqrBax(int i10) {
            PGzD6265 pGzD6265F65E22u = AliKj1I.this.f65E22u();
            YcaGN ycaGNLfkSI = AliKj1I.this.tsmgBj0M().lfkSI();
            Intrinsics.checkNotNull(ycaGNLfkSI);
            return pGzD6265F65E22u.eImdmIyv(this, ycaGNLfkSI, i10);
        }

        @Override // androidx.compose.ui.node.QLaNltKD
        public int leZeY(androidx.compose.ui.layout.MY3jR mY3jR) {
            int iAXYSYCVY = ItX6BnZf.aXYSYCVY(this, mY3jR);
            hOufK().put(mY3jR, Integer.valueOf(iAXYSYCVY));
            return iAXYSYCVY;
        }

        @Override // androidx.compose.ui.node.YcaGN, androidx.compose.ui.layout.Gyx10a
        public int oFBLnx7(int i10) {
            PGzD6265 pGzD6265F65E22u = AliKj1I.this.f65E22u();
            YcaGN ycaGNLfkSI = AliKj1I.this.tsmgBj0M().lfkSI();
            Intrinsics.checkNotNull(ycaGNLfkSI);
            return pGzD6265F65E22u.gA0EO(this, ycaGNLfkSI, i10);
        }

        @Override // androidx.compose.ui.layout.QChIE25g
        public androidx.compose.ui.layout.CuakH3s9 pIeOLUO0(long j10) {
            AliKj1I aliKj1I = AliKj1I.this;
            pe41HzYS(j10);
            aliKj1I.vZVj6pRS(fxz8mb.AAnYcst.eszJ2B0a(j10));
            PGzD6265 pGzD6265F65E22u = aliKj1I.f65E22u();
            YcaGN ycaGNLfkSI = aliKj1I.tsmgBj0M().lfkSI();
            Intrinsics.checkNotNull(ycaGNLfkSI);
            uGNMI(pGzD6265F65E22u.osx7Pl0E(this, ycaGNLfkSI, j10));
            return this;
        }

        @Override // androidx.compose.ui.node.YcaGN, androidx.compose.ui.layout.Gyx10a
        public int zgyCN88q(int i10) {
            PGzD6265 pGzD6265F65E22u = AliKj1I.this.f65E22u();
            YcaGN ycaGNLfkSI = AliKj1I.this.tsmgBj0M().lfkSI();
            Intrinsics.checkNotNull(ycaGNLfkSI);
            return pGzD6265F65E22u.oyaOvpOs(this, ycaGNLfkSI, i10);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR {
        public /* synthetic */ MY3jR(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public MY3jR() {
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class RFQ3AA8 implements androidx.compose.ui.layout.O0DWnU {
        public final int aXYSYCVY;
        public final int eLbhX59K;
        public final /* synthetic */ androidx.compose.ui.layout.O0DWnU eszJ2B0a;

        public RFQ3AA8(androidx.compose.ui.layout.O0DWnU o0DWnU, AliKj1I aliKj1I) {
            this.eszJ2B0a = o0DWnU;
            YcaGN ycaGNLfkSI = aliKj1I.lfkSI();
            Intrinsics.checkNotNull(ycaGNLfkSI);
            this.aXYSYCVY = ycaGNLfkSI.yeAakhkZ();
            YcaGN ycaGNLfkSI2 = aliKj1I.lfkSI();
            Intrinsics.checkNotNull(ycaGNLfkSI2);
            this.eLbhX59K = ycaGNLfkSI2.sxIF4R1();
        }

        @Override // androidx.compose.ui.layout.O0DWnU
        public int getHeight() {
            return this.eLbhX59K;
        }

        @Override // androidx.compose.ui.layout.O0DWnU
        public int getWidth() {
            return this.aXYSYCVY;
        }

        @Override // androidx.compose.ui.layout.O0DWnU
        public Map jAM6dcNA() {
            return this.eszJ2B0a.jAM6dcNA();
        }

        @Override // androidx.compose.ui.layout.O0DWnU
        public void oyaOvpOs() {
            this.eszJ2B0a.oyaOvpOs();
        }

        @Override // androidx.compose.ui.layout.O0DWnU
        public Function1 rtsRj() {
            return this.eszJ2B0a.rtsRj();
        }
    }

    static {
        PEHS84h pEHS84hEszJ2B0a = androidx.compose.ui.graphics.FsJiNjAN.eszJ2B0a();
        pEHS84hEszJ2B0a.rtsRj(androidx.compose.ui.graphics.ANa7XE.aXYSYCVY.aXYSYCVY());
        pEHS84hEszJ2B0a.mK94T(1.0f);
        pEHS84hEszJ2B0a.eImdmIyv(Jgaqro.eszJ2B0a.aXYSYCVY());
        lMYBjm1Z = pEHS84hEszJ2B0a;
    }

    public AliKj1I(EY5bX eY5bX, PGzD6265 pGzD6265) {
        super(eY5bX);
        this.rIHX3 = pGzD6265;
        androidx.compose.ui.layout.W7Cnq5 w7Cnq5 = null;
        this.jG3Kcwxd = eY5bX.htsFy() != null ? new AAnYcst() : null;
        if ((pGzD6265.wtGiK9b().lRish() & Db8eU7XV.eszJ2B0a(ConstantsKt.MINIMUM_BLOCK_SIZE)) != 0) {
            Intrinsics.checkNotNull(pGzD6265, "null cannot be cast to non-null type androidx.compose.ui.layout.ApproachLayoutModifierNode");
            w7Cnq5 = new androidx.compose.ui.layout.W7Cnq5(this, (androidx.compose.ui.layout.N1vNRFSd) pGzD6265);
        }
        this.pLwVUFgf = w7Cnq5;
    }

    /* JADX WARN: Code duplicated, block: B:23:0x006b  */
    private final void lOS5q() {
        boolean z10;
        if (lAA5v0F()) {
            return;
        }
        l7N8t();
        androidx.compose.ui.layout.W7Cnq5 w7Cnq5 = this.pLwVUFgf;
        if (w7Cnq5 != null) {
            androidx.compose.ui.layout.N1vNRFSd n1vNRFSdWtGiK9b = w7Cnq5.wtGiK9b();
            androidx.compose.ui.layout.CuakH3s9.MY3jR mY3jRVZ7b2 = vZ7b2();
            YcaGN ycaGNLfkSI = lfkSI();
            Intrinsics.checkNotNull(ycaGNLfkSI);
            if (n1vNRFSdWtGiK9b.kHUok5hr(mY3jRVZ7b2, ycaGNLfkSI.nTsRtF9()) || w7Cnq5.eImdmIyv()) {
                z10 = false;
            } else {
                long jAXYSYCVY = aXYSYCVY();
                YcaGN ycaGNLfkSI2 = lfkSI();
                if (fxz8mb.NUIvmoc.zDWsfFRp(jAXYSYCVY, ycaGNLfkSI2 != null ? fxz8mb.NUIvmoc.aXYSYCVY(ycaGNLfkSI2.rJZoEBN()) : null)) {
                    long jAXYSYCVY2 = tsmgBj0M().aXYSYCVY();
                    YcaGN ycaGNLfkSI3 = tsmgBj0M().lfkSI();
                    if (fxz8mb.NUIvmoc.zDWsfFRp(jAXYSYCVY2, ycaGNLfkSI3 != null ? fxz8mb.NUIvmoc.aXYSYCVY(ycaGNLfkSI3.rJZoEBN()) : null)) {
                        z10 = true;
                    } else {
                        z10 = false;
                    }
                } else {
                    z10 = false;
                }
            }
            tsmgBj0M().ahGz5t(z10);
        }
        mdZSo().oyaOvpOs();
        tsmgBj0M().ahGz5t(false);
    }

    @Override // androidx.compose.ui.layout.Gyx10a
    public int ax4dV(int i10) {
        androidx.compose.ui.layout.W7Cnq5 w7Cnq5 = this.pLwVUFgf;
        return w7Cnq5 != null ? w7Cnq5.wtGiK9b().yRhi0ouT(w7Cnq5, tsmgBj0M(), i10) : this.rIHX3.bsO5Vo(this, tsmgBj0M(), i10);
    }

    @Override // androidx.compose.ui.node.DrXCNOo9, androidx.compose.ui.layout.CuakH3s9
    public void bYzRfh(long j10, float f10, androidx.compose.ui.graphics.layer.RFQ3AA8 rfq3aa8) {
        super.bYzRfh(j10, f10, rfq3aa8);
        lOS5q();
    }

    public final PGzD6265 f65E22u() {
        return this.rIHX3;
    }

    @Override // androidx.compose.ui.layout.Gyx10a
    public int gOqrBax(int i10) {
        androidx.compose.ui.layout.W7Cnq5 w7Cnq5 = this.pLwVUFgf;
        return w7Cnq5 != null ? w7Cnq5.wtGiK9b().rCZ0V(w7Cnq5, tsmgBj0M(), i10) : this.rIHX3.eImdmIyv(this, tsmgBj0M(), i10);
    }

    @Override // androidx.compose.ui.node.DrXCNOo9, androidx.compose.ui.layout.CuakH3s9
    public void k3b39g5(long j10, float f10, Function1 function1) {
        super.k3b39g5(j10, f10, function1);
        lOS5q();
    }

    @Override // androidx.compose.ui.node.QLaNltKD
    public int leZeY(androidx.compose.ui.layout.MY3jR mY3jR) {
        YcaGN ycaGNLfkSI = lfkSI();
        return ycaGNLfkSI != null ? ycaGNLfkSI.cS1hSU(mY3jR) : ItX6BnZf.aXYSYCVY(this, mY3jR);
    }

    @Override // androidx.compose.ui.node.DrXCNOo9
    public YcaGN lfkSI() {
        return this.jG3Kcwxd;
    }

    @Override // androidx.compose.ui.node.DrXCNOo9
    public void mbqfW() {
        if (lfkSI() == null) {
            x2wCHV(new AAnYcst());
        }
    }

    @Override // androidx.compose.ui.layout.Gyx10a
    public int oFBLnx7(int i10) {
        androidx.compose.ui.layout.W7Cnq5 w7Cnq5 = this.pLwVUFgf;
        return w7Cnq5 != null ? w7Cnq5.wtGiK9b().cNOKsX(w7Cnq5, tsmgBj0M(), i10) : this.rIHX3.gA0EO(this, tsmgBj0M(), i10);
    }

    public final fxz8mb.AAnYcst ovlLw() {
        return this.rVVCuD;
    }

    @Override // androidx.compose.ui.node.DrXCNOo9
    public void p9kPGd(androidx.compose.ui.graphics.Wg91SLQ wg91SLQ, androidx.compose.ui.graphics.layer.RFQ3AA8 rfq3aa8) {
        tsmgBj0M().jcL6PiUV(wg91SLQ, rfq3aa8);
        if (I1KGSb0S.aXYSYCVY(jwHWK()).getShowLayoutBounds()) {
            ahxwvx7(wg91SLQ, lMYBjm1Z);
        }
    }

    /* JADX WARN: Code duplicated, block: B:26:0x0080  */
    @Override // androidx.compose.ui.layout.QChIE25g
    public androidx.compose.ui.layout.CuakH3s9 pIeOLUO0(long j10) {
        androidx.compose.ui.layout.O0DWnU o0DWnUOsx7Pl0E;
        boolean z10;
        if (xtQACAHT()) {
            fxz8mb.AAnYcst aAnYcst = this.rVVCuD;
            if (aAnYcst == null) {
                throw new IllegalArgumentException("Lookahead constraints cannot be null in approach pass.");
            }
            j10 = aAnYcst.jAM6dcNA();
        }
        pe41HzYS(j10);
        androidx.compose.ui.layout.W7Cnq5 w7Cnq5 = this.pLwVUFgf;
        if (w7Cnq5 != null) {
            androidx.compose.ui.layout.N1vNRFSd n1vNRFSdWtGiK9b = w7Cnq5.wtGiK9b();
            w7Cnq5.egsKh(n1vNRFSdWtGiK9b.pe41HzYS(w7Cnq5.fk0tr()) || !fxz8mb.AAnYcst.ivfTYNl(j10, ovlLw()));
            if (!w7Cnq5.eImdmIyv()) {
                tsmgBj0M().cC1u7(true);
            }
            o0DWnUOsx7Pl0E = n1vNRFSdWtGiK9b.baBvqf(w7Cnq5, tsmgBj0M(), j10);
            tsmgBj0M().cC1u7(false);
            int width = o0DWnUOsx7Pl0E.getWidth();
            YcaGN ycaGNLfkSI = lfkSI();
            Intrinsics.checkNotNull(ycaGNLfkSI);
            if (width == ycaGNLfkSI.yeAakhkZ()) {
                int height = o0DWnUOsx7Pl0E.getHeight();
                YcaGN ycaGNLfkSI2 = lfkSI();
                Intrinsics.checkNotNull(ycaGNLfkSI2);
                z10 = height == ycaGNLfkSI2.sxIF4R1();
            }
            if (!w7Cnq5.eImdmIyv()) {
                long jAXYSYCVY = tsmgBj0M().aXYSYCVY();
                YcaGN ycaGNLfkSI3 = tsmgBj0M().lfkSI();
                if (fxz8mb.NUIvmoc.zDWsfFRp(jAXYSYCVY, ycaGNLfkSI3 != null ? fxz8mb.NUIvmoc.aXYSYCVY(ycaGNLfkSI3.rJZoEBN()) : null) && !z10) {
                    o0DWnUOsx7Pl0E = new RFQ3AA8(o0DWnUOsx7Pl0E, this);
                }
            }
        } else {
            o0DWnUOsx7Pl0E = f65E22u().osx7Pl0E(this, tsmgBj0M(), j10);
        }
        sisiEl(o0DWnUOsx7Pl0E);
        sgsBv();
        return this;
    }

    public final DrXCNOo9 tsmgBj0M() {
        DrXCNOo9 drXCNOo9RoOlr = roOlr();
        Intrinsics.checkNotNull(drXCNOo9RoOlr);
        return drXCNOo9RoOlr;
    }

    public final void vZVj6pRS(fxz8mb.AAnYcst aAnYcst) {
        this.rVVCuD = aAnYcst;
    }

    public void x2wCHV(YcaGN ycaGN) {
        this.jG3Kcwxd = ycaGN;
    }

    @Override // androidx.compose.ui.node.DrXCNOo9
    public androidx.compose.ui.JQAVH.RFQ3AA8 yFlnvGrD() {
        return this.rIHX3.wtGiK9b();
    }

    public final void yTRok27e(PGzD6265 pGzD6265) {
        if (!Intrinsics.areEqual(pGzD6265, this.rIHX3)) {
            androidx.compose.ui.JQAVH.RFQ3AA8 rfq3aa8WtGiK9b = pGzD6265.wtGiK9b();
            if ((rfq3aa8WtGiK9b.lRish() & Db8eU7XV.eszJ2B0a(ConstantsKt.MINIMUM_BLOCK_SIZE)) != 0) {
                Intrinsics.checkNotNull(pGzD6265, "null cannot be cast to non-null type androidx.compose.ui.layout.ApproachLayoutModifierNode");
                androidx.compose.ui.layout.N1vNRFSd n1vNRFSd = (androidx.compose.ui.layout.N1vNRFSd) pGzD6265;
                androidx.compose.ui.layout.W7Cnq5 w7Cnq5 = this.pLwVUFgf;
                if (w7Cnq5 != null) {
                    w7Cnq5.f4bPf(n1vNRFSd);
                } else {
                    w7Cnq5 = new androidx.compose.ui.layout.W7Cnq5(this, n1vNRFSd);
                }
                this.pLwVUFgf = w7Cnq5;
            } else {
                this.pLwVUFgf = null;
            }
        }
        this.rIHX3 = pGzD6265;
    }

    @Override // androidx.compose.ui.layout.Gyx10a
    public int zgyCN88q(int i10) {
        androidx.compose.ui.layout.W7Cnq5 w7Cnq5 = this.pLwVUFgf;
        return w7Cnq5 != null ? w7Cnq5.wtGiK9b().k3b39g5(w7Cnq5, tsmgBj0M(), i10) : this.rIHX3.oyaOvpOs(this, tsmgBj0M(), i10);
    }
}
