package com.google.common.collect;

import java.util.Iterator;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public abstract class JYfojWs implements Iterator {
    public final Iterator njNibPNp;

    public JYfojWs(Iterator it2) {
        this.njNibPNp = (Iterator) com.google.common.base.O5Z56VT6.uYRSwDm(it2);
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
