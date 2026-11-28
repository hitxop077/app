package com.google.android.gms.internal.mlkit_vision_text_common;

import java.util.Collection;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class XbU7b implements Iterator {
    public final /* synthetic */ W7Cnq5 gmzPK;
    public Map.Entry njNibPNp;
    public final /* synthetic */ Iterator vo5p9AUA;

    public XbU7b(W7Cnq5 w7Cnq5, Iterator it2) {
        this.vo5p9AUA = it2;
        this.gmzPK = w7Cnq5;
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
        Do6pME6L.zDWsfFRp(this.njNibPNp != null, "no calls to next() since the last call to remove()");
        Collection collection = (Collection) this.njNibPNp.getValue();
        this.vo5p9AUA.remove();
        this.gmzPK.vo5p9AUA.zzb -= collection.size();
        collection.clear();
        this.njNibPNp = null;
    }
}
