package androidx.compose.foundation.layout;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class ZnYtB8l extends androidx.compose.ui.JQAVH.RFQ3AA8 implements androidx.compose.ui.node.PGzD6265 {
    public float cOkM2;
    public boolean sRtu3PUY;
    public float xnFvJEz;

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
            if (ZnYtB8l.this.mbqfW()) {
                androidx.compose.ui.layout.CuakH3s9.MY3jR.uTIfLNK0(mY3jR, this.$placeable, this.$this_measure.e0iijGfH(ZnYtB8l.this.aJzbOa5L()), this.$this_measure.e0iijGfH(ZnYtB8l.this.ygu2r()), 0.0f, 4, null);
            } else {
                androidx.compose.ui.layout.CuakH3s9.MY3jR.rjljd6i(mY3jR, this.$placeable, this.$this_measure.e0iijGfH(ZnYtB8l.this.aJzbOa5L()), this.$this_measure.e0iijGfH(ZnYtB8l.this.ygu2r()), 0.0f, 4, null);
            }
        }
    }

    public /* synthetic */ ZnYtB8l(float f10, float f11, boolean z10, DefaultConstructorMarker defaultConstructorMarker) {
        this(f10, f11, z10);
    }

    public final float aJzbOa5L() {
        return this.xnFvJEz;
    }

    public final boolean mbqfW() {
        return this.sRtu3PUY;
    }

    public final void mpAwBV(boolean z10) {
        this.sRtu3PUY = z10;
    }

    public final void mtvoSHYx(float f10) {
        this.cOkM2 = f10;
    }

    @Override // androidx.compose.ui.node.PGzD6265
    public androidx.compose.ui.layout.O0DWnU osx7Pl0E(androidx.compose.ui.layout.QLaNltKD qLaNltKD, androidx.compose.ui.layout.QChIE25g qChIE25g, long j10) {
        androidx.compose.ui.layout.CuakH3s9 cuakH3s9PIeOLUO0 = qChIE25g.pIeOLUO0(j10);
        return androidx.compose.ui.layout.QLaNltKD.fJF5ikJ(qLaNltKD, cuakH3s9PIeOLUO0.yeAakhkZ(), cuakH3s9PIeOLUO0.sxIF4R1(), null, new MY3jR(cuakH3s9PIeOLUO0, qLaNltKD), 4, null);
    }

    public final float ygu2r() {
        return this.cOkM2;
    }

    public final void ytuWpJ(float f10) {
        this.xnFvJEz = f10;
    }

    public ZnYtB8l(float f10, float f11, boolean z10) {
        this.xnFvJEz = f10;
        this.cOkM2 = f11;
        this.sRtu3PUY = z10;
    }
}
