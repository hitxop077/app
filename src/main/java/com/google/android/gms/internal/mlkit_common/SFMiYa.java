package com.google.android.gms.internal.mlkit_common;

import java.util.Iterator;
import java.util.Map;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class SFMiYa extends JQAVH {
    private final transient HicDZW zza;
    private final transient Object[] zzb;
    private final transient int zzc;

    public SFMiYa(HicDZW hicDZW, Object[] objArr, int i10, int i11) {
        this.zza = hicDZW;
        this.zzb = objArr;
        this.zzc = i11;
    }

    @Override // com.google.android.gms.internal.mlkit_common.RFQ3AA8, java.util.AbstractCollection, java.util.Collection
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

    @Override // com.google.android.gms.internal.mlkit_common.JQAVH, com.google.android.gms.internal.mlkit_common.RFQ3AA8, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public final /* synthetic */ Iterator iterator() {
        return zzf().listIterator(0);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        return this.zzc;
    }

    @Override // com.google.android.gms.internal.mlkit_common.RFQ3AA8
    public final int zza(Object[] objArr, int i10) {
        return zzf().zza(objArr, 0);
    }

    @Override // com.google.android.gms.internal.mlkit_common.JQAVH, com.google.android.gms.internal.mlkit_common.RFQ3AA8
    /* JADX INFO: renamed from: zzd */
    public final O5Z56VT6 iterator() {
        return zzf().listIterator(0);
    }

    @Override // com.google.android.gms.internal.mlkit_common.JQAVH
    public final XbU7b zzg() {
        return new VVpVRy(this);
    }
}
