package com.google.android.gms.internal.measurement;

import java.util.Iterator;
import java.util.NoSuchElementException;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class H8UuVVi implements Iterator {
    public int njNibPNp = 0;
    public final /* synthetic */ JmXmcSi vo5p9AUA;

    public H8UuVVi(JmXmcSi jmXmcSi) {
        this.vo5p9AUA = jmXmcSi;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.njNibPNp < this.vo5p9AUA.njNibPNp.length();
    }

    @Override // java.util.Iterator
    public final /* synthetic */ Object next() {
        if (this.njNibPNp >= this.vo5p9AUA.njNibPNp.length()) {
            throw new NoSuchElementException();
        }
        int i10 = this.njNibPNp;
        this.njNibPNp = i10 + 1;
        return new JmXmcSi(String.valueOf(i10));
    }
}
