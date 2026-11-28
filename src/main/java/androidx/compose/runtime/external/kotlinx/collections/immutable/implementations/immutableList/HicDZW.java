package androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableList;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class HicDZW extends MY3jR {
    public final Object gmzPK;

    public HicDZW(Object obj, int i10) {
        super(i10, 1);
        this.gmzPK = obj;
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public Object next() {
        eszJ2B0a();
        dUI84(ivfTYNl() + 1);
        return this.gmzPK;
    }

    @Override // java.util.ListIterator
    public Object previous() {
        eLbhX59K();
        dUI84(ivfTYNl() - 1);
        return this.gmzPK;
    }
}
