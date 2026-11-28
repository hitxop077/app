package com.google.android.gms.internal.identity;

import java.util.List;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class Q5YIo extends CuakH3s9 {
    final transient int zza;
    final transient int zzb;
    final /* synthetic */ CuakH3s9 zzc;

    public Q5YIo(CuakH3s9 cuakH3s9, int i10, int i11) {
        this.zzc = cuakH3s9;
        this.zza = i10;
        this.zzb = i11;
    }

    @Override // java.util.List
    public final Object get(int i10) {
        ZnYtB8l.eLbhX59K(i10, this.zzb, "index");
        return this.zzc.get(i10 + this.zza);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.zzb;
    }

    @Override // com.google.android.gms.internal.identity.CuakH3s9, java.util.List
    public final /* bridge */ /* synthetic */ List subList(int i10, int i11) {
        return subList(i10, i11);
    }

    @Override // com.google.android.gms.internal.identity.Db8eU7XV
    public final Object[] zzb() {
        return this.zzc.zzb();
    }

    @Override // com.google.android.gms.internal.identity.Db8eU7XV
    public final int zzc() {
        return this.zzc.zzc() + this.zza;
    }

    @Override // com.google.android.gms.internal.identity.Db8eU7XV
    public final int zzd() {
        return this.zzc.zzc() + this.zza + this.zzb;
    }

    @Override // com.google.android.gms.internal.identity.Db8eU7XV
    public final boolean zzf() {
        return true;
    }

    @Override // com.google.android.gms.internal.identity.CuakH3s9
    /* JADX INFO: renamed from: zzh */
    public final CuakH3s9 subList(int i10, int i11) {
        ZnYtB8l.ivfTYNl(i10, i11, this.zzb);
        int i12 = this.zza;
        return this.zzc.subList(i10 + i12, i11 + i12);
    }
}
