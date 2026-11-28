package androidx.compose.ui.draw;

import androidx.compose.ui.graphics.Uax1Qkb;
import androidx.compose.ui.node.CuakH3s9;
import androidx.compose.ui.node.Db8eU7XV;
import androidx.compose.ui.node.IJQvNt;
import kotlin.KotlinNothingValueException;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class XbU7b extends androidx.compose.ui.JQAVH.RFQ3AA8 implements N1vNRFSd, CuakH3s9, LNd998w {
    public boolean cOkM2;
    public O5Z56VT6 sRtu3PUY;
    public final W7Cnq5 xnFvJEz;
    public Function1 ytgMq;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst extends Lambda implements Function0 {
        final /* synthetic */ W7Cnq5 $this_apply;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AAnYcst(W7Cnq5 w7Cnq5) {
            super(0);
            this.$this_apply = w7Cnq5;
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Object invoke() {
            m189invoke();
            return Unit.INSTANCE;
        }

        /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
        public final void m189invoke() {
            XbU7b.this.mbqfW().invoke(this.$this_apply);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR extends Lambda implements Function0 {
        public MY3jR() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Uax1Qkb invoke() {
            return XbU7b.this.aJzbOa5L();
        }
    }

    public XbU7b(W7Cnq5 w7Cnq5, Function1 function1) {
        this.xnFvJEz = w7Cnq5;
        this.ytgMq = function1;
        w7Cnq5.oyaOvpOs(this);
        w7Cnq5.wtGiK9b(new MY3jR());
    }

    public final Uax1Qkb aJzbOa5L() {
        O5Z56VT6 o5z56vt6 = this.sRtu3PUY;
        if (o5z56vt6 == null) {
            o5z56vt6 = new O5Z56VT6();
            this.sRtu3PUY = o5z56vt6;
        }
        if (o5z56vt6.eLbhX59K() == null) {
            o5z56vt6.ivfTYNl(androidx.compose.ui.node.Lx1jI.zPJpxWz(this));
        }
        return o5z56vt6;
    }

    @Override // androidx.compose.ui.draw.LNd998w
    public long eszJ2B0a() {
        return fxz8mb.O5Z56VT6.ivfTYNl(androidx.compose.ui.node.Lx1jI.oZ7qYn(this, Db8eU7XV.eszJ2B0a(128)).aXYSYCVY());
    }

    @Override // androidx.compose.ui.node.CuakH3s9
    public void g6RGH0() {
        tF6en9aP();
    }

    @Override // androidx.compose.ui.draw.LNd998w
    public fxz8mb.LNd998w getDensity() {
        return androidx.compose.ui.node.Lx1jI.rjljd6i(this);
    }

    @Override // androidx.compose.ui.draw.LNd998w
    public fxz8mb.AXWzg4r getLayoutDirection() {
        return androidx.compose.ui.node.Lx1jI.q1ORKN(this);
    }

    @Override // androidx.compose.ui.node.NUIvmoc
    public void jAM6dcNA(androidx.compose.ui.graphics.drawscope.RFQ3AA8 rfq3aa8) {
        ygu2r(rfq3aa8).eszJ2B0a().invoke(rfq3aa8);
    }

    @Override // androidx.compose.ui.JQAVH.RFQ3AA8
    public void lJEvO() {
        super.lJEvO();
        O5Z56VT6 o5z56vt6 = this.sRtu3PUY;
        if (o5z56vt6 != null) {
            o5z56vt6.zDWsfFRp();
        }
    }

    public final Function1 mbqfW() {
        return this.ytgMq;
    }

    public final void mpAwBV(Function1 function1) {
        this.ytgMq = function1;
        tF6en9aP();
    }

    @Override // androidx.compose.ui.node.NUIvmoc
    public void pIeOLUO0() {
        tF6en9aP();
    }

    @Override // androidx.compose.ui.draw.N1vNRFSd
    public void tF6en9aP() {
        O5Z56VT6 o5z56vt6 = this.sRtu3PUY;
        if (o5z56vt6 != null) {
            o5z56vt6.zDWsfFRp();
        }
        this.cOkM2 = false;
        this.xnFvJEz.eImdmIyv(null);
        androidx.compose.ui.node.O5Z56VT6.eszJ2B0a(this);
    }

    public final Bv3FS ygu2r(androidx.compose.ui.graphics.drawscope.RFQ3AA8 rfq3aa8) {
        if (!this.cOkM2) {
            W7Cnq5 w7Cnq5 = this.xnFvJEz;
            w7Cnq5.eImdmIyv(null);
            w7Cnq5.bsO5Vo(rfq3aa8);
            IJQvNt.eszJ2B0a(this, new AAnYcst(w7Cnq5));
            if (w7Cnq5.osx7Pl0E() == null) {
                hery3p.MY3jR.eLbhX59K("DrawResult not defined, did you forget to call onDraw?");
                throw new KotlinNothingValueException();
            }
            this.cOkM2 = true;
        }
        Bv3FS bv3FSOsx7Pl0E = this.xnFvJEz.osx7Pl0E();
        Intrinsics.checkNotNull(bv3FSOsx7Pl0E);
        return bv3FSOsx7Pl0E;
    }
}
