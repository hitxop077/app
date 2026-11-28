package com.google.android.gms.internal.icing;

import java.util.ListIterator;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class CadWAic implements ListIterator {
    public final /* synthetic */ B7jyquGm gmzPK;
    public final ListIterator njNibPNp;
    public final /* synthetic */ int vo5p9AUA;

    public CadWAic(B7jyquGm b7jyquGm, int i10) {
        this.gmzPK = b7jyquGm;
        this.vo5p9AUA = i10;
        this.njNibPNp = b7jyquGm.njNibPNp.listIterator(i10);
    }

    @Override // java.util.ListIterator
    public final /* bridge */ /* synthetic */ void add(Object obj) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public final boolean hasNext() {
        return this.njNibPNp.hasNext();
    }

    @Override // java.util.ListIterator
    public final boolean hasPrevious() {
        return this.njNibPNp.hasPrevious();
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public final /* bridge */ /* synthetic */ Object next() {
        return (String) this.njNibPNp.next();
    }

    @Override // java.util.ListIterator
    public final int nextIndex() {
        return this.njNibPNp.nextIndex();
    }

    @Override // java.util.ListIterator
    public final /* bridge */ /* synthetic */ Object previous() {
        return (String) this.njNibPNp.previous();
    }

    @Override // java.util.ListIterator
    public final int previousIndex() {
        return this.njNibPNp.previousIndex();
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.ListIterator
    public final /* bridge */ /* synthetic */ void set(Object obj) {
        throw new UnsupportedOperationException();
    }
}
