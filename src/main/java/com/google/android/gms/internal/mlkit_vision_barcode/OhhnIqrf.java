package com.google.android.gms.internal.mlkit_vision_barcode;

import java.util.Set;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public abstract class OhhnIqrf extends ROakya implements Set {
    private transient ZIAa4n zza;

    @Override // java.util.Collection, java.util.Set
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        return B7jyquGm.aXYSYCVY(this, obj);
    }

    @Override // java.util.Collection, java.util.Set
    public final int hashCode() {
        return B7jyquGm.eszJ2B0a(this);
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode.ROakya, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    /* JADX INFO: renamed from: zzd */
    public abstract Wl27nX2 iterator();

    public final ZIAa4n zzf() {
        ZIAa4n zIAa4n = this.zza;
        if (zIAa4n != null) {
            return zIAa4n;
        }
        ZIAa4n zIAa4nZzg = zzg();
        this.zza = zIAa4nZzg;
        return zIAa4nZzg;
    }

    public ZIAa4n zzg() {
        Object[] array = toArray();
        int i10 = ZIAa4n.zzd;
        return ZIAa4n.zzg(array, array.length);
    }
}
