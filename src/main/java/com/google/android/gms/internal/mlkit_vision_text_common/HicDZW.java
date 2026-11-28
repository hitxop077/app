package com.google.android.gms.internal.mlkit_vision_text_common;

import java.util.Collection;
import java.util.ConcurrentModificationException;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public class HicDZW implements Iterator {
    public final /* synthetic */ JQAVH gmzPK;
    public final Iterator njNibPNp;
    public final Collection vo5p9AUA;

    public HicDZW(JQAVH jqavh, Iterator it2) {
        this.gmzPK = jqavh;
        this.vo5p9AUA = jqavh.vo5p9AUA;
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

    public HicDZW(JQAVH jqavh) {
        this.gmzPK = jqavh;
        Collection collection = jqavh.vo5p9AUA;
        this.vo5p9AUA = collection;
        this.njNibPNp = collection instanceof List ? ((List) collection).listIterator() : collection.iterator();
    }
}
