package com.google.android.gms.internal.mlkit_vision_barcode_bundled;

import java.util.Iterator;
import java.util.Map;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class ANdw3bYe implements Iterator {
    public final Iterator njNibPNp;

    public ANdw3bYe(Iterator it2) {
        this.njNibPNp = it2;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.njNibPNp.hasNext();
    }

    @Override // java.util.Iterator
    public final /* bridge */ /* synthetic */ Object next() {
        Map.Entry entry = (Map.Entry) this.njNibPNp.next();
        entry.getValue();
        return entry;
    }

    @Override // java.util.Iterator
    public final void remove() {
        this.njNibPNp.remove();
    }
}
