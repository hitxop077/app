package com.google.common.collect;

import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.io.Serializable;
import java.util.Arrays;
import java.util.Collection;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.RandomAccess;
import java.util.stream.Collector;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public abstract class UhFXwfhx extends Wl27nX2 implements List, RandomAccess {
    private static final XlD7V EMPTY_ITR = new AAnYcst(Mxizm49z.EMPTY, 0);
    private static final long serialVersionUID = -889275714;

    /* JADX INFO: compiled from: Obfuscated */
    public static class AAnYcst extends com.google.common.collect.MY3jR {
        public final UhFXwfhx gmzPK;

        public AAnYcst(UhFXwfhx uhFXwfhx, int i10) {
            super(uhFXwfhx.size(), i10);
            this.gmzPK = uhFXwfhx;
        }

        @Override // com.google.common.collect.MY3jR
        public Object eszJ2B0a(int i10) {
            return this.gmzPK.get(i10);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes8.dex */
    public static class LNd998w implements Serializable {
        private static final long serialVersionUID = 0;
        final Object[] elements;

        public LNd998w(Object[] objArr) {
            this.elements = objArr;
        }

        public Object readResolve() {
            return UhFXwfhx.copyOf(this.elements);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR extends Wl27nX2.MY3jR {
        public MY3jR() {
            this(4);
        }

        public MY3jR mTWLV(MY3jR mY3jR) {
            oZ7qYn(mY3jR.eszJ2B0a, mY3jR.aXYSYCVY);
            return this;
        }

        public MY3jR q1ORKN(Iterable iterable) {
            super.eLbhX59K(iterable);
            return this;
        }

        public MY3jR qLLw0g(Object... objArr) {
            super.aXYSYCVY(objArr);
            return this;
        }

        public MY3jR uTIfLNK0(Iterator it2) {
            super.zDWsfFRp(it2);
            return this;
        }

        @Override // com.google.common.collect.Wl27nX2.AAnYcst
        /* JADX INFO: renamed from: uYRSwDm, reason: merged with bridge method [inline-methods] */
        public UhFXwfhx ivfTYNl() {
            this.eLbhX59K = true;
            return UhFXwfhx.asImmutableList(this.eszJ2B0a, this.aXYSYCVY);
        }

        public UhFXwfhx yxejkub(Comparator comparator) {
            this.eLbhX59K = true;
            Arrays.sort(this.eszJ2B0a, 0, this.aXYSYCVY, comparator);
            return UhFXwfhx.asImmutableList(this.eszJ2B0a, this.aXYSYCVY);
        }

        @Override // com.google.common.collect.Wl27nX2.AAnYcst
        /* JADX INFO: renamed from: zPJpxWz, reason: merged with bridge method [inline-methods] */
        public MY3jR eszJ2B0a(Object obj) {
            super.dUI84(obj);
            return this;
        }

        public MY3jR(int i10) {
            super(i10);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes8.dex */
    public class N1vNRFSd extends UhFXwfhx {
        final transient int length;
        final transient int offset;

        public N1vNRFSd(int i10, int i11) {
            this.offset = i10;
            this.length = i11;
        }

        @Override // java.util.List
        public Object get(int i10) {
            com.google.common.base.O5Z56VT6.q1ORKN(i10, this.length);
            return UhFXwfhx.this.get(i10 + this.offset);
        }

        @Override // com.google.common.collect.Wl27nX2
        public Object[] internalArray() {
            return UhFXwfhx.this.internalArray();
        }

        @Override // com.google.common.collect.Wl27nX2
        public int internalArrayEnd() {
            return UhFXwfhx.this.internalArrayStart() + this.offset + this.length;
        }

        @Override // com.google.common.collect.Wl27nX2
        public int internalArrayStart() {
            return UhFXwfhx.this.internalArrayStart() + this.offset;
        }

        @Override // com.google.common.collect.Wl27nX2
        public boolean isPartialView() {
            return true;
        }

        @Override // com.google.common.collect.UhFXwfhx, com.google.common.collect.Wl27nX2, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
        public /* bridge */ /* synthetic */ Iterator iterator() {
            return super.iterator();
        }

        @Override // com.google.common.collect.UhFXwfhx, java.util.List
        public /* bridge */ /* synthetic */ ListIterator listIterator() {
            return super.listIterator();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        public int size() {
            return this.length;
        }

        @Override // com.google.common.collect.UhFXwfhx, com.google.common.collect.Wl27nX2
        public Object writeReplace() {
            return super.writeReplace();
        }

        @Override // com.google.common.collect.UhFXwfhx, java.util.List
        public /* bridge */ /* synthetic */ ListIterator listIterator(int i10) {
            return super.listIterator(i10);
        }

        @Override // com.google.common.collect.UhFXwfhx, java.util.List
        public UhFXwfhx subList(int i10, int i11) {
            com.google.common.base.O5Z56VT6.jAM6dcNA(i10, i11, this.length);
            UhFXwfhx uhFXwfhx = UhFXwfhx.this;
            int i12 = this.offset;
            return uhFXwfhx.subList(i10 + i12, i11 + i12);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes8.dex */
    public static class RFQ3AA8 extends UhFXwfhx {
        private final transient UhFXwfhx forwardList;

        public RFQ3AA8(UhFXwfhx uhFXwfhx) {
            this.forwardList = uhFXwfhx;
        }

        private int reverseIndex(int i10) {
            return (size() - 1) - i10;
        }

        private int reversePosition(int i10) {
            return size() - i10;
        }

        @Override // com.google.common.collect.UhFXwfhx, com.google.common.collect.Wl27nX2, java.util.AbstractCollection, java.util.Collection, com.google.common.collect.QwG7ExJ
        public boolean contains(Object obj) {
            return this.forwardList.contains(obj);
        }

        @Override // java.util.List
        public Object get(int i10) {
            com.google.common.base.O5Z56VT6.q1ORKN(i10, size());
            return this.forwardList.get(reverseIndex(i10));
        }

        @Override // com.google.common.collect.UhFXwfhx, java.util.List
        public int indexOf(Object obj) {
            int iLastIndexOf = this.forwardList.lastIndexOf(obj);
            if (iLastIndexOf >= 0) {
                return reverseIndex(iLastIndexOf);
            }
            return -1;
        }

        @Override // com.google.common.collect.Wl27nX2
        public boolean isPartialView() {
            return this.forwardList.isPartialView();
        }

        @Override // com.google.common.collect.UhFXwfhx, com.google.common.collect.Wl27nX2, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
        public /* bridge */ /* synthetic */ Iterator iterator() {
            return super.iterator();
        }

        @Override // com.google.common.collect.UhFXwfhx, java.util.List
        public int lastIndexOf(Object obj) {
            int iIndexOf = this.forwardList.indexOf(obj);
            if (iIndexOf >= 0) {
                return reverseIndex(iIndexOf);
            }
            return -1;
        }

        @Override // com.google.common.collect.UhFXwfhx, java.util.List
        public /* bridge */ /* synthetic */ ListIterator listIterator() {
            return super.listIterator();
        }

        @Override // com.google.common.collect.UhFXwfhx
        public UhFXwfhx reverse() {
            return this.forwardList;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        public int size() {
            return this.forwardList.size();
        }

        @Override // com.google.common.collect.UhFXwfhx, com.google.common.collect.Wl27nX2
        public Object writeReplace() {
            return super.writeReplace();
        }

        @Override // com.google.common.collect.UhFXwfhx, java.util.List
        public /* bridge */ /* synthetic */ ListIterator listIterator(int i10) {
            return super.listIterator(i10);
        }

        @Override // com.google.common.collect.UhFXwfhx, java.util.List
        public UhFXwfhx subList(int i10, int i11) {
            com.google.common.base.O5Z56VT6.jAM6dcNA(i10, i11, size());
            return this.forwardList.subList(reversePosition(i11), reversePosition(i10)).reverse();
        }
    }

    public static <E> UhFXwfhx asImmutableList(Object[] objArr) {
        return asImmutableList(objArr, objArr.length);
    }

    public static <E> MY3jR builder() {
        return new MY3jR();
    }

    public static <E> MY3jR builderWithExpectedSize(int i10) {
        Wg91SLQ.aXYSYCVY(i10, "expectedSize");
        return new MY3jR(i10);
    }

    private static <E> UhFXwfhx construct(Object... objArr) {
        return asImmutableList(JmDWKvbs.aXYSYCVY(objArr));
    }

    public static <E> UhFXwfhx copyOf(Iterable<? extends E> iterable) {
        com.google.common.base.O5Z56VT6.uYRSwDm(iterable);
        return iterable instanceof Collection ? copyOf((Collection) iterable) : copyOf(iterable.iterator());
    }

    public static <E> UhFXwfhx of() {
        return Mxizm49z.EMPTY;
    }

    private void readObject(ObjectInputStream objectInputStream) throws InvalidObjectException {
        throw new InvalidObjectException("Use SerializedForm");
    }

    public static <E extends Comparable<? super E>> UhFXwfhx sortedCopyOf(Iterable<? extends E> iterable) {
        Comparable[] comparableArr = (Comparable[]) JnxaAci.yxejkub(iterable, new Comparable[0]);
        JmDWKvbs.aXYSYCVY(comparableArr);
        Arrays.sort(comparableArr);
        return asImmutableList(comparableArr);
    }

    public static <E> Collector<E, ?, UhFXwfhx> toImmutableList() {
        return AjKBk.oyaOvpOs();
    }

    @Override // java.util.List
    @Deprecated
    public final void add(int i10, Object obj) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.List
    @Deprecated
    public final boolean addAll(int i10, Collection<Object> collection) {
        throw new UnsupportedOperationException();
    }

    @Override // com.google.common.collect.Wl27nX2, java.util.AbstractCollection, java.util.Collection, com.google.common.collect.QwG7ExJ
    public boolean contains(Object obj) {
        return indexOf(obj) >= 0;
    }

    @Override // com.google.common.collect.Wl27nX2
    public int copyIntoArray(Object[] objArr, int i10) {
        int size = size();
        for (int i11 = 0; i11 < size; i11++) {
            objArr[i10 + i11] = get(i11);
        }
        return i10 + size;
    }

    @Override // java.util.Collection, java.util.List
    public boolean equals(Object obj) {
        return XVd5q.eLbhX59K(this, obj);
    }

    @Override // java.util.Collection, java.util.List
    public int hashCode() {
        int size = size();
        int i10 = 1;
        for (int i11 = 0; i11 < size; i11++) {
            i10 = ~(~((i10 * 31) + get(i11).hashCode()));
        }
        return i10;
    }

    @Override // java.util.List
    public int indexOf(Object obj) {
        if (obj == null) {
            return -1;
        }
        return XVd5q.zDWsfFRp(this, obj);
    }

    @Override // java.util.List
    public int lastIndexOf(Object obj) {
        if (obj == null) {
            return -1;
        }
        return XVd5q.osx7Pl0E(this, obj);
    }

    @Override // java.util.List
    @Deprecated
    public final Object remove(int i10) {
        throw new UnsupportedOperationException();
    }

    public UhFXwfhx reverse() {
        return size() <= 1 ? this : new RFQ3AA8(this);
    }

    @Override // java.util.List
    @Deprecated
    public final Object set(int i10, Object obj) {
        throw new UnsupportedOperationException();
    }

    public UhFXwfhx subListUnchecked(int i10, int i11) {
        return new N1vNRFSd(i10, i11 - i10);
    }

    @Override // com.google.common.collect.Wl27nX2
    public Object writeReplace() {
        return new LNd998w(toArray());
    }

    public static <E> UhFXwfhx asImmutableList(Object[] objArr, int i10) {
        return i10 == 0 ? of() : new Mxizm49z(objArr, i10);
    }

    public static <E> UhFXwfhx of(E e10) {
        return construct(e10);
    }

    @Override // com.google.common.collect.Wl27nX2, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
    public Acgsei iterator() {
        return listIterator();
    }

    @Override // java.util.List
    public UhFXwfhx subList(int i10, int i11) {
        com.google.common.base.O5Z56VT6.jAM6dcNA(i10, i11, size());
        int i12 = i11 - i10;
        if (i12 == size()) {
            return this;
        }
        return i12 == 0 ? of() : subListUnchecked(i10, i11);
    }

    public static <E> UhFXwfhx of(E e10, E e11) {
        return construct(e10, e11);
    }

    @Override // java.util.List
    public XlD7V listIterator() {
        return listIterator(0);
    }

    public static <E> UhFXwfhx of(E e10, E e11, E e12) {
        return construct(e10, e11, e12);
    }

    @Override // java.util.List
    public XlD7V listIterator(int i10) {
        com.google.common.base.O5Z56VT6.mTWLV(i10, size());
        if (isEmpty()) {
            return EMPTY_ITR;
        }
        return new AAnYcst(this, i10);
    }

    public static <E> UhFXwfhx copyOf(Collection<? extends E> collection) {
        if (collection instanceof Wl27nX2) {
            UhFXwfhx uhFXwfhxAsList = ((Wl27nX2) collection).asList();
            return uhFXwfhxAsList.isPartialView() ? asImmutableList(uhFXwfhxAsList.toArray()) : uhFXwfhxAsList;
        }
        return construct(collection.toArray());
    }

    public static <E> UhFXwfhx of(E e10, E e11, E e12, E e13) {
        return construct(e10, e11, e12, e13);
    }

    public static <E> UhFXwfhx sortedCopyOf(Comparator<? super E> comparator, Iterable<? extends E> iterable) {
        com.google.common.base.O5Z56VT6.uYRSwDm(comparator);
        Object[] objArrUYRSwDm = JnxaAci.uYRSwDm(iterable);
        JmDWKvbs.aXYSYCVY(objArrUYRSwDm);
        Arrays.sort(objArrUYRSwDm, comparator);
        return asImmutableList(objArrUYRSwDm);
    }

    public static <E> UhFXwfhx of(E e10, E e11, E e12, E e13, E e14) {
        return construct(e10, e11, e12, e13, e14);
    }

    public static <E> UhFXwfhx of(E e10, E e11, E e12, E e13, E e14, E e15) {
        return construct(e10, e11, e12, e13, e14, e15);
    }

    public static <E> UhFXwfhx of(E e10, E e11, E e12, E e13, E e14, E e15, E e16) {
        return construct(e10, e11, e12, e13, e14, e15, e16);
    }

    public static <E> UhFXwfhx copyOf(Iterator<? extends E> it2) {
        if (!it2.hasNext()) {
            return of();
        }
        E next = it2.next();
        if (!it2.hasNext()) {
            return of((Object) next);
        }
        return new MY3jR().eszJ2B0a(next).uTIfLNK0(it2).ivfTYNl();
    }

    public static <E> UhFXwfhx of(E e10, E e11, E e12, E e13, E e14, E e15, E e16, E e17) {
        return construct(e10, e11, e12, e13, e14, e15, e16, e17);
    }

    public static <E> UhFXwfhx of(E e10, E e11, E e12, E e13, E e14, E e15, E e16, E e17, E e18) {
        return construct(e10, e11, e12, e13, e14, e15, e16, e17, e18);
    }

    public static <E> UhFXwfhx of(E e10, E e11, E e12, E e13, E e14, E e15, E e16, E e17, E e18, E e19) {
        return construct(e10, e11, e12, e13, e14, e15, e16, e17, e18, e19);
    }

    public static <E> UhFXwfhx of(E e10, E e11, E e12, E e13, E e14, E e15, E e16, E e17, E e18, E e19, E e20) {
        return construct(e10, e11, e12, e13, e14, e15, e16, e17, e18, e19, e20);
    }

    @SafeVarargs
    public static <E> UhFXwfhx of(E e10, E e11, E e12, E e13, E e14, E e15, E e16, E e17, E e18, E e19, E e20, E e21, E... eArr) {
        com.google.common.base.O5Z56VT6.ivfTYNl(eArr.length <= 2147483635, "the total number of elements must fit in an int");
        Object[] objArr = new Object[eArr.length + 12];
        objArr[0] = e10;
        objArr[1] = e11;
        objArr[2] = e12;
        objArr[3] = e13;
        objArr[4] = e14;
        objArr[5] = e15;
        objArr[6] = e16;
        objArr[7] = e17;
        objArr[8] = e18;
        objArr[9] = e19;
        objArr[10] = e20;
        objArr[11] = e21;
        System.arraycopy(eArr, 0, objArr, 12, eArr.length);
        return construct(objArr);
    }

    public static <E> UhFXwfhx copyOf(E[] eArr) {
        if (eArr.length == 0) {
            return of();
        }
        return construct((Object[]) eArr.clone());
    }

    @Override // com.google.common.collect.Wl27nX2
    @Deprecated
    public final UhFXwfhx asList() {
        return this;
    }
}
