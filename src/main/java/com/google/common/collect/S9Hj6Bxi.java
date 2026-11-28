package com.google.common.collect;

import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.util.AbstractMap;
import java.util.Arrays;
import java.util.Comparator;
import java.util.Map;
import java.util.NavigableMap;
import java.util.Objects;
import java.util.SortedMap;
import java.util.function.BinaryOperator;
import java.util.function.Function;
import java.util.stream.Collector;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class S9Hj6Bxi extends QeEV5ji implements NavigableMap {
    private static final long serialVersionUID = 0;
    private transient S9Hj6Bxi descendingMap;
    private final transient C0PPI keySet;
    private final transient UhFXwfhx valueList;
    private static final Comparator<?> NATURAL_ORDER = TYys0Y.natural();
    private static final S9Hj6Bxi NATURAL_EMPTY_MAP = new S9Hj6Bxi(KeEzd6Yp.emptySet(TYys0Y.natural()), UhFXwfhx.of());

    /* JADX INFO: compiled from: Obfuscated */
    public static class AAnYcst extends QeEV5ji.AAnYcst {
        public transient Object[] dUI84;
        public final Comparator oZ7qYn;
        public transient Object[] osx7Pl0E;

        public AAnYcst(Comparator comparator) {
            this(comparator, 4);
        }

        @Override // com.google.common.collect.QeEV5ji.AAnYcst
        /* JADX INFO: renamed from: jAM6dcNA, reason: merged with bridge method [inline-methods] */
        public AAnYcst rjljd6i(Map.Entry entry) {
            super.rjljd6i(entry);
            return this;
        }

        public AAnYcst mTWLV(AAnYcst aAnYcst) {
            osx7Pl0E(this.eLbhX59K + aAnYcst.eLbhX59K);
            System.arraycopy(aAnYcst.osx7Pl0E, 0, this.osx7Pl0E, this.eLbhX59K, aAnYcst.eLbhX59K);
            System.arraycopy(aAnYcst.dUI84, 0, this.dUI84, this.eLbhX59K, aAnYcst.eLbhX59K);
            this.eLbhX59K += aAnYcst.eLbhX59K;
            return this;
        }

        public final void osx7Pl0E(int i10) {
            Object[] objArr = this.osx7Pl0E;
            if (i10 > objArr.length) {
                int iOsx7Pl0E = Wl27nX2.AAnYcst.osx7Pl0E(objArr.length, i10);
                this.osx7Pl0E = Arrays.copyOf(this.osx7Pl0E, iOsx7Pl0E);
                this.dUI84 = Arrays.copyOf(this.dUI84, iOsx7Pl0E);
            }
        }

        @Override // com.google.common.collect.QeEV5ji.AAnYcst
        /* JADX INFO: renamed from: oyaOvpOs, reason: merged with bridge method [inline-methods] */
        public AAnYcst qLLw0g(Map map) {
            super.qLLw0g(map);
            return this;
        }

        @Override // com.google.common.collect.QeEV5ji.AAnYcst
        /* JADX INFO: renamed from: rJCQt16, reason: merged with bridge method [inline-methods] */
        public AAnYcst oZ7qYn(Object obj, Object obj2) {
            osx7Pl0E(this.eLbhX59K + 1);
            Wg91SLQ.eszJ2B0a(obj, obj2);
            Object[] objArr = this.osx7Pl0E;
            int i10 = this.eLbhX59K;
            objArr[i10] = obj;
            this.dUI84[i10] = obj2;
            this.eLbhX59K = i10 + 1;
            return this;
        }

        @Override // com.google.common.collect.QeEV5ji.AAnYcst
        /* JADX INFO: renamed from: rtsRj, reason: merged with bridge method [inline-methods] */
        public AAnYcst zPJpxWz(Iterable iterable) {
            super.zPJpxWz(iterable);
            return this;
        }

        @Override // com.google.common.collect.QeEV5ji.AAnYcst
        /* JADX INFO: renamed from: uTIfLNK0, reason: merged with bridge method [inline-methods] */
        public S9Hj6Bxi eszJ2B0a() {
            return zDWsfFRp();
        }

        @Override // com.google.common.collect.QeEV5ji.AAnYcst
        /* JADX INFO: renamed from: uYRSwDm, reason: merged with bridge method [inline-methods] */
        public final S9Hj6Bxi eLbhX59K() {
            throw new UnsupportedOperationException("ImmutableSortedMap.Builder does not yet implement buildKeepingLast()");
        }

        @Override // com.google.common.collect.QeEV5ji.AAnYcst
        /* JADX INFO: renamed from: yxejkub, reason: merged with bridge method [inline-methods] */
        public S9Hj6Bxi zDWsfFRp() {
            int i10 = this.eLbhX59K;
            if (i10 == 0) {
                return S9Hj6Bxi.emptyMap(this.oZ7qYn);
            }
            if (i10 == 1) {
                Comparator comparator = this.oZ7qYn;
                Object obj = this.osx7Pl0E[0];
                Objects.requireNonNull(obj);
                Object obj2 = this.dUI84[0];
                Objects.requireNonNull(obj2);
                return S9Hj6Bxi.of(comparator, obj, obj2);
            }
            Object[] objArrCopyOf = Arrays.copyOf(this.osx7Pl0E, i10);
            Arrays.sort(objArrCopyOf, this.oZ7qYn);
            Object[] objArr = new Object[this.eLbhX59K];
            for (int i11 = 0; i11 < this.eLbhX59K; i11++) {
                if (i11 > 0) {
                    int i12 = i11 - 1;
                    if (this.oZ7qYn.compare(objArrCopyOf[i12], objArrCopyOf[i11]) == 0) {
                        throw new IllegalArgumentException("keys required to be distinct but compared as equal: " + objArrCopyOf[i12] + " and " + objArrCopyOf[i11]);
                    }
                }
                Object obj3 = this.osx7Pl0E[i11];
                Objects.requireNonNull(obj3);
                int iBinarySearch = Arrays.binarySearch(objArrCopyOf, obj3, this.oZ7qYn);
                Object obj4 = this.dUI84[i11];
                Objects.requireNonNull(obj4);
                objArr[iBinarySearch] = obj4;
            }
            return new S9Hj6Bxi(new C0PPI(UhFXwfhx.asImmutableList(objArrCopyOf), this.oZ7qYn), UhFXwfhx.asImmutableList(objArr));
        }

        public AAnYcst(Comparator comparator, int i10) {
            this.oZ7qYn = (Comparator) com.google.common.base.O5Z56VT6.uYRSwDm(comparator);
            this.osx7Pl0E = new Object[i10];
            this.dUI84 = new Object[i10];
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class MY3jR extends S104V {

        /* JADX INFO: renamed from: com.google.common.collect.S9Hj6Bxi$MY3jR$MY3jR, reason: collision with other inner class name */
        /* JADX INFO: compiled from: Obfuscated */
        public class C0875MY3jR extends UhFXwfhx {
            public C0875MY3jR() {
            }

            @Override // com.google.common.collect.Wl27nX2
            public boolean isPartialView() {
                return true;
            }

            @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
            public int size() {
                return S9Hj6Bxi.this.size();
            }

            @Override // com.google.common.collect.UhFXwfhx, com.google.common.collect.Wl27nX2
            public Object writeReplace() {
                return super.writeReplace();
            }

            @Override // java.util.List
            public Map.Entry<Object, Object> get(int i10) {
                return new AbstractMap.SimpleImmutableEntry(S9Hj6Bxi.this.keySet.asList().get(i10), S9Hj6Bxi.this.valueList.get(i10));
            }
        }

        public MY3jR() {
        }

        @Override // com.google.common.collect.GAJbYy
        public UhFXwfhx createAsList() {
            return new C0875MY3jR();
        }

        @Override // com.google.common.collect.S104V
        public QeEV5ji map() {
            return S9Hj6Bxi.this;
        }

        @Override // com.google.common.collect.S104V, com.google.common.collect.GAJbYy, com.google.common.collect.Wl27nX2
        public Object writeReplace() {
            return super.writeReplace();
        }

        @Override // com.google.common.collect.GAJbYy, com.google.common.collect.Wl27nX2, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
        public Acgsei iterator() {
            return asList().iterator();
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static class RFQ3AA8 extends QeEV5ji.N1vNRFSd {
        private static final long serialVersionUID = 0;
        private final Comparator<Object> comparator;

        public RFQ3AA8(S9Hj6Bxi s9Hj6Bxi) {
            super(s9Hj6Bxi);
            this.comparator = s9Hj6Bxi.comparator();
        }

        @Override // com.google.common.collect.QeEV5ji.N1vNRFSd
        public AAnYcst makeBuilder(int i10) {
            return new AAnYcst(this.comparator);
        }
    }

    public S9Hj6Bxi(C0PPI c0ppi, UhFXwfhx uhFXwfhx) {
        this(c0ppi, uhFXwfhx, null);
    }

    @Deprecated
    public static <K, V> AAnYcst builder() {
        throw new UnsupportedOperationException();
    }

    @Deprecated
    public static <K, V> AAnYcst builderWithExpectedSize(int i10) {
        throw new UnsupportedOperationException();
    }

    public static <K, V> S9Hj6Bxi copyOf(Map<? extends K, ? extends V> map) {
        return copyOfInternal(map, (TYys0Y) NATURAL_ORDER);
    }

    private static <K, V> S9Hj6Bxi copyOfInternal(Map<? extends K, ? extends V> map, Comparator<? super K> comparator) {
        boolean zEquals = false;
        if (map instanceof SortedMap) {
            Comparator<? super K> comparator2 = ((SortedMap) map).comparator();
            if (comparator2 != null) {
                zEquals = comparator.equals(comparator2);
            } else if (comparator == NATURAL_ORDER) {
                zEquals = true;
            }
        }
        if (zEquals && (map instanceof S9Hj6Bxi)) {
            S9Hj6Bxi s9Hj6Bxi = (S9Hj6Bxi) map;
            if (!s9Hj6Bxi.isPartialView()) {
                return s9Hj6Bxi;
            }
        }
        return fromEntries(comparator, zEquals, map.entrySet());
    }

    public static <K, V> S9Hj6Bxi copyOfSorted(SortedMap<K, ? extends V> sortedMap) {
        Comparator comparator = sortedMap.comparator();
        if (comparator == null) {
            comparator = NATURAL_ORDER;
        }
        if (sortedMap instanceof S9Hj6Bxi) {
            S9Hj6Bxi s9Hj6Bxi = (S9Hj6Bxi) sortedMap;
            if (!s9Hj6Bxi.isPartialView()) {
                return s9Hj6Bxi;
            }
        }
        return fromEntries(comparator, true, sortedMap.entrySet());
    }

    public static <K, V> S9Hj6Bxi emptyMap(Comparator<? super K> comparator) {
        return TYys0Y.natural().equals(comparator) ? of() : new S9Hj6Bxi(KeEzd6Yp.emptySet(comparator), UhFXwfhx.of());
    }

    public static /* synthetic */ int eszJ2B0a(Comparator comparator, Map.Entry entry, Map.Entry entry2) {
        Objects.requireNonNull(entry);
        Objects.requireNonNull(entry2);
        return comparator.compare(entry.getKey(), entry2.getKey());
    }

    private static <K extends Comparable<? super K>, V> S9Hj6Bxi fromEntries(Map.Entry<K, V>... entryArr) {
        return fromEntries(TYys0Y.natural(), false, entryArr, entryArr.length);
    }

    private S9Hj6Bxi getSubMap(int i10, int i11) {
        if (i10 == 0 && i11 == size()) {
            return this;
        }
        return i10 == i11 ? emptyMap(comparator()) : new S9Hj6Bxi(this.keySet.getSubSet(i10, i11), this.valueList.subList(i10, i11));
    }

    public static <K extends Comparable<?>, V> AAnYcst naturalOrder() {
        return new AAnYcst(TYys0Y.natural());
    }

    public static <K, V> S9Hj6Bxi of() {
        return NATURAL_EMPTY_MAP;
    }

    @SafeVarargs
    @Deprecated
    public static <K, V> S9Hj6Bxi ofEntries(Map.Entry<? extends K, ? extends V>... entryArr) {
        throw new UnsupportedOperationException();
    }

    public static <K, V> AAnYcst orderedBy(Comparator<K> comparator) {
        return new AAnYcst(comparator);
    }

    private void readObject(ObjectInputStream objectInputStream) throws InvalidObjectException {
        throw new InvalidObjectException("Use SerializedForm");
    }

    public static <K extends Comparable<?>, V> AAnYcst reverseOrder() {
        return new AAnYcst(TYys0Y.natural().reverse());
    }

    @Deprecated
    public static <T, K, V> Collector<T, ?, QeEV5ji> toImmutableMap(Function<? super T, ? extends K> function, Function<? super T, ? extends V> function2) {
        throw new UnsupportedOperationException();
    }

    public static <T, K, V> Collector<T, ?, S9Hj6Bxi> toImmutableSortedMap(Comparator<? super K> comparator, Function<? super T, ? extends K> function, Function<? super T, ? extends V> function2) {
        return AjKBk.nyeBEo(comparator, function, function2);
    }

    @Override // java.util.NavigableMap
    public Map.Entry<Object, Object> ceilingEntry(Object obj) {
        return tailMap(obj, true).firstEntry();
    }

    @Override // java.util.NavigableMap
    public Object ceilingKey(Object obj) {
        return IWF8xU2q.rjljd6i(ceilingEntry(obj));
    }

    @Override // java.util.SortedMap
    public Comparator<Object> comparator() {
        return keySet().comparator();
    }

    @Override // com.google.common.collect.QeEV5ji
    public GAJbYy createEntrySet() {
        return isEmpty() ? GAJbYy.of() : new MY3jR();
    }

    @Override // com.google.common.collect.QeEV5ji
    public GAJbYy createKeySet() {
        throw new AssertionError("should never be called");
    }

    @Override // com.google.common.collect.QeEV5ji
    public Wl27nX2 createValues() {
        throw new AssertionError("should never be called");
    }

    @Override // java.util.NavigableMap
    public Map.Entry<Object, Object> firstEntry() {
        if (isEmpty()) {
            return null;
        }
        return (Map.Entry) entrySet().asList().get(0);
    }

    @Override // java.util.SortedMap
    public Object firstKey() {
        return keySet().first();
    }

    @Override // java.util.NavigableMap
    public Map.Entry<Object, Object> floorEntry(Object obj) {
        return headMap(obj, true).lastEntry();
    }

    @Override // java.util.NavigableMap
    public Object floorKey(Object obj) {
        return IWF8xU2q.rjljd6i(floorEntry(obj));
    }

    @Override // com.google.common.collect.QeEV5ji, java.util.Map
    public Object get(Object obj) {
        int iIndexOf = this.keySet.indexOf(obj);
        if (iIndexOf == -1) {
            return null;
        }
        return this.valueList.get(iIndexOf);
    }

    @Override // java.util.NavigableMap
    public Map.Entry<Object, Object> higherEntry(Object obj) {
        return tailMap(obj, false).firstEntry();
    }

    @Override // java.util.NavigableMap
    public Object higherKey(Object obj) {
        return IWF8xU2q.rjljd6i(higherEntry(obj));
    }

    @Override // com.google.common.collect.QeEV5ji
    public boolean isPartialView() {
        return this.keySet.isPartialView() || this.valueList.isPartialView();
    }

    @Override // java.util.NavigableMap
    public Map.Entry<Object, Object> lastEntry() {
        if (isEmpty()) {
            return null;
        }
        return (Map.Entry) entrySet().asList().get(size() - 1);
    }

    @Override // java.util.SortedMap
    public Object lastKey() {
        return keySet().last();
    }

    @Override // java.util.NavigableMap
    public Map.Entry<Object, Object> lowerEntry(Object obj) {
        return headMap(obj, false).lastEntry();
    }

    @Override // java.util.NavigableMap
    public Object lowerKey(Object obj) {
        return IWF8xU2q.rjljd6i(lowerEntry(obj));
    }

    @Override // java.util.NavigableMap
    @Deprecated
    public final Map.Entry<Object, Object> pollFirstEntry() {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.NavigableMap
    @Deprecated
    public final Map.Entry<Object, Object> pollLastEntry() {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.Map
    public int size() {
        return this.valueList.size();
    }

    @Override // com.google.common.collect.QeEV5ji
    public Object writeReplace() {
        return new RFQ3AA8(this);
    }

    public S9Hj6Bxi(C0PPI c0ppi, UhFXwfhx uhFXwfhx, S9Hj6Bxi s9Hj6Bxi) {
        this.keySet = c0ppi;
        this.valueList = uhFXwfhx;
        this.descendingMap = s9Hj6Bxi;
    }

    private static <K, V> S9Hj6Bxi fromEntries(Comparator<? super K> comparator, boolean z10, Iterable<? extends Map.Entry<? extends K, ? extends V>> iterable) {
        Map.Entry[] entryArr = (Map.Entry[]) JnxaAci.yxejkub(iterable, QeEV5ji.EMPTY_ENTRY_ARRAY);
        return fromEntries(comparator, z10, entryArr, entryArr.length);
    }

    public static <K extends Comparable<? super K>, V> S9Hj6Bxi of(K k10, V v10) {
        return of(TYys0Y.natural(), k10, v10);
    }

    @Deprecated
    public static <T, K, V> Collector<T, ?, QeEV5ji> toImmutableMap(Function<? super T, ? extends K> function, Function<? super T, ? extends V> function2, BinaryOperator<V> binaryOperator) {
        throw new UnsupportedOperationException();
    }

    public static <T, K, V> Collector<T, ?, S9Hj6Bxi> toImmutableSortedMap(Comparator<? super K> comparator, Function<? super T, ? extends K> function, Function<? super T, ? extends V> function2, BinaryOperator<V> binaryOperator) {
        return AjKBk.wtGiK9b(comparator, function, function2, binaryOperator);
    }

    @Override // java.util.NavigableMap
    public KeEzd6Yp descendingKeySet() {
        return this.keySet.descendingSet();
    }

    @Override // java.util.NavigableMap
    public S9Hj6Bxi descendingMap() {
        S9Hj6Bxi s9Hj6Bxi = this.descendingMap;
        if (s9Hj6Bxi == null) {
            return isEmpty() ? emptyMap(TYys0Y.from(comparator()).reverse()) : new S9Hj6Bxi((C0PPI) this.keySet.descendingSet(), this.valueList.reverse(), this);
        }
        return s9Hj6Bxi;
    }

    @Override // com.google.common.collect.QeEV5ji, java.util.Map
    public GAJbYy entrySet() {
        return super.entrySet();
    }

    @Override // java.util.NavigableMap
    public KeEzd6Yp navigableKeySet() {
        return this.keySet;
    }

    @Override // com.google.common.collect.QeEV5ji, java.util.Map
    public Wl27nX2 values() {
        return this.valueList;
    }

    public static <K, V> S9Hj6Bxi copyOf(Map<? extends K, ? extends V> map, Comparator<? super K> comparator) {
        return copyOfInternal(map, (Comparator) com.google.common.base.O5Z56VT6.uYRSwDm(comparator));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static <K, V> S9Hj6Bxi of(Comparator<? super K> comparator, K k10, V v10) {
        return new S9Hj6Bxi(new C0PPI(UhFXwfhx.of(k10), (Comparator) com.google.common.base.O5Z56VT6.uYRSwDm(comparator)), UhFXwfhx.of(v10));
    }

    @Override // java.util.NavigableMap, java.util.SortedMap
    public S9Hj6Bxi headMap(Object obj) {
        return headMap(obj, false);
    }

    @Override // com.google.common.collect.QeEV5ji, java.util.Map
    public KeEzd6Yp keySet() {
        return this.keySet;
    }

    @Override // java.util.NavigableMap, java.util.SortedMap
    public S9Hj6Bxi subMap(Object obj, Object obj2) {
        return subMap(obj, true, obj2, false);
    }

    @Override // java.util.NavigableMap, java.util.SortedMap
    public S9Hj6Bxi tailMap(Object obj) {
        return tailMap(obj, true);
    }

    public static <K, V> S9Hj6Bxi copyOf(Iterable<? extends Map.Entry<? extends K, ? extends V>> iterable) {
        return copyOf(iterable, (TYys0Y) NATURAL_ORDER);
    }

    private static <K, V> S9Hj6Bxi fromEntries(final Comparator<? super K> comparator, boolean z10, Map.Entry<K, V>[] entryArr, int i10) {
        if (i10 == 0) {
            return emptyMap(comparator);
        }
        if (i10 != 1) {
            Object[] objArr = new Object[i10];
            Object[] objArr2 = new Object[i10];
            if (z10) {
                for (int i11 = 0; i11 < i10; i11++) {
                    Map.Entry<K, V> entry = entryArr[i11];
                    Objects.requireNonNull(entry);
                    Map.Entry<K, V> entry2 = entry;
                    K key = entry2.getKey();
                    V value = entry2.getValue();
                    Wg91SLQ.eszJ2B0a(key, value);
                    objArr[i11] = key;
                    objArr2[i11] = value;
                }
            } else {
                Arrays.sort(entryArr, 0, i10, new Comparator() { // from class: com.google.common.collect.KPH7ZX6
                    @Override // java.util.Comparator
                    public final int compare(Object obj, Object obj2) {
                        return S9Hj6Bxi.eszJ2B0a(comparator, (Map.Entry) obj, (Map.Entry) obj2);
                    }
                });
                Map.Entry<K, V> entry3 = entryArr[0];
                Objects.requireNonNull(entry3);
                Map.Entry<K, V> entry4 = entry3;
                Object key2 = entry4.getKey();
                objArr[0] = key2;
                V value2 = entry4.getValue();
                objArr2[0] = value2;
                Wg91SLQ.eszJ2B0a(objArr[0], value2);
                int i12 = 1;
                while (i12 < i10) {
                    Map.Entry<K, V> entry5 = entryArr[i12 - 1];
                    Objects.requireNonNull(entry5);
                    Map.Entry<K, V> entry6 = entry5;
                    Map.Entry<K, V> entry7 = entryArr[i12];
                    Objects.requireNonNull(entry7);
                    Map.Entry<K, V> entry8 = entry7;
                    Object key3 = entry8.getKey();
                    V value3 = entry8.getValue();
                    Wg91SLQ.eszJ2B0a(key3, value3);
                    objArr[i12] = key3;
                    objArr2[i12] = value3;
                    QeEV5ji.checkNoConflict(comparator.compare(key2, key3) != 0, "key", entry6, entry8);
                    i12++;
                    key2 = key3;
                }
            }
            return new S9Hj6Bxi(new C0PPI(UhFXwfhx.asImmutableList(objArr), comparator), UhFXwfhx.asImmutableList(objArr2));
        }
        Map.Entry<K, V> entry9 = entryArr[0];
        Objects.requireNonNull(entry9);
        Map.Entry<K, V> entry10 = entry9;
        return of(comparator, entry10.getKey(), entry10.getValue());
    }

    @Override // java.util.NavigableMap
    public S9Hj6Bxi headMap(Object obj, boolean z10) {
        return getSubMap(0, this.keySet.headIndex(com.google.common.base.O5Z56VT6.uYRSwDm(obj), z10));
    }

    @Override // java.util.NavigableMap
    public S9Hj6Bxi subMap(Object obj, boolean z10, Object obj2, boolean z11) {
        com.google.common.base.O5Z56VT6.uYRSwDm(obj);
        com.google.common.base.O5Z56VT6.uYRSwDm(obj2);
        com.google.common.base.O5Z56VT6.qLLw0g(comparator().compare(obj, obj2) <= 0, "expected fromKey <= toKey but %s > %s", obj, obj2);
        return headMap(obj2, z11).tailMap(obj, z10);
    }

    @Override // java.util.NavigableMap
    public S9Hj6Bxi tailMap(Object obj, boolean z10) {
        return getSubMap(this.keySet.tailIndex(com.google.common.base.O5Z56VT6.uYRSwDm(obj), z10), size());
    }

    public static <K, V> S9Hj6Bxi copyOf(Iterable<? extends Map.Entry<? extends K, ? extends V>> iterable, Comparator<? super K> comparator) {
        return fromEntries((Comparator) com.google.common.base.O5Z56VT6.uYRSwDm(comparator), false, iterable);
    }

    public static <K extends Comparable<? super K>, V> S9Hj6Bxi of(K k10, V v10, K k11, V v11) {
        return fromEntries(QeEV5ji.entryOf(k10, v10), QeEV5ji.entryOf(k11, v11));
    }

    public static <K extends Comparable<? super K>, V> S9Hj6Bxi of(K k10, V v10, K k11, V v11, K k12, V v12) {
        return fromEntries(QeEV5ji.entryOf(k10, v10), QeEV5ji.entryOf(k11, v11), QeEV5ji.entryOf(k12, v12));
    }

    public static <K extends Comparable<? super K>, V> S9Hj6Bxi of(K k10, V v10, K k11, V v11, K k12, V v12, K k13, V v13) {
        return fromEntries(QeEV5ji.entryOf(k10, v10), QeEV5ji.entryOf(k11, v11), QeEV5ji.entryOf(k12, v12), QeEV5ji.entryOf(k13, v13));
    }

    public static <K extends Comparable<? super K>, V> S9Hj6Bxi of(K k10, V v10, K k11, V v11, K k12, V v12, K k13, V v13, K k14, V v14) {
        return fromEntries(QeEV5ji.entryOf(k10, v10), QeEV5ji.entryOf(k11, v11), QeEV5ji.entryOf(k12, v12), QeEV5ji.entryOf(k13, v13), QeEV5ji.entryOf(k14, v14));
    }

    public static <K extends Comparable<? super K>, V> S9Hj6Bxi of(K k10, V v10, K k11, V v11, K k12, V v12, K k13, V v13, K k14, V v14, K k15, V v15) {
        return fromEntries(QeEV5ji.entryOf(k10, v10), QeEV5ji.entryOf(k11, v11), QeEV5ji.entryOf(k12, v12), QeEV5ji.entryOf(k13, v13), QeEV5ji.entryOf(k14, v14), QeEV5ji.entryOf(k15, v15));
    }

    public static <K extends Comparable<? super K>, V> S9Hj6Bxi of(K k10, V v10, K k11, V v11, K k12, V v12, K k13, V v13, K k14, V v14, K k15, V v15, K k16, V v16) {
        return fromEntries(QeEV5ji.entryOf(k10, v10), QeEV5ji.entryOf(k11, v11), QeEV5ji.entryOf(k12, v12), QeEV5ji.entryOf(k13, v13), QeEV5ji.entryOf(k14, v14), QeEV5ji.entryOf(k15, v15), QeEV5ji.entryOf(k16, v16));
    }

    public static <K extends Comparable<? super K>, V> S9Hj6Bxi of(K k10, V v10, K k11, V v11, K k12, V v12, K k13, V v13, K k14, V v14, K k15, V v15, K k16, V v16, K k17, V v17) {
        return fromEntries(QeEV5ji.entryOf(k10, v10), QeEV5ji.entryOf(k11, v11), QeEV5ji.entryOf(k12, v12), QeEV5ji.entryOf(k13, v13), QeEV5ji.entryOf(k14, v14), QeEV5ji.entryOf(k15, v15), QeEV5ji.entryOf(k16, v16), QeEV5ji.entryOf(k17, v17));
    }

    public static <K extends Comparable<? super K>, V> S9Hj6Bxi of(K k10, V v10, K k11, V v11, K k12, V v12, K k13, V v13, K k14, V v14, K k15, V v15, K k16, V v16, K k17, V v17, K k18, V v18) {
        return fromEntries(QeEV5ji.entryOf(k10, v10), QeEV5ji.entryOf(k11, v11), QeEV5ji.entryOf(k12, v12), QeEV5ji.entryOf(k13, v13), QeEV5ji.entryOf(k14, v14), QeEV5ji.entryOf(k15, v15), QeEV5ji.entryOf(k16, v16), QeEV5ji.entryOf(k17, v17), QeEV5ji.entryOf(k18, v18));
    }

    public static <K extends Comparable<? super K>, V> S9Hj6Bxi of(K k10, V v10, K k11, V v11, K k12, V v12, K k13, V v13, K k14, V v14, K k15, V v15, K k16, V v16, K k17, V v17, K k18, V v18, K k19, V v19) {
        return fromEntries(QeEV5ji.entryOf(k10, v10), QeEV5ji.entryOf(k11, v11), QeEV5ji.entryOf(k12, v12), QeEV5ji.entryOf(k13, v13), QeEV5ji.entryOf(k14, v14), QeEV5ji.entryOf(k15, v15), QeEV5ji.entryOf(k16, v16), QeEV5ji.entryOf(k17, v17), QeEV5ji.entryOf(k18, v18), QeEV5ji.entryOf(k19, v19));
    }

    @Deprecated
    public static <K, V> S9Hj6Bxi of(K k10, V v10) {
        throw new UnsupportedOperationException();
    }

    @Deprecated
    public static <K, V> S9Hj6Bxi of(K k10, V v10, K k11, V v11) {
        throw new UnsupportedOperationException();
    }

    @Deprecated
    public static <K, V> S9Hj6Bxi of(K k10, V v10, K k11, V v11, K k12, V v12) {
        throw new UnsupportedOperationException();
    }

    @Deprecated
    public static <K, V> S9Hj6Bxi of(K k10, V v10, K k11, V v11, K k12, V v12, K k13, V v13) {
        throw new UnsupportedOperationException();
    }

    @Deprecated
    public static <K, V> S9Hj6Bxi of(K k10, V v10, K k11, V v11, K k12, V v12, K k13, V v13, K k14, V v14) {
        throw new UnsupportedOperationException();
    }

    @Deprecated
    public static <K, V> S9Hj6Bxi of(K k10, V v10, K k11, V v11, K k12, V v12, K k13, V v13, K k14, V v14, K k15, V v15) {
        throw new UnsupportedOperationException();
    }

    @Deprecated
    public static <K, V> S9Hj6Bxi of(K k10, V v10, K k11, V v11, K k12, V v12, K k13, V v13, K k14, V v14, K k15, V v15, K k16, V v16) {
        throw new UnsupportedOperationException();
    }

    @Deprecated
    public static <K, V> S9Hj6Bxi of(K k10, V v10, K k11, V v11, K k12, V v12, K k13, V v13, K k14, V v14, K k15, V v15, K k16, V v16, K k17, V v17) {
        throw new UnsupportedOperationException();
    }

    @Deprecated
    public static <K, V> S9Hj6Bxi of(K k10, V v10, K k11, V v11, K k12, V v12, K k13, V v13, K k14, V v14, K k15, V v15, K k16, V v16, K k17, V v17, K k18, V v18) {
        throw new UnsupportedOperationException();
    }

    @Deprecated
    public static <K, V> S9Hj6Bxi of(K k10, V v10, K k11, V v11, K k12, V v12, K k13, V v13, K k14, V v14, K k15, V v15, K k16, V v16, K k17, V v17, K k18, V v18, K k19, V v19) {
        throw new UnsupportedOperationException();
    }
}
