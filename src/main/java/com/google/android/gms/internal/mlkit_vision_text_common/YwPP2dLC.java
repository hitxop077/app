package com.google.android.gms.internal.mlkit_vision_text_common;

import java.util.NoSuchElementException;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public abstract class YwPP2dLC extends Wg91SLQ {
    public final int njNibPNp;
    public int vo5p9AUA;

    public YwPP2dLC(int i10, int i11) {
        Do6pME6L.aXYSYCVY(i11, i10, "index");
        this.njNibPNp = i10;
        this.vo5p9AUA = i11;
    }

    public abstract Object eszJ2B0a(int i10);

    @Override // java.util.Iterator, java.util.ListIterator
    public final boolean hasNext() {
        return this.vo5p9AUA < this.njNibPNp;
    }

    @Override // java.util.ListIterator
    public final boolean hasPrevious() {
        return this.vo5p9AUA > 0;
    }

    @Override // java.util.Iterator, java.util.ListIterator
    public final Object next() {
        if (!hasNext()) {
            throw new NoSuchElementException();
        }
        int i10 = this.vo5p9AUA;
        this.vo5p9AUA = i10 + 1;
        return eszJ2B0a(i10);
    }

    @Override // java.util.ListIterator
    public final int nextIndex() {
        return this.vo5p9AUA;
    }

    @Override // java.util.ListIterator
    public final Object previous() {
        if (!hasPrevious()) {
            throw new NoSuchElementException();
        }
        int i10 = this.vo5p9AUA - 1;
        this.vo5p9AUA = i10;
        return eszJ2B0a(i10);
    }

    @Override // java.util.ListIterator
    public final int previousIndex() {
        return this.vo5p9AUA - 1;
    }
}
