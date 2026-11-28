package androidx.compose.foundation.layout;

import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class AAnYcst extends androidx.compose.ui.JQAVH.RFQ3AA8 implements androidx.compose.ui.node.PGzD6265 {
    public float cOkM2;
    public float sRtu3PUY;
    public androidx.compose.ui.layout.MY3jR xnFvJEz;

    public /* synthetic */ AAnYcst(androidx.compose.ui.layout.MY3jR mY3jR, float f10, float f11, DefaultConstructorMarker defaultConstructorMarker) {
        this(mY3jR, f10, f11);
    }

    public final void aJzbOa5L(androidx.compose.ui.layout.MY3jR mY3jR) {
        this.xnFvJEz = mY3jR;
    }

    public final void mbqfW(float f10) {
        this.sRtu3PUY = f10;
    }

    @Override // androidx.compose.ui.node.PGzD6265
    public androidx.compose.ui.layout.O0DWnU osx7Pl0E(androidx.compose.ui.layout.QLaNltKD qLaNltKD, androidx.compose.ui.layout.QChIE25g qChIE25g, long j10) {
        return MY3jR.eLbhX59K(qLaNltKD, this.xnFvJEz, this.cOkM2, this.sRtu3PUY, qChIE25g, j10);
    }

    public final void ygu2r(float f10) {
        this.cOkM2 = f10;
    }

    public AAnYcst(androidx.compose.ui.layout.MY3jR mY3jR, float f10, float f11) {
        this.xnFvJEz = mY3jR;
        this.cOkM2 = f10;
        this.sRtu3PUY = f11;
    }
}
