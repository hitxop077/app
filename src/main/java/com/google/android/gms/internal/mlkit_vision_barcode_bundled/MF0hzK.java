package com.google.android.gms.internal.mlkit_vision_barcode_bundled;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class MF0hzK extends MkXy0K3 implements TEyEX {
    private static final MF0hzK zzb;
    private int zzd;
    private int zze;
    private int zzf;
    private int zzg;
    private int zzh = 2;

    static {
        MF0hzK mF0hzK = new MF0hzK();
        zzb = mF0hzK;
        MkXy0K3.eTQUrp(MF0hzK.class, mF0hzK);
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.MkXy0K3
    public final Object z3luKc(int i10, Object obj, Object obj2) {
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            return MkXy0K3.c1pvtY(zzb, "\u0001\u0004\u0000\u0001\u0001\u0004\u0004\u0000\u0000\u0000\u0001᠌\u0000\u0002င\u0001\u0003င\u0002\u0004င\u0003", new Object[]{"zzd", "zze", WNxFDvX.eszJ2B0a, "zzf", "zzg", "zzh"});
        }
        if (i11 == 3) {
            return new MF0hzK();
        }
        JjvEnYw jjvEnYw = null;
        if (i11 == 4) {
            return new PmBelf(jjvEnYw);
        }
        if (i11 != 5) {
            return null;
        }
        return zzb;
    }
}
