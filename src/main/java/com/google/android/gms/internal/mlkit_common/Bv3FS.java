package com.google.android.gms.internal.mlkit_common;

import java.util.Objects;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class Bv3FS extends XbU7b {
    static final XbU7b zza = new Bv3FS(new Object[0], 0);
    final transient Object[] zzb;
    private final transient int zzc;

    public Bv3FS(Object[] objArr, int i10) {
        this.zzb = objArr;
        this.zzc = i10;
    }

    @Override // java.util.List
    public final Object get(int i10) {
        FsJiNjAN.eszJ2B0a(i10, this.zzc, "index");
        Object obj = this.zzb[i10];
        Objects.requireNonNull(obj);
        return obj;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.zzc;
    }

    @Override // com.google.android.gms.internal.mlkit_common.XbU7b, com.google.android.gms.internal.mlkit_common.RFQ3AA8
    public final int zza(Object[] objArr, int i10) {
        System.arraycopy(this.zzb, 0, objArr, 0, this.zzc);
        return this.zzc;
    }

    @Override // com.google.android.gms.internal.mlkit_common.RFQ3AA8
    public final int zzb() {
        return this.zzc;
    }

    @Override // com.google.android.gms.internal.mlkit_common.RFQ3AA8
    public final int zzc() {
        return 0;
    }

    @Override // com.google.android.gms.internal.mlkit_common.RFQ3AA8
    public final Object[] zze() {
        return this.zzb;
    }
}
