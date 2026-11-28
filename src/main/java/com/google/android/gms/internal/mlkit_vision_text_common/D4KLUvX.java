package com.google.android.gms.internal.mlkit_vision_text_common;

import java.util.Iterator;
import java.util.Map;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class D4KLUvX extends QLaNltKD {
    private final transient O0DWnU zza;
    private final transient Object[] zzb;
    private final transient int zzc = 1;

    public D4KLUvX(O0DWnU o0DWnU, Object[] objArr, int i10, int i11) {
        this.zza = o0DWnU;
        this.zzb = objArr;
    }

    @Override // com.google.android.gms.internal.mlkit_vision_text_common.Qq2TyU2J, java.util.AbstractCollection, java.util.Collection, java.util.Set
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

    @Override // com.google.android.gms.internal.mlkit_vision_text_common.QLaNltKD, com.google.android.gms.internal.mlkit_vision_text_common.Qq2TyU2J, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public final /* synthetic */ Iterator iterator() {
        return zzf().listIterator(0);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        return this.zzc;
    }

    @Override // com.google.android.gms.internal.mlkit_vision_text_common.Qq2TyU2J
    public final int zza(Object[] objArr, int i10) {
        return zzf().zza(objArr, 0);
    }

    @Override // com.google.android.gms.internal.mlkit_vision_text_common.QLaNltKD, com.google.android.gms.internal.mlkit_vision_text_common.Qq2TyU2J
    /* JADX INFO: renamed from: zzd */
    public final AjKBk iterator() {
        return zzf().listIterator(0);
    }

    @Override // com.google.android.gms.internal.mlkit_vision_text_common.QLaNltKD
    public final QChIE25g zzg() {
        return new IJQvNt(this);
    }
}
