package androidx.compose.foundation.layout;

import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public abstract class AjKBk extends androidx.compose.ui.JQAVH.RFQ3AA8 implements androidx.compose.ui.node.CPitRVD {

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR extends AjKBk {
        public androidx.compose.ui.layout.MY3jR xnFvJEz;

        public MY3jR(androidx.compose.ui.layout.MY3jR mY3jR) {
            super(null);
            this.xnFvJEz = mY3jR;
        }

        @Override // androidx.compose.ui.node.CPitRVD
        public Object fk0tr(fxz8mb.LNd998w lNd998w, Object obj) {
            PNhZ1c pNhZ1c = obj instanceof PNhZ1c ? (PNhZ1c) obj : null;
            if (pNhZ1c == null) {
                pNhZ1c = new PNhZ1c(0.0f, false, null, null, 15, null);
            }
            pNhZ1c.ivfTYNl(JmXmcSi.eszJ2B0a.eszJ2B0a(new RFQ3AA8.MY3jR(this.xnFvJEz)));
            return pNhZ1c;
        }

        public final void mbqfW(androidx.compose.ui.layout.MY3jR mY3jR) {
            this.xnFvJEz = mY3jR;
        }
    }

    public /* synthetic */ AjKBk(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    public AjKBk() {
    }
}
