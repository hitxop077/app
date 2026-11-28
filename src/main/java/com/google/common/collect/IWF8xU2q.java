package com.google.common.collect;

import java.util.AbstractCollection;
import java.util.AbstractMap;
import java.util.Collection;
import java.util.Comparator;
import java.util.HashMap;
import java.util.HashSet;
import java.util.IdentityHashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.NavigableMap;
import java.util.NavigableSet;
import java.util.Set;
import java.util.SortedMap;
import java.util.SortedSet;
import kotlin.jvm.internal.IntCompanionObject;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public abstract class IWF8xU2q {

    /* JADX INFO: compiled from: Obfuscated */
    public class AAnYcst extends JYfojWs {
        public AAnYcst(Iterator it2) {
            super(it2);
        }

        @Override // com.google.common.collect.JYfojWs
        /* JADX INFO: renamed from: aXYSYCVY, reason: merged with bridge method [inline-methods] */
        public Object eszJ2B0a(Map.Entry entry) {
            return entry.getValue();
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static class GU39Hcg extends HicDZW implements NavigableSet {
        public GU39Hcg(NavigableMap navigableMap) {
            super(navigableMap);
        }

        @Override // java.util.NavigableSet
        public Object ceiling(Object obj) {
            return aXYSYCVY().ceilingKey(obj);
        }

        @Override // java.util.NavigableSet
        public Iterator descendingIterator() {
            return descendingSet().iterator();
        }

        @Override // java.util.NavigableSet
        public NavigableSet descendingSet() {
            return aXYSYCVY().descendingKeySet();
        }

        @Override // java.util.NavigableSet
        public Object floor(Object obj) {
            return aXYSYCVY().floorKey(obj);
        }

        @Override // java.util.NavigableSet
        public NavigableSet headSet(Object obj, boolean z10) {
            return aXYSYCVY().headMap(obj, z10).navigableKeySet();
        }

        @Override // java.util.NavigableSet
        public Object higher(Object obj) {
            return aXYSYCVY().higherKey(obj);
        }

        @Override // java.util.NavigableSet
        public Object lower(Object obj) {
            return aXYSYCVY().lowerKey(obj);
        }

        @Override // java.util.NavigableSet
        public Object pollFirst() {
            return IWF8xU2q.rjljd6i(aXYSYCVY().pollFirstEntry());
        }

        @Override // java.util.NavigableSet
        public Object pollLast() {
            return IWF8xU2q.rjljd6i(aXYSYCVY().pollLastEntry());
        }

        @Override // java.util.NavigableSet
        public NavigableSet subSet(Object obj, boolean z10, Object obj2, boolean z11) {
            return aXYSYCVY().subMap(obj, z10, obj2, z11).navigableKeySet();
        }

        @Override // java.util.NavigableSet
        public NavigableSet tailSet(Object obj, boolean z10) {
            return aXYSYCVY().tailMap(obj, z10).navigableKeySet();
        }

        @Override // com.google.common.collect.IWF8xU2q.HicDZW
        /* JADX INFO: renamed from: zDWsfFRp, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public NavigableMap eLbhX59K() {
            return (NavigableMap) this.njNibPNp;
        }

        @Override // java.util.SortedSet, java.util.NavigableSet
        public SortedSet headSet(Object obj) {
            return headSet(obj, false);
        }

        @Override // java.util.SortedSet, java.util.NavigableSet
        public SortedSet subSet(Object obj, Object obj2) {
            return subSet(obj, true, obj2, false);
        }

        @Override // java.util.SortedSet, java.util.NavigableSet
        public SortedSet tailSet(Object obj) {
            return tailSet(obj, true);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static class HicDZW extends W7Cnq5 implements SortedSet {
        public HicDZW(SortedMap sortedMap) {
            super(sortedMap);
        }

        @Override // java.util.SortedSet
        public Comparator comparator() {
            return eLbhX59K().comparator();
        }

        public abstract SortedMap eLbhX59K();

        @Override // java.util.SortedSet
        public Object first() {
            return eLbhX59K().firstKey();
        }

        @Override // java.util.SortedSet
        public Object last() {
            return eLbhX59K().lastKey();
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static class JQAVH extends AbstractCollection {
        public final Map njNibPNp;

        public JQAVH(Map map) {
            this.njNibPNp = (Map) com.google.common.base.O5Z56VT6.uYRSwDm(map);
        }

        public final Map aXYSYCVY() {
            return this.njNibPNp;
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public void clear() {
            aXYSYCVY().clear();
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public boolean contains(Object obj) {
            return aXYSYCVY().containsValue(obj);
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public boolean isEmpty() {
            return aXYSYCVY().isEmpty();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
        public Iterator iterator() {
            return IWF8xU2q.rtsRj(aXYSYCVY().entrySet().iterator());
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public boolean remove(Object obj) {
            try {
                return super.remove(obj);
            } catch (UnsupportedOperationException unused) {
                for (Map.Entry entry : aXYSYCVY().entrySet()) {
                    if (com.google.common.base.VVpVRy.eszJ2B0a(obj, entry.getValue())) {
                        aXYSYCVY().remove(entry.getKey());
                        return true;
                    }
                }
                return false;
            }
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public boolean removeAll(Collection collection) {
            try {
                return super.removeAll((Collection) com.google.common.base.O5Z56VT6.uYRSwDm(collection));
            } catch (UnsupportedOperationException unused) {
                HashSet hashSetOsx7Pl0E = NrgHOGN.osx7Pl0E();
                for (Map.Entry entry : aXYSYCVY().entrySet()) {
                    if (collection.contains(entry.getValue())) {
                        hashSetOsx7Pl0E.add(entry.getKey());
                    }
                }
                return aXYSYCVY().keySet().removeAll(hashSetOsx7Pl0E);
            }
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public boolean retainAll(Collection collection) {
            try {
                return super.retainAll((Collection) com.google.common.base.O5Z56VT6.uYRSwDm(collection));
            } catch (UnsupportedOperationException unused) {
                HashSet hashSetOsx7Pl0E = NrgHOGN.osx7Pl0E();
                for (Map.Entry entry : aXYSYCVY().entrySet()) {
                    if (collection.contains(entry.getValue())) {
                        hashSetOsx7Pl0E.add(entry.getKey());
                    }
                }
                return aXYSYCVY().keySet().retainAll(hashSetOsx7Pl0E);
            }
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public int size() {
            return aXYSYCVY().size();
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* JADX INFO: compiled from: Obfuscated */
    public static abstract class LNd998w implements com.google.common.base.GU39Hcg {
        public static final LNd998w KEY = new MY3jR("KEY", 0);
        public static final LNd998w VALUE = new AAnYcst("VALUE", 1);
        private static final /* synthetic */ LNd998w[] $VALUES = $values();

        /* JADX INFO: compiled from: Obfuscated */
        public final enum AAnYcst extends LNd998w {
            public AAnYcst(String str, int i10) {
                super(str, i10, null);
            }

            @Override // com.google.common.collect.IWF8xU2q.LNd998w, com.google.common.base.GU39Hcg
            public Object apply(Map.Entry<?, ?> entry) {
                return entry.getValue();
            }
        }

        /* JADX INFO: compiled from: Obfuscated */
        public final enum MY3jR extends LNd998w {
            public MY3jR(String str, int i10) {
                super(str, i10, null);
            }

            @Override // com.google.common.collect.IWF8xU2q.LNd998w, com.google.common.base.GU39Hcg
            public Object apply(Map.Entry<?, ?> entry) {
                return entry.getKey();
            }
        }

        private static /* synthetic */ LNd998w[] $values() {
            return new LNd998w[]{KEY, VALUE};
        }

        private LNd998w(String str, int i10) {
            super(str, i10);
        }

        public static LNd998w valueOf(String str) {
            return (LNd998w) Enum.valueOf(LNd998w.class, str);
        }

        public static LNd998w[] values() {
            return (LNd998w[]) $VALUES.clone();
        }

        @Override // com.google.common.base.GU39Hcg
        public abstract /* synthetic */ Object apply(Object obj);

        public /* synthetic */ LNd998w(String str, int i10, MY3jR mY3jR) {
            this(str, i10);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static abstract class Lx1jI extends AbstractMap {
        public transient Set njNibPNp;
        public transient Collection vo5p9AUA;

        @Override // java.util.AbstractMap, java.util.Map
        public Set entrySet() {
            Set set = this.njNibPNp;
            if (set != null) {
                return set;
            }
            Set setEszJ2B0a = eszJ2B0a();
            this.njNibPNp = setEszJ2B0a;
            return setEszJ2B0a;
        }

        public abstract Set eszJ2B0a();

        public Collection osx7Pl0E() {
            return new JQAVH(this);
        }

        @Override // java.util.AbstractMap, java.util.Map
        public Collection values() {
            Collection collection = this.vo5p9AUA;
            if (collection != null) {
                return collection;
            }
            Collection collectionOsx7Pl0E = osx7Pl0E();
            this.vo5p9AUA = collectionOsx7Pl0E;
            return collectionOsx7Pl0E;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class MY3jR extends JYfojWs {
        public MY3jR(Iterator it2) {
            super(it2);
        }

        @Override // com.google.common.collect.JYfojWs
        /* JADX INFO: renamed from: aXYSYCVY, reason: merged with bridge method [inline-methods] */
        public Object eszJ2B0a(Map.Entry entry) {
            return entry.getKey();
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static abstract class N1vNRFSd extends NrgHOGN.N1vNRFSd {
        public abstract Map aXYSYCVY();

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public void clear() {
            aXYSYCVY().clear();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean contains(Object obj) {
            if (obj instanceof Map.Entry) {
                Map.Entry entry = (Map.Entry) obj;
                Object key = entry.getKey();
                Object objYxejkub = IWF8xU2q.yxejkub(aXYSYCVY(), key);
                if (com.google.common.base.VVpVRy.eszJ2B0a(objYxejkub, entry.getValue()) && (objYxejkub != null || aXYSYCVY().containsKey(key))) {
                    return true;
                }
            }
            return false;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean isEmpty() {
            return aXYSYCVY().isEmpty();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean remove(Object obj) {
            if (contains(obj) && (obj instanceof Map.Entry)) {
                return aXYSYCVY().keySet().remove(((Map.Entry) obj).getKey());
            }
            return false;
        }

        @Override // com.google.common.collect.NrgHOGN.N1vNRFSd, java.util.AbstractSet, java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean removeAll(Collection collection) {
            try {
                return super.removeAll((Collection) com.google.common.base.O5Z56VT6.uYRSwDm(collection));
            } catch (UnsupportedOperationException unused) {
                return NrgHOGN.zPJpxWz(this, collection.iterator());
            }
        }

        @Override // com.google.common.collect.NrgHOGN.N1vNRFSd, java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean retainAll(Collection collection) {
            try {
                return super.retainAll((Collection) com.google.common.base.O5Z56VT6.uYRSwDm(collection));
            } catch (UnsupportedOperationException unused) {
                HashSet hashSetDUI84 = NrgHOGN.dUI84(collection.size());
                for (Object obj : collection) {
                    if (contains(obj) && (obj instanceof Map.Entry)) {
                        hashSetDUI84.add(((Map.Entry) obj).getKey());
                    }
                }
                return aXYSYCVY().keySet().retainAll(hashSetDUI84);
            }
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public int size() {
            return aXYSYCVY().size();
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static abstract class RFQ3AA8 extends MNBnd implements NavigableMap {
        public transient NavigableSet gmzPK;
        public transient Comparator njNibPNp;
        public transient Set vo5p9AUA;

        /* JADX INFO: compiled from: Obfuscated */
        public class MY3jR extends N1vNRFSd {
            public MY3jR() {
            }

            @Override // com.google.common.collect.IWF8xU2q.N1vNRFSd
            public Map aXYSYCVY() {
                return RFQ3AA8.this;
            }

            @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
            public Iterator iterator() {
                return RFQ3AA8.this.qLLw0g();
            }
        }

        public static TYys0Y yxejkub(Comparator comparator) {
            return TYys0Y.from(comparator).reverse();
        }

        @Override // java.util.NavigableMap
        public Map.Entry ceilingEntry(Object obj) {
            return q1ORKN().floorEntry(obj);
        }

        @Override // java.util.NavigableMap
        public Object ceilingKey(Object obj) {
            return q1ORKN().floorKey(obj);
        }

        @Override // java.util.SortedMap
        public Comparator comparator() {
            Comparator comparator = this.njNibPNp;
            if (comparator != null) {
                return comparator;
            }
            Comparator comparator2 = q1ORKN().comparator();
            if (comparator2 == null) {
                comparator2 = TYys0Y.natural();
            }
            TYys0Y tYys0YYxejkub = yxejkub(comparator2);
            this.njNibPNp = tYys0YYxejkub;
            return tYys0YYxejkub;
        }

        public Set dUI84() {
            return new MY3jR();
        }

        @Override // java.util.NavigableMap
        public NavigableSet descendingKeySet() {
            return q1ORKN().navigableKeySet();
        }

        @Override // java.util.NavigableMap
        public NavigableMap descendingMap() {
            return q1ORKN();
        }

        @Override // com.google.common.collect.MNBnd, java.util.Map
        public Set entrySet() {
            Set set = this.vo5p9AUA;
            if (set != null) {
                return set;
            }
            Set setDUI84 = dUI84();
            this.vo5p9AUA = setDUI84;
            return setDUI84;
        }

        @Override // java.util.NavigableMap
        public Map.Entry firstEntry() {
            return q1ORKN().lastEntry();
        }

        @Override // java.util.SortedMap
        public Object firstKey() {
            return q1ORKN().lastKey();
        }

        @Override // java.util.NavigableMap
        public Map.Entry floorEntry(Object obj) {
            return q1ORKN().ceilingEntry(obj);
        }

        @Override // java.util.NavigableMap
        public Object floorKey(Object obj) {
            return q1ORKN().ceilingKey(obj);
        }

        @Override // java.util.NavigableMap
        public NavigableMap headMap(Object obj, boolean z10) {
            return q1ORKN().tailMap(obj, z10).descendingMap();
        }

        @Override // java.util.NavigableMap
        public Map.Entry higherEntry(Object obj) {
            return q1ORKN().lowerEntry(obj);
        }

        @Override // java.util.NavigableMap
        public Object higherKey(Object obj) {
            return q1ORKN().lowerKey(obj);
        }

        @Override // com.google.common.collect.MNBnd, java.util.Map
        public Set keySet() {
            return navigableKeySet();
        }

        @Override // java.util.NavigableMap
        public Map.Entry lastEntry() {
            return q1ORKN().firstEntry();
        }

        @Override // java.util.SortedMap
        public Object lastKey() {
            return q1ORKN().firstKey();
        }

        @Override // java.util.NavigableMap
        public Map.Entry lowerEntry(Object obj) {
            return q1ORKN().higherEntry(obj);
        }

        @Override // java.util.NavigableMap
        public Object lowerKey(Object obj) {
            return q1ORKN().higherKey(obj);
        }

        @Override // java.util.NavigableMap
        public NavigableSet navigableKeySet() {
            NavigableSet navigableSet = this.gmzPK;
            if (navigableSet != null) {
                return navigableSet;
            }
            GU39Hcg gU39Hcg = new GU39Hcg(this);
            this.gmzPK = gU39Hcg;
            return gU39Hcg;
        }

        @Override // java.util.NavigableMap
        public Map.Entry pollFirstEntry() {
            return q1ORKN().pollLastEntry();
        }

        @Override // java.util.NavigableMap
        public Map.Entry pollLastEntry() {
            return q1ORKN().pollFirstEntry();
        }

        public abstract NavigableMap q1ORKN();

        public abstract Iterator qLLw0g();

        @Override // java.util.NavigableMap
        public NavigableMap subMap(Object obj, boolean z10, Object obj2, boolean z11) {
            return q1ORKN().subMap(obj2, z11, obj, z10).descendingMap();
        }

        @Override // java.util.NavigableMap
        public NavigableMap tailMap(Object obj, boolean z10) {
            return q1ORKN().headMap(obj, z10).descendingMap();
        }

        @Override // com.google.common.collect.XaeRKn
        public String toString() {
            return standardToString();
        }

        @Override // com.google.common.collect.MNBnd, java.util.Map, java.util.SortedMap
        public Collection values() {
            return new JQAVH(this);
        }

        @Override // com.google.common.collect.XaeRKn
        public final Map delegate() {
            return q1ORKN();
        }

        @Override // java.util.NavigableMap, java.util.SortedMap
        public SortedMap headMap(Object obj) {
            return headMap(obj, false);
        }

        @Override // java.util.NavigableMap, java.util.SortedMap
        public SortedMap subMap(Object obj, Object obj2) {
            return subMap(obj, true, obj2, false);
        }

        @Override // java.util.NavigableMap, java.util.SortedMap
        public SortedMap tailMap(Object obj) {
            return tailMap(obj, true);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static class W7Cnq5 extends NrgHOGN.N1vNRFSd {
        public final Map njNibPNp;

        public W7Cnq5(Map map) {
            this.njNibPNp = (Map) com.google.common.base.O5Z56VT6.uYRSwDm(map);
        }

        /* JADX INFO: renamed from: aXYSYCVY */
        public Map eLbhX59K() {
            return this.njNibPNp;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public void clear() {
            eLbhX59K().clear();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean contains(Object obj) {
            return eLbhX59K().containsKey(obj);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean isEmpty() {
            return eLbhX59K().isEmpty();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        public Iterator iterator() {
            return IWF8xU2q.oZ7qYn(eLbhX59K().entrySet().iterator());
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean remove(Object obj) {
            if (!contains(obj)) {
                return false;
            }
            eLbhX59K().remove(obj);
            return true;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public int size() {
            return eLbhX59K().size();
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static abstract class XbU7b extends AbstractMap {

        /* JADX INFO: compiled from: Obfuscated */
        public class MY3jR extends N1vNRFSd {
            public MY3jR() {
            }

            @Override // com.google.common.collect.IWF8xU2q.N1vNRFSd
            public Map aXYSYCVY() {
                return XbU7b.this;
            }

            @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
            public Iterator iterator() {
                return XbU7b.this.eszJ2B0a();
            }
        }

        @Override // java.util.AbstractMap, java.util.Map
        public void clear() {
            DfHk7.eLbhX59K(eszJ2B0a());
        }

        @Override // java.util.AbstractMap, java.util.Map
        public Set entrySet() {
            return new MY3jR();
        }

        public abstract Iterator eszJ2B0a();
    }

    public static boolean aXYSYCVY(Map map, Object obj) {
        return DfHk7.ivfTYNl(oZ7qYn(map.entrySet().iterator()), obj);
    }

    public static com.google.common.base.GU39Hcg dUI84() {
        return LNd998w.KEY;
    }

    public static boolean eLbhX59K(Map map, Object obj) {
        return DfHk7.ivfTYNl(rtsRj(map.entrySet().iterator()), obj);
    }

    public static int eszJ2B0a(int i10) {
        if (i10 >= 3) {
            return i10 < 1073741824 ? (int) Math.ceil(((double) i10) / 0.75d) : IntCompanionObject.MAX_VALUE;
        }
        Wg91SLQ.aXYSYCVY(i10, "expectedSize");
        return i10 + 1;
    }

    public static Map.Entry ivfTYNl(Object obj, Object obj2) {
        return new Sk4GIh(obj, obj2);
    }

    public static com.google.common.base.GU39Hcg jAM6dcNA() {
        return LNd998w.VALUE;
    }

    public static Object mTWLV(Map map, Object obj) {
        com.google.common.base.O5Z56VT6.uYRSwDm(map);
        try {
            return map.remove(obj);
        } catch (ClassCastException | NullPointerException unused) {
            return null;
        }
    }

    public static Iterator oZ7qYn(Iterator it2) {
        return new MY3jR(it2);
    }

    public static QeEV5ji osx7Pl0E(Collection collection) {
        QeEV5ji.AAnYcst aAnYcst = new QeEV5ji.AAnYcst(collection.size());
        Iterator it2 = collection.iterator();
        int i10 = 0;
        while (it2.hasNext()) {
            aAnYcst.oZ7qYn(it2.next(), Integer.valueOf(i10));
            i10++;
        }
        return aAnYcst.zDWsfFRp();
    }

    public static Object oyaOvpOs(Map.Entry entry) {
        if (entry == null) {
            return null;
        }
        return entry.getValue();
    }

    public static LinkedHashMap q1ORKN(int i10) {
        return new LinkedHashMap(eszJ2B0a(i10));
    }

    public static IdentityHashMap qLLw0g() {
        return new IdentityHashMap();
    }

    public static String rJCQt16(Map map) {
        StringBuilder sbAXYSYCVY = ZIAa4n.aXYSYCVY(map.size());
        sbAXYSYCVY.append('{');
        boolean z10 = true;
        for (Map.Entry entry : map.entrySet()) {
            if (!z10) {
                sbAXYSYCVY.append(", ");
            }
            sbAXYSYCVY.append(entry.getKey());
            sbAXYSYCVY.append('=');
            sbAXYSYCVY.append(entry.getValue());
            z10 = false;
        }
        sbAXYSYCVY.append('}');
        return sbAXYSYCVY.toString();
    }

    public static Object rjljd6i(Map.Entry entry) {
        if (entry == null) {
            return null;
        }
        return entry.getKey();
    }

    public static Iterator rtsRj(Iterator it2) {
        return new AAnYcst(it2);
    }

    public static void uTIfLNK0(Map map, Map map2) {
        for (Map.Entry entry : map2.entrySet()) {
            map.put(entry.getKey(), entry.getValue());
        }
    }

    public static boolean uYRSwDm(Map map, Object obj) {
        com.google.common.base.O5Z56VT6.uYRSwDm(map);
        try {
            return map.containsKey(obj);
        } catch (ClassCastException | NullPointerException unused) {
            return false;
        }
    }

    public static Object yxejkub(Map map, Object obj) {
        com.google.common.base.O5Z56VT6.uYRSwDm(map);
        try {
            return map.get(obj);
        } catch (ClassCastException | NullPointerException unused) {
            return null;
        }
    }

    public static boolean zDWsfFRp(Map map, Object obj) {
        if (map == obj) {
            return true;
        }
        if (obj instanceof Map) {
            return map.entrySet().equals(((Map) obj).entrySet());
        }
        return false;
    }

    public static HashMap zPJpxWz() {
        return new HashMap();
    }
}
