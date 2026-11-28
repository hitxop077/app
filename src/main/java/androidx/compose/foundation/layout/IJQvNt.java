package androidx.compose.foundation.layout;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class IJQvNt extends androidx.compose.ui.JQAVH.RFQ3AA8 implements androidx.compose.ui.node.PGzD6265 {
    public Q5YIo xnFvJEz;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR extends Lambda implements Function1 {
        final /* synthetic */ androidx.compose.ui.layout.CuakH3s9 $placeable;
        final /* synthetic */ androidx.compose.ui.layout.QLaNltKD $this_measure;
        final /* synthetic */ IJQvNt this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public MY3jR(androidx.compose.ui.layout.CuakH3s9 cuakH3s9, androidx.compose.ui.layout.QLaNltKD qLaNltKD, IJQvNt iJQvNt) {
            super(1);
            this.$placeable = cuakH3s9;
            this.$this_measure = qLaNltKD;
            this.this$0 = iJQvNt;
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            invoke((androidx.compose.ui.layout.CuakH3s9.MY3jR) obj);
            return Unit.INSTANCE;
        }

        public final void invoke(androidx.compose.ui.layout.CuakH3s9.MY3jR mY3jR) {
            androidx.compose.ui.layout.CuakH3s9.MY3jR.rjljd6i(mY3jR, this.$placeable, this.$this_measure.e0iijGfH(this.this$0.mbqfW().eszJ2B0a(this.$this_measure.getLayoutDirection())), this.$this_measure.e0iijGfH(this.this$0.mbqfW().zDWsfFRp()), 0.0f, 4, null);
        }
    }

    public IJQvNt(Q5YIo q5YIo) {
        this.xnFvJEz = q5YIo;
    }

    public final void aJzbOa5L(Q5YIo q5YIo) {
        this.xnFvJEz = q5YIo;
    }

    public final Q5YIo mbqfW() {
        return this.xnFvJEz;
    }

    @Override // androidx.compose.ui.node.PGzD6265
    public androidx.compose.ui.layout.O0DWnU osx7Pl0E(androidx.compose.ui.layout.QLaNltKD qLaNltKD, androidx.compose.ui.layout.QChIE25g qChIE25g, long j10) {
        float f10 = 0;
        if (fxz8mb.GU39Hcg.zPJpxWz(this.xnFvJEz.eszJ2B0a(qLaNltKD.getLayoutDirection()), fxz8mb.GU39Hcg.qLLw0g(f10)) < 0 || fxz8mb.GU39Hcg.zPJpxWz(this.xnFvJEz.zDWsfFRp(), fxz8mb.GU39Hcg.qLLw0g(f10)) < 0 || fxz8mb.GU39Hcg.zPJpxWz(this.xnFvJEz.eLbhX59K(qLaNltKD.getLayoutDirection()), fxz8mb.GU39Hcg.qLLw0g(f10)) < 0 || fxz8mb.GU39Hcg.zPJpxWz(this.xnFvJEz.aXYSYCVY(), fxz8mb.GU39Hcg.qLLw0g(f10)) < 0) {
            throw new IllegalArgumentException("Padding must be non-negative");
        }
        int iE0iijGfH = qLaNltKD.e0iijGfH(this.xnFvJEz.eszJ2B0a(qLaNltKD.getLayoutDirection())) + qLaNltKD.e0iijGfH(this.xnFvJEz.eLbhX59K(qLaNltKD.getLayoutDirection()));
        int iE0iijGfH2 = qLaNltKD.e0iijGfH(this.xnFvJEz.zDWsfFRp()) + qLaNltKD.e0iijGfH(this.xnFvJEz.aXYSYCVY());
        androidx.compose.ui.layout.CuakH3s9 cuakH3s9PIeOLUO0 = qChIE25g.pIeOLUO0(fxz8mb.RFQ3AA8.yxejkub(j10, -iE0iijGfH, -iE0iijGfH2));
        return androidx.compose.ui.layout.QLaNltKD.fJF5ikJ(qLaNltKD, fxz8mb.RFQ3AA8.rjljd6i(j10, cuakH3s9PIeOLUO0.yeAakhkZ() + iE0iijGfH), fxz8mb.RFQ3AA8.oZ7qYn(j10, cuakH3s9PIeOLUO0.sxIF4R1() + iE0iijGfH2), null, new MY3jR(cuakH3s9PIeOLUO0, qLaNltKD, this), 4, null);
    }
}
