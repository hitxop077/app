package androidx.compose.ui;

import androidx.compose.ui.layout.CuakH3s9;
import androidx.compose.ui.layout.O0DWnU;
import androidx.compose.ui.layout.QChIE25g;
import androidx.compose.ui.layout.QLaNltKD;
import androidx.compose.ui.node.PGzD6265;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class O5Z56VT6 extends JQAVH.RFQ3AA8 implements PGzD6265 {
    public float xnFvJEz;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR extends Lambda implements Function1 {
        final /* synthetic */ CuakH3s9 $placeable;
        final /* synthetic */ O5Z56VT6 this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public MY3jR(CuakH3s9 cuakH3s9, O5Z56VT6 o5z56vt6) {
            super(1);
            this.$placeable = cuakH3s9;
            this.this$0 = o5z56vt6;
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            invoke((CuakH3s9.MY3jR) obj);
            return Unit.INSTANCE;
        }

        public final void invoke(CuakH3s9.MY3jR mY3jR) {
            mY3jR.oZ7qYn(this.$placeable, 0, 0, this.this$0.mbqfW());
        }
    }

    public O5Z56VT6(float f10) {
        this.xnFvJEz = f10;
    }

    public final void aJzbOa5L(float f10) {
        this.xnFvJEz = f10;
    }

    public final float mbqfW() {
        return this.xnFvJEz;
    }

    @Override // androidx.compose.ui.node.PGzD6265
    public O0DWnU osx7Pl0E(QLaNltKD qLaNltKD, QChIE25g qChIE25g, long j10) {
        CuakH3s9 cuakH3s9PIeOLUO0 = qChIE25g.pIeOLUO0(j10);
        return QLaNltKD.fJF5ikJ(qLaNltKD, cuakH3s9PIeOLUO0.yeAakhkZ(), cuakH3s9PIeOLUO0.sxIF4R1(), null, new MY3jR(cuakH3s9PIeOLUO0, this), 4, null);
    }

    public String toString() {
        return "ZIndexModifier(zIndex=" + this.xnFvJEz + ')';
    }
}
