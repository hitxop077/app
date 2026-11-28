package com.google.common.collect;

import java.util.NoSuchElementException;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public abstract class Lx1jI extends Acgsei {
    public Object njNibPNp;

    public Lx1jI(Object obj) {
        this.njNibPNp = obj;
    }

    public abstract Object eszJ2B0a(Object obj);

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.njNibPNp != null;
    }

    @Override // java.util.Iterator
    public final Object next() {
        Object obj = this.njNibPNp;
        if (obj == null) {
            throw new NoSuchElementException();
        }
        this.njNibPNp = eszJ2B0a(obj);
        return obj;
    }
}
