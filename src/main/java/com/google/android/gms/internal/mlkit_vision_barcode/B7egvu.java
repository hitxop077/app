package com.google.android.gms.internal.mlkit_vision_barcode;

import java.util.AbstractSet;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class B7egvu extends AbstractSet {
    public final /* synthetic */ D4KLUvX njNibPNp;

    public B7egvu(D4KLUvX d4KLUvX) {
        this.njNibPNp = d4KLUvX;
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
            if (iZzw != -1 && XR9Xco.eszJ2B0a(D4KLUvX.zzj(this.njNibPNp, iZzw), entry.getValue())) {
                return true;
            }
        }
        return false;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public final Iterator iterator() {
        D4KLUvX d4KLUvX = this.njNibPNp;
        Map mapZzl = d4KLUvX.zzl();
        return mapZzl != null ? mapZzl.entrySet().iterator() : new ZnYtB8l(d4KLUvX);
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
        D4KLUvX d4KLUvX = this.njNibPNp;
        if (d4KLUvX.zzr()) {
            return false;
        }
        int iZzv = d4KLUvX.zzv();
        Object key = entry.getKey();
        Object value = entry.getValue();
        D4KLUvX d4KLUvX2 = this.njNibPNp;
        int iAXYSYCVY = KpPYc30.aXYSYCVY(key, value, iZzv, D4KLUvX.zzi(d4KLUvX2), d4KLUvX2.zzA(), d4KLUvX2.zzB(), d4KLUvX2.zzC());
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
