package com.google.common.collect;

import java.io.IOException;
import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.Serializable;
import java.util.AbstractSet;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.ConcurrentModificationException;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.NoSuchElementException;
import java.util.Objects;
import java.util.Set;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public class Ctz0A extends AbstractSet implements Serializable {
    static final double HASH_FLOODING_FPP = 0.001d;
    private static final int MAX_HASH_BUCKET_LENGTH = 9;
    transient Object[] elements;
    private transient int[] entries;
    private transient int metadata;
    private transient int size;
    private transient Object table;

    /* JADX INFO: compiled from: Obfuscated */
    public class MY3jR implements Iterator {
        public int gmzPK = -1;
        public int njNibPNp;
        public int vo5p9AUA;

        public MY3jR() {
            this.njNibPNp = Ctz0A.this.metadata;
            this.vo5p9AUA = Ctz0A.this.firstEntryIndex();
        }

        public void aXYSYCVY() {
            this.njNibPNp += 32;
        }

        public final void eszJ2B0a() {
            if (Ctz0A.this.metadata != this.njNibPNp) {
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
            Object objElement = Ctz0A.this.element(i10);
            this.vo5p9AUA = Ctz0A.this.getSuccessor(this.vo5p9AUA);
            return objElement;
        }

        @Override // java.util.Iterator
        public void remove() {
            eszJ2B0a();
            Wg91SLQ.ivfTYNl(this.gmzPK >= 0);
            aXYSYCVY();
            Ctz0A ctz0A = Ctz0A.this;
            ctz0A.remove(ctz0A.element(this.gmzPK));
            this.vo5p9AUA = Ctz0A.this.adjustAfterRemove(this.vo5p9AUA, this.gmzPK);
            this.gmzPK = -1;
        }
    }

    public Ctz0A() {
        init(3);
    }

    public static <E> Ctz0A create() {
        return new Ctz0A();
    }

    private Set<Object> createHashFloodingResistantDelegate(int i10) {
        return new LinkedHashSet(i10, 1.0f);
    }

    public static <E> Ctz0A createWithExpectedSize(int i10) {
        return new Ctz0A(i10);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public Object element(int i10) {
        return requireElements()[i10];
    }

    private int entry(int i10) {
        return requireEntries()[i10];
    }

    private int hashTableMask() {
        return (1 << (this.metadata & 31)) - 1;
    }

    private void readObject(ObjectInputStream objectInputStream) throws ClassNotFoundException, IOException {
        objectInputStream.defaultReadObject();
        int i10 = objectInputStream.readInt();
        if (i10 < 0) {
            throw new InvalidObjectException("Invalid size: " + i10);
        }
        init(i10);
        for (int i11 = 0; i11 < i10; i11++) {
            add(objectInputStream.readObject());
        }
    }

    private Object[] requireElements() {
        Object[] objArr = this.elements;
        Objects.requireNonNull(objArr);
        return objArr;
    }

    private int[] requireEntries() {
        int[] iArr = this.entries;
        Objects.requireNonNull(iArr);
        return iArr;
    }

    private Object requireTable() {
        Object obj = this.table;
        Objects.requireNonNull(obj);
        return obj;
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

    private void setElement(int i10, Object obj) {
        requireElements()[i10] = obj;
    }

    private void setEntry(int i10, int i11) {
        requireEntries()[i10] = i11;
    }

    private void setHashTableMask(int i10) {
        this.metadata = OhhnIqrf.zDWsfFRp(this.metadata, 32 - Integer.numberOfLeadingZeros(i10), 31);
    }

    private void writeObject(ObjectOutputStream objectOutputStream) throws IOException {
        objectOutputStream.defaultWriteObject();
        objectOutputStream.writeInt(size());
        Iterator<Object> it2 = iterator();
        while (it2.hasNext()) {
            objectOutputStream.writeObject(it2.next());
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public boolean add(Object obj) {
        if (needsAllocArrays()) {
            allocArrays();
        }
        Set<Object> setDelegateOrNull = delegateOrNull();
        if (setDelegateOrNull != null) {
            return setDelegateOrNull.add(obj);
        }
        int[] iArrRequireEntries = requireEntries();
        Object[] objArrRequireElements = requireElements();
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
                if (OhhnIqrf.aXYSYCVY(i15, iHashTableMask) == iAXYSYCVY && com.google.common.base.VVpVRy.eszJ2B0a(obj, objArrRequireElements[i14])) {
                    return false;
                }
                int iELbhX59K2 = OhhnIqrf.eLbhX59K(i15, iHashTableMask);
                i13++;
                if (iELbhX59K2 != 0) {
                    iOZ7qYn = iELbhX59K2;
                } else {
                    if (i13 >= 9) {
                        return convertToHashFloodingResistantImplementation().add(obj);
                    }
                    if (i11 > iHashTableMask) {
                        iHashTableMask = resizeTable(iHashTableMask, OhhnIqrf.ivfTYNl(iHashTableMask), iELbhX59K, i10);
                    } else {
                        iArrRequireEntries[i14] = OhhnIqrf.zDWsfFRp(i15, i11, iHashTableMask);
                    }
                }
            }
        } else if (i11 > iHashTableMask) {
            iHashTableMask = resizeTable(iHashTableMask, OhhnIqrf.ivfTYNl(iHashTableMask), iELbhX59K, i10);
        } else {
            OhhnIqrf.rjljd6i(requireTable(), i12, i11);
        }
        resizeMeMaybe(i11);
        insertEntry(i10, obj, iELbhX59K, iHashTableMask);
        this.size = i11;
        incrementModCount();
        return true;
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
        this.elements = new Object[i10];
        return i10;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public void clear() {
        if (needsAllocArrays()) {
            return;
        }
        incrementModCount();
        Set<Object> setDelegateOrNull = delegateOrNull();
        if (setDelegateOrNull != null) {
            this.metadata = com.google.common.primitives.LNd998w.ivfTYNl(size(), 3, 1073741823);
            setDelegateOrNull.clear();
            this.table = null;
            this.size = 0;
            return;
        }
        Arrays.fill(requireElements(), 0, this.size, (Object) null);
        OhhnIqrf.dUI84(requireTable());
        Arrays.fill(requireEntries(), 0, this.size, 0);
        this.size = 0;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public boolean contains(Object obj) {
        if (needsAllocArrays()) {
            return false;
        }
        Set<Object> setDelegateOrNull = delegateOrNull();
        if (setDelegateOrNull != null) {
            return setDelegateOrNull.contains(obj);
        }
        int iELbhX59K = B7jyquGm.eLbhX59K(obj);
        int iHashTableMask = hashTableMask();
        int iOZ7qYn = OhhnIqrf.oZ7qYn(requireTable(), iELbhX59K & iHashTableMask);
        if (iOZ7qYn == 0) {
            return false;
        }
        int iAXYSYCVY = OhhnIqrf.aXYSYCVY(iELbhX59K, iHashTableMask);
        do {
            int i10 = iOZ7qYn - 1;
            int iEntry = entry(i10);
            if (OhhnIqrf.aXYSYCVY(iEntry, iHashTableMask) == iAXYSYCVY && com.google.common.base.VVpVRy.eszJ2B0a(obj, element(i10))) {
                return true;
            }
            iOZ7qYn = OhhnIqrf.eLbhX59K(iEntry, iHashTableMask);
        } while (iOZ7qYn != 0);
        return false;
    }

    public Set<Object> convertToHashFloodingResistantImplementation() {
        Set<Object> setCreateHashFloodingResistantDelegate = createHashFloodingResistantDelegate(hashTableMask() + 1);
        int iFirstEntryIndex = firstEntryIndex();
        while (iFirstEntryIndex >= 0) {
            setCreateHashFloodingResistantDelegate.add(element(iFirstEntryIndex));
            iFirstEntryIndex = getSuccessor(iFirstEntryIndex);
        }
        this.table = setCreateHashFloodingResistantDelegate;
        this.entries = null;
        this.elements = null;
        incrementModCount();
        return setCreateHashFloodingResistantDelegate;
    }

    public Set<Object> delegateOrNull() {
        Object obj = this.table;
        if (obj instanceof Set) {
            return (Set) obj;
        }
        return null;
    }

    public int firstEntryIndex() {
        return isEmpty() ? -1 : 0;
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

    public void insertEntry(int i10, Object obj, int i11, int i12) {
        setEntry(i10, OhhnIqrf.zDWsfFRp(i11, 0, i12));
        setElement(i10, obj);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public boolean isEmpty() {
        return size() == 0;
    }

    public boolean isUsingHashFloodingResistance() {
        return delegateOrNull() != null;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public Iterator<Object> iterator() {
        Set<Object> setDelegateOrNull = delegateOrNull();
        return setDelegateOrNull != null ? setDelegateOrNull.iterator() : new MY3jR();
    }

    public void moveLastEntry(int i10, int i11) {
        Object objRequireTable = requireTable();
        int[] iArrRequireEntries = requireEntries();
        Object[] objArrRequireElements = requireElements();
        int size = size();
        int i12 = size - 1;
        if (i10 >= i12) {
            objArrRequireElements[i10] = null;
            iArrRequireEntries[i10] = 0;
            return;
        }
        Object obj = objArrRequireElements[i12];
        objArrRequireElements[i10] = obj;
        objArrRequireElements[i12] = null;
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

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public boolean remove(Object obj) {
        if (needsAllocArrays()) {
            return false;
        }
        Set<Object> setDelegateOrNull = delegateOrNull();
        if (setDelegateOrNull != null) {
            return setDelegateOrNull.remove(obj);
        }
        int iHashTableMask = hashTableMask();
        int iOsx7Pl0E = OhhnIqrf.osx7Pl0E(obj, null, iHashTableMask, requireTable(), requireEntries(), requireElements(), null);
        if (iOsx7Pl0E == -1) {
            return false;
        }
        moveLastEntry(iOsx7Pl0E, iHashTableMask);
        this.size--;
        incrementModCount();
        return true;
    }

    public void resizeEntries(int i10) {
        this.entries = Arrays.copyOf(requireEntries(), i10);
        this.elements = Arrays.copyOf(requireElements(), i10);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public int size() {
        Set<Object> setDelegateOrNull = delegateOrNull();
        return setDelegateOrNull != null ? setDelegateOrNull.size() : this.size;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public Object[] toArray() {
        if (needsAllocArrays()) {
            return new Object[0];
        }
        Set<Object> setDelegateOrNull = delegateOrNull();
        return setDelegateOrNull != null ? setDelegateOrNull.toArray() : Arrays.copyOf(requireElements(), this.size);
    }

    public void trimToSize() {
        if (needsAllocArrays()) {
            return;
        }
        Set<Object> setDelegateOrNull = delegateOrNull();
        if (setDelegateOrNull != null) {
            Set<Object> setCreateHashFloodingResistantDelegate = createHashFloodingResistantDelegate(size());
            setCreateHashFloodingResistantDelegate.addAll(setDelegateOrNull);
            this.table = setCreateHashFloodingResistantDelegate;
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

    public static <E> Ctz0A create(Collection<? extends E> collection) {
        Ctz0A ctz0ACreateWithExpectedSize = createWithExpectedSize(collection.size());
        ctz0ACreateWithExpectedSize.addAll(collection);
        return ctz0ACreateWithExpectedSize;
    }

    public Ctz0A(int i10) {
        init(i10);
    }

    @SafeVarargs
    public static <E> Ctz0A create(E... eArr) {
        Ctz0A ctz0ACreateWithExpectedSize = createWithExpectedSize(eArr.length);
        Collections.addAll(ctz0ACreateWithExpectedSize, eArr);
        return ctz0ACreateWithExpectedSize;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public <T> T[] toArray(T[] tArr) {
        if (needsAllocArrays()) {
            if (tArr.length > 0) {
                tArr[0] = null;
            }
            return tArr;
        }
        Set<Object> setDelegateOrNull = delegateOrNull();
        if (setDelegateOrNull != null) {
            return (T[]) setDelegateOrNull.toArray(tArr);
        }
        return (T[]) JmDWKvbs.oZ7qYn(requireElements(), 0, this.size, tArr);
    }
}
