package com.google.android.gms.internal.common;

import java.util.List;
import java.util.Objects;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class GU39Hcg extends HicDZW {
    final transient int zza;
    final transient int zzb;
    final /* synthetic */ HicDZW zzc;

    public GU39Hcg(HicDZW hicDZW, int i10, int i11) {
        Objects.requireNonNull(hicDZW);
        this.zzc = hicDZW;
        this.zza = i10;
        this.zzb = i11;
    }

    @Override // java.util.List
    public final Object get(int i10) {
        O5Z56VT6.aXYSYCVY(i10, this.zzb, "index");
        return this.zzc.get(i10 + this.zza);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.zzb;
    }

    @Override // com.google.android.gms.internal.common.HicDZW, java.util.List
    public final /* bridge */ /* synthetic */ List subList(int i10, int i11) {
        return subList(i10, i11);
    }

    @Override // com.google.android.gms.internal.common.LNd998w
    public final Object[] zzb() {
        return this.zzc.zzb();
    }

    @Override // com.google.android.gms.internal.common.LNd998w
    public final int zzc() {
        return this.zzc.zzc() + this.zza;
    }

    @Override // com.google.android.gms.internal.common.LNd998w
    public final int zzd() {
        return this.zzc.zzc() + this.zza + this.zzb;
    }

    @Override // com.google.android.gms.internal.common.LNd998w
    public final boolean zzf() {
        return true;
    }

    @Override // com.google.android.gms.internal.common.HicDZW
    /* JADX INFO: renamed from: zzi */
    public final HicDZW subList(int i10, int i11) {
        O5Z56VT6.zDWsfFRp(i10, i11, this.zzb);
        int i12 = this.zza;
        return this.zzc.subList(i10 + i12, i11 + i12);
    }
}
