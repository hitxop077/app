package com.google.android.gms.internal.mlkit_vision_text_common;

import java.util.AbstractCollection;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class IMpOqqn extends AbstractCollection {
    public final /* synthetic */ AliKj1I njNibPNp;

    public IMpOqqn(AliKj1I aliKj1I) {
        this.njNibPNp = aliKj1I;
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final void clear() {
        this.njNibPNp.clear();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
    public final Iterator iterator() {
        AliKj1I aliKj1I = this.njNibPNp;
        Map mapZzl = aliKj1I.zzl();
        return mapZzl != null ? mapZzl.values().iterator() : new JmXmcSi(aliKj1I);
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final int size() {
        return this.njNibPNp.size();
    }
}
