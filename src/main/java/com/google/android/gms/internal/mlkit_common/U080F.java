package com.google.android.gms.internal.mlkit_common;

import java.util.Iterator;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class U080F extends JQAVH {
    private final transient HicDZW zza;
    private final transient XbU7b zzb;

    public U080F(HicDZW hicDZW, XbU7b xbU7b) {
        this.zza = hicDZW;
        this.zzb = xbU7b;
    }

    @Override // com.google.android.gms.internal.mlkit_common.RFQ3AA8, java.util.AbstractCollection, java.util.Collection
    public final boolean contains(Object obj) {
        return this.zza.get(obj) != null;
    }

    @Override // com.google.android.gms.internal.mlkit_common.JQAVH, com.google.android.gms.internal.mlkit_common.RFQ3AA8, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public final /* synthetic */ Iterator iterator() {
        return this.zzb.listIterator(0);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        return this.zza.size();
    }

    @Override // com.google.android.gms.internal.mlkit_common.RFQ3AA8
    public final int zza(Object[] objArr, int i10) {
        return this.zzb.zza(objArr, 0);
    }

    @Override // com.google.android.gms.internal.mlkit_common.JQAVH, com.google.android.gms.internal.mlkit_common.RFQ3AA8
    /* JADX INFO: renamed from: zzd */
    public final O5Z56VT6 iterator() {
        return this.zzb.listIterator(0);
    }
}
