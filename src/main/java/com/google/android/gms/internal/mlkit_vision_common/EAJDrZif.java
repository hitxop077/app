package com.google.android.gms.internal.mlkit_vision_common;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class EAJDrZif extends OCAzv {
    static final OCAzv zza = new EAJDrZif(null, new Object[0], 0);
    final transient Object[] zzb;
    private final transient int zzc;

    private EAJDrZif(Object obj, Object[] objArr, int i10) {
        this.zzb = objArr;
        this.zzc = i10;
    }

    public static EAJDrZif zzg(int i10, Object[] objArr, SX9p2j7 sX9p2j7) {
        Object obj = objArr[0];
        obj.getClass();
        Object obj2 = objArr[1];
        obj2.getClass();
        M5kWDf.eszJ2B0a(obj, obj2);
        return new EAJDrZif(null, objArr, 1);
    }

    /* JADX WARN: Code duplicated, block: B:4:0x0007  */
    @Override // com.google.android.gms.internal.mlkit_vision_common.OCAzv, java.util.Map
    public final Object get(Object obj) {
        Object obj2;
        Object[] objArr = this.zzb;
        int i10 = this.zzc;
        if (obj != null && i10 == 1) {
            Object obj3 = objArr[0];
            obj3.getClass();
            if (obj3.equals(obj)) {
                obj2 = objArr[1];
                obj2.getClass();
            } else {
                obj2 = null;
            }
        } else {
            obj2 = null;
        }
        if (obj2 == null) {
            return null;
        }
        return obj2;
    }

    @Override // java.util.Map
    public final int size() {
        return this.zzc;
    }

    @Override // com.google.android.gms.internal.mlkit_vision_common.OCAzv
    public final D49PXsbM zza() {
        return new Q578wLb(this.zzb, 1, this.zzc);
    }

    @Override // com.google.android.gms.internal.mlkit_vision_common.OCAzv
    public final JM2ea8B zzd() {
        return new ZEKVV(this, this.zzb, 0, this.zzc);
    }

    @Override // com.google.android.gms.internal.mlkit_vision_common.OCAzv
    public final JM2ea8B zze() {
        return new W9gcuLk(this, new Q578wLb(this.zzb, 0, this.zzc));
    }
}
