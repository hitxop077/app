package com.google.common.collect;

import java.io.Serializable;
import java.util.AbstractList;
import java.util.AbstractSequentialList;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.RandomAccess;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public abstract class XVd5q {

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes8.dex */
    public static class AAnYcst extends AbstractList implements RandomAccess, Serializable {
        private static final long serialVersionUID = 0;
        final List<Object> fromList;
        final com.google.common.base.GU39Hcg function;

        /* JADX INFO: compiled from: Obfuscated */
        public class MY3jR extends NkLCk {
            public MY3jR(ListIterator listIterator) {
                super(listIterator);
            }

            @Override // com.google.common.collect.JYfojWs
            public Object eszJ2B0a(Object obj) {
                return AAnYcst.this.function.apply(obj);
            }
        }

        public AAnYcst(List<Object> list, com.google.common.base.GU39Hcg gU39Hcg) {
            this.fromList = (List) com.google.common.base.O5Z56VT6.uYRSwDm(list);
            this.function = (com.google.common.base.GU39Hcg) com.google.common.base.O5Z56VT6.uYRSwDm(gU39Hcg);
        }

        @Override // java.util.AbstractList, java.util.List
        public Object get(int i10) {
            return this.function.apply(this.fromList.get(i10));
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        public boolean isEmpty() {
            return this.fromList.isEmpty();
        }

        @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.List
        public Iterator<Object> iterator() {
            return listIterator();
        }

        @Override // java.util.AbstractList, java.util.List
        public ListIterator<Object> listIterator(int i10) {
            return new MY3jR(this.fromList.listIterator(i10));
        }

        @Override // java.util.AbstractList, java.util.List
        public Object remove(int i10) {
            return this.function.apply(this.fromList.remove(i10));
        }

        @Override // java.util.AbstractList
        public void removeRange(int i10, int i11) {
            this.fromList.subList(i10, i11).clear();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        public int size() {
            return this.fromList.size();
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes8.dex */
    public static class MY3jR extends AbstractList implements Serializable, RandomAccess {
        private static final long serialVersionUID = 0;
        final Object first;
        final Object[] rest;

        public MY3jR(Object obj, Object[] objArr) {
            this.first = obj;
            this.rest = (Object[]) com.google.common.base.O5Z56VT6.uYRSwDm(objArr);
        }

        @Override // java.util.AbstractList, java.util.List
        public Object get(int i10) {
            com.google.common.base.O5Z56VT6.q1ORKN(i10, size());
            return i10 == 0 ? this.first : this.rest[i10 - 1];
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        public int size() {
            return lv5gyuq.MY3jR.osx7Pl0E(this.rest.length, 1);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes8.dex */
    public static class RFQ3AA8 extends AbstractSequentialList implements Serializable {
        private static final long serialVersionUID = 0;
        final List<Object> fromList;
        final com.google.common.base.GU39Hcg function;

        /* JADX INFO: compiled from: Obfuscated */
        public class MY3jR extends NkLCk {
            public MY3jR(ListIterator listIterator) {
                super(listIterator);
            }

            @Override // com.google.common.collect.JYfojWs
            public Object eszJ2B0a(Object obj) {
                return RFQ3AA8.this.function.apply(obj);
            }
        }

        public RFQ3AA8(List<Object> list, com.google.common.base.GU39Hcg gU39Hcg) {
            this.fromList = (List) com.google.common.base.O5Z56VT6.uYRSwDm(list);
            this.function = (com.google.common.base.GU39Hcg) com.google.common.base.O5Z56VT6.uYRSwDm(gU39Hcg);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        public boolean isEmpty() {
            return this.fromList.isEmpty();
        }

        @Override // java.util.AbstractSequentialList, java.util.AbstractList, java.util.List
        public ListIterator<Object> listIterator(int i10) {
            return new MY3jR(this.fromList.listIterator(i10));
        }

        @Override // java.util.AbstractList
        public void removeRange(int i10, int i11) {
            this.fromList.subList(i10, i11).clear();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        public int size() {
            return this.fromList.size();
        }
    }

    public static int aXYSYCVY(int i10) {
        Wg91SLQ.aXYSYCVY(i10, "arraySize");
        return com.google.common.primitives.LNd998w.rjljd6i(((long) i10) + 5 + ((long) (i10 / 10)));
    }

    public static int dUI84(List list, Object obj) {
        if (obj == null) {
            for (int size = list.size() - 1; size >= 0; size--) {
                if (list.get(size) == null) {
                    return size;
                }
            }
            return -1;
        }
        for (int size2 = list.size() - 1; size2 >= 0; size2--) {
            if (obj.equals(list.get(size2))) {
                return size2;
            }
        }
        return -1;
    }

    public static boolean eLbhX59K(List list, Object obj) {
        if (obj == com.google.common.base.O5Z56VT6.uYRSwDm(list)) {
            return true;
        }
        if (!(obj instanceof List)) {
            return false;
        }
        List list2 = (List) obj;
        int size = list.size();
        if (size != list2.size()) {
            return false;
        }
        if (!(list instanceof RandomAccess) || !(list2 instanceof RandomAccess)) {
            return DfHk7.osx7Pl0E(list.iterator(), list2.iterator());
        }
        for (int i10 = 0; i10 < size; i10++) {
            if (!com.google.common.base.VVpVRy.eszJ2B0a(list.get(i10), list2.get(i10))) {
                return false;
            }
        }
        return true;
    }

    public static List eszJ2B0a(Object obj, Object[] objArr) {
        return new MY3jR(obj, objArr);
    }

    public static int ivfTYNl(List list, Object obj) {
        int size = list.size();
        int i10 = 0;
        if (obj == null) {
            while (i10 < size) {
                if (list.get(i10) == null) {
                    return i10;
                }
                i10++;
            }
            return -1;
        }
        while (i10 < size) {
            if (obj.equals(list.get(i10))) {
                return i10;
            }
            i10++;
        }
        return -1;
    }

    public static ArrayList oZ7qYn() {
        return new ArrayList();
    }

    public static int osx7Pl0E(List list, Object obj) {
        if (list instanceof RandomAccess) {
            return dUI84(list, obj);
        }
        ListIterator listIterator = list.listIterator(list.size());
        while (listIterator.hasPrevious()) {
            if (com.google.common.base.VVpVRy.eszJ2B0a(obj, listIterator.previous())) {
                return listIterator.nextIndex();
            }
        }
        return -1;
    }

    public static List q1ORKN(List list, com.google.common.base.GU39Hcg gU39Hcg) {
        return list instanceof RandomAccess ? new AAnYcst(list, gU39Hcg) : new RFQ3AA8(list, gU39Hcg);
    }

    public static ArrayList qLLw0g(Object... objArr) {
        com.google.common.base.O5Z56VT6.uYRSwDm(objArr);
        ArrayList arrayList = new ArrayList(aXYSYCVY(objArr.length));
        Collections.addAll(arrayList, objArr);
        return arrayList;
    }

    public static ArrayList rjljd6i(Iterable iterable) {
        com.google.common.base.O5Z56VT6.uYRSwDm(iterable);
        return iterable instanceof Collection ? new ArrayList((Collection) iterable) : zPJpxWz(iterable.iterator());
    }

    public static int zDWsfFRp(List list, Object obj) {
        if (list instanceof RandomAccess) {
            return ivfTYNl(list, obj);
        }
        ListIterator listIterator = list.listIterator();
        while (listIterator.hasNext()) {
            if (com.google.common.base.VVpVRy.eszJ2B0a(obj, listIterator.next())) {
                return listIterator.previousIndex();
            }
        }
        return -1;
    }

    public static ArrayList zPJpxWz(Iterator it2) {
        ArrayList arrayListOZ7qYn = oZ7qYn();
        DfHk7.eszJ2B0a(arrayListOZ7qYn, it2);
        return arrayListOZ7qYn;
    }
}
