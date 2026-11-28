package com.google.android.gms.internal.mlkit_vision_barcode;

import java.util.Collection;
import java.util.ConcurrentModificationException;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public class UvR31Td implements Iterator {
    public final /* synthetic */ O0DWnU gmzPK;
    public final Iterator njNibPNp;
    public final Collection vo5p9AUA;

    public UvR31Td(O0DWnU o0DWnU, Iterator it2) {
        this.gmzPK = o0DWnU;
        this.vo5p9AUA = o0DWnU.vo5p9AUA;
        this.njNibPNp = it2;
    }

    public final void eszJ2B0a() {
        this.gmzPK.zzb();
        if (this.gmzPK.vo5p9AUA != this.vo5p9AUA) {
            throw new ConcurrentModificationException();
        }
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        eszJ2B0a();
        return this.njNibPNp.hasNext();
    }

    @Override // java.util.Iterator
    public final Object next() {
        eszJ2B0a();
        return this.njNibPNp.next();
    }

    @Override // java.util.Iterator
    public final void remove() {
        this.njNibPNp.remove();
        this.gmzPK.xINpNt2d.zzb--;
        this.gmzPK.eLbhX59K();
    }

    public UvR31Td(O0DWnU o0DWnU) {
        this.gmzPK = o0DWnU;
        Collection collection = o0DWnU.vo5p9AUA;
        this.vo5p9AUA = collection;
        this.njNibPNp = collection instanceof List ? ((List) collection).listIterator() : collection.iterator();
    }
}
