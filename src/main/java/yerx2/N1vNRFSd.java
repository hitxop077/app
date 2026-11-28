package yerx2;

import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.function.Predicate;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.CollectionToArray;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.markers.KMappedMarker;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class N1vNRFSd implements Collection, KMappedMarker {
    public static final MY3jR gmzPK = new MY3jR(null);
    public static final N1vNRFSd zYD7SXW6 = new N1vNRFSd(CollectionsKt.emptyList());
    public final List njNibPNp;
    public final int vo5p9AUA;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR {
        public /* synthetic */ MY3jR(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final N1vNRFSd aXYSYCVY() {
            return N1vNRFSd.zYD7SXW6;
        }

        public final N1vNRFSd eszJ2B0a() {
            return W7Cnq5.eszJ2B0a().aXYSYCVY();
        }

        public MY3jR() {
        }
    }

    public N1vNRFSd(List list) {
        this.njNibPNp = list;
        this.vo5p9AUA = list.size();
    }

    @Override // java.util.Collection
    public /* bridge */ /* synthetic */ boolean add(Object obj) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Collection
    public boolean addAll(Collection collection) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Collection
    public void clear() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Collection
    public final /* bridge */ boolean contains(Object obj) {
        if (obj instanceof LNd998w) {
            return ivfTYNl((LNd998w) obj);
        }
        return false;
    }

    @Override // java.util.Collection
    public boolean containsAll(Collection collection) {
        return this.njNibPNp.containsAll(collection);
    }

    public final LNd998w dUI84(int i10) {
        return (LNd998w) this.njNibPNp.get(i10);
    }

    @Override // java.util.Collection
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof N1vNRFSd) && Intrinsics.areEqual(this.njNibPNp, ((N1vNRFSd) obj).njNibPNp);
    }

    @Override // java.util.Collection
    public int hashCode() {
        return this.njNibPNp.hashCode();
    }

    @Override // java.util.Collection
    public boolean isEmpty() {
        return this.njNibPNp.isEmpty();
    }

    @Override // java.util.Collection, java.lang.Iterable
    public Iterator iterator() {
        return this.njNibPNp.iterator();
    }

    public boolean ivfTYNl(LNd998w lNd998w) {
        return this.njNibPNp.contains(lNd998w);
    }

    public int q1ORKN() {
        return this.vo5p9AUA;
    }

    public final List qLLw0g() {
        return this.njNibPNp;
    }

    @Override // java.util.Collection
    public boolean remove(Object obj) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Collection
    public boolean removeAll(Collection collection) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Collection
    public boolean removeIf(Predicate predicate) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Collection
    public boolean retainAll(Collection collection) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Collection
    public final /* bridge */ int size() {
        return q1ORKN();
    }

    @Override // java.util.Collection
    public Object[] toArray() {
        return CollectionToArray.toArray(this);
    }

    public String toString() {
        return "LocaleList(localeList=" + this.njNibPNp + ')';
    }

    @Override // java.util.Collection
    public Object[] toArray(Object[] objArr) {
        return CollectionToArray.toArray(this, objArr);
    }
}
