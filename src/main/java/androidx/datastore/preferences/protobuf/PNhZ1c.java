package androidx.datastore.preferences.protobuf;

import java.util.AbstractMap;
import java.util.AbstractSet;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.SortedMap;
import java.util.TreeMap;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public abstract class PNhZ1c extends AbstractMap {
    public volatile RFQ3AA8 fdmP9GD;
    public boolean gmzPK;
    public List njNibPNp;
    public Map vo5p9AUA;
    public Map xINpNt2d;
    public volatile XbU7b zYD7SXW6;

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes7.dex */
    public class LNd998w implements Map.Entry, Comparable {
        public final Comparable njNibPNp;
        public Object vo5p9AUA;

        public LNd998w(PNhZ1c pNhZ1c, Map.Entry entry) {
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
        public int compareTo(LNd998w lNd998w) {
            return getKey().compareTo(lNd998w.getKey());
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
            PNhZ1c.this.qLLw0g();
            Object obj2 = this.vo5p9AUA;
            this.vo5p9AUA = obj;
            return obj2;
        }

        public String toString() {
            return this.njNibPNp + p497q7.SFMiYa.EQUAL_TO + this.vo5p9AUA;
        }

        public LNd998w(Comparable comparable, Object obj) {
            this.njNibPNp = comparable;
            this.vo5p9AUA = obj;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class MY3jR extends PNhZ1c {
        public MY3jR() {
            super(null);
        }

        @Override // androidx.datastore.preferences.protobuf.PNhZ1c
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

        @Override // java.util.AbstractMap, java.util.Map
        public /* bridge */ /* synthetic */ Object put(Object obj, Object obj2) {
            return super.sMxPLer((Comparable) obj, obj2);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes7.dex */
    public class RFQ3AA8 extends XbU7b {
        public RFQ3AA8() {
            super(PNhZ1c.this, null);
        }

        @Override // androidx.datastore.preferences.protobuf.PNhZ1c.XbU7b, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        public Iterator iterator() {
            return new AAnYcst(PNhZ1c.this, null);
        }

        public /* synthetic */ RFQ3AA8(PNhZ1c pNhZ1c, MY3jR mY3jR) {
            this();
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes7.dex */
    public class XbU7b extends AbstractSet {
        public XbU7b() {
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        /* JADX INFO: renamed from: aXYSYCVY, reason: merged with bridge method [inline-methods] */
        public boolean add(Map.Entry entry) {
            if (contains(entry)) {
                return false;
            }
            PNhZ1c.this.sMxPLer((Comparable) entry.getKey(), entry.getValue());
            return true;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public void clear() {
            PNhZ1c.this.clear();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean contains(Object obj) {
            Map.Entry entry = (Map.Entry) obj;
            Object obj2 = PNhZ1c.this.get(entry.getKey());
            Object value = entry.getValue();
            if (obj2 != value) {
                return obj2 != null && obj2.equals(value);
            }
            return true;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        public Iterator iterator() {
            return new N1vNRFSd(PNhZ1c.this, null);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean remove(Object obj) {
            Map.Entry entry = (Map.Entry) obj;
            if (!contains(entry)) {
                return false;
            }
            PNhZ1c.this.remove(entry.getKey());
            return true;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public int size() {
            return PNhZ1c.this.size();
        }

        public /* synthetic */ XbU7b(PNhZ1c pNhZ1c, MY3jR mY3jR) {
            this();
        }
    }

    public /* synthetic */ PNhZ1c(MY3jR mY3jR) {
        this();
    }

    public static PNhZ1c bsO5Vo() {
        return new MY3jR();
    }

    public final Object c1pvtY(int i10) {
        qLLw0g();
        Object value = ((LNd998w) this.njNibPNp.remove(i10)).getValue();
        if (!this.vo5p9AUA.isEmpty()) {
            Iterator it2 = rtsRj().entrySet().iterator();
            this.njNibPNp.add(new LNd998w(this, (Map.Entry) it2.next()));
            it2.remove();
        }
        return value;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public void clear() {
        qLLw0g();
        if (!this.njNibPNp.isEmpty()) {
            this.njNibPNp.clear();
        }
        if (this.vo5p9AUA.isEmpty()) {
            return;
        }
        this.vo5p9AUA.clear();
    }

    @Override // java.util.AbstractMap, java.util.Map
    public boolean containsKey(Object obj) {
        Comparable comparable = (Comparable) obj;
        return zPJpxWz(comparable) >= 0 || this.vo5p9AUA.containsKey(comparable);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public Set entrySet() {
        if (this.zYD7SXW6 == null) {
            this.zYD7SXW6 = new XbU7b(this, null);
        }
        return this.zYD7SXW6;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof PNhZ1c)) {
            return super.equals(obj);
        }
        PNhZ1c pNhZ1c = (PNhZ1c) obj;
        int size = size();
        if (size != pNhZ1c.size()) {
            return false;
        }
        int iYxejkub = yxejkub();
        if (iYxejkub != pNhZ1c.yxejkub()) {
            return entrySet().equals(pNhZ1c.entrySet());
        }
        for (int i10 = 0; i10 < iYxejkub; i10++) {
            if (!uYRSwDm(i10).equals(pNhZ1c.uYRSwDm(i10))) {
                return false;
            }
        }
        if (iYxejkub != size) {
            return this.vo5p9AUA.equals(pNhZ1c.vo5p9AUA);
        }
        return true;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public Object get(Object obj) {
        Comparable comparable = (Comparable) obj;
        int iZPJpxWz = zPJpxWz(comparable);
        return iZPJpxWz >= 0 ? ((LNd998w) this.njNibPNp.get(iZPJpxWz)).getValue() : this.vo5p9AUA.get(comparable);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public int hashCode() {
        int iYxejkub = yxejkub();
        int iHashCode = 0;
        for (int i10 = 0; i10 < iYxejkub; i10++) {
            iHashCode += ((LNd998w) this.njNibPNp.get(i10)).hashCode();
        }
        return rJCQt16() > 0 ? iHashCode + this.vo5p9AUA.hashCode() : iHashCode;
    }

    public Iterable jAM6dcNA() {
        return this.vo5p9AUA.isEmpty() ? Collections.EMPTY_SET : this.vo5p9AUA.entrySet();
    }

    public void n84TFkA9() {
        if (this.gmzPK) {
            return;
        }
        this.vo5p9AUA = this.vo5p9AUA.isEmpty() ? Collections.EMPTY_MAP : Collections.unmodifiableMap(this.vo5p9AUA);
        this.xINpNt2d = this.xINpNt2d.isEmpty() ? Collections.EMPTY_MAP : Collections.unmodifiableMap(this.xINpNt2d);
        this.gmzPK = true;
    }

    public boolean oyaOvpOs() {
        return this.gmzPK;
    }

    public Set q1ORKN() {
        if (this.fdmP9GD == null) {
            this.fdmP9GD = new RFQ3AA8(this, null);
        }
        return this.fdmP9GD;
    }

    public final void qLLw0g() {
        if (this.gmzPK) {
            throw new UnsupportedOperationException();
        }
    }

    public int rJCQt16() {
        return this.vo5p9AUA.size();
    }

    @Override // java.util.AbstractMap, java.util.Map
    public Object remove(Object obj) {
        qLLw0g();
        Comparable comparable = (Comparable) obj;
        int iZPJpxWz = zPJpxWz(comparable);
        if (iZPJpxWz >= 0) {
            return c1pvtY(iZPJpxWz);
        }
        if (this.vo5p9AUA.isEmpty()) {
            return null;
        }
        return this.vo5p9AUA.remove(comparable);
    }

    public final SortedMap rtsRj() {
        qLLw0g();
        if (this.vo5p9AUA.isEmpty() && !(this.vo5p9AUA instanceof TreeMap)) {
            TreeMap treeMap = new TreeMap();
            this.vo5p9AUA = treeMap;
            this.xINpNt2d = treeMap.descendingMap();
        }
        return (SortedMap) this.vo5p9AUA;
    }

    public Object sMxPLer(Comparable comparable, Object obj) {
        qLLw0g();
        int iZPJpxWz = zPJpxWz(comparable);
        if (iZPJpxWz >= 0) {
            return ((LNd998w) this.njNibPNp.get(iZPJpxWz)).setValue(obj);
        }
        uTIfLNK0();
        int i10 = -(iZPJpxWz + 1);
        if (i10 >= 16) {
            return rtsRj().put(comparable, obj);
        }
        if (this.njNibPNp.size() == 16) {
            LNd998w lNd998w = (LNd998w) this.njNibPNp.remove(15);
            rtsRj().put(lNd998w.getKey(), lNd998w.getValue());
        }
        this.njNibPNp.add(i10, new LNd998w(comparable, obj));
        return null;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public int size() {
        return this.njNibPNp.size() + this.vo5p9AUA.size();
    }

    public final void uTIfLNK0() {
        qLLw0g();
        if (!this.njNibPNp.isEmpty() || (this.njNibPNp instanceof ArrayList)) {
            return;
        }
        this.njNibPNp = new ArrayList(16);
    }

    public Map.Entry uYRSwDm(int i10) {
        return (Map.Entry) this.njNibPNp.get(i10);
    }

    public int yxejkub() {
        return this.njNibPNp.size();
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
        int size = this.njNibPNp.size();
        int i13 = size - 1;
        if (i13 < 0) {
            i10 = 0;
            while (i10 <= i13) {
                i12 = (i10 + i13) / 2;
                iCompareTo = comparable.compareTo(((LNd998w) this.njNibPNp.get(i12)).getKey());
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
            int iCompareTo2 = comparable.compareTo(((LNd998w) this.njNibPNp.get(i13)).getKey());
            if (iCompareTo2 > 0) {
                i11 = size + 1;
            } else {
                if (iCompareTo2 == 0) {
                    return i13;
                }
                i10 = 0;
                while (i10 <= i13) {
                    i12 = (i10 + i13) / 2;
                    iCompareTo = comparable.compareTo(((LNd998w) this.njNibPNp.get(i12)).getKey());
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
    /* JADX INFO: loaded from: classes7.dex */
    public class AAnYcst implements Iterator {
        public int njNibPNp;
        public Iterator vo5p9AUA;

        public AAnYcst() {
            this.njNibPNp = PNhZ1c.this.njNibPNp.size();
        }

        @Override // java.util.Iterator
        /* JADX INFO: renamed from: aXYSYCVY, reason: merged with bridge method [inline-methods] */
        public Map.Entry next() {
            if (eszJ2B0a().hasNext()) {
                return (Map.Entry) eszJ2B0a().next();
            }
            List list = PNhZ1c.this.njNibPNp;
            int i10 = this.njNibPNp - 1;
            this.njNibPNp = i10;
            return (Map.Entry) list.get(i10);
        }

        public final Iterator eszJ2B0a() {
            if (this.vo5p9AUA == null) {
                this.vo5p9AUA = PNhZ1c.this.xINpNt2d.entrySet().iterator();
            }
            return this.vo5p9AUA;
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            int i10 = this.njNibPNp;
            return (i10 > 0 && i10 <= PNhZ1c.this.njNibPNp.size()) || eszJ2B0a().hasNext();
        }

        @Override // java.util.Iterator
        public void remove() {
            throw new UnsupportedOperationException();
        }

        public /* synthetic */ AAnYcst(PNhZ1c pNhZ1c, MY3jR mY3jR) {
            this();
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes7.dex */
    public class N1vNRFSd implements Iterator {
        public Iterator gmzPK;
        public int njNibPNp;
        public boolean vo5p9AUA;

        public N1vNRFSd() {
            this.njNibPNp = -1;
        }

        @Override // java.util.Iterator
        /* JADX INFO: renamed from: aXYSYCVY, reason: merged with bridge method [inline-methods] */
        public Map.Entry next() {
            this.vo5p9AUA = true;
            int i10 = this.njNibPNp + 1;
            this.njNibPNp = i10;
            return i10 < PNhZ1c.this.njNibPNp.size() ? (Map.Entry) PNhZ1c.this.njNibPNp.get(this.njNibPNp) : (Map.Entry) eszJ2B0a().next();
        }

        public final Iterator eszJ2B0a() {
            if (this.gmzPK == null) {
                this.gmzPK = PNhZ1c.this.vo5p9AUA.entrySet().iterator();
            }
            return this.gmzPK;
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.njNibPNp + 1 < PNhZ1c.this.njNibPNp.size() || (!PNhZ1c.this.vo5p9AUA.isEmpty() && eszJ2B0a().hasNext());
        }

        @Override // java.util.Iterator
        public void remove() {
            if (!this.vo5p9AUA) {
                throw new IllegalStateException("remove() was called before next()");
            }
            this.vo5p9AUA = false;
            PNhZ1c.this.qLLw0g();
            if (this.njNibPNp >= PNhZ1c.this.njNibPNp.size()) {
                eszJ2B0a().remove();
                return;
            }
            PNhZ1c pNhZ1c = PNhZ1c.this;
            int i10 = this.njNibPNp;
            this.njNibPNp = i10 - 1;
            pNhZ1c.c1pvtY(i10);
        }

        public /* synthetic */ N1vNRFSd(PNhZ1c pNhZ1c, MY3jR mY3jR) {
            this();
        }
    }

    public PNhZ1c() {
        this.njNibPNp = Collections.EMPTY_LIST;
        Map map = Collections.EMPTY_MAP;
        this.vo5p9AUA = map;
        this.xINpNt2d = map;
    }
}
