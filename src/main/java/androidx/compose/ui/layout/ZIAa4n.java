package androidx.compose.ui.layout;

import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Set;
import java.util.function.Predicate;
import kotlin.jvm.internal.CollectionToArray;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.markers.KMappedMarker;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public interface ZIAa4n {

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR implements Collection, KMappedMarker {
        public final Set njNibPNp;

        public MY3jR(Set set) {
            this.njNibPNp = set;
        }

        @Override // java.util.Collection
        public boolean addAll(Collection collection) {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }

        @Override // java.util.Collection
        public final void clear() {
            this.njNibPNp.clear();
        }

        @Override // java.util.Collection
        public boolean contains(Object obj) {
            return this.njNibPNp.contains(obj);
        }

        @Override // java.util.Collection
        public boolean containsAll(Collection collection) {
            return this.njNibPNp.containsAll(collection);
        }

        @Override // java.util.Collection
        /* JADX INFO: renamed from: eLbhX59K, reason: merged with bridge method [inline-methods] */
        public final boolean add(Object obj) {
            return this.njNibPNp.add(obj);
        }

        @Override // java.util.Collection
        public boolean isEmpty() {
            return this.njNibPNp.isEmpty();
        }

        @Override // java.util.Collection, java.lang.Iterable
        public Iterator iterator() {
            return this.njNibPNp.iterator();
        }

        public int ivfTYNl() {
            return this.njNibPNp.size();
        }

        @Override // java.util.Collection
        public final boolean remove(Object obj) {
            return this.njNibPNp.remove(obj);
        }

        @Override // java.util.Collection
        public final boolean removeAll(Collection collection) {
            return this.njNibPNp.remove(collection);
        }

        @Override // java.util.Collection
        public boolean removeIf(Predicate predicate) {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }

        @Override // java.util.Collection
        public final boolean retainAll(Collection collection) {
            return this.njNibPNp.retainAll(collection);
        }

        @Override // java.util.Collection
        public final /* bridge */ int size() {
            return ivfTYNl();
        }

        @Override // java.util.Collection
        public Object[] toArray() {
            return CollectionToArray.toArray(this);
        }

        @Override // java.util.Collection
        public Object[] toArray(Object[] objArr) {
            return CollectionToArray.toArray(this, objArr);
        }

        public /* synthetic */ MY3jR(Set set, int i10, DefaultConstructorMarker defaultConstructorMarker) {
            this((i10 & 1) != 0 ? new LinkedHashSet() : set);
        }
    }

    boolean aXYSYCVY(Object obj, Object obj2);

    void eszJ2B0a(MY3jR mY3jR);
}
