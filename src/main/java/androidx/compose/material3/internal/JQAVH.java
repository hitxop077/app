package androidx.compose.material3.internal;

import androidx.compose.ui.layout.CuakH3s9;
import androidx.compose.ui.layout.O0DWnU;
import androidx.compose.ui.layout.QChIE25g;
import androidx.compose.ui.layout.QLaNltKD;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Lambda;
import kotlin.math.MathKt;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class JQAVH extends androidx.compose.ui.JQAVH.RFQ3AA8 implements androidx.compose.ui.node.PGzD6265 {
    public Function2 cOkM2;
    public androidx.compose.foundation.gestures.AliKj1I sRtu3PUY;
    public LNd998w xnFvJEz;
    public boolean ytgMq;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR extends Lambda implements Function1 {
        final /* synthetic */ CuakH3s9 $placeable;
        final /* synthetic */ QLaNltKD $this_measure;
        final /* synthetic */ JQAVH this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public MY3jR(QLaNltKD qLaNltKD, JQAVH jqavh, CuakH3s9 cuakH3s9) {
            super(1);
            this.$this_measure = qLaNltKD;
            this.this$0 = jqavh;
            this.$placeable = cuakH3s9;
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            invoke((CuakH3s9.MY3jR) obj);
            return Unit.INSTANCE;
        }

        public final void invoke(CuakH3s9.MY3jR mY3jR) {
            float fIvfTYNl = this.$this_measure.nCkWf() ? this.this$0.aJzbOa5L().yxejkub().ivfTYNl(this.this$0.aJzbOa5L().c1pvtY()) : this.this$0.aJzbOa5L().eTQUrp();
            float f10 = this.this$0.mbqfW() == androidx.compose.foundation.gestures.AliKj1I.Horizontal ? fIvfTYNl : 0.0f;
            if (this.this$0.mbqfW() != androidx.compose.foundation.gestures.AliKj1I.Vertical) {
                fIvfTYNl = 0.0f;
            }
            CuakH3s9.MY3jR.rjljd6i(mY3jR, this.$placeable, MathKt.roundToInt(f10), MathKt.roundToInt(fIvfTYNl), 0.0f, 4, null);
        }
    }

    public JQAVH(LNd998w lNd998w, Function2 function2, androidx.compose.foundation.gestures.AliKj1I aliKj1I) {
        this.xnFvJEz = lNd998w;
        this.cOkM2 = function2;
        this.sRtu3PUY = aliKj1I;
    }

    public final LNd998w aJzbOa5L() {
        return this.xnFvJEz;
    }

    @Override // androidx.compose.ui.JQAVH.RFQ3AA8
    public void lJEvO() {
        this.ytgMq = false;
    }

    public final androidx.compose.foundation.gestures.AliKj1I mbqfW() {
        return this.sRtu3PUY;
    }

    public final void mpAwBV(androidx.compose.foundation.gestures.AliKj1I aliKj1I) {
        this.sRtu3PUY = aliKj1I;
    }

    @Override // androidx.compose.ui.node.PGzD6265
    public O0DWnU osx7Pl0E(QLaNltKD qLaNltKD, QChIE25g qChIE25g, long j10) {
        CuakH3s9 cuakH3s9PIeOLUO0 = qChIE25g.pIeOLUO0(j10);
        if (!qLaNltKD.nCkWf() || !this.ytgMq) {
            Pair pair = (Pair) this.cOkM2.invoke(fxz8mb.NUIvmoc.aXYSYCVY(fxz8mb.O5Z56VT6.eszJ2B0a(cuakH3s9PIeOLUO0.yeAakhkZ(), cuakH3s9PIeOLUO0.sxIF4R1())), fxz8mb.AAnYcst.eszJ2B0a(j10));
            this.xnFvJEz.ceTXybVl((GU39Hcg) pair.getFirst(), pair.getSecond());
        }
        this.ytgMq = qLaNltKD.nCkWf() || this.ytgMq;
        return QLaNltKD.fJF5ikJ(qLaNltKD, cuakH3s9PIeOLUO0.yeAakhkZ(), cuakH3s9PIeOLUO0.sxIF4R1(), null, new MY3jR(qLaNltKD, this, cuakH3s9PIeOLUO0), 4, null);
    }

    public final void ygu2r(Function2 function2) {
        this.cOkM2 = function2;
    }

    public final void ytuWpJ(LNd998w lNd998w) {
        this.xnFvJEz = lNd998w;
    }
}
