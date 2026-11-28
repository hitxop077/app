package com.google.common.collect;

import java.io.IOException;
import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.util.Collection;
import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.function.Function;
import java.util.stream.Collector;
import java.util.stream.Stream;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public class OTtpwH extends DuA2vx implements AWBQ0Hz {
    private static final long serialVersionUID = 0;
    private transient OTtpwH inverse;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR extends DuA2vx.RFQ3AA8 {
        public MY3jR() {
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

        public OTtpwH zPJpxWz() {
            return (OTtpwH) super.eszJ2B0a();
        }

        public MY3jR(int i10) {
            super(i10);
        }
    }

    public OTtpwH(QeEV5ji qeEV5ji, int i10) {
        super(qeEV5ji, i10);
    }

    public static <K, V> MY3jR builder() {
        return new MY3jR();
    }

    public static <K, V> MY3jR builderWithExpectedKeys(int i10) {
        Wg91SLQ.aXYSYCVY(i10, "expectedKeys");
        return new MY3jR(i10);
    }

    public static <K, V> OTtpwH copyOf(Ncz6mJ ncz6mJ) {
        if (ncz6mJ.isEmpty()) {
            return of();
        }
        if (ncz6mJ instanceof OTtpwH) {
            OTtpwH oTtpwH = (OTtpwH) ncz6mJ;
            if (!oTtpwH.isPartialView()) {
                return oTtpwH;
            }
        }
        return fromMapEntries(ncz6mJ.asMap().entrySet(), null);
    }

    public static <T, K, V> Collector<T, ?, OTtpwH> flatteningToImmutableListMultimap(Function<? super T, ? extends K> function, Function<? super T, ? extends Stream<? extends V>> function2) {
        return AjKBk.rJCQt16(function, function2);
    }

    public static <K, V> OTtpwH fromMapBuilderEntries(Collection<? extends Map.Entry<K, Wl27nX2.AAnYcst>> collection, Comparator<? super V> comparator) {
        if (collection.isEmpty()) {
            return of();
        }
        QeEV5ji.AAnYcst aAnYcst = new QeEV5ji.AAnYcst(collection.size());
        int size = 0;
        for (Map.Entry<K, Wl27nX2.AAnYcst> entry : collection) {
            K key = entry.getKey();
            UhFXwfhx.MY3jR mY3jR = (UhFXwfhx.MY3jR) entry.getValue();
            UhFXwfhx uhFXwfhxIvfTYNl = comparator == null ? mY3jR.ivfTYNl() : mY3jR.yxejkub(comparator);
            aAnYcst.oZ7qYn(key, uhFXwfhxIvfTYNl);
            size += uhFXwfhxIvfTYNl.size();
        }
        return new OTtpwH(aAnYcst.zDWsfFRp(), size);
    }

    public static <K, V> OTtpwH fromMapEntries(Collection<? extends Map.Entry<? extends K, ? extends Collection<? extends V>>> collection, Comparator<? super V> comparator) {
        if (collection.isEmpty()) {
            return of();
        }
        QeEV5ji.AAnYcst aAnYcst = new QeEV5ji.AAnYcst(collection.size());
        int size = 0;
        for (Map.Entry<? extends K, ? extends Collection<? extends V>> entry : collection) {
            K key = entry.getKey();
            Collection<? extends V> value = entry.getValue();
            UhFXwfhx uhFXwfhxCopyOf = comparator == null ? UhFXwfhx.copyOf((Collection) value) : UhFXwfhx.sortedCopyOf(comparator, value);
            if (!uhFXwfhxCopyOf.isEmpty()) {
                aAnYcst.oZ7qYn(key, uhFXwfhxCopyOf);
                size += uhFXwfhxCopyOf.size();
            }
        }
        return new OTtpwH(aAnYcst.zDWsfFRp(), size);
    }

    private OTtpwH invert() {
        MY3jR mY3jRBuilder = builder();
        Acgsei it2 = entries().iterator();
        while (it2.hasNext()) {
            Map.Entry entry = (Map.Entry) it2.next();
            mY3jRBuilder.osx7Pl0E(entry.getValue(), entry.getKey());
        }
        OTtpwH oTtpwHZPJpxWz = mY3jRBuilder.zPJpxWz();
        oTtpwHZPJpxWz.inverse = this;
        return oTtpwHZPJpxWz;
    }

    public static <K, V> OTtpwH of() {
        return HUx1xD.INSTANCE;
    }

    private void readObject(ObjectInputStream objectInputStream) throws ClassNotFoundException, IOException {
        objectInputStream.defaultReadObject();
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
            UhFXwfhx.MY3jR mY3jRBuilder = UhFXwfhx.builder();
            for (int i14 = 0; i14 < i13; i14++) {
                Object object2 = objectInputStream.readObject();
                Objects.requireNonNull(object2);
                mY3jRBuilder.eszJ2B0a(object2);
            }
            aAnYcstBuilder.oZ7qYn(object, mY3jRBuilder.ivfTYNl());
            i11 += i13;
        }
        try {
            DuA2vx.N1vNRFSd.eszJ2B0a.aXYSYCVY(this, aAnYcstBuilder.zDWsfFRp());
            DuA2vx.N1vNRFSd.aXYSYCVY.eszJ2B0a(this, i11);
        } catch (IllegalArgumentException e10) {
            throw ((InvalidObjectException) new InvalidObjectException(e10.getMessage()).initCause(e10));
        }
    }

    public static <T, K, V> Collector<T, ?, OTtpwH> toImmutableListMultimap(Function<? super T, ? extends K> function, Function<? super T, ? extends V> function2) {
        return AjKBk.n84TFkA9(function, function2);
    }

    private void writeObject(ObjectOutputStream objectOutputStream) throws IOException {
        objectOutputStream.defaultWriteObject();
        ZzUok5.zDWsfFRp(this, objectOutputStream);
    }

    @Override // com.google.common.collect.DuA2vx
    @Deprecated
    public /* bridge */ /* synthetic */ Wl27nX2 replaceValues(Object obj, Iterable iterable) {
        return replaceValues(obj, (Iterable<Object>) iterable);
    }

    public static <K, V> OTtpwH of(K k10, V v10) {
        MY3jR mY3jRBuilder = builder();
        mY3jRBuilder.osx7Pl0E(k10, v10);
        return mY3jRBuilder.zPJpxWz();
    }

    @Override // com.google.common.collect.DuA2vx
    public OTtpwH inverse() {
        OTtpwH oTtpwH = this.inverse;
        if (oTtpwH != null) {
            return oTtpwH;
        }
        OTtpwH oTtpwHInvert = invert();
        this.inverse = oTtpwHInvert;
        return oTtpwHInvert;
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
    public /* bridge */ /* synthetic */ List mo320replaceValues(Object obj, Iterable iterable) {
        return replaceValues(obj, (Iterable<Object>) iterable);
    }

    @Override // com.google.common.collect.DuA2vx, com.google.common.collect.Ncz6mJ
    public UhFXwfhx get(Object obj) {
        UhFXwfhx uhFXwfhx = (UhFXwfhx) this.map.get(obj);
        return uhFXwfhx == null ? UhFXwfhx.of() : uhFXwfhx;
    }

    @Override // com.google.common.collect.DuA2vx
    @Deprecated
    /* JADX INFO: renamed from: removeAll */
    public final UhFXwfhx mo319removeAll(Object obj) {
        throw new UnsupportedOperationException();
    }

    @Override // com.google.common.collect.DuA2vx
    @Deprecated
    public final UhFXwfhx replaceValues(Object obj, Iterable<Object> iterable) {
        throw new UnsupportedOperationException();
    }

    public static <K, V> OTtpwH of(K k10, V v10, K k11, V v11) {
        MY3jR mY3jRBuilder = builder();
        mY3jRBuilder.osx7Pl0E(k10, v10);
        mY3jRBuilder.osx7Pl0E(k11, v11);
        return mY3jRBuilder.zPJpxWz();
    }

    public static <K, V> OTtpwH copyOf(Iterable<? extends Map.Entry<? extends K, ? extends V>> iterable) {
        return new MY3jR().uYRSwDm(iterable).zPJpxWz();
    }

    public static <K, V> OTtpwH of(K k10, V v10, K k11, V v11, K k12, V v12) {
        MY3jR mY3jRBuilder = builder();
        mY3jRBuilder.osx7Pl0E(k10, v10);
        mY3jRBuilder.osx7Pl0E(k11, v11);
        mY3jRBuilder.osx7Pl0E(k12, v12);
        return mY3jRBuilder.zPJpxWz();
    }

    public static <K, V> OTtpwH of(K k10, V v10, K k11, V v11, K k12, V v12, K k13, V v13) {
        MY3jR mY3jRBuilder = builder();
        mY3jRBuilder.osx7Pl0E(k10, v10);
        mY3jRBuilder.osx7Pl0E(k11, v11);
        mY3jRBuilder.osx7Pl0E(k12, v12);
        mY3jRBuilder.osx7Pl0E(k13, v13);
        return mY3jRBuilder.zPJpxWz();
    }

    public static <K, V> OTtpwH of(K k10, V v10, K k11, V v11, K k12, V v12, K k13, V v13, K k14, V v14) {
        MY3jR mY3jRBuilder = builder();
        mY3jRBuilder.osx7Pl0E(k10, v10);
        mY3jRBuilder.osx7Pl0E(k11, v11);
        mY3jRBuilder.osx7Pl0E(k12, v12);
        mY3jRBuilder.osx7Pl0E(k13, v13);
        mY3jRBuilder.osx7Pl0E(k14, v14);
        return mY3jRBuilder.zPJpxWz();
    }
}
