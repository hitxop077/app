package androidx.compose.foundation.layout;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class ZQB7k extends androidx.compose.ui.JQAVH.RFQ3AA8 implements androidx.compose.ui.node.CPitRVD {
    public boolean cOkM2;
    public float xnFvJEz;

    public ZQB7k(float f10, boolean z10) {
        this.xnFvJEz = f10;
        this.cOkM2 = z10;
    }

    public final void aJzbOa5L(boolean z10) {
        this.cOkM2 = z10;
    }

    @Override // androidx.compose.ui.node.CPitRVD
    /* JADX INFO: renamed from: mbqfW, reason: merged with bridge method [inline-methods] */
    public PNhZ1c fk0tr(fxz8mb.LNd998w lNd998w, Object obj) {
        PNhZ1c pNhZ1c = obj instanceof PNhZ1c ? (PNhZ1c) obj : null;
        if (pNhZ1c == null) {
            pNhZ1c = new PNhZ1c(0.0f, false, null, null, 15, null);
        }
        pNhZ1c.dUI84(this.xnFvJEz);
        pNhZ1c.osx7Pl0E(this.cOkM2);
        return pNhZ1c;
    }

    public final void ygu2r(float f10) {
        this.xnFvJEz = f10;
    }
}
