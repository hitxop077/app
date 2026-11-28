package com.google.android.gms.internal.common;

import java.util.List;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class W7Cnq5 extends HicDZW {
    private final transient HicDZW zza;

    public W7Cnq5(HicDZW hicDZW) {
        this.zza = hicDZW;
    }

    private final int zzs(int i10) {
        return (this.zza.size() - 1) - i10;
    }

    @Override // com.google.android.gms.internal.common.HicDZW, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean contains(Object obj) {
        return this.zza.contains(obj);
    }

    @Override // java.util.List
    public final Object get(int i10) {
        HicDZW hicDZW = this.zza;
        O5Z56VT6.aXYSYCVY(i10, hicDZW.size(), "index");
        return hicDZW.get(zzs(i10));
    }

    @Override // com.google.android.gms.internal.common.HicDZW, java.util.List
    public final int indexOf(Object obj) {
        int iLastIndexOf = this.zza.lastIndexOf(obj);
        if (iLastIndexOf >= 0) {
            return zzs(iLastIndexOf);
        }
        return -1;
    }

    @Override // com.google.android.gms.internal.common.HicDZW, java.util.List
    public final int lastIndexOf(Object obj) {
        int iIndexOf = this.zza.indexOf(obj);
        if (iIndexOf >= 0) {
            return zzs(iIndexOf);
        }
        return -1;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.zza.size();
    }

    @Override // com.google.android.gms.internal.common.HicDZW, java.util.List
    public final /* bridge */ /* synthetic */ List subList(int i10, int i11) {
        return subList(i10, i11);
    }

    @Override // com.google.android.gms.internal.common.LNd998w
    public final boolean zzf() {
        return this.zza.zzf();
    }

    @Override // com.google.android.gms.internal.common.HicDZW
    public final HicDZW zzh() {
        return this.zza;
    }

    @Override // com.google.android.gms.internal.common.HicDZW
    /* JADX INFO: renamed from: zzi */
    public final HicDZW subList(int i10, int i11) {
        HicDZW hicDZW = this.zza;
        O5Z56VT6.zDWsfFRp(i10, i11, hicDZW.size());
        return hicDZW.subList(hicDZW.size() - i11, hicDZW.size() - i10).zzh();
    }
}
