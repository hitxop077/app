package com.google.android.gms.internal.icing;

import java.util.Iterator;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class MkXy0K3 implements Iterator {
    public final Iterator njNibPNp;
    public final /* synthetic */ B7jyquGm vo5p9AUA;

    public MkXy0K3(B7jyquGm b7jyquGm) {
        this.vo5p9AUA = b7jyquGm;
        this.njNibPNp = b7jyquGm.njNibPNp.iterator();
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.njNibPNp.hasNext();
    }

    @Override // java.util.Iterator
    public final /* bridge */ /* synthetic */ Object next() {
        return (String) this.njNibPNp.next();
    }

    @Override // java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException();
    }
}
