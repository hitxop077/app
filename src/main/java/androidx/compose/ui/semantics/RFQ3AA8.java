package androidx.compose.ui.semantics;

import androidx.compose.ui.node.OhhnIqrf;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class RFQ3AA8 extends androidx.compose.ui.JQAVH.RFQ3AA8 implements OhhnIqrf {
    public boolean cOkM2;
    public Function1 sRtu3PUY;
    public boolean xnFvJEz;

    public RFQ3AA8(boolean z10, boolean z11, Function1 function1) {
        this.xnFvJEz = z10;
        this.cOkM2 = z11;
        this.sRtu3PUY = function1;
    }

    public final void aJzbOa5L(Function1 function1) {
        this.sRtu3PUY = function1;
    }

    @Override // androidx.compose.ui.node.OhhnIqrf
    public boolean bJd1xA() {
        return this.xnFvJEz;
    }

    @Override // androidx.compose.ui.node.OhhnIqrf
    public boolean ixFdeR() {
        return this.cOkM2;
    }

    public final void mbqfW(boolean z10) {
        this.xnFvJEz = z10;
    }

    @Override // androidx.compose.ui.node.OhhnIqrf
    public void pYrsb(XR9Xco xR9Xco) {
        this.sRtu3PUY.invoke(xR9Xco);
    }
}
