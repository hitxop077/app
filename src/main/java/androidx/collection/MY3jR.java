package androidx.collection;

import java.lang.reflect.Array;
import java.util.AbstractSet;
import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.Set;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public class MY3jR extends ZQB7k implements Map {
    public N1vNRFSd fdmP9GD;
    public RFQ3AA8 xINpNt2d;
    public C0299MY3jR zYD7SXW6;

    /* JADX INFO: compiled from: Obfuscated */
    public final class AAnYcst extends JQAVH {
        public AAnYcst() {
            super(MY3jR.this.size());
        }

        @Override // androidx.collection.JQAVH
        public void eLbhX59K(int i10) {
            MY3jR.this.q1ORKN(i10);
        }

        @Override // androidx.collection.JQAVH
        public Object eszJ2B0a(int i10) {
            return MY3jR.this.zPJpxWz(i10);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public final class LNd998w implements Iterator, Map.Entry {
        public boolean gmzPK;
        public int njNibPNp;
        public int vo5p9AUA = -1;

        public LNd998w() {
            this.njNibPNp = MY3jR.this.size() - 1;
        }

        @Override // java.util.Map.Entry
        public boolean equals(Object obj) {
            if (!this.gmzPK) {
                throw new IllegalStateException("This container does not support retaining Map.Entry objects");
            }
            if (!(obj instanceof Map.Entry)) {
                return false;
            }
            Map.Entry entry = (Map.Entry) obj;
            return z4fg5.MY3jR.eLbhX59K(entry.getKey(), MY3jR.this.zPJpxWz(this.vo5p9AUA)) && z4fg5.MY3jR.eLbhX59K(entry.getValue(), MY3jR.this.uYRSwDm(this.vo5p9AUA));
        }

        @Override // java.util.Iterator
        /* JADX INFO: renamed from: eszJ2B0a, reason: merged with bridge method [inline-methods] */
        public Map.Entry next() {
            if (!hasNext()) {
                throw new NoSuchElementException();
            }
            this.vo5p9AUA++;
            this.gmzPK = true;
            return this;
        }

        @Override // java.util.Map.Entry
        public Object getKey() {
            if (this.gmzPK) {
                return MY3jR.this.zPJpxWz(this.vo5p9AUA);
            }
            throw new IllegalStateException("This container does not support retaining Map.Entry objects");
        }

        @Override // java.util.Map.Entry
        public Object getValue() {
            if (this.gmzPK) {
                return MY3jR.this.uYRSwDm(this.vo5p9AUA);
            }
            throw new IllegalStateException("This container does not support retaining Map.Entry objects");
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.vo5p9AUA < this.njNibPNp;
        }

        @Override // java.util.Map.Entry
        public int hashCode() {
            if (!this.gmzPK) {
                throw new IllegalStateException("This container does not support retaining Map.Entry objects");
            }
            Object objZPJpxWz = MY3jR.this.zPJpxWz(this.vo5p9AUA);
            Object objUYRSwDm = MY3jR.this.uYRSwDm(this.vo5p9AUA);
            return (objZPJpxWz == null ? 0 : objZPJpxWz.hashCode()) ^ (objUYRSwDm != null ? objUYRSwDm.hashCode() : 0);
        }

        @Override // java.util.Iterator
        public void remove() {
            if (!this.gmzPK) {
                throw new IllegalStateException();
            }
            MY3jR.this.q1ORKN(this.vo5p9AUA);
            this.vo5p9AUA--;
            this.njNibPNp--;
            this.gmzPK = false;
        }

        @Override // java.util.Map.Entry
        public Object setValue(Object obj) {
            if (this.gmzPK) {
                return MY3jR.this.uTIfLNK0(this.vo5p9AUA, obj);
            }
            throw new IllegalStateException("This container does not support retaining Map.Entry objects");
        }

        public String toString() {
            return getKey() + p497q7.SFMiYa.EQUAL_TO + getValue();
        }
    }

    /* JADX INFO: renamed from: androidx.collection.MY3jR$MY3jR, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Obfuscated */
    public final class C0299MY3jR extends AbstractSet {
        public C0299MY3jR() {
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        public Iterator iterator() {
            return MY3jR.this.new LNd998w();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public int size() {
            return MY3jR.this.size();
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public final class XbU7b extends JQAVH {
        public XbU7b() {
            super(MY3jR.this.size());
        }

        @Override // androidx.collection.JQAVH
        public void eLbhX59K(int i10) {
            MY3jR.this.q1ORKN(i10);
        }

        @Override // androidx.collection.JQAVH
        public Object eszJ2B0a(int i10) {
            return MY3jR.this.uYRSwDm(i10);
        }
    }

    public MY3jR() {
    }

    public static boolean rJCQt16(Set set, Object obj) {
        if (set == obj) {
            return true;
        }
        if (obj instanceof Set) {
            Set set2 = (Set) obj;
            try {
                if (set.size() == set2.size() && set.containsAll(set2)) {
                    return true;
                }
            } catch (ClassCastException | NullPointerException unused) {
            }
        }
        return false;
    }

    @Override // androidx.collection.ZQB7k, java.util.Map
    public boolean containsKey(Object obj) {
        return super.containsKey(obj);
    }

    @Override // androidx.collection.ZQB7k, java.util.Map
    public boolean containsValue(Object obj) {
        return super.containsValue(obj);
    }

    @Override // java.util.Map
    public Set entrySet() {
        C0299MY3jR c0299MY3jR = this.zYD7SXW6;
        if (c0299MY3jR != null) {
            return c0299MY3jR;
        }
        C0299MY3jR c0299MY3jR2 = new C0299MY3jR();
        this.zYD7SXW6 = c0299MY3jR2;
        return c0299MY3jR2;
    }

    @Override // androidx.collection.ZQB7k, java.util.Map
    public Object get(Object obj) {
        return super.get(obj);
    }

    public boolean jAM6dcNA(Collection collection) {
        int size = size();
        Iterator it2 = collection.iterator();
        while (it2.hasNext()) {
            remove(it2.next());
        }
        return size != size();
    }

    @Override // java.util.Map
    public Set keySet() {
        RFQ3AA8 rfq3aa8 = this.xINpNt2d;
        if (rfq3aa8 != null) {
            return rfq3aa8;
        }
        RFQ3AA8 rfq3aa9 = new RFQ3AA8();
        this.xINpNt2d = rfq3aa9;
        return rfq3aa9;
    }

    @Override // java.util.Map
    public void putAll(Map map) {
        osx7Pl0E(size() + map.size());
        for (Map.Entry entry : map.entrySet()) {
            put(entry.getKey(), entry.getValue());
        }
    }

    @Override // androidx.collection.ZQB7k, java.util.Map
    public Object remove(Object obj) {
        return super.remove(obj);
    }

    public boolean rtsRj(Collection collection) {
        int size = size();
        for (int size2 = size() - 1; size2 >= 0; size2--) {
            if (!collection.contains(zPJpxWz(size2))) {
                q1ORKN(size2);
            }
        }
        return size != size();
    }

    @Override // java.util.Map
    public Collection values() {
        N1vNRFSd n1vNRFSd = this.fdmP9GD;
        if (n1vNRFSd != null) {
            return n1vNRFSd;
        }
        N1vNRFSd n1vNRFSd2 = new N1vNRFSd();
        this.fdmP9GD = n1vNRFSd2;
        return n1vNRFSd2;
    }

    public boolean yxejkub(Collection collection) {
        Iterator it2 = collection.iterator();
        while (it2.hasNext()) {
            if (!containsKey(it2.next())) {
                return false;
            }
        }
        return true;
    }

    public MY3jR(int i10) {
        super(i10);
    }

    /* JADX INFO: compiled from: Obfuscated */
    public final class N1vNRFSd implements Collection {
        public N1vNRFSd() {
        }

        @Override // java.util.Collection
        public boolean add(Object obj) {
            throw new UnsupportedOperationException();
        }

        @Override // java.util.Collection
        public boolean addAll(Collection collection) {
            throw new UnsupportedOperationException();
        }

        @Override // java.util.Collection
        public void clear() {
            MY3jR.this.clear();
        }

        @Override // java.util.Collection
        public boolean contains(Object obj) {
            return MY3jR.this.eszJ2B0a(obj) >= 0;
        }

        @Override // java.util.Collection
        public boolean containsAll(Collection collection) {
            Iterator it2 = collection.iterator();
            while (it2.hasNext()) {
                if (!contains(it2.next())) {
                    return false;
                }
            }
            return true;
        }

        @Override // java.util.Collection
        public boolean isEmpty() {
            return MY3jR.this.isEmpty();
        }

        @Override // java.util.Collection, java.lang.Iterable
        public Iterator iterator() {
            return MY3jR.this.new XbU7b();
        }

        @Override // java.util.Collection
        public boolean remove(Object obj) {
            int iEszJ2B0a = MY3jR.this.eszJ2B0a(obj);
            if (iEszJ2B0a < 0) {
                return false;
            }
            MY3jR.this.q1ORKN(iEszJ2B0a);
            return true;
        }

        @Override // java.util.Collection
        public boolean removeAll(Collection collection) {
            int size = MY3jR.this.size();
            int i10 = 0;
            boolean z10 = false;
            while (i10 < size) {
                if (collection.contains(MY3jR.this.uYRSwDm(i10))) {
                    MY3jR.this.q1ORKN(i10);
                    i10--;
                    size--;
                    z10 = true;
                }
                i10++;
            }
            return z10;
        }

        @Override // java.util.Collection
        public boolean retainAll(Collection collection) {
            int size = MY3jR.this.size();
            int i10 = 0;
            boolean z10 = false;
            while (i10 < size) {
                if (!collection.contains(MY3jR.this.uYRSwDm(i10))) {
                    MY3jR.this.q1ORKN(i10);
                    i10--;
                    size--;
                    z10 = true;
                }
                i10++;
            }
            return z10;
        }

        @Override // java.util.Collection
        public int size() {
            return MY3jR.this.size();
        }

        @Override // java.util.Collection
        public Object[] toArray() {
            int size = MY3jR.this.size();
            Object[] objArr = new Object[size];
            for (int i10 = 0; i10 < size; i10++) {
                objArr[i10] = MY3jR.this.uYRSwDm(i10);
            }
            return objArr;
        }

        @Override // java.util.Collection
        public Object[] toArray(Object[] objArr) {
            int size = size();
            if (objArr.length < size) {
                objArr = (Object[]) Array.newInstance(objArr.getClass().getComponentType(), size);
            }
            for (int i10 = 0; i10 < size; i10++) {
                objArr[i10] = MY3jR.this.uYRSwDm(i10);
            }
            if (objArr.length > size) {
                objArr[size] = null;
            }
            return objArr;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public final class RFQ3AA8 implements Set {
        public RFQ3AA8() {
        }

        @Override // java.util.Set, java.util.Collection
        public boolean add(Object obj) {
            throw new UnsupportedOperationException();
        }

        @Override // java.util.Set, java.util.Collection
        public boolean addAll(Collection collection) {
            throw new UnsupportedOperationException();
        }

        @Override // java.util.Set, java.util.Collection
        public void clear() {
            MY3jR.this.clear();
        }

        @Override // java.util.Set, java.util.Collection
        public boolean contains(Object obj) {
            return MY3jR.this.containsKey(obj);
        }

        @Override // java.util.Set, java.util.Collection
        public boolean containsAll(Collection collection) {
            return MY3jR.this.yxejkub(collection);
        }

        @Override // java.util.Set, java.util.Collection
        public boolean equals(Object obj) {
            return MY3jR.rJCQt16(this, obj);
        }

        @Override // java.util.Set, java.util.Collection
        public int hashCode() {
            int iHashCode = 0;
            for (int size = MY3jR.this.size() - 1; size >= 0; size--) {
                Object objZPJpxWz = MY3jR.this.zPJpxWz(size);
                iHashCode += objZPJpxWz == null ? 0 : objZPJpxWz.hashCode();
            }
            return iHashCode;
        }

        @Override // java.util.Set, java.util.Collection
        public boolean isEmpty() {
            return MY3jR.this.isEmpty();
        }

        @Override // java.util.Set, java.util.Collection, java.lang.Iterable
        public Iterator iterator() {
            return MY3jR.this.new AAnYcst();
        }

        @Override // java.util.Set, java.util.Collection
        public boolean remove(Object obj) {
            int iOZ7qYn = MY3jR.this.oZ7qYn(obj);
            if (iOZ7qYn < 0) {
                return false;
            }
            MY3jR.this.q1ORKN(iOZ7qYn);
            return true;
        }

        @Override // java.util.Set, java.util.Collection
        public boolean removeAll(Collection collection) {
            return MY3jR.this.jAM6dcNA(collection);
        }

        @Override // java.util.Set, java.util.Collection
        public boolean retainAll(Collection collection) {
            return MY3jR.this.rtsRj(collection);
        }

        @Override // java.util.Set, java.util.Collection
        public int size() {
            return MY3jR.this.size();
        }

        @Override // java.util.Set, java.util.Collection
        public Object[] toArray() {
            int size = MY3jR.this.size();
            Object[] objArr = new Object[size];
            for (int i10 = 0; i10 < size; i10++) {
                objArr[i10] = MY3jR.this.zPJpxWz(i10);
            }
            return objArr;
        }

        @Override // java.util.Set, java.util.Collection
        public Object[] toArray(Object[] objArr) {
            int size = size();
            if (objArr.length < size) {
                objArr = (Object[]) Array.newInstance(objArr.getClass().getComponentType(), size);
            }
            for (int i10 = 0; i10 < size; i10++) {
                objArr[i10] = MY3jR.this.zPJpxWz(i10);
            }
            if (objArr.length > size) {
                objArr[size] = null;
            }
            return objArr;
        }
    }

    public MY3jR(ZQB7k zQB7k) {
        super(zQB7k);
    }
}
