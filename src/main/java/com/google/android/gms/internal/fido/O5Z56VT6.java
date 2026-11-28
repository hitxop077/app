package com.google.android.gms.internal.fido;

import java.util.NoSuchElementException;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class O5Z56VT6 extends XR9Xco {
    public boolean njNibPNp;
    public final /* synthetic */ Object vo5p9AUA;

    public O5Z56VT6(Object obj) {
        this.vo5p9AUA = obj;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return !this.njNibPNp;
    }

    @Override // java.util.Iterator
    public final Object next() {
        if (this.njNibPNp) {
            throw new NoSuchElementException();
        }
        this.njNibPNp = true;
        return this.vo5p9AUA;
    }
}
