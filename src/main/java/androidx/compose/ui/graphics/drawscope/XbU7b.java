package androidx.compose.ui.graphics.drawscope;

import androidx.compose.ui.graphics.BcXKTU;
import androidx.compose.ui.graphics.C0PPI;
import androidx.compose.ui.graphics.CpUzy;
import androidx.compose.ui.graphics.CuakH3s9;
import androidx.compose.ui.graphics.DVb0tc;
import androidx.compose.ui.graphics.FjpcyPCD;
import androidx.compose.ui.graphics.JyjRhy;
import androidx.compose.ui.graphics.Wg91SLQ;
import androidx.compose.ui.graphics.ZwLPSrZ;
import fu36n3.VVpVRy;
import fxz8mb.AXWzg4r;
import fxz8mb.O5Z56VT6;
import fxz8mb.SFMiYa;
import java.util.List;
import kotlin.Unit;
import kotlin.io.ConstantsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public interface XbU7b extends fxz8mb.LNd998w {
    public static final MY3jR osx7Pl0E = MY3jR.eszJ2B0a;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst extends Lambda implements Function1 {
        final /* synthetic */ Function1<XbU7b, Unit> $block;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public AAnYcst(Function1<? super XbU7b, Unit> function1) {
            super(1);
            this.$block = function1;
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            invoke((XbU7b) obj);
            return Unit.INSTANCE;
        }

        public final void invoke(XbU7b xbU7b) {
            XbU7b xbU7b2 = XbU7b.this;
            fxz8mb.LNd998w density = xbU7b.oG3PNj().getDensity();
            AXWzg4r layoutDirection = xbU7b.oG3PNj().getLayoutDirection();
            Wg91SLQ wg91SLQZDWsfFRp = xbU7b.oG3PNj().zDWsfFRp();
            long jEszJ2B0a = xbU7b.oG3PNj().eszJ2B0a();
            androidx.compose.ui.graphics.layer.RFQ3AA8 rfq3aa8Osx7Pl0E = xbU7b.oG3PNj().osx7Pl0E();
            Function1<XbU7b, Unit> function1 = this.$block;
            fxz8mb.LNd998w density2 = xbU7b2.oG3PNj().getDensity();
            AXWzg4r layoutDirection2 = xbU7b2.oG3PNj().getLayoutDirection();
            Wg91SLQ wg91SLQZDWsfFRp2 = xbU7b2.oG3PNj().zDWsfFRp();
            long jEszJ2B0a2 = xbU7b2.oG3PNj().eszJ2B0a();
            androidx.compose.ui.graphics.layer.RFQ3AA8 rfq3aa8Osx7Pl0E2 = xbU7b2.oG3PNj().osx7Pl0E();
            LNd998w lNd998wOG3PNj = xbU7b2.oG3PNj();
            lNd998wOG3PNj.aXYSYCVY(density);
            lNd998wOG3PNj.eLbhX59K(layoutDirection);
            lNd998wOG3PNj.rjljd6i(wg91SLQZDWsfFRp);
            lNd998wOG3PNj.ivfTYNl(jEszJ2B0a);
            lNd998wOG3PNj.oZ7qYn(rfq3aa8Osx7Pl0E);
            wg91SLQZDWsfFRp.c1pvtY();
            try {
                function1.invoke(xbU7b2);
            } finally {
                wg91SLQZDWsfFRp.rJCQt16();
                LNd998w lNd998wOG3PNj2 = xbU7b2.oG3PNj();
                lNd998wOG3PNj2.aXYSYCVY(density2);
                lNd998wOG3PNj2.eLbhX59K(layoutDirection2);
                lNd998wOG3PNj2.rjljd6i(wg91SLQZDWsfFRp2);
                lNd998wOG3PNj2.ivfTYNl(jEszJ2B0a2);
                lNd998wOG3PNj2.oZ7qYn(rfq3aa8Osx7Pl0E2);
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR {
        public static final /* synthetic */ MY3jR eszJ2B0a = new MY3jR();
        public static final int aXYSYCVY = CuakH3s9.eszJ2B0a.nyeBEo();
        public static final int eLbhX59K = JyjRhy.eszJ2B0a.eszJ2B0a();

        public final int aXYSYCVY() {
            return eLbhX59K;
        }

        public final int eszJ2B0a() {
            return aXYSYCVY;
        }
    }

    static /* synthetic */ void bbHLTg0(XbU7b xbU7b, long j10, long j11, long j12, long j13, W7Cnq5 w7Cnq5, float f10, CpUzy cpUzy, int i10, int i11, Object obj) {
        XbU7b xbU7b2;
        long jHykDcAq;
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: drawRoundRect-u-Aw5IA");
        }
        long jELbhX59K = (i11 & 2) != 0 ? fu36n3.W7Cnq5.aXYSYCVY.eLbhX59K() : j11;
        if ((i11 & 4) != 0) {
            xbU7b2 = xbU7b;
            jHykDcAq = xbU7b2.hykDcAq(xbU7b.eszJ2B0a(), jELbhX59K);
        } else {
            xbU7b2 = xbU7b;
            jHykDcAq = j12;
        }
        xbU7b2.kuaYnerb(j10, jELbhX59K, jHykDcAq, (i11 & 8) != 0 ? fu36n3.MY3jR.eszJ2B0a.eszJ2B0a() : j13, (i11 & 16) != 0 ? JQAVH.eszJ2B0a : w7Cnq5, (i11 & 32) != 0 ? 1.0f : f10, (i11 & 64) != 0 ? null : cpUzy, (i11 & 128) != 0 ? osx7Pl0E.eszJ2B0a() : i10);
    }

    static /* synthetic */ void dhljW(XbU7b xbU7b, long j10, float f10, float f11, boolean z10, long j11, long j12, float f12, W7Cnq5 w7Cnq5, CpUzy cpUzy, int i10, int i11, Object obj) {
        XbU7b xbU7b2;
        long jHykDcAq;
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: drawArc-yD3GUKo");
        }
        long jELbhX59K = (i11 & 16) != 0 ? fu36n3.W7Cnq5.aXYSYCVY.eLbhX59K() : j11;
        if ((i11 & 32) != 0) {
            xbU7b2 = xbU7b;
            jHykDcAq = xbU7b2.hykDcAq(xbU7b.eszJ2B0a(), jELbhX59K);
        } else {
            xbU7b2 = xbU7b;
            jHykDcAq = j12;
        }
        xbU7b2.asrpyB(j10, f10, f11, z10, jELbhX59K, jHykDcAq, (i11 & 64) != 0 ? 1.0f : f12, (i11 & 128) != 0 ? JQAVH.eszJ2B0a : w7Cnq5, (i11 & 256) != 0 ? null : cpUzy, (i11 & ConstantsKt.MINIMUM_BLOCK_SIZE) != 0 ? osx7Pl0E.eszJ2B0a() : i10);
    }

    static /* synthetic */ void fIz14cTt(XbU7b xbU7b, BcXKTU bcXKTU, long j10, long j11, float f10, W7Cnq5 w7Cnq5, CpUzy cpUzy, int i10, int i11, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: drawOval-AsUm42w");
        }
        long jELbhX59K = (i11 & 2) != 0 ? fu36n3.W7Cnq5.aXYSYCVY.eLbhX59K() : j10;
        xbU7b.q621agW(bcXKTU, jELbhX59K, (i11 & 4) != 0 ? xbU7b.hykDcAq(xbU7b.eszJ2B0a(), jELbhX59K) : j11, (i11 & 8) != 0 ? 1.0f : f10, (i11 & 16) != 0 ? JQAVH.eszJ2B0a : w7Cnq5, (i11 & 32) != 0 ? null : cpUzy, (i11 & 64) != 0 ? osx7Pl0E.eszJ2B0a() : i10);
    }

    static /* synthetic */ void iQPti(XbU7b xbU7b, BcXKTU bcXKTU, long j10, long j11, float f10, W7Cnq5 w7Cnq5, CpUzy cpUzy, int i10, int i11, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: drawRect-AsUm42w");
        }
        long jELbhX59K = (i11 & 2) != 0 ? fu36n3.W7Cnq5.aXYSYCVY.eLbhX59K() : j10;
        xbU7b.qCP0O(bcXKTU, jELbhX59K, (i11 & 4) != 0 ? xbU7b.hykDcAq(xbU7b.eszJ2B0a(), jELbhX59K) : j11, (i11 & 8) != 0 ? 1.0f : f10, (i11 & 16) != 0 ? JQAVH.eszJ2B0a : w7Cnq5, (i11 & 32) != 0 ? null : cpUzy, (i11 & 64) != 0 ? osx7Pl0E.eszJ2B0a() : i10);
    }

    static /* synthetic */ void k1RnCK1W(XbU7b xbU7b, BcXKTU bcXKTU, float f10, long j10, float f11, W7Cnq5 w7Cnq5, CpUzy cpUzy, int i10, int i11, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: drawCircle-V9BoPsw");
        }
        xbU7b.hk3cm(bcXKTU, (i11 & 2) != 0 ? VVpVRy.oZ7qYn(xbU7b.eszJ2B0a()) / 2.0f : f10, (i11 & 4) != 0 ? xbU7b.gGesuy64() : j10, (i11 & 8) != 0 ? 1.0f : f11, (i11 & 16) != 0 ? JQAVH.eszJ2B0a : w7Cnq5, (i11 & 32) != 0 ? null : cpUzy, (i11 & 64) != 0 ? osx7Pl0E.eszJ2B0a() : i10);
    }

    static /* synthetic */ void kOOHmYh(XbU7b xbU7b, FjpcyPCD fjpcyPCD, long j10, float f10, W7Cnq5 w7Cnq5, CpUzy cpUzy, int i10, int i11, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: drawPath-LG529CI");
        }
        if ((i11 & 4) != 0) {
            f10 = 1.0f;
        }
        float f11 = f10;
        if ((i11 & 8) != 0) {
            w7Cnq5 = JQAVH.eszJ2B0a;
        }
        W7Cnq5 w7Cnq6 = w7Cnq5;
        if ((i11 & 16) != 0) {
            cpUzy = null;
        }
        xbU7b.ajI4U(fjpcyPCD, j10, f11, w7Cnq6, cpUzy, (i11 & 32) != 0 ? osx7Pl0E.eszJ2B0a() : i10);
    }

    static /* synthetic */ void mO2eijT(XbU7b xbU7b, BcXKTU bcXKTU, long j10, long j11, float f10, int i10, C0PPI c0ppi, float f11, CpUzy cpUzy, int i11, int i12, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: drawLine-1RTmtNc");
        }
        xbU7b.ueK9oLv(bcXKTU, j10, j11, (i12 & 8) != 0 ? 0.0f : f10, (i12 & 16) != 0 ? Lx1jI.osx7Pl0E.eszJ2B0a() : i10, (i12 & 32) != 0 ? null : c0ppi, (i12 & 64) != 0 ? 1.0f : f11, (i12 & 128) != 0 ? null : cpUzy, (i12 & 256) != 0 ? osx7Pl0E.eszJ2B0a() : i11);
    }

    static /* synthetic */ void myMyVU(XbU7b xbU7b, ZwLPSrZ zwLPSrZ, long j10, long j11, long j12, long j13, float f10, W7Cnq5 w7Cnq5, CpUzy cpUzy, int i10, int i11, int i12, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: drawImage-AZ2fEMs");
        }
        long jEszJ2B0a = (i12 & 2) != 0 ? SFMiYa.aXYSYCVY.eszJ2B0a() : j10;
        long jEszJ2B0a2 = (i12 & 4) != 0 ? O5Z56VT6.eszJ2B0a(zwLPSrZ.getWidth(), zwLPSrZ.getHeight()) : j11;
        xbU7b.p5ixf7A(zwLPSrZ, jEszJ2B0a, jEszJ2B0a2, (i12 & 8) != 0 ? SFMiYa.aXYSYCVY.eszJ2B0a() : j12, (i12 & 16) != 0 ? jEszJ2B0a2 : j13, (i12 & 32) != 0 ? 1.0f : f10, (i12 & 64) != 0 ? JQAVH.eszJ2B0a : w7Cnq5, (i12 & 128) != 0 ? null : cpUzy, (i12 & 256) != 0 ? osx7Pl0E.eszJ2B0a() : i10, (i12 & ConstantsKt.MINIMUM_BLOCK_SIZE) != 0 ? osx7Pl0E.aXYSYCVY() : i11);
    }

    static /* synthetic */ void oZuW0(XbU7b xbU7b, long j10, float f10, long j11, float f11, W7Cnq5 w7Cnq5, CpUzy cpUzy, int i10, int i11, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: drawCircle-VaOC9Bg");
        }
        if ((i11 & 2) != 0) {
            f10 = VVpVRy.oZ7qYn(xbU7b.eszJ2B0a()) / 2.0f;
        }
        xbU7b.pGHyP(j10, f10, (i11 & 4) != 0 ? xbU7b.gGesuy64() : j11, (i11 & 8) != 0 ? 1.0f : f11, (i11 & 16) != 0 ? JQAVH.eszJ2B0a : w7Cnq5, (i11 & 32) != 0 ? null : cpUzy, (i11 & 64) != 0 ? osx7Pl0E.eszJ2B0a() : i10);
    }

    static /* synthetic */ void pXVfQS(XbU7b xbU7b, long j10, long j11, long j12, float f10, int i10, C0PPI c0ppi, float f11, CpUzy cpUzy, int i11, int i12, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: drawLine-NGM6Ib0");
        }
        xbU7b.e13FQ6(j10, j11, j12, (i12 & 8) != 0 ? 0.0f : f10, (i12 & 16) != 0 ? Lx1jI.osx7Pl0E.eszJ2B0a() : i10, (i12 & 32) != 0 ? null : c0ppi, (i12 & 64) != 0 ? 1.0f : f11, (i12 & 128) != 0 ? null : cpUzy, (i12 & 256) != 0 ? osx7Pl0E.eszJ2B0a() : i11);
    }

    static /* synthetic */ void pfHToxF(XbU7b xbU7b, androidx.compose.ui.graphics.layer.RFQ3AA8 rfq3aa8, long j10, Function1 function1, int i10, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: record-JVtK1S4");
        }
        if ((i10 & 1) != 0) {
            j10 = O5Z56VT6.zDWsfFRp(xbU7b.eszJ2B0a());
        }
        xbU7b.aB0u11(rfq3aa8, j10, function1);
    }

    static /* synthetic */ void pv6OM(XbU7b xbU7b, FjpcyPCD fjpcyPCD, BcXKTU bcXKTU, float f10, W7Cnq5 w7Cnq5, CpUzy cpUzy, int i10, int i11, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: drawPath-GBMwjPU");
        }
        if ((i11 & 4) != 0) {
            f10 = 1.0f;
        }
        float f11 = f10;
        if ((i11 & 8) != 0) {
            w7Cnq5 = JQAVH.eszJ2B0a;
        }
        W7Cnq5 w7Cnq6 = w7Cnq5;
        if ((i11 & 16) != 0) {
            cpUzy = null;
        }
        CpUzy cpUzy2 = cpUzy;
        if ((i11 & 32) != 0) {
            i10 = osx7Pl0E.eszJ2B0a();
        }
        xbU7b.jNLC3lHE(fjpcyPCD, bcXKTU, f11, w7Cnq6, cpUzy2, i10);
    }

    static /* synthetic */ void rE2D9ww(XbU7b xbU7b, long j10, long j11, long j12, float f10, W7Cnq5 w7Cnq5, CpUzy cpUzy, int i10, int i11, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: drawRect-n-J9OG0");
        }
        long jELbhX59K = (i11 & 2) != 0 ? fu36n3.W7Cnq5.aXYSYCVY.eLbhX59K() : j11;
        xbU7b.pCNha(j10, jELbhX59K, (i11 & 4) != 0 ? xbU7b.hykDcAq(xbU7b.eszJ2B0a(), jELbhX59K) : j12, (i11 & 8) != 0 ? 1.0f : f10, (i11 & 16) != 0 ? JQAVH.eszJ2B0a : w7Cnq5, (i11 & 32) != 0 ? null : cpUzy, (i11 & 64) != 0 ? osx7Pl0E.eszJ2B0a() : i10);
    }

    static /* synthetic */ void sgCXktTD(XbU7b xbU7b, List list, int i10, long j10, float f10, int i11, C0PPI c0ppi, float f11, CpUzy cpUzy, int i12, int i13, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: drawPoints-F8ZwMP8");
        }
        xbU7b.pRC4y(list, i10, j10, (i13 & 8) != 0 ? 0.0f : f10, (i13 & 16) != 0 ? DVb0tc.eszJ2B0a.eszJ2B0a() : i11, (i13 & 32) != 0 ? null : c0ppi, (i13 & 64) != 0 ? 1.0f : f11, (i13 & 128) != 0 ? null : cpUzy, (i13 & 256) != 0 ? osx7Pl0E.eszJ2B0a() : i12);
    }

    static /* synthetic */ void supclA(XbU7b xbU7b, ZwLPSrZ zwLPSrZ, long j10, float f10, W7Cnq5 w7Cnq5, CpUzy cpUzy, int i10, int i11, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: drawImage-gbVJVH8");
        }
        xbU7b.gbFHS2(zwLPSrZ, (i11 & 2) != 0 ? fu36n3.W7Cnq5.aXYSYCVY.eLbhX59K() : j10, (i11 & 4) != 0 ? 1.0f : f10, (i11 & 8) != 0 ? JQAVH.eszJ2B0a : w7Cnq5, (i11 & 16) != 0 ? null : cpUzy, (i11 & 32) != 0 ? osx7Pl0E.eszJ2B0a() : i10);
    }

    static /* synthetic */ void znIff(XbU7b xbU7b, BcXKTU bcXKTU, long j10, long j11, long j12, float f10, W7Cnq5 w7Cnq5, CpUzy cpUzy, int i10, int i11, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: drawRoundRect-ZuiqVtQ");
        }
        long jELbhX59K = (i11 & 2) != 0 ? fu36n3.W7Cnq5.aXYSYCVY.eLbhX59K() : j10;
        xbU7b.ksKCnVS(bcXKTU, jELbhX59K, (i11 & 4) != 0 ? xbU7b.hykDcAq(xbU7b.eszJ2B0a(), jELbhX59K) : j11, (i11 & 8) != 0 ? fu36n3.MY3jR.eszJ2B0a.eszJ2B0a() : j12, (i11 & 16) != 0 ? 1.0f : f10, (i11 & 32) != 0 ? JQAVH.eszJ2B0a : w7Cnq5, (i11 & 64) != 0 ? null : cpUzy, (i11 & 128) != 0 ? osx7Pl0E.eszJ2B0a() : i10);
    }

    default void aB0u11(androidx.compose.ui.graphics.layer.RFQ3AA8 rfq3aa8, long j10, Function1 function1) {
        rfq3aa8.gA0EO(this, getLayoutDirection(), j10, new AAnYcst(function1));
    }

    void ajI4U(FjpcyPCD fjpcyPCD, long j10, float f10, W7Cnq5 w7Cnq5, CpUzy cpUzy, int i10);

    void asrpyB(long j10, float f10, float f11, boolean z10, long j11, long j12, float f12, W7Cnq5 w7Cnq5, CpUzy cpUzy, int i10);

    void e13FQ6(long j10, long j11, long j12, float f10, int i10, C0PPI c0ppi, float f11, CpUzy cpUzy, int i11);

    default long eszJ2B0a() {
        return oG3PNj().eszJ2B0a();
    }

    default long gGesuy64() {
        return fu36n3.SFMiYa.aXYSYCVY(oG3PNj().eszJ2B0a());
    }

    void gbFHS2(ZwLPSrZ zwLPSrZ, long j10, float f10, W7Cnq5 w7Cnq5, CpUzy cpUzy, int i10);

    AXWzg4r getLayoutDirection();

    void hk3cm(BcXKTU bcXKTU, float f10, long j10, float f11, W7Cnq5 w7Cnq5, CpUzy cpUzy, int i10);

    default long hykDcAq(long j10, long j11) {
        return fu36n3.SFMiYa.eszJ2B0a(VVpVRy.rjljd6i(j10) - fu36n3.W7Cnq5.uTIfLNK0(j11), VVpVRy.dUI84(j10) - fu36n3.W7Cnq5.uYRSwDm(j11));
    }

    void jNLC3lHE(FjpcyPCD fjpcyPCD, BcXKTU bcXKTU, float f10, W7Cnq5 w7Cnq5, CpUzy cpUzy, int i10);

    void ksKCnVS(BcXKTU bcXKTU, long j10, long j11, long j12, float f10, W7Cnq5 w7Cnq5, CpUzy cpUzy, int i10);

    void kuaYnerb(long j10, long j11, long j12, long j13, W7Cnq5 w7Cnq5, float f10, CpUzy cpUzy, int i10);

    LNd998w oG3PNj();

    void p5ixf7A(ZwLPSrZ zwLPSrZ, long j10, long j11, long j12, long j13, float f10, W7Cnq5 w7Cnq5, CpUzy cpUzy, int i10, int i11);

    void pCNha(long j10, long j11, long j12, float f10, W7Cnq5 w7Cnq5, CpUzy cpUzy, int i10);

    void pGHyP(long j10, float f10, long j11, float f11, W7Cnq5 w7Cnq5, CpUzy cpUzy, int i10);

    void pRC4y(List list, int i10, long j10, float f10, int i11, C0PPI c0ppi, float f11, CpUzy cpUzy, int i12);

    void q621agW(BcXKTU bcXKTU, long j10, long j11, float f10, W7Cnq5 w7Cnq5, CpUzy cpUzy, int i10);

    void qCP0O(BcXKTU bcXKTU, long j10, long j11, float f10, W7Cnq5 w7Cnq5, CpUzy cpUzy, int i10);

    void ueK9oLv(BcXKTU bcXKTU, long j10, long j11, float f10, int i10, C0PPI c0ppi, float f11, CpUzy cpUzy, int i11);
}
