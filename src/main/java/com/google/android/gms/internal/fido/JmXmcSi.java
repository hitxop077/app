package com.google.android.gms.internal.fido;

import java.util.Iterator;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class JmXmcSi extends NUIvmoc {
    static final JmXmcSi zza;
    private static final Object[] zzd;
    final transient Object[] zzb;
    final transient Object[] zzc;
    private final transient int zze;
    private final transient int zzf;
    private final transient int zzg;

    static {
        Object[] objArr = new Object[0];
        zzd = objArr;
        zza = new JmXmcSi(objArr, 0, objArr, 0, 0);
    }

    public JmXmcSi(Object[] objArr, int i10, Object[] objArr2, int i11, int i12) {
        this.zzb = objArr;
        this.zze = i10;
        this.zzc = objArr2;
        this.zzf = i11;
        this.zzg = i12;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean contains(Object obj) {
        Object[] objArr = this.zzc;
        if (obj == null || objArr.length == 0) {
            return false;
        }
        int iEszJ2B0a = VVpVRy.eszJ2B0a(obj.hashCode());
        while (true) {
            int i10 = iEszJ2B0a & this.zzf;
            Object obj2 = objArr[i10];
            if (obj2 == null) {
                return false;
            }
            if (obj2.equals(obj)) {
                return true;
            }
            iEszJ2B0a = i10 + 1;
        }
    }

    @Override // com.google.android.gms.internal.fido.NUIvmoc, java.util.Collection, java.util.Set
    public final int hashCode() {
        return this.zze;
    }

    @Override // com.google.android.gms.internal.fido.NUIvmoc, com.google.android.gms.internal.fido.SFMiYa, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.List
    public final /* synthetic */ Iterator iterator() {
        return zzg().listIterator(0);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        return this.zzg;
    }

    @Override // com.google.android.gms.internal.fido.SFMiYa
    public final int zza(Object[] objArr, int i10) {
        System.arraycopy(this.zzb, 0, objArr, 0, this.zzg);
        return this.zzg;
    }

    @Override // com.google.android.gms.internal.fido.SFMiYa
    public final int zzb() {
        return this.zzg;
    }

    @Override // com.google.android.gms.internal.fido.SFMiYa
    public final int zzc() {
        return 0;
    }

    @Override // com.google.android.gms.internal.fido.NUIvmoc, com.google.android.gms.internal.fido.SFMiYa
    /* JADX INFO: renamed from: zzd */
    public final XR9Xco iterator() {
        return zzg().listIterator(0);
    }

    @Override // com.google.android.gms.internal.fido.SFMiYa
    public final Object[] zze() {
        return this.zzb;
    }

    @Override // com.google.android.gms.internal.fido.NUIvmoc
    public final Gyx10a zzh() {
        return Gyx10a.zzg(this.zzb, this.zzg);
    }

    @Override // com.google.android.gms.internal.fido.NUIvmoc
    public final boolean zzj() {
        return true;
    }
}
