package com.google.android.gms.internal.mlkit_vision_barcode;

import java.util.AbstractCollection;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class IJQvNt extends AbstractCollection {
    public final /* synthetic */ D4KLUvX njNibPNp;

    public IJQvNt(D4KLUvX d4KLUvX) {
        this.njNibPNp = d4KLUvX;
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final void clear() {
        this.njNibPNp.clear();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
    public final Iterator iterator() {
        D4KLUvX d4KLUvX = this.njNibPNp;
        Map mapZzl = d4KLUvX.zzl();
        return mapZzl != null ? mapZzl.values().iterator() : new DrXCNOo9(d4KLUvX);
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final int size() {
        return this.njNibPNp.size();
    }
}
