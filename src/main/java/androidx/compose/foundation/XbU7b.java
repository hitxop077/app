package androidx.compose.foundation;

import androidx.compose.ui.graphics.ANa7XE;
import androidx.compose.ui.graphics.H2DWl;
import androidx.compose.ui.graphics.LuF0Mbnr;
import androidx.compose.ui.graphics.Mxizm49z;
import androidx.compose.ui.graphics.OKFkKs;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Ref;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class XbU7b extends androidx.compose.ui.JQAVH.RFQ3AA8 implements androidx.compose.ui.node.NUIvmoc, androidx.compose.ui.node.CuakH3s9 {
    public androidx.compose.ui.graphics.BcXKTU cOkM2;
    public OKFkKs kEFka3;
    public long lw3QOa;
    public H2DWl nhkrxQ;
    public fxz8mb.AXWzg4r qLTwSRg;
    public float sRtu3PUY;
    public long xnFvJEz;
    public H2DWl ytgMq;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR extends Lambda implements Function0 {
        final /* synthetic */ Ref.ObjectRef<OKFkKs> $outline;
        final /* synthetic */ androidx.compose.ui.graphics.drawscope.RFQ3AA8 $this_getOutline;
        final /* synthetic */ XbU7b this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public MY3jR(Ref.ObjectRef<OKFkKs> objectRef, XbU7b xbU7b, androidx.compose.ui.graphics.drawscope.RFQ3AA8 rfq3aa8) {
            super(0);
            this.$outline = objectRef;
            this.this$0 = xbU7b;
            this.$this_getOutline = rfq3aa8;
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Object invoke() {
            m62invoke();
            return Unit.INSTANCE;
        }

        /* JADX WARN: Type inference failed for: r1v2, types: [T, androidx.compose.ui.graphics.OKFkKs] */
        /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
        public final void m62invoke() {
            this.$outline.element = this.this$0.mpAwBV().eszJ2B0a(this.$this_getOutline.eszJ2B0a(), this.$this_getOutline.getLayoutDirection(), this.$this_getOutline);
        }
    }

    public /* synthetic */ XbU7b(long j10, androidx.compose.ui.graphics.BcXKTU bcXKTU, float f10, H2DWl h2DWl, DefaultConstructorMarker defaultConstructorMarker) {
        this(j10, bcXKTU, f10, h2DWl);
    }

    public final void aJzbOa5L(androidx.compose.ui.graphics.drawscope.RFQ3AA8 rfq3aa8) {
        if (!ANa7XE.yxejkub(this.xnFvJEz, ANa7XE.aXYSYCVY.osx7Pl0E())) {
            androidx.compose.ui.graphics.drawscope.XbU7b.rE2D9ww(rfq3aa8, this.xnFvJEz, 0L, 0L, 0.0f, null, null, 0, 126, null);
        }
        androidx.compose.ui.graphics.BcXKTU bcXKTU = this.cOkM2;
        if (bcXKTU != null) {
            androidx.compose.ui.graphics.drawscope.XbU7b.iQPti(rfq3aa8, bcXKTU, 0L, 0L, this.sRtu3PUY, null, null, 0, 118, null);
        }
    }

    public final void eLbhX59K(float f10) {
        this.sRtu3PUY = f10;
    }

    @Override // androidx.compose.ui.node.CuakH3s9
    public void g6RGH0() {
        this.lw3QOa = fu36n3.VVpVRy.aXYSYCVY.eszJ2B0a();
        this.qLTwSRg = null;
        this.kEFka3 = null;
        this.nhkrxQ = null;
        androidx.compose.ui.node.O5Z56VT6.eszJ2B0a(this);
    }

    @Override // androidx.compose.ui.node.NUIvmoc
    public void jAM6dcNA(androidx.compose.ui.graphics.drawscope.RFQ3AA8 rfq3aa8) {
        if (this.ytgMq == LuF0Mbnr.eszJ2B0a()) {
            aJzbOa5L(rfq3aa8);
        } else {
            mbqfW(rfq3aa8);
        }
        rfq3aa8.rD35B();
    }

    public final void mbqfW(androidx.compose.ui.graphics.drawscope.RFQ3AA8 rfq3aa8) {
        androidx.compose.ui.graphics.drawscope.RFQ3AA8 rfq3aa9;
        OKFkKs oKFkKsYgu2r = ygu2r(rfq3aa8);
        if (ANa7XE.yxejkub(this.xnFvJEz, ANa7XE.aXYSYCVY.osx7Pl0E())) {
            rfq3aa9 = rfq3aa8;
        } else {
            rfq3aa9 = rfq3aa8;
            Mxizm49z.zDWsfFRp(rfq3aa9, oKFkKsYgu2r, this.xnFvJEz, 0.0f, null, null, 0, 60, null);
        }
        androidx.compose.ui.graphics.BcXKTU bcXKTU = this.cOkM2;
        if (bcXKTU != null) {
            Mxizm49z.aXYSYCVY(rfq3aa9, oKFkKsYgu2r, bcXKTU, this.sRtu3PUY, null, null, 0, 56, null);
        }
    }

    public final H2DWl mpAwBV() {
        return this.ytgMq;
    }

    public final void mtvoSHYx(long j10) {
        this.xnFvJEz = j10;
    }

    public final void nZaGFW(H2DWl h2DWl) {
        this.ytgMq = h2DWl;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v9, types: [T, androidx.compose.ui.graphics.OKFkKs, java.lang.Object] */
    public final OKFkKs ygu2r(androidx.compose.ui.graphics.drawscope.RFQ3AA8 rfq3aa8) {
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        if (fu36n3.VVpVRy.osx7Pl0E(rfq3aa8.eszJ2B0a(), this.lw3QOa) && rfq3aa8.getLayoutDirection() == this.qLTwSRg && Intrinsics.areEqual(this.nhkrxQ, this.ytgMq)) {
            ?? r10 = this.kEFka3;
            Intrinsics.checkNotNull(r10);
            objectRef.element = r10;
        } else {
            androidx.compose.ui.node.IJQvNt.eszJ2B0a(this, new MY3jR(objectRef, this, rfq3aa8));
        }
        this.kEFka3 = (OKFkKs) objectRef.element;
        this.lw3QOa = rfq3aa8.eszJ2B0a();
        this.qLTwSRg = rfq3aa8.getLayoutDirection();
        this.nhkrxQ = this.ytgMq;
        T t10 = objectRef.element;
        Intrinsics.checkNotNull(t10);
        return (OKFkKs) t10;
    }

    public final void ytuWpJ(androidx.compose.ui.graphics.BcXKTU bcXKTU) {
        this.cOkM2 = bcXKTU;
    }

    public XbU7b(long j10, androidx.compose.ui.graphics.BcXKTU bcXKTU, float f10, H2DWl h2DWl) {
        this.xnFvJEz = j10;
        this.cOkM2 = bcXKTU;
        this.sRtu3PUY = f10;
        this.ytgMq = h2DWl;
        this.lw3QOa = fu36n3.VVpVRy.aXYSYCVY.eszJ2B0a();
    }
}
