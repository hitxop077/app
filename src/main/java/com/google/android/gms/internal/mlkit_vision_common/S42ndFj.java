package com.google.android.gms.internal.mlkit_vision_common;

import java.util.AbstractMap;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class S42ndFj extends VGS72NY {
    final /* synthetic */ ZEKVV zza;

    public S42ndFj(ZEKVV zekvv) {
        this.zza = zekvv;
    }

    @Override // java.util.List
    public final /* bridge */ /* synthetic */ Object get(int i10) {
        WEiZIW.eszJ2B0a(i10, this.zza.zzc, "index");
        ZEKVV zekvv = this.zza;
        int i11 = i10 + i10;
        Object obj = zekvv.zzb[i11];
        obj.getClass();
        Object obj2 = zekvv.zzb[i11 + 1];
        obj2.getClass();
        return new AbstractMap.SimpleImmutableEntry(obj, obj2);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.zza.zzc;
    }
}
