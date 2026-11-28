package com.google.android.gms.internal.mlkit_vision_common;

import java.util.Iterator;
import java.util.Map;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class ZEKVV extends JM2ea8B {
    private final transient OCAzv zza;
    private final transient Object[] zzb;
    private final transient int zzc;

    public ZEKVV(OCAzv oCAzv, Object[] objArr, int i10, int i11) {
        this.zza = oCAzv;
        this.zzb = objArr;
        this.zzc = i11;
    }

    @Override // com.google.android.gms.internal.mlkit_vision_common.D49PXsbM, java.util.AbstractCollection, java.util.Collection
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

    @Override // com.google.android.gms.internal.mlkit_vision_common.JM2ea8B, com.google.android.gms.internal.mlkit_vision_common.D49PXsbM, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
    public final /* synthetic */ Iterator iterator() {
        return zzf().listIterator(0);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        return this.zzc;
    }

    @Override // com.google.android.gms.internal.mlkit_vision_common.D49PXsbM
    public final int zza(Object[] objArr, int i10) {
        return zzf().zza(objArr, 0);
    }

    @Override // com.google.android.gms.internal.mlkit_vision_common.JM2ea8B, com.google.android.gms.internal.mlkit_vision_common.D49PXsbM
    /* JADX INFO: renamed from: zzd */
    public final RFQ3AA8 iterator() {
        return zzf().listIterator(0);
    }

    @Override // com.google.android.gms.internal.mlkit_vision_common.JM2ea8B
    public final VGS72NY zzg() {
        return new S42ndFj(this);
    }
}
