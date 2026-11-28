package com.google.android.gms.internal.mlkit_vision_barcode;

import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
import java.util.Objects;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public abstract class RNKsLmd implements Iterator {
    public final Iterator njNibPNp;
    public final /* synthetic */ CWlPQz9u xINpNt2d;
    public Object vo5p9AUA = null;
    public Collection gmzPK = null;
    public Iterator zYD7SXW6 = MCUSO.INSTANCE;

    public RNKsLmd(CWlPQz9u cWlPQz9u) {
        this.xINpNt2d = cWlPQz9u;
        this.njNibPNp = cWlPQz9u.zza.entrySet().iterator();
    }

    public abstract Object eszJ2B0a(Object obj, Object obj2);

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.njNibPNp.hasNext() || this.zYD7SXW6.hasNext();
    }

    @Override // java.util.Iterator
    public final Object next() {
        if (!this.zYD7SXW6.hasNext()) {
            Map.Entry entry = (Map.Entry) this.njNibPNp.next();
            this.vo5p9AUA = entry.getKey();
            Collection collection = (Collection) entry.getValue();
            this.gmzPK = collection;
            this.zYD7SXW6 = collection.iterator();
        }
        return eszJ2B0a(this.vo5p9AUA, this.zYD7SXW6.next());
    }

    @Override // java.util.Iterator
    public final void remove() {
        this.zYD7SXW6.remove();
        Collection collection = this.gmzPK;
        Objects.requireNonNull(collection);
        if (collection.isEmpty()) {
            this.njNibPNp.remove();
        }
        this.xINpNt2d.zzb--;
    }
}
