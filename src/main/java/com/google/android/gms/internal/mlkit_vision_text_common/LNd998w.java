package com.google.android.gms.internal.mlkit_vision_text_common;

import java.util.Collection;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class LNd998w implements Iterator {
    public final /* synthetic */ N1vNRFSd gmzPK;
    public final Iterator njNibPNp;
    public Collection vo5p9AUA;

    public LNd998w(N1vNRFSd n1vNRFSd) {
        this.gmzPK = n1vNRFSd;
        this.njNibPNp = n1vNRFSd.gmzPK.entrySet().iterator();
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
        return new AfGFIA(key, this.gmzPK.zYD7SXW6.zzb(key, (Collection) entry.getValue()));
    }

    @Override // java.util.Iterator
    public final void remove() {
        Do6pME6L.zDWsfFRp(this.vo5p9AUA != null, "no calls to next() since the last call to remove()");
        this.njNibPNp.remove();
        this.gmzPK.zYD7SXW6.zzb -= this.vo5p9AUA.size();
        this.vo5p9AUA.clear();
        this.vo5p9AUA = null;
    }
}
