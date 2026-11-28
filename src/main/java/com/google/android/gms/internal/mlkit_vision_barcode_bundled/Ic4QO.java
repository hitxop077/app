package com.google.android.gms.internal.mlkit_vision_barcode_bundled;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class Ic4QO extends MkXy0K3 implements TEyEX {
    private static final Ic4QO zzb;
    private int zzd;
    private int zze = -1;

    static {
        Ic4QO ic4QO = new Ic4QO();
        zzb = ic4QO;
        MkXy0K3.eTQUrp(Ic4QO.class, ic4QO);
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
            return new Ic4QO();
        }
        JjvEnYw jjvEnYw = null;
        if (i11 == 4) {
            return new RVhqXS(jjvEnYw);
        }
        if (i11 != 5) {
            return null;
        }
        return zzb;
    }
}
