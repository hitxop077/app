package androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableList;

import java.util.NoSuchElementException;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class Lx1jI extends MY3jR {
    public int gmzPK;
    public boolean xINpNt2d;
    public Object[] zYD7SXW6;

    /* JADX WARN: Type inference failed for: r5v1 */
    /* JADX WARN: Type inference failed for: r5v2, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r5v3 */
    public Lx1jI(Object[] objArr, int i10, int i11, int i12) {
        super(i10, i11);
        this.gmzPK = i12;
        Object[] objArr2 = new Object[i12];
        this.zYD7SXW6 = objArr2;
        ?? r10 = i10 == i11 ? 1 : 0;
        this.xINpNt2d = r10;
        objArr2[0] = objArr;
        zPJpxWz(i10 - r10, 1);
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public Object next() {
        if (!hasNext()) {
            throw new NoSuchElementException();
        }
        Object objRjljd6i = rjljd6i();
        dUI84(ivfTYNl() + 1);
        if (ivfTYNl() == osx7Pl0E()) {
            this.xINpNt2d = true;
            return objRjljd6i;
        }
        qLLw0g(0);
        return objRjljd6i;
    }

    @Override // java.util.ListIterator
    public Object previous() {
        if (!hasPrevious()) {
            throw new NoSuchElementException();
        }
        dUI84(ivfTYNl() - 1);
        if (this.xINpNt2d) {
            this.xINpNt2d = false;
            return rjljd6i();
        }
        qLLw0g(31);
        return rjljd6i();
    }

    /* JADX WARN: Type inference failed for: r0v2 */
    /* JADX WARN: Type inference failed for: r0v3, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r0v4 */
    public final void q1ORKN(Object[] objArr, int i10, int i11, int i12) {
        dUI84(i10);
        oZ7qYn(i11);
        this.gmzPK = i12;
        if (this.zYD7SXW6.length < i12) {
            this.zYD7SXW6 = new Object[i12];
        }
        this.zYD7SXW6[0] = objArr;
        ?? r10 = i10 == i11 ? 1 : 0;
        this.xINpNt2d = r10;
        zPJpxWz(i10 - r10, 1);
    }

    public final void qLLw0g(int i10) {
        int i11 = 0;
        while (Bv3FS.eszJ2B0a(ivfTYNl(), i11) == i10) {
            i11 += 5;
        }
        if (i11 > 0) {
            zPJpxWz(ivfTYNl(), ((this.gmzPK - 1) - (i11 / 5)) + 1);
        }
    }

    public final Object rjljd6i() {
        int iIvfTYNl = ivfTYNl() & 31;
        Object obj = this.zYD7SXW6[this.gmzPK - 1];
        Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type kotlin.Array<E of androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableList.TrieIterator>");
        return ((Object[]) obj)[iIvfTYNl];
    }

    public final void zPJpxWz(int i10, int i11) {
        int i12 = (this.gmzPK - i11) * 5;
        while (i11 < this.gmzPK) {
            Object[] objArr = this.zYD7SXW6;
            Object obj = objArr[i11 - 1];
            Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type kotlin.Array<kotlin.Any?>");
            objArr[i11] = ((Object[]) obj)[Bv3FS.eszJ2B0a(i10, i12)];
            i12 -= 5;
            i11++;
        }
    }
}
