package com.google.android.gms.internal.time;

import java.util.Objects;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class Wg91SLQ extends AjKBk {
    static final AjKBk zza = new Wg91SLQ(new Object[0], 0);
    final transient Object[] zzb;
    private final transient int zzc;

    public Wg91SLQ(Object[] objArr, int i10) {
        this.zzb = objArr;
        this.zzc = i10;
    }

    @Override // java.util.List
    public final Object get(int i10) {
        FtRxP0tp.eszJ2B0a(i10, this.zzc, "index");
        Object obj = this.zzb[i10];
        Objects.requireNonNull(obj);
        return obj;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.zzc;
    }

    @Override // com.google.android.gms.internal.time.AjKBk, com.google.android.gms.internal.time.ROakya
    public final int zza(Object[] objArr, int i10) {
        System.arraycopy(this.zzb, 0, objArr, 0, this.zzc);
        return this.zzc;
    }

    @Override // com.google.android.gms.internal.time.ROakya
    public final int zzb() {
        return this.zzc;
    }

    @Override // com.google.android.gms.internal.time.ROakya
    public final int zzc() {
        return 0;
    }

    @Override // com.google.android.gms.internal.time.ROakya
    public final boolean zzf() {
        return false;
    }

    @Override // com.google.android.gms.internal.time.ROakya
    public final Object[] zzg() {
        return this.zzb;
    }
}
