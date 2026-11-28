package androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableList;

import java.util.NoSuchElementException;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class RFQ3AA8 extends MY3jR {
    public final Object[] gmzPK;

    public RFQ3AA8(Object[] objArr, int i10, int i11) {
        super(i10, i11);
        this.gmzPK = objArr;
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public Object next() {
        if (!hasNext()) {
            throw new NoSuchElementException();
        }
        Object[] objArr = this.gmzPK;
        int iIvfTYNl = ivfTYNl();
        dUI84(iIvfTYNl + 1);
        return objArr[iIvfTYNl];
    }

    @Override // java.util.ListIterator
    public Object previous() {
        if (!hasPrevious()) {
            throw new NoSuchElementException();
        }
        Object[] objArr = this.gmzPK;
        dUI84(ivfTYNl() - 1);
        return objArr[ivfTYNl()];
    }
}
