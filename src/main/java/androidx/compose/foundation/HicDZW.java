package androidx.compose.foundation;

import androidx.compose.ui.graphics.ANa7XE;
import androidx.compose.ui.graphics.BB13E1gA;
import androidx.compose.ui.graphics.CpUzy;
import androidx.compose.ui.graphics.EmRtIy;
import androidx.compose.ui.graphics.FjjWA4N;
import androidx.compose.ui.graphics.FjpcyPCD;
import androidx.compose.ui.graphics.H2DWl;
import androidx.compose.ui.graphics.LzHtV;
import androidx.compose.ui.graphics.OKFkKs;
import androidx.compose.ui.graphics.TYys0Y;
import androidx.compose.ui.graphics.Wg91SLQ;
import androidx.compose.ui.graphics.ZwLPSrZ;
import androidx.compose.ui.graphics.ZzUok5;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Ref;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class HicDZW extends androidx.compose.ui.node.VVpVRy {
    public final androidx.compose.ui.draw.N1vNRFSd kEFka3;
    public androidx.compose.ui.graphics.BcXKTU lw3QOa;
    public H2DWl qLTwSRg;
    public W7Cnq5 sRtu3PUY;
    public float ytgMq;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst extends Lambda implements Function1 {
        final /* synthetic */ Ref.ObjectRef<ZwLPSrZ> $cacheImageBitmap;
        final /* synthetic */ CpUzy $colorFilter;
        final /* synthetic */ fu36n3.HicDZW $pathBounds;
        final /* synthetic */ long $pathBoundsSize;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AAnYcst(fu36n3.HicDZW hicDZW, Ref.ObjectRef<ZwLPSrZ> objectRef, long j10, CpUzy cpUzy) {
            super(1);
            this.$pathBounds = hicDZW;
            this.$cacheImageBitmap = objectRef;
            this.$pathBoundsSize = j10;
            this.$colorFilter = cpUzy;
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            invoke((androidx.compose.ui.graphics.drawscope.RFQ3AA8) obj);
            return Unit.INSTANCE;
        }

        public final void invoke(androidx.compose.ui.graphics.drawscope.RFQ3AA8 rfq3aa8) {
            rfq3aa8.rD35B();
            float fRjljd6i = this.$pathBounds.rjljd6i();
            float fQ1ORKN = this.$pathBounds.q1ORKN();
            Ref.ObjectRef<ZwLPSrZ> objectRef = this.$cacheImageBitmap;
            long j10 = this.$pathBoundsSize;
            CpUzy cpUzy = this.$colorFilter;
            rfq3aa8.oG3PNj().dUI84().eLbhX59K(fRjljd6i, fQ1ORKN);
            try {
                androidx.compose.ui.graphics.drawscope.XbU7b.myMyVU(rfq3aa8, objectRef.element, 0L, j10, 0L, 0L, 0.0f, null, cpUzy, 0, 0, 890, null);
            } finally {
                rfq3aa8.oG3PNj().dUI84().eLbhX59K(-fRjljd6i, -fQ1ORKN);
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class LNd998w extends Lambda implements Function1 {
        final /* synthetic */ androidx.compose.ui.graphics.BcXKTU $brush;
        final /* synthetic */ FjpcyPCD $roundedRectPath;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public LNd998w(FjpcyPCD fjpcyPCD, androidx.compose.ui.graphics.BcXKTU bcXKTU) {
            super(1);
            this.$roundedRectPath = fjpcyPCD;
            this.$brush = bcXKTU;
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            invoke((androidx.compose.ui.graphics.drawscope.RFQ3AA8) obj);
            return Unit.INSTANCE;
        }

        public final void invoke(androidx.compose.ui.graphics.drawscope.RFQ3AA8 rfq3aa8) {
            rfq3aa8.rD35B();
            androidx.compose.ui.graphics.drawscope.XbU7b.pv6OM(rfq3aa8, this.$roundedRectPath, this.$brush, 0.0f, null, null, 0, 60, null);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR extends Lambda implements Function1 {
        final /* synthetic */ androidx.compose.ui.graphics.BcXKTU $brush;
        final /* synthetic */ OKFkKs.MY3jR $outline;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public MY3jR(OKFkKs.MY3jR mY3jR, androidx.compose.ui.graphics.BcXKTU bcXKTU) {
            super(1);
            this.$outline = mY3jR;
            this.$brush = bcXKTU;
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            invoke((androidx.compose.ui.graphics.drawscope.RFQ3AA8) obj);
            return Unit.INSTANCE;
        }

        public final void invoke(androidx.compose.ui.graphics.drawscope.RFQ3AA8 rfq3aa8) {
            rfq3aa8.rD35B();
            androidx.compose.ui.graphics.drawscope.XbU7b.pv6OM(rfq3aa8, this.$outline.aXYSYCVY(), this.$brush, 0.0f, null, null, 0, 60, null);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class N1vNRFSd extends Lambda implements Function1 {
        public N1vNRFSd() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public final androidx.compose.ui.draw.Bv3FS invoke(androidx.compose.ui.draw.W7Cnq5 w7Cnq5) {
            if (w7Cnq5.wsnPLH(HicDZW.this.xh7Miikf()) < 0.0f || fu36n3.VVpVRy.oZ7qYn(w7Cnq5.eszJ2B0a()) <= 0.0f) {
                return GU39Hcg.qLLw0g(w7Cnq5);
            }
            float f10 = 2;
            float fMin = Math.min(fxz8mb.GU39Hcg.uTIfLNK0(HicDZW.this.xh7Miikf(), fxz8mb.GU39Hcg.vo5p9AUA.eszJ2B0a()) ? 1.0f : (float) Math.ceil(w7Cnq5.wsnPLH(HicDZW.this.xh7Miikf())), (float) Math.ceil(fu36n3.VVpVRy.oZ7qYn(w7Cnq5.eszJ2B0a()) / f10));
            float f11 = fMin / f10;
            long jEszJ2B0a = fu36n3.GU39Hcg.eszJ2B0a(f11, f11);
            long jEszJ2B0a2 = fu36n3.SFMiYa.eszJ2B0a(fu36n3.VVpVRy.rjljd6i(w7Cnq5.eszJ2B0a()) - fMin, fu36n3.VVpVRy.dUI84(w7Cnq5.eszJ2B0a()) - fMin);
            boolean z10 = f10 * fMin > fu36n3.VVpVRy.oZ7qYn(w7Cnq5.eszJ2B0a());
            OKFkKs oKFkKsEszJ2B0a = HicDZW.this.nuVNgEgU().eszJ2B0a(w7Cnq5.eszJ2B0a(), w7Cnq5.getLayoutDirection(), w7Cnq5);
            if (oKFkKsEszJ2B0a instanceof OKFkKs.MY3jR) {
                HicDZW hicDZW = HicDZW.this;
                return hicDZW.ywA25jds(w7Cnq5, hicDZW.lfkSI(), (OKFkKs.MY3jR) oKFkKsEszJ2B0a, z10, fMin);
            }
            if (oKFkKsEszJ2B0a instanceof OKFkKs.RFQ3AA8) {
                HicDZW hicDZW2 = HicDZW.this;
                return hicDZW2.rFPiQv6(w7Cnq5, hicDZW2.lfkSI(), (OKFkKs.RFQ3AA8) oKFkKsEszJ2B0a, jEszJ2B0a, jEszJ2B0a2, z10, fMin);
            }
            if (oKFkKsEszJ2B0a instanceof OKFkKs.AAnYcst) {
                return GU39Hcg.q1ORKN(w7Cnq5, HicDZW.this.lfkSI(), jEszJ2B0a, jEszJ2B0a2, z10, fMin);
            }
            throw new NoWhenBranchMatchedException();
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class RFQ3AA8 extends Lambda implements Function1 {
        final /* synthetic */ long $borderSize;
        final /* synthetic */ androidx.compose.ui.graphics.drawscope.Lx1jI $borderStroke;
        final /* synthetic */ androidx.compose.ui.graphics.BcXKTU $brush;
        final /* synthetic */ long $cornerRadius;
        final /* synthetic */ boolean $fillArea;
        final /* synthetic */ float $halfStroke;
        final /* synthetic */ float $strokeWidth;
        final /* synthetic */ long $topLeft;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public RFQ3AA8(boolean z10, androidx.compose.ui.graphics.BcXKTU bcXKTU, long j10, float f10, float f11, long j11, long j12, androidx.compose.ui.graphics.drawscope.Lx1jI lx1jI) {
            super(1);
            this.$fillArea = z10;
            this.$brush = bcXKTU;
            this.$cornerRadius = j10;
            this.$halfStroke = f10;
            this.$strokeWidth = f11;
            this.$topLeft = j11;
            this.$borderSize = j12;
            this.$borderStroke = lx1jI;
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            invoke((androidx.compose.ui.graphics.drawscope.RFQ3AA8) obj);
            return Unit.INSTANCE;
        }

        public final void invoke(androidx.compose.ui.graphics.drawscope.RFQ3AA8 rfq3aa8) {
            rfq3aa8.rD35B();
            if (this.$fillArea) {
                androidx.compose.ui.graphics.drawscope.XbU7b.znIff(rfq3aa8, this.$brush, 0L, 0L, this.$cornerRadius, 0.0f, null, null, 0, 246, null);
                return;
            }
            float fZDWsfFRp = fu36n3.MY3jR.zDWsfFRp(this.$cornerRadius);
            float f10 = this.$halfStroke;
            if (fZDWsfFRp >= f10) {
                androidx.compose.ui.graphics.drawscope.XbU7b.znIff(rfq3aa8, this.$brush, this.$topLeft, this.$borderSize, GU39Hcg.uTIfLNK0(this.$cornerRadius, f10), 0.0f, this.$borderStroke, null, 0, 208, null);
                return;
            }
            float f11 = this.$strokeWidth;
            float fRjljd6i = fu36n3.VVpVRy.rjljd6i(rfq3aa8.eszJ2B0a()) - this.$strokeWidth;
            float fDUI84 = fu36n3.VVpVRy.dUI84(rfq3aa8.eszJ2B0a()) - this.$strokeWidth;
            int iEszJ2B0a = LzHtV.eszJ2B0a.eszJ2B0a();
            androidx.compose.ui.graphics.BcXKTU bcXKTU = this.$brush;
            long j10 = this.$cornerRadius;
            androidx.compose.ui.graphics.drawscope.LNd998w lNd998wOG3PNj = rfq3aa8.oG3PNj();
            long jEszJ2B0a = lNd998wOG3PNj.eszJ2B0a();
            lNd998wOG3PNj.zDWsfFRp().c1pvtY();
            try {
                lNd998wOG3PNj.dUI84().aXYSYCVY(f11, f11, fRjljd6i, fDUI84, iEszJ2B0a);
                androidx.compose.ui.graphics.drawscope.XbU7b.znIff(rfq3aa8, bcXKTU, 0L, 0L, j10, 0.0f, null, null, 0, 246, null);
            } finally {
                lNd998wOG3PNj.zDWsfFRp().rJCQt16();
                lNd998wOG3PNj.ivfTYNl(jEszJ2B0a);
            }
        }
    }

    public /* synthetic */ HicDZW(float f10, androidx.compose.ui.graphics.BcXKTU bcXKTU, H2DWl h2DWl, DefaultConstructorMarker defaultConstructorMarker) {
        this(f10, bcXKTU, h2DWl);
    }

    public final void jG8vLKI(androidx.compose.ui.graphics.BcXKTU bcXKTU) {
        if (Intrinsics.areEqual(this.lw3QOa, bcXKTU)) {
            return;
        }
        this.lw3QOa = bcXKTU;
        this.kEFka3.tF6en9aP();
    }

    public final androidx.compose.ui.graphics.BcXKTU lfkSI() {
        return this.lw3QOa;
    }

    public final void nZaGFW(H2DWl h2DWl) {
        if (Intrinsics.areEqual(this.qLTwSRg, h2DWl)) {
            return;
        }
        this.qLTwSRg = h2DWl;
        this.kEFka3.tF6en9aP();
    }

    public final H2DWl nuVNgEgU() {
        return this.qLTwSRg;
    }

    public final androidx.compose.ui.draw.Bv3FS rFPiQv6(androidx.compose.ui.draw.W7Cnq5 w7Cnq5, androidx.compose.ui.graphics.BcXKTU bcXKTU, OKFkKs.RFQ3AA8 rfq3aa8, long j10, long j11, boolean z10, float f10) {
        if (fu36n3.Bv3FS.dUI84(rfq3aa8.aXYSYCVY())) {
            return w7Cnq5.jAM6dcNA(new RFQ3AA8(z10, bcXKTU, rfq3aa8.aXYSYCVY().oZ7qYn(), f10 / 2, f10, j10, j11, new androidx.compose.ui.graphics.drawscope.Lx1jI(f10, 0.0f, 0, 0, null, 30, null)));
        }
        if (this.sRtu3PUY == null) {
            this.sRtu3PUY = new W7Cnq5(null, null, null, null, 15, null);
        }
        W7Cnq5 w7Cnq6 = this.sRtu3PUY;
        Intrinsics.checkNotNull(w7Cnq6);
        return w7Cnq5.jAM6dcNA(new LNd998w(GU39Hcg.zPJpxWz(w7Cnq6.dUI84(), rfq3aa8.aXYSYCVY(), f10, z10), bcXKTU));
    }

    public final float xh7Miikf() {
        return this.ytgMq;
    }

    public final void yFlnvGrD(float f10) {
        if (fxz8mb.GU39Hcg.uTIfLNK0(this.ytgMq, f10)) {
            return;
        }
        this.ytgMq = f10;
        this.kEFka3.tF6en9aP();
    }

    /* JADX WARN: Code duplicated, block: B:28:0x00d8  */
    /* JADX WARN: Type inference failed for: r24v3, types: [T, androidx.compose.ui.graphics.ZwLPSrZ] */
    public final androidx.compose.ui.draw.Bv3FS ywA25jds(androidx.compose.ui.draw.W7Cnq5 w7Cnq5, androidx.compose.ui.graphics.BcXKTU bcXKTU, OKFkKs.MY3jR mY3jR, boolean z10, float f10) throws Throwable {
        int iAXYSYCVY;
        CpUzy cpUzyAXYSYCVY;
        boolean z11;
        W7Cnq5 w7Cnq6;
        Ref.ObjectRef objectRef;
        ZwLPSrZ zwLPSrZ;
        Wg91SLQ wg91SLQ;
        float f11;
        float f12;
        androidx.compose.ui.graphics.drawscope.LNd998w lNd998w;
        long j10;
        if (z10) {
            return w7Cnq5.jAM6dcNA(new MY3jR(mY3jR, bcXKTU));
        }
        if (bcXKTU instanceof BB13E1gA) {
            iAXYSYCVY = TYys0Y.aXYSYCVY.eszJ2B0a();
            cpUzyAXYSYCVY = CpUzy.MY3jR.aXYSYCVY(CpUzy.aXYSYCVY, ((BB13E1gA) bcXKTU).eszJ2B0a(), 0, 2, null);
        } else {
            iAXYSYCVY = TYys0Y.aXYSYCVY.aXYSYCVY();
            cpUzyAXYSYCVY = null;
        }
        int i10 = iAXYSYCVY;
        fu36n3.HicDZW bounds = mY3jR.aXYSYCVY().getBounds();
        if (this.sRtu3PUY == null) {
            this.sRtu3PUY = new W7Cnq5(null, null, null, null, 15, null);
        }
        W7Cnq5 w7Cnq7 = this.sRtu3PUY;
        Intrinsics.checkNotNull(w7Cnq7);
        FjpcyPCD fjpcyPCDDUI84 = w7Cnq7.dUI84();
        fjpcyPCDDUI84.reset();
        FjpcyPCD.rtsRj(fjpcyPCDDUI84, bounds, null, 2, null);
        fjpcyPCDDUI84.oyaOvpOs(fjpcyPCDDUI84, mY3jR.aXYSYCVY(), ZzUok5.eszJ2B0a.eszJ2B0a());
        Ref.ObjectRef objectRef2 = new Ref.ObjectRef();
        long jEszJ2B0a = fxz8mb.O5Z56VT6.eszJ2B0a((int) Math.ceil(bounds.uYRSwDm()), (int) Math.ceil(bounds.oZ7qYn()));
        W7Cnq5 w7Cnq8 = this.sRtu3PUY;
        Intrinsics.checkNotNull(w7Cnq8);
        ZwLPSrZ zwLPSrZ2 = w7Cnq8.eszJ2B0a;
        Wg91SLQ wg91SLQ2 = w7Cnq8.aXYSYCVY;
        TYys0Y tYys0YOsx7Pl0E = zwLPSrZ2 != null ? TYys0Y.osx7Pl0E(zwLPSrZ2.aXYSYCVY()) : null;
        if (!(tYys0YOsx7Pl0E == null ? false : TYys0Y.rjljd6i(tYys0YOsx7Pl0E.q1ORKN(), TYys0Y.aXYSYCVY.aXYSYCVY()))) {
            z11 = TYys0Y.oZ7qYn(i10, zwLPSrZ2 != null ? TYys0Y.osx7Pl0E(zwLPSrZ2.aXYSYCVY()) : null);
        }
        if (zwLPSrZ2 == null || wg91SLQ2 == null || fu36n3.VVpVRy.rjljd6i(w7Cnq5.eszJ2B0a()) > zwLPSrZ2.getWidth() || fu36n3.VVpVRy.dUI84(w7Cnq5.eszJ2B0a()) > zwLPSrZ2.getHeight() || !z11) {
            w7Cnq6 = w7Cnq8;
            objectRef = objectRef2;
            ZwLPSrZ zwLPSrZAXYSYCVY = EmRtIy.aXYSYCVY(fxz8mb.NUIvmoc.dUI84(jEszJ2B0a), fxz8mb.NUIvmoc.osx7Pl0E(jEszJ2B0a), i10, false, null, 24, null);
            w7Cnq6.eszJ2B0a = zwLPSrZAXYSYCVY;
            Wg91SLQ wg91SLQEszJ2B0a = FjjWA4N.eszJ2B0a(zwLPSrZAXYSYCVY);
            w7Cnq6.aXYSYCVY = wg91SLQEszJ2B0a;
            zwLPSrZ = zwLPSrZAXYSYCVY;
            wg91SLQ = wg91SLQEszJ2B0a;
        } else {
            w7Cnq6 = w7Cnq8;
            objectRef = objectRef2;
            wg91SLQ = wg91SLQ2;
            zwLPSrZ = zwLPSrZ2;
        }
        androidx.compose.ui.graphics.drawscope.MY3jR mY3jR2 = w7Cnq6.eLbhX59K;
        if (mY3jR2 == null) {
            mY3jR2 = new androidx.compose.ui.graphics.drawscope.MY3jR();
            w7Cnq6.eLbhX59K = mY3jR2;
        }
        androidx.compose.ui.graphics.drawscope.MY3jR mY3jR3 = mY3jR2;
        long jIvfTYNl = fxz8mb.O5Z56VT6.ivfTYNl(jEszJ2B0a);
        fxz8mb.AXWzg4r layoutDirection = w7Cnq5.getLayoutDirection();
        androidx.compose.ui.graphics.drawscope.MY3jR.C0508MY3jR c0508MY3jRFk0tr = mY3jR3.fk0tr();
        fxz8mb.LNd998w lNd998wEszJ2B0a = c0508MY3jRFk0tr.eszJ2B0a();
        fxz8mb.AXWzg4r aXWzg4rAXYSYCVY = c0508MY3jRFk0tr.aXYSYCVY();
        Wg91SLQ wg91SLQELbhX59K = c0508MY3jRFk0tr.eLbhX59K();
        long jZDWsfFRp = c0508MY3jRFk0tr.zDWsfFRp();
        androidx.compose.ui.graphics.drawscope.MY3jR.C0508MY3jR c0508MY3jRFk0tr2 = mY3jR3.fk0tr();
        c0508MY3jRFk0tr2.zPJpxWz(w7Cnq5);
        c0508MY3jRFk0tr2.qLLw0g(layoutDirection);
        c0508MY3jRFk0tr2.rjljd6i(wg91SLQ);
        c0508MY3jRFk0tr2.q1ORKN(jIvfTYNl);
        wg91SLQ.c1pvtY();
        long jEszJ2B0a2 = ANa7XE.aXYSYCVY.eszJ2B0a();
        androidx.compose.ui.graphics.CuakH3s9.MY3jR mY3jR4 = androidx.compose.ui.graphics.CuakH3s9.eszJ2B0a;
        androidx.compose.ui.graphics.drawscope.XbU7b.rE2D9ww(mY3jR3, jEszJ2B0a2, 0L, jIvfTYNl, 0.0f, null, null, mY3jR4.eszJ2B0a(), 58, null);
        float f13 = -bounds.rjljd6i();
        float f14 = -bounds.q1ORKN();
        mY3jR3.oG3PNj().dUI84().eLbhX59K(f13, f14);
        try {
            Ref.ObjectRef objectRef3 = objectRef;
            Wg91SLQ wg91SLQ3 = wg91SLQ;
            CpUzy cpUzy = cpUzyAXYSYCVY;
            ?? r24 = zwLPSrZ;
            f12 = f14;
            f11 = f13;
            try {
                androidx.compose.ui.graphics.drawscope.XbU7b.pv6OM(mY3jR3, mY3jR.aXYSYCVY(), bcXKTU, 0.0f, new androidx.compose.ui.graphics.drawscope.Lx1jI(f10 * 2, 0.0f, 0, 0, null, 30, null), null, 0, 52, null);
                float f15 = 1;
                float fRjljd6i = (fu36n3.VVpVRy.rjljd6i(mY3jR3.eszJ2B0a()) + f15) / fu36n3.VVpVRy.rjljd6i(mY3jR3.eszJ2B0a());
                float fDUI84 = (fu36n3.VVpVRy.dUI84(mY3jR3.eszJ2B0a()) + f15) / fu36n3.VVpVRy.dUI84(mY3jR3.eszJ2B0a());
                long jGGesuy64 = mY3jR3.gGesuy64();
                androidx.compose.ui.graphics.drawscope.LNd998w lNd998wOG3PNj = mY3jR3.oG3PNj();
                long jEszJ2B0a3 = lNd998wOG3PNj.eszJ2B0a();
                lNd998wOG3PNj.zDWsfFRp().c1pvtY();
                try {
                    lNd998wOG3PNj.dUI84().osx7Pl0E(fRjljd6i, fDUI84, jGGesuy64);
                    j10 = jEszJ2B0a3;
                    try {
                        androidx.compose.ui.graphics.drawscope.XbU7b.pv6OM(mY3jR3, fjpcyPCDDUI84, bcXKTU, 0.0f, null, null, mY3jR4.eszJ2B0a(), 28, null);
                        lNd998wOG3PNj.zDWsfFRp().rJCQt16();
                        lNd998wOG3PNj.ivfTYNl(j10);
                        mY3jR3.oG3PNj().dUI84().eLbhX59K(-f11, -f12);
                        wg91SLQ3.rJCQt16();
                        androidx.compose.ui.graphics.drawscope.MY3jR.C0508MY3jR c0508MY3jRFk0tr3 = mY3jR3.fk0tr();
                        c0508MY3jRFk0tr3.zPJpxWz(lNd998wEszJ2B0a);
                        c0508MY3jRFk0tr3.qLLw0g(aXWzg4rAXYSYCVY);
                        c0508MY3jRFk0tr3.rjljd6i(wg91SLQELbhX59K);
                        c0508MY3jRFk0tr3.q1ORKN(jZDWsfFRp);
                        r24.eszJ2B0a();
                        objectRef3.element = r24;
                        return w7Cnq5.jAM6dcNA(new AAnYcst(bounds, objectRef3, jEszJ2B0a, cpUzy));
                    } catch (Throwable th2) {
                        th = th2;
                        lNd998w = lNd998wOG3PNj;
                        lNd998w.zDWsfFRp().rJCQt16();
                        lNd998w.ivfTYNl(j10);
                        throw th;
                    }
                } catch (Throwable th3) {
                    th = th3;
                    lNd998w = lNd998wOG3PNj;
                    j10 = jEszJ2B0a3;
                }
            } catch (Throwable th4) {
                th = th4;
                mY3jR3.oG3PNj().dUI84().eLbhX59K(-f11, -f12);
                throw th;
            }
        } catch (Throwable th5) {
            th = th5;
            f11 = f13;
            f12 = f14;
        }
    }

    public HicDZW(float f10, androidx.compose.ui.graphics.BcXKTU bcXKTU, H2DWl h2DWl) {
        this.ytgMq = f10;
        this.lw3QOa = bcXKTU;
        this.qLTwSRg = h2DWl;
        this.kEFka3 = (androidx.compose.ui.draw.N1vNRFSd) mbqfW(androidx.compose.ui.draw.Lx1jI.eszJ2B0a(new N1vNRFSd()));
    }
}
