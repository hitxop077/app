package androidx.compose.foundation.relocation;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class W7Cnq5 extends androidx.compose.ui.JQAVH.RFQ3AA8 {
    public final boolean cOkM2;
    public AAnYcst xnFvJEz;

    public W7Cnq5(AAnYcst aAnYcst) {
        this.xnFvJEz = aAnYcst;
    }

    public final void aJzbOa5L(AAnYcst aAnYcst) {
        mbqfW();
        if (aAnYcst instanceof RFQ3AA8) {
            ((RFQ3AA8) aAnYcst).aXYSYCVY().eLbhX59K(this);
        }
        this.xnFvJEz = aAnYcst;
    }

    @Override // androidx.compose.ui.JQAVH.RFQ3AA8
    public boolean dQccS3() {
        return this.cOkM2;
    }

    @Override // androidx.compose.ui.JQAVH.RFQ3AA8
    public void lJEvO() {
        mbqfW();
    }

    @Override // androidx.compose.ui.JQAVH.RFQ3AA8
    public void m8rcW6() {
        aJzbOa5L(this.xnFvJEz);
    }

    public final void mbqfW() {
        AAnYcst aAnYcst = this.xnFvJEz;
        if (aAnYcst instanceof RFQ3AA8) {
            Intrinsics.checkNotNull(aAnYcst, "null cannot be cast to non-null type androidx.compose.foundation.relocation.BringIntoViewRequesterImpl");
            ((RFQ3AA8) aAnYcst).aXYSYCVY().nyeBEo(this);
        }
    }
}
