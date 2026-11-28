package com.google.android.gms.internal.mlkit_vision_barcode;

import java.util.Objects;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class CadWAic extends Ctz0A {
    final transient Object[] zza;

    private CadWAic(Object obj, Object[] objArr, int i10) {
        this.zza = objArr;
    }

    public static CadWAic zzg(int i10, Object[] objArr, FjjWA4N fjjWA4N) {
        Object obj = objArr[0];
        Objects.requireNonNull(obj);
        Object obj2 = objArr[1];
        Objects.requireNonNull(obj2);
        ZQB7k.aXYSYCVY(obj, obj2);
        return new CadWAic(null, objArr, 1);
    }

    /* JADX WARN: Code duplicated, block: B:4:0x0003  */
    @Override // com.google.android.gms.internal.mlkit_vision_barcode.Ctz0A, java.util.Map
    public final Object get(Object obj) {
        Object obj2;
        if (obj == null) {
            obj2 = null;
        } else {
            Object[] objArr = this.zza;
            Object obj3 = objArr[0];
            Objects.requireNonNull(obj3);
            if (obj3.equals(obj)) {
                obj2 = objArr[1];
                Objects.requireNonNull(obj2);
            } else {
                obj2 = null;
            }
        }
        if (obj2 == null) {
            return null;
        }
        return obj2;
    }

    @Override // java.util.Map
    public final int size() {
        return 1;
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode.Ctz0A
    public final ROakya zza() {
        return new F2eIDhA8(this.zza, 1, 1);
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode.Ctz0A
    public final OhhnIqrf zzd() {
        return new MNBnd(this, this.zza, 0, 1);
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode.Ctz0A
    public final OhhnIqrf zze() {
        return new XaeRKn(this, new F2eIDhA8(this.zza, 0, 1));
    }
}
