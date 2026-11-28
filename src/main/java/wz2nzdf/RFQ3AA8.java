package wz2nzdf;

import java.util.ConcurrentModificationException;
import java.util.Iterator;
import java.util.Map;
import java.util.NoSuchElementException;
import kotlin.jvm.internal.markers.KMappedMarker;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public class RFQ3AA8 implements Iterator, KMappedMarker {
    public int gmzPK;
    public Object njNibPNp;
    public final Map vo5p9AUA;

    public RFQ3AA8(Object obj, Map map) {
        this.njNibPNp = obj;
        this.vo5p9AUA = map;
    }

    private final void eszJ2B0a() {
        if (!hasNext()) {
            throw new NoSuchElementException();
        }
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.gmzPK < this.vo5p9AUA.size();
    }

    @Override // java.util.Iterator
    public Object next() {
        eszJ2B0a();
        Object obj = this.njNibPNp;
        this.gmzPK++;
        Object obj2 = this.vo5p9AUA.get(obj);
        if (obj2 != null) {
            this.njNibPNp = ((MY3jR) obj2).eLbhX59K();
            return obj;
        }
        throw new ConcurrentModificationException("Hash code of an element (" + obj + ") has changed after it was added to the persistent set.");
    }

    @Override // java.util.Iterator
    public void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}
