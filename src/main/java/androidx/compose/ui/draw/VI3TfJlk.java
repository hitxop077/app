package androidx.compose.ui.draw;

import androidx.compose.ui.graphics.CpUzy;
import androidx.compose.ui.layout.CPitRVD;
import androidx.compose.ui.layout.CuakH3s9;
import androidx.compose.ui.layout.O0DWnU;
import androidx.compose.ui.layout.QChIE25g;
import androidx.compose.ui.layout.QLaNltKD;
import androidx.compose.ui.node.PGzD6265;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class VI3TfJlk extends androidx.compose.ui.JQAVH.RFQ3AA8 implements PGzD6265, androidx.compose.ui.node.NUIvmoc {
    public boolean cOkM2;
    public float lw3QOa;
    public CpUzy qLTwSRg;
    public androidx.compose.ui.RFQ3AA8 sRtu3PUY;
    public androidx.compose.ui.graphics.painter.LNd998w xnFvJEz;
    public androidx.compose.ui.layout.Lx1jI ytgMq;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR extends Lambda implements Function1 {
        final /* synthetic */ CuakH3s9 $placeable;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public MY3jR(CuakH3s9 cuakH3s9) {
            super(1);
            this.$placeable = cuakH3s9;
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            invoke((CuakH3s9.MY3jR) obj);
            return Unit.INSTANCE;
        }

        public final void invoke(CuakH3s9.MY3jR mY3jR) {
            CuakH3s9.MY3jR.uTIfLNK0(mY3jR, this.$placeable, 0, 0, 0.0f, 4, null);
        }
    }

    public VI3TfJlk(androidx.compose.ui.graphics.painter.LNd998w lNd998w, boolean z10, androidx.compose.ui.RFQ3AA8 rfq3aa8, androidx.compose.ui.layout.Lx1jI lx1jI, float f10, CpUzy cpUzy) {
        this.xnFvJEz = lNd998w;
        this.cOkM2 = z10;
        this.sRtu3PUY = rfq3aa8;
        this.ytgMq = lx1jI;
        this.lw3QOa = f10;
        this.qLTwSRg = cpUzy;
    }

    public final androidx.compose.ui.graphics.painter.LNd998w aJzbOa5L() {
        return this.xnFvJEz;
    }

    @Override // androidx.compose.ui.node.PGzD6265
    public int bsO5Vo(androidx.compose.ui.layout.NUIvmoc nUIvmoc, androidx.compose.ui.layout.Gyx10a gyx10a, int i10) {
        if (!mpAwBV()) {
            return gyx10a.ax4dV(i10);
        }
        long jXtQACAHT = xtQACAHT(fxz8mb.RFQ3AA8.aXYSYCVY(0, 0, 0, i10, 7, null));
        return Math.max(fxz8mb.AAnYcst.uYRSwDm(jXtQACAHT), gyx10a.ax4dV(i10));
    }

    @Override // androidx.compose.ui.JQAVH.RFQ3AA8
    public boolean dQccS3() {
        return false;
    }

    @Override // androidx.compose.ui.node.PGzD6265
    public int eImdmIyv(androidx.compose.ui.layout.NUIvmoc nUIvmoc, androidx.compose.ui.layout.Gyx10a gyx10a, int i10) {
        if (!mpAwBV()) {
            return gyx10a.gOqrBax(i10);
        }
        long jXtQACAHT = xtQACAHT(fxz8mb.RFQ3AA8.aXYSYCVY(0, i10, 0, 0, 13, null));
        return Math.max(fxz8mb.AAnYcst.uTIfLNK0(jXtQACAHT), gyx10a.gOqrBax(i10));
    }

    public final void eLbhX59K(float f10) {
        this.lw3QOa = f10;
    }

    @Override // androidx.compose.ui.node.PGzD6265
    public int gA0EO(androidx.compose.ui.layout.NUIvmoc nUIvmoc, androidx.compose.ui.layout.Gyx10a gyx10a, int i10) {
        if (!mpAwBV()) {
            return gyx10a.oFBLnx7(i10);
        }
        long jXtQACAHT = xtQACAHT(fxz8mb.RFQ3AA8.aXYSYCVY(0, i10, 0, 0, 13, null));
        return Math.max(fxz8mb.AAnYcst.uTIfLNK0(jXtQACAHT), gyx10a.oFBLnx7(i10));
    }

    public final void j7Fl83(androidx.compose.ui.RFQ3AA8 rfq3aa8) {
        this.sRtu3PUY = rfq3aa8;
    }

    @Override // androidx.compose.ui.node.NUIvmoc
    public void jAM6dcNA(androidx.compose.ui.graphics.drawscope.RFQ3AA8 rfq3aa8) throws Throwable {
        androidx.compose.ui.graphics.drawscope.RFQ3AA8 rfq3aa9;
        long jOZ7qYn = this.xnFvJEz.oZ7qYn();
        long jEszJ2B0a = fu36n3.SFMiYa.eszJ2B0a(mtvoSHYx(jOZ7qYn) ? fu36n3.VVpVRy.rjljd6i(jOZ7qYn) : fu36n3.VVpVRy.rjljd6i(rfq3aa8.eszJ2B0a()), ytuWpJ(jOZ7qYn) ? fu36n3.VVpVRy.dUI84(jOZ7qYn) : fu36n3.VVpVRy.dUI84(rfq3aa8.eszJ2B0a()));
        long jAXYSYCVY = (fu36n3.VVpVRy.rjljd6i(rfq3aa8.eszJ2B0a()) == 0.0f || fu36n3.VVpVRy.dUI84(rfq3aa8.eszJ2B0a()) == 0.0f) ? fu36n3.VVpVRy.aXYSYCVY.aXYSYCVY() : CPitRVD.aXYSYCVY(jEszJ2B0a, this.ytgMq.eszJ2B0a(jEszJ2B0a, rfq3aa8.eszJ2B0a()));
        long jEszJ2B0a2 = this.sRtu3PUY.eszJ2B0a(fxz8mb.O5Z56VT6.eszJ2B0a(Math.round(fu36n3.VVpVRy.rjljd6i(jAXYSYCVY)), Math.round(fu36n3.VVpVRy.dUI84(jAXYSYCVY))), fxz8mb.O5Z56VT6.eszJ2B0a(Math.round(fu36n3.VVpVRy.rjljd6i(rfq3aa8.eszJ2B0a())), Math.round(fu36n3.VVpVRy.dUI84(rfq3aa8.eszJ2B0a()))), rfq3aa8.getLayoutDirection());
        float fZPJpxWz = fxz8mb.SFMiYa.zPJpxWz(jEszJ2B0a2);
        float fQLLw0g = fxz8mb.SFMiYa.qLLw0g(jEszJ2B0a2);
        rfq3aa8.oG3PNj().dUI84().eLbhX59K(fZPJpxWz, fQLLw0g);
        try {
            rfq3aa9 = rfq3aa8;
            try {
                this.xnFvJEz.dUI84(rfq3aa9, jAXYSYCVY, this.lw3QOa, this.qLTwSRg);
                rfq3aa9.oG3PNj().dUI84().eLbhX59K(-fZPJpxWz, -fQLLw0g);
                rfq3aa9.rD35B();
            } catch (Throwable th2) {
                th = th2;
                Throwable th3 = th;
                rfq3aa9.oG3PNj().dUI84().eLbhX59K(-fZPJpxWz, -fQLLw0g);
                throw th3;
            }
        } catch (Throwable th4) {
            th = th4;
            rfq3aa9 = rfq3aa8;
        }
    }

    public final void lfkSI(androidx.compose.ui.graphics.painter.LNd998w lNd998w) {
        this.xnFvJEz = lNd998w;
    }

    public final long mbqfW(long j10) {
        if (!mpAwBV()) {
            return j10;
        }
        long jEszJ2B0a = fu36n3.SFMiYa.eszJ2B0a(!mtvoSHYx(this.xnFvJEz.oZ7qYn()) ? fu36n3.VVpVRy.rjljd6i(j10) : fu36n3.VVpVRy.rjljd6i(this.xnFvJEz.oZ7qYn()), !ytuWpJ(this.xnFvJEz.oZ7qYn()) ? fu36n3.VVpVRy.dUI84(j10) : fu36n3.VVpVRy.dUI84(this.xnFvJEz.oZ7qYn()));
        return (fu36n3.VVpVRy.rjljd6i(j10) == 0.0f || fu36n3.VVpVRy.dUI84(j10) == 0.0f) ? fu36n3.VVpVRy.aXYSYCVY.aXYSYCVY() : CPitRVD.aXYSYCVY(jEszJ2B0a, this.ytgMq.eszJ2B0a(jEszJ2B0a, j10));
    }

    public final boolean mpAwBV() {
        return this.cOkM2 && this.xnFvJEz.oZ7qYn() != 9205357640488583168L;
    }

    public final boolean mtvoSHYx(long j10) {
        if (fu36n3.VVpVRy.osx7Pl0E(j10, fu36n3.VVpVRy.aXYSYCVY.eszJ2B0a())) {
            return false;
        }
        float fRjljd6i = fu36n3.VVpVRy.rjljd6i(j10);
        return (Float.isInfinite(fRjljd6i) || Float.isNaN(fRjljd6i)) ? false : true;
    }

    public final void nuVNgEgU(boolean z10) {
        this.cOkM2 = z10;
    }

    @Override // androidx.compose.ui.node.PGzD6265
    public O0DWnU osx7Pl0E(QLaNltKD qLaNltKD, QChIE25g qChIE25g, long j10) {
        CuakH3s9 cuakH3s9PIeOLUO0 = qChIE25g.pIeOLUO0(xtQACAHT(j10));
        return QLaNltKD.fJF5ikJ(qLaNltKD, cuakH3s9PIeOLUO0.yeAakhkZ(), cuakH3s9PIeOLUO0.sxIF4R1(), null, new MY3jR(cuakH3s9PIeOLUO0), 4, null);
    }

    @Override // androidx.compose.ui.node.PGzD6265
    public int oyaOvpOs(androidx.compose.ui.layout.NUIvmoc nUIvmoc, androidx.compose.ui.layout.Gyx10a gyx10a, int i10) {
        if (!mpAwBV()) {
            return gyx10a.zgyCN88q(i10);
        }
        long jXtQACAHT = xtQACAHT(fxz8mb.RFQ3AA8.aXYSYCVY(0, 0, 0, i10, 7, null));
        return Math.max(fxz8mb.AAnYcst.uYRSwDm(jXtQACAHT), gyx10a.zgyCN88q(i10));
    }

    public final void rFPiQv6(androidx.compose.ui.layout.Lx1jI lx1jI) {
        this.ytgMq = lx1jI;
    }

    public String toString() {
        return "PainterModifier(painter=" + this.xnFvJEz + ", sizeToIntrinsics=" + this.cOkM2 + ", alignment=" + this.sRtu3PUY + ", alpha=" + this.lw3QOa + ", colorFilter=" + this.qLTwSRg + ')';
    }

    public final long xtQACAHT(long j10) {
        boolean z10 = false;
        boolean z11 = fxz8mb.AAnYcst.oZ7qYn(j10) && fxz8mb.AAnYcst.dUI84(j10);
        if (fxz8mb.AAnYcst.zPJpxWz(j10) && fxz8mb.AAnYcst.rjljd6i(j10)) {
            z10 = true;
        }
        if ((!mpAwBV() && z11) || z10) {
            return fxz8mb.AAnYcst.zDWsfFRp(j10, fxz8mb.AAnYcst.q1ORKN(j10), 0, fxz8mb.AAnYcst.qLLw0g(j10), 0, 10, null);
        }
        long jOZ7qYn = this.xnFvJEz.oZ7qYn();
        long jMbqfW = mbqfW(fu36n3.SFMiYa.eszJ2B0a(fxz8mb.RFQ3AA8.rjljd6i(j10, mtvoSHYx(jOZ7qYn) ? Math.round(fu36n3.VVpVRy.rjljd6i(jOZ7qYn)) : fxz8mb.AAnYcst.uYRSwDm(j10)), fxz8mb.RFQ3AA8.oZ7qYn(j10, ytuWpJ(jOZ7qYn) ? Math.round(fu36n3.VVpVRy.dUI84(jOZ7qYn)) : fxz8mb.AAnYcst.uTIfLNK0(j10))));
        return fxz8mb.AAnYcst.zDWsfFRp(j10, fxz8mb.RFQ3AA8.rjljd6i(j10, Math.round(fu36n3.VVpVRy.rjljd6i(jMbqfW))), 0, fxz8mb.RFQ3AA8.oZ7qYn(j10, Math.round(fu36n3.VVpVRy.dUI84(jMbqfW))), 0, 10, null);
    }

    public final boolean ygu2r() {
        return this.cOkM2;
    }

    public final boolean ytuWpJ(long j10) {
        if (fu36n3.VVpVRy.osx7Pl0E(j10, fu36n3.VVpVRy.aXYSYCVY.eszJ2B0a())) {
            return false;
        }
        float fDUI84 = fu36n3.VVpVRy.dUI84(j10);
        return (Float.isInfinite(fDUI84) || Float.isNaN(fDUI84)) ? false : true;
    }

    public final void ywA25jds(CpUzy cpUzy) {
        this.qLTwSRg = cpUzy;
    }
}
