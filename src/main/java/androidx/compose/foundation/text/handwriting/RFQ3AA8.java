package androidx.compose.foundation.text.handwriting;

import androidx.compose.ui.layout.CuakH3s9;
import androidx.compose.ui.layout.O0DWnU;
import androidx.compose.ui.layout.QChIE25g;
import androidx.compose.ui.layout.QLaNltKD;
import androidx.compose.ui.node.PGzD6265;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class RFQ3AA8 extends AAnYcst implements PGzD6265 {

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR extends Lambda implements Function1 {
        final /* synthetic */ int $paddingHorizontalPx;
        final /* synthetic */ int $paddingVerticalPx;
        final /* synthetic */ CuakH3s9 $placeable;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public MY3jR(CuakH3s9 cuakH3s9, int i10, int i11) {
            super(1);
            this.$placeable = cuakH3s9;
            this.$paddingHorizontalPx = i10;
            this.$paddingVerticalPx = i11;
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            invoke((CuakH3s9.MY3jR) obj);
            return Unit.INSTANCE;
        }

        public final void invoke(CuakH3s9.MY3jR mY3jR) {
            CuakH3s9.MY3jR.rjljd6i(mY3jR, this.$placeable, -this.$paddingHorizontalPx, -this.$paddingVerticalPx, 0.0f, 4, null);
        }
    }

    public RFQ3AA8(Function0 function0) {
        super(function0);
    }

    @Override // androidx.compose.ui.node.PGzD6265
    public O0DWnU osx7Pl0E(QLaNltKD qLaNltKD, QChIE25g qChIE25g, long j10) {
        int iE0iijGfH = qLaNltKD.e0iijGfH(androidx.compose.foundation.text.handwriting.MY3jR.aXYSYCVY());
        int iE0iijGfH2 = qLaNltKD.e0iijGfH(androidx.compose.foundation.text.handwriting.MY3jR.eszJ2B0a());
        int i10 = iE0iijGfH2 * 2;
        int i11 = iE0iijGfH * 2;
        CuakH3s9 cuakH3s9PIeOLUO0 = qChIE25g.pIeOLUO0(fxz8mb.RFQ3AA8.yxejkub(j10, i10, i11));
        return QLaNltKD.fJF5ikJ(qLaNltKD, cuakH3s9PIeOLUO0.yeAakhkZ() - i10, cuakH3s9PIeOLUO0.sxIF4R1() - i11, null, new MY3jR(cuakH3s9PIeOLUO0, iE0iijGfH2, iE0iijGfH), 4, null);
    }

    @Override // androidx.compose.ui.node.Wg91SLQ
    public boolean vZ7b2() {
        return true;
    }
}
