package com.google.android.gms.internal.mlkit_vision_text_common;

import java.util.List;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class UjGBKKw extends QChIE25g {
    final transient int zza;
    final transient int zzb;
    final /* synthetic */ QChIE25g zzc;

    public UjGBKKw(QChIE25g qChIE25g, int i10, int i11) {
        this.zzc = qChIE25g;
        this.zza = i10;
        this.zzb = i11;
    }

    @Override // java.util.List
    public final Object get(int i10) {
        Do6pME6L.eszJ2B0a(i10, this.zzb, "index");
        return this.zzc.get(i10 + this.zza);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.zzb;
    }

    @Override // com.google.android.gms.internal.mlkit_vision_text_common.QChIE25g, java.util.List
    public final /* bridge */ /* synthetic */ List subList(int i10, int i11) {
        return subList(i10, i11);
    }

    @Override // com.google.android.gms.internal.mlkit_vision_text_common.Qq2TyU2J
    public final int zzb() {
        return this.zzc.zzc() + this.zza + this.zzb;
    }

    @Override // com.google.android.gms.internal.mlkit_vision_text_common.Qq2TyU2J
    public final int zzc() {
        return this.zzc.zzc() + this.zza;
    }

    @Override // com.google.android.gms.internal.mlkit_vision_text_common.Qq2TyU2J
    public final Object[] zze() {
        return this.zzc.zze();
    }

    @Override // com.google.android.gms.internal.mlkit_vision_text_common.QChIE25g
    /* JADX INFO: renamed from: zzf */
    public final QChIE25g subList(int i10, int i11) {
        Do6pME6L.eLbhX59K(i10, i11, this.zzb);
        int i12 = this.zza;
        return this.zzc.subList(i10 + i12, i11 + i12);
    }
}
