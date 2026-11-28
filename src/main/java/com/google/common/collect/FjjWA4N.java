package com.google.common.collect;

import java.io.IOException;
import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.Serializable;
import java.util.AbstractCollection;
import java.util.AbstractMap;
import java.util.AbstractSet;
import java.util.Arrays;
import java.util.Collection;
import java.util.ConcurrentModificationException;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.Objects;
import java.util.Set;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public class FjjWA4N extends AbstractMap implements Serializable {
    static final double HASH_FLOODING_FPP = 0.001d;
    private static final int MAX_HASH_BUCKET_LENGTH = 9;
    private static final Object NOT_FOUND = new Object();
    transient int[] entries;
    private transient Set<Map.Entry<Object, Object>> entrySetView;
    private transient Set<Object> keySetView;
    transient Object[] keys;
    private transient int metadata;
    private transient int size;
    private transient Object table;
    transient Object[] values;
    private transient Collection<Object> valuesView;

    /* JADX INFO: compiled from: Obfuscated */
    public class AAnYcst extends N1vNRFSd {
        public AAnYcst() {
            super(FjjWA4N.this, null);
        }

        @Override // com.google.common.collect.FjjWA4N.N1vNRFSd
        /* JADX INFO: renamed from: zDWsfFRp, reason: merged with bridge method [inline-methods] */
        public Map.Entry aXYSYCVY(int i10) {
            return FjjWA4N.this.new W7Cnq5(i10);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class GU39Hcg extends AbstractCollection {
        public GU39Hcg() {
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public void clear() {
            FjjWA4N.this.clear();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
        public Iterator iterator() {
            return FjjWA4N.this.valuesIterator();
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public int size() {
            return FjjWA4N.this.size();
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class LNd998w extends AbstractSet {
        public LNd998w() {
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public void clear() {
            FjjWA4N.this.clear();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean contains(Object obj) {
            Map<Object, Object> mapDelegateOrNull = FjjWA4N.this.delegateOrNull();
            if (mapDelegateOrNull != null) {
                return mapDelegateOrNull.entrySet().contains(obj);
            }
            if (obj instanceof Map.Entry) {
                Map.Entry entry = (Map.Entry) obj;
                int iIndexOf = FjjWA4N.this.indexOf(entry.getKey());
                if (iIndexOf != -1 && com.google.common.base.VVpVRy.eszJ2B0a(FjjWA4N.this.value(iIndexOf), entry.getValue())) {
                    return true;
                }
            }
            return false;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        public Iterator iterator() {
            return FjjWA4N.this.entrySetIterator();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean remove(Object obj) {
            int iHashTableMask;
            int iOsx7Pl0E;
            Map<Object, Object> mapDelegateOrNull = FjjWA4N.this.delegateOrNull();
            if (mapDelegateOrNull != null) {
                return mapDelegateOrNull.entrySet().remove(obj);
            }
            if (!(obj instanceof Map.Entry)) {
                return false;
            }
            Map.Entry entry = (Map.Entry) obj;
            if (FjjWA4N.this.needsAllocArrays() || (iOsx7Pl0E = OhhnIqrf.osx7Pl0E(entry.getKey(), entry.getValue(), (iHashTableMask = FjjWA4N.this.hashTableMask()), FjjWA4N.this.requireTable(), FjjWA4N.this.requireEntries(), FjjWA4N.this.requireKeys(), FjjWA4N.this.requireValues())) == -1) {
                return false;
            }
            FjjWA4N.this.moveLastEntry(iOsx7Pl0E, iHashTableMask);
            FjjWA4N.access$1210(FjjWA4N.this);
            FjjWA4N.this.incrementModCount();
            return true;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public int size() {
            return FjjWA4N.this.size();
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class MY3jR extends N1vNRFSd {
        public MY3jR() {
            super(FjjWA4N.this, null);
        }

        @Override // com.google.common.collect.FjjWA4N.N1vNRFSd
        public Object aXYSYCVY(int i10) {
            return FjjWA4N.this.key(i10);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class RFQ3AA8 extends N1vNRFSd {
        public RFQ3AA8() {
            super(FjjWA4N.this, null);
        }

        @Override // com.google.common.collect.FjjWA4N.N1vNRFSd
        public Object aXYSYCVY(int i10) {
            return FjjWA4N.this.value(i10);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public final class W7Cnq5 extends com.google.common.collect.XbU7b {
        public final Object njNibPNp;
        public int vo5p9AUA;

        public W7Cnq5(int i10) {
            this.njNibPNp = FjjWA4N.this.key(i10);
            this.vo5p9AUA = i10;
        }

        public final void eszJ2B0a() {
            int i10 = this.vo5p9AUA;
            if (i10 == -1 || i10 >= FjjWA4N.this.size() || !com.google.common.base.VVpVRy.eszJ2B0a(this.njNibPNp, FjjWA4N.this.key(this.vo5p9AUA))) {
                this.vo5p9AUA = FjjWA4N.this.indexOf(this.njNibPNp);
            }
        }

        @Override // com.google.common.collect.XbU7b, java.util.Map.Entry
        public Object getKey() {
            return this.njNibPNp;
        }

        @Override // com.google.common.collect.XbU7b, java.util.Map.Entry
        public Object getValue() {
            Map<Object, Object> mapDelegateOrNull = FjjWA4N.this.delegateOrNull();
            if (mapDelegateOrNull != null) {
                return PUGL0nwi.eszJ2B0a(mapDelegateOrNull.get(this.njNibPNp));
            }
            eszJ2B0a();
            int i10 = this.vo5p9AUA;
            return i10 == -1 ? PUGL0nwi.aXYSYCVY() : FjjWA4N.this.value(i10);
        }

        @Override // com.google.common.collect.XbU7b, java.util.Map.Entry
        public Object setValue(Object obj) {
            Map<Object, Object> mapDelegateOrNull = FjjWA4N.this.delegateOrNull();
            if (mapDelegateOrNull != null) {
                return PUGL0nwi.eszJ2B0a(mapDelegateOrNull.put(this.njNibPNp, obj));
            }
            eszJ2B0a();
            int i10 = this.vo5p9AUA;
            if (i10 == -1) {
                FjjWA4N.this.put(this.njNibPNp, obj);
                return PUGL0nwi.aXYSYCVY();
            }
            Object objValue = FjjWA4N.this.value(i10);
            FjjWA4N.this.setValue(this.vo5p9AUA, obj);
            return objValue;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class XbU7b extends AbstractSet {
        public XbU7b() {
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public void clear() {
            FjjWA4N.this.clear();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean contains(Object obj) {
            return FjjWA4N.this.containsKey(obj);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        public Iterator iterator() {
            return FjjWA4N.this.keySetIterator();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean remove(Object obj) {
            Map<Object, Object> mapDelegateOrNull = FjjWA4N.this.delegateOrNull();
            if (mapDelegateOrNull != null) {
                return mapDelegateOrNull.keySet().remove(obj);
            }
            return FjjWA4N.this.removeHelper(obj) != FjjWA4N.NOT_FOUND;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public int size() {
            return FjjWA4N.this.size();
        }
    }

    public FjjWA4N() {
        init(3);
    }

    public static /* synthetic */ int access$1210(FjjWA4N fjjWA4N) {
        int i10 = fjjWA4N.size;
        fjjWA4N.size = i10 - 1;
        return i10;
    }

    public static <K, V> FjjWA4N create() {
        return new FjjWA4N();
    }

    public static <K, V> FjjWA4N createWithExpectedSize(int i10) {
        return new FjjWA4N(i10);
    }

    private int entry(int i10) {
        return requireEntries()[i10];
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int hashTableMask() {
        return (1 << (this.metadata & 31)) - 1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int indexOf(Object obj) {
        if (needsAllocArrays()) {
            return -1;
        }
        int iELbhX59K = B7jyquGm.eLbhX59K(obj);
        int iHashTableMask = hashTableMask();
        int iOZ7qYn = OhhnIqrf.oZ7qYn(requireTable(), iELbhX59K & iHashTableMask);
        if (iOZ7qYn == 0) {
            return -1;
        }
        int iAXYSYCVY = OhhnIqrf.aXYSYCVY(iELbhX59K, iHashTableMask);
        do {
            int i10 = iOZ7qYn - 1;
            int iEntry = entry(i10);
            if (OhhnIqrf.aXYSYCVY(iEntry, iHashTableMask) == iAXYSYCVY && com.google.common.base.VVpVRy.eszJ2B0a(obj, key(i10))) {
                return i10;
            }
            iOZ7qYn = OhhnIqrf.eLbhX59K(iEntry, iHashTableMask);
        } while (iOZ7qYn != 0);
        return -1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public Object key(int i10) {
        return requireKeys()[i10];
    }

    private void readObject(ObjectInputStream objectInputStream) throws ClassNotFoundException, IOException {
        objectInputStream.defaultReadObject();
        int i10 = objectInputStream.readInt();
        if (i10 < 0) {
            throw new InvalidObjectException("Invalid size: " + i10);
        }
        init(i10);
        for (int i11 = 0; i11 < i10; i11++) {
            put(objectInputStream.readObject(), objectInputStream.readObject());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public Object removeHelper(Object obj) {
        if (needsAllocArrays()) {
            return NOT_FOUND;
        }
        int iHashTableMask = hashTableMask();
        int iOsx7Pl0E = OhhnIqrf.osx7Pl0E(obj, null, iHashTableMask, requireTable(), requireEntries(), requireKeys(), null);
        if (iOsx7Pl0E == -1) {
            return NOT_FOUND;
        }
        Object objValue = value(iOsx7Pl0E);
        moveLastEntry(iOsx7Pl0E, iHashTableMask);
        this.size--;
        incrementModCount();
        return objValue;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int[] requireEntries() {
        int[] iArr = this.entries;
        Objects.requireNonNull(iArr);
        return iArr;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public Object[] requireKeys() {
        Object[] objArr = this.keys;
        Objects.requireNonNull(objArr);
        return objArr;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public Object requireTable() {
        Object obj = this.table;
        Objects.requireNonNull(obj);
        return obj;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public Object[] requireValues() {
        Object[] objArr = this.values;
        Objects.requireNonNull(objArr);
        return objArr;
    }

    private void resizeMeMaybe(int i10) {
        int iMin;
        int length = requireEntries().length;
        if (i10 <= length || (iMin = Math.min(1073741823, (Math.max(1, length >>> 1) + length) | 1)) == length) {
            return;
        }
        resizeEntries(iMin);
    }

    private int resizeTable(int i10, int i11, int i12, int i13) {
        Object objEszJ2B0a = OhhnIqrf.eszJ2B0a(i11);
        int i14 = i11 - 1;
        if (i13 != 0) {
            OhhnIqrf.rjljd6i(objEszJ2B0a, i12 & i14, i13 + 1);
        }
        Object objRequireTable = requireTable();
        int[] iArrRequireEntries = requireEntries();
        for (int i15 = 0; i15 <= i10; i15++) {
            int iOZ7qYn = OhhnIqrf.oZ7qYn(objRequireTable, i15);
            while (iOZ7qYn != 0) {
                int i16 = iOZ7qYn - 1;
                int i17 = iArrRequireEntries[i16];
                int iAXYSYCVY = OhhnIqrf.aXYSYCVY(i17, i10) | i15;
                int i18 = iAXYSYCVY & i14;
                int iOZ7qYn2 = OhhnIqrf.oZ7qYn(objEszJ2B0a, i18);
                OhhnIqrf.rjljd6i(objEszJ2B0a, i18, iOZ7qYn);
                iArrRequireEntries[i16] = OhhnIqrf.zDWsfFRp(iAXYSYCVY, iOZ7qYn2, i14);
                iOZ7qYn = OhhnIqrf.eLbhX59K(i17, i10);
            }
        }
        this.table = objEszJ2B0a;
        setHashTableMask(i14);
        return i14;
    }

    private void setEntry(int i10, int i11) {
        requireEntries()[i10] = i11;
    }

    private void setHashTableMask(int i10) {
        this.metadata = OhhnIqrf.zDWsfFRp(this.metadata, 32 - Integer.numberOfLeadingZeros(i10), 31);
    }

    private void setKey(int i10, Object obj) {
        requireKeys()[i10] = obj;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setValue(int i10, Object obj) {
        requireValues()[i10] = obj;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public Object value(int i10) {
        return requireValues()[i10];
    }

    private void writeObject(ObjectOutputStream objectOutputStream) throws IOException {
        objectOutputStream.defaultWriteObject();
        objectOutputStream.writeInt(size());
        Iterator<Map.Entry<Object, Object>> itEntrySetIterator = entrySetIterator();
        while (itEntrySetIterator.hasNext()) {
            Map.Entry<Object, Object> next = itEntrySetIterator.next();
            objectOutputStream.writeObject(next.getKey());
            objectOutputStream.writeObject(next.getValue());
        }
    }

    public int adjustAfterRemove(int i10, int i11) {
        return i10 - 1;
    }

    public int allocArrays() {
        com.google.common.base.O5Z56VT6.oyaOvpOs(needsAllocArrays(), "Arrays already allocated");
        int i10 = this.metadata;
        int iZPJpxWz = OhhnIqrf.zPJpxWz(i10);
        this.table = OhhnIqrf.eszJ2B0a(iZPJpxWz);
        setHashTableMask(iZPJpxWz - 1);
        this.entries = new int[i10];
        this.keys = new Object[i10];
        this.values = new Object[i10];
        return i10;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public void clear() {
        if (needsAllocArrays()) {
            return;
        }
        incrementModCount();
        Map<Object, Object> mapDelegateOrNull = delegateOrNull();
        if (mapDelegateOrNull != null) {
            this.metadata = com.google.common.primitives.LNd998w.ivfTYNl(size(), 3, 1073741823);
            mapDelegateOrNull.clear();
            this.table = null;
            this.size = 0;
            return;
        }
        Arrays.fill(requireKeys(), 0, this.size, (Object) null);
        Arrays.fill(requireValues(), 0, this.size, (Object) null);
        OhhnIqrf.dUI84(requireTable());
        Arrays.fill(requireEntries(), 0, this.size, 0);
        this.size = 0;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public boolean containsKey(Object obj) {
        Map<Object, Object> mapDelegateOrNull = delegateOrNull();
        if (mapDelegateOrNull != null) {
            return mapDelegateOrNull.containsKey(obj);
        }
        return indexOf(obj) != -1;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public boolean containsValue(Object obj) {
        Map<Object, Object> mapDelegateOrNull = delegateOrNull();
        if (mapDelegateOrNull != null) {
            return mapDelegateOrNull.containsValue(obj);
        }
        for (int i10 = 0; i10 < this.size; i10++) {
            if (com.google.common.base.VVpVRy.eszJ2B0a(obj, value(i10))) {
                return true;
            }
        }
        return false;
    }

    public Map<Object, Object> convertToHashFloodingResistantImplementation() {
        Map<Object, Object> mapCreateHashFloodingResistantDelegate = createHashFloodingResistantDelegate(hashTableMask() + 1);
        int iFirstEntryIndex = firstEntryIndex();
        while (iFirstEntryIndex >= 0) {
            mapCreateHashFloodingResistantDelegate.put(key(iFirstEntryIndex), value(iFirstEntryIndex));
            iFirstEntryIndex = getSuccessor(iFirstEntryIndex);
        }
        this.table = mapCreateHashFloodingResistantDelegate;
        this.entries = null;
        this.keys = null;
        this.values = null;
        incrementModCount();
        return mapCreateHashFloodingResistantDelegate;
    }

    public Set<Map.Entry<Object, Object>> createEntrySet() {
        return new LNd998w();
    }

    public Map<Object, Object> createHashFloodingResistantDelegate(int i10) {
        return new LinkedHashMap(i10, 1.0f);
    }

    public Set<Object> createKeySet() {
        return new XbU7b();
    }

    public Collection<Object> createValues() {
        return new GU39Hcg();
    }

    public Map<Object, Object> delegateOrNull() {
        Object obj = this.table;
        if (obj instanceof Map) {
            return (Map) obj;
        }
        return null;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public Set<Map.Entry<Object, Object>> entrySet() {
        Set<Map.Entry<Object, Object>> set = this.entrySetView;
        if (set != null) {
            return set;
        }
        Set<Map.Entry<Object, Object>> setCreateEntrySet = createEntrySet();
        this.entrySetView = setCreateEntrySet;
        return setCreateEntrySet;
    }

    public Iterator<Map.Entry<Object, Object>> entrySetIterator() {
        Map<Object, Object> mapDelegateOrNull = delegateOrNull();
        return mapDelegateOrNull != null ? mapDelegateOrNull.entrySet().iterator() : new AAnYcst();
    }

    public int firstEntryIndex() {
        return isEmpty() ? -1 : 0;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public Object get(Object obj) {
        Map<Object, Object> mapDelegateOrNull = delegateOrNull();
        if (mapDelegateOrNull != null) {
            return mapDelegateOrNull.get(obj);
        }
        int iIndexOf = indexOf(obj);
        if (iIndexOf == -1) {
            return null;
        }
        accessEntry(iIndexOf);
        return value(iIndexOf);
    }

    public int getSuccessor(int i10) {
        int i11 = i10 + 1;
        if (i11 < this.size) {
            return i11;
        }
        return -1;
    }

    public void incrementModCount() {
        this.metadata += 32;
    }

    public void init(int i10) {
        com.google.common.base.O5Z56VT6.ivfTYNl(i10 >= 0, "Expected size must be >= 0");
        this.metadata = com.google.common.primitives.LNd998w.ivfTYNl(i10, 1, 1073741823);
    }

    public void insertEntry(int i10, Object obj, Object obj2, int i11, int i12) {
        setEntry(i10, OhhnIqrf.zDWsfFRp(i11, 0, i12));
        setKey(i10, obj);
        setValue(i10, obj2);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public boolean isEmpty() {
        return size() == 0;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public Set<Object> keySet() {
        Set<Object> set = this.keySetView;
        if (set != null) {
            return set;
        }
        Set<Object> setCreateKeySet = createKeySet();
        this.keySetView = setCreateKeySet;
        return setCreateKeySet;
    }

    public Iterator<Object> keySetIterator() {
        Map<Object, Object> mapDelegateOrNull = delegateOrNull();
        return mapDelegateOrNull != null ? mapDelegateOrNull.keySet().iterator() : new MY3jR();
    }

    public void moveLastEntry(int i10, int i11) {
        Object objRequireTable = requireTable();
        int[] iArrRequireEntries = requireEntries();
        Object[] objArrRequireKeys = requireKeys();
        Object[] objArrRequireValues = requireValues();
        int size = size();
        int i12 = size - 1;
        if (i10 >= i12) {
            objArrRequireKeys[i10] = null;
            objArrRequireValues[i10] = null;
            iArrRequireEntries[i10] = 0;
            return;
        }
        Object obj = objArrRequireKeys[i12];
        objArrRequireKeys[i10] = obj;
        objArrRequireValues[i10] = objArrRequireValues[i12];
        objArrRequireKeys[i12] = null;
        objArrRequireValues[i12] = null;
        iArrRequireEntries[i10] = iArrRequireEntries[i12];
        iArrRequireEntries[i12] = 0;
        int iELbhX59K = B7jyquGm.eLbhX59K(obj) & i11;
        int iOZ7qYn = OhhnIqrf.oZ7qYn(objRequireTable, iELbhX59K);
        if (iOZ7qYn == size) {
            OhhnIqrf.rjljd6i(objRequireTable, iELbhX59K, i10 + 1);
            return;
        }
        while (true) {
            int i13 = iOZ7qYn - 1;
            int i14 = iArrRequireEntries[i13];
            int iELbhX59K2 = OhhnIqrf.eLbhX59K(i14, i11);
            if (iELbhX59K2 == size) {
                iArrRequireEntries[i13] = OhhnIqrf.zDWsfFRp(i14, i10 + 1, i11);
                return;
            }
            iOZ7qYn = iELbhX59K2;
        }
    }

    public boolean needsAllocArrays() {
        return this.table == null;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public Object put(Object obj, Object obj2) {
        if (needsAllocArrays()) {
            allocArrays();
        }
        Map<Object, Object> mapDelegateOrNull = delegateOrNull();
        if (mapDelegateOrNull != null) {
            return mapDelegateOrNull.put(obj, obj2);
        }
        int[] iArrRequireEntries = requireEntries();
        Object[] objArrRequireKeys = requireKeys();
        Object[] objArrRequireValues = requireValues();
        int i10 = this.size;
        int i11 = i10 + 1;
        int iELbhX59K = B7jyquGm.eLbhX59K(obj);
        int iHashTableMask = hashTableMask();
        int i12 = iELbhX59K & iHashTableMask;
        int iOZ7qYn = OhhnIqrf.oZ7qYn(requireTable(), i12);
        if (iOZ7qYn != 0) {
            int iAXYSYCVY = OhhnIqrf.aXYSYCVY(iELbhX59K, iHashTableMask);
            int i13 = 0;
            while (true) {
                int i14 = iOZ7qYn - 1;
                int i15 = iArrRequireEntries[i14];
                if (OhhnIqrf.aXYSYCVY(i15, iHashTableMask) == iAXYSYCVY && com.google.common.base.VVpVRy.eszJ2B0a(obj, objArrRequireKeys[i14])) {
                    Object obj3 = objArrRequireValues[i14];
                    objArrRequireValues[i14] = obj2;
                    accessEntry(i14);
                    return obj3;
                }
                int iELbhX59K2 = OhhnIqrf.eLbhX59K(i15, iHashTableMask);
                i13++;
                if (iELbhX59K2 == 0) {
                    if (i13 < 9) {
                        if (i11 <= iHashTableMask) {
                            iArrRequireEntries[i14] = OhhnIqrf.zDWsfFRp(i15, i11, iHashTableMask);
                            break;
                        }
                        iHashTableMask = resizeTable(iHashTableMask, OhhnIqrf.ivfTYNl(iHashTableMask), iELbhX59K, i10);
                        break;
                    }
                    return convertToHashFloodingResistantImplementation().put(obj, obj2);
                }
                obj = obj;
                obj2 = obj2;
                iOZ7qYn = iELbhX59K2;
            }
        } else if (i11 > iHashTableMask) {
            iHashTableMask = resizeTable(iHashTableMask, OhhnIqrf.ivfTYNl(iHashTableMask), iELbhX59K, i10);
        } else {
            OhhnIqrf.rjljd6i(requireTable(), i12, i11);
        }
        int i16 = iHashTableMask;
        resizeMeMaybe(i11);
        insertEntry(i10, obj, obj2, iELbhX59K, i16);
        this.size = i11;
        incrementModCount();
        return null;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public Object remove(Object obj) {
        Map<Object, Object> mapDelegateOrNull = delegateOrNull();
        if (mapDelegateOrNull != null) {
            return mapDelegateOrNull.remove(obj);
        }
        Object objRemoveHelper = removeHelper(obj);
        if (objRemoveHelper == NOT_FOUND) {
            return null;
        }
        return objRemoveHelper;
    }

    public void resizeEntries(int i10) {
        this.entries = Arrays.copyOf(requireEntries(), i10);
        this.keys = Arrays.copyOf(requireKeys(), i10);
        this.values = Arrays.copyOf(requireValues(), i10);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public int size() {
        Map<Object, Object> mapDelegateOrNull = delegateOrNull();
        return mapDelegateOrNull != null ? mapDelegateOrNull.size() : this.size;
    }

    public void trimToSize() {
        if (needsAllocArrays()) {
            return;
        }
        Map<? extends Object, ? extends Object> mapDelegateOrNull = delegateOrNull();
        if (mapDelegateOrNull != null) {
            Map<Object, Object> mapCreateHashFloodingResistantDelegate = createHashFloodingResistantDelegate(size());
            mapCreateHashFloodingResistantDelegate.putAll(mapDelegateOrNull);
            this.table = mapCreateHashFloodingResistantDelegate;
            return;
        }
        int i10 = this.size;
        if (i10 < requireEntries().length) {
            resizeEntries(i10);
        }
        int iZPJpxWz = OhhnIqrf.zPJpxWz(i10);
        int iHashTableMask = hashTableMask();
        if (iZPJpxWz < iHashTableMask) {
            resizeTable(iHashTableMask, iZPJpxWz, 0, 0);
        }
    }

    @Override // java.util.AbstractMap, java.util.Map
    public Collection<Object> values() {
        Collection<Object> collection = this.valuesView;
        if (collection != null) {
            return collection;
        }
        Collection<Object> collectionCreateValues = createValues();
        this.valuesView = collectionCreateValues;
        return collectionCreateValues;
    }

    public Iterator<Object> valuesIterator() {
        Map<Object, Object> mapDelegateOrNull = delegateOrNull();
        return mapDelegateOrNull != null ? mapDelegateOrNull.values().iterator() : new RFQ3AA8();
    }

    public FjjWA4N(int i10) {
        init(i10);
    }

    /* JADX INFO: compiled from: Obfuscated */
    public abstract class N1vNRFSd implements Iterator {
        public int gmzPK;
        public int njNibPNp;
        public int vo5p9AUA;

        public N1vNRFSd() {
            this.njNibPNp = FjjWA4N.this.metadata;
            this.vo5p9AUA = FjjWA4N.this.firstEntryIndex();
            this.gmzPK = -1;
        }

        public abstract Object aXYSYCVY(int i10);

        public void eLbhX59K() {
            this.njNibPNp += 32;
        }

        public final void eszJ2B0a() {
            if (FjjWA4N.this.metadata != this.njNibPNp) {
                throw new ConcurrentModificationException();
            }
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.vo5p9AUA >= 0;
        }

        @Override // java.util.Iterator
        public Object next() {
            eszJ2B0a();
            if (!hasNext()) {
                throw new NoSuchElementException();
            }
            int i10 = this.vo5p9AUA;
            this.gmzPK = i10;
            Object objAXYSYCVY = aXYSYCVY(i10);
            this.vo5p9AUA = FjjWA4N.this.getSuccessor(this.vo5p9AUA);
            return objAXYSYCVY;
        }

        @Override // java.util.Iterator
        public void remove() {
            eszJ2B0a();
            Wg91SLQ.ivfTYNl(this.gmzPK >= 0);
            eLbhX59K();
            FjjWA4N fjjWA4N = FjjWA4N.this;
            fjjWA4N.remove(fjjWA4N.key(this.gmzPK));
            this.vo5p9AUA = FjjWA4N.this.adjustAfterRemove(this.vo5p9AUA, this.gmzPK);
            this.gmzPK = -1;
        }

        public /* synthetic */ N1vNRFSd(FjjWA4N fjjWA4N, MY3jR mY3jR) {
            this();
        }
    }

    public void accessEntry(int i10) {
    }
}
