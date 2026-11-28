package androidx.compose.animation;

import androidx.compose.animation.core.ROakya;
import androidx.compose.runtime.QwG7ExJ;
import androidx.compose.ui.graphics.JmDWKvbs;
import androidx.compose.ui.layout.CuakH3s9;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class XR9Xco extends EY5bX {
    public androidx.compose.ui.RFQ3AA8 c7YX1WU9;
    public ROakya.MY3jR cOkM2;
    public boolean gzG2nSGx;
    public Function0 kEFka3;
    public H8UuVVi lw3QOa;
    public GMtmhHQ nhkrxQ;
    public RkdvoZ qLTwSRg;
    public ROakya.MY3jR sRtu3PUY;
    public ROakya xnFvJEz;
    public ROakya.MY3jR ytgMq;
    public long aunfN = Bv3FS.eLbhX59K();
    public long lxTJQA = fxz8mb.RFQ3AA8.aXYSYCVY(0, 0, 0, 0, 15, null);
    public final Function1 unpHX = new HicDZW();
    public final Function1 jac3rpKK = new JQAVH();

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst extends Lambda implements Function1 {
        final /* synthetic */ CuakH3s9 $placeable;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AAnYcst(CuakH3s9 cuakH3s9) {
            super(1);
            this.$placeable = cuakH3s9;
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            invoke((CuakH3s9.MY3jR) obj);
            return Unit.INSTANCE;
        }

        public final void invoke(CuakH3s9.MY3jR mY3jR) {
            CuakH3s9.MY3jR.rjljd6i(mY3jR, this.$placeable, 0, 0, 0.0f, 4, null);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class GU39Hcg extends Lambda implements Function1 {
        final /* synthetic */ long $target;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public GU39Hcg(long j10) {
            super(1);
            this.$target = j10;
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            return fxz8mb.SFMiYa.aXYSYCVY(m33invokeBjo55l4((AXWzg4r) obj));
        }

        /* JADX INFO: renamed from: invoke-Bjo55l4, reason: not valid java name */
        public final long m33invokeBjo55l4(AXWzg4r aXWzg4r) {
            return XR9Xco.this.jG8vLKI(aXWzg4r, this.$target);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class HicDZW extends Lambda implements Function1 {
        public HicDZW() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public final androidx.compose.animation.core.EY5bX invoke(ROakya.AAnYcst aAnYcst) {
            AXWzg4r aXWzg4r = AXWzg4r.PreEnter;
            AXWzg4r aXWzg4r2 = AXWzg4r.Visible;
            androidx.compose.animation.core.EY5bX eY5bXAXYSYCVY = null;
            if (aAnYcst.eszJ2B0a(aXWzg4r, aXWzg4r2)) {
                VI3TfJlk vI3TfJlkEszJ2B0a = XR9Xco.this.aJzbOa5L().aXYSYCVY().eszJ2B0a();
                if (vI3TfJlkEszJ2B0a != null) {
                    eY5bXAXYSYCVY = vI3TfJlkEszJ2B0a.aXYSYCVY();
                }
            } else if (aAnYcst.eszJ2B0a(aXWzg4r2, AXWzg4r.PostExit)) {
                VI3TfJlk vI3TfJlkEszJ2B0a2 = XR9Xco.this.ygu2r().aXYSYCVY().eszJ2B0a();
                if (vI3TfJlkEszJ2B0a2 != null) {
                    eY5bXAXYSYCVY = vI3TfJlkEszJ2B0a2.aXYSYCVY();
                }
            } else {
                eY5bXAXYSYCVY = Jg4Z0Io9.zDWsfFRp;
            }
            return eY5bXAXYSYCVY == null ? Jg4Z0Io9.zDWsfFRp : eY5bXAXYSYCVY;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class JQAVH extends Lambda implements Function1 {
        public JQAVH() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public final androidx.compose.animation.core.EY5bX invoke(ROakya.AAnYcst aAnYcst) {
            androidx.compose.animation.core.EY5bX eY5bXEszJ2B0a;
            androidx.compose.animation.core.EY5bX eY5bXEszJ2B0a2;
            AXWzg4r aXWzg4r = AXWzg4r.PreEnter;
            AXWzg4r aXWzg4r2 = AXWzg4r.Visible;
            if (aAnYcst.eszJ2B0a(aXWzg4r, aXWzg4r2)) {
                ZTkvew3 zTkvew3Osx7Pl0E = XR9Xco.this.aJzbOa5L().aXYSYCVY().osx7Pl0E();
                return (zTkvew3Osx7Pl0E == null || (eY5bXEszJ2B0a2 = zTkvew3Osx7Pl0E.eszJ2B0a()) == null) ? Jg4Z0Io9.eLbhX59K : eY5bXEszJ2B0a2;
            }
            if (!aAnYcst.eszJ2B0a(aXWzg4r2, AXWzg4r.PostExit)) {
                return Jg4Z0Io9.eLbhX59K;
            }
            ZTkvew3 zTkvew3Osx7Pl0E2 = XR9Xco.this.ygu2r().aXYSYCVY().osx7Pl0E();
            return (zTkvew3Osx7Pl0E2 == null || (eY5bXEszJ2B0a = zTkvew3Osx7Pl0E2.eszJ2B0a()) == null) ? Jg4Z0Io9.eLbhX59K : eY5bXEszJ2B0a;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class LNd998w extends Lambda implements Function1 {
        final /* synthetic */ CuakH3s9 $this_run;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public LNd998w(CuakH3s9 cuakH3s9) {
            super(1);
            this.$this_run = cuakH3s9;
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            invoke((CuakH3s9.MY3jR) obj);
            return Unit.INSTANCE;
        }

        public final void invoke(CuakH3s9.MY3jR mY3jR) {
            CuakH3s9.MY3jR.rjljd6i(mY3jR, this.$this_run, 0, 0, 0.0f, 4, null);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public /* synthetic */ class MY3jR {
        public static final /* synthetic */ int[] eszJ2B0a;

        static {
            int[] iArr = new int[AXWzg4r.values().length];
            try {
                iArr[AXWzg4r.Visible.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[AXWzg4r.PreEnter.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[AXWzg4r.PostExit.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            eszJ2B0a = iArr;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class N1vNRFSd extends Lambda implements Function1 {
        final /* synthetic */ long $target;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public N1vNRFSd(long j10) {
            super(1);
            this.$target = j10;
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            return fxz8mb.NUIvmoc.aXYSYCVY(m34invokeYEO4UFw((AXWzg4r) obj));
        }

        /* JADX INFO: renamed from: invoke-YEO4UFw, reason: not valid java name */
        public final long m34invokeYEO4UFw(AXWzg4r aXWzg4r) {
            return XR9Xco.this.xh7Miikf(aXWzg4r, this.$target);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class RFQ3AA8 extends Lambda implements Function1 {
        final /* synthetic */ Function1<JmDWKvbs, Unit> $layerBlock;
        final /* synthetic */ long $offset;
        final /* synthetic */ long $offsetDelta;
        final /* synthetic */ CuakH3s9 $placeable;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public RFQ3AA8(CuakH3s9 cuakH3s9, long j10, long j11, Function1<? super JmDWKvbs, Unit> function1) {
            super(1);
            this.$placeable = cuakH3s9;
            this.$offset = j10;
            this.$offsetDelta = j11;
            this.$layerBlock = function1;
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            invoke((CuakH3s9.MY3jR) obj);
            return Unit.INSTANCE;
        }

        public final void invoke(CuakH3s9.MY3jR mY3jR) {
            mY3jR.bsO5Vo(this.$placeable, fxz8mb.SFMiYa.zPJpxWz(this.$offsetDelta) + fxz8mb.SFMiYa.zPJpxWz(this.$offset), fxz8mb.SFMiYa.qLLw0g(this.$offsetDelta) + fxz8mb.SFMiYa.qLLw0g(this.$offset), 0.0f, this.$layerBlock);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class W7Cnq5 extends Lambda implements Function1 {
        final /* synthetic */ long $target;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public W7Cnq5(long j10) {
            super(1);
            this.$target = j10;
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            return fxz8mb.SFMiYa.aXYSYCVY(m35invokeBjo55l4((AXWzg4r) obj));
        }

        /* JADX INFO: renamed from: invoke-Bjo55l4, reason: not valid java name */
        public final long m35invokeBjo55l4(AXWzg4r aXWzg4r) {
            return XR9Xco.this.yFlnvGrD(aXWzg4r, this.$target);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class XbU7b extends Lambda implements Function1 {
        public static final XbU7b INSTANCE = new XbU7b();

        public XbU7b() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public final androidx.compose.animation.core.EY5bX invoke(ROakya.AAnYcst aAnYcst) {
            return Jg4Z0Io9.eLbhX59K;
        }
    }

    public XR9Xco(ROakya rOakya, ROakya.MY3jR mY3jR, ROakya.MY3jR mY3jR2, ROakya.MY3jR mY3jR3, H8UuVVi h8UuVVi, RkdvoZ rkdvoZ, Function0 function0, GMtmhHQ gMtmhHQ) {
        this.xnFvJEz = rOakya;
        this.cOkM2 = mY3jR;
        this.sRtu3PUY = mY3jR2;
        this.ytgMq = mY3jR3;
        this.lw3QOa = h8UuVVi;
        this.qLTwSRg = rkdvoZ;
        this.kEFka3 = function0;
        this.nhkrxQ = gMtmhHQ;
    }

    public final H8UuVVi aJzbOa5L() {
        return this.lw3QOa;
    }

    public final void j7Fl83(long j10) {
        this.gzG2nSGx = true;
        this.lxTJQA = j10;
    }

    public final long jG8vLKI(AXWzg4r aXWzg4r, long j10) {
        Function1 function1AXYSYCVY;
        Function1 function1AXYSYCVY2;
        ZTkvew3 zTkvew3Osx7Pl0E = this.lw3QOa.aXYSYCVY().osx7Pl0E();
        long jEszJ2B0a = (zTkvew3Osx7Pl0E == null || (function1AXYSYCVY2 = zTkvew3Osx7Pl0E.aXYSYCVY()) == null) ? fxz8mb.SFMiYa.aXYSYCVY.eszJ2B0a() : ((fxz8mb.SFMiYa) function1AXYSYCVY2.invoke(fxz8mb.NUIvmoc.aXYSYCVY(j10))).rJCQt16();
        ZTkvew3 zTkvew3Osx7Pl0E2 = this.qLTwSRg.aXYSYCVY().osx7Pl0E();
        long jEszJ2B0a2 = (zTkvew3Osx7Pl0E2 == null || (function1AXYSYCVY = zTkvew3Osx7Pl0E2.aXYSYCVY()) == null) ? fxz8mb.SFMiYa.aXYSYCVY.eszJ2B0a() : ((fxz8mb.SFMiYa) function1AXYSYCVY.invoke(fxz8mb.NUIvmoc.aXYSYCVY(j10))).rJCQt16();
        int i10 = MY3jR.eszJ2B0a[aXWzg4r.ordinal()];
        if (i10 == 1) {
            return fxz8mb.SFMiYa.aXYSYCVY.eszJ2B0a();
        }
        if (i10 == 2) {
            return jEszJ2B0a;
        }
        if (i10 == 3) {
            return jEszJ2B0a2;
        }
        throw new NoWhenBranchMatchedException();
    }

    public final void lfkSI(ROakya.MY3jR mY3jR) {
        this.ytgMq = mY3jR;
    }

    @Override // androidx.compose.ui.JQAVH.RFQ3AA8
    public void m8rcW6() {
        super.m8rcW6();
        this.gzG2nSGx = false;
        this.aunfN = Bv3FS.eLbhX59K();
    }

    public final androidx.compose.ui.RFQ3AA8 mbqfW() {
        androidx.compose.ui.RFQ3AA8 rfq3aa8EszJ2B0a;
        androidx.compose.ui.RFQ3AA8 rfq3aa8EszJ2B0a2;
        if (this.xnFvJEz.uYRSwDm().eszJ2B0a(AXWzg4r.PreEnter, AXWzg4r.Visible)) {
            VI3TfJlk vI3TfJlkEszJ2B0a = this.lw3QOa.aXYSYCVY().eszJ2B0a();
            if (vI3TfJlkEszJ2B0a != null && (rfq3aa8EszJ2B0a2 = vI3TfJlkEszJ2B0a.eszJ2B0a()) != null) {
                return rfq3aa8EszJ2B0a2;
            }
            VI3TfJlk vI3TfJlkEszJ2B0a2 = this.qLTwSRg.aXYSYCVY().eszJ2B0a();
            if (vI3TfJlkEszJ2B0a2 != null) {
                return vI3TfJlkEszJ2B0a2.eszJ2B0a();
            }
            return null;
        }
        VI3TfJlk vI3TfJlkEszJ2B0a3 = this.qLTwSRg.aXYSYCVY().eszJ2B0a();
        if (vI3TfJlkEszJ2B0a3 != null && (rfq3aa8EszJ2B0a = vI3TfJlkEszJ2B0a3.eszJ2B0a()) != null) {
            return rfq3aa8EszJ2B0a;
        }
        VI3TfJlk vI3TfJlkEszJ2B0a4 = this.lw3QOa.aXYSYCVY().eszJ2B0a();
        if (vI3TfJlkEszJ2B0a4 != null) {
            return vI3TfJlkEszJ2B0a4.eszJ2B0a();
        }
        return null;
    }

    public final void mpAwBV(Function0 function0) {
        this.kEFka3 = function0;
    }

    public final void mtvoSHYx(RkdvoZ rkdvoZ) {
        this.qLTwSRg = rkdvoZ;
    }

    public final void nuVNgEgU(ROakya rOakya) {
        this.xnFvJEz = rOakya;
    }

    @Override // androidx.compose.ui.node.PGzD6265
    public androidx.compose.ui.layout.O0DWnU osx7Pl0E(androidx.compose.ui.layout.QLaNltKD qLaNltKD, androidx.compose.ui.layout.QChIE25g qChIE25g, long j10) {
        QwG7ExJ qwG7ExJEszJ2B0a;
        QwG7ExJ qwG7ExJEszJ2B0a2;
        if (this.xnFvJEz.oZ7qYn() == this.xnFvJEz.mTWLV()) {
            this.c7YX1WU9 = null;
        } else if (this.c7YX1WU9 == null) {
            androidx.compose.ui.RFQ3AA8 rfq3aa8MbqfW = mbqfW();
            if (rfq3aa8MbqfW == null) {
                rfq3aa8MbqfW = androidx.compose.ui.RFQ3AA8.eszJ2B0a.yxejkub();
            }
            this.c7YX1WU9 = rfq3aa8MbqfW;
        }
        if (qLaNltKD.nCkWf()) {
            CuakH3s9 cuakH3s9PIeOLUO0 = qChIE25g.pIeOLUO0(j10);
            long jEszJ2B0a = fxz8mb.O5Z56VT6.eszJ2B0a(cuakH3s9PIeOLUO0.yeAakhkZ(), cuakH3s9PIeOLUO0.sxIF4R1());
            this.aunfN = jEszJ2B0a;
            j7Fl83(j10);
            return androidx.compose.ui.layout.QLaNltKD.fJF5ikJ(qLaNltKD, fxz8mb.NUIvmoc.dUI84(jEszJ2B0a), fxz8mb.NUIvmoc.osx7Pl0E(jEszJ2B0a), null, new AAnYcst(cuakH3s9PIeOLUO0), 4, null);
        }
        if (!((Boolean) this.kEFka3.invoke()).booleanValue()) {
            CuakH3s9 cuakH3s9PIeOLUO1 = qChIE25g.pIeOLUO0(j10);
            return androidx.compose.ui.layout.QLaNltKD.fJF5ikJ(qLaNltKD, cuakH3s9PIeOLUO1.yeAakhkZ(), cuakH3s9PIeOLUO1.sxIF4R1(), null, new LNd998w(cuakH3s9PIeOLUO1), 4, null);
        }
        Function1 function1EszJ2B0a = this.nhkrxQ.eszJ2B0a();
        CuakH3s9 cuakH3s9PIeOLUO2 = qChIE25g.pIeOLUO0(j10);
        long jEszJ2B0a2 = fxz8mb.O5Z56VT6.eszJ2B0a(cuakH3s9PIeOLUO2.yeAakhkZ(), cuakH3s9PIeOLUO2.sxIF4R1());
        long j11 = Bv3FS.zDWsfFRp(this.aunfN) ? this.aunfN : jEszJ2B0a2;
        ROakya.MY3jR mY3jR = this.cOkM2;
        QwG7ExJ qwG7ExJEszJ2B0a3 = mY3jR != null ? mY3jR.eszJ2B0a(this.unpHX, new N1vNRFSd(j11)) : null;
        if (qwG7ExJEszJ2B0a3 != null) {
            jEszJ2B0a2 = ((fxz8mb.NUIvmoc) qwG7ExJEszJ2B0a3.getValue()).zPJpxWz();
        }
        long jOsx7Pl0E = fxz8mb.RFQ3AA8.osx7Pl0E(j10, jEszJ2B0a2);
        ROakya.MY3jR mY3jR2 = this.sRtu3PUY;
        long jEszJ2B0a3 = (mY3jR2 == null || (qwG7ExJEszJ2B0a2 = mY3jR2.eszJ2B0a(XbU7b.INSTANCE, new W7Cnq5(j11))) == null) ? fxz8mb.SFMiYa.aXYSYCVY.eszJ2B0a() : ((fxz8mb.SFMiYa) qwG7ExJEszJ2B0a2.getValue()).rJCQt16();
        ROakya.MY3jR mY3jR3 = this.ytgMq;
        long jEszJ2B0a4 = (mY3jR3 == null || (qwG7ExJEszJ2B0a = mY3jR3.eszJ2B0a(this.jac3rpKK, new GU39Hcg(j11))) == null) ? fxz8mb.SFMiYa.aXYSYCVY.eszJ2B0a() : ((fxz8mb.SFMiYa) qwG7ExJEszJ2B0a.getValue()).rJCQt16();
        androidx.compose.ui.RFQ3AA8 rfq3aa8 = this.c7YX1WU9;
        return androidx.compose.ui.layout.QLaNltKD.fJF5ikJ(qLaNltKD, fxz8mb.NUIvmoc.dUI84(jOsx7Pl0E), fxz8mb.NUIvmoc.osx7Pl0E(jOsx7Pl0E), null, new RFQ3AA8(cuakH3s9PIeOLUO2, fxz8mb.SFMiYa.uYRSwDm(rfq3aa8 != null ? rfq3aa8.eszJ2B0a(j11, jOsx7Pl0E, fxz8mb.AXWzg4r.Ltr) : fxz8mb.SFMiYa.aXYSYCVY.eszJ2B0a(), jEszJ2B0a4), jEszJ2B0a3, function1EszJ2B0a), 4, null);
    }

    public final void rFPiQv6(ROakya.MY3jR mY3jR) {
        this.cOkM2 = mY3jR;
    }

    public final long xh7Miikf(AXWzg4r aXWzg4r, long j10) {
        Function1 function1ZDWsfFRp;
        Function1 function1ZDWsfFRp2;
        int i10 = MY3jR.eszJ2B0a[aXWzg4r.ordinal()];
        if (i10 != 1) {
            if (i10 == 2) {
                VI3TfJlk vI3TfJlkEszJ2B0a = this.lw3QOa.aXYSYCVY().eszJ2B0a();
                if (vI3TfJlkEszJ2B0a != null && (function1ZDWsfFRp = vI3TfJlkEszJ2B0a.zDWsfFRp()) != null) {
                    return ((fxz8mb.NUIvmoc) function1ZDWsfFRp.invoke(fxz8mb.NUIvmoc.aXYSYCVY(j10))).zPJpxWz();
                }
            } else {
                if (i10 != 3) {
                    throw new NoWhenBranchMatchedException();
                }
                VI3TfJlk vI3TfJlkEszJ2B0a2 = this.qLTwSRg.aXYSYCVY().eszJ2B0a();
                if (vI3TfJlkEszJ2B0a2 != null && (function1ZDWsfFRp2 = vI3TfJlkEszJ2B0a2.zDWsfFRp()) != null) {
                    return ((fxz8mb.NUIvmoc) function1ZDWsfFRp2.invoke(fxz8mb.NUIvmoc.aXYSYCVY(j10))).zPJpxWz();
                }
            }
        }
        return j10;
    }

    public final void xtQACAHT(GMtmhHQ gMtmhHQ) {
        this.nhkrxQ = gMtmhHQ;
    }

    public final long yFlnvGrD(AXWzg4r aXWzg4r, long j10) {
        if (this.c7YX1WU9 == null) {
            return fxz8mb.SFMiYa.aXYSYCVY.eszJ2B0a();
        }
        if (mbqfW() == null) {
            return fxz8mb.SFMiYa.aXYSYCVY.eszJ2B0a();
        }
        if (Intrinsics.areEqual(this.c7YX1WU9, mbqfW())) {
            return fxz8mb.SFMiYa.aXYSYCVY.eszJ2B0a();
        }
        int i10 = MY3jR.eszJ2B0a[aXWzg4r.ordinal()];
        if (i10 == 1) {
            return fxz8mb.SFMiYa.aXYSYCVY.eszJ2B0a();
        }
        if (i10 == 2) {
            return fxz8mb.SFMiYa.aXYSYCVY.eszJ2B0a();
        }
        if (i10 != 3) {
            throw new NoWhenBranchMatchedException();
        }
        VI3TfJlk vI3TfJlkEszJ2B0a = this.qLTwSRg.aXYSYCVY().eszJ2B0a();
        if (vI3TfJlkEszJ2B0a == null) {
            return fxz8mb.SFMiYa.aXYSYCVY.eszJ2B0a();
        }
        long jZPJpxWz = ((fxz8mb.NUIvmoc) vI3TfJlkEszJ2B0a.zDWsfFRp().invoke(fxz8mb.NUIvmoc.aXYSYCVY(j10))).zPJpxWz();
        androidx.compose.ui.RFQ3AA8 rfq3aa8MbqfW = mbqfW();
        Intrinsics.checkNotNull(rfq3aa8MbqfW);
        fxz8mb.AXWzg4r aXWzg4r2 = fxz8mb.AXWzg4r.Ltr;
        long jEszJ2B0a = rfq3aa8MbqfW.eszJ2B0a(j10, jZPJpxWz, aXWzg4r2);
        androidx.compose.ui.RFQ3AA8 rfq3aa8 = this.c7YX1WU9;
        Intrinsics.checkNotNull(rfq3aa8);
        return fxz8mb.SFMiYa.uTIfLNK0(jEszJ2B0a, rfq3aa8.eszJ2B0a(j10, jZPJpxWz, aXWzg4r2));
    }

    public final RkdvoZ ygu2r() {
        return this.qLTwSRg;
    }

    public final void ytuWpJ(H8UuVVi h8UuVVi) {
        this.lw3QOa = h8UuVVi;
    }

    public final void ywA25jds(ROakya.MY3jR mY3jR) {
        this.sRtu3PUY = mY3jR;
    }
}
