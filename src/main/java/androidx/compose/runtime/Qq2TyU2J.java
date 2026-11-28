package androidx.compose.runtime;

import java.util.Iterator;
import kotlin.jvm.internal.markers.KMappedMarker;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class Qq2TyU2J implements Iterable, Iterator, KMappedMarker {
    public final int gmzPK;
    public final Xad7syi njNibPNp;
    public final int vo5p9AUA;
    public int zYD7SXW6;

    public Qq2TyU2J(Xad7syi xad7syi, int i10) {
        this.njNibPNp = xad7syi;
        int iFk0tr = DuA2vx.fk0tr(xad7syi.egsKh(), i10);
        this.vo5p9AUA = iFk0tr;
        int i11 = i10 + 1;
        this.gmzPK = i11 < xad7syi.ceTXybVl() ? DuA2vx.fk0tr(xad7syi.egsKh(), i11) : xad7syi.myMyVU();
        this.zYD7SXW6 = iFk0tr;
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.zYD7SXW6 < this.gmzPK;
    }

    @Override // java.util.Iterator
    public Object next() {
        int i10 = this.zYD7SXW6;
        Object obj = (i10 < 0 || i10 >= this.njNibPNp.d3penA().length) ? null : this.njNibPNp.d3penA()[this.zYD7SXW6];
        this.zYD7SXW6++;
        return obj;
    }

    @Override // java.util.Iterator
    public void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.lang.Iterable
    public Iterator iterator() {
        return this;
    }
}
