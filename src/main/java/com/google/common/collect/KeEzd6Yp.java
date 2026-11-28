package com.google.common.collect;

import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.io.Serializable;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;
import java.util.NavigableSet;
import java.util.SortedSet;
import java.util.stream.Collector;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public abstract class KeEzd6Yp extends GAJbYy implements NavigableSet, TeLT1 {
    private static final long serialVersionUID = 912559;
    final transient Comparator<Object> comparator;
    transient KeEzd6Yp descendingSet;

    /* JADX INFO: compiled from: Obfuscated */
    public static class AAnYcst implements Serializable {
        private static final long serialVersionUID = 0;
        final Comparator<Object> comparator;
        final Object[] elements;

        public AAnYcst(Comparator<Object> comparator, Object[] objArr) {
            this.comparator = comparator;
            this.elements = objArr;
        }

        public Object readResolve() {
            return new MY3jR(this.comparator).jAM6dcNA(this.elements).ivfTYNl();
        }
    }

    public KeEzd6Yp(Comparator<Object> comparator) {
        this.comparator = comparator;
    }

    @Deprecated
    public static <E> MY3jR builder() {
        throw new UnsupportedOperationException();
    }

    @Deprecated
    public static <E> MY3jR builderWithExpectedSize(int i10) {
        throw new UnsupportedOperationException();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static <E> KeEzd6Yp construct(Comparator<? super E> comparator, int i10, E... eArr) {
        if (i10 == 0) {
            return emptySet(comparator);
        }
        JmDWKvbs.eLbhX59K(eArr, i10);
        Arrays.sort(eArr, 0, i10, comparator);
        int i11 = 1;
        for (int i12 = 1; i12 < i10; i12++) {
            A.AAnYcst aAnYcst = (Object) eArr[i12];
            if (comparator.compare(aAnYcst, (Object) eArr[i11 - 1]) != 0) {
                eArr[i11] = aAnYcst;
                i11++;
            }
        }
        Arrays.fill(eArr, i11, i10, (Object) null);
        if (i11 < eArr.length / 2) {
            eArr = (E[]) Arrays.copyOf(eArr, i11);
        }
        return new C0PPI(UhFXwfhx.asImmutableList(eArr, i11), comparator);
    }

    public static <E extends Comparable<? super E>> KeEzd6Yp copyOf(E[] eArr) {
        return construct(TYys0Y.natural(), eArr.length, (Comparable[]) eArr.clone());
    }

    public static <E> KeEzd6Yp copyOfSorted(SortedSet<E> sortedSet) {
        Comparator comparatorEszJ2B0a = LuF0Mbnr.eszJ2B0a(sortedSet);
        UhFXwfhx uhFXwfhxCopyOf = UhFXwfhx.copyOf((Collection) sortedSet);
        return uhFXwfhxCopyOf.isEmpty() ? emptySet(comparatorEszJ2B0a) : new C0PPI(uhFXwfhxCopyOf, comparatorEszJ2B0a);
    }

    public static <E> C0PPI emptySet(Comparator<? super E> comparator) {
        return TYys0Y.natural().equals(comparator) ? C0PPI.NATURAL_EMPTY_SET : new C0PPI(UhFXwfhx.of(), comparator);
    }

    public static <E extends Comparable<?>> MY3jR naturalOrder() {
        return new MY3jR(TYys0Y.natural());
    }

    public static <E> KeEzd6Yp of() {
        return C0PPI.NATURAL_EMPTY_SET;
    }

    public static <E> MY3jR orderedBy(Comparator<E> comparator) {
        return new MY3jR(comparator);
    }

    private void readObject(ObjectInputStream objectInputStream) throws InvalidObjectException {
        throw new InvalidObjectException("Use SerializedForm");
    }

    public static <E extends Comparable<?>> MY3jR reverseOrder() {
        return new MY3jR(Collections.reverseOrder());
    }

    @Deprecated
    public static <E> Collector<E, ?, GAJbYy> toImmutableSet() {
        throw new UnsupportedOperationException();
    }

    public static <E> Collector<E, ?, KeEzd6Yp> toImmutableSortedSet(Comparator<? super E> comparator) {
        return AjKBk.jdF33N(comparator);
    }

    public Object ceiling(Object obj) {
        return JnxaAci.osx7Pl0E(tailSet(obj, true), null);
    }

    @Override // java.util.SortedSet, com.google.common.collect.TeLT1
    public Comparator<Object> comparator() {
        return this.comparator;
    }

    public abstract KeEzd6Yp createDescendingSet();

    @Override // java.util.NavigableSet
    public abstract Acgsei descendingIterator();

    public Object first() {
        return iterator().next();
    }

    public Object floor(Object obj) {
        return DfHk7.uTIfLNK0(headSet(obj, true).descendingIterator(), null);
    }

    public abstract KeEzd6Yp headSetImpl(Object obj, boolean z10);

    public Object higher(Object obj) {
        return JnxaAci.osx7Pl0E(tailSet(obj, false), null);
    }

    public abstract int indexOf(Object obj);

    @Override // com.google.common.collect.GAJbYy, com.google.common.collect.Wl27nX2, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
    public abstract Acgsei iterator();

    public Object last() {
        return descendingIterator().next();
    }

    public Object lower(Object obj) {
        return DfHk7.uTIfLNK0(headSet(obj, false).descendingIterator(), null);
    }

    @Override // java.util.NavigableSet
    @Deprecated
    public final Object pollFirst() {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.NavigableSet
    @Deprecated
    public final Object pollLast() {
        throw new UnsupportedOperationException();
    }

    public abstract KeEzd6Yp subSetImpl(Object obj, boolean z10, Object obj2, boolean z11);

    public abstract KeEzd6Yp tailSetImpl(Object obj, boolean z10);

    public int unsafeCompare(Object obj, Object obj2) {
        return unsafeCompare(this.comparator, obj, obj2);
    }

    @Override // com.google.common.collect.GAJbYy, com.google.common.collect.Wl27nX2
    public Object writeReplace() {
        return new AAnYcst(this.comparator, toArray());
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR extends GAJbYy.MY3jR {
        public final Comparator osx7Pl0E;

        public MY3jR(Comparator comparator) {
            this.osx7Pl0E = (Comparator) com.google.common.base.O5Z56VT6.uYRSwDm(comparator);
        }

        @Override // com.google.common.collect.GAJbYy.MY3jR
        /* JADX INFO: renamed from: bsO5Vo, reason: merged with bridge method [inline-methods] */
        public MY3jR mTWLV(GAJbYy.MY3jR mY3jR) {
            super.mTWLV(mY3jR);
            return this;
        }

        public MY3jR jAM6dcNA(Object... objArr) {
            super.qLLw0g(objArr);
            return this;
        }

        @Override // com.google.common.collect.GAJbYy.MY3jR
        /* JADX INFO: renamed from: n84TFkA9, reason: merged with bridge method [inline-methods] */
        public KeEzd6Yp ivfTYNl() {
            KeEzd6Yp keEzd6YpConstruct = KeEzd6Yp.construct(this.osx7Pl0E, this.aXYSYCVY, this.eszJ2B0a);
            this.aXYSYCVY = keEzd6YpConstruct.size();
            this.eLbhX59K = true;
            return keEzd6YpConstruct;
        }

        @Override // com.google.common.collect.GAJbYy.MY3jR
        /* JADX INFO: renamed from: oyaOvpOs, reason: merged with bridge method [inline-methods] */
        public MY3jR uTIfLNK0(Iterator it2) {
            super.uTIfLNK0(it2);
            return this;
        }

        @Override // com.google.common.collect.GAJbYy.MY3jR
        /* JADX INFO: renamed from: rJCQt16, reason: merged with bridge method [inline-methods] */
        public MY3jR eszJ2B0a(Object obj) {
            super.eszJ2B0a(obj);
            return this;
        }

        @Override // com.google.common.collect.GAJbYy.MY3jR
        /* JADX INFO: renamed from: rtsRj, reason: merged with bridge method [inline-methods] */
        public MY3jR q1ORKN(Iterable iterable) {
            super.q1ORKN(iterable);
            return this;
        }

        public MY3jR(Comparator comparator, int i10) {
            super(i10, false);
            this.osx7Pl0E = (Comparator) com.google.common.base.O5Z56VT6.uYRSwDm(comparator);
        }
    }

    public static <E> KeEzd6Yp copyOf(Iterable<? extends E> iterable) {
        return copyOf(TYys0Y.natural(), iterable);
    }

    public static <E extends Comparable<? super E>> KeEzd6Yp of(E e10) {
        return new C0PPI(UhFXwfhx.of(e10), TYys0Y.natural());
    }

    public static int unsafeCompare(Comparator<?> comparator, Object obj, Object obj2) {
        return comparator.compare(obj, obj2);
    }

    @Override // java.util.NavigableSet
    public KeEzd6Yp descendingSet() {
        KeEzd6Yp keEzd6Yp = this.descendingSet;
        if (keEzd6Yp != null) {
            return keEzd6Yp;
        }
        KeEzd6Yp keEzd6YpCreateDescendingSet = createDescendingSet();
        this.descendingSet = keEzd6YpCreateDescendingSet;
        keEzd6YpCreateDescendingSet.descendingSet = this;
        return keEzd6YpCreateDescendingSet;
    }

    public static <E extends Comparable<? super E>> KeEzd6Yp of(E e10, E e11) {
        return construct(TYys0Y.natural(), 2, e10, e11);
    }

    @Override // java.util.NavigableSet, java.util.SortedSet
    public KeEzd6Yp headSet(Object obj) {
        return headSet(obj, false);
    }

    @Override // java.util.NavigableSet, java.util.SortedSet
    public KeEzd6Yp subSet(Object obj, Object obj2) {
        return subSet(obj, true, obj2, false);
    }

    @Override // java.util.NavigableSet, java.util.SortedSet
    public KeEzd6Yp tailSet(Object obj) {
        return tailSet(obj, true);
    }

    public static <E> KeEzd6Yp copyOf(Collection<? extends E> collection) {
        return copyOf((Comparator) TYys0Y.natural(), (Collection) collection);
    }

    public static <E extends Comparable<? super E>> KeEzd6Yp of(E e10, E e11, E e12) {
        return construct(TYys0Y.natural(), 3, e10, e11, e12);
    }

    @Override // java.util.NavigableSet
    public KeEzd6Yp headSet(Object obj, boolean z10) {
        return headSetImpl(com.google.common.base.O5Z56VT6.uYRSwDm(obj), z10);
    }

    @Override // java.util.NavigableSet
    public KeEzd6Yp subSet(Object obj, boolean z10, Object obj2, boolean z11) {
        com.google.common.base.O5Z56VT6.uYRSwDm(obj);
        com.google.common.base.O5Z56VT6.uYRSwDm(obj2);
        com.google.common.base.O5Z56VT6.zDWsfFRp(this.comparator.compare(obj, obj2) <= 0);
        return subSetImpl(obj, z10, obj2, z11);
    }

    @Override // java.util.NavigableSet
    public KeEzd6Yp tailSet(Object obj, boolean z10) {
        return tailSetImpl(com.google.common.base.O5Z56VT6.uYRSwDm(obj), z10);
    }

    public static <E extends Comparable<? super E>> KeEzd6Yp of(E e10, E e11, E e12, E e13) {
        return construct(TYys0Y.natural(), 4, e10, e11, e12, e13);
    }

    public static <E> KeEzd6Yp copyOf(Iterator<? extends E> it2) {
        return copyOf(TYys0Y.natural(), it2);
    }

    public static <E extends Comparable<? super E>> KeEzd6Yp of(E e10, E e11, E e12, E e13, E e14) {
        return construct(TYys0Y.natural(), 5, e10, e11, e12, e13, e14);
    }

    public static <E extends Comparable<? super E>> KeEzd6Yp of(E e10, E e11, E e12, E e13, E e14, E e15, E... eArr) {
        int length = eArr.length + 6;
        Comparable[] comparableArr = new Comparable[length];
        comparableArr[0] = e10;
        comparableArr[1] = e11;
        comparableArr[2] = e12;
        comparableArr[3] = e13;
        comparableArr[4] = e14;
        comparableArr[5] = e15;
        System.arraycopy(eArr, 0, comparableArr, 6, eArr.length);
        return construct(TYys0Y.natural(), length, comparableArr);
    }

    public static <E> KeEzd6Yp copyOf(Comparator<? super E> comparator, Iterator<? extends E> it2) {
        return new MY3jR(comparator).uTIfLNK0(it2).ivfTYNl();
    }

    public static <E> KeEzd6Yp copyOf(Comparator<? super E> comparator, Iterable<? extends E> iterable) {
        com.google.common.base.O5Z56VT6.uYRSwDm(comparator);
        if (LuF0Mbnr.aXYSYCVY(comparator, iterable) && (iterable instanceof KeEzd6Yp)) {
            KeEzd6Yp keEzd6Yp = (KeEzd6Yp) iterable;
            if (!keEzd6Yp.isPartialView()) {
                return keEzd6Yp;
            }
        }
        Object[] objArrUYRSwDm = JnxaAci.uYRSwDm(iterable);
        return construct(comparator, objArrUYRSwDm.length, objArrUYRSwDm);
    }

    public static <E> KeEzd6Yp copyOf(Comparator<? super E> comparator, Collection<? extends E> collection) {
        return copyOf((Comparator) comparator, (Iterable) collection);
    }

    @Deprecated
    public static <E> KeEzd6Yp of(E e10) {
        throw new UnsupportedOperationException();
    }

    @Deprecated
    public static <Z> KeEzd6Yp copyOf(Z[] zArr) {
        throw new UnsupportedOperationException();
    }

    @Deprecated
    public static <E> KeEzd6Yp of(E e10, E e11) {
        throw new UnsupportedOperationException();
    }

    @Deprecated
    public static <E> KeEzd6Yp of(E e10, E e11, E e12) {
        throw new UnsupportedOperationException();
    }

    @Deprecated
    public static <E> KeEzd6Yp of(E e10, E e11, E e12, E e13) {
        throw new UnsupportedOperationException();
    }

    @Deprecated
    public static <E> KeEzd6Yp of(E e10, E e11, E e12, E e13, E e14) {
        throw new UnsupportedOperationException();
    }

    @Deprecated
    public static <E> KeEzd6Yp of(E e10, E e11, E e12, E e13, E e14, E e15, E... eArr) {
        throw new UnsupportedOperationException();
    }
}
