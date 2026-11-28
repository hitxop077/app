package com.google.android.gms.internal.mlkit_vision_barcode_bundled;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class AAnYcst extends MkXy0K3 implements TEyEX {
    private static final AAnYcst zzb;
    private int zzd;
    private N1vNRFSd zze;
    private boolean zzf;

    static {
        AAnYcst aAnYcst = new AAnYcst();
        zzb = aAnYcst;
        MkXy0K3.eTQUrp(AAnYcst.class, aAnYcst);
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.MkXy0K3
    public final Object z3luKc(int i10, Object obj, Object obj2) {
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            return MkXy0K3.c1pvtY(zzb, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001ဉ\u0000\u0002ဇ\u0001", new Object[]{"zzd", "zze", "zzf"});
        }
        if (i11 == 3) {
            return new AAnYcst();
        }
        FUFQHvXg fUFQHvXg = null;
        if (i11 == 4) {
            return new AZpXlk8(fUFQHvXg);
        }
        if (i11 != 5) {
            return null;
        }
        return zzb;
    }
}
