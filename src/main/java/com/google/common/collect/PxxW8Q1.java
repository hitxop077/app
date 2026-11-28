package com.google.common.collect;

import java.io.IOException;
import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.util.Collection;
import java.util.Comparator;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import java.util.function.Function;
import java.util.stream.Collector;
import java.util.stream.Stream;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public class PxxW8Q1 extends DuA2vx implements XyHtCm {
    private static final long serialVersionUID = 0;
    private final transient GAJbYy emptySet;
    private transient GAJbYy entries;
    private transient PxxW8Q1 inverse;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst extends GAJbYy {
        private final transient PxxW8Q1 multimap;

        public AAnYcst(PxxW8Q1 pxxW8Q1) {
            this.multimap = pxxW8Q1;
        }

        @Override // com.google.common.collect.Wl27nX2, java.util.AbstractCollection, java.util.Collection, com.google.common.collect.QwG7ExJ
        public boolean contains(Object obj) {
            if (!(obj instanceof Map.Entry)) {
                return false;
            }
            Map.Entry entry = (Map.Entry) obj;
            return this.multimap.containsEntry(entry.getKey(), entry.getValue());
        }

        @Override // com.google.common.collect.Wl27nX2
        public boolean isPartialView() {
            return false;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public int size() {
            return this.multimap.size();
        }

        @Override // com.google.common.collect.GAJbYy, com.google.common.collect.Wl27nX2
        public Object writeReplace() {
            return super.writeReplace();
        }

        @Override // com.google.common.collect.GAJbYy, com.google.common.collect.Wl27nX2, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
        public Acgsei iterator() {
            return this.multimap.entryIterator();
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR extends DuA2vx.RFQ3AA8 {
        public MY3jR() {
        }

        @Override // com.google.common.collect.DuA2vx.RFQ3AA8
        public Wl27nX2.AAnYcst ivfTYNl(int i10) {
            Comparator comparator = this.eLbhX59K;
            return comparator == null ? GAJbYy.builderWithExpectedSize(i10) : new KeEzd6Yp.MY3jR(comparator, i10);
        }

        @Override // com.google.common.collect.DuA2vx.RFQ3AA8
        /* JADX INFO: renamed from: q1ORKN, reason: merged with bridge method [inline-methods] */
        public MY3jR osx7Pl0E(Object obj, Object obj2) {
            super.osx7Pl0E(obj, obj2);
            return this;
        }

        public MY3jR qLLw0g(DuA2vx.RFQ3AA8 rfq3aa8) {
            super.aXYSYCVY(rfq3aa8);
            return this;
        }

        @Override // com.google.common.collect.DuA2vx.RFQ3AA8
        /* JADX INFO: renamed from: uTIfLNK0, reason: merged with bridge method [inline-methods] */
        public MY3jR dUI84(Map.Entry entry) {
            super.dUI84(entry);
            return this;
        }

        public MY3jR uYRSwDm(Iterable iterable) {
            super.oZ7qYn(iterable);
            return this;
        }

        @Override // com.google.common.collect.DuA2vx.RFQ3AA8
        /* JADX INFO: renamed from: yxejkub, reason: merged with bridge method [inline-methods] */
        public MY3jR rjljd6i(Object obj, Iterable iterable) {
            super.rjljd6i(obj, iterable);
            return this;
        }

        @Override // com.google.common.collect.DuA2vx.RFQ3AA8
        public int zDWsfFRp(int i10, Iterable iterable) {
            return iterable instanceof Set ? Math.max(i10, ((Set) iterable).size()) : i10;
        }

        public PxxW8Q1 zPJpxWz() {
            Map map = this.eszJ2B0a;
            if (map == null) {
                return PxxW8Q1.of();
            }
            Collection collectionEntrySet = map.entrySet();
            Comparator comparator = this.aXYSYCVY;
            if (comparator != null) {
                collectionEntrySet = TYys0Y.from(comparator).onKeys().immutableSortedCopy(collectionEntrySet);
            }
            return PxxW8Q1.fromMapBuilderEntries(collectionEntrySet, this.eLbhX59K);
        }

        public MY3jR(int i10) {
            super(i10);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class RFQ3AA8 {
        public static final ZzUok5.AAnYcst eszJ2B0a = ZzUok5.eszJ2B0a(PxxW8Q1.class, "emptySet");
    }

    public PxxW8Q1(QeEV5ji qeEV5ji, int i10, Comparator<Object> comparator) {
        super(qeEV5ji, i10);
        this.emptySet = emptySet(comparator);
    }

    public static <K, V> MY3jR builder() {
        return new MY3jR();
    }

    public static <K, V> MY3jR builderWithExpectedKeys(int i10) {
        Wg91SLQ.aXYSYCVY(i10, "expectedKeys");
        return new MY3jR(i10);
    }

    public static <K, V> PxxW8Q1 copyOf(Ncz6mJ ncz6mJ) {
        return copyOf(ncz6mJ, null);
    }

    private static <V> GAJbYy emptySet(Comparator<? super V> comparator) {
        return comparator == null ? GAJbYy.of() : KeEzd6Yp.emptySet(comparator);
    }

    public static <T, K, V> Collector<T, ?, PxxW8Q1> flatteningToImmutableSetMultimap(Function<? super T, ? extends K> function, Function<? super T, ? extends Stream<? extends V>> function2) {
        return AjKBk.jAM6dcNA(function, function2);
    }

    public static <K, V> PxxW8Q1 fromMapBuilderEntries(Collection<? extends Map.Entry<K, Wl27nX2.AAnYcst>> collection, Comparator<? super V> comparator) {
        if (collection.isEmpty()) {
            return of();
        }
        QeEV5ji.AAnYcst aAnYcst = new QeEV5ji.AAnYcst(collection.size());
        int size = 0;
        for (Map.Entry<K, Wl27nX2.AAnYcst> entry : collection) {
            K key = entry.getKey();
            GAJbYy gAJbYyValueSet = valueSet(comparator, ((GAJbYy.MY3jR) entry.getValue()).ivfTYNl());
            if (!gAJbYyValueSet.isEmpty()) {
                aAnYcst.oZ7qYn(key, gAJbYyValueSet);
                size += gAJbYyValueSet.size();
            }
        }
        return new PxxW8Q1(aAnYcst.zDWsfFRp(), size, comparator);
    }

    public static <K, V> PxxW8Q1 fromMapEntries(Collection<? extends Map.Entry<? extends K, ? extends Collection<? extends V>>> collection, Comparator<? super V> comparator) {
        if (collection.isEmpty()) {
            return of();
        }
        QeEV5ji.AAnYcst aAnYcst = new QeEV5ji.AAnYcst(collection.size());
        int size = 0;
        for (Map.Entry<? extends K, ? extends Collection<? extends V>> entry : collection) {
            K key = entry.getKey();
            GAJbYy gAJbYyValueSet = valueSet(comparator, entry.getValue());
            if (!gAJbYyValueSet.isEmpty()) {
                aAnYcst.oZ7qYn(key, gAJbYyValueSet);
                size += gAJbYyValueSet.size();
            }
        }
        return new PxxW8Q1(aAnYcst.zDWsfFRp(), size, comparator);
    }

    private PxxW8Q1 invert() {
        MY3jR mY3jRBuilder = builder();
        Acgsei it2 = entries().iterator();
        while (it2.hasNext()) {
            Map.Entry entry = (Map.Entry) it2.next();
            mY3jRBuilder.osx7Pl0E(entry.getValue(), entry.getKey());
        }
        PxxW8Q1 pxxW8Q1ZPJpxWz = mY3jRBuilder.zPJpxWz();
        pxxW8Q1ZPJpxWz.inverse = this;
        return pxxW8Q1ZPJpxWz;
    }

    public static <K, V> PxxW8Q1 of() {
        return HTDmd.INSTANCE;
    }

    private void readObject(ObjectInputStream objectInputStream) throws ClassNotFoundException, IOException {
        objectInputStream.defaultReadObject();
        Comparator comparator = (Comparator) objectInputStream.readObject();
        int i10 = objectInputStream.readInt();
        if (i10 < 0) {
            throw new InvalidObjectException("Invalid key count " + i10);
        }
        QeEV5ji.AAnYcst aAnYcstBuilder = QeEV5ji.builder();
        int i11 = 0;
        for (int i12 = 0; i12 < i10; i12++) {
            Object object = objectInputStream.readObject();
            Objects.requireNonNull(object);
            int i13 = objectInputStream.readInt();
            if (i13 <= 0) {
                throw new InvalidObjectException("Invalid value count " + i13);
            }
            GAJbYy.MY3jR mY3jRValuesBuilder = valuesBuilder(comparator);
            for (int i14 = 0; i14 < i13; i14++) {
                Object object2 = objectInputStream.readObject();
                Objects.requireNonNull(object2);
                mY3jRValuesBuilder.eszJ2B0a(object2);
            }
            GAJbYy gAJbYyIvfTYNl = mY3jRValuesBuilder.ivfTYNl();
            if (gAJbYyIvfTYNl.size() != i13) {
                throw new InvalidObjectException("Duplicate key-value pairs exist for key " + object);
            }
            aAnYcstBuilder.oZ7qYn(object, gAJbYyIvfTYNl);
            i11 += i13;
        }
        try {
            DuA2vx.N1vNRFSd.eszJ2B0a.aXYSYCVY(this, aAnYcstBuilder.zDWsfFRp());
            DuA2vx.N1vNRFSd.aXYSYCVY.eszJ2B0a(this, i11);
            RFQ3AA8.eszJ2B0a.aXYSYCVY(this, emptySet(comparator));
        } catch (IllegalArgumentException e10) {
            throw ((InvalidObjectException) new InvalidObjectException(e10.getMessage()).initCause(e10));
        }
    }

    public static <T, K, V> Collector<T, ?, PxxW8Q1> toImmutableSetMultimap(Function<? super T, ? extends K> function, Function<? super T, ? extends V> function2) {
        return AjKBk.eTQUrp(function, function2);
    }

    private static <V> GAJbYy valueSet(Comparator<? super V> comparator, Collection<? extends V> collection) {
        return comparator == null ? GAJbYy.copyOf((Collection) collection) : KeEzd6Yp.copyOf((Comparator) comparator, (Collection) collection);
    }

    private static <V> GAJbYy.MY3jR valuesBuilder(Comparator<? super V> comparator) {
        return comparator == null ? new GAJbYy.MY3jR() : new KeEzd6Yp.MY3jR(comparator);
    }

    private void writeObject(ObjectOutputStream objectOutputStream) throws IOException {
        objectOutputStream.defaultWriteObject();
        objectOutputStream.writeObject(valueComparator());
        ZzUok5.zDWsfFRp(this, objectOutputStream);
    }

    @Override // com.google.common.collect.DuA2vx
    @Deprecated
    public /* bridge */ /* synthetic */ Wl27nX2 replaceValues(Object obj, Iterable iterable) {
        return replaceValues(obj, (Iterable<Object>) iterable);
    }

    public Comparator<Object> valueComparator() {
        GAJbYy gAJbYy = this.emptySet;
        if (gAJbYy instanceof KeEzd6Yp) {
            return ((KeEzd6Yp) gAJbYy).comparator();
        }
        return null;
    }

    private static <K, V> PxxW8Q1 copyOf(Ncz6mJ ncz6mJ, Comparator<? super V> comparator) {
        com.google.common.base.O5Z56VT6.uYRSwDm(ncz6mJ);
        if (ncz6mJ.isEmpty() && comparator == null) {
            return of();
        }
        if (ncz6mJ instanceof PxxW8Q1) {
            PxxW8Q1 pxxW8Q1 = (PxxW8Q1) ncz6mJ;
            if (!pxxW8Q1.isPartialView()) {
                return pxxW8Q1;
            }
        }
        return fromMapEntries(ncz6mJ.asMap().entrySet(), comparator);
    }

    public static <K, V> PxxW8Q1 of(K k10, V v10) {
        MY3jR mY3jRBuilder = builder();
        mY3jRBuilder.osx7Pl0E(k10, v10);
        return mY3jRBuilder.zPJpxWz();
    }

    @Override // com.google.common.collect.DuA2vx
    public PxxW8Q1 inverse() {
        PxxW8Q1 pxxW8Q1 = this.inverse;
        if (pxxW8Q1 != null) {
            return pxxW8Q1;
        }
        PxxW8Q1 pxxW8Q1Invert = invert();
        this.inverse = pxxW8Q1Invert;
        return pxxW8Q1Invert;
    }

    @Override // com.google.common.collect.DuA2vx
    @Deprecated
    /* JADX INFO: renamed from: replaceValues */
    public /* bridge */ /* synthetic */ Collection mo320replaceValues(Object obj, Iterable iterable) {
        return replaceValues(obj, (Iterable<Object>) iterable);
    }

    @Override // com.google.common.collect.DuA2vx
    @Deprecated
    /* JADX INFO: renamed from: replaceValues */
    public /* bridge */ /* synthetic */ Set mo320replaceValues(Object obj, Iterable iterable) {
        return replaceValues(obj, (Iterable<Object>) iterable);
    }

    @Override // com.google.common.collect.DuA2vx, com.google.common.collect.W7Cnq5, com.google.common.collect.Ncz6mJ
    public GAJbYy entries() {
        GAJbYy gAJbYy = this.entries;
        if (gAJbYy != null) {
            return gAJbYy;
        }
        AAnYcst aAnYcst = new AAnYcst(this);
        this.entries = aAnYcst;
        return aAnYcst;
    }

    @Override // com.google.common.collect.DuA2vx, com.google.common.collect.Ncz6mJ
    public GAJbYy get(Object obj) {
        return (GAJbYy) com.google.common.base.Lx1jI.eszJ2B0a((GAJbYy) this.map.get(obj), this.emptySet);
    }

    @Override // com.google.common.collect.DuA2vx
    @Deprecated
    /* JADX INFO: renamed from: removeAll, reason: merged with bridge method [inline-methods] */
    public final GAJbYy mo319removeAll(Object obj) {
        throw new UnsupportedOperationException();
    }

    @Override // com.google.common.collect.DuA2vx
    @Deprecated
    public final GAJbYy replaceValues(Object obj, Iterable<Object> iterable) {
        throw new UnsupportedOperationException();
    }

    public static <K, V> PxxW8Q1 of(K k10, V v10, K k11, V v11) {
        MY3jR mY3jRBuilder = builder();
        mY3jRBuilder.osx7Pl0E(k10, v10);
        mY3jRBuilder.osx7Pl0E(k11, v11);
        return mY3jRBuilder.zPJpxWz();
    }

    public static <K, V> PxxW8Q1 copyOf(Iterable<? extends Map.Entry<? extends K, ? extends V>> iterable) {
        return new MY3jR().uYRSwDm(iterable).zPJpxWz();
    }

    public static <K, V> PxxW8Q1 of(K k10, V v10, K k11, V v11, K k12, V v12) {
        MY3jR mY3jRBuilder = builder();
        mY3jRBuilder.osx7Pl0E(k10, v10);
        mY3jRBuilder.osx7Pl0E(k11, v11);
        mY3jRBuilder.osx7Pl0E(k12, v12);
        return mY3jRBuilder.zPJpxWz();
    }

    public static <K, V> PxxW8Q1 of(K k10, V v10, K k11, V v11, K k12, V v12, K k13, V v13) {
        MY3jR mY3jRBuilder = builder();
        mY3jRBuilder.osx7Pl0E(k10, v10);
        mY3jRBuilder.osx7Pl0E(k11, v11);
        mY3jRBuilder.osx7Pl0E(k12, v12);
        mY3jRBuilder.osx7Pl0E(k13, v13);
        return mY3jRBuilder.zPJpxWz();
    }

    public static <K, V> PxxW8Q1 of(K k10, V v10, K k11, V v11, K k12, V v12, K k13, V v13, K k14, V v14) {
        MY3jR mY3jRBuilder = builder();
        mY3jRBuilder.osx7Pl0E(k10, v10);
        mY3jRBuilder.osx7Pl0E(k11, v11);
        mY3jRBuilder.osx7Pl0E(k12, v12);
        mY3jRBuilder.osx7Pl0E(k13, v13);
        mY3jRBuilder.osx7Pl0E(k14, v14);
        return mY3jRBuilder.zPJpxWz();
    }
}
