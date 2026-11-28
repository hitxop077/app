package androidx.compose.foundation.lazy;

import androidx.compose.runtime.QwG7ExJ;
import androidx.compose.ui.layout.CuakH3s9;
import androidx.compose.ui.layout.O0DWnU;
import androidx.compose.ui.layout.QChIE25g;
import androidx.compose.ui.layout.QLaNltKD;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class ItX6BnZf extends androidx.compose.ui.JQAVH.RFQ3AA8 implements androidx.compose.ui.node.PGzD6265 {
    public QwG7ExJ cOkM2;
    public QwG7ExJ sRtu3PUY;
    public float xnFvJEz;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR extends Lambda implements Function1 {
        final /* synthetic */ CuakH3s9 $placeable;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public MY3jR(CuakH3s9 cuakH3s9) {
            super(1);
            this.$placeable = cuakH3s9;
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            invoke((CuakH3s9.MY3jR) obj);
            return Unit.INSTANCE;
        }

        public final void invoke(CuakH3s9.MY3jR mY3jR) {
            CuakH3s9.MY3jR.rjljd6i(mY3jR, this.$placeable, 0, 0, 0.0f, 4, null);
        }
    }

    public ItX6BnZf(float f10, QwG7ExJ qwG7ExJ, QwG7ExJ qwG7ExJ2) {
        this.xnFvJEz = f10;
        this.cOkM2 = qwG7ExJ;
        this.sRtu3PUY = qwG7ExJ2;
    }

    public final void aJzbOa5L(QwG7ExJ qwG7ExJ) {
        this.sRtu3PUY = qwG7ExJ;
    }

    public final void mbqfW(float f10) {
        this.xnFvJEz = f10;
    }

    @Override // androidx.compose.ui.node.PGzD6265
    public O0DWnU osx7Pl0E(QLaNltKD qLaNltKD, QChIE25g qChIE25g, long j10) {
        QwG7ExJ qwG7ExJ = this.cOkM2;
        int iRound = (qwG7ExJ == null || ((Number) qwG7ExJ.getValue()).intValue() == Integer.MAX_VALUE) ? Integer.MAX_VALUE : Math.round(((Number) qwG7ExJ.getValue()).floatValue() * this.xnFvJEz);
        QwG7ExJ qwG7ExJ2 = this.sRtu3PUY;
        int iRound2 = (qwG7ExJ2 == null || ((Number) qwG7ExJ2.getValue()).intValue() == Integer.MAX_VALUE) ? Integer.MAX_VALUE : Math.round(((Number) qwG7ExJ2.getValue()).floatValue() * this.xnFvJEz);
        int iUYRSwDm = iRound != Integer.MAX_VALUE ? iRound : fxz8mb.AAnYcst.uYRSwDm(j10);
        int iUTIfLNK0 = iRound2 != Integer.MAX_VALUE ? iRound2 : fxz8mb.AAnYcst.uTIfLNK0(j10);
        if (iRound == Integer.MAX_VALUE) {
            iRound = fxz8mb.AAnYcst.q1ORKN(j10);
        }
        if (iRound2 == Integer.MAX_VALUE) {
            iRound2 = fxz8mb.AAnYcst.qLLw0g(j10);
        }
        CuakH3s9 cuakH3s9PIeOLUO0 = qChIE25g.pIeOLUO0(fxz8mb.RFQ3AA8.eszJ2B0a(iUYRSwDm, iRound, iUTIfLNK0, iRound2));
        return QLaNltKD.fJF5ikJ(qLaNltKD, cuakH3s9PIeOLUO0.yeAakhkZ(), cuakH3s9PIeOLUO0.sxIF4R1(), null, new MY3jR(cuakH3s9PIeOLUO0), 4, null);
    }

    public final void ygu2r(QwG7ExJ qwG7ExJ) {
        this.cOkM2 = qwG7ExJ;
    }
}
