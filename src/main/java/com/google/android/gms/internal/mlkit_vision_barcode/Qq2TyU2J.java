package com.google.android.gms.internal.mlkit_vision_barcode;

import java.util.Collection;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class Qq2TyU2J implements Iterator {
    public final /* synthetic */ AfGFIA gmzPK;
    public final Iterator njNibPNp;
    public Collection vo5p9AUA;

    public Qq2TyU2J(AfGFIA afGFIA) {
        this.gmzPK = afGFIA;
        this.njNibPNp = afGFIA.gmzPK.entrySet().iterator();
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.njNibPNp.hasNext();
    }

    @Override // java.util.Iterator
    public final /* bridge */ /* synthetic */ Object next() {
        Map.Entry entry = (Map.Entry) this.njNibPNp.next();
        this.vo5p9AUA = (Collection) entry.getValue();
        Object key = entry.getKey();
        return new CPitRVD(key, this.gmzPK.zYD7SXW6.zzd(key, (Collection) entry.getValue()));
    }

    @Override // java.util.Iterator
    public final void remove() {
        LksRT6.osx7Pl0E(this.vo5p9AUA != null, "no calls to next() since the last call to remove()");
        this.njNibPNp.remove();
        this.gmzPK.zYD7SXW6.zzb -= this.vo5p9AUA.size();
        this.vo5p9AUA.clear();
        this.vo5p9AUA = null;
    }
}
