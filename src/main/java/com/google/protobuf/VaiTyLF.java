package com.google.protobuf;

import java.util.AbstractMap;
import java.util.AbstractSet;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.Set;
import java.util.SortedMap;
import java.util.TreeMap;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public abstract class VaiTyLF extends AbstractMap {
    public Map fdmP9GD;
    public Map gmzPK;
    public final int njNibPNp;
    public List vo5p9AUA;
    public volatile RFQ3AA8 vskcqLTQ;
    public volatile W7Cnq5 xINpNt2d;
    public boolean zYD7SXW6;

    /* JADX INFO: compiled from: Obfuscated */
    public static class LNd998w {
        public static final Iterator eszJ2B0a = new MY3jR();
        public static final Iterable aXYSYCVY = new AAnYcst();

        /* JADX INFO: compiled from: Obfuscated */
        public class AAnYcst implements Iterable {
            @Override // java.lang.Iterable
            public Iterator iterator() {
                return LNd998w.eszJ2B0a;
            }
        }

        /* JADX INFO: compiled from: Obfuscated */
        public class MY3jR implements Iterator {
            @Override // java.util.Iterator
            public boolean hasNext() {
                return false;
            }

            @Override // java.util.Iterator
            public Object next() {
                throw new NoSuchElementException();
            }

            @Override // java.util.Iterator
            public void remove() {
                throw new UnsupportedOperationException();
            }
        }

        public static Iterable aXYSYCVY() {
            return aXYSYCVY;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class MY3jR extends VaiTyLF {
        public MY3jR(int i10) {
            super(i10, null);
        }

        @Override // com.google.protobuf.VaiTyLF
        public void n84TFkA9() {
            if (!oyaOvpOs()) {
                if (yxejkub() > 0) {
                    android.support.v4.media.MY3jR.eszJ2B0a(uYRSwDm(0).getKey());
                    throw null;
                }
                Iterator it2 = jAM6dcNA().iterator();
                if (it2.hasNext()) {
                    android.support.v4.media.MY3jR.eszJ2B0a(((Map.Entry) it2.next()).getKey());
                    throw null;
                }
            }
            super.n84TFkA9();
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes8.dex */
    public class N1vNRFSd implements Map.Entry, Comparable {
        public final Comparable njNibPNp;
        public Object vo5p9AUA;

        public N1vNRFSd(VaiTyLF vaiTyLF, Map.Entry entry) {
            this((Comparable) entry.getKey(), entry.getValue());
        }

        @Override // java.util.Map.Entry
        /* JADX INFO: renamed from: dUI84, reason: merged with bridge method [inline-methods] */
        public Comparable getKey() {
            return this.njNibPNp;
        }

        @Override // java.util.Map.Entry
        public boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof Map.Entry)) {
                return false;
            }
            Map.Entry entry = (Map.Entry) obj;
            return osx7Pl0E(this.njNibPNp, entry.getKey()) && osx7Pl0E(this.vo5p9AUA, entry.getValue());
        }

        @Override // java.lang.Comparable
        /* JADX INFO: renamed from: eszJ2B0a, reason: merged with bridge method [inline-methods] */
        public int compareTo(N1vNRFSd n1vNRFSd) {
            return getKey().compareTo(n1vNRFSd.getKey());
        }

        @Override // java.util.Map.Entry
        public Object getValue() {
            return this.vo5p9AUA;
        }

        @Override // java.util.Map.Entry
        public int hashCode() {
            Comparable comparable = this.njNibPNp;
            int iHashCode = comparable == null ? 0 : comparable.hashCode();
            Object obj = this.vo5p9AUA;
            return iHashCode ^ (obj != null ? obj.hashCode() : 0);
        }

        public final boolean osx7Pl0E(Object obj, Object obj2) {
            if (obj == null) {
                return obj2 == null;
            }
            return obj.equals(obj2);
        }

        @Override // java.util.Map.Entry
        public Object setValue(Object obj) {
            VaiTyLF.this.qLLw0g();
            Object obj2 = this.vo5p9AUA;
            this.vo5p9AUA = obj;
            return obj2;
        }

        public String toString() {
            return this.njNibPNp + p497q7.SFMiYa.EQUAL_TO + this.vo5p9AUA;
        }

        public N1vNRFSd(Comparable comparable, Object obj) {
            this.njNibPNp = comparable;
            this.vo5p9AUA = obj;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes8.dex */
    public class RFQ3AA8 extends W7Cnq5 {
        public RFQ3AA8() {
            super(VaiTyLF.this, null);
        }

        @Override // com.google.protobuf.VaiTyLF.W7Cnq5, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        public Iterator iterator() {
            return new AAnYcst(VaiTyLF.this, null);
        }

        public /* synthetic */ RFQ3AA8(VaiTyLF vaiTyLF, MY3jR mY3jR) {
            this();
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes8.dex */
    public class W7Cnq5 extends AbstractSet {
        public W7Cnq5() {
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        /* JADX INFO: renamed from: aXYSYCVY, reason: merged with bridge method [inline-methods] */
        public boolean add(Map.Entry entry) {
            if (contains(entry)) {
                return false;
            }
            VaiTyLF.this.put((Comparable) entry.getKey(), entry.getValue());
            return true;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public void clear() {
            VaiTyLF.this.clear();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean contains(Object obj) {
            Map.Entry entry = (Map.Entry) obj;
            Object obj2 = VaiTyLF.this.get(entry.getKey());
            Object value = entry.getValue();
            if (obj2 != value) {
                return obj2 != null && obj2.equals(value);
            }
            return true;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        public Iterator iterator() {
            return new XbU7b(VaiTyLF.this, null);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean remove(Object obj) {
            Map.Entry entry = (Map.Entry) obj;
            if (!contains(entry)) {
                return false;
            }
            VaiTyLF.this.remove(entry.getKey());
            return true;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public int size() {
            return VaiTyLF.this.size();
        }

        public /* synthetic */ W7Cnq5(VaiTyLF vaiTyLF, MY3jR mY3jR) {
            this();
        }
    }

    public /* synthetic */ VaiTyLF(int i10, MY3jR mY3jR) {
        this(i10);
    }

    public static VaiTyLF bsO5Vo(int i10) {
        return new MY3jR(i10);
    }

    public final Object c1pvtY(int i10) {
        qLLw0g();
        Object value = ((N1vNRFSd) this.vo5p9AUA.remove(i10)).getValue();
        if (!this.gmzPK.isEmpty()) {
            Iterator it2 = rtsRj().entrySet().iterator();
            this.vo5p9AUA.add(new N1vNRFSd(this, (Map.Entry) it2.next()));
            it2.remove();
        }
        return value;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public void clear() {
        qLLw0g();
        if (!this.vo5p9AUA.isEmpty()) {
            this.vo5p9AUA.clear();
        }
        if (this.gmzPK.isEmpty()) {
            return;
        }
        this.gmzPK.clear();
    }

    @Override // java.util.AbstractMap, java.util.Map
    public boolean containsKey(Object obj) {
        Comparable comparable = (Comparable) obj;
        return zPJpxWz(comparable) >= 0 || this.gmzPK.containsKey(comparable);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public Set entrySet() {
        if (this.xINpNt2d == null) {
            this.xINpNt2d = new W7Cnq5(this, null);
        }
        return this.xINpNt2d;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof VaiTyLF)) {
            return super.equals(obj);
        }
        VaiTyLF vaiTyLF = (VaiTyLF) obj;
        int size = size();
        if (size != vaiTyLF.size()) {
            return false;
        }
        int iYxejkub = yxejkub();
        if (iYxejkub != vaiTyLF.yxejkub()) {
            return entrySet().equals(vaiTyLF.entrySet());
        }
        for (int i10 = 0; i10 < iYxejkub; i10++) {
            if (!uYRSwDm(i10).equals(vaiTyLF.uYRSwDm(i10))) {
                return false;
            }
        }
        if (iYxejkub != size) {
            return this.gmzPK.equals(vaiTyLF.gmzPK);
        }
        return true;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public Object get(Object obj) {
        Comparable comparable = (Comparable) obj;
        int iZPJpxWz = zPJpxWz(comparable);
        return iZPJpxWz >= 0 ? ((N1vNRFSd) this.vo5p9AUA.get(iZPJpxWz)).getValue() : this.gmzPK.get(comparable);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public int hashCode() {
        int iYxejkub = yxejkub();
        int iHashCode = 0;
        for (int i10 = 0; i10 < iYxejkub; i10++) {
            iHashCode += ((N1vNRFSd) this.vo5p9AUA.get(i10)).hashCode();
        }
        return rJCQt16() > 0 ? iHashCode + this.gmzPK.hashCode() : iHashCode;
    }

    public Iterable jAM6dcNA() {
        return this.gmzPK.isEmpty() ? LNd998w.aXYSYCVY() : this.gmzPK.entrySet();
    }

    public void n84TFkA9() {
        if (this.zYD7SXW6) {
            return;
        }
        this.gmzPK = this.gmzPK.isEmpty() ? Collections.EMPTY_MAP : Collections.unmodifiableMap(this.gmzPK);
        this.fdmP9GD = this.fdmP9GD.isEmpty() ? Collections.EMPTY_MAP : Collections.unmodifiableMap(this.fdmP9GD);
        this.zYD7SXW6 = true;
    }

    public boolean oyaOvpOs() {
        return this.zYD7SXW6;
    }

    public Set q1ORKN() {
        if (this.vskcqLTQ == null) {
            this.vskcqLTQ = new RFQ3AA8(this, null);
        }
        return this.vskcqLTQ;
    }

    public final void qLLw0g() {
        if (this.zYD7SXW6) {
            throw new UnsupportedOperationException();
        }
    }

    public int rJCQt16() {
        return this.gmzPK.size();
    }

    @Override // java.util.AbstractMap, java.util.Map
    public Object remove(Object obj) {
        qLLw0g();
        Comparable comparable = (Comparable) obj;
        int iZPJpxWz = zPJpxWz(comparable);
        if (iZPJpxWz >= 0) {
            return c1pvtY(iZPJpxWz);
        }
        if (this.gmzPK.isEmpty()) {
            return null;
        }
        return this.gmzPK.remove(comparable);
    }

    public final SortedMap rtsRj() {
        qLLw0g();
        if (this.gmzPK.isEmpty() && !(this.gmzPK instanceof TreeMap)) {
            TreeMap treeMap = new TreeMap();
            this.gmzPK = treeMap;
            this.fdmP9GD = treeMap.descendingMap();
        }
        return (SortedMap) this.gmzPK;
    }

    @Override // java.util.AbstractMap, java.util.Map
    /* JADX INFO: renamed from: sMxPLer, reason: merged with bridge method [inline-methods] */
    public Object put(Comparable comparable, Object obj) {
        qLLw0g();
        int iZPJpxWz = zPJpxWz(comparable);
        if (iZPJpxWz >= 0) {
            return ((N1vNRFSd) this.vo5p9AUA.get(iZPJpxWz)).setValue(obj);
        }
        uTIfLNK0();
        int i10 = -(iZPJpxWz + 1);
        if (i10 >= this.njNibPNp) {
            return rtsRj().put(comparable, obj);
        }
        int size = this.vo5p9AUA.size();
        int i11 = this.njNibPNp;
        if (size == i11) {
            N1vNRFSd n1vNRFSd = (N1vNRFSd) this.vo5p9AUA.remove(i11 - 1);
            rtsRj().put(n1vNRFSd.getKey(), n1vNRFSd.getValue());
        }
        this.vo5p9AUA.add(i10, new N1vNRFSd(comparable, obj));
        return null;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public int size() {
        return this.vo5p9AUA.size() + this.gmzPK.size();
    }

    public final void uTIfLNK0() {
        qLLw0g();
        if (!this.vo5p9AUA.isEmpty() || (this.vo5p9AUA instanceof ArrayList)) {
            return;
        }
        this.vo5p9AUA = new ArrayList(this.njNibPNp);
    }

    public Map.Entry uYRSwDm(int i10) {
        return (Map.Entry) this.vo5p9AUA.get(i10);
    }

    public int yxejkub() {
        return this.vo5p9AUA.size();
    }

    /* JADX WARN: Code duplicated, block: B:13:0x0026  */
    /* JADX WARN: Code duplicated, block: B:17:0x0042  */
    /* JADX WARN: Code duplicated, block: B:21:0x0040 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:22:0x0046 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:23:0x003c A[SYNTHETIC] */
    public final int zPJpxWz(Comparable comparable) {
        int i10;
        int i11;
        int i12;
        int iCompareTo;
        int size = this.vo5p9AUA.size();
        int i13 = size - 1;
        if (i13 < 0) {
            i10 = 0;
            while (i10 <= i13) {
                i12 = (i10 + i13) / 2;
                iCompareTo = comparable.compareTo(((N1vNRFSd) this.vo5p9AUA.get(i12)).getKey());
                if (iCompareTo < 0) {
                    i13 = i12 - 1;
                } else {
                    if (iCompareTo > 0) {
                        return i12;
                    }
                    i10 = i12 + 1;
                }
            }
            i11 = i10 + 1;
        } else {
            int iCompareTo2 = comparable.compareTo(((N1vNRFSd) this.vo5p9AUA.get(i13)).getKey());
            if (iCompareTo2 > 0) {
                i11 = size + 1;
            } else {
                if (iCompareTo2 == 0) {
                    return i13;
                }
                i10 = 0;
                while (i10 <= i13) {
                    i12 = (i10 + i13) / 2;
                    iCompareTo = comparable.compareTo(((N1vNRFSd) this.vo5p9AUA.get(i12)).getKey());
                    if (iCompareTo < 0) {
                        i13 = i12 - 1;
                    } else {
                        if (iCompareTo > 0) {
                            return i12;
                        }
                        i10 = i12 + 1;
                    }
                }
                i11 = i10 + 1;
            }
        }
        return -i11;
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes8.dex */
    public class AAnYcst implements Iterator {
        public int njNibPNp;
        public Iterator vo5p9AUA;

        public AAnYcst() {
            this.njNibPNp = VaiTyLF.this.vo5p9AUA.size();
        }

        @Override // java.util.Iterator
        /* JADX INFO: renamed from: aXYSYCVY, reason: merged with bridge method [inline-methods] */
        public Map.Entry next() {
            if (eszJ2B0a().hasNext()) {
                return (Map.Entry) eszJ2B0a().next();
            }
            List list = VaiTyLF.this.vo5p9AUA;
            int i10 = this.njNibPNp - 1;
            this.njNibPNp = i10;
            return (Map.Entry) list.get(i10);
        }

        public final Iterator eszJ2B0a() {
            if (this.vo5p9AUA == null) {
                this.vo5p9AUA = VaiTyLF.this.fdmP9GD.entrySet().iterator();
            }
            return this.vo5p9AUA;
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            int i10 = this.njNibPNp;
            return (i10 > 0 && i10 <= VaiTyLF.this.vo5p9AUA.size()) || eszJ2B0a().hasNext();
        }

        @Override // java.util.Iterator
        public void remove() {
            throw new UnsupportedOperationException();
        }

        public /* synthetic */ AAnYcst(VaiTyLF vaiTyLF, MY3jR mY3jR) {
            this();
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes8.dex */
    public class XbU7b implements Iterator {
        public Iterator gmzPK;
        public int njNibPNp;
        public boolean vo5p9AUA;

        public XbU7b() {
            this.njNibPNp = -1;
        }

        @Override // java.util.Iterator
        /* JADX INFO: renamed from: aXYSYCVY, reason: merged with bridge method [inline-methods] */
        public Map.Entry next() {
            this.vo5p9AUA = true;
            int i10 = this.njNibPNp + 1;
            this.njNibPNp = i10;
            return i10 < VaiTyLF.this.vo5p9AUA.size() ? (Map.Entry) VaiTyLF.this.vo5p9AUA.get(this.njNibPNp) : (Map.Entry) eszJ2B0a().next();
        }

        public final Iterator eszJ2B0a() {
            if (this.gmzPK == null) {
                this.gmzPK = VaiTyLF.this.gmzPK.entrySet().iterator();
            }
            return this.gmzPK;
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.njNibPNp + 1 < VaiTyLF.this.vo5p9AUA.size() || (!VaiTyLF.this.gmzPK.isEmpty() && eszJ2B0a().hasNext());
        }

        @Override // java.util.Iterator
        public void remove() {
            if (!this.vo5p9AUA) {
                throw new IllegalStateException("remove() was called before next()");
            }
            this.vo5p9AUA = false;
            VaiTyLF.this.qLLw0g();
            if (this.njNibPNp >= VaiTyLF.this.vo5p9AUA.size()) {
                eszJ2B0a().remove();
                return;
            }
            VaiTyLF vaiTyLF = VaiTyLF.this;
            int i10 = this.njNibPNp;
            this.njNibPNp = i10 - 1;
            vaiTyLF.c1pvtY(i10);
        }

        public /* synthetic */ XbU7b(VaiTyLF vaiTyLF, MY3jR mY3jR) {
            this();
        }
    }

    public VaiTyLF(int i10) {
        this.njNibPNp = i10;
        this.vo5p9AUA = Collections.EMPTY_LIST;
        Map map = Collections.EMPTY_MAP;
        this.gmzPK = map;
        this.fdmP9GD = map;
    }
}
