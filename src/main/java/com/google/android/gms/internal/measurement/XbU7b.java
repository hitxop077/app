package com.google.android.gms.internal.measurement;

import java.util.Iterator;
import java.util.NoSuchElementException;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class XbU7b implements Iterator {
    public final /* synthetic */ Iterator njNibPNp;
    public final /* synthetic */ Iterator vo5p9AUA;

    public XbU7b(W7Cnq5 w7Cnq5, Iterator it2, Iterator it3) {
        this.njNibPNp = it2;
        this.vo5p9AUA = it3;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        if (this.njNibPNp.hasNext()) {
            return true;
        }
        return this.vo5p9AUA.hasNext();
    }

    @Override // java.util.Iterator
    public final /* synthetic */ Object next() {
        if (this.njNibPNp.hasNext()) {
            return new JmXmcSi(((Integer) this.njNibPNp.next()).toString());
        }
        if (this.vo5p9AUA.hasNext()) {
            return new JmXmcSi((String) this.vo5p9AUA.next());
        }
        throw new NoSuchElementException();
    }
}
