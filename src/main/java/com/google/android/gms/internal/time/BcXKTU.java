package com.google.android.gms.internal.time;

import java.util.List;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class BcXKTU extends AjKBk {
    final transient int zza;
    final transient int zzb;
    final /* synthetic */ AjKBk zzc;

    public BcXKTU(AjKBk ajKBk, int i10, int i11) {
        this.zzc = ajKBk;
        this.zza = i10;
        this.zzb = i11;
    }

    @Override // java.util.List
    public final Object get(int i10) {
        FtRxP0tp.eszJ2B0a(i10, this.zzb, "index");
        return this.zzc.get(i10 + this.zza);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.zzb;
    }

    @Override // com.google.android.gms.internal.time.AjKBk, java.util.List
    public final /* bridge */ /* synthetic */ List subList(int i10, int i11) {
        return subList(i10, i11);
    }

    @Override // com.google.android.gms.internal.time.ROakya
    public final int zzb() {
        return this.zzc.zzc() + this.zza + this.zzb;
    }

    @Override // com.google.android.gms.internal.time.ROakya
    public final int zzc() {
        return this.zzc.zzc() + this.zza;
    }

    @Override // com.google.android.gms.internal.time.ROakya
    public final boolean zzf() {
        return true;
    }

    @Override // com.google.android.gms.internal.time.ROakya
    public final Object[] zzg() {
        return this.zzc.zzg();
    }

    @Override // com.google.android.gms.internal.time.AjKBk
    /* JADX INFO: renamed from: zzh */
    public final AjKBk subList(int i10, int i11) {
        FtRxP0tp.eLbhX59K(i10, i11, this.zzb);
        int i12 = this.zza;
        return this.zzc.subList(i10 + i12, i11 + i12);
    }
}
