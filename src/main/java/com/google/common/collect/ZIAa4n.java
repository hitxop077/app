package com.google.common.collect;

import java.util.AbstractCollection;
import java.util.Collection;
import java.util.Iterator;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public abstract class ZIAa4n {

    /* JADX INFO: compiled from: Obfuscated */
    public static class MY3jR extends AbstractCollection {
        public final Collection njNibPNp;
        public final com.google.common.base.AXWzg4r vo5p9AUA;

        public MY3jR(Collection collection, com.google.common.base.AXWzg4r aXWzg4r) {
            this.njNibPNp = collection;
            this.vo5p9AUA = aXWzg4r;
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public boolean add(Object obj) {
            com.google.common.base.O5Z56VT6.zDWsfFRp(this.vo5p9AUA.apply(obj));
            return this.njNibPNp.add(obj);
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public boolean addAll(Collection collection) {
            Iterator it2 = collection.iterator();
            while (it2.hasNext()) {
                com.google.common.base.O5Z56VT6.zDWsfFRp(this.vo5p9AUA.apply(it2.next()));
            }
            return this.njNibPNp.addAll(collection);
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public void clear() {
            JnxaAci.qLLw0g(this.njNibPNp, this.vo5p9AUA);
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public boolean contains(Object obj) {
            if (ZIAa4n.eLbhX59K(this.njNibPNp, obj)) {
                return this.vo5p9AUA.apply(obj);
            }
            return false;
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public boolean containsAll(Collection collection) {
            return ZIAa4n.eszJ2B0a(this, collection);
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public boolean isEmpty() {
            return !JnxaAci.aXYSYCVY(this.njNibPNp, this.vo5p9AUA);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
        public Iterator iterator() {
            return DfHk7.zPJpxWz(this.njNibPNp.iterator(), this.vo5p9AUA);
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public boolean remove(Object obj) {
            return contains(obj) && this.njNibPNp.remove(obj);
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public boolean removeAll(Collection collection) {
            Iterator it2 = this.njNibPNp.iterator();
            boolean z10 = false;
            while (it2.hasNext()) {
                Object next = it2.next();
                if (this.vo5p9AUA.apply(next) && collection.contains(next)) {
                    it2.remove();
                    z10 = true;
                }
            }
            return z10;
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public boolean retainAll(Collection collection) {
            Iterator it2 = this.njNibPNp.iterator();
            boolean z10 = false;
            while (it2.hasNext()) {
                Object next = it2.next();
                if (this.vo5p9AUA.apply(next) && !collection.contains(next)) {
                    it2.remove();
                    z10 = true;
                }
            }
            return z10;
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public int size() {
            Iterator it2 = this.njNibPNp.iterator();
            int i10 = 0;
            while (it2.hasNext()) {
                if (this.vo5p9AUA.apply(it2.next())) {
                    i10++;
                }
            }
            return i10;
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public Object[] toArray() {
            return XVd5q.zPJpxWz(iterator()).toArray();
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public Object[] toArray(Object[] objArr) {
            return XVd5q.zPJpxWz(iterator()).toArray(objArr);
        }
    }

    public static StringBuilder aXYSYCVY(int i10) {
        Wg91SLQ.aXYSYCVY(i10, "size");
        return new StringBuilder((int) Math.min(((long) i10) * 8, 1073741824L));
    }

    public static boolean eLbhX59K(Collection collection, Object obj) {
        com.google.common.base.O5Z56VT6.uYRSwDm(collection);
        try {
            return collection.contains(obj);
        } catch (ClassCastException | NullPointerException unused) {
            return false;
        }
    }

    public static boolean eszJ2B0a(Collection collection, Collection collection2) {
        Iterator it2 = collection2.iterator();
        while (it2.hasNext()) {
            if (!collection.contains(it2.next())) {
                return false;
            }
        }
        return true;
    }

    public static String zDWsfFRp(Collection collection) {
        StringBuilder sbAXYSYCVY = aXYSYCVY(collection.size());
        sbAXYSYCVY.append('[');
        boolean z10 = true;
        for (Object obj : collection) {
            if (!z10) {
                sbAXYSYCVY.append(", ");
            }
            if (obj == collection) {
                sbAXYSYCVY.append("(this Collection)");
            } else {
                sbAXYSYCVY.append(obj);
            }
            z10 = false;
        }
        sbAXYSYCVY.append(']');
        return sbAXYSYCVY.toString();
    }
}
