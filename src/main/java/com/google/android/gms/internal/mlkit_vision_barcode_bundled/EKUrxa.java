package com.google.android.gms.internal.mlkit_vision_barcode_bundled;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class EKUrxa extends MkXy0K3 implements TEyEX {
    private static final EKUrxa zzb;
    private int zzd;
    private int zze;
    private int zzf = 100;
    private int zzg;

    static {
        EKUrxa eKUrxa = new EKUrxa();
        zzb = eKUrxa;
        MkXy0K3.eTQUrp(EKUrxa.class, eKUrxa);
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.MkXy0K3
    public final Object z3luKc(int i10, Object obj, Object obj2) {
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            return MkXy0K3.c1pvtY(zzb, "\u0001\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0000\u0000\u0001᠌\u0000\u0002င\u0001\u0003င\u0002", new Object[]{"zzd", "zze", BlcPEwBI.eszJ2B0a, "zzf", "zzg"});
        }
        if (i11 == 3) {
            return new EKUrxa();
        }
        JjvEnYw jjvEnYw = null;
        if (i11 == 4) {
            return new QxefRTf2(jjvEnYw);
        }
        if (i11 != 5) {
            return null;
        }
        return zzb;
    }
}
