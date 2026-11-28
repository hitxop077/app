package com.google.gsonhtcfix.internal;

import java.io.ObjectStreamException;
import java.io.Serializable;
import java.util.AbstractMap;
import java.util.AbstractSet;
import java.util.Comparator;
import java.util.ConcurrentModificationException;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.Set;
import p497q7.SFMiYa;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class XbU7b extends AbstractMap implements Serializable {
    static final /* synthetic */ boolean $assertionsDisabled = false;
    private static final Comparator<Comparable> NATURAL_ORDER = new MY3jR();
    Comparator<Object> comparator;
    private com.google.gsonhtcfix.internal.XbU7b.AAnYcst entrySet;
    final N1vNRFSd header;
    private com.google.gsonhtcfix.internal.XbU7b.RFQ3AA8 keySet;
    int modCount;
    N1vNRFSd root;
    int size;

    /* JADX INFO: compiled from: Obfuscated */
    public class AAnYcst extends AbstractSet {

        /* JADX INFO: compiled from: Obfuscated */
        public class MY3jR extends LNd998w {
            public MY3jR() {
                super(XbU7b.this, null);
            }

            @Override // java.util.Iterator
            /* JADX INFO: renamed from: aXYSYCVY, reason: merged with bridge method [inline-methods] */
            public Map.Entry next() {
                return eszJ2B0a();
            }
        }

        public AAnYcst() {
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public void clear() {
            XbU7b.this.clear();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean contains(Object obj) {
            return (obj instanceof Map.Entry) && XbU7b.this.findByEntry((Map.Entry) obj) != null;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        public Iterator iterator() {
            return new MY3jR();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean remove(Object obj) {
            N1vNRFSd n1vNRFSdFindByEntry;
            if (!(obj instanceof Map.Entry) || (n1vNRFSdFindByEntry = XbU7b.this.findByEntry((Map.Entry) obj)) == null) {
                return false;
            }
            XbU7b.this.removeInternal(n1vNRFSdFindByEntry, true);
            return true;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public int size() {
            return XbU7b.this.size;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static class MY3jR implements Comparator {
        @Override // java.util.Comparator
        /* JADX INFO: renamed from: eszJ2B0a, reason: merged with bridge method [inline-methods] */
        public int compare(Comparable comparable, Comparable comparable2) {
            return comparable.compareTo(comparable2);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class RFQ3AA8 extends AbstractSet {

        /* JADX INFO: compiled from: Obfuscated */
        public class MY3jR extends LNd998w {
            public MY3jR() {
                super(XbU7b.this, null);
            }

            @Override // java.util.Iterator
            public Object next() {
                return eszJ2B0a().fdmP9GD;
            }
        }

        public RFQ3AA8() {
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public void clear() {
            XbU7b.this.clear();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean contains(Object obj) {
            return XbU7b.this.containsKey(obj);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        public Iterator iterator() {
            return new MY3jR();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean remove(Object obj) {
            return XbU7b.this.removeInternalByKey(obj) != null;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public int size() {
            return XbU7b.this.size;
        }
    }

    public XbU7b() {
        this(NATURAL_ORDER);
    }

    private boolean equal(Object obj, Object obj2) {
        if (obj != obj2) {
            return obj != null && obj.equals(obj2);
        }
        return true;
    }

    private void rebalance(N1vNRFSd n1vNRFSd, boolean z10) {
        while (n1vNRFSd != null) {
            N1vNRFSd n1vNRFSd2 = n1vNRFSd.vo5p9AUA;
            N1vNRFSd n1vNRFSd3 = n1vNRFSd.gmzPK;
            int i10 = n1vNRFSd2 != null ? n1vNRFSd2.pz7TsV : 0;
            int i11 = n1vNRFSd3 != null ? n1vNRFSd3.pz7TsV : 0;
            int i12 = i10 - i11;
            if (i12 == -2) {
                N1vNRFSd n1vNRFSd4 = n1vNRFSd3.vo5p9AUA;
                N1vNRFSd n1vNRFSd5 = n1vNRFSd3.gmzPK;
                int i13 = (n1vNRFSd4 != null ? n1vNRFSd4.pz7TsV : 0) - (n1vNRFSd5 != null ? n1vNRFSd5.pz7TsV : 0);
                if (i13 == -1 || (i13 == 0 && !z10)) {
                    rotateLeft(n1vNRFSd);
                } else {
                    rotateRight(n1vNRFSd3);
                    rotateLeft(n1vNRFSd);
                }
                if (z10) {
                    return;
                }
            } else if (i12 == 2) {
                N1vNRFSd n1vNRFSd6 = n1vNRFSd2.vo5p9AUA;
                N1vNRFSd n1vNRFSd7 = n1vNRFSd2.gmzPK;
                int i14 = (n1vNRFSd6 != null ? n1vNRFSd6.pz7TsV : 0) - (n1vNRFSd7 != null ? n1vNRFSd7.pz7TsV : 0);
                if (i14 == 1 || (i14 == 0 && !z10)) {
                    rotateRight(n1vNRFSd);
                } else {
                    rotateLeft(n1vNRFSd2);
                    rotateRight(n1vNRFSd);
                }
                if (z10) {
                    return;
                }
            } else if (i12 == 0) {
                n1vNRFSd.pz7TsV = i10 + 1;
                if (z10) {
                    return;
                }
            } else {
                n1vNRFSd.pz7TsV = Math.max(i10, i11) + 1;
                if (!z10) {
                    return;
                }
            }
            n1vNRFSd = n1vNRFSd.njNibPNp;
        }
    }

    private void replaceInParent(N1vNRFSd n1vNRFSd, N1vNRFSd n1vNRFSd2) {
        N1vNRFSd n1vNRFSd3 = n1vNRFSd.njNibPNp;
        n1vNRFSd.njNibPNp = null;
        if (n1vNRFSd2 != null) {
            n1vNRFSd2.njNibPNp = n1vNRFSd3;
        }
        if (n1vNRFSd3 == null) {
            this.root = n1vNRFSd2;
        } else if (n1vNRFSd3.vo5p9AUA == n1vNRFSd) {
            n1vNRFSd3.vo5p9AUA = n1vNRFSd2;
        } else {
            n1vNRFSd3.gmzPK = n1vNRFSd2;
        }
    }

    private void rotateLeft(N1vNRFSd n1vNRFSd) {
        N1vNRFSd n1vNRFSd2 = n1vNRFSd.vo5p9AUA;
        N1vNRFSd n1vNRFSd3 = n1vNRFSd.gmzPK;
        N1vNRFSd n1vNRFSd4 = n1vNRFSd3.vo5p9AUA;
        N1vNRFSd n1vNRFSd5 = n1vNRFSd3.gmzPK;
        n1vNRFSd.gmzPK = n1vNRFSd4;
        if (n1vNRFSd4 != null) {
            n1vNRFSd4.njNibPNp = n1vNRFSd;
        }
        replaceInParent(n1vNRFSd, n1vNRFSd3);
        n1vNRFSd3.vo5p9AUA = n1vNRFSd;
        n1vNRFSd.njNibPNp = n1vNRFSd3;
        int iMax = Math.max(n1vNRFSd2 != null ? n1vNRFSd2.pz7TsV : 0, n1vNRFSd4 != null ? n1vNRFSd4.pz7TsV : 0) + 1;
        n1vNRFSd.pz7TsV = iMax;
        n1vNRFSd3.pz7TsV = Math.max(iMax, n1vNRFSd5 != null ? n1vNRFSd5.pz7TsV : 0) + 1;
    }

    private void rotateRight(N1vNRFSd n1vNRFSd) {
        N1vNRFSd n1vNRFSd2 = n1vNRFSd.vo5p9AUA;
        N1vNRFSd n1vNRFSd3 = n1vNRFSd.gmzPK;
        N1vNRFSd n1vNRFSd4 = n1vNRFSd2.vo5p9AUA;
        N1vNRFSd n1vNRFSd5 = n1vNRFSd2.gmzPK;
        n1vNRFSd.vo5p9AUA = n1vNRFSd5;
        if (n1vNRFSd5 != null) {
            n1vNRFSd5.njNibPNp = n1vNRFSd;
        }
        replaceInParent(n1vNRFSd, n1vNRFSd2);
        n1vNRFSd2.gmzPK = n1vNRFSd;
        n1vNRFSd.njNibPNp = n1vNRFSd2;
        int iMax = Math.max(n1vNRFSd3 != null ? n1vNRFSd3.pz7TsV : 0, n1vNRFSd5 != null ? n1vNRFSd5.pz7TsV : 0) + 1;
        n1vNRFSd.pz7TsV = iMax;
        n1vNRFSd2.pz7TsV = Math.max(iMax, n1vNRFSd4 != null ? n1vNRFSd4.pz7TsV : 0) + 1;
    }

    private Object writeReplace() throws ObjectStreamException {
        return new LinkedHashMap(this);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public void clear() {
        this.root = null;
        this.size = 0;
        this.modCount++;
        N1vNRFSd n1vNRFSd = this.header;
        n1vNRFSd.xINpNt2d = n1vNRFSd;
        n1vNRFSd.zYD7SXW6 = n1vNRFSd;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public boolean containsKey(Object obj) {
        return findByObject(obj) != null;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public Set<Map.Entry<Object, Object>> entrySet() {
        com.google.gsonhtcfix.internal.XbU7b.AAnYcst aAnYcst = this.entrySet;
        if (aAnYcst != null) {
            return aAnYcst;
        }
        AAnYcst aAnYcst2 = new AAnYcst();
        this.entrySet = aAnYcst2;
        return aAnYcst2;
    }

    public N1vNRFSd find(Object obj, boolean z10) {
        int iCompareTo;
        N1vNRFSd n1vNRFSd;
        Comparator<Object> comparator = this.comparator;
        N1vNRFSd n1vNRFSd2 = this.root;
        if (n1vNRFSd2 != null) {
            Comparable comparable = comparator == NATURAL_ORDER ? (Comparable) obj : null;
            while (true) {
                Object obj2 = n1vNRFSd2.fdmP9GD;
                iCompareTo = comparable != null ? comparable.compareTo(obj2) : comparator.compare(obj, obj2);
                if (iCompareTo == 0) {
                    return n1vNRFSd2;
                }
                N1vNRFSd n1vNRFSd3 = iCompareTo < 0 ? n1vNRFSd2.vo5p9AUA : n1vNRFSd2.gmzPK;
                if (n1vNRFSd3 == null) {
                    break;
                }
                n1vNRFSd2 = n1vNRFSd3;
            }
        } else {
            iCompareTo = 0;
        }
        if (!z10) {
            return null;
        }
        N1vNRFSd n1vNRFSd4 = this.header;
        if (n1vNRFSd2 != null) {
            n1vNRFSd = new N1vNRFSd(n1vNRFSd2, obj, n1vNRFSd4, n1vNRFSd4.xINpNt2d);
            if (iCompareTo < 0) {
                n1vNRFSd2.vo5p9AUA = n1vNRFSd;
            } else {
                n1vNRFSd2.gmzPK = n1vNRFSd;
            }
            rebalance(n1vNRFSd2, true);
        } else {
            if (comparator == NATURAL_ORDER && !(obj instanceof Comparable)) {
                throw new ClassCastException(obj.getClass().getName() + " is not Comparable");
            }
            n1vNRFSd = new N1vNRFSd(n1vNRFSd2, obj, n1vNRFSd4, n1vNRFSd4.xINpNt2d);
            this.root = n1vNRFSd;
        }
        this.size++;
        this.modCount++;
        return n1vNRFSd;
    }

    public N1vNRFSd findByEntry(Map.Entry<?, ?> entry) {
        N1vNRFSd n1vNRFSdFindByObject = findByObject(entry.getKey());
        if (n1vNRFSdFindByObject == null || !equal(n1vNRFSdFindByObject.vskcqLTQ, entry.getValue())) {
            return null;
        }
        return n1vNRFSdFindByObject;
    }

    public N1vNRFSd findByObject(Object obj) {
        if (obj != null) {
            try {
                return find(obj, false);
            } catch (ClassCastException unused) {
            }
        }
        return null;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public Object get(Object obj) {
        N1vNRFSd n1vNRFSdFindByObject = findByObject(obj);
        if (n1vNRFSdFindByObject != null) {
            return n1vNRFSdFindByObject.vskcqLTQ;
        }
        return null;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public Set<Object> keySet() {
        com.google.gsonhtcfix.internal.XbU7b.RFQ3AA8 rfq3aa8 = this.keySet;
        if (rfq3aa8 != null) {
            return rfq3aa8;
        }
        RFQ3AA8 rfq3aa9 = new RFQ3AA8();
        this.keySet = rfq3aa9;
        return rfq3aa9;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public Object put(Object obj, Object obj2) {
        if (obj == null) {
            throw new NullPointerException("key == null");
        }
        N1vNRFSd n1vNRFSdFind = find(obj, true);
        Object obj3 = n1vNRFSdFind.vskcqLTQ;
        n1vNRFSdFind.vskcqLTQ = obj2;
        return obj3;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public Object remove(Object obj) {
        N1vNRFSd n1vNRFSdRemoveInternalByKey = removeInternalByKey(obj);
        if (n1vNRFSdRemoveInternalByKey != null) {
            return n1vNRFSdRemoveInternalByKey.vskcqLTQ;
        }
        return null;
    }

    public void removeInternal(N1vNRFSd n1vNRFSd, boolean z10) {
        int i10;
        if (z10) {
            N1vNRFSd n1vNRFSd2 = n1vNRFSd.xINpNt2d;
            n1vNRFSd2.zYD7SXW6 = n1vNRFSd.zYD7SXW6;
            n1vNRFSd.zYD7SXW6.xINpNt2d = n1vNRFSd2;
        }
        N1vNRFSd n1vNRFSd3 = n1vNRFSd.vo5p9AUA;
        N1vNRFSd n1vNRFSd4 = n1vNRFSd.gmzPK;
        N1vNRFSd n1vNRFSd5 = n1vNRFSd.njNibPNp;
        int i11 = 0;
        if (n1vNRFSd3 == null || n1vNRFSd4 == null) {
            if (n1vNRFSd3 != null) {
                replaceInParent(n1vNRFSd, n1vNRFSd3);
                n1vNRFSd.vo5p9AUA = null;
            } else if (n1vNRFSd4 != null) {
                replaceInParent(n1vNRFSd, n1vNRFSd4);
                n1vNRFSd.gmzPK = null;
            } else {
                replaceInParent(n1vNRFSd, null);
            }
            rebalance(n1vNRFSd5, false);
            this.size--;
            this.modCount++;
            return;
        }
        N1vNRFSd n1vNRFSdAXYSYCVY = n1vNRFSd3.pz7TsV > n1vNRFSd4.pz7TsV ? n1vNRFSd3.aXYSYCVY() : n1vNRFSd4.eszJ2B0a();
        removeInternal(n1vNRFSdAXYSYCVY, false);
        N1vNRFSd n1vNRFSd6 = n1vNRFSd.vo5p9AUA;
        if (n1vNRFSd6 != null) {
            i10 = n1vNRFSd6.pz7TsV;
            n1vNRFSdAXYSYCVY.vo5p9AUA = n1vNRFSd6;
            n1vNRFSd6.njNibPNp = n1vNRFSdAXYSYCVY;
            n1vNRFSd.vo5p9AUA = null;
        } else {
            i10 = 0;
        }
        N1vNRFSd n1vNRFSd7 = n1vNRFSd.gmzPK;
        if (n1vNRFSd7 != null) {
            i11 = n1vNRFSd7.pz7TsV;
            n1vNRFSdAXYSYCVY.gmzPK = n1vNRFSd7;
            n1vNRFSd7.njNibPNp = n1vNRFSdAXYSYCVY;
            n1vNRFSd.gmzPK = null;
        }
        n1vNRFSdAXYSYCVY.pz7TsV = Math.max(i10, i11) + 1;
        replaceInParent(n1vNRFSd, n1vNRFSdAXYSYCVY);
    }

    public N1vNRFSd removeInternalByKey(Object obj) {
        N1vNRFSd n1vNRFSdFindByObject = findByObject(obj);
        if (n1vNRFSdFindByObject != null) {
            removeInternal(n1vNRFSdFindByObject, true);
        }
        return n1vNRFSdFindByObject;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public int size() {
        return this.size;
    }

    public XbU7b(Comparator<Object> comparator) {
        this.size = 0;
        this.modCount = 0;
        this.header = new N1vNRFSd();
        this.comparator = comparator == null ? NATURAL_ORDER : comparator;
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class N1vNRFSd implements Map.Entry {
        public final Object fdmP9GD;
        public N1vNRFSd gmzPK;
        public N1vNRFSd njNibPNp;
        public int pz7TsV;
        public N1vNRFSd vo5p9AUA;
        public Object vskcqLTQ;
        public N1vNRFSd xINpNt2d;
        public N1vNRFSd zYD7SXW6;

        public N1vNRFSd() {
            this.fdmP9GD = null;
            this.xINpNt2d = this;
            this.zYD7SXW6 = this;
        }

        public N1vNRFSd aXYSYCVY() {
            N1vNRFSd n1vNRFSd = this;
            for (N1vNRFSd n1vNRFSd2 = this.gmzPK; n1vNRFSd2 != null; n1vNRFSd2 = n1vNRFSd2.gmzPK) {
                n1vNRFSd = n1vNRFSd2;
            }
            return n1vNRFSd;
        }

        @Override // java.util.Map.Entry
        public boolean equals(Object obj) {
            if (obj instanceof Map.Entry) {
                Map.Entry entry = (Map.Entry) obj;
                Object obj2 = this.fdmP9GD;
                if (obj2 != null ? obj2.equals(entry.getKey()) : entry.getKey() == null) {
                    Object obj3 = this.vskcqLTQ;
                    Object value = entry.getValue();
                    if (obj3 == null) {
                        if (value == null) {
                            return true;
                        }
                    } else if (obj3.equals(value)) {
                        return true;
                    }
                }
            }
            return false;
        }

        public N1vNRFSd eszJ2B0a() {
            N1vNRFSd n1vNRFSd = this;
            for (N1vNRFSd n1vNRFSd2 = this.vo5p9AUA; n1vNRFSd2 != null; n1vNRFSd2 = n1vNRFSd2.vo5p9AUA) {
                n1vNRFSd = n1vNRFSd2;
            }
            return n1vNRFSd;
        }

        @Override // java.util.Map.Entry
        public Object getKey() {
            return this.fdmP9GD;
        }

        @Override // java.util.Map.Entry
        public Object getValue() {
            return this.vskcqLTQ;
        }

        @Override // java.util.Map.Entry
        public int hashCode() {
            Object obj = this.fdmP9GD;
            int iHashCode = obj == null ? 0 : obj.hashCode();
            Object obj2 = this.vskcqLTQ;
            return iHashCode ^ (obj2 != null ? obj2.hashCode() : 0);
        }

        @Override // java.util.Map.Entry
        public Object setValue(Object obj) {
            Object obj2 = this.vskcqLTQ;
            this.vskcqLTQ = obj;
            return obj2;
        }

        public String toString() {
            return this.fdmP9GD + SFMiYa.EQUAL_TO + this.vskcqLTQ;
        }

        public N1vNRFSd(N1vNRFSd n1vNRFSd, Object obj, N1vNRFSd n1vNRFSd2, N1vNRFSd n1vNRFSd3) {
            this.njNibPNp = n1vNRFSd;
            this.fdmP9GD = obj;
            this.pz7TsV = 1;
            this.zYD7SXW6 = n1vNRFSd2;
            this.xINpNt2d = n1vNRFSd3;
            n1vNRFSd3.zYD7SXW6 = this;
            n1vNRFSd2.xINpNt2d = this;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public abstract class LNd998w implements Iterator {
        public int gmzPK;
        public N1vNRFSd njNibPNp;
        public N1vNRFSd vo5p9AUA;

        public LNd998w() {
            this.njNibPNp = XbU7b.this.header.zYD7SXW6;
            this.vo5p9AUA = null;
            this.gmzPK = XbU7b.this.modCount;
        }

        public final N1vNRFSd eszJ2B0a() {
            N1vNRFSd n1vNRFSd = this.njNibPNp;
            XbU7b xbU7b = XbU7b.this;
            if (n1vNRFSd == xbU7b.header) {
                throw new NoSuchElementException();
            }
            if (xbU7b.modCount != this.gmzPK) {
                throw new ConcurrentModificationException();
            }
            this.njNibPNp = n1vNRFSd.zYD7SXW6;
            this.vo5p9AUA = n1vNRFSd;
            return n1vNRFSd;
        }

        @Override // java.util.Iterator
        public final boolean hasNext() {
            return this.njNibPNp != XbU7b.this.header;
        }

        @Override // java.util.Iterator
        public final void remove() {
            N1vNRFSd n1vNRFSd = this.vo5p9AUA;
            if (n1vNRFSd == null) {
                throw new IllegalStateException();
            }
            XbU7b.this.removeInternal(n1vNRFSd, true);
            this.vo5p9AUA = null;
            this.gmzPK = XbU7b.this.modCount;
        }

        public /* synthetic */ LNd998w(XbU7b xbU7b, MY3jR mY3jR) {
            this();
        }
    }
}
