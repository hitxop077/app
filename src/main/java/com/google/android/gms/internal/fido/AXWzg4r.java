package com.google.android.gms.internal.fido;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class AXWzg4r extends Gyx10a {
    static final Gyx10a zza = new AXWzg4r(new Object[0], 0);
    final transient Object[] zzb;
    private final transient int zzc;

    public AXWzg4r(Object[] objArr, int i10) {
        this.zzb = objArr;
        this.zzc = i10;
    }

    @Override // java.util.List
    public final Object get(int i10) {
        JQAVH.eszJ2B0a(i10, this.zzc, "index");
        Object obj = this.zzb[i10];
        obj.getClass();
        return obj;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.zzc;
    }

    @Override // com.google.android.gms.internal.fido.Gyx10a, com.google.android.gms.internal.fido.SFMiYa
    public final int zza(Object[] objArr, int i10) {
        System.arraycopy(this.zzb, 0, objArr, 0, this.zzc);
        return this.zzc;
    }

    @Override // com.google.android.gms.internal.fido.SFMiYa
    public final int zzb() {
        return this.zzc;
    }

    @Override // com.google.android.gms.internal.fido.SFMiYa
    public final int zzc() {
        return 0;
    }

    @Override // com.google.android.gms.internal.fido.SFMiYa
    public final Object[] zze() {
        return this.zzb;
    }
}
