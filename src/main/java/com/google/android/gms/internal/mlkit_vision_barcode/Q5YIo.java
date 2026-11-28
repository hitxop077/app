package com.google.android.gms.internal.mlkit_vision_barcode;

import java.util.AbstractSet;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class Q5YIo extends AbstractSet {
    public final /* synthetic */ D4KLUvX njNibPNp;

    public Q5YIo(D4KLUvX d4KLUvX) {
        this.njNibPNp = d4KLUvX;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final void clear() {
        this.njNibPNp.clear();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean contains(Object obj) {
        return this.njNibPNp.containsKey(obj);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public final Iterator iterator() {
        D4KLUvX d4KLUvX = this.njNibPNp;
        Map mapZzl = d4KLUvX.zzl();
        return mapZzl != null ? mapZzl.keySet().iterator() : new AL02fFI(d4KLUvX);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean remove(Object obj) {
        Map mapZzl = this.njNibPNp.zzl();
        if (mapZzl != null) {
            return mapZzl.keySet().remove(obj);
        }
        return this.njNibPNp.zzy(obj) != D4KLUvX.zzd;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        return this.njNibPNp.size();
    }
}
