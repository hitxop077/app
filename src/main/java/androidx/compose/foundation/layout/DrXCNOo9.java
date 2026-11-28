package androidx.compose.foundation.layout;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class DrXCNOo9 extends androidx.compose.ui.JQAVH.RFQ3AA8 implements androidx.compose.ui.node.PGzD6265 {
    public boolean cOkM2;
    public Function1 xnFvJEz;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR extends Lambda implements Function1 {
        final /* synthetic */ androidx.compose.ui.layout.CuakH3s9 $placeable;
        final /* synthetic */ androidx.compose.ui.layout.QLaNltKD $this_measure;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public MY3jR(androidx.compose.ui.layout.QLaNltKD qLaNltKD, androidx.compose.ui.layout.CuakH3s9 cuakH3s9) {
            super(1);
            this.$this_measure = qLaNltKD;
            this.$placeable = cuakH3s9;
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            invoke((androidx.compose.ui.layout.CuakH3s9.MY3jR) obj);
            return Unit.INSTANCE;
        }

        public final void invoke(androidx.compose.ui.layout.CuakH3s9.MY3jR mY3jR) {
            long jRJCQt16 = ((fxz8mb.SFMiYa) DrXCNOo9.this.mbqfW().invoke(this.$this_measure)).rJCQt16();
            if (DrXCNOo9.this.aJzbOa5L()) {
                androidx.compose.ui.layout.CuakH3s9.MY3jR.rJCQt16(mY3jR, this.$placeable, fxz8mb.SFMiYa.zPJpxWz(jRJCQt16), fxz8mb.SFMiYa.qLLw0g(jRJCQt16), 0.0f, null, 12, null);
            } else {
                androidx.compose.ui.layout.CuakH3s9.MY3jR.sMxPLer(mY3jR, this.$placeable, fxz8mb.SFMiYa.zPJpxWz(jRJCQt16), fxz8mb.SFMiYa.qLLw0g(jRJCQt16), 0.0f, null, 12, null);
            }
        }
    }

    public DrXCNOo9(Function1 function1, boolean z10) {
        this.xnFvJEz = function1;
        this.cOkM2 = z10;
    }

    public final boolean aJzbOa5L() {
        return this.cOkM2;
    }

    public final Function1 mbqfW() {
        return this.xnFvJEz;
    }

    public final void mpAwBV(boolean z10) {
        this.cOkM2 = z10;
    }

    @Override // androidx.compose.ui.node.PGzD6265
    public androidx.compose.ui.layout.O0DWnU osx7Pl0E(androidx.compose.ui.layout.QLaNltKD qLaNltKD, androidx.compose.ui.layout.QChIE25g qChIE25g, long j10) {
        androidx.compose.ui.layout.CuakH3s9 cuakH3s9PIeOLUO0 = qChIE25g.pIeOLUO0(j10);
        return androidx.compose.ui.layout.QLaNltKD.fJF5ikJ(qLaNltKD, cuakH3s9PIeOLUO0.yeAakhkZ(), cuakH3s9PIeOLUO0.sxIF4R1(), null, new MY3jR(qLaNltKD, cuakH3s9PIeOLUO0), 4, null);
    }

    public final void ygu2r(Function1 function1) {
        this.xnFvJEz = function1;
    }
}
