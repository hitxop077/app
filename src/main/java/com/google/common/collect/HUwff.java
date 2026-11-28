package com.google.common.collect;

import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.Objects;
import java.util.Set;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public class HUwff extends Ctz0A {
    private static final int ENDPOINT = -2;
    private transient int firstEntry;
    private transient int lastEntry;
    private transient int[] predecessor;
    private transient int[] successor;

    public HUwff() {
    }

    public static <E> HUwff create() {
        return new HUwff();
    }

    public static <E> HUwff createWithExpectedSize(int i10) {
        return new HUwff(i10);
    }

    private int getPredecessor(int i10) {
        return requirePredecessors()[i10] - 1;
    }

    private int[] requirePredecessors() {
        int[] iArr = this.predecessor;
        Objects.requireNonNull(iArr);
        return iArr;
    }

    private int[] requireSuccessors() {
        int[] iArr = this.successor;
        Objects.requireNonNull(iArr);
        return iArr;
    }

    private void setPredecessor(int i10, int i11) {
        requirePredecessors()[i10] = i11 + 1;
    }

    private void setSucceeds(int i10, int i11) {
        if (i10 == -2) {
            this.firstEntry = i11;
        } else {
            setSuccessor(i10, i11);
        }
        if (i11 == -2) {
            this.lastEntry = i10;
        } else {
            setPredecessor(i11, i10);
        }
    }

    private void setSuccessor(int i10, int i11) {
        requireSuccessors()[i10] = i11 + 1;
    }

    @Override // com.google.common.collect.Ctz0A
    public int adjustAfterRemove(int i10, int i11) {
        return i10 >= size() ? i11 : i10;
    }

    @Override // com.google.common.collect.Ctz0A
    public int allocArrays() {
        int iAllocArrays = super.allocArrays();
        this.predecessor = new int[iAllocArrays];
        this.successor = new int[iAllocArrays];
        return iAllocArrays;
    }

    @Override // com.google.common.collect.Ctz0A, java.util.AbstractCollection, java.util.Collection, java.util.Set
    public void clear() {
        if (needsAllocArrays()) {
            return;
        }
        this.firstEntry = -2;
        this.lastEntry = -2;
        int[] iArr = this.predecessor;
        if (iArr != null && this.successor != null) {
            Arrays.fill(iArr, 0, size(), 0);
            Arrays.fill(this.successor, 0, size(), 0);
        }
        super.clear();
    }

    @Override // com.google.common.collect.Ctz0A
    public Set<Object> convertToHashFloodingResistantImplementation() {
        Set<Object> setConvertToHashFloodingResistantImplementation = super.convertToHashFloodingResistantImplementation();
        this.predecessor = null;
        this.successor = null;
        return setConvertToHashFloodingResistantImplementation;
    }

    @Override // com.google.common.collect.Ctz0A
    public int firstEntryIndex() {
        return this.firstEntry;
    }

    @Override // com.google.common.collect.Ctz0A
    public int getSuccessor(int i10) {
        return requireSuccessors()[i10] - 1;
    }

    @Override // com.google.common.collect.Ctz0A
    public void init(int i10) {
        super.init(i10);
        this.firstEntry = -2;
        this.lastEntry = -2;
    }

    @Override // com.google.common.collect.Ctz0A
    public void insertEntry(int i10, Object obj, int i11, int i12) {
        super.insertEntry(i10, obj, i11, i12);
        setSucceeds(this.lastEntry, i10);
        setSucceeds(i10, -2);
    }

    @Override // com.google.common.collect.Ctz0A
    public void moveLastEntry(int i10, int i11) {
        int size = size() - 1;
        super.moveLastEntry(i10, i11);
        setSucceeds(getPredecessor(i10), getSuccessor(i10));
        if (i10 < size) {
            setSucceeds(getPredecessor(size), i10);
            setSucceeds(i10, getSuccessor(size));
        }
        requirePredecessors()[size] = 0;
        requireSuccessors()[size] = 0;
    }

    @Override // com.google.common.collect.Ctz0A
    public void resizeEntries(int i10) {
        super.resizeEntries(i10);
        this.predecessor = Arrays.copyOf(requirePredecessors(), i10);
        this.successor = Arrays.copyOf(requireSuccessors(), i10);
    }

    @Override // com.google.common.collect.Ctz0A, java.util.AbstractCollection, java.util.Collection, java.util.Set
    public Object[] toArray() {
        return JmDWKvbs.osx7Pl0E(this);
    }

    public HUwff(int i10) {
        super(i10);
    }

    public static <E> HUwff create(Collection<? extends E> collection) {
        HUwff hUwffCreateWithExpectedSize = createWithExpectedSize(collection.size());
        hUwffCreateWithExpectedSize.addAll(collection);
        return hUwffCreateWithExpectedSize;
    }

    @Override // com.google.common.collect.Ctz0A, java.util.AbstractCollection, java.util.Collection, java.util.Set
    public <T> T[] toArray(T[] tArr) {
        return (T[]) JmDWKvbs.dUI84(this, tArr);
    }

    @SafeVarargs
    public static <E> HUwff create(E... eArr) {
        HUwff hUwffCreateWithExpectedSize = createWithExpectedSize(eArr.length);
        Collections.addAll(hUwffCreateWithExpectedSize, eArr);
        return hUwffCreateWithExpectedSize;
    }
}
