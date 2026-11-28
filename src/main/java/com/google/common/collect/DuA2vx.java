package com.google.common.collect;

import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.io.Serializable;
import java.util.Collection;
import java.util.Comparator;
import java.util.Iterator;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import net.one97.storefront.modal.sfcommon.Item;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public abstract class DuA2vx extends SFMiYa implements Serializable {
    private static final long serialVersionUID = 0;
    final transient QeEV5ji map;
    final transient int size;

    /* JADX INFO: compiled from: Obfuscated */
    public class AAnYcst extends Acgsei {
        public Iterator njNibPNp;
        public Iterator vo5p9AUA = DfHk7.dUI84();

        public AAnYcst() {
            this.njNibPNp = DuA2vx.this.map.values().iterator();
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.vo5p9AUA.hasNext() || this.njNibPNp.hasNext();
        }

        @Override // java.util.Iterator
        public Object next() {
            if (!this.vo5p9AUA.hasNext()) {
                this.vo5p9AUA = ((Wl27nX2) this.njNibPNp.next()).iterator();
            }
            return this.vo5p9AUA.next();
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class GU39Hcg extends Wl27nX2 {
        private static final long serialVersionUID = 0;
        private final transient DuA2vx multimap;

        public GU39Hcg(DuA2vx duA2vx) {
            this.multimap = duA2vx;
        }

        @Override // com.google.common.collect.Wl27nX2, java.util.AbstractCollection, java.util.Collection, com.google.common.collect.QwG7ExJ
        public boolean contains(Object obj) {
            return this.multimap.containsValue(obj);
        }

        @Override // com.google.common.collect.Wl27nX2
        public int copyIntoArray(Object[] objArr, int i10) {
            Acgsei it2 = this.multimap.map.values().iterator();
            while (it2.hasNext()) {
                i10 = ((Wl27nX2) it2.next()).copyIntoArray(objArr, i10);
            }
            return i10;
        }

        @Override // com.google.common.collect.Wl27nX2
        public boolean isPartialView() {
            return true;
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public int size() {
            return this.multimap.size();
        }

        @Override // com.google.common.collect.Wl27nX2
        public Object writeReplace() {
            return super.writeReplace();
        }

        @Override // com.google.common.collect.Wl27nX2, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
        public Acgsei iterator() {
            return this.multimap.valueIterator();
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static class LNd998w extends Wl27nX2 {
        private static final long serialVersionUID = 0;
        final DuA2vx multimap;

        public LNd998w(DuA2vx duA2vx) {
            this.multimap = duA2vx;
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
            return this.multimap.isPartialView();
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public int size() {
            return this.multimap.size();
        }

        @Override // com.google.common.collect.Wl27nX2
        public Object writeReplace() {
            return super.writeReplace();
        }

        @Override // com.google.common.collect.Wl27nX2, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
        public Acgsei iterator() {
            return this.multimap.entryIterator();
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class MY3jR extends Acgsei {
        public final Iterator njNibPNp;
        public Object vo5p9AUA = null;
        public Iterator gmzPK = DfHk7.dUI84();

        public MY3jR() {
            this.njNibPNp = DuA2vx.this.map.entrySet().iterator();
        }

        @Override // java.util.Iterator
        /* JADX INFO: renamed from: eszJ2B0a, reason: merged with bridge method [inline-methods] */
        public Map.Entry next() {
            if (!this.gmzPK.hasNext()) {
                Map.Entry entry = (Map.Entry) this.njNibPNp.next();
                this.vo5p9AUA = entry.getKey();
                this.gmzPK = ((Wl27nX2) entry.getValue()).iterator();
            }
            Object obj = this.vo5p9AUA;
            Objects.requireNonNull(obj);
            return IWF8xU2q.ivfTYNl(obj, this.gmzPK.next());
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.gmzPK.hasNext() || this.njNibPNp.hasNext();
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static class N1vNRFSd {
        public static final ZzUok5.AAnYcst eszJ2B0a = ZzUok5.eszJ2B0a(DuA2vx.class, Item.CTA_URL_TYPE_MAP);
        public static final ZzUok5.AAnYcst aXYSYCVY = ZzUok5.eszJ2B0a(DuA2vx.class, "size");
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class W7Cnq5 implements Serializable {
        final DuA2vx multimap;

        public W7Cnq5(DuA2vx duA2vx) {
            this.multimap = duA2vx;
        }

        public Object readResolve() {
            return this.multimap.keys();
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class XbU7b extends ANdw3bYe {
        public XbU7b() {
        }

        private void readObject(ObjectInputStream objectInputStream) throws InvalidObjectException {
            throw new InvalidObjectException("Use KeysSerializedForm");
        }

        @Override // com.google.common.collect.ANdw3bYe, com.google.common.collect.Wl27nX2, java.util.AbstractCollection, java.util.Collection, com.google.common.collect.QwG7ExJ
        public boolean contains(Object obj) {
            return DuA2vx.this.containsKey(obj);
        }

        @Override // com.google.common.collect.ANdw3bYe, com.google.common.collect.QwG7ExJ
        public int count(Object obj) {
            Collection collection = (Collection) DuA2vx.this.map.get(obj);
            if (collection == null) {
                return 0;
            }
            return collection.size();
        }

        @Override // com.google.common.collect.ANdw3bYe
        public QwG7ExJ.MY3jR getEntry(int i10) {
            Map.Entry entry = (Map.Entry) DuA2vx.this.map.entrySet().asList().get(i10);
            return JyjRhy.ivfTYNl(entry.getKey(), ((Collection) entry.getValue()).size());
        }

        @Override // com.google.common.collect.Wl27nX2
        public boolean isPartialView() {
            return true;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, com.google.common.collect.QwG7ExJ
        public int size() {
            return DuA2vx.this.size();
        }

        @Override // com.google.common.collect.ANdw3bYe, com.google.common.collect.Wl27nX2
        public Object writeReplace() {
            return new W7Cnq5(DuA2vx.this);
        }

        @Override // com.google.common.collect.ANdw3bYe, com.google.common.collect.QwG7ExJ
        public GAJbYy elementSet() {
            return DuA2vx.this.keySet();
        }
    }

    public DuA2vx(QeEV5ji qeEV5ji, int i10) {
        this.map = qeEV5ji;
        this.size = i10;
    }

    public static <K, V> RFQ3AA8 builder() {
        return new RFQ3AA8();
    }

    public static <K, V> RFQ3AA8 builderWithExpectedKeys(int i10) {
        Wg91SLQ.aXYSYCVY(i10, "expectedKeys");
        return new RFQ3AA8(i10);
    }

    public static <K, V> DuA2vx copyOf(Ncz6mJ ncz6mJ) {
        if (ncz6mJ instanceof DuA2vx) {
            DuA2vx duA2vx = (DuA2vx) ncz6mJ;
            if (!duA2vx.isPartialView()) {
                return duA2vx;
            }
        }
        return OTtpwH.copyOf(ncz6mJ);
    }

    public static <K, V> DuA2vx of() {
        return OTtpwH.of();
    }

    @Override // com.google.common.collect.Ncz6mJ
    @Deprecated
    public final void clear() {
        throw new UnsupportedOperationException();
    }

    @Override // com.google.common.collect.W7Cnq5, com.google.common.collect.Ncz6mJ
    public /* bridge */ /* synthetic */ boolean containsEntry(Object obj, Object obj2) {
        return super.containsEntry(obj, obj2);
    }

    @Override // com.google.common.collect.Ncz6mJ
    public boolean containsKey(Object obj) {
        return this.map.containsKey(obj);
    }

    @Override // com.google.common.collect.W7Cnq5
    public boolean containsValue(Object obj) {
        return obj != null && super.containsValue(obj);
    }

    @Override // com.google.common.collect.W7Cnq5
    public Map<Object, Collection<Object>> createAsMap() {
        throw new AssertionError("should never be called");
    }

    @Override // com.google.common.collect.W7Cnq5
    public Set<Object> createKeySet() {
        throw new AssertionError("unreachable");
    }

    @Override // com.google.common.collect.W7Cnq5
    public /* bridge */ /* synthetic */ boolean equals(Object obj) {
        return super.equals(obj);
    }

    @Override // com.google.common.collect.Ncz6mJ
    public abstract Wl27nX2 get(Object obj);

    @Override // com.google.common.collect.W7Cnq5
    public /* bridge */ /* synthetic */ int hashCode() {
        return super.hashCode();
    }

    public abstract DuA2vx inverse();

    @Override // com.google.common.collect.W7Cnq5, com.google.common.collect.Ncz6mJ
    public /* bridge */ /* synthetic */ boolean isEmpty() {
        return super.isEmpty();
    }

    public boolean isPartialView() {
        return this.map.isPartialView();
    }

    @Override // com.google.common.collect.W7Cnq5, com.google.common.collect.Ncz6mJ
    @Deprecated
    public final boolean put(Object obj, Object obj2) {
        throw new UnsupportedOperationException();
    }

    @Override // com.google.common.collect.W7Cnq5
    @Deprecated
    public final boolean putAll(Object obj, Iterable<Object> iterable) {
        throw new UnsupportedOperationException();
    }

    @Override // com.google.common.collect.W7Cnq5, com.google.common.collect.Ncz6mJ
    @Deprecated
    public final boolean remove(Object obj, Object obj2) {
        throw new UnsupportedOperationException();
    }

    @Deprecated
    /* JADX INFO: renamed from: replaceValues, reason: collision with other method in class */
    public /* bridge */ /* synthetic */ Collection mo320replaceValues(Object obj, Iterable iterable) {
        return replaceValues(obj, (Iterable<Object>) iterable);
    }

    @Override // com.google.common.collect.Ncz6mJ
    public int size() {
        return this.size;
    }

    @Override // com.google.common.collect.W7Cnq5
    public /* bridge */ /* synthetic */ String toString() {
        return super.toString();
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static class RFQ3AA8 {
        public Comparator aXYSYCVY;
        public Comparator eLbhX59K;
        public Map eszJ2B0a;
        public int zDWsfFRp = 4;

        public RFQ3AA8() {
        }

        public RFQ3AA8 aXYSYCVY(RFQ3AA8 rfq3aa8) {
            Map map = rfq3aa8.eszJ2B0a;
            if (map != null) {
                for (Map.Entry entry : map.entrySet()) {
                    rjljd6i(entry.getKey(), ((Wl27nX2.AAnYcst) entry.getValue()).ivfTYNl());
                }
            }
            return this;
        }

        public RFQ3AA8 dUI84(Map.Entry entry) {
            return osx7Pl0E(entry.getKey(), entry.getValue());
        }

        public Map eLbhX59K() {
            Map map = this.eszJ2B0a;
            if (map != null) {
                return map;
            }
            Map mapOsx7Pl0E = LoLNhIF.osx7Pl0E();
            this.eszJ2B0a = mapOsx7Pl0E;
            return mapOsx7Pl0E;
        }

        public DuA2vx eszJ2B0a() {
            Map map = this.eszJ2B0a;
            if (map == null) {
                return OTtpwH.of();
            }
            Collection collectionEntrySet = map.entrySet();
            Comparator comparator = this.aXYSYCVY;
            if (comparator != null) {
                collectionEntrySet = TYys0Y.from(comparator).onKeys().immutableSortedCopy(collectionEntrySet);
            }
            return OTtpwH.fromMapBuilderEntries(collectionEntrySet, this.eLbhX59K);
        }

        public Wl27nX2.AAnYcst ivfTYNl(int i10) {
            return UhFXwfhx.builderWithExpectedSize(i10);
        }

        public RFQ3AA8 oZ7qYn(Iterable iterable) {
            Iterator it2 = iterable.iterator();
            while (it2.hasNext()) {
                dUI84((Map.Entry) it2.next());
            }
            return this;
        }

        public RFQ3AA8 osx7Pl0E(Object obj, Object obj2) {
            Wg91SLQ.eszJ2B0a(obj, obj2);
            Wl27nX2.AAnYcst aAnYcstIvfTYNl = (Wl27nX2.AAnYcst) eLbhX59K().get(obj);
            if (aAnYcstIvfTYNl == null) {
                aAnYcstIvfTYNl = ivfTYNl(this.zDWsfFRp);
                eLbhX59K().put(obj, aAnYcstIvfTYNl);
            }
            aAnYcstIvfTYNl.eszJ2B0a(obj2);
            return this;
        }

        public RFQ3AA8 rjljd6i(Object obj, Iterable iterable) {
            if (obj == null) {
                throw new NullPointerException("null key in entry: null=" + JnxaAci.mTWLV(iterable));
            }
            Iterator it2 = iterable.iterator();
            if (it2.hasNext()) {
                Wl27nX2.AAnYcst aAnYcstIvfTYNl = (Wl27nX2.AAnYcst) eLbhX59K().get(obj);
                if (aAnYcstIvfTYNl == null) {
                    aAnYcstIvfTYNl = ivfTYNl(zDWsfFRp(this.zDWsfFRp, iterable));
                    eLbhX59K().put(obj, aAnYcstIvfTYNl);
                }
                while (it2.hasNext()) {
                    Object next = it2.next();
                    Wg91SLQ.eszJ2B0a(obj, next);
                    aAnYcstIvfTYNl.eszJ2B0a(next);
                }
            }
            return this;
        }

        public int zDWsfFRp(int i10, Iterable iterable) {
            return iterable instanceof Collection ? Math.max(i10, ((Collection) iterable).size()) : i10;
        }

        public RFQ3AA8(int i10) {
            if (i10 > 0) {
                this.eszJ2B0a = LoLNhIF.dUI84(i10);
            }
        }
    }

    public static <K, V> DuA2vx of(K k10, V v10) {
        return OTtpwH.of((Object) k10, (Object) v10);
    }

    @Override // com.google.common.collect.W7Cnq5, com.google.common.collect.Ncz6mJ
    public QeEV5ji asMap() {
        return this.map;
    }

    @Override // com.google.common.collect.W7Cnq5
    public Wl27nX2 createEntries() {
        return new LNd998w(this);
    }

    @Override // com.google.common.collect.W7Cnq5
    public ANdw3bYe createKeys() {
        return new XbU7b();
    }

    @Override // com.google.common.collect.W7Cnq5
    public Wl27nX2 createValues() {
        return new GU39Hcg(this);
    }

    @Override // com.google.common.collect.W7Cnq5, com.google.common.collect.Ncz6mJ
    public Wl27nX2 entries() {
        return (Wl27nX2) super.entries();
    }

    @Override // com.google.common.collect.W7Cnq5
    public Acgsei entryIterator() {
        return new MY3jR();
    }

    @Override // com.google.common.collect.W7Cnq5, com.google.common.collect.Ncz6mJ
    public GAJbYy keySet() {
        return this.map.keySet();
    }

    @Override // com.google.common.collect.W7Cnq5
    public ANdw3bYe keys() {
        return (ANdw3bYe) super.keys();
    }

    @Override // com.google.common.collect.W7Cnq5, com.google.common.collect.Ncz6mJ
    @Deprecated
    public final boolean putAll(Ncz6mJ ncz6mJ) {
        throw new UnsupportedOperationException();
    }

    @Override // 
    @Deprecated
    /* JADX INFO: renamed from: removeAll */
    public Wl27nX2 mo319removeAll(Object obj) {
        throw new UnsupportedOperationException();
    }

    @Deprecated
    public Wl27nX2 replaceValues(Object obj, Iterable<Object> iterable) {
        throw new UnsupportedOperationException();
    }

    @Override // com.google.common.collect.W7Cnq5
    public Acgsei valueIterator() {
        return new AAnYcst();
    }

    @Override // com.google.common.collect.W7Cnq5, com.google.common.collect.Ncz6mJ
    public Wl27nX2 values() {
        return (Wl27nX2) super.values();
    }

    public static <K, V> DuA2vx of(K k10, V v10, K k11, V v11) {
        return OTtpwH.of((Object) k10, (Object) v10, (Object) k11, (Object) v11);
    }

    public static <K, V> DuA2vx of(K k10, V v10, K k11, V v11, K k12, V v12) {
        return OTtpwH.of((Object) k10, (Object) v10, (Object) k11, (Object) v11, (Object) k12, (Object) v12);
    }

    public static <K, V> DuA2vx copyOf(Iterable<? extends Map.Entry<? extends K, ? extends V>> iterable) {
        return OTtpwH.copyOf((Iterable) iterable);
    }

    public static <K, V> DuA2vx of(K k10, V v10, K k11, V v11, K k12, V v12, K k13, V v13) {
        return OTtpwH.of((Object) k10, (Object) v10, (Object) k11, (Object) v11, (Object) k12, (Object) v12, (Object) k13, (Object) v13);
    }

    public static <K, V> DuA2vx of(K k10, V v10, K k11, V v11, K k12, V v12, K k13, V v13, K k14, V v14) {
        return OTtpwH.of((Object) k10, (Object) v10, (Object) k11, (Object) v11, (Object) k12, (Object) v12, (Object) k13, (Object) v13, (Object) k14, (Object) v14);
    }
}
