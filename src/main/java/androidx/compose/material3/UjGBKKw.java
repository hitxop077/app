package androidx.compose.material3;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;
import kotlin.math.MathKt;
import kotlin.ranges.RangesKt;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class UjGBKKw extends androidx.compose.ui.JQAVH.RFQ3AA8 implements androidx.compose.ui.node.GU39Hcg, androidx.compose.ui.node.PGzD6265 {

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR extends Lambda implements Function1 {
        final /* synthetic */ int $height;
        final /* synthetic */ androidx.compose.ui.layout.CuakH3s9 $placeable;
        final /* synthetic */ int $width;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public MY3jR(int i10, androidx.compose.ui.layout.CuakH3s9 cuakH3s9, int i11) {
            super(1);
            this.$width = i10;
            this.$placeable = cuakH3s9;
            this.$height = i11;
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            invoke((androidx.compose.ui.layout.CuakH3s9.MY3jR) obj);
            return Unit.INSTANCE;
        }

        public final void invoke(androidx.compose.ui.layout.CuakH3s9.MY3jR mY3jR) {
            androidx.compose.ui.layout.CuakH3s9.MY3jR.rjljd6i(mY3jR, this.$placeable, MathKt.roundToInt((this.$width - this.$placeable.yeAakhkZ()) / 2.0f), MathKt.roundToInt((this.$height - this.$placeable.sxIF4R1()) / 2.0f), 0.0f, 4, null);
        }
    }

    @Override // androidx.compose.ui.node.PGzD6265
    public androidx.compose.ui.layout.O0DWnU osx7Pl0E(androidx.compose.ui.layout.QLaNltKD qLaNltKD, androidx.compose.ui.layout.QChIE25g qChIE25g, long j10) {
        float f10 = 0;
        float fQLLw0g = fxz8mb.GU39Hcg.qLLw0g(RangesKt.coerceAtLeast(((fxz8mb.GU39Hcg) androidx.compose.ui.node.HicDZW.eszJ2B0a(this, AfGFIA.eszJ2B0a())).rJCQt16(), fxz8mb.GU39Hcg.qLLw0g(f10)));
        androidx.compose.ui.layout.CuakH3s9 cuakH3s9PIeOLUO0 = qChIE25g.pIeOLUO0(j10);
        boolean z10 = aaT6EaG() && !Float.isNaN(fQLLw0g) && fxz8mb.GU39Hcg.zPJpxWz(fQLLw0g, fxz8mb.GU39Hcg.qLLw0g(f10)) > 0;
        int iE0iijGfH = Float.isNaN(fQLLw0g) ? 0 : qLaNltKD.e0iijGfH(fQLLw0g);
        int iMax = z10 ? Math.max(cuakH3s9PIeOLUO0.yeAakhkZ(), iE0iijGfH) : cuakH3s9PIeOLUO0.yeAakhkZ();
        int iMax2 = z10 ? Math.max(cuakH3s9PIeOLUO0.sxIF4R1(), iE0iijGfH) : cuakH3s9PIeOLUO0.sxIF4R1();
        return androidx.compose.ui.layout.QLaNltKD.fJF5ikJ(qLaNltKD, iMax, iMax2, null, new MY3jR(iMax, cuakH3s9PIeOLUO0, iMax2), 4, null);
    }
}
