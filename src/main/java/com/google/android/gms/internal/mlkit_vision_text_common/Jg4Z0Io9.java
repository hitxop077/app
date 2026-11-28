package com.google.android.gms.internal.mlkit_vision_text_common;

import java.util.AbstractSet;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class Jg4Z0Io9 extends AbstractSet {
    public final /* synthetic */ AliKj1I njNibPNp;

    public Jg4Z0Io9(AliKj1I aliKj1I) {
        this.njNibPNp = aliKj1I;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final void clear() {
        this.njNibPNp.clear();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean contains(Object obj) {
        Map mapZzl = this.njNibPNp.zzl();
        if (mapZzl != null) {
            return mapZzl.entrySet().contains(obj);
        }
        if (obj instanceof Map.Entry) {
            Map.Entry entry = (Map.Entry) obj;
            int iZzw = this.njNibPNp.zzw(entry.getKey());
            if (iZzw != -1 && HNT2T7wl.eszJ2B0a(AliKj1I.zzj(this.njNibPNp, iZzw), entry.getValue())) {
                return true;
            }
        }
        return false;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public final Iterator iterator() {
        AliKj1I aliKj1I = this.njNibPNp;
        Map mapZzl = aliKj1I.zzl();
        return mapZzl != null ? mapZzl.entrySet().iterator() : new AXWzg4r(aliKj1I);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean remove(Object obj) {
        Map mapZzl = this.njNibPNp.zzl();
        if (mapZzl != null) {
            return mapZzl.entrySet().remove(obj);
        }
        if (!(obj instanceof Map.Entry)) {
            return false;
        }
        Map.Entry entry = (Map.Entry) obj;
        AliKj1I aliKj1I = this.njNibPNp;
        if (aliKj1I.zzr()) {
            return false;
        }
        int iZzv = aliKj1I.zzv();
        Object key = entry.getKey();
        Object value = entry.getValue();
        AliKj1I aliKj1I2 = this.njNibPNp;
        int iAXYSYCVY = ItX6BnZf.aXYSYCVY(key, value, iZzv, AliKj1I.zzi(aliKj1I2), aliKj1I2.zzA(), aliKj1I2.zzB(), aliKj1I2.zzC());
        if (iAXYSYCVY == -1) {
            return false;
        }
        this.njNibPNp.zzq(iAXYSYCVY, iZzv);
        this.njNibPNp.zzg--;
        this.njNibPNp.zzo();
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        return this.njNibPNp.size();
    }
}
