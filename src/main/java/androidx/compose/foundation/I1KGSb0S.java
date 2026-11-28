package androidx.compose.foundation;

import androidx.compose.ui.node.CpUzy;
import androidx.compose.ui.node.IvVqPzQ;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class I1KGSb0S extends androidx.compose.ui.JQAVH.RFQ3AA8 implements CpUzy {
    public static final MY3jR sRtu3PUY = new MY3jR(null);
    public static final int ytgMq = 8;
    public final Object cOkM2 = sRtu3PUY;
    public Function1 xnFvJEz;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR {
        public /* synthetic */ MY3jR(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public MY3jR() {
        }
    }

    public I1KGSb0S(Function1 function1) {
        this.xnFvJEz = function1;
    }

    public final void mbqfW(androidx.compose.ui.layout.Jg4Z0Io9 jg4Z0Io9) {
        this.xnFvJEz.invoke(jg4Z0Io9);
        I1KGSb0S i1KGSb0S = (I1KGSb0S) IvVqPzQ.aXYSYCVY(this);
        if (i1KGSb0S != null) {
            i1KGSb0S.mbqfW(jg4Z0Io9);
        }
    }

    @Override // androidx.compose.ui.node.CpUzy
    public Object xAepMXB() {
        return this.cOkM2;
    }
}
