package com.google.android.gms.internal.mlkit_vision_common;

import java.util.List;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class JhemOkF extends VGS72NY {
    final transient int zza;
    final transient int zzb;
    final /* synthetic */ VGS72NY zzc;

    public JhemOkF(VGS72NY vgs72ny, int i10, int i11) {
        this.zzc = vgs72ny;
        this.zza = i10;
        this.zzb = i11;
    }

    @Override // java.util.List
    public final Object get(int i10) {
        WEiZIW.eszJ2B0a(i10, this.zzb, "index");
        return this.zzc.get(i10 + this.zza);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.zzb;
    }

    @Override // com.google.android.gms.internal.mlkit_vision_common.VGS72NY, java.util.List
    public final /* bridge */ /* synthetic */ List subList(int i10, int i11) {
        return subList(i10, i11);
    }

    @Override // com.google.android.gms.internal.mlkit_vision_common.D49PXsbM
    public final int zzb() {
        return this.zzc.zzc() + this.zza + this.zzb;
    }

    @Override // com.google.android.gms.internal.mlkit_vision_common.D49PXsbM
    public final int zzc() {
        return this.zzc.zzc() + this.zza;
    }

    @Override // com.google.android.gms.internal.mlkit_vision_common.D49PXsbM
    public final Object[] zze() {
        return this.zzc.zze();
    }

    @Override // com.google.android.gms.internal.mlkit_vision_common.VGS72NY
    /* JADX INFO: renamed from: zzf */
    public final VGS72NY subList(int i10, int i11) {
        WEiZIW.eLbhX59K(i10, i11, this.zzb);
        VGS72NY vgs72ny = this.zzc;
        int i12 = this.zza;
        return vgs72ny.subList(i10 + i12, i11 + i12);
    }
}
