package com.google.android.gms.internal.fido;

import java.util.List;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class VI3TfJlk extends Gyx10a {
    final transient int zza;
    final transient int zzb;
    final /* synthetic */ Gyx10a zzc;

    public VI3TfJlk(Gyx10a gyx10a, int i10, int i11) {
        this.zzc = gyx10a;
        this.zza = i10;
        this.zzb = i11;
    }

    @Override // java.util.List
    public final Object get(int i10) {
        JQAVH.eszJ2B0a(i10, this.zzb, "index");
        return this.zzc.get(i10 + this.zza);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.zzb;
    }

    @Override // com.google.android.gms.internal.fido.Gyx10a, java.util.List
    public final /* bridge */ /* synthetic */ List subList(int i10, int i11) {
        return subList(i10, i11);
    }

    @Override // com.google.android.gms.internal.fido.SFMiYa
    public final int zzb() {
        return this.zzc.zzc() + this.zza + this.zzb;
    }

    @Override // com.google.android.gms.internal.fido.SFMiYa
    public final int zzc() {
        return this.zzc.zzc() + this.zza;
    }

    @Override // com.google.android.gms.internal.fido.SFMiYa
    public final Object[] zze() {
        return this.zzc.zze();
    }

    @Override // com.google.android.gms.internal.fido.Gyx10a
    /* JADX INFO: renamed from: zzf */
    public final Gyx10a subList(int i10, int i11) {
        JQAVH.ivfTYNl(i10, i11, this.zzb);
        Gyx10a gyx10a = this.zzc;
        int i12 = this.zza;
        return gyx10a.subList(i10 + i12, i11 + i12);
    }
}
