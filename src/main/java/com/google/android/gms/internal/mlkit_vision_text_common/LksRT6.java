package com.google.android.gms.internal.mlkit_vision_text_common;

import java.util.AbstractSet;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class LksRT6 extends AbstractSet {
    public final /* synthetic */ AliKj1I njNibPNp;

    public LksRT6(AliKj1I aliKj1I) {
        this.njNibPNp = aliKj1I;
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
        AliKj1I aliKj1I = this.njNibPNp;
        Map mapZzl = aliKj1I.zzl();
        return mapZzl != null ? mapZzl.keySet().iterator() : new O5Z56VT6(aliKj1I);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean remove(Object obj) {
        Map mapZzl = this.njNibPNp.zzl();
        if (mapZzl != null) {
            return mapZzl.keySet().remove(obj);
        }
        return this.njNibPNp.zzy(obj) != AliKj1I.zzd;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        return this.njNibPNp.size();
    }
}
