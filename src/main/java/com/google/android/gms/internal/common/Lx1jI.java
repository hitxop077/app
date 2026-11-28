package com.google.android.gms.internal.common;

import java.util.Objects;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class Lx1jI extends HicDZW {
    static final HicDZW zza = new Lx1jI(new Object[0], 0);
    final transient Object[] zzb;
    private final transient int zzc;

    public Lx1jI(Object[] objArr, int i10) {
        this.zzb = objArr;
        this.zzc = i10;
    }

    @Override // java.util.List
    public final Object get(int i10) {
        O5Z56VT6.aXYSYCVY(i10, this.zzc, "index");
        Object obj = this.zzb[i10];
        Objects.requireNonNull(obj);
        return obj;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.zzc;
    }

    @Override // com.google.android.gms.internal.common.LNd998w
    public final Object[] zzb() {
        return this.zzb;
    }

    @Override // com.google.android.gms.internal.common.LNd998w
    public final int zzc() {
        return 0;
    }

    @Override // com.google.android.gms.internal.common.LNd998w
    public final int zzd() {
        return this.zzc;
    }

    @Override // com.google.android.gms.internal.common.LNd998w
    public final boolean zzf() {
        return false;
    }

    @Override // com.google.android.gms.internal.common.HicDZW, com.google.android.gms.internal.common.LNd998w
    public final int zzg(Object[] objArr, int i10) {
        Object[] objArr2 = this.zzb;
        int i11 = this.zzc;
        System.arraycopy(objArr2, 0, objArr, 0, i11);
        return i11;
    }
}
