package androidx.compose.runtime.snapshots;

import androidx.compose.runtime.CpUzy;
import java.util.Collection;
import java.util.ConcurrentModificationException;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import kotlin.KotlinNothingValueException;
import kotlin.collections.IntIterator;
import kotlin.jvm.internal.CollectionToArray;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.markers.KMutableList;
import kotlin.jvm.internal.markers.KMutableListIterator;
import kotlin.ranges.RangesKt;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class RNKsLmd implements List, KMutableList {
    public int gmzPK;
    public final Jg4Z0Io9 njNibPNp;
    public final int vo5p9AUA;
    public int zYD7SXW6;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR implements ListIterator, KMutableListIterator {
        public final /* synthetic */ Ref.IntRef njNibPNp;
        public final /* synthetic */ RNKsLmd vo5p9AUA;

        public MY3jR(Ref.IntRef intRef, RNKsLmd rNKsLmd) {
            this.njNibPNp = intRef;
            this.vo5p9AUA = rNKsLmd;
        }

        @Override // java.util.ListIterator, java.util.Iterator
        /* JADX INFO: renamed from: eLbhX59K, reason: merged with bridge method [inline-methods] */
        public Void remove() {
            XR9Xco.osx7Pl0E();
            throw new KotlinNothingValueException();
        }

        @Override // java.util.ListIterator
        /* JADX INFO: renamed from: eszJ2B0a, reason: merged with bridge method [inline-methods] */
        public Void add(Object obj) {
            XR9Xco.osx7Pl0E();
            throw new KotlinNothingValueException();
        }

        @Override // java.util.ListIterator, java.util.Iterator
        public boolean hasNext() {
            return this.njNibPNp.element < this.vo5p9AUA.size() - 1;
        }

        @Override // java.util.ListIterator
        public boolean hasPrevious() {
            return this.njNibPNp.element >= 0;
        }

        @Override // java.util.ListIterator
        /* JADX INFO: renamed from: ivfTYNl, reason: merged with bridge method [inline-methods] */
        public Void set(Object obj) {
            XR9Xco.osx7Pl0E();
            throw new KotlinNothingValueException();
        }

        @Override // java.util.ListIterator, java.util.Iterator
        public Object next() {
            int i10 = this.njNibPNp.element + 1;
            XR9Xco.dUI84(i10, this.vo5p9AUA.size());
            this.njNibPNp.element = i10;
            return this.vo5p9AUA.get(i10);
        }

        @Override // java.util.ListIterator
        public int nextIndex() {
            return this.njNibPNp.element + 1;
        }

        @Override // java.util.ListIterator
        public Object previous() {
            int i10 = this.njNibPNp.element;
            XR9Xco.dUI84(i10, this.vo5p9AUA.size());
            this.njNibPNp.element = i10 - 1;
            return this.vo5p9AUA.get(i10);
        }

        @Override // java.util.ListIterator
        public int previousIndex() {
            return this.njNibPNp.element;
        }
    }

    public RNKsLmd(Jg4Z0Io9 jg4Z0Io9, int i10, int i11) {
        this.njNibPNp = jg4Z0Io9;
        this.vo5p9AUA = i10;
        this.gmzPK = jg4Z0Io9.dUI84();
        this.zYD7SXW6 = i11 - i10;
    }

    @Override // java.util.List, java.util.Collection
    public boolean add(Object obj) {
        dUI84();
        this.njNibPNp.add(this.vo5p9AUA + size(), obj);
        this.zYD7SXW6 = size() + 1;
        this.gmzPK = this.njNibPNp.dUI84();
        return true;
    }

    @Override // java.util.List
    public boolean addAll(int i10, Collection collection) {
        dUI84();
        boolean zAddAll = this.njNibPNp.addAll(i10 + this.vo5p9AUA, collection);
        if (zAddAll) {
            this.zYD7SXW6 = size() + collection.size();
            this.gmzPK = this.njNibPNp.dUI84();
        }
        return zAddAll;
    }

    @Override // java.util.List, java.util.Collection
    public void clear() {
        if (size() > 0) {
            dUI84();
            Jg4Z0Io9 jg4Z0Io9 = this.njNibPNp;
            int i10 = this.vo5p9AUA;
            jg4Z0Io9.c1pvtY(i10, size() + i10);
            this.zYD7SXW6 = 0;
            this.gmzPK = this.njNibPNp.dUI84();
        }
    }

    @Override // java.util.List, java.util.Collection
    public boolean contains(Object obj) {
        return indexOf(obj) >= 0;
    }

    @Override // java.util.List, java.util.Collection
    public boolean containsAll(Collection collection) {
        Collection collection2 = collection;
        if ((collection2 instanceof Collection) && collection2.isEmpty()) {
            return true;
        }
        Iterator it2 = collection2.iterator();
        while (it2.hasNext()) {
            if (!contains(it2.next())) {
                return false;
            }
        }
        return true;
    }

    public final void dUI84() {
        if (this.njNibPNp.dUI84() != this.gmzPK) {
            throw new ConcurrentModificationException();
        }
    }

    public int eLbhX59K() {
        return this.zYD7SXW6;
    }

    @Override // java.util.List
    public Object get(int i10) {
        dUI84();
        XR9Xco.dUI84(i10, size());
        return this.njNibPNp.get(this.vo5p9AUA + i10);
    }

    @Override // java.util.List
    public int indexOf(Object obj) {
        dUI84();
        int i10 = this.vo5p9AUA;
        Iterator<Integer> it2 = RangesKt.until(i10, size() + i10).iterator();
        while (it2.hasNext()) {
            int iNextInt = ((IntIterator) it2).nextInt();
            if (Intrinsics.areEqual(obj, this.njNibPNp.get(iNextInt))) {
                return iNextInt - this.vo5p9AUA;
            }
        }
        return -1;
    }

    @Override // java.util.List, java.util.Collection
    public boolean isEmpty() {
        return size() == 0;
    }

    @Override // java.util.List, java.util.Collection, java.lang.Iterable
    public Iterator iterator() {
        return listIterator();
    }

    public Object ivfTYNl(int i10) {
        dUI84();
        Object objRemove = this.njNibPNp.remove(this.vo5p9AUA + i10);
        this.zYD7SXW6 = size() - 1;
        this.gmzPK = this.njNibPNp.dUI84();
        return objRemove;
    }

    @Override // java.util.List
    public int lastIndexOf(Object obj) {
        dUI84();
        int size = this.vo5p9AUA + size();
        do {
            size--;
            if (size < this.vo5p9AUA) {
                return -1;
            }
        } while (!Intrinsics.areEqual(obj, this.njNibPNp.get(size)));
        return size - this.vo5p9AUA;
    }

    @Override // java.util.List
    public ListIterator listIterator() {
        return listIterator(0);
    }

    @Override // java.util.List
    public final /* bridge */ Object remove(int i10) {
        return ivfTYNl(i10);
    }

    @Override // java.util.List, java.util.Collection
    public boolean removeAll(Collection collection) {
        Iterator it2 = collection.iterator();
        while (true) {
            boolean z10 = false;
            while (it2.hasNext()) {
                if (remove(it2.next()) || z10) {
                    z10 = true;
                }
            }
            return z10;
        }
    }

    @Override // java.util.List, java.util.Collection
    public boolean retainAll(Collection collection) {
        dUI84();
        Jg4Z0Io9 jg4Z0Io9 = this.njNibPNp;
        int i10 = this.vo5p9AUA;
        int iEImdmIyv = jg4Z0Io9.eImdmIyv(collection, i10, size() + i10);
        if (iEImdmIyv > 0) {
            this.gmzPK = this.njNibPNp.dUI84();
            this.zYD7SXW6 = size() - iEImdmIyv;
        }
        return iEImdmIyv > 0;
    }

    @Override // java.util.List
    public Object set(int i10, Object obj) {
        XR9Xco.dUI84(i10, size());
        dUI84();
        Object obj2 = this.njNibPNp.set(i10 + this.vo5p9AUA, obj);
        this.gmzPK = this.njNibPNp.dUI84();
        return obj2;
    }

    @Override // java.util.List, java.util.Collection
    public final /* bridge */ int size() {
        return eLbhX59K();
    }

    @Override // java.util.List
    public List subList(int i10, int i11) {
        if (!(i10 >= 0 && i10 <= i11 && i11 <= size())) {
            CpUzy.eszJ2B0a("fromIndex or toIndex are out of bounds");
        }
        dUI84();
        Jg4Z0Io9 jg4Z0Io9 = this.njNibPNp;
        int i12 = this.vo5p9AUA;
        return new RNKsLmd(jg4Z0Io9, i10 + i12, i11 + i12);
    }

    @Override // java.util.List, java.util.Collection
    public Object[] toArray() {
        return CollectionToArray.toArray(this);
    }

    @Override // java.util.List
    public ListIterator listIterator(int i10) {
        dUI84();
        Ref.IntRef intRef = new Ref.IntRef();
        intRef.element = i10 - 1;
        return new MY3jR(intRef, this);
    }

    @Override // java.util.List, java.util.Collection
    public boolean remove(Object obj) {
        int iIndexOf = indexOf(obj);
        if (iIndexOf < 0) {
            return false;
        }
        remove(iIndexOf);
        return true;
    }

    @Override // java.util.List, java.util.Collection
    public Object[] toArray(Object[] objArr) {
        return CollectionToArray.toArray(this, objArr);
    }

    @Override // java.util.List
    public void add(int i10, Object obj) {
        dUI84();
        this.njNibPNp.add(this.vo5p9AUA + i10, obj);
        this.zYD7SXW6 = size() + 1;
        this.gmzPK = this.njNibPNp.dUI84();
    }

    @Override // java.util.List, java.util.Collection
    public boolean addAll(Collection collection) {
        return addAll(size(), collection);
    }
}
