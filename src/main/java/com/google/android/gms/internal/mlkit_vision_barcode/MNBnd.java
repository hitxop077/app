package com.google.android.gms.internal.mlkit_vision_barcode;

import java.util.Iterator;
import java.util.Map;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class MNBnd extends OhhnIqrf {
    private final transient Ctz0A zza;
    private final transient Object[] zzb;
    private final transient int zzc = 1;

    public MNBnd(Ctz0A ctz0A, Object[] objArr, int i10, int i11) {
        this.zza = ctz0A;
        this.zzb = objArr;
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode.ROakya, java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean contains(Object obj) {
        if (obj instanceof Map.Entry) {
            Map.Entry entry = (Map.Entry) obj;
            Object key = entry.getKey();
            Object value = entry.getValue();
            if (value != null && value.equals(this.zza.get(key))) {
                return true;
            }
        }
        return false;
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode.OhhnIqrf, com.google.android.gms.internal.mlkit_vision_barcode.ROakya, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public final /* synthetic */ Iterator iterator() {
        return zzf().listIterator(0);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        return this.zzc;
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode.ROakya
    public final int zza(Object[] objArr, int i10) {
        return zzf().zza(objArr, i10);
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode.OhhnIqrf, com.google.android.gms.internal.mlkit_vision_barcode.ROakya
    /* JADX INFO: renamed from: zzd */
    public final Wl27nX2 iterator() {
        return zzf().listIterator(0);
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode.OhhnIqrf
    public final ZIAa4n zzg() {
        return new C7hy1o(this);
    }
}
