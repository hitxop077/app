package com.google.android.gms.internal.mlkit_vision_text_common;

import java.util.Iterator;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class KpPYc30 extends QLaNltKD {
    private final transient O0DWnU zza;
    private final transient QChIE25g zzb;

    public KpPYc30(O0DWnU o0DWnU, QChIE25g qChIE25g) {
        this.zza = o0DWnU;
        this.zzb = qChIE25g;
    }

    @Override // com.google.android.gms.internal.mlkit_vision_text_common.Qq2TyU2J, java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean contains(Object obj) {
        return this.zza.get(obj) != null;
    }

    @Override // com.google.android.gms.internal.mlkit_vision_text_common.QLaNltKD, com.google.android.gms.internal.mlkit_vision_text_common.Qq2TyU2J, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public final /* synthetic */ Iterator iterator() {
        return this.zzb.listIterator(0);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        return 1;
    }

    @Override // com.google.android.gms.internal.mlkit_vision_text_common.Qq2TyU2J
    public final int zza(Object[] objArr, int i10) {
        return this.zzb.zza(objArr, 0);
    }

    @Override // com.google.android.gms.internal.mlkit_vision_text_common.QLaNltKD, com.google.android.gms.internal.mlkit_vision_text_common.Qq2TyU2J
    /* JADX INFO: renamed from: zzd */
    public final AjKBk iterator() {
        return this.zzb.listIterator(0);
    }
}
