package com.google.android.gms.internal.mlkit_vision_barcode_bundled;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class NZ3tK extends MkXy0K3 implements TEyEX {
    private static final NZ3tK zzb;
    private int zzd;
    private AAnYcst zze;

    static {
        NZ3tK nZ3tK = new NZ3tK();
        zzb = nZ3tK;
        MkXy0K3.eTQUrp(NZ3tK.class, nZ3tK);
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.MkXy0K3
    public final Object z3luKc(int i10, Object obj, Object obj2) {
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            return MkXy0K3.c1pvtY(zzb, "\u0001\u0001\u0000\u0001\u000f\u000f\u0001\u0000\u0000\u0000\u000fဉ\u0000", new Object[]{"zzd", "zze"});
        }
        if (i11 == 3) {
            return new NZ3tK();
        }
        Z0E0Z z0e0z = null;
        if (i11 == 4) {
            return new HhNhs(z0e0z);
        }
        if (i11 != 5) {
            return null;
        }
        return zzb;
    }
}
