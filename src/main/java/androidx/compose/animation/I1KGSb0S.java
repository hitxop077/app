package androidx.compose.animation;

import androidx.compose.ui.layout.CuakH3s9;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.ranges.RangesKt;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class I1KGSb0S extends androidx.compose.ui.JQAVH.RFQ3AA8 implements androidx.compose.ui.layout.N1vNRFSd, androidx.compose.ui.node.NUIvmoc, androidx.compose.ui.modifier.GU39Hcg {
    public androidx.compose.ui.graphics.layer.RFQ3AA8 cOkM2;
    public final androidx.compose.ui.modifier.W7Cnq5 sRtu3PUY;
    public UvR31Td xnFvJEz;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst extends Lambda implements Function1 {
        final /* synthetic */ long $lookaheadSize;
        final /* synthetic */ CuakH3s9 $placeable;
        final /* synthetic */ I1KGSb0S this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AAnYcst(CuakH3s9 cuakH3s9, I1KGSb0S i1KGSb0S, long j10) {
            super(1);
            this.$placeable = cuakH3s9;
            this.this$0 = i1KGSb0S;
            this.$lookaheadSize = j10;
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            invoke((CuakH3s9.MY3jR) obj);
            return Unit.INSTANCE;
        }

        public final void invoke(CuakH3s9.MY3jR mY3jR) {
            fu36n3.W7Cnq5 w7Cnq5ZDWsfFRp;
            androidx.compose.ui.layout.Jg4Z0Io9 jg4Z0Io9ZDWsfFRp = mY3jR.zDWsfFRp();
            if (jg4Z0Io9ZDWsfFRp != null) {
                I1KGSb0S i1KGSb0S = this.this$0;
                long j10 = this.$lookaheadSize;
                long jBzHsCEa = i1KGSb0S.ywA25jds().bzHsCEa(jg4Z0Io9ZDWsfFRp, fu36n3.W7Cnq5.aXYSYCVY.eLbhX59K());
                if (i1KGSb0S.rFPiQv6().eLbhX59K() == null) {
                    i1KGSb0S.rFPiQv6().mTWLV(fu36n3.JQAVH.aXYSYCVY(jBzHsCEa, j10));
                }
                w7Cnq5ZDWsfFRp = fu36n3.W7Cnq5.zDWsfFRp(jBzHsCEa);
            } else {
                w7Cnq5ZDWsfFRp = null;
            }
            CuakH3s9.MY3jR.rjljd6i(mY3jR, this.$placeable, 0, 0, 0.0f, 4, null);
            if (w7Cnq5ZDWsfFRp != null) {
                I1KGSb0S i1KGSb0S2 = this.this$0;
                i1KGSb0S2.rFPiQv6().uTIfLNK0(i1KGSb0S2.lfkSI(), this.$lookaheadSize, w7Cnq5ZDWsfFRp.bsO5Vo());
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class LNd998w extends Lambda implements Function0 {
        public static final LNd998w INSTANCE = new LNd998w();

        public LNd998w() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Void invoke() {
            return null;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR extends Lambda implements Function1 {
        final /* synthetic */ androidx.compose.ui.graphics.drawscope.RFQ3AA8 $this_draw;
        final /* synthetic */ I1KGSb0S this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public MY3jR(androidx.compose.ui.graphics.drawscope.RFQ3AA8 rfq3aa8, I1KGSb0S i1KGSb0S) {
            super(1);
            this.$this_draw = rfq3aa8;
            this.this$0 = i1KGSb0S;
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            invoke((androidx.compose.ui.graphics.drawscope.XbU7b) obj);
            return Unit.INSTANCE;
        }

        public final void invoke(androidx.compose.ui.graphics.drawscope.XbU7b xbU7b) {
            this.$this_draw.rD35B();
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class N1vNRFSd extends Lambda implements Function1 {
        final /* synthetic */ CuakH3s9 $placeable;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public N1vNRFSd(CuakH3s9 cuakH3s9) {
            super(1);
            this.$placeable = cuakH3s9;
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            invoke((CuakH3s9.MY3jR) obj);
            return Unit.INSTANCE;
        }

        public final void invoke(CuakH3s9.MY3jR mY3jR) {
            long jUTIfLNK0;
            androidx.compose.ui.layout.Jg4Z0Io9 jg4Z0Io9ZDWsfFRp;
            if (!I1KGSb0S.this.rFPiQv6().zDWsfFRp()) {
                androidx.compose.ui.layout.Jg4Z0Io9 jg4Z0Io9ZDWsfFRp2 = mY3jR.zDWsfFRp();
                if (jg4Z0Io9ZDWsfFRp2 != null) {
                    I1KGSb0S.this.roOlr(jg4Z0Io9ZDWsfFRp2);
                }
                CuakH3s9.MY3jR.rjljd6i(mY3jR, this.$placeable, 0, 0, 0.0f, 4, null);
                return;
            }
            if (I1KGSb0S.this.rFPiQv6().oZ7qYn() != null) {
                VVpVRy vVpVRyXtQACAHT = I1KGSb0S.this.xtQACAHT();
                fu36n3.HicDZW hicDZWELbhX59K = I1KGSb0S.this.rFPiQv6().eLbhX59K();
                Intrinsics.checkNotNull(hicDZWELbhX59K);
                fu36n3.HicDZW hicDZWOZ7qYn = I1KGSb0S.this.rFPiQv6().oZ7qYn();
                Intrinsics.checkNotNull(hicDZWOZ7qYn);
                vVpVRyXtQACAHT.eszJ2B0a(hicDZWELbhX59K, hicDZWOZ7qYn);
            }
            fu36n3.HicDZW hicDZWOZ7qYn2 = I1KGSb0S.this.xtQACAHT().oZ7qYn();
            androidx.compose.ui.layout.Jg4Z0Io9 jg4Z0Io9ZDWsfFRp3 = mY3jR.zDWsfFRp();
            fu36n3.W7Cnq5 w7Cnq5ZDWsfFRp = jg4Z0Io9ZDWsfFRp3 != null ? fu36n3.W7Cnq5.zDWsfFRp(I1KGSb0S.this.j7Fl83().bzHsCEa(jg4Z0Io9ZDWsfFRp3, fu36n3.W7Cnq5.aXYSYCVY.eLbhX59K())) : null;
            if (hicDZWOZ7qYn2 != null) {
                if (I1KGSb0S.this.xtQACAHT().osx7Pl0E()) {
                    I1KGSb0S.this.rFPiQv6().mTWLV(hicDZWOZ7qYn2);
                }
                jUTIfLNK0 = hicDZWOZ7qYn2.uTIfLNK0();
            } else {
                if (I1KGSb0S.this.xtQACAHT().osx7Pl0E() && (jg4Z0Io9ZDWsfFRp = mY3jR.zDWsfFRp()) != null) {
                    I1KGSb0S.this.roOlr(jg4Z0Io9ZDWsfFRp);
                }
                fu36n3.HicDZW hicDZWELbhX59K2 = I1KGSb0S.this.rFPiQv6().eLbhX59K();
                Intrinsics.checkNotNull(hicDZWELbhX59K2);
                jUTIfLNK0 = hicDZWELbhX59K2.uTIfLNK0();
            }
            long jRJCQt16 = w7Cnq5ZDWsfFRp != null ? fu36n3.W7Cnq5.rJCQt16(jUTIfLNK0, w7Cnq5ZDWsfFRp.bsO5Vo()) : fu36n3.W7Cnq5.aXYSYCVY.eLbhX59K();
            CuakH3s9.MY3jR.rjljd6i(mY3jR, this.$placeable, Math.round(fu36n3.W7Cnq5.uTIfLNK0(jRJCQt16)), Math.round(fu36n3.W7Cnq5.uYRSwDm(jRJCQt16)), 0.0f, 4, null);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class RFQ3AA8 extends Lambda implements Function0 {
        public RFQ3AA8() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final androidx.compose.ui.layout.Jg4Z0Io9 invoke() {
            return I1KGSb0S.this.xh7Miikf();
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class XbU7b extends Lambda implements Function0 {
        public XbU7b() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final androidx.compose.ui.layout.Jg4Z0Io9 invoke() {
            return I1KGSb0S.this.xh7Miikf();
        }
    }

    public I1KGSb0S(UvR31Td uvR31Td) {
        this.xnFvJEz = uvR31Td;
        this.cOkM2 = uvR31Td.osx7Pl0E();
        this.sRtu3PUY = androidx.compose.ui.modifier.HicDZW.aXYSYCVY(TuplesKt.to(UjGBKKw.eszJ2B0a(), uvR31Td));
    }

    private final void jG8vLKI(androidx.compose.ui.graphics.layer.RFQ3AA8 rfq3aa8) {
        if (rfq3aa8 == null) {
            androidx.compose.ui.graphics.layer.RFQ3AA8 rfq3aa9 = this.cOkM2;
            if (rfq3aa9 != null) {
                androidx.compose.ui.node.Lx1jI.zPJpxWz(this).aXYSYCVY(rfq3aa9);
            }
        } else {
            this.xnFvJEz.oyaOvpOs(rfq3aa8);
        }
        this.cOkM2 = rfq3aa8;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final QChIE25g rFPiQv6() {
        return this.xnFvJEz.uTIfLNK0();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final VVpVRy xtQACAHT() {
        return this.xnFvJEz.zDWsfFRp();
    }

    @Override // androidx.compose.ui.layout.N1vNRFSd
    public androidx.compose.ui.layout.O0DWnU baBvqf(androidx.compose.ui.layout.XbU7b xbU7b, androidx.compose.ui.layout.QChIE25g qChIE25g, long j10) {
        if (rFPiQv6().zDWsfFRp()) {
            fu36n3.HicDZW hicDZWOZ7qYn = xtQACAHT().oZ7qYn();
            if (hicDZWOZ7qYn == null) {
                hicDZWOZ7qYn = rFPiQv6().eLbhX59K();
            }
            if (hicDZWOZ7qYn != null) {
                long jELbhX59K = fxz8mb.O5Z56VT6.eLbhX59K(hicDZWOZ7qYn.qLLw0g());
                int iDUI84 = fxz8mb.NUIvmoc.dUI84(jELbhX59K);
                int iOsx7Pl0E = fxz8mb.NUIvmoc.osx7Pl0E(jELbhX59K);
                if (iDUI84 == Integer.MAX_VALUE || iOsx7Pl0E == Integer.MAX_VALUE) {
                    throw new IllegalArgumentException(("Error: Infinite width/height is invalid. animated bounds: " + xtQACAHT().oZ7qYn() + ", current bounds: " + rFPiQv6().eLbhX59K()).toString());
                }
                j10 = fxz8mb.AAnYcst.aXYSYCVY.eLbhX59K(RangesKt.coerceAtLeast(iDUI84, 0), RangesKt.coerceAtLeast(iOsx7Pl0E, 0));
            }
        }
        return nuVNgEgU(xbU7b, qChIE25g.pIeOLUO0(j10));
    }

    @Override // androidx.compose.ui.modifier.GU39Hcg
    public androidx.compose.ui.modifier.W7Cnq5 bzHsCEa() {
        return this.sRtu3PUY;
    }

    public final androidx.compose.ui.layout.Jg4Z0Io9 j7Fl83() {
        return rFPiQv6().osx7Pl0E().oZ7qYn();
    }

    @Override // androidx.compose.ui.node.NUIvmoc
    public void jAM6dcNA(androidx.compose.ui.graphics.drawscope.RFQ3AA8 rfq3aa8) {
        UvR31Td uvR31Td = this.xnFvJEz;
        O0DWnU.MY3jR mY3jROZ7qYn = uvR31Td.oZ7qYn();
        O0DWnU.RFQ3AA8 rfq3aa8RJCQt16 = this.xnFvJEz.rJCQt16();
        fu36n3.HicDZW hicDZWELbhX59K = rFPiQv6().eLbhX59K();
        Intrinsics.checkNotNull(hicDZWELbhX59K);
        uvR31Td.rtsRj(mY3jROZ7qYn.eszJ2B0a(rfq3aa8RJCQt16, hicDZWELbhX59K, rfq3aa8.getLayoutDirection(), androidx.compose.ui.node.Lx1jI.rjljd6i(this)));
        androidx.compose.ui.graphics.layer.RFQ3AA8 rfq3aa8Osx7Pl0E = this.xnFvJEz.osx7Pl0E();
        if (rfq3aa8Osx7Pl0E != null) {
            androidx.compose.ui.graphics.drawscope.XbU7b.pfHToxF(rfq3aa8, rfq3aa8Osx7Pl0E, 0L, new MY3jR(rfq3aa8, this), 1, null);
            if (this.xnFvJEz.mTWLV()) {
                androidx.compose.ui.graphics.layer.N1vNRFSd.eszJ2B0a(rfq3aa8, rfq3aa8Osx7Pl0E);
                return;
            }
            return;
        }
        throw new IllegalArgumentException(("Error: Layer is null when accessed for shared bounds/element : " + rFPiQv6().ivfTYNl() + ",target: " + this.xnFvJEz.zDWsfFRp().osx7Pl0E() + ", is attached: " + aaT6EaG()).toString());
    }

    @Override // androidx.compose.ui.JQAVH.RFQ3AA8
    public void lJEvO() {
        super.lJEvO();
        jG8vLKI(null);
        this.xnFvJEz.sMxPLer(null);
        this.xnFvJEz.n84TFkA9(LNd998w.INSTANCE);
    }

    public final UvR31Td lfkSI() {
        return this.xnFvJEz;
    }

    @Override // androidx.compose.ui.JQAVH.RFQ3AA8
    public void m8rcW6() {
        super.m8rcW6();
        jAMNa31d(UjGBKKw.eszJ2B0a(), this.xnFvJEz);
        this.xnFvJEz.sMxPLer((UvR31Td) yxejkub(UjGBKKw.eszJ2B0a()));
        jG8vLKI(androidx.compose.ui.node.Lx1jI.zPJpxWz(this).eszJ2B0a());
        this.xnFvJEz.n84TFkA9(new RFQ3AA8());
    }

    @Override // androidx.compose.ui.JQAVH.RFQ3AA8
    public void nTsRtF9() {
        super.nTsRtF9();
        androidx.compose.ui.graphics.layer.RFQ3AA8 rfq3aa8 = this.cOkM2;
        if (rfq3aa8 != null) {
            androidx.compose.ui.node.Lx1jI.zPJpxWz(this).aXYSYCVY(rfq3aa8);
        }
        jG8vLKI(androidx.compose.ui.node.Lx1jI.zPJpxWz(this).eszJ2B0a());
    }

    public final androidx.compose.ui.layout.O0DWnU nuVNgEgU(androidx.compose.ui.layout.QLaNltKD qLaNltKD, CuakH3s9 cuakH3s9) {
        long jEszJ2B0a = this.xnFvJEz.zPJpxWz().eszJ2B0a(xh7Miikf().aXYSYCVY(), fxz8mb.O5Z56VT6.eszJ2B0a(cuakH3s9.yeAakhkZ(), cuakH3s9.sxIF4R1()));
        return androidx.compose.ui.layout.QLaNltKD.fJF5ikJ(qLaNltKD, fxz8mb.NUIvmoc.dUI84(jEszJ2B0a), fxz8mb.NUIvmoc.osx7Pl0E(jEszJ2B0a), null, new N1vNRFSd(cuakH3s9), 4, null);
    }

    @Override // androidx.compose.ui.node.PGzD6265
    public androidx.compose.ui.layout.O0DWnU osx7Pl0E(androidx.compose.ui.layout.QLaNltKD qLaNltKD, androidx.compose.ui.layout.QChIE25g qChIE25g, long j10) {
        CuakH3s9 cuakH3s9PIeOLUO0 = qChIE25g.pIeOLUO0(j10);
        return androidx.compose.ui.layout.QLaNltKD.fJF5ikJ(qLaNltKD, cuakH3s9PIeOLUO0.yeAakhkZ(), cuakH3s9PIeOLUO0.sxIF4R1(), null, new AAnYcst(cuakH3s9PIeOLUO0, this, fu36n3.SFMiYa.eszJ2B0a(cuakH3s9PIeOLUO0.yeAakhkZ(), cuakH3s9PIeOLUO0.sxIF4R1())), 4, null);
    }

    @Override // androidx.compose.ui.layout.N1vNRFSd
    public boolean pe41HzYS(long j10) {
        return rFPiQv6().zDWsfFRp() && this.xnFvJEz.uTIfLNK0().osx7Pl0E().osx7Pl0E();
    }

    public final void roOlr(androidx.compose.ui.layout.Jg4Z0Io9 jg4Z0Io9) {
        rFPiQv6().mTWLV(fu36n3.JQAVH.aXYSYCVY(j7Fl83().bzHsCEa(jg4Z0Io9, fu36n3.W7Cnq5.aXYSYCVY.eLbhX59K()), fu36n3.SFMiYa.eszJ2B0a(fxz8mb.NUIvmoc.dUI84(jg4Z0Io9.aXYSYCVY()), fxz8mb.NUIvmoc.osx7Pl0E(jg4Z0Io9.aXYSYCVY()))));
    }

    public final androidx.compose.ui.layout.Jg4Z0Io9 xh7Miikf() {
        return this.xnFvJEz.uTIfLNK0().osx7Pl0E().yxejkub(androidx.compose.ui.node.Lx1jI.qLLw0g(this));
    }

    public final void yFlnvGrD(UvR31Td uvR31Td) {
        if (Intrinsics.areEqual(uvR31Td, this.xnFvJEz)) {
            return;
        }
        this.xnFvJEz = uvR31Td;
        if (aaT6EaG()) {
            jAMNa31d(UjGBKKw.eszJ2B0a(), uvR31Td);
            this.xnFvJEz.sMxPLer((UvR31Td) yxejkub(UjGBKKw.eszJ2B0a()));
            this.xnFvJEz.oyaOvpOs(this.cOkM2);
            this.xnFvJEz.n84TFkA9(new XbU7b());
        }
    }

    public final androidx.compose.ui.layout.Jg4Z0Io9 ywA25jds() {
        return rFPiQv6().osx7Pl0E().dUI84();
    }
}
