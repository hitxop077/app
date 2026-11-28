package androidx.compose.foundation.layout;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class TPlO3 extends androidx.compose.ui.JQAVH.RFQ3AA8 implements androidx.compose.ui.node.PGzD6265 {
    public float cOkM2;
    public boolean lw3QOa;
    public float sRtu3PUY;
    public float xnFvJEz;
    public float ytgMq;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR extends Lambda implements Function1 {
        final /* synthetic */ androidx.compose.ui.layout.CuakH3s9 $placeable;
        final /* synthetic */ androidx.compose.ui.layout.QLaNltKD $this_measure;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public MY3jR(androidx.compose.ui.layout.CuakH3s9 cuakH3s9, androidx.compose.ui.layout.QLaNltKD qLaNltKD) {
            super(1);
            this.$placeable = cuakH3s9;
            this.$this_measure = qLaNltKD;
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            invoke((androidx.compose.ui.layout.CuakH3s9.MY3jR) obj);
            return Unit.INSTANCE;
        }

        public final void invoke(androidx.compose.ui.layout.CuakH3s9.MY3jR mY3jR) {
            if (TPlO3.this.mbqfW()) {
                androidx.compose.ui.layout.CuakH3s9.MY3jR.uTIfLNK0(mY3jR, this.$placeable, this.$this_measure.e0iijGfH(TPlO3.this.aJzbOa5L()), this.$this_measure.e0iijGfH(TPlO3.this.ygu2r()), 0.0f, 4, null);
            } else {
                androidx.compose.ui.layout.CuakH3s9.MY3jR.rjljd6i(mY3jR, this.$placeable, this.$this_measure.e0iijGfH(TPlO3.this.aJzbOa5L()), this.$this_measure.e0iijGfH(TPlO3.this.ygu2r()), 0.0f, 4, null);
            }
        }
    }

    public /* synthetic */ TPlO3(float f10, float f11, float f12, float f13, boolean z10, DefaultConstructorMarker defaultConstructorMarker) {
        this(f10, f11, f12, f13, z10);
    }

    public final float aJzbOa5L() {
        return this.xnFvJEz;
    }

    public final void j7Fl83(float f10) {
        this.cOkM2 = f10;
    }

    public final boolean mbqfW() {
        return this.lw3QOa;
    }

    public final void mpAwBV(float f10) {
        this.ytgMq = f10;
    }

    public final void mtvoSHYx(boolean z10) {
        this.lw3QOa = z10;
    }

    @Override // androidx.compose.ui.node.PGzD6265
    public androidx.compose.ui.layout.O0DWnU osx7Pl0E(androidx.compose.ui.layout.QLaNltKD qLaNltKD, androidx.compose.ui.layout.QChIE25g qChIE25g, long j10) {
        int iE0iijGfH = qLaNltKD.e0iijGfH(this.xnFvJEz) + qLaNltKD.e0iijGfH(this.sRtu3PUY);
        int iE0iijGfH2 = qLaNltKD.e0iijGfH(this.cOkM2) + qLaNltKD.e0iijGfH(this.ytgMq);
        androidx.compose.ui.layout.CuakH3s9 cuakH3s9PIeOLUO0 = qChIE25g.pIeOLUO0(fxz8mb.RFQ3AA8.yxejkub(j10, -iE0iijGfH, -iE0iijGfH2));
        return androidx.compose.ui.layout.QLaNltKD.fJF5ikJ(qLaNltKD, fxz8mb.RFQ3AA8.rjljd6i(j10, cuakH3s9PIeOLUO0.yeAakhkZ() + iE0iijGfH), fxz8mb.RFQ3AA8.oZ7qYn(j10, cuakH3s9PIeOLUO0.sxIF4R1() + iE0iijGfH2), null, new MY3jR(cuakH3s9PIeOLUO0, qLaNltKD), 4, null);
    }

    public final void xtQACAHT(float f10) {
        this.xnFvJEz = f10;
    }

    public final float ygu2r() {
        return this.cOkM2;
    }

    public final void ytuWpJ(float f10) {
        this.sRtu3PUY = f10;
    }

    public TPlO3(float f10, float f11, float f12, float f13, boolean z10) {
        this.xnFvJEz = f10;
        this.cOkM2 = f11;
        this.sRtu3PUY = f12;
        this.ytgMq = f13;
        this.lw3QOa = z10;
    }
}
