package androidx.compose.ui.graphics;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class ROakya extends androidx.compose.ui.JQAVH.RFQ3AA8 implements androidx.compose.ui.node.PGzD6265 {
    public Function1 xnFvJEz;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR extends Lambda implements Function1 {
        final /* synthetic */ androidx.compose.ui.layout.CuakH3s9 $placeable;
        final /* synthetic */ ROakya this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public MY3jR(androidx.compose.ui.layout.CuakH3s9 cuakH3s9, ROakya rOakya) {
            super(1);
            this.$placeable = cuakH3s9;
            this.this$0 = rOakya;
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            invoke((androidx.compose.ui.layout.CuakH3s9.MY3jR) obj);
            return Unit.INSTANCE;
        }

        public final void invoke(androidx.compose.ui.layout.CuakH3s9.MY3jR mY3jR) {
            androidx.compose.ui.layout.CuakH3s9.MY3jR.sMxPLer(mY3jR, this.$placeable, 0, 0, 0.0f, this.this$0.mbqfW(), 4, null);
        }
    }

    public ROakya(Function1 function1) {
        this.xnFvJEz = function1;
    }

    public final void aJzbOa5L() {
        androidx.compose.ui.node.DrXCNOo9 drXCNOo9RoOlr = androidx.compose.ui.node.Lx1jI.oZ7qYn(this, androidx.compose.ui.node.Db8eU7XV.eszJ2B0a(2)).roOlr();
        if (drXCNOo9RoOlr != null) {
            drXCNOo9RoOlr.dalcauvV(this.xnFvJEz, true);
        }
    }

    @Override // androidx.compose.ui.JQAVH.RFQ3AA8
    public boolean dQccS3() {
        return false;
    }

    public final Function1 mbqfW() {
        return this.xnFvJEz;
    }

    @Override // androidx.compose.ui.node.PGzD6265
    public androidx.compose.ui.layout.O0DWnU osx7Pl0E(androidx.compose.ui.layout.QLaNltKD qLaNltKD, androidx.compose.ui.layout.QChIE25g qChIE25g, long j10) {
        androidx.compose.ui.layout.CuakH3s9 cuakH3s9PIeOLUO0 = qChIE25g.pIeOLUO0(j10);
        return androidx.compose.ui.layout.QLaNltKD.fJF5ikJ(qLaNltKD, cuakH3s9PIeOLUO0.yeAakhkZ(), cuakH3s9PIeOLUO0.sxIF4R1(), null, new MY3jR(cuakH3s9PIeOLUO0, this), 4, null);
    }

    public String toString() {
        return "BlockGraphicsLayerModifier(block=" + this.xnFvJEz + ')';
    }

    public final void ygu2r(Function1 function1) {
        this.xnFvJEz = function1;
    }
}
