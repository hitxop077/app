package com.google.common.collect;

import java.util.Collection;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;
import java.util.NoSuchElementException;
import java.util.Set;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class C0PPI extends KeEzd6Yp {
    static final C0PPI NATURAL_EMPTY_SET = new C0PPI(UhFXwfhx.of(), TYys0Y.natural());
    final transient UhFXwfhx elements;

    public C0PPI(UhFXwfhx uhFXwfhx, Comparator<Object> comparator) {
        super(comparator);
        this.elements = uhFXwfhx;
    }

    private int unsafeBinarySearch(Object obj) throws ClassCastException {
        return Collections.binarySearch(this.elements, obj, unsafeComparator());
    }

    @Override // com.google.common.collect.GAJbYy, com.google.common.collect.Wl27nX2
    public UhFXwfhx asList() {
        return this.elements;
    }

    @Override // com.google.common.collect.KeEzd6Yp, java.util.NavigableSet
    public Object ceiling(Object obj) {
        int iTailIndex = tailIndex(obj, true);
        if (iTailIndex == size()) {
            return null;
        }
        return this.elements.get(iTailIndex);
    }

    @Override // com.google.common.collect.Wl27nX2, java.util.AbstractCollection, java.util.Collection, com.google.common.collect.QwG7ExJ
    public boolean contains(Object obj) {
        if (obj != null) {
            try {
                if (unsafeBinarySearch(obj) >= 0) {
                    return true;
                }
            } catch (ClassCastException unused) {
            }
        }
        return false;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public boolean containsAll(Collection<?> collection) {
        if (collection instanceof QwG7ExJ) {
            collection = ((QwG7ExJ) collection).elementSet();
        }
        if (!LuF0Mbnr.aXYSYCVY(comparator(), collection) || collection.size() <= 1) {
            return super.containsAll(collection);
        }
        Acgsei it2 = iterator();
        Iterator<?> it3 = collection.iterator();
        if (!it2.hasNext()) {
            return false;
        }
        Object next = it3.next();
        Object next2 = it2.next();
        while (true) {
            try {
                int iUnsafeCompare = unsafeCompare(next2, next);
                if (iUnsafeCompare < 0) {
                    if (!it2.hasNext()) {
                        return false;
                    }
                    next2 = it2.next();
                } else if (iUnsafeCompare == 0) {
                    if (!it3.hasNext()) {
                        return true;
                    }
                    next = it3.next();
                } else if (iUnsafeCompare > 0) {
                    return false;
                }
            } catch (ClassCastException | NullPointerException unused) {
            }
        }
    }

    @Override // com.google.common.collect.Wl27nX2
    public int copyIntoArray(Object[] objArr, int i10) {
        return this.elements.copyIntoArray(objArr, i10);
    }

    @Override // com.google.common.collect.KeEzd6Yp
    public KeEzd6Yp createDescendingSet() {
        Comparator comparatorReverseOrder = Collections.reverseOrder(this.comparator);
        return isEmpty() ? KeEzd6Yp.emptySet(comparatorReverseOrder) : new C0PPI(this.elements.reverse(), comparatorReverseOrder);
    }

    @Override // com.google.common.collect.GAJbYy, java.util.Collection, java.util.Set
    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof Set)) {
            return false;
        }
        Set set = (Set) obj;
        if (size() != set.size()) {
            return false;
        }
        if (isEmpty()) {
            return true;
        }
        if (!LuF0Mbnr.aXYSYCVY(this.comparator, set)) {
            return containsAll(set);
        }
        Iterator it2 = set.iterator();
        try {
            Acgsei it3 = iterator();
            while (it3.hasNext()) {
                Object next = it3.next();
                Object next2 = it2.next();
                if (next2 == null || unsafeCompare(next, next2) != 0) {
                    return false;
                }
            }
            return true;
        } catch (ClassCastException | NoSuchElementException unused) {
            return false;
        }
    }

    @Override // com.google.common.collect.KeEzd6Yp, java.util.SortedSet
    public Object first() {
        if (isEmpty()) {
            throw new NoSuchElementException();
        }
        return this.elements.get(0);
    }

    @Override // com.google.common.collect.KeEzd6Yp, java.util.NavigableSet
    public Object floor(Object obj) {
        int iHeadIndex = headIndex(obj, true) - 1;
        if (iHeadIndex == -1) {
            return null;
        }
        return this.elements.get(iHeadIndex);
    }

    public C0PPI getSubSet(int i10, int i11) {
        if (i10 == 0 && i11 == size()) {
            return this;
        }
        return i10 < i11 ? new C0PPI(this.elements.subList(i10, i11), this.comparator) : KeEzd6Yp.emptySet(this.comparator);
    }

    public int headIndex(Object obj, boolean z10) {
        int iBinarySearch = Collections.binarySearch(this.elements, com.google.common.base.O5Z56VT6.uYRSwDm(obj), comparator());
        if (iBinarySearch >= 0) {
            return z10 ? iBinarySearch + 1 : iBinarySearch;
        }
        return ~iBinarySearch;
    }

    @Override // com.google.common.collect.KeEzd6Yp
    public KeEzd6Yp headSetImpl(Object obj, boolean z10) {
        return getSubSet(0, headIndex(obj, z10));
    }

    @Override // com.google.common.collect.KeEzd6Yp, java.util.NavigableSet
    public Object higher(Object obj) {
        int iTailIndex = tailIndex(obj, false);
        if (iTailIndex == size()) {
            return null;
        }
        return this.elements.get(iTailIndex);
    }

    @Override // com.google.common.collect.KeEzd6Yp
    public int indexOf(Object obj) {
        if (obj == null) {
            return -1;
        }
        try {
            int iBinarySearch = Collections.binarySearch(this.elements, obj, unsafeComparator());
            if (iBinarySearch >= 0) {
                return iBinarySearch;
            }
            return -1;
        } catch (ClassCastException unused) {
        }
    }

    @Override // com.google.common.collect.Wl27nX2
    public Object[] internalArray() {
        return this.elements.internalArray();
    }

    @Override // com.google.common.collect.Wl27nX2
    public int internalArrayEnd() {
        return this.elements.internalArrayEnd();
    }

    @Override // com.google.common.collect.Wl27nX2
    public int internalArrayStart() {
        return this.elements.internalArrayStart();
    }

    @Override // com.google.common.collect.Wl27nX2
    public boolean isPartialView() {
        return this.elements.isPartialView();
    }

    @Override // com.google.common.collect.KeEzd6Yp, java.util.SortedSet
    public Object last() {
        if (isEmpty()) {
            throw new NoSuchElementException();
        }
        return this.elements.get(size() - 1);
    }

    @Override // com.google.common.collect.KeEzd6Yp, java.util.NavigableSet
    public Object lower(Object obj) {
        int iHeadIndex = headIndex(obj, false) - 1;
        if (iHeadIndex == -1) {
            return null;
        }
        return this.elements.get(iHeadIndex);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public int size() {
        return this.elements.size();
    }

    @Override // com.google.common.collect.KeEzd6Yp
    public KeEzd6Yp subSetImpl(Object obj, boolean z10, Object obj2, boolean z11) {
        return tailSetImpl(obj, z10).headSetImpl(obj2, z11);
    }

    public int tailIndex(Object obj, boolean z10) {
        int iBinarySearch = Collections.binarySearch(this.elements, com.google.common.base.O5Z56VT6.uYRSwDm(obj), comparator());
        if (iBinarySearch >= 0) {
            return z10 ? iBinarySearch : iBinarySearch + 1;
        }
        return ~iBinarySearch;
    }

    @Override // com.google.common.collect.KeEzd6Yp
    public KeEzd6Yp tailSetImpl(Object obj, boolean z10) {
        return getSubSet(tailIndex(obj, z10), size());
    }

    public Comparator<Object> unsafeComparator() {
        return this.comparator;
    }

    @Override // com.google.common.collect.KeEzd6Yp, com.google.common.collect.GAJbYy, com.google.common.collect.Wl27nX2
    public Object writeReplace() {
        return super.writeReplace();
    }

    @Override // com.google.common.collect.KeEzd6Yp, java.util.NavigableSet
    public Acgsei descendingIterator() {
        return this.elements.reverse().iterator();
    }

    @Override // com.google.common.collect.KeEzd6Yp, com.google.common.collect.GAJbYy, com.google.common.collect.Wl27nX2, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
    public Acgsei iterator() {
        return this.elements.iterator();
    }
}
