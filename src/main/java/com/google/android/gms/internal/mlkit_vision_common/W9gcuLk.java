package com.google.android.gms.internal.mlkit_vision_common;

import java.util.Iterator;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class W9gcuLk extends JM2ea8B {
    private final transient OCAzv zza;
    private final transient VGS72NY zzb;

    public W9gcuLk(OCAzv oCAzv, VGS72NY vgs72ny) {
        this.zza = oCAzv;
        this.zzb = vgs72ny;
    }

    @Override // com.google.android.gms.internal.mlkit_vision_common.D49PXsbM, java.util.AbstractCollection, java.util.Collection
    public final boolean contains(Object obj) {
        return this.zza.get(obj) != null;
    }

    @Override // com.google.android.gms.internal.mlkit_vision_common.JM2ea8B, com.google.android.gms.internal.mlkit_vision_common.D49PXsbM, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
    public final /* synthetic */ Iterator iterator() {
        return this.zzb.listIterator(0);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        return this.zza.size();
    }

    @Override // com.google.android.gms.internal.mlkit_vision_common.D49PXsbM
    public final int zza(Object[] objArr, int i10) {
        return this.zzb.zza(objArr, 0);
    }

    @Override // com.google.android.gms.internal.mlkit_vision_common.JM2ea8B, com.google.android.gms.internal.mlkit_vision_common.D49PXsbM
    /* JADX INFO: renamed from: zzd */
    public final RFQ3AA8 iterator() {
        return this.zzb.listIterator(0);
    }
}
