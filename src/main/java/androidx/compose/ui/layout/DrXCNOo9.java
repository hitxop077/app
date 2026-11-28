package androidx.compose.ui.layout;

import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class DrXCNOo9 extends androidx.compose.ui.JQAVH.RFQ3AA8 implements androidx.compose.ui.node.IMpOqqn {
    public final boolean cOkM2 = true;
    public long sRtu3PUY = fxz8mb.O5Z56VT6.eszJ2B0a(Integer.MIN_VALUE, Integer.MIN_VALUE);
    public Function1 xnFvJEz;

    public DrXCNOo9(Function1 function1) {
        this.xnFvJEz = function1;
    }

    @Override // androidx.compose.ui.JQAVH.RFQ3AA8
    public boolean dQccS3() {
        return this.cOkM2;
    }

    @Override // androidx.compose.ui.node.IMpOqqn
    public void hFmLjv(long j10) {
        if (fxz8mb.NUIvmoc.ivfTYNl(this.sRtu3PUY, j10)) {
            return;
        }
        this.xnFvJEz.invoke(fxz8mb.NUIvmoc.aXYSYCVY(j10));
        this.sRtu3PUY = j10;
    }

    public final void mbqfW(Function1 function1) {
        this.xnFvJEz = function1;
        this.sRtu3PUY = fxz8mb.O5Z56VT6.eszJ2B0a(Integer.MIN_VALUE, Integer.MIN_VALUE);
    }
}
