package com.google.common.collect;

import java.util.Objects;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public class Mxizm49z extends UhFXwfhx {
    static final UhFXwfhx EMPTY = new Mxizm49z(new Object[0], 0);
    final transient Object[] array;
    private final transient int size;

    public Mxizm49z(Object[] objArr, int i10) {
        this.array = objArr;
        this.size = i10;
    }

    @Override // com.google.common.collect.UhFXwfhx, com.google.common.collect.Wl27nX2
    public int copyIntoArray(Object[] objArr, int i10) {
        System.arraycopy(this.array, 0, objArr, i10, this.size);
        return i10 + this.size;
    }

    @Override // java.util.List
    public Object get(int i10) {
        com.google.common.base.O5Z56VT6.q1ORKN(i10, this.size);
        Object obj = this.array[i10];
        Objects.requireNonNull(obj);
        return obj;
    }

    @Override // com.google.common.collect.Wl27nX2
    public Object[] internalArray() {
        return this.array;
    }

    @Override // com.google.common.collect.Wl27nX2
    public int internalArrayEnd() {
        return this.size;
    }

    @Override // com.google.common.collect.Wl27nX2
    public int internalArrayStart() {
        return 0;
    }

    @Override // com.google.common.collect.Wl27nX2
    public boolean isPartialView() {
        return false;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public int size() {
        return this.size;
    }

    @Override // com.google.common.collect.UhFXwfhx, com.google.common.collect.Wl27nX2
    public Object writeReplace() {
        return super.writeReplace();
    }
}
