package com.google.common.collect;

import java.util.ListIterator;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public abstract class NkLCk extends JYfojWs implements ListIterator {
    public NkLCk(ListIterator listIterator) {
        super(listIterator);
    }

    public final ListIterator aXYSYCVY() {
        return (ListIterator) this.njNibPNp;
    }

    @Override // java.util.ListIterator
    public void add(Object obj) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.ListIterator
    public final boolean hasPrevious() {
        return aXYSYCVY().hasPrevious();
    }

    @Override // java.util.ListIterator
    public final int nextIndex() {
        return aXYSYCVY().nextIndex();
    }

    @Override // java.util.ListIterator
    public final Object previous() {
        return eszJ2B0a(aXYSYCVY().previous());
    }

    @Override // java.util.ListIterator
    public final int previousIndex() {
        return aXYSYCVY().previousIndex();
    }

    @Override // java.util.ListIterator
    public void set(Object obj) {
        throw new UnsupportedOperationException();
    }
}
