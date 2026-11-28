package androidx.compose.foundation;

import androidx.compose.ui.node.CpUzy;
import androidx.compose.ui.node.IvVqPzQ;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class RNKsLmd extends androidx.compose.ui.JQAVH.RFQ3AA8 implements CpUzy, androidx.compose.ui.node.AXWzg4r {
    public final boolean cOkM2;
    public androidx.compose.ui.layout.Jg4Z0Io9 sRtu3PUY;
    public boolean xnFvJEz;
    public static final MY3jR ytgMq = new MY3jR(null);
    public static final int lw3QOa = 8;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR {
        public /* synthetic */ MY3jR(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public MY3jR() {
        }
    }

    public final void aJzbOa5L() {
        I1KGSb0S i1KGSb0SMbqfW;
        androidx.compose.ui.layout.Jg4Z0Io9 jg4Z0Io9 = this.sRtu3PUY;
        if (jg4Z0Io9 != null) {
            Intrinsics.checkNotNull(jg4Z0Io9);
            if (!jg4Z0Io9.oyaOvpOs() || (i1KGSb0SMbqfW = mbqfW()) == null) {
                return;
            }
            i1KGSb0SMbqfW.mbqfW(this.sRtu3PUY);
        }
    }

    @Override // androidx.compose.ui.JQAVH.RFQ3AA8
    public boolean dQccS3() {
        return this.cOkM2;
    }

    @Override // androidx.compose.ui.node.AXWzg4r
    public void egsKh(androidx.compose.ui.layout.Jg4Z0Io9 jg4Z0Io9) {
        this.sRtu3PUY = jg4Z0Io9;
        if (this.xnFvJEz) {
            if (jg4Z0Io9.oyaOvpOs()) {
                aJzbOa5L();
                return;
            }
            I1KGSb0S i1KGSb0SMbqfW = mbqfW();
            if (i1KGSb0SMbqfW != null) {
                i1KGSb0SMbqfW.mbqfW(null);
            }
        }
    }

    public final I1KGSb0S mbqfW() {
        if (aaT6EaG()) {
            CpUzy cpUzyEszJ2B0a = IvVqPzQ.eszJ2B0a(this, I1KGSb0S.sRtu3PUY);
            if (cpUzyEszJ2B0a instanceof I1KGSb0S) {
                return (I1KGSb0S) cpUzyEszJ2B0a;
            }
        }
        return null;
    }

    @Override // androidx.compose.ui.node.CpUzy
    public Object xAepMXB() {
        return ytgMq;
    }

    public final void ygu2r(boolean z10) {
        if (z10 == this.xnFvJEz) {
            return;
        }
        if (z10) {
            aJzbOa5L();
        } else {
            I1KGSb0S i1KGSb0SMbqfW = mbqfW();
            if (i1KGSb0SMbqfW != null) {
                i1KGSb0SMbqfW.mbqfW(null);
            }
        }
        this.xnFvJEz = z10;
    }
}
