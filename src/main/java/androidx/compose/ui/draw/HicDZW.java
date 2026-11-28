package androidx.compose.ui.draw;

import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class HicDZW extends androidx.compose.ui.JQAVH.RFQ3AA8 implements androidx.compose.ui.node.NUIvmoc {
    public Function1 xnFvJEz;

    public HicDZW(Function1 function1) {
        this.xnFvJEz = function1;
    }

    @Override // androidx.compose.ui.node.NUIvmoc
    public void jAM6dcNA(androidx.compose.ui.graphics.drawscope.RFQ3AA8 rfq3aa8) {
        this.xnFvJEz.invoke(rfq3aa8);
        rfq3aa8.rD35B();
    }

    public final void mbqfW(Function1 function1) {
        this.xnFvJEz = function1;
    }
}
