package androidx.core.view;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.markers.KMappedMarker;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class AL02fFI implements Iterator, KMappedMarker {
    public Iterator gmzPK;
    public final Function1 njNibPNp;
    public final List vo5p9AUA = new ArrayList();

    public AL02fFI(Iterator it2, Function1 function1) {
        this.njNibPNp = function1;
        this.gmzPK = it2;
    }

    public final void eszJ2B0a(Object obj) {
        Iterator it2 = (Iterator) this.njNibPNp.invoke(obj);
        if (it2 != null && it2.hasNext()) {
            this.vo5p9AUA.add(this.gmzPK);
            this.gmzPK = it2;
        } else {
            while (!this.gmzPK.hasNext() && !this.vo5p9AUA.isEmpty()) {
                this.gmzPK = (Iterator) CollectionsKt.last(this.vo5p9AUA);
                CollectionsKt.removeLast(this.vo5p9AUA);
            }
        }
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.gmzPK.hasNext();
    }

    @Override // java.util.Iterator
    public Object next() {
        Object next = this.gmzPK.next();
        eszJ2B0a(next);
        return next;
    }

    @Override // java.util.Iterator
    public void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}
