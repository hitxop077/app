package androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableList;

import kotlin.ranges.RangesKt;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class W7Cnq5 extends MY3jR {
    public final Object[] gmzPK;
    public final Lx1jI zYD7SXW6;

    public W7Cnq5(Object[] objArr, Object[] objArr2, int i10, int i11, int i12) {
        super(i10, i11);
        this.gmzPK = objArr2;
        int iZDWsfFRp = Bv3FS.zDWsfFRp(i11);
        this.zYD7SXW6 = new Lx1jI(objArr, RangesKt.coerceAtMost(i10, iZDWsfFRp), iZDWsfFRp, i12);
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public Object next() {
        eszJ2B0a();
        if (this.zYD7SXW6.hasNext()) {
            dUI84(ivfTYNl() + 1);
            return this.zYD7SXW6.next();
        }
        Object[] objArr = this.gmzPK;
        int iIvfTYNl = ivfTYNl();
        dUI84(iIvfTYNl + 1);
        return objArr[iIvfTYNl - this.zYD7SXW6.osx7Pl0E()];
    }

    @Override // java.util.ListIterator
    public Object previous() {
        eLbhX59K();
        if (ivfTYNl() <= this.zYD7SXW6.osx7Pl0E()) {
            dUI84(ivfTYNl() - 1);
            return this.zYD7SXW6.previous();
        }
        Object[] objArr = this.gmzPK;
        dUI84(ivfTYNl() - 1);
        return objArr[ivfTYNl() - this.zYD7SXW6.osx7Pl0E()];
    }
}
