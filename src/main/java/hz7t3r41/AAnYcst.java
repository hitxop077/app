package hz7t3r41;

import androidx.compose.ui.graphics.CpUzy;
import androidx.compose.ui.layout.CPitRVD;
import androidx.compose.ui.layout.CuakH3s9;
import androidx.compose.ui.layout.Gyx10a;
import androidx.compose.ui.layout.O0DWnU;
import androidx.compose.ui.layout.QChIE25g;
import androidx.compose.ui.layout.QLaNltKD;
import androidx.compose.ui.node.NUIvmoc;
import androidx.compose.ui.node.OhhnIqrf;
import androidx.compose.ui.node.PGzD6265;
import androidx.compose.ui.semantics.AXWzg4r;
import androidx.compose.ui.semantics.XR9Xco;
import fu36n3.VVpVRy;
import fxz8mb.SFMiYa;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.math.MathKt;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public abstract class AAnYcst extends androidx.compose.ui.JQAVH.RFQ3AA8 implements NUIvmoc, PGzD6265, OhhnIqrf {
    public androidx.compose.ui.layout.Lx1jI cOkM2;
    public coil3.compose.JQAVH kEFka3;
    public boolean lw3QOa;
    public String qLTwSRg;
    public float sRtu3PUY;
    public androidx.compose.ui.RFQ3AA8 xnFvJEz;
    public CpUzy ytgMq;

    public AAnYcst(androidx.compose.ui.RFQ3AA8 rfq3aa8, androidx.compose.ui.layout.Lx1jI lx1jI, float f10, CpUzy cpUzy, boolean z10, String str, coil3.compose.JQAVH jqavh) {
        this.xnFvJEz = rfq3aa8;
        this.cOkM2 = lx1jI;
        this.sRtu3PUY = f10;
        this.ytgMq = cpUzy;
        this.lw3QOa = z10;
        this.qLTwSRg = str;
        this.kEFka3 = jqavh;
    }

    private final long aJzbOa5L(long j10) {
        if (VVpVRy.qLLw0g(j10)) {
            return VVpVRy.aXYSYCVY.aXYSYCVY();
        }
        long jOZ7qYn = ytuWpJ().oZ7qYn();
        if (jOZ7qYn == 9205357640488583168L) {
            return j10;
        }
        float fIntBitsToFloat = Float.intBitsToFloat((int) (jOZ7qYn >> 32));
        if (Math.abs(fIntBitsToFloat) > Float.MAX_VALUE) {
            fIntBitsToFloat = Float.intBitsToFloat((int) (j10 >> 32));
        }
        float fIntBitsToFloat2 = Float.intBitsToFloat((int) (jOZ7qYn & 4294967295L));
        if (Math.abs(fIntBitsToFloat2) > Float.MAX_VALUE) {
            fIntBitsToFloat2 = Float.intBitsToFloat((int) (j10 & 4294967295L));
        }
        long jZDWsfFRp = VVpVRy.zDWsfFRp((((long) Float.floatToRawIntBits(fIntBitsToFloat2)) & 4294967295L) | (((long) Float.floatToRawIntBits(fIntBitsToFloat)) << 32));
        long jEszJ2B0a = this.cOkM2.eszJ2B0a(jZDWsfFRp, j10);
        return (Math.abs(Float.intBitsToFloat((int) (jEszJ2B0a >> 32))) > Float.MAX_VALUE || Math.abs(Float.intBitsToFloat((int) (4294967295L & jEszJ2B0a))) > Float.MAX_VALUE) ? j10 : CPitRVD.eLbhX59K(jEszJ2B0a, jZDWsfFRp);
    }

    public static final Unit mtvoSHYx(CuakH3s9 cuakH3s9, CuakH3s9.MY3jR mY3jR) {
        CuakH3s9.MY3jR.uTIfLNK0(mY3jR, cuakH3s9, 0, 0, 0.0f, 4, null);
        return Unit.INSTANCE;
    }

    private final long xtQACAHT(long j10) {
        float fAXYSYCVY;
        int iUTIfLNK0;
        float fEszJ2B0a;
        boolean zZPJpxWz = fxz8mb.AAnYcst.zPJpxWz(j10);
        boolean zRjljd6i = fxz8mb.AAnYcst.rjljd6i(j10);
        if (zZPJpxWz && zRjljd6i) {
            return j10;
        }
        androidx.compose.ui.graphics.painter.LNd998w lNd998wYtuWpJ = ytuWpJ();
        boolean z10 = fxz8mb.AAnYcst.oZ7qYn(j10) && fxz8mb.AAnYcst.dUI84(j10);
        long jOZ7qYn = lNd998wYtuWpJ.oZ7qYn();
        if (jOZ7qYn == 9205357640488583168L) {
            if (z10) {
                return ((lNd998wYtuWpJ instanceof coil3.compose.N1vNRFSd) && ((coil3.compose.N1vNRFSd.RFQ3AA8) ((coil3.compose.N1vNRFSd) lNd998wYtuWpJ).n84TFkA9().getValue()).eLbhX59K() == null) ? j10 : fxz8mb.AAnYcst.zDWsfFRp(j10, fxz8mb.AAnYcst.q1ORKN(j10), 0, fxz8mb.AAnYcst.qLLw0g(j10), 0, 10, null);
            }
            return j10;
        }
        if (!z10 || (!zZPJpxWz && !zRjljd6i)) {
            float fIntBitsToFloat = Float.intBitsToFloat((int) (jOZ7qYn >> 32));
            float fIntBitsToFloat2 = Float.intBitsToFloat((int) (jOZ7qYn & 4294967295L));
            fAXYSYCVY = Math.abs(fIntBitsToFloat) <= Float.MAX_VALUE ? Lx1jI.aXYSYCVY(j10, fIntBitsToFloat) : fxz8mb.AAnYcst.uYRSwDm(j10);
            if (Math.abs(fIntBitsToFloat2) <= Float.MAX_VALUE) {
                fEszJ2B0a = Lx1jI.eszJ2B0a(j10, fIntBitsToFloat2);
            } else {
                iUTIfLNK0 = fxz8mb.AAnYcst.uTIfLNK0(j10);
            }
            long jAJzbOa5L = aJzbOa5L(VVpVRy.zDWsfFRp((((long) Float.floatToRawIntBits(fEszJ2B0a)) & 4294967295L) | (((long) Float.floatToRawIntBits(fAXYSYCVY)) << 32)));
            return fxz8mb.AAnYcst.zDWsfFRp(j10, fxz8mb.RFQ3AA8.rjljd6i(j10, MathKt.roundToInt(Float.intBitsToFloat((int) (jAJzbOa5L >> 32)))), 0, fxz8mb.RFQ3AA8.oZ7qYn(j10, MathKt.roundToInt(Float.intBitsToFloat((int) (jAJzbOa5L & 4294967295L)))), 0, 10, null);
        }
        fAXYSYCVY = fxz8mb.AAnYcst.q1ORKN(j10);
        iUTIfLNK0 = fxz8mb.AAnYcst.qLLw0g(j10);
        fEszJ2B0a = iUTIfLNK0;
        long jAJzbOa5L2 = aJzbOa5L(VVpVRy.zDWsfFRp((((long) Float.floatToRawIntBits(fEszJ2B0a)) & 4294967295L) | (((long) Float.floatToRawIntBits(fAXYSYCVY)) << 32)));
        return fxz8mb.AAnYcst.zDWsfFRp(j10, fxz8mb.RFQ3AA8.rjljd6i(j10, MathKt.roundToInt(Float.intBitsToFloat((int) (jAJzbOa5L2 >> 32)))), 0, fxz8mb.RFQ3AA8.oZ7qYn(j10, MathKt.roundToInt(Float.intBitsToFloat((int) (jAJzbOa5L2 & 4294967295L)))), 0, 10, null);
    }

    @Override // androidx.compose.ui.node.PGzD6265
    public int bsO5Vo(androidx.compose.ui.layout.NUIvmoc nUIvmoc, Gyx10a gyx10a, int i10) {
        long jAXYSYCVY = fxz8mb.RFQ3AA8.aXYSYCVY(0, 0, 0, i10, 7, null);
        coil3.compose.JQAVH jqavh = this.kEFka3;
        if (jqavh != null) {
            jqavh.uYRSwDm(jAXYSYCVY);
        }
        if (ytuWpJ().oZ7qYn() == 9205357640488583168L) {
            return gyx10a.ax4dV(i10);
        }
        long jXtQACAHT = xtQACAHT(jAXYSYCVY);
        return Math.max(fxz8mb.AAnYcst.uYRSwDm(jXtQACAHT), gyx10a.ax4dV(i10));
    }

    @Override // androidx.compose.ui.JQAVH.RFQ3AA8
    public boolean dQccS3() {
        return false;
    }

    @Override // androidx.compose.ui.node.PGzD6265
    public int eImdmIyv(androidx.compose.ui.layout.NUIvmoc nUIvmoc, Gyx10a gyx10a, int i10) {
        long jAXYSYCVY = fxz8mb.RFQ3AA8.aXYSYCVY(0, i10, 0, 0, 13, null);
        coil3.compose.JQAVH jqavh = this.kEFka3;
        if (jqavh != null) {
            jqavh.uYRSwDm(jAXYSYCVY);
        }
        if (ytuWpJ().oZ7qYn() == 9205357640488583168L) {
            return gyx10a.gOqrBax(i10);
        }
        long jXtQACAHT = xtQACAHT(jAXYSYCVY);
        return Math.max(fxz8mb.AAnYcst.uTIfLNK0(jXtQACAHT), gyx10a.gOqrBax(i10));
    }

    public final void eLbhX59K(float f10) {
        this.sRtu3PUY = f10;
    }

    @Override // androidx.compose.ui.node.PGzD6265
    public int gA0EO(androidx.compose.ui.layout.NUIvmoc nUIvmoc, Gyx10a gyx10a, int i10) {
        long jAXYSYCVY = fxz8mb.RFQ3AA8.aXYSYCVY(0, i10, 0, 0, 13, null);
        coil3.compose.JQAVH jqavh = this.kEFka3;
        if (jqavh != null) {
            jqavh.uYRSwDm(jAXYSYCVY);
        }
        if (ytuWpJ().oZ7qYn() == 9205357640488583168L) {
            return gyx10a.oFBLnx7(i10);
        }
        long jXtQACAHT = xtQACAHT(jAXYSYCVY);
        return Math.max(fxz8mb.AAnYcst.uTIfLNK0(jXtQACAHT), gyx10a.oFBLnx7(i10));
    }

    public final void j7Fl83(androidx.compose.ui.RFQ3AA8 rfq3aa8) {
        this.xnFvJEz = rfq3aa8;
    }

    @Override // androidx.compose.ui.node.NUIvmoc
    public void jAM6dcNA(androidx.compose.ui.graphics.drawscope.RFQ3AA8 rfq3aa8) {
        long jAJzbOa5L = aJzbOa5L(rfq3aa8.eszJ2B0a());
        long jEszJ2B0a = this.xnFvJEz.eszJ2B0a(Lx1jI.qLLw0g(jAJzbOa5L), Lx1jI.qLLw0g(rfq3aa8.eszJ2B0a()), rfq3aa8.getLayoutDirection());
        int iZPJpxWz = SFMiYa.zPJpxWz(jEszJ2B0a);
        int iQLLw0g = SFMiYa.qLLw0g(jEszJ2B0a);
        androidx.compose.ui.graphics.drawscope.LNd998w lNd998wOG3PNj = rfq3aa8.oG3PNj();
        long jEszJ2B0a2 = lNd998wOG3PNj.eszJ2B0a();
        lNd998wOG3PNj.zDWsfFRp().c1pvtY();
        try {
            androidx.compose.ui.graphics.drawscope.GU39Hcg gU39HcgDUI84 = lNd998wOG3PNj.dUI84();
            if (this.lw3QOa) {
                androidx.compose.ui.graphics.drawscope.GU39Hcg.qLLw0g(gU39HcgDUI84, 0.0f, 0.0f, 0.0f, 0.0f, 0, 31, null);
            }
            gU39HcgDUI84.eLbhX59K(iZPJpxWz, iQLLw0g);
            ytuWpJ().dUI84(rfq3aa8, jAJzbOa5L, this.sRtu3PUY, this.ytgMq);
            lNd998wOG3PNj.zDWsfFRp().rJCQt16();
            lNd998wOG3PNj.ivfTYNl(jEszJ2B0a2);
            rfq3aa8.rD35B();
        } catch (Throwable th2) {
            lNd998wOG3PNj.zDWsfFRp().rJCQt16();
            lNd998wOG3PNj.ivfTYNl(jEszJ2B0a2);
            throw th2;
        }
    }

    public final void lfkSI(coil3.compose.JQAVH jqavh) {
        this.kEFka3 = jqavh;
    }

    public final String mpAwBV() {
        return this.qLTwSRg;
    }

    public final void nuVNgEgU(String str) {
        this.qLTwSRg = str;
    }

    @Override // androidx.compose.ui.node.PGzD6265
    public O0DWnU osx7Pl0E(QLaNltKD qLaNltKD, QChIE25g qChIE25g, long j10) {
        coil3.compose.JQAVH jqavh = this.kEFka3;
        if (jqavh != null) {
            jqavh.uYRSwDm(j10);
        }
        final CuakH3s9 cuakH3s9PIeOLUO0 = qChIE25g.pIeOLUO0(xtQACAHT(j10));
        return QLaNltKD.fJF5ikJ(qLaNltKD, cuakH3s9PIeOLUO0.yeAakhkZ(), cuakH3s9PIeOLUO0.sxIF4R1(), null, new Function1() { // from class: hz7t3r41.MY3jR
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return AAnYcst.mtvoSHYx(cuakH3s9PIeOLUO0, (CuakH3s9.MY3jR) obj);
            }
        }, 4, null);
    }

    @Override // androidx.compose.ui.node.PGzD6265
    public int oyaOvpOs(androidx.compose.ui.layout.NUIvmoc nUIvmoc, Gyx10a gyx10a, int i10) {
        long jAXYSYCVY = fxz8mb.RFQ3AA8.aXYSYCVY(0, 0, 0, i10, 7, null);
        coil3.compose.JQAVH jqavh = this.kEFka3;
        if (jqavh != null) {
            jqavh.uYRSwDm(jAXYSYCVY);
        }
        if (ytuWpJ().oZ7qYn() == 9205357640488583168L) {
            return gyx10a.zgyCN88q(i10);
        }
        long jXtQACAHT = xtQACAHT(jAXYSYCVY);
        return Math.max(fxz8mb.AAnYcst.uYRSwDm(jXtQACAHT), gyx10a.zgyCN88q(i10));
    }

    @Override // androidx.compose.ui.node.OhhnIqrf
    public void pYrsb(XR9Xco xR9Xco) {
        String str = this.qLTwSRg;
        if (str != null) {
            AXWzg4r.akPTh9t(xR9Xco, str);
            AXWzg4r.cn2fu(xR9Xco, androidx.compose.ui.semantics.W7Cnq5.aXYSYCVY.zDWsfFRp());
        }
    }

    public final void rFPiQv6(CpUzy cpUzy) {
        this.ytgMq = cpUzy;
    }

    public final void xh7Miikf(androidx.compose.ui.layout.Lx1jI lx1jI) {
        this.cOkM2 = lx1jI;
    }

    public final coil3.compose.JQAVH ygu2r() {
        return this.kEFka3;
    }

    public abstract androidx.compose.ui.graphics.painter.LNd998w ytuWpJ();

    public final void ywA25jds(boolean z10) {
        this.lw3QOa = z10;
    }
}
