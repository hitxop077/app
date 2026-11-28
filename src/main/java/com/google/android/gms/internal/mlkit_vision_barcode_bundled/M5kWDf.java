package com.google.android.gms.internal.mlkit_vision_barcode_bundled;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class M5kWDf extends MkXy0K3 implements TEyEX {
    private static final M5kWDf zzb;
    private int zzd;
    private int zze;

    static {
        M5kWDf m5kWDf = new M5kWDf();
        zzb = m5kWDf;
        MkXy0K3.eTQUrp(M5kWDf.class, m5kWDf);
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.MkXy0K3
    public final Object z3luKc(int i10, Object obj, Object obj2) {
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            return MkXy0K3.c1pvtY(zzb, "\u0001\u0001\u0000\u0001\u0001\u0001\u0001\u0000\u0000\u0000\u0001င\u0000", new Object[]{"zzd", "zze"});
        }
        if (i11 == 3) {
            return new M5kWDf();
        }
        JjvEnYw jjvEnYw = null;
        if (i11 == 4) {
            return new WKileomV(jjvEnYw);
        }
        if (i11 != 5) {
            return null;
        }
        return zzb;
    }
}
