package com.google.android.gms.internal.measurement;

import java.util.Iterator;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class U080F implements Iterator {
    public final /* synthetic */ Iterator njNibPNp;

    public U080F(Iterator it2) {
        this.njNibPNp = it2;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.njNibPNp.hasNext();
    }

    @Override // java.util.Iterator
    public final /* synthetic */ Object next() {
        return new JmXmcSi((String) this.njNibPNp.next());
    }
}
