package com.google.android.gms.internal.mlkit_vision_text_common;

import java.util.ListIterator;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public abstract class BcXKTU extends CPitRVD implements ListIterator {
    public BcXKTU(ListIterator listIterator) {
        super(listIterator);
    }

    @Override // java.util.ListIterator
    public final void add(Object obj) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.ListIterator
    public final boolean hasPrevious() {
        return ((ListIterator) this.njNibPNp).hasPrevious();
    }

    @Override // java.util.ListIterator
    public final int nextIndex() {
        return ((ListIterator) this.njNibPNp).nextIndex();
    }

    @Override // java.util.ListIterator
    public final Object previous() {
        return eszJ2B0a(((ListIterator) this.njNibPNp).previous());
    }

    @Override // java.util.ListIterator
    public final int previousIndex() {
        return ((ListIterator) this.njNibPNp).previousIndex();
    }

    @Override // java.util.ListIterator
    public final void set(Object obj) {
        throw new UnsupportedOperationException();
    }
}
