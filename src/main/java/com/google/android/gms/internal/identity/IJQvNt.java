package com.google.android.gms.internal.identity;

import java.util.Objects;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class IJQvNt extends CuakH3s9 {
    static final CuakH3s9 zza = new IJQvNt(new Object[0], 0);
    final transient Object[] zzb;
    private final transient int zzc;

    public IJQvNt(Object[] objArr, int i10) {
        this.zzb = objArr;
        this.zzc = i10;
    }

    @Override // java.util.List
    public final Object get(int i10) {
        ZnYtB8l.eLbhX59K(i10, this.zzc, "index");
        Object obj = this.zzb[i10];
        Objects.requireNonNull(obj);
        return obj;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.zzc;
    }

    @Override // com.google.android.gms.internal.identity.Db8eU7XV
    public final Object[] zzb() {
        return this.zzb;
    }

    @Override // com.google.android.gms.internal.identity.Db8eU7XV
    public final int zzc() {
        return 0;
    }

    @Override // com.google.android.gms.internal.identity.Db8eU7XV
    public final int zzd() {
        return this.zzc;
    }

    @Override // com.google.android.gms.internal.identity.Db8eU7XV
    public final boolean zzf() {
        return false;
    }

    @Override // com.google.android.gms.internal.identity.CuakH3s9, com.google.android.gms.internal.identity.Db8eU7XV
    public final int zzg(Object[] objArr, int i10) {
        System.arraycopy(this.zzb, 0, objArr, 0, this.zzc);
        return this.zzc;
    }
}
