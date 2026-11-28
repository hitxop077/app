package com.google.common.collect;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ConcurrentMap;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public abstract class TYys0Y implements Comparator {
    static final int LEFT_IS_GREATER = 1;
    static final int RIGHT_IS_GREATER = -1;

    /* JADX INFO: compiled from: Obfuscated */
    public static class AAnYcst {
        public static final TYys0Y eszJ2B0a = new MY3jR();
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static class MY3jR extends TYys0Y {
        public final AtomicInteger njNibPNp = new AtomicInteger(0);
        public final ConcurrentMap vo5p9AUA = LoLNhIF.oZ7qYn(new FgkUs1()).rjljd6i();

        public int aXYSYCVY(Object obj) {
            return System.identityHashCode(obj);
        }

        @Override // com.google.common.collect.TYys0Y, java.util.Comparator
        public int compare(Object obj, Object obj2) {
            if (obj == obj2) {
                return 0;
            }
            if (obj == null) {
                return -1;
            }
            if (obj2 == null) {
                return 1;
            }
            int iAXYSYCVY = aXYSYCVY(obj);
            int iAXYSYCVY2 = aXYSYCVY(obj2);
            if (iAXYSYCVY != iAXYSYCVY2) {
                return iAXYSYCVY < iAXYSYCVY2 ? -1 : 1;
            }
            int iCompareTo = eszJ2B0a(obj).compareTo(eszJ2B0a(obj2));
            if (iCompareTo != 0) {
                return iCompareTo;
            }
            throw new AssertionError();
        }

        public final Integer eszJ2B0a(Object obj) {
            Integer numValueOf = (Integer) this.vo5p9AUA.get(obj);
            if (numValueOf == null) {
                numValueOf = Integer.valueOf(this.njNibPNp.getAndIncrement());
                Integer num = (Integer) this.vo5p9AUA.putIfAbsent(obj, numValueOf);
                if (num != null) {
                    return num;
                }
            }
            return numValueOf;
        }

        public String toString() {
            return "Ordering.arbitrary()";
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static class RFQ3AA8 extends ClassCastException {
        private static final long serialVersionUID = 0;
        final Object value;

        public RFQ3AA8(Object obj) {
            super("Cannot compare value: " + obj);
            this.value = obj;
        }
    }

    public static TYys0Y allEqual() {
        return VVpVRy.INSTANCE;
    }

    public static TYys0Y arbitrary() {
        return AAnYcst.eszJ2B0a;
    }

    public static <T> TYys0Y explicit(List<T> list) {
        return new GJpNs6(list);
    }

    public static <T> TYys0Y from(Comparator<T> comparator) {
        return comparator instanceof TYys0Y ? (TYys0Y) comparator : new LzHtV(comparator);
    }

    public static <C extends Comparable> TYys0Y natural() {
        return Pjwub.INSTANCE;
    }

    public static TYys0Y usingToString() {
        return Xz7dCg.INSTANCE;
    }

    @Deprecated
    public int binarySearch(List<Object> list, Object obj) {
        return Collections.binarySearch(list, obj, this);
    }

    @Override // java.util.Comparator
    public abstract int compare(Object obj, Object obj2);

    public <U> TYys0Y compound(Comparator<? super U> comparator) {
        return new CpUzy(this, (Comparator) com.google.common.base.O5Z56VT6.uYRSwDm(comparator));
    }

    public <E> List<E> greatestOf(Iterable<E> iterable, int i10) {
        return reverse().leastOf(iterable, i10);
    }

    public <E> UhFXwfhx immutableSortedCopy(Iterable<E> iterable) {
        return UhFXwfhx.sortedCopyOf(this, iterable);
    }

    public boolean isOrdered(Iterable<Object> iterable) {
        Iterator<Object> it2 = iterable.iterator();
        if (!it2.hasNext()) {
            return true;
        }
        Object next = it2.next();
        while (it2.hasNext()) {
            Object next2 = it2.next();
            if (compare(next, next2) > 0) {
                return false;
            }
            next = next2;
        }
        return true;
    }

    public boolean isStrictlyOrdered(Iterable<Object> iterable) {
        Iterator<Object> it2 = iterable.iterator();
        if (!it2.hasNext()) {
            return true;
        }
        Object next = it2.next();
        while (it2.hasNext()) {
            Object next2 = it2.next();
            if (compare(next, next2) >= 0) {
                return false;
            }
            next = next2;
        }
        return true;
    }

    public <E> List<E> leastOf(Iterable<E> iterable, int i10) {
        if (iterable instanceof Collection) {
            Collection collection = (Collection) iterable;
            if (collection.size() <= ((long) i10) * 2) {
                Object[] array = collection.toArray();
                Arrays.sort(array, this);
                if (array.length > i10) {
                    array = Arrays.copyOf(array, i10);
                }
                return Collections.unmodifiableList(Arrays.asList(array));
            }
        }
        return leastOf(iterable.iterator(), i10);
    }

    public <S> TYys0Y lexicographical() {
        return new O4Wup9pT(this);
    }

    public <E> E max(Iterator<E> it2) {
        E next = it2.next();
        while (it2.hasNext()) {
            next = (E) max(next, it2.next());
        }
        return next;
    }

    public <E> E min(Iterator<E> it2) {
        E next = it2.next();
        while (it2.hasNext()) {
            next = (E) min(next, it2.next());
        }
        return next;
    }

    public <S> TYys0Y nullsFirst() {
        return new Uax1Qkb(this);
    }

    public <S> TYys0Y nullsLast() {
        return new WEiZIW(this);
    }

    public <T2> TYys0Y onKeys() {
        return onResultOf(IWF8xU2q.dUI84());
    }

    public <F> TYys0Y onResultOf(com.google.common.base.GU39Hcg gU39Hcg) {
        return new VI3TfJlk(gU39Hcg, this);
    }

    public <S> TYys0Y reverse() {
        return new WK4bFH(this);
    }

    public <E> List<E> sortedCopy(Iterable<E> iterable) {
        Object[] objArrUYRSwDm = JnxaAci.uYRSwDm(iterable);
        Arrays.sort(objArrUYRSwDm, this);
        return XVd5q.rjljd6i(Arrays.asList(objArrUYRSwDm));
    }

    public static <T> TYys0Y compound(Iterable<? extends Comparator<? super T>> iterable) {
        return new CpUzy(iterable);
    }

    public static <T> TYys0Y explicit(T t10, T... tArr) {
        return explicit(XVd5q.eszJ2B0a(t10, tArr));
    }

    public <E> List<E> greatestOf(Iterator<E> it2, int i10) {
        return reverse().leastOf(it2, i10);
    }

    @Deprecated
    public static <T> TYys0Y from(TYys0Y tYys0Y) {
        return (TYys0Y) com.google.common.base.O5Z56VT6.uYRSwDm(tYys0Y);
    }

    public <E> E max(Iterable<E> iterable) {
        return (E) max(iterable.iterator());
    }

    public <E> E min(Iterable<E> iterable) {
        return (E) min(iterable.iterator());
    }

    public <E> E max(E e10, E e11) {
        return compare(e10, e11) >= 0 ? e10 : e11;
    }

    public <E> E min(E e10, E e11) {
        return compare(e10, e11) <= 0 ? e10 : e11;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public <E> E max(E e10, E e11, E e12, E... eArr) {
        E e13 = (E) max(max(e10, e11), e12);
        for (E e14 : eArr) {
            e13 = (E) max(e13, e14);
        }
        return e13;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public <E> E min(E e10, E e11, E e12, E... eArr) {
        E e13 = (E) min(min(e10, e11), e12);
        for (E e14 : eArr) {
            e13 = (E) min(e13, e14);
        }
        return e13;
    }

    public <E> List<E> leastOf(Iterator<E> it2, int i10) {
        com.google.common.base.O5Z56VT6.uYRSwDm(it2);
        Wg91SLQ.aXYSYCVY(i10, "k");
        if (i10 == 0 || !it2.hasNext()) {
            return Collections.EMPTY_LIST;
        }
        if (i10 >= 1073741823) {
            ArrayList arrayListZPJpxWz = XVd5q.zPJpxWz(it2);
            Collections.sort(arrayListZPJpxWz, this);
            if (arrayListZPJpxWz.size() > i10) {
                arrayListZPJpxWz.subList(i10, arrayListZPJpxWz.size()).clear();
            }
            arrayListZPJpxWz.trimToSize();
            return Collections.unmodifiableList(arrayListZPJpxWz);
        }
        Rdh1Vb rdh1VbEszJ2B0a = Rdh1Vb.eszJ2B0a(i10, this);
        rdh1VbEszJ2B0a.eLbhX59K(it2);
        return rdh1VbEszJ2B0a.osx7Pl0E();
    }
}
