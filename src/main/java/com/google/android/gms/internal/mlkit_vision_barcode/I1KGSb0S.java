package com.google.android.gms.internal.mlkit_vision_barcode;

import java.util.Collection;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class I1KGSb0S implements Iterator {
    public final /* synthetic */ UjGBKKw gmzPK;
    public Map.Entry njNibPNp;
    public final /* synthetic */ Iterator vo5p9AUA;

    public I1KGSb0S(UjGBKKw ujGBKKw, Iterator it2) {
        this.vo5p9AUA = it2;
        this.gmzPK = ujGBKKw;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.vo5p9AUA.hasNext();
    }

    @Override // java.util.Iterator
    public final Object next() {
        Map.Entry entry = (Map.Entry) this.vo5p9AUA.next();
        this.njNibPNp = entry;
        return entry.getKey();
    }

    @Override // java.util.Iterator
    public final void remove() {
        LksRT6.osx7Pl0E(this.njNibPNp != null, "no calls to next() since the last call to remove()");
        Collection collection = (Collection) this.njNibPNp.getValue();
        this.vo5p9AUA.remove();
        this.gmzPK.vo5p9AUA.zzb -= collection.size();
        collection.clear();
        this.njNibPNp = null;
    }
}
