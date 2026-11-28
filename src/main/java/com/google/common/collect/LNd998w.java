package com.google.common.collect;

import java.io.Serializable;
import java.util.AbstractCollection;
import java.util.Collection;
import java.util.Collections;
import java.util.Comparator;
import java.util.ConcurrentModificationException;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.Map;
import java.util.NavigableMap;
import java.util.NavigableSet;
import java.util.Objects;
import java.util.RandomAccess;
import java.util.Set;
import java.util.SortedMap;
import java.util.SortedSet;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public abstract class LNd998w extends com.google.common.collect.W7Cnq5 implements Serializable {
    private static final long serialVersionUID = 2447537837011683357L;
    private transient Map<Object, Collection<Object>> map;
    private transient int totalSize;

    /* JADX INFO: compiled from: Obfuscated */
    public class AAnYcst extends AbstractC0870LNd998w {
        public AAnYcst() {
            super();
        }

        @Override // com.google.common.collect.LNd998w.AbstractC0870LNd998w
        /* JADX INFO: renamed from: aXYSYCVY, reason: merged with bridge method [inline-methods] */
        public Map.Entry eszJ2B0a(Object obj, Object obj2) {
            return IWF8xU2q.ivfTYNl(obj, obj2);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class GU39Hcg extends Bv3FS implements RandomAccess {
        public GU39Hcg(Object obj, List list, Lx1jI lx1jI) {
            super(obj, list, lx1jI);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class HicDZW extends RFQ3AA8 implements SortedMap {
        public SortedSet xINpNt2d;

        public HicDZW(SortedMap sortedMap) {
            super(sortedMap);
        }

        @Override // java.util.SortedMap
        public Comparator comparator() {
            return q1ORKN().comparator();
        }

        @Override // java.util.SortedMap
        public Object firstKey() {
            return q1ORKN().firstKey();
        }

        @Override // java.util.SortedMap
        public SortedMap headMap(Object obj) {
            return LNd998w.this.new HicDZW(q1ORKN().headMap(obj));
        }

        @Override // java.util.SortedMap
        public Object lastKey() {
            return q1ORKN().lastKey();
        }

        public SortedMap q1ORKN() {
            return (SortedMap) this.gmzPK;
        }

        @Override // com.google.common.collect.LNd998w.RFQ3AA8, java.util.AbstractMap, java.util.Map, java.util.SortedMap
        /* JADX INFO: renamed from: qLLw0g, reason: merged with bridge method [inline-methods] */
        public SortedSet keySet() {
            SortedSet sortedSet = this.xINpNt2d;
            if (sortedSet != null) {
                return sortedSet;
            }
            SortedSet sortedSetZPJpxWz = zPJpxWz();
            this.xINpNt2d = sortedSetZPJpxWz;
            return sortedSetZPJpxWz;
        }

        @Override // java.util.SortedMap
        public SortedMap subMap(Object obj, Object obj2) {
            return LNd998w.this.new HicDZW(q1ORKN().subMap(obj, obj2));
        }

        @Override // java.util.SortedMap
        public SortedMap tailMap(Object obj) {
            return LNd998w.this.new HicDZW(q1ORKN().tailMap(obj));
        }

        public SortedSet zPJpxWz() {
            return LNd998w.this.new JQAVH(q1ORKN());
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class JQAVH extends N1vNRFSd implements SortedSet {
        public JQAVH(SortedMap sortedMap) {
            super(sortedMap);
        }

        @Override // java.util.SortedSet
        public Comparator comparator() {
            return eLbhX59K().comparator();
        }

        public SortedMap eLbhX59K() {
            return (SortedMap) super.eLbhX59K();
        }

        @Override // java.util.SortedSet
        public Object first() {
            return eLbhX59K().firstKey();
        }

        @Override // java.util.SortedSet
        public SortedSet headSet(Object obj) {
            return LNd998w.this.new JQAVH(eLbhX59K().headMap(obj));
        }

        @Override // java.util.SortedSet
        public Object last() {
            return eLbhX59K().lastKey();
        }

        @Override // java.util.SortedSet
        public SortedSet subSet(Object obj, Object obj2) {
            return LNd998w.this.new JQAVH(eLbhX59K().subMap(obj, obj2));
        }

        @Override // java.util.SortedSet
        public SortedSet tailSet(Object obj) {
            return LNd998w.this.new JQAVH(eLbhX59K().tailMap(obj));
        }
    }

    /* JADX INFO: renamed from: com.google.common.collect.LNd998w$LNd998w, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Obfuscated */
    public abstract class AbstractC0870LNd998w implements Iterator {
        public final Iterator njNibPNp;
        public Object vo5p9AUA = null;
        public Collection gmzPK = null;
        public Iterator zYD7SXW6 = DfHk7.rjljd6i();

        public AbstractC0870LNd998w() {
            this.njNibPNp = LNd998w.this.map.entrySet().iterator();
        }

        public abstract Object eszJ2B0a(Object obj, Object obj2);

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.njNibPNp.hasNext() || this.zYD7SXW6.hasNext();
        }

        @Override // java.util.Iterator
        public Object next() {
            if (!this.zYD7SXW6.hasNext()) {
                Map.Entry entry = (Map.Entry) this.njNibPNp.next();
                this.vo5p9AUA = entry.getKey();
                Collection collection = (Collection) entry.getValue();
                this.gmzPK = collection;
                this.zYD7SXW6 = collection.iterator();
            }
            return eszJ2B0a(PUGL0nwi.eszJ2B0a(this.vo5p9AUA), this.zYD7SXW6.next());
        }

        @Override // java.util.Iterator
        public void remove() {
            this.zYD7SXW6.remove();
            Collection collection = this.gmzPK;
            Objects.requireNonNull(collection);
            if (collection.isEmpty()) {
                this.njNibPNp.remove();
            }
            LNd998w.access$210(LNd998w.this);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class N1vNRFSd extends IWF8xU2q.W7Cnq5 {

        /* JADX INFO: compiled from: Obfuscated */
        public class MY3jR implements Iterator {
            public final /* synthetic */ N1vNRFSd gmzPK;
            public Map.Entry njNibPNp;
            public final /* synthetic */ Iterator vo5p9AUA;

            public MY3jR(N1vNRFSd n1vNRFSd, Iterator it2) {
                this.vo5p9AUA = it2;
                this.gmzPK = n1vNRFSd;
            }

            @Override // java.util.Iterator
            public boolean hasNext() {
                return this.vo5p9AUA.hasNext();
            }

            @Override // java.util.Iterator
            public Object next() {
                Map.Entry entry = (Map.Entry) this.vo5p9AUA.next();
                this.njNibPNp = entry;
                return entry.getKey();
            }

            @Override // java.util.Iterator
            public void remove() {
                com.google.common.base.O5Z56VT6.oyaOvpOs(this.njNibPNp != null, "no calls to next() since the last call to remove()");
                Collection collection = (Collection) this.njNibPNp.getValue();
                this.vo5p9AUA.remove();
                LNd998w.access$220(LNd998w.this, collection.size());
                collection.clear();
                this.njNibPNp = null;
            }
        }

        public N1vNRFSd(Map map) {
            super(map);
        }

        @Override // com.google.common.collect.IWF8xU2q.W7Cnq5, java.util.AbstractCollection, java.util.Collection, java.util.Set
        public void clear() {
            DfHk7.eLbhX59K(iterator());
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean containsAll(Collection collection) {
            return eLbhX59K().keySet().containsAll(collection);
        }

        @Override // java.util.AbstractSet, java.util.Collection, java.util.Set
        public boolean equals(Object obj) {
            return this == obj || eLbhX59K().keySet().equals(obj);
        }

        @Override // java.util.AbstractSet, java.util.Collection, java.util.Set
        public int hashCode() {
            return eLbhX59K().keySet().hashCode();
        }

        @Override // com.google.common.collect.IWF8xU2q.W7Cnq5, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        public Iterator iterator() {
            return new MY3jR(this, eLbhX59K().entrySet().iterator());
        }

        @Override // com.google.common.collect.IWF8xU2q.W7Cnq5, java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean remove(Object obj) {
            int size;
            Collection collection = (Collection) eLbhX59K().remove(obj);
            if (collection != null) {
                size = collection.size();
                collection.clear();
                LNd998w.access$220(LNd998w.this, size);
            } else {
                size = 0;
            }
            return size > 0;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class RFQ3AA8 extends IWF8xU2q.Lx1jI {
        public final transient Map gmzPK;

        /* JADX INFO: compiled from: Obfuscated */
        public class AAnYcst implements Iterator {
            public final Iterator njNibPNp;
            public Collection vo5p9AUA;

            public AAnYcst() {
                this.njNibPNp = RFQ3AA8.this.gmzPK.entrySet().iterator();
            }

            @Override // java.util.Iterator
            /* JADX INFO: renamed from: eszJ2B0a, reason: merged with bridge method [inline-methods] */
            public Map.Entry next() {
                Map.Entry entry = (Map.Entry) this.njNibPNp.next();
                this.vo5p9AUA = (Collection) entry.getValue();
                return RFQ3AA8.this.rjljd6i(entry);
            }

            @Override // java.util.Iterator
            public boolean hasNext() {
                return this.njNibPNp.hasNext();
            }

            @Override // java.util.Iterator
            public void remove() {
                com.google.common.base.O5Z56VT6.oyaOvpOs(this.vo5p9AUA != null, "no calls to next() since the last call to remove()");
                this.njNibPNp.remove();
                LNd998w.access$220(LNd998w.this, this.vo5p9AUA.size());
                this.vo5p9AUA.clear();
                this.vo5p9AUA = null;
            }
        }

        /* JADX INFO: compiled from: Obfuscated */
        public class MY3jR extends IWF8xU2q.N1vNRFSd {
            public MY3jR() {
            }

            @Override // com.google.common.collect.IWF8xU2q.N1vNRFSd
            public Map aXYSYCVY() {
                return RFQ3AA8.this;
            }

            @Override // com.google.common.collect.IWF8xU2q.N1vNRFSd, java.util.AbstractCollection, java.util.Collection, java.util.Set
            public boolean contains(Object obj) {
                return ZIAa4n.eLbhX59K(RFQ3AA8.this.gmzPK.entrySet(), obj);
            }

            @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
            public Iterator iterator() {
                return RFQ3AA8.this.new AAnYcst();
            }

            @Override // com.google.common.collect.IWF8xU2q.N1vNRFSd, java.util.AbstractCollection, java.util.Collection, java.util.Set
            public boolean remove(Object obj) {
                if (!contains(obj)) {
                    return false;
                }
                Map.Entry entry = (Map.Entry) obj;
                Objects.requireNonNull(entry);
                LNd998w.this.removeValuesForKey(entry.getKey());
                return true;
            }
        }

        public RFQ3AA8(Map map) {
            this.gmzPK = map;
        }

        @Override // java.util.AbstractMap, java.util.Map
        public void clear() {
            if (this.gmzPK == LNd998w.this.map) {
                LNd998w.this.clear();
            } else {
                DfHk7.eLbhX59K(new AAnYcst());
            }
        }

        @Override // java.util.AbstractMap, java.util.Map
        public boolean containsKey(Object obj) {
            return IWF8xU2q.uYRSwDm(this.gmzPK, obj);
        }

        @Override // java.util.AbstractMap, java.util.Map
        /* JADX INFO: renamed from: dUI84, reason: merged with bridge method [inline-methods] */
        public Collection get(Object obj) {
            Collection<Object> collection = (Collection) IWF8xU2q.yxejkub(this.gmzPK, obj);
            if (collection == null) {
                return null;
            }
            return LNd998w.this.wrapCollection(obj, collection);
        }

        @Override // java.util.AbstractMap, java.util.Map
        public boolean equals(Object obj) {
            return this == obj || this.gmzPK.equals(obj);
        }

        @Override // com.google.common.collect.IWF8xU2q.Lx1jI
        public Set eszJ2B0a() {
            return new MY3jR();
        }

        @Override // java.util.AbstractMap, java.util.Map
        public int hashCode() {
            return this.gmzPK.hashCode();
        }

        @Override // java.util.AbstractMap, java.util.Map, java.util.SortedMap
        public Set keySet() {
            return LNd998w.this.keySet();
        }

        @Override // java.util.AbstractMap, java.util.Map
        /* JADX INFO: renamed from: oZ7qYn, reason: merged with bridge method [inline-methods] */
        public Collection remove(Object obj) {
            Collection<? extends Object> collection = (Collection) this.gmzPK.remove(obj);
            if (collection == null) {
                return null;
            }
            Collection<Object> collectionCreateCollection = LNd998w.this.createCollection();
            collectionCreateCollection.addAll(collection);
            LNd998w.access$220(LNd998w.this, collection.size());
            collection.clear();
            return collectionCreateCollection;
        }

        public Map.Entry rjljd6i(Map.Entry entry) {
            Object key = entry.getKey();
            return IWF8xU2q.ivfTYNl(key, LNd998w.this.wrapCollection(key, (Collection) entry.getValue()));
        }

        @Override // java.util.AbstractMap, java.util.Map
        public int size() {
            return this.gmzPK.size();
        }

        @Override // java.util.AbstractMap
        public String toString() {
            return this.gmzPK.toString();
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class SFMiYa extends Lx1jI implements Set {
        public SFMiYa(Object obj, Set set) {
            super(obj, set, null);
        }

        @Override // com.google.common.collect.LNd998w.Lx1jI, java.util.AbstractCollection, java.util.Collection
        public boolean removeAll(Collection collection) {
            if (collection.isEmpty()) {
                return false;
            }
            int size = size();
            boolean zRjljd6i = NrgHOGN.rjljd6i((Set) this.vo5p9AUA, collection);
            if (zRjljd6i) {
                LNd998w.access$212(LNd998w.this, this.vo5p9AUA.size() - size);
                qLLw0g();
            }
            return zRjljd6i;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class U080F extends Lx1jI implements SortedSet {
        public U080F(Object obj, SortedSet sortedSet, Lx1jI lx1jI) {
            super(obj, sortedSet, lx1jI);
        }

        @Override // java.util.SortedSet
        public Comparator comparator() {
            return q1ORKN().comparator();
        }

        @Override // java.util.SortedSet
        public Object first() {
            dUI84();
            return q1ORKN().first();
        }

        @Override // java.util.SortedSet
        public SortedSet headSet(Object obj) {
            dUI84();
            return LNd998w.this.new U080F(ivfTYNl(), q1ORKN().headSet(obj), eLbhX59K() == null ? this : eLbhX59K());
        }

        @Override // java.util.SortedSet
        public Object last() {
            dUI84();
            return q1ORKN().last();
        }

        public SortedSet q1ORKN() {
            return (SortedSet) zDWsfFRp();
        }

        @Override // java.util.SortedSet
        public SortedSet subSet(Object obj, Object obj2) {
            dUI84();
            return LNd998w.this.new U080F(ivfTYNl(), q1ORKN().subSet(obj, obj2), eLbhX59K() == null ? this : eLbhX59K());
        }

        @Override // java.util.SortedSet
        public SortedSet tailSet(Object obj) {
            dUI84();
            return LNd998w.this.new U080F(ivfTYNl(), q1ORKN().tailSet(obj), eLbhX59K() == null ? this : eLbhX59K());
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class VVpVRy extends U080F implements NavigableSet {
        public VVpVRy(Object obj, NavigableSet navigableSet, Lx1jI lx1jI) {
            super(obj, navigableSet, lx1jI);
        }

        @Override // java.util.NavigableSet
        public Object ceiling(Object obj) {
            return q1ORKN().ceiling(obj);
        }

        @Override // java.util.NavigableSet
        public Iterator descendingIterator() {
            return new Lx1jI.MY3jR(q1ORKN().descendingIterator());
        }

        @Override // java.util.NavigableSet
        public NavigableSet descendingSet() {
            return mTWLV(q1ORKN().descendingSet());
        }

        @Override // java.util.NavigableSet
        public Object floor(Object obj) {
            return q1ORKN().floor(obj);
        }

        @Override // java.util.NavigableSet
        public NavigableSet headSet(Object obj, boolean z10) {
            return mTWLV(q1ORKN().headSet(obj, z10));
        }

        @Override // java.util.NavigableSet
        public Object higher(Object obj) {
            return q1ORKN().higher(obj);
        }

        @Override // java.util.NavigableSet
        public Object lower(Object obj) {
            return q1ORKN().lower(obj);
        }

        public final NavigableSet mTWLV(NavigableSet navigableSet) {
            return LNd998w.this.new VVpVRy(this.njNibPNp, navigableSet, eLbhX59K() == null ? this : eLbhX59K());
        }

        @Override // java.util.NavigableSet
        public Object pollFirst() {
            return DfHk7.rJCQt16(iterator());
        }

        @Override // java.util.NavigableSet
        public Object pollLast() {
            return DfHk7.rJCQt16(descendingIterator());
        }

        @Override // java.util.NavigableSet
        public NavigableSet subSet(Object obj, boolean z10, Object obj2, boolean z11) {
            return mTWLV(q1ORKN().subSet(obj, z10, obj2, z11));
        }

        @Override // java.util.NavigableSet
        public NavigableSet tailSet(Object obj, boolean z10) {
            return mTWLV(q1ORKN().tailSet(obj, z10));
        }

        @Override // com.google.common.collect.LNd998w.U080F
        /* JADX INFO: renamed from: yxejkub, reason: merged with bridge method [inline-methods] */
        public NavigableSet q1ORKN() {
            return (NavigableSet) super.q1ORKN();
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public final class W7Cnq5 extends JQAVH implements NavigableSet {
        public W7Cnq5(NavigableMap navigableMap) {
            super(navigableMap);
        }

        @Override // java.util.NavigableSet
        public Object ceiling(Object obj) {
            return eLbhX59K().ceilingKey(obj);
        }

        @Override // com.google.common.collect.LNd998w.JQAVH, java.util.SortedSet
        /* JADX INFO: renamed from: dUI84, reason: merged with bridge method [inline-methods] */
        public NavigableSet subSet(Object obj, Object obj2) {
            return subSet(obj, true, obj2, false);
        }

        @Override // java.util.NavigableSet
        public Iterator descendingIterator() {
            return descendingSet().iterator();
        }

        @Override // java.util.NavigableSet
        public NavigableSet descendingSet() {
            return LNd998w.this.new W7Cnq5(eLbhX59K().descendingMap());
        }

        @Override // java.util.NavigableSet
        public Object floor(Object obj) {
            return eLbhX59K().floorKey(obj);
        }

        @Override // java.util.NavigableSet
        public Object higher(Object obj) {
            return eLbhX59K().higherKey(obj);
        }

        @Override // com.google.common.collect.LNd998w.JQAVH
        /* JADX INFO: renamed from: ivfTYNl, reason: merged with bridge method [inline-methods] */
        public NavigableMap eLbhX59K() {
            return (NavigableMap) super.eLbhX59K();
        }

        @Override // java.util.NavigableSet
        public Object lower(Object obj) {
            return eLbhX59K().lowerKey(obj);
        }

        @Override // java.util.NavigableSet
        public Object pollFirst() {
            return DfHk7.rJCQt16(iterator());
        }

        @Override // java.util.NavigableSet
        public Object pollLast() {
            return DfHk7.rJCQt16(descendingIterator());
        }

        @Override // com.google.common.collect.LNd998w.JQAVH, java.util.SortedSet
        /* JADX INFO: renamed from: qLLw0g, reason: merged with bridge method [inline-methods] */
        public NavigableSet tailSet(Object obj) {
            return tailSet(obj, true);
        }

        @Override // com.google.common.collect.LNd998w.JQAVH, java.util.SortedSet
        /* JADX INFO: renamed from: zDWsfFRp, reason: merged with bridge method [inline-methods] */
        public NavigableSet headSet(Object obj) {
            return headSet(obj, false);
        }

        @Override // java.util.NavigableSet
        public NavigableSet headSet(Object obj, boolean z10) {
            return LNd998w.this.new W7Cnq5(eLbhX59K().headMap(obj, z10));
        }

        @Override // java.util.NavigableSet
        public NavigableSet subSet(Object obj, boolean z10, Object obj2, boolean z11) {
            return LNd998w.this.new W7Cnq5(eLbhX59K().subMap(obj, z10, obj2, z11));
        }

        @Override // java.util.NavigableSet
        public NavigableSet tailSet(Object obj, boolean z10) {
            return LNd998w.this.new W7Cnq5(eLbhX59K().tailMap(obj, z10));
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public final class XbU7b extends HicDZW implements NavigableMap {
        public XbU7b(NavigableMap navigableMap) {
            super(navigableMap);
        }

        @Override // java.util.NavigableMap
        public Map.Entry ceilingEntry(Object obj) {
            Map.Entry entryCeilingEntry = q1ORKN().ceilingEntry(obj);
            if (entryCeilingEntry == null) {
                return null;
            }
            return rjljd6i(entryCeilingEntry);
        }

        @Override // java.util.NavigableMap
        public Object ceilingKey(Object obj) {
            return q1ORKN().ceilingKey(obj);
        }

        @Override // java.util.NavigableMap
        public NavigableSet descendingKeySet() {
            return descendingMap().navigableKeySet();
        }

        @Override // java.util.NavigableMap
        public NavigableMap descendingMap() {
            return LNd998w.this.new XbU7b(q1ORKN().descendingMap());
        }

        @Override // java.util.NavigableMap
        public Map.Entry firstEntry() {
            Map.Entry entryFirstEntry = q1ORKN().firstEntry();
            if (entryFirstEntry == null) {
                return null;
            }
            return rjljd6i(entryFirstEntry);
        }

        @Override // java.util.NavigableMap
        public Map.Entry floorEntry(Object obj) {
            Map.Entry entryFloorEntry = q1ORKN().floorEntry(obj);
            if (entryFloorEntry == null) {
                return null;
            }
            return rjljd6i(entryFloorEntry);
        }

        @Override // java.util.NavigableMap
        public Object floorKey(Object obj) {
            return q1ORKN().floorKey(obj);
        }

        @Override // java.util.NavigableMap
        public Map.Entry higherEntry(Object obj) {
            Map.Entry entryHigherEntry = q1ORKN().higherEntry(obj);
            if (entryHigherEntry == null) {
                return null;
            }
            return rjljd6i(entryHigherEntry);
        }

        @Override // java.util.NavigableMap
        public Object higherKey(Object obj) {
            return q1ORKN().higherKey(obj);
        }

        @Override // com.google.common.collect.LNd998w.HicDZW
        /* JADX INFO: renamed from: jAM6dcNA, reason: merged with bridge method [inline-methods] */
        public NavigableMap q1ORKN() {
            return (NavigableMap) super.q1ORKN();
        }

        @Override // java.util.NavigableMap
        public Map.Entry lastEntry() {
            Map.Entry entryLastEntry = q1ORKN().lastEntry();
            if (entryLastEntry == null) {
                return null;
            }
            return rjljd6i(entryLastEntry);
        }

        @Override // java.util.NavigableMap
        public Map.Entry lowerEntry(Object obj) {
            Map.Entry entryLowerEntry = q1ORKN().lowerEntry(obj);
            if (entryLowerEntry == null) {
                return null;
            }
            return rjljd6i(entryLowerEntry);
        }

        @Override // java.util.NavigableMap
        public Object lowerKey(Object obj) {
            return q1ORKN().lowerKey(obj);
        }

        @Override // java.util.NavigableMap
        public NavigableSet navigableKeySet() {
            return keySet();
        }

        @Override // com.google.common.collect.LNd998w.HicDZW, java.util.SortedMap
        /* JADX INFO: renamed from: oyaOvpOs, reason: merged with bridge method [inline-methods] */
        public NavigableMap tailMap(Object obj) {
            return tailMap(obj, true);
        }

        @Override // java.util.NavigableMap
        public Map.Entry pollFirstEntry() {
            return rJCQt16(entrySet().iterator());
        }

        @Override // java.util.NavigableMap
        public Map.Entry pollLastEntry() {
            return rJCQt16(descendingMap().entrySet().iterator());
        }

        public Map.Entry rJCQt16(Iterator it2) {
            if (!it2.hasNext()) {
                return null;
            }
            Map.Entry entry = (Map.Entry) it2.next();
            Collection<Object> collectionCreateCollection = LNd998w.this.createCollection();
            collectionCreateCollection.addAll((Collection) entry.getValue());
            it2.remove();
            return IWF8xU2q.ivfTYNl(entry.getKey(), LNd998w.this.unmodifiableCollectionSubclass(collectionCreateCollection));
        }

        @Override // com.google.common.collect.LNd998w.HicDZW, java.util.SortedMap
        /* JADX INFO: renamed from: rtsRj, reason: merged with bridge method [inline-methods] */
        public NavigableMap subMap(Object obj, Object obj2) {
            return subMap(obj, true, obj2, false);
        }

        @Override // com.google.common.collect.LNd998w.HicDZW
        /* JADX INFO: renamed from: uTIfLNK0, reason: merged with bridge method [inline-methods] */
        public NavigableSet zPJpxWz() {
            return LNd998w.this.new W7Cnq5(q1ORKN());
        }

        @Override // com.google.common.collect.LNd998w.HicDZW, java.util.SortedMap
        /* JADX INFO: renamed from: uYRSwDm, reason: merged with bridge method [inline-methods] */
        public NavigableMap headMap(Object obj) {
            return headMap(obj, false);
        }

        @Override // com.google.common.collect.LNd998w.HicDZW
        /* JADX INFO: renamed from: yxejkub, reason: merged with bridge method [inline-methods] */
        public NavigableSet keySet() {
            return (NavigableSet) super.keySet();
        }

        @Override // java.util.NavigableMap
        public NavigableMap headMap(Object obj, boolean z10) {
            return LNd998w.this.new XbU7b(q1ORKN().headMap(obj, z10));
        }

        @Override // java.util.NavigableMap
        public NavigableMap subMap(Object obj, boolean z10, Object obj2, boolean z11) {
            return LNd998w.this.new XbU7b(q1ORKN().subMap(obj, z10, obj2, z11));
        }

        @Override // java.util.NavigableMap
        public NavigableMap tailMap(Object obj, boolean z10) {
            return LNd998w.this.new XbU7b(q1ORKN().tailMap(obj, z10));
        }
    }

    public LNd998w(Map<Object, Collection<Object>> map) {
        com.google.common.base.O5Z56VT6.zDWsfFRp(map.isEmpty());
        this.map = map;
    }

    public static /* synthetic */ int access$208(LNd998w lNd998w) {
        int i10 = lNd998w.totalSize;
        lNd998w.totalSize = i10 + 1;
        return i10;
    }

    public static /* synthetic */ int access$210(LNd998w lNd998w) {
        int i10 = lNd998w.totalSize;
        lNd998w.totalSize = i10 - 1;
        return i10;
    }

    public static /* synthetic */ int access$212(LNd998w lNd998w, int i10) {
        int i11 = lNd998w.totalSize + i10;
        lNd998w.totalSize = i11;
        return i11;
    }

    public static /* synthetic */ int access$220(LNd998w lNd998w, int i10) {
        int i11 = lNd998w.totalSize - i10;
        lNd998w.totalSize = i11;
        return i11;
    }

    private Collection<Object> getOrCreateCollection(Object obj) {
        Collection<Object> collection = this.map.get(obj);
        if (collection != null) {
            return collection;
        }
        Collection<Object> collectionCreateCollection = createCollection(obj);
        this.map.put(obj, collectionCreateCollection);
        return collectionCreateCollection;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static <E> Iterator<E> iteratorOrListIterator(Collection<E> collection) {
        return collection instanceof List ? ((List) collection).listIterator() : collection.iterator();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void removeValuesForKey(Object obj) {
        Collection collection = (Collection) IWF8xU2q.mTWLV(this.map, obj);
        if (collection != null) {
            int size = collection.size();
            collection.clear();
            this.totalSize -= size;
        }
    }

    public Map<Object, Collection<Object>> backingMap() {
        return this.map;
    }

    @Override // com.google.common.collect.Ncz6mJ
    public void clear() {
        Iterator<Collection<Object>> it2 = this.map.values().iterator();
        while (it2.hasNext()) {
            it2.next().clear();
        }
        this.map.clear();
        this.totalSize = 0;
    }

    @Override // com.google.common.collect.Ncz6mJ
    public boolean containsKey(Object obj) {
        return this.map.containsKey(obj);
    }

    @Override // com.google.common.collect.W7Cnq5
    public Map<Object, Collection<Object>> createAsMap() {
        return new RFQ3AA8(this.map);
    }

    public abstract Collection<Object> createCollection();

    public Collection<Object> createCollection(Object obj) {
        return createCollection();
    }

    @Override // com.google.common.collect.W7Cnq5
    public Collection<Map.Entry<Object, Object>> createEntries() {
        return this instanceof XyHtCm ? new com.google.common.collect.W7Cnq5.AAnYcst() : new com.google.common.collect.W7Cnq5.MY3jR();
    }

    @Override // com.google.common.collect.W7Cnq5
    public Set<Object> createKeySet() {
        return new N1vNRFSd(this.map);
    }

    @Override // com.google.common.collect.W7Cnq5
    public QwG7ExJ createKeys() {
        return new Kb9URZ.LNd998w(this);
    }

    public final Map<Object, Collection<Object>> createMaybeNavigableAsMap() {
        Map<Object, Collection<Object>> map = this.map;
        if (map instanceof NavigableMap) {
            return new XbU7b((NavigableMap) this.map);
        }
        return map instanceof SortedMap ? new HicDZW((SortedMap) this.map) : new RFQ3AA8(this.map);
    }

    public final Set<Object> createMaybeNavigableKeySet() {
        Map<Object, Collection<Object>> map = this.map;
        if (map instanceof NavigableMap) {
            return new W7Cnq5((NavigableMap) this.map);
        }
        return map instanceof SortedMap ? new JQAVH((SortedMap) this.map) : new N1vNRFSd(this.map);
    }

    public Collection<Object> createUnmodifiableEmptyCollection() {
        return unmodifiableCollectionSubclass(createCollection());
    }

    @Override // com.google.common.collect.W7Cnq5
    public Collection<Object> createValues() {
        return new com.google.common.collect.W7Cnq5.RFQ3AA8();
    }

    @Override // com.google.common.collect.W7Cnq5, com.google.common.collect.Ncz6mJ
    public Collection<Map.Entry<Object, Object>> entries() {
        return super.entries();
    }

    @Override // com.google.common.collect.W7Cnq5
    public Iterator<Map.Entry<Object, Object>> entryIterator() {
        return new AAnYcst();
    }

    @Override // com.google.common.collect.Ncz6mJ
    public Collection<Object> get(Object obj) {
        Collection<Object> collectionCreateCollection = this.map.get(obj);
        if (collectionCreateCollection == null) {
            collectionCreateCollection = createCollection(obj);
        }
        return wrapCollection(obj, collectionCreateCollection);
    }

    @Override // com.google.common.collect.W7Cnq5, com.google.common.collect.Ncz6mJ
    public boolean put(Object obj, Object obj2) {
        Collection<Object> collection = this.map.get(obj);
        if (collection != null) {
            if (!collection.add(obj2)) {
                return false;
            }
            this.totalSize++;
            return true;
        }
        Collection<Object> collectionCreateCollection = createCollection(obj);
        if (!collectionCreateCollection.add(obj2)) {
            throw new AssertionError("New Collection violated the Collection spec");
        }
        this.totalSize++;
        this.map.put(obj, collectionCreateCollection);
        return true;
    }

    public Collection<Object> removeAll(Object obj) {
        Collection<? extends Object> collection = (Collection) this.map.remove(obj);
        if (collection == null) {
            return createUnmodifiableEmptyCollection();
        }
        Collection<Object> collectionCreateCollection = createCollection();
        collectionCreateCollection.addAll(collection);
        this.totalSize -= collection.size();
        collection.clear();
        return unmodifiableCollectionSubclass(collectionCreateCollection);
    }

    public Collection<Object> replaceValues(Object obj, Iterable<Object> iterable) {
        Iterator<Object> it2 = iterable.iterator();
        if (!it2.hasNext()) {
            return removeAll(obj);
        }
        Collection<? extends Object> orCreateCollection = getOrCreateCollection(obj);
        Collection<Object> collectionCreateCollection = createCollection();
        collectionCreateCollection.addAll(orCreateCollection);
        this.totalSize -= orCreateCollection.size();
        orCreateCollection.clear();
        while (it2.hasNext()) {
            if (orCreateCollection.add(it2.next())) {
                this.totalSize++;
            }
        }
        return unmodifiableCollectionSubclass(collectionCreateCollection);
    }

    public final void setMap(Map<Object, Collection<Object>> map) {
        this.map = map;
        this.totalSize = 0;
        for (Collection<Object> collection : map.values()) {
            com.google.common.base.O5Z56VT6.zDWsfFRp(!collection.isEmpty());
            this.totalSize += collection.size();
        }
    }

    @Override // com.google.common.collect.Ncz6mJ
    public int size() {
        return this.totalSize;
    }

    public <E> Collection<E> unmodifiableCollectionSubclass(Collection<E> collection) {
        return Collections.unmodifiableCollection(collection);
    }

    @Override // com.google.common.collect.W7Cnq5
    public Iterator<Object> valueIterator() {
        return new MY3jR();
    }

    @Override // com.google.common.collect.W7Cnq5, com.google.common.collect.Ncz6mJ
    public Collection<Object> values() {
        return super.values();
    }

    public Collection<Object> wrapCollection(Object obj, Collection<Object> collection) {
        return new Lx1jI(obj, collection, null);
    }

    public final List<Object> wrapList(Object obj, List<Object> list, com.google.common.collect.LNd998w.Lx1jI lx1jI) {
        return list instanceof RandomAccess ? new GU39Hcg(obj, list, lx1jI) : new Bv3FS(obj, list, lx1jI);
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class Bv3FS extends Lx1jI implements List {

        /* JADX INFO: compiled from: Obfuscated */
        public class MY3jR extends Lx1jI.MY3jR implements ListIterator {
            public MY3jR() {
                super();
            }

            @Override // java.util.ListIterator
            public void add(Object obj) {
                boolean zIsEmpty = Bv3FS.this.isEmpty();
                eLbhX59K().add(obj);
                LNd998w.access$208(LNd998w.this);
                if (zIsEmpty) {
                    Bv3FS.this.aXYSYCVY();
                }
            }

            public final ListIterator eLbhX59K() {
                return (ListIterator) eszJ2B0a();
            }

            @Override // java.util.ListIterator
            public boolean hasPrevious() {
                return eLbhX59K().hasPrevious();
            }

            @Override // java.util.ListIterator
            public int nextIndex() {
                return eLbhX59K().nextIndex();
            }

            @Override // java.util.ListIterator
            public Object previous() {
                return eLbhX59K().previous();
            }

            @Override // java.util.ListIterator
            public int previousIndex() {
                return eLbhX59K().previousIndex();
            }

            @Override // java.util.ListIterator
            public void set(Object obj) {
                eLbhX59K().set(obj);
            }

            public MY3jR(int i10) {
                super(Bv3FS.this.q1ORKN().listIterator(i10));
            }
        }

        public Bv3FS(Object obj, List list, Lx1jI lx1jI) {
            super(obj, list, lx1jI);
        }

        @Override // java.util.List
        public void add(int i10, Object obj) {
            dUI84();
            boolean zIsEmpty = zDWsfFRp().isEmpty();
            q1ORKN().add(i10, obj);
            LNd998w.access$208(LNd998w.this);
            if (zIsEmpty) {
                aXYSYCVY();
            }
        }

        @Override // java.util.List
        public boolean addAll(int i10, Collection collection) {
            if (collection.isEmpty()) {
                return false;
            }
            int size = size();
            boolean zAddAll = q1ORKN().addAll(i10, collection);
            if (zAddAll) {
                LNd998w.access$212(LNd998w.this, zDWsfFRp().size() - size);
                if (size == 0) {
                    aXYSYCVY();
                }
            }
            return zAddAll;
        }

        @Override // java.util.List
        public Object get(int i10) {
            dUI84();
            return q1ORKN().get(i10);
        }

        @Override // java.util.List
        public int indexOf(Object obj) {
            dUI84();
            return q1ORKN().indexOf(obj);
        }

        @Override // java.util.List
        public int lastIndexOf(Object obj) {
            dUI84();
            return q1ORKN().lastIndexOf(obj);
        }

        @Override // java.util.List
        public ListIterator listIterator() {
            dUI84();
            return new MY3jR();
        }

        public List q1ORKN() {
            return (List) zDWsfFRp();
        }

        @Override // java.util.List
        public Object remove(int i10) {
            dUI84();
            Object objRemove = q1ORKN().remove(i10);
            LNd998w.access$210(LNd998w.this);
            qLLw0g();
            return objRemove;
        }

        @Override // java.util.List
        public Object set(int i10, Object obj) {
            dUI84();
            return q1ORKN().set(i10, obj);
        }

        @Override // java.util.List
        public List subList(int i10, int i11) {
            dUI84();
            return LNd998w.this.wrapList(ivfTYNl(), q1ORKN().subList(i10, i11), eLbhX59K() == null ? this : eLbhX59K());
        }

        @Override // java.util.List
        public ListIterator listIterator(int i10) {
            dUI84();
            return new MY3jR(i10);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class Lx1jI extends AbstractCollection {
        public final Lx1jI gmzPK;
        public final Object njNibPNp;
        public Collection vo5p9AUA;
        public final Collection zYD7SXW6;

        public Lx1jI(Object obj, Collection collection, Lx1jI lx1jI) {
            this.njNibPNp = obj;
            this.vo5p9AUA = collection;
            this.gmzPK = lx1jI;
            this.zYD7SXW6 = lx1jI == null ? null : lx1jI.zDWsfFRp();
        }

        public void aXYSYCVY() {
            Lx1jI lx1jI = this.gmzPK;
            if (lx1jI != null) {
                lx1jI.aXYSYCVY();
            } else {
                LNd998w.this.map.put(this.njNibPNp, this.vo5p9AUA);
            }
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public boolean add(Object obj) {
            dUI84();
            boolean zIsEmpty = this.vo5p9AUA.isEmpty();
            boolean zAdd = this.vo5p9AUA.add(obj);
            if (zAdd) {
                LNd998w.access$208(LNd998w.this);
                if (zIsEmpty) {
                    aXYSYCVY();
                }
            }
            return zAdd;
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public boolean addAll(Collection collection) {
            if (collection.isEmpty()) {
                return false;
            }
            int size = size();
            boolean zAddAll = this.vo5p9AUA.addAll(collection);
            if (zAddAll) {
                LNd998w.access$212(LNd998w.this, this.vo5p9AUA.size() - size);
                if (size == 0) {
                    aXYSYCVY();
                }
            }
            return zAddAll;
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public void clear() {
            int size = size();
            if (size == 0) {
                return;
            }
            this.vo5p9AUA.clear();
            LNd998w.access$220(LNd998w.this, size);
            qLLw0g();
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public boolean contains(Object obj) {
            dUI84();
            return this.vo5p9AUA.contains(obj);
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public boolean containsAll(Collection collection) {
            dUI84();
            return this.vo5p9AUA.containsAll(collection);
        }

        public void dUI84() {
            Collection collection;
            Lx1jI lx1jI = this.gmzPK;
            if (lx1jI != null) {
                lx1jI.dUI84();
                if (this.gmzPK.zDWsfFRp() != this.zYD7SXW6) {
                    throw new ConcurrentModificationException();
                }
            } else {
                if (!this.vo5p9AUA.isEmpty() || (collection = (Collection) LNd998w.this.map.get(this.njNibPNp)) == null) {
                    return;
                }
                this.vo5p9AUA = collection;
            }
        }

        public Lx1jI eLbhX59K() {
            return this.gmzPK;
        }

        @Override // java.util.Collection
        public boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            dUI84();
            return this.vo5p9AUA.equals(obj);
        }

        @Override // java.util.Collection
        public int hashCode() {
            dUI84();
            return this.vo5p9AUA.hashCode();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
        public Iterator iterator() {
            dUI84();
            return new MY3jR();
        }

        public Object ivfTYNl() {
            return this.njNibPNp;
        }

        public void qLLw0g() {
            Lx1jI lx1jI = this.gmzPK;
            if (lx1jI != null) {
                lx1jI.qLLw0g();
            } else if (this.vo5p9AUA.isEmpty()) {
                LNd998w.this.map.remove(this.njNibPNp);
            }
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public boolean remove(Object obj) {
            dUI84();
            boolean zRemove = this.vo5p9AUA.remove(obj);
            if (zRemove) {
                LNd998w.access$210(LNd998w.this);
                qLLw0g();
            }
            return zRemove;
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public boolean removeAll(Collection collection) {
            if (collection.isEmpty()) {
                return false;
            }
            int size = size();
            boolean zRemoveAll = this.vo5p9AUA.removeAll(collection);
            if (zRemoveAll) {
                LNd998w.access$212(LNd998w.this, this.vo5p9AUA.size() - size);
                qLLw0g();
            }
            return zRemoveAll;
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public boolean retainAll(Collection collection) {
            com.google.common.base.O5Z56VT6.uYRSwDm(collection);
            int size = size();
            boolean zRetainAll = this.vo5p9AUA.retainAll(collection);
            if (zRetainAll) {
                LNd998w.access$212(LNd998w.this, this.vo5p9AUA.size() - size);
                qLLw0g();
            }
            return zRetainAll;
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public int size() {
            dUI84();
            return this.vo5p9AUA.size();
        }

        @Override // java.util.AbstractCollection
        public String toString() {
            dUI84();
            return this.vo5p9AUA.toString();
        }

        public Collection zDWsfFRp() {
            return this.vo5p9AUA;
        }

        /* JADX INFO: compiled from: Obfuscated */
        public class MY3jR implements Iterator {
            public final Iterator njNibPNp;
            public final Collection vo5p9AUA;

            public MY3jR() {
                Collection collection = Lx1jI.this.vo5p9AUA;
                this.vo5p9AUA = collection;
                this.njNibPNp = LNd998w.iteratorOrListIterator(collection);
            }

            public void aXYSYCVY() {
                Lx1jI.this.dUI84();
                if (Lx1jI.this.vo5p9AUA != this.vo5p9AUA) {
                    throw new ConcurrentModificationException();
                }
            }

            public Iterator eszJ2B0a() {
                aXYSYCVY();
                return this.njNibPNp;
            }

            @Override // java.util.Iterator
            public boolean hasNext() {
                aXYSYCVY();
                return this.njNibPNp.hasNext();
            }

            @Override // java.util.Iterator
            public Object next() {
                aXYSYCVY();
                return this.njNibPNp.next();
            }

            @Override // java.util.Iterator
            public void remove() {
                this.njNibPNp.remove();
                LNd998w.access$210(LNd998w.this);
                Lx1jI.this.qLLw0g();
            }

            public MY3jR(Iterator it2) {
                this.vo5p9AUA = Lx1jI.this.vo5p9AUA;
                this.njNibPNp = it2;
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class MY3jR extends AbstractC0870LNd998w {
        public MY3jR() {
            super();
        }

        @Override // com.google.common.collect.LNd998w.AbstractC0870LNd998w
        public Object eszJ2B0a(Object obj, Object obj2) {
            return obj2;
        }
    }
}
