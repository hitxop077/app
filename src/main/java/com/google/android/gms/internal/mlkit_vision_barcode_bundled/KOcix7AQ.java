package com.google.android.gms.internal.mlkit_vision_barcode_bundled;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class KOcix7AQ extends MkXy0K3 implements TEyEX {
    private static final KOcix7AQ zzb;
    private int zzd;
    private int zze;
    private int zzf;
    private String zzg = "";

    static {
        KOcix7AQ kOcix7AQ = new KOcix7AQ();
        zzb = kOcix7AQ;
        MkXy0K3.eTQUrp(KOcix7AQ.class, kOcix7AQ);
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.MkXy0K3
    public final Object z3luKc(int i10, Object obj, Object obj2) {
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            return MkXy0K3.c1pvtY(zzb, "\u0001\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0000\u0000\u0001င\u0000\u0002᠌\u0001\u0003ဈ\u0002", new Object[]{"zzd", "zze", "zzf", BdD6v.eszJ2B0a, "zzg"});
        }
        if (i11 == 3) {
            return new KOcix7AQ();
        }
        JjvEnYw jjvEnYw = null;
        if (i11 == 4) {
            return new IoNC2g6m(jjvEnYw);
        }
        if (i11 != 5) {
            return null;
        }
        return zzb;
    }
}
