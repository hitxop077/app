package com.google.android.gms.internal.mlkit_vision_barcode;

import java.util.Iterator;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class XaeRKn extends OhhnIqrf {
    private final transient Ctz0A zza;
    private final transient ZIAa4n zzb;

    public XaeRKn(Ctz0A ctz0A, ZIAa4n zIAa4n) {
        this.zza = ctz0A;
        this.zzb = zIAa4n;
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode.ROakya, java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean contains(Object obj) {
        return this.zza.get(obj) != null;
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode.OhhnIqrf, com.google.android.gms.internal.mlkit_vision_barcode.ROakya, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public final /* synthetic */ Iterator iterator() {
        return this.zzb.listIterator(0);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        return 1;
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode.ROakya
    public final int zza(Object[] objArr, int i10) {
        return this.zzb.zza(objArr, i10);
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode.OhhnIqrf, com.google.android.gms.internal.mlkit_vision_barcode.ROakya
    /* JADX INFO: renamed from: zzd */
    public final Wl27nX2 iterator() {
        return this.zzb.listIterator(0);
    }
}
