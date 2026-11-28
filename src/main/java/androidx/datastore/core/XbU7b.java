package androidx.datastore.core;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class XbU7b extends ItX6BnZf {
    public final Object aXYSYCVY;
    public final int eLbhX59K;

    public XbU7b(Object obj, int i10, int i11) {
        super(i11, null);
        this.aXYSYCVY = obj;
        this.eLbhX59K = i10;
    }

    public final void aXYSYCVY() {
        Object obj = this.aXYSYCVY;
        if ((obj != null ? obj.hashCode() : 0) != this.eLbhX59K) {
            throw new IllegalStateException("Data in DataStore was mutated but DataStore is only compatible with Immutable types.");
        }
    }

    public final Object eLbhX59K() {
        return this.aXYSYCVY;
    }
}
