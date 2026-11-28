package androidx.compose.ui.graphics.vector;

import androidx.compose.runtime.AWBQ0Hz;
import androidx.compose.runtime.FjjWA4N;
import androidx.compose.ui.graphics.CpUzy;
import androidx.compose.ui.graphics.TYys0Y;
import androidx.compose.ui.graphics.ZwLPSrZ;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class VVpVRy extends Bv3FS {
    public final androidx.compose.ui.graphics.vector.RFQ3AA8 aXYSYCVY;
    public final FjjWA4N dUI84;
    public String eLbhX59K;
    public final androidx.compose.ui.graphics.vector.MY3jR ivfTYNl;
    public CpUzy oZ7qYn;
    public Function0 osx7Pl0E;
    public float q1ORKN;
    public float qLLw0g;
    public final FjjWA4N rjljd6i;
    public final Function1 uTIfLNK0;
    public boolean zDWsfFRp;
    public long zPJpxWz;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst extends Lambda implements Function1 {
        public AAnYcst() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            invoke((androidx.compose.ui.graphics.drawscope.XbU7b) obj);
            return Unit.INSTANCE;
        }

        public final void invoke(androidx.compose.ui.graphics.drawscope.XbU7b xbU7b) {
            androidx.compose.ui.graphics.vector.RFQ3AA8 rfq3aa8Q1ORKN = VVpVRy.this.q1ORKN();
            VVpVRy vVpVRy = VVpVRy.this;
            float f10 = vVpVRy.qLLw0g;
            float f11 = vVpVRy.q1ORKN;
            long jELbhX59K = fu36n3.W7Cnq5.aXYSYCVY.eLbhX59K();
            androidx.compose.ui.graphics.drawscope.LNd998w lNd998wOG3PNj = xbU7b.oG3PNj();
            long jEszJ2B0a = lNd998wOG3PNj.eszJ2B0a();
            lNd998wOG3PNj.zDWsfFRp().c1pvtY();
            try {
                lNd998wOG3PNj.dUI84().osx7Pl0E(f10, f11, jELbhX59K);
                rfq3aa8Q1ORKN.eszJ2B0a(xbU7b);
            } finally {
                lNd998wOG3PNj.zDWsfFRp().rJCQt16();
                lNd998wOG3PNj.ivfTYNl(jEszJ2B0a);
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR extends Lambda implements Function1 {
        public MY3jR() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            invoke((Bv3FS) obj);
            return Unit.INSTANCE;
        }

        public final void invoke(Bv3FS bv3FS) {
            VVpVRy.this.oZ7qYn();
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class RFQ3AA8 extends Lambda implements Function0 {
        public static final RFQ3AA8 INSTANCE = new RFQ3AA8();

        public RFQ3AA8() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Object invoke() {
            m204invoke();
            return Unit.INSTANCE;
        }

        /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
        public final void m204invoke() {
        }
    }

    public VVpVRy(androidx.compose.ui.graphics.vector.RFQ3AA8 rfq3aa8) {
        super(null);
        this.aXYSYCVY = rfq3aa8;
        rfq3aa8.zDWsfFRp(new MY3jR());
        this.eLbhX59K = "";
        this.zDWsfFRp = true;
        this.ivfTYNl = new androidx.compose.ui.graphics.vector.MY3jR();
        this.osx7Pl0E = RFQ3AA8.INSTANCE;
        this.dUI84 = AWBQ0Hz.ivfTYNl(null, null, 2, null);
        fu36n3.VVpVRy.MY3jR mY3jR = fu36n3.VVpVRy.aXYSYCVY;
        this.rjljd6i = AWBQ0Hz.ivfTYNl(fu36n3.VVpVRy.eLbhX59K(mY3jR.aXYSYCVY()), null, 2, null);
        this.zPJpxWz = mY3jR.eszJ2B0a();
        this.qLLw0g = 1.0f;
        this.q1ORKN = 1.0f;
        this.uTIfLNK0 = new AAnYcst();
    }

    @Override // androidx.compose.ui.graphics.vector.Bv3FS
    public void eszJ2B0a(androidx.compose.ui.graphics.drawscope.XbU7b xbU7b) {
        rjljd6i(xbU7b, 1.0f, null);
    }

    public final void mTWLV(String str) {
        this.eLbhX59K = str;
    }

    public final void oZ7qYn() {
        this.zDWsfFRp = true;
        this.osx7Pl0E.invoke();
    }

    public final androidx.compose.ui.graphics.vector.RFQ3AA8 q1ORKN() {
        return this.aXYSYCVY;
    }

    public final CpUzy qLLw0g() {
        return (CpUzy) this.dUI84.getValue();
    }

    public final void rJCQt16(long j10) {
        this.rjljd6i.setValue(fu36n3.VVpVRy.eLbhX59K(j10));
    }

    public final void rjljd6i(androidx.compose.ui.graphics.drawscope.XbU7b xbU7b, float f10, CpUzy cpUzy) {
        androidx.compose.ui.graphics.drawscope.XbU7b xbU7b2;
        int iEszJ2B0a = (this.aXYSYCVY.zPJpxWz() && this.aXYSYCVY.dUI84() != 16 && U080F.dUI84(qLLw0g()) && U080F.dUI84(cpUzy)) ? TYys0Y.aXYSYCVY.eszJ2B0a() : TYys0Y.aXYSYCVY.aXYSYCVY();
        if (!this.zDWsfFRp && fu36n3.VVpVRy.osx7Pl0E(this.zPJpxWz, xbU7b.eszJ2B0a()) && TYys0Y.rjljd6i(iEszJ2B0a, zPJpxWz())) {
            xbU7b2 = xbU7b;
        } else {
            this.oZ7qYn = TYys0Y.rjljd6i(iEszJ2B0a, TYys0Y.aXYSYCVY.eszJ2B0a()) ? CpUzy.MY3jR.aXYSYCVY(CpUzy.aXYSYCVY, this.aXYSYCVY.dUI84(), 0, 2, null) : null;
            this.qLLw0g = fu36n3.VVpVRy.rjljd6i(xbU7b.eszJ2B0a()) / fu36n3.VVpVRy.rjljd6i(uTIfLNK0());
            this.q1ORKN = fu36n3.VVpVRy.dUI84(xbU7b.eszJ2B0a()) / fu36n3.VVpVRy.dUI84(uTIfLNK0());
            xbU7b2 = xbU7b;
            this.ivfTYNl.aXYSYCVY(iEszJ2B0a, fxz8mb.O5Z56VT6.eszJ2B0a((int) Math.ceil(fu36n3.VVpVRy.rjljd6i(xbU7b.eszJ2B0a())), (int) Math.ceil(fu36n3.VVpVRy.dUI84(xbU7b.eszJ2B0a()))), xbU7b2, xbU7b.getLayoutDirection(), this.uTIfLNK0);
            this.zDWsfFRp = false;
            this.zPJpxWz = xbU7b2.eszJ2B0a();
        }
        if (cpUzy == null) {
            cpUzy = qLLw0g() != null ? qLLw0g() : this.oZ7qYn;
        }
        this.ivfTYNl.eLbhX59K(xbU7b2, f10, cpUzy);
    }

    public String toString() {
        String str = "Params: \tname: " + this.eLbhX59K + "\n\tviewportWidth: " + fu36n3.VVpVRy.rjljd6i(uTIfLNK0()) + "\n\tviewportHeight: " + fu36n3.VVpVRy.dUI84(uTIfLNK0()) + "\n";
        Intrinsics.checkNotNullExpressionValue(str, "StringBuilder().apply(builderAction).toString()");
        return str;
    }

    public final long uTIfLNK0() {
        return ((fu36n3.VVpVRy) this.rjljd6i.getValue()).uTIfLNK0();
    }

    public final void uYRSwDm(CpUzy cpUzy) {
        this.dUI84.setValue(cpUzy);
    }

    public final void yxejkub(Function0 function0) {
        this.osx7Pl0E = function0;
    }

    public final int zPJpxWz() {
        ZwLPSrZ zwLPSrZZDWsfFRp = this.ivfTYNl.zDWsfFRp();
        return zwLPSrZZDWsfFRp != null ? zwLPSrZZDWsfFRp.aXYSYCVY() : TYys0Y.aXYSYCVY.aXYSYCVY();
    }
}
