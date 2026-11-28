package androidx.compose.foundation;

import androidx.compose.ui.node.OhhnIqrf;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class ROakya extends androidx.compose.ui.JQAVH.RFQ3AA8 implements OhhnIqrf {
    public boolean cOkM2;
    public boolean lw3QOa;
    public androidx.compose.foundation.gestures.H8UuVVi sRtu3PUY;
    public CPitRVD xnFvJEz;
    public boolean ytgMq;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst extends Lambda implements Function0 {
        public AAnYcst() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Float invoke() {
            return Float.valueOf(ROakya.this.mbqfW().uYRSwDm());
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR extends Lambda implements Function0 {
        public MY3jR() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Float invoke() {
            return Float.valueOf(ROakya.this.mbqfW().yxejkub());
        }
    }

    public ROakya(CPitRVD cPitRVD, boolean z10, androidx.compose.foundation.gestures.H8UuVVi h8UuVVi, boolean z11, boolean z12) {
        this.xnFvJEz = cPitRVD;
        this.cOkM2 = z10;
        this.sRtu3PUY = h8UuVVi;
        this.ytgMq = z11;
        this.lw3QOa = z12;
    }

    public final void aJzbOa5L(androidx.compose.foundation.gestures.H8UuVVi h8UuVVi) {
        this.sRtu3PUY = h8UuVVi;
    }

    public final CPitRVD mbqfW() {
        return this.xnFvJEz;
    }

    public final void mpAwBV(boolean z10) {
        this.ytgMq = z10;
    }

    public final void mtvoSHYx(boolean z10) {
        this.lw3QOa = z10;
    }

    @Override // androidx.compose.ui.node.OhhnIqrf
    public void pYrsb(androidx.compose.ui.semantics.XR9Xco xR9Xco) {
        androidx.compose.ui.semantics.AXWzg4r.aB0u11(xR9Xco, true);
        androidx.compose.ui.semantics.GU39Hcg gU39Hcg = new androidx.compose.ui.semantics.GU39Hcg(new MY3jR(), new AAnYcst(), this.cOkM2);
        if (this.lw3QOa) {
            androidx.compose.ui.semantics.AXWzg4r.pv6OM(xR9Xco, gU39Hcg);
        } else {
            androidx.compose.ui.semantics.AXWzg4r.pXVfQS(xR9Xco, gU39Hcg);
        }
    }

    public final void ygu2r(boolean z10) {
        this.cOkM2 = z10;
    }

    public final void ytuWpJ(CPitRVD cPitRVD) {
        this.xnFvJEz = cPitRVD;
    }
}
