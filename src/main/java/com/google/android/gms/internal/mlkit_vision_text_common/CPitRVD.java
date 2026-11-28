package com.google.android.gms.internal.mlkit_vision_text_common;

import java.util.Iterator;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public abstract class CPitRVD implements Iterator {
    public final Iterator njNibPNp;

    public CPitRVD(Iterator it2) {
        it2.getClass();
        this.njNibPNp = it2;
    }

    public abstract Object eszJ2B0a(Object obj);

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.njNibPNp.hasNext();
    }

    @Override // java.util.Iterator
    public final Object next() {
        return eszJ2B0a(this.njNibPNp.next());
    }

    @Override // java.util.Iterator
    public final void remove() {
        this.njNibPNp.remove();
    }
}
