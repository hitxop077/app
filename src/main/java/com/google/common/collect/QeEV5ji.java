package com.google.common.collect;

import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.io.Serializable;
import java.util.AbstractMap;
import java.util.Arrays;
import java.util.BitSet;
import java.util.Collection;
import java.util.Comparator;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import java.util.SortedMap;
import java.util.function.BinaryOperator;
import java.util.function.Function;
import java.util.stream.Collector;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public abstract class QeEV5ji implements Map, Serializable {
    static final Map.Entry<?, ?>[] EMPTY_ENTRY_ARRAY = new Map.Entry[0];
    private static final long serialVersionUID = 912559;
    private transient GAJbYy entrySet;
    private transient GAJbYy keySet;
    private transient PxxW8Q1 multimapView;
    private transient Wl27nX2 values;

    /* JADX INFO: compiled from: Obfuscated */
    public static class AAnYcst {
        public Object[] aXYSYCVY;
        public int eLbhX59K;
        public Comparator eszJ2B0a;
        public MY3jR ivfTYNl;
        public boolean zDWsfFRp;

        /* JADX INFO: compiled from: Obfuscated */
        public static final class MY3jR {
            public final Object aXYSYCVY;
            public final Object eLbhX59K;
            public final Object eszJ2B0a;

            public MY3jR(Object obj, Object obj2, Object obj3) {
                this.eszJ2B0a = obj;
                this.aXYSYCVY = obj2;
                this.eLbhX59K = obj3;
            }

            public IllegalArgumentException eszJ2B0a() {
                return new IllegalArgumentException("Multiple entries with same key: " + this.eszJ2B0a + p497q7.SFMiYa.EQUAL_TO + this.aXYSYCVY + " and " + this.eszJ2B0a + p497q7.SFMiYa.EQUAL_TO + this.eLbhX59K);
            }
        }

        public AAnYcst() {
            this(4);
        }

        private void osx7Pl0E(int i10) {
            int i11 = i10 * 2;
            Object[] objArr = this.aXYSYCVY;
            if (i11 > objArr.length) {
                this.aXYSYCVY = Arrays.copyOf(objArr, Wl27nX2.AAnYcst.osx7Pl0E(objArr.length, i11));
                this.zDWsfFRp = false;
            }
        }

        public static void q1ORKN(Object[] objArr, int i10, Comparator comparator) {
            Map.Entry[] entryArr = new Map.Entry[i10];
            for (int i11 = 0; i11 < i10; i11++) {
                int i12 = i11 * 2;
                Object obj = objArr[i12];
                Objects.requireNonNull(obj);
                Object obj2 = objArr[i12 + 1];
                Objects.requireNonNull(obj2);
                entryArr[i11] = new AbstractMap.SimpleImmutableEntry(obj, obj2);
            }
            Arrays.sort(entryArr, 0, i10, TYys0Y.from(comparator).onResultOf(IWF8xU2q.jAM6dcNA()));
            for (int i13 = 0; i13 < i10; i13++) {
                int i14 = i13 * 2;
                objArr[i14] = entryArr[i13].getKey();
                objArr[i14 + 1] = entryArr[i13].getValue();
            }
        }

        public final QeEV5ji aXYSYCVY(boolean z10) {
            Object[] objArrDUI84;
            MY3jR mY3jR;
            MY3jR mY3jR2;
            if (z10 && (mY3jR2 = this.ivfTYNl) != null) {
                throw mY3jR2.eszJ2B0a();
            }
            int length = this.eLbhX59K;
            if (this.eszJ2B0a == null) {
                objArrDUI84 = this.aXYSYCVY;
            } else {
                if (this.zDWsfFRp) {
                    this.aXYSYCVY = Arrays.copyOf(this.aXYSYCVY, length * 2);
                }
                objArrDUI84 = this.aXYSYCVY;
                if (!z10) {
                    objArrDUI84 = dUI84(objArrDUI84, this.eLbhX59K);
                    if (objArrDUI84.length < this.aXYSYCVY.length) {
                        length = objArrDUI84.length >>> 1;
                    }
                }
                q1ORKN(objArrDUI84, length, this.eszJ2B0a);
            }
            this.zDWsfFRp = true;
            PEHS84h pEHS84hCreate = PEHS84h.create(length, objArrDUI84, this);
            if (!z10 || (mY3jR = this.ivfTYNl) == null) {
                return pEHS84hCreate;
            }
            throw mY3jR.eszJ2B0a();
        }

        public final Object[] dUI84(Object[] objArr, int i10) {
            HashSet hashSet = new HashSet();
            BitSet bitSet = new BitSet();
            for (int i11 = i10 - 1; i11 >= 0; i11--) {
                Object obj = objArr[i11 * 2];
                Objects.requireNonNull(obj);
                if (!hashSet.add(obj)) {
                    bitSet.set(i11);
                }
            }
            if (bitSet.isEmpty()) {
                return objArr;
            }
            Object[] objArr2 = new Object[(i10 - bitSet.cardinality()) * 2];
            int i12 = 0;
            int i13 = 0;
            while (i12 < i10 * 2) {
                if (bitSet.get(i12 >>> 1)) {
                    i12 += 2;
                } else {
                    int i14 = i13 + 1;
                    int i15 = i12 + 1;
                    Object obj2 = objArr[i12];
                    Objects.requireNonNull(obj2);
                    objArr2[i13] = obj2;
                    i13 += 2;
                    i12 += 2;
                    Object obj3 = objArr[i15];
                    Objects.requireNonNull(obj3);
                    objArr2[i14] = obj3;
                }
            }
            return objArr2;
        }

        public QeEV5ji eLbhX59K() {
            return aXYSYCVY(false);
        }

        public QeEV5ji eszJ2B0a() {
            return zDWsfFRp();
        }

        public AAnYcst ivfTYNl(AAnYcst aAnYcst) {
            com.google.common.base.O5Z56VT6.uYRSwDm(aAnYcst);
            osx7Pl0E(this.eLbhX59K + aAnYcst.eLbhX59K);
            System.arraycopy(aAnYcst.aXYSYCVY, 0, this.aXYSYCVY, this.eLbhX59K * 2, aAnYcst.eLbhX59K * 2);
            this.eLbhX59K += aAnYcst.eLbhX59K;
            return this;
        }

        public AAnYcst oZ7qYn(Object obj, Object obj2) {
            osx7Pl0E(this.eLbhX59K + 1);
            Wg91SLQ.eszJ2B0a(obj, obj2);
            Object[] objArr = this.aXYSYCVY;
            int i10 = this.eLbhX59K;
            objArr[i10 * 2] = obj;
            objArr[(i10 * 2) + 1] = obj2;
            this.eLbhX59K = i10 + 1;
            return this;
        }

        public AAnYcst qLLw0g(Map map) {
            return zPJpxWz(map.entrySet());
        }

        public AAnYcst rjljd6i(Map.Entry entry) {
            return oZ7qYn(entry.getKey(), entry.getValue());
        }

        public QeEV5ji zDWsfFRp() {
            return aXYSYCVY(true);
        }

        public AAnYcst zPJpxWz(Iterable iterable) {
            if (iterable instanceof Collection) {
                osx7Pl0E(this.eLbhX59K + ((Collection) iterable).size());
            }
            Iterator it2 = iterable.iterator();
            while (it2.hasNext()) {
                rjljd6i((Map.Entry) it2.next());
            }
            return this;
        }

        public AAnYcst(int i10) {
            this.aXYSYCVY = new Object[i10 * 2];
            this.eLbhX59K = 0;
            this.zDWsfFRp = false;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public final class LNd998w extends RFQ3AA8 {

        /* JADX INFO: compiled from: Obfuscated */
        public class MY3jR extends Acgsei {
            public final /* synthetic */ Iterator njNibPNp;
            public final /* synthetic */ LNd998w vo5p9AUA;

            /* JADX INFO: renamed from: com.google.common.collect.QeEV5ji$LNd998w$MY3jR$MY3jR, reason: collision with other inner class name */
            /* JADX INFO: compiled from: Obfuscated */
            public class C0874MY3jR extends XbU7b {
                public final /* synthetic */ Map.Entry njNibPNp;
                public final /* synthetic */ MY3jR vo5p9AUA;

                public C0874MY3jR(MY3jR mY3jR, Map.Entry entry) {
                    this.njNibPNp = entry;
                    this.vo5p9AUA = mY3jR;
                }

                @Override // com.google.common.collect.XbU7b, java.util.Map.Entry
                /* JADX INFO: renamed from: eszJ2B0a, reason: merged with bridge method [inline-methods] */
                public GAJbYy getValue() {
                    return GAJbYy.of(this.njNibPNp.getValue());
                }

                @Override // com.google.common.collect.XbU7b, java.util.Map.Entry
                public Object getKey() {
                    return this.njNibPNp.getKey();
                }
            }

            public MY3jR(LNd998w lNd998w, Iterator it2) {
                this.njNibPNp = it2;
                this.vo5p9AUA = lNd998w;
            }

            @Override // java.util.Iterator
            /* JADX INFO: renamed from: eszJ2B0a, reason: merged with bridge method [inline-methods] */
            public Map.Entry next() {
                return new C0874MY3jR(this, (Map.Entry) this.njNibPNp.next());
            }

            @Override // java.util.Iterator
            public boolean hasNext() {
                return this.njNibPNp.hasNext();
            }
        }

        private LNd998w() {
        }

        @Override // com.google.common.collect.QeEV5ji, java.util.Map
        public boolean containsKey(Object obj) {
            return QeEV5ji.this.containsKey(obj);
        }

        @Override // com.google.common.collect.QeEV5ji.RFQ3AA8, com.google.common.collect.QeEV5ji
        public GAJbYy createKeySet() {
            return QeEV5ji.this.keySet();
        }

        @Override // com.google.common.collect.QeEV5ji.RFQ3AA8
        public Acgsei entryIterator() {
            return new MY3jR(this, QeEV5ji.this.entrySet().iterator());
        }

        @Override // com.google.common.collect.QeEV5ji, java.util.Map
        public int hashCode() {
            return QeEV5ji.this.hashCode();
        }

        @Override // com.google.common.collect.QeEV5ji
        public boolean isHashCodeFast() {
            return QeEV5ji.this.isHashCodeFast();
        }

        @Override // com.google.common.collect.QeEV5ji
        public boolean isPartialView() {
            return QeEV5ji.this.isPartialView();
        }

        @Override // java.util.Map
        public int size() {
            return QeEV5ji.this.size();
        }

        @Override // com.google.common.collect.QeEV5ji.RFQ3AA8, com.google.common.collect.QeEV5ji
        public Object writeReplace() {
            return super.writeReplace();
        }

        public /* synthetic */ LNd998w(QeEV5ji qeEV5ji, MY3jR mY3jR) {
            this();
        }

        @Override // com.google.common.collect.QeEV5ji, java.util.Map
        public GAJbYy get(Object obj) {
            Object obj2 = QeEV5ji.this.get(obj);
            if (obj2 == null) {
                return null;
            }
            return GAJbYy.of(obj2);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class MY3jR extends Acgsei {
        public final /* synthetic */ Acgsei njNibPNp;
        public final /* synthetic */ QeEV5ji vo5p9AUA;

        public MY3jR(QeEV5ji qeEV5ji, Acgsei acgsei) {
            this.njNibPNp = acgsei;
            this.vo5p9AUA = qeEV5ji;
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.njNibPNp.hasNext();
        }

        @Override // java.util.Iterator
        public Object next() {
            return ((Map.Entry) this.njNibPNp.next()).getKey();
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static class N1vNRFSd implements Serializable {
        private static final boolean USE_LEGACY_SERIALIZATION = true;
        private static final long serialVersionUID = 0;
        private final Object keys;
        private final Object values;

        public N1vNRFSd(QeEV5ji qeEV5ji) {
            Object[] objArr = new Object[qeEV5ji.size()];
            Object[] objArr2 = new Object[qeEV5ji.size()];
            Acgsei it2 = qeEV5ji.entrySet().iterator();
            int i10 = 0;
            while (it2.hasNext()) {
                Map.Entry entry = (Map.Entry) it2.next();
                objArr[i10] = entry.getKey();
                objArr2[i10] = entry.getValue();
                i10++;
            }
            this.keys = objArr;
            this.values = objArr2;
        }

        public final Object legacyReadResolve() {
            Object[] objArr = (Object[]) this.keys;
            Object[] objArr2 = (Object[]) this.values;
            AAnYcst aAnYcstMakeBuilder = makeBuilder(objArr.length);
            for (int i10 = 0; i10 < objArr.length; i10++) {
                aAnYcstMakeBuilder.oZ7qYn(objArr[i10], objArr2[i10]);
            }
            return aAnYcstMakeBuilder.zDWsfFRp();
        }

        public AAnYcst makeBuilder(int i10) {
            return new AAnYcst(i10);
        }

        public final Object readResolve() {
            Object obj = this.keys;
            if (!(obj instanceof GAJbYy)) {
                return legacyReadResolve();
            }
            GAJbYy gAJbYy = (GAJbYy) obj;
            Wl27nX2 wl27nX2 = (Wl27nX2) this.values;
            AAnYcst aAnYcstMakeBuilder = makeBuilder(gAJbYy.size());
            Acgsei it2 = gAJbYy.iterator();
            Acgsei it3 = wl27nX2.iterator();
            while (it2.hasNext()) {
                aAnYcstMakeBuilder.oZ7qYn(it2.next(), it3.next());
            }
            return aAnYcstMakeBuilder.zDWsfFRp();
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static abstract class RFQ3AA8 extends QeEV5ji {

        /* JADX INFO: compiled from: Obfuscated */
        public class MY3jR extends S104V {
            public MY3jR() {
            }

            @Override // com.google.common.collect.S104V
            public QeEV5ji map() {
                return RFQ3AA8.this;
            }

            @Override // com.google.common.collect.S104V, com.google.common.collect.GAJbYy, com.google.common.collect.Wl27nX2
            public Object writeReplace() {
                return super.writeReplace();
            }

            @Override // com.google.common.collect.GAJbYy, com.google.common.collect.Wl27nX2, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
            public Acgsei iterator() {
                return RFQ3AA8.this.entryIterator();
            }
        }

        @Override // com.google.common.collect.QeEV5ji
        public GAJbYy createEntrySet() {
            return new MY3jR();
        }

        @Override // com.google.common.collect.QeEV5ji
        public GAJbYy createKeySet() {
            return new Xad7syi(this);
        }

        @Override // com.google.common.collect.QeEV5ji
        public Wl27nX2 createValues() {
            return new MHwrO(this);
        }

        public abstract Acgsei entryIterator();

        @Override // com.google.common.collect.QeEV5ji, java.util.Map
        public /* bridge */ /* synthetic */ Set entrySet() {
            return super.entrySet();
        }

        @Override // com.google.common.collect.QeEV5ji, java.util.Map
        public /* bridge */ /* synthetic */ Set keySet() {
            return super.keySet();
        }

        @Override // com.google.common.collect.QeEV5ji, java.util.Map
        public /* bridge */ /* synthetic */ Collection values() {
            return super.values();
        }

        @Override // com.google.common.collect.QeEV5ji
        public Object writeReplace() {
            return super.writeReplace();
        }
    }

    public static <K, V> AAnYcst builder() {
        return new AAnYcst();
    }

    public static <K, V> AAnYcst builderWithExpectedSize(int i10) {
        Wg91SLQ.aXYSYCVY(i10, "expectedSize");
        return new AAnYcst(i10);
    }

    public static void checkNoConflict(boolean z10, String str, Object obj, Object obj2) {
        if (!z10) {
            throw conflictException(str, obj, obj2);
        }
    }

    public static IllegalArgumentException conflictException(String str, Object obj, Object obj2) {
        return new IllegalArgumentException("Multiple entries with same " + str + ": " + obj + " and " + obj2);
    }

    public static <K, V> QeEV5ji copyOf(Map<? extends K, ? extends V> map) {
        if ((map instanceof QeEV5ji) && !(map instanceof SortedMap)) {
            QeEV5ji qeEV5ji = (QeEV5ji) map;
            if (!qeEV5ji.isPartialView()) {
                return qeEV5ji;
            }
        }
        return copyOf(map.entrySet());
    }

    public static <K, V> Map.Entry<K, V> entryOf(K k10, V v10) {
        Wg91SLQ.eszJ2B0a(k10, v10);
        return new AbstractMap.SimpleImmutableEntry(k10, v10);
    }

    public static <K, V> QeEV5ji of() {
        return PEHS84h.EMPTY;
    }

    @SafeVarargs
    public static <K, V> QeEV5ji ofEntries(Map.Entry<? extends K, ? extends V>... entryArr) {
        return copyOf(Arrays.asList(entryArr));
    }

    private void readObject(ObjectInputStream objectInputStream) throws InvalidObjectException {
        throw new InvalidObjectException("Use SerializedForm");
    }

    public static <T, K, V> Collector<T, ?, QeEV5ji> toImmutableMap(Function<? super T, ? extends K> function, Function<? super T, ? extends V> function2) {
        return AjKBk.bsO5Vo(function, function2);
    }

    public PxxW8Q1 asMultimap() {
        if (isEmpty()) {
            return PxxW8Q1.of();
        }
        PxxW8Q1 pxxW8Q1 = this.multimapView;
        if (pxxW8Q1 != null) {
            return pxxW8Q1;
        }
        PxxW8Q1 pxxW8Q2 = new PxxW8Q1(new LNd998w(this, null), size(), null);
        this.multimapView = pxxW8Q2;
        return pxxW8Q2;
    }

    @Override // java.util.Map
    @Deprecated
    public final void clear() {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.Map
    public boolean containsKey(Object obj) {
        return get(obj) != null;
    }

    @Override // java.util.Map
    public boolean containsValue(Object obj) {
        return values().contains(obj);
    }

    public abstract GAJbYy createEntrySet();

    public abstract GAJbYy createKeySet();

    public abstract Wl27nX2 createValues();

    @Override // java.util.Map
    public boolean equals(Object obj) {
        return IWF8xU2q.zDWsfFRp(this, obj);
    }

    @Override // java.util.Map
    public abstract Object get(Object obj);

    @Override // java.util.Map
    public final Object getOrDefault(Object obj, Object obj2) {
        Object obj3 = get(obj);
        return obj3 != null ? obj3 : obj2;
    }

    @Override // java.util.Map
    public int hashCode() {
        return NrgHOGN.zDWsfFRp(entrySet());
    }

    @Override // java.util.Map
    public boolean isEmpty() {
        return size() == 0;
    }

    public boolean isHashCodeFast() {
        return false;
    }

    public abstract boolean isPartialView();

    public Acgsei keyIterator() {
        return new MY3jR(this, entrySet().iterator());
    }

    @Override // java.util.Map
    @Deprecated
    public final Object put(Object obj, Object obj2) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.Map
    @Deprecated
    public final void putAll(Map<Object, Object> map) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.Map
    @Deprecated
    public final Object remove(Object obj) {
        throw new UnsupportedOperationException();
    }

    public String toString() {
        return IWF8xU2q.rJCQt16(this);
    }

    public Object writeReplace() {
        return new N1vNRFSd(this);
    }

    public static <K, V> QeEV5ji of(K k10, V v10) {
        Wg91SLQ.eszJ2B0a(k10, v10);
        return PEHS84h.create(1, new Object[]{k10, v10});
    }

    public static <T, K, V> Collector<T, ?, QeEV5ji> toImmutableMap(Function<? super T, ? extends K> function, Function<? super T, ? extends V> function2, BinaryOperator<V> binaryOperator) {
        return AjKBk.sMxPLer(function, function2, binaryOperator);
    }

    @Override // java.util.Map
    public GAJbYy entrySet() {
        GAJbYy gAJbYy = this.entrySet;
        if (gAJbYy != null) {
            return gAJbYy;
        }
        GAJbYy gAJbYyCreateEntrySet = createEntrySet();
        this.entrySet = gAJbYyCreateEntrySet;
        return gAJbYyCreateEntrySet;
    }

    @Override // java.util.Map
    public GAJbYy keySet() {
        GAJbYy gAJbYy = this.keySet;
        if (gAJbYy != null) {
            return gAJbYy;
        }
        GAJbYy gAJbYyCreateKeySet = createKeySet();
        this.keySet = gAJbYyCreateKeySet;
        return gAJbYyCreateKeySet;
    }

    @Override // java.util.Map
    public Wl27nX2 values() {
        Wl27nX2 wl27nX2 = this.values;
        if (wl27nX2 != null) {
            return wl27nX2;
        }
        Wl27nX2 wl27nX2CreateValues = createValues();
        this.values = wl27nX2CreateValues;
        return wl27nX2CreateValues;
    }

    public static <K, V> QeEV5ji of(K k10, V v10, K k11, V v11) {
        Wg91SLQ.eszJ2B0a(k10, v10);
        Wg91SLQ.eszJ2B0a(k11, v11);
        return PEHS84h.create(2, new Object[]{k10, v10, k11, v11});
    }

    public static <K, V> QeEV5ji copyOf(Iterable<? extends Map.Entry<? extends K, ? extends V>> iterable) {
        AAnYcst aAnYcst = new AAnYcst(iterable instanceof Collection ? ((Collection) iterable).size() : 4);
        aAnYcst.zPJpxWz(iterable);
        return aAnYcst.eszJ2B0a();
    }

    public static <K, V> QeEV5ji of(K k10, V v10, K k11, V v11, K k12, V v12) {
        Wg91SLQ.eszJ2B0a(k10, v10);
        Wg91SLQ.eszJ2B0a(k11, v11);
        Wg91SLQ.eszJ2B0a(k12, v12);
        return PEHS84h.create(3, new Object[]{k10, v10, k11, v11, k12, v12});
    }

    public static <K, V> QeEV5ji of(K k10, V v10, K k11, V v11, K k12, V v12, K k13, V v13) {
        Wg91SLQ.eszJ2B0a(k10, v10);
        Wg91SLQ.eszJ2B0a(k11, v11);
        Wg91SLQ.eszJ2B0a(k12, v12);
        Wg91SLQ.eszJ2B0a(k13, v13);
        return PEHS84h.create(4, new Object[]{k10, v10, k11, v11, k12, v12, k13, v13});
    }

    public static <K, V> QeEV5ji of(K k10, V v10, K k11, V v11, K k12, V v12, K k13, V v13, K k14, V v14) {
        Wg91SLQ.eszJ2B0a(k10, v10);
        Wg91SLQ.eszJ2B0a(k11, v11);
        Wg91SLQ.eszJ2B0a(k12, v12);
        Wg91SLQ.eszJ2B0a(k13, v13);
        Wg91SLQ.eszJ2B0a(k14, v14);
        return PEHS84h.create(5, new Object[]{k10, v10, k11, v11, k12, v12, k13, v13, k14, v14});
    }

    public static <K, V> QeEV5ji of(K k10, V v10, K k11, V v11, K k12, V v12, K k13, V v13, K k14, V v14, K k15, V v15) {
        Wg91SLQ.eszJ2B0a(k10, v10);
        Wg91SLQ.eszJ2B0a(k11, v11);
        Wg91SLQ.eszJ2B0a(k12, v12);
        Wg91SLQ.eszJ2B0a(k13, v13);
        Wg91SLQ.eszJ2B0a(k14, v14);
        Wg91SLQ.eszJ2B0a(k15, v15);
        return PEHS84h.create(6, new Object[]{k10, v10, k11, v11, k12, v12, k13, v13, k14, v14, k15, v15});
    }

    public static <K, V> QeEV5ji of(K k10, V v10, K k11, V v11, K k12, V v12, K k13, V v13, K k14, V v14, K k15, V v15, K k16, V v16) {
        Wg91SLQ.eszJ2B0a(k10, v10);
        Wg91SLQ.eszJ2B0a(k11, v11);
        Wg91SLQ.eszJ2B0a(k12, v12);
        Wg91SLQ.eszJ2B0a(k13, v13);
        Wg91SLQ.eszJ2B0a(k14, v14);
        Wg91SLQ.eszJ2B0a(k15, v15);
        Wg91SLQ.eszJ2B0a(k16, v16);
        return PEHS84h.create(7, new Object[]{k10, v10, k11, v11, k12, v12, k13, v13, k14, v14, k15, v15, k16, v16});
    }

    public static <K, V> QeEV5ji of(K k10, V v10, K k11, V v11, K k12, V v12, K k13, V v13, K k14, V v14, K k15, V v15, K k16, V v16, K k17, V v17) {
        Wg91SLQ.eszJ2B0a(k10, v10);
        Wg91SLQ.eszJ2B0a(k11, v11);
        Wg91SLQ.eszJ2B0a(k12, v12);
        Wg91SLQ.eszJ2B0a(k13, v13);
        Wg91SLQ.eszJ2B0a(k14, v14);
        Wg91SLQ.eszJ2B0a(k15, v15);
        Wg91SLQ.eszJ2B0a(k16, v16);
        Wg91SLQ.eszJ2B0a(k17, v17);
        return PEHS84h.create(8, new Object[]{k10, v10, k11, v11, k12, v12, k13, v13, k14, v14, k15, v15, k16, v16, k17, v17});
    }

    public static <K, V> QeEV5ji of(K k10, V v10, K k11, V v11, K k12, V v12, K k13, V v13, K k14, V v14, K k15, V v15, K k16, V v16, K k17, V v17, K k18, V v18) {
        Wg91SLQ.eszJ2B0a(k10, v10);
        Wg91SLQ.eszJ2B0a(k11, v11);
        Wg91SLQ.eszJ2B0a(k12, v12);
        Wg91SLQ.eszJ2B0a(k13, v13);
        Wg91SLQ.eszJ2B0a(k14, v14);
        Wg91SLQ.eszJ2B0a(k15, v15);
        Wg91SLQ.eszJ2B0a(k16, v16);
        Wg91SLQ.eszJ2B0a(k17, v17);
        Wg91SLQ.eszJ2B0a(k18, v18);
        return PEHS84h.create(9, new Object[]{k10, v10, k11, v11, k12, v12, k13, v13, k14, v14, k15, v15, k16, v16, k17, v17, k18, v18});
    }

    public static <K, V> QeEV5ji of(K k10, V v10, K k11, V v11, K k12, V v12, K k13, V v13, K k14, V v14, K k15, V v15, K k16, V v16, K k17, V v17, K k18, V v18, K k19, V v19) {
        Wg91SLQ.eszJ2B0a(k10, v10);
        Wg91SLQ.eszJ2B0a(k11, v11);
        Wg91SLQ.eszJ2B0a(k12, v12);
        Wg91SLQ.eszJ2B0a(k13, v13);
        Wg91SLQ.eszJ2B0a(k14, v14);
        Wg91SLQ.eszJ2B0a(k15, v15);
        Wg91SLQ.eszJ2B0a(k16, v16);
        Wg91SLQ.eszJ2B0a(k17, v17);
        Wg91SLQ.eszJ2B0a(k18, v18);
        Wg91SLQ.eszJ2B0a(k19, v19);
        return PEHS84h.create(10, new Object[]{k10, v10, k11, v11, k12, v12, k13, v13, k14, v14, k15, v15, k16, v16, k17, v17, k18, v18, k19, v19});
    }
}
