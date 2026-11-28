package com.google.android.gms.internal.mlkit_vision_barcode_bundled;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class YPuLKyXn extends MkXy0K3 implements TEyEX {
    private static final YPuLKyXn zzb;
    private int zzd;
    private QeEV5ji zze = MkXy0K3.n84TFkA9();
    private String zzf = "";

    static {
        YPuLKyXn yPuLKyXn = new YPuLKyXn();
        zzb = yPuLKyXn;
        MkXy0K3.eTQUrp(YPuLKyXn.class, yPuLKyXn);
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.MkXy0K3
    public final Object z3luKc(int i10, Object obj, Object obj2) {
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            return MkXy0K3.c1pvtY(zzb, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0001\u0000\u0001\u001a\u0002ဈ\u0000", new Object[]{"zzd", "zze", "zzf"});
        }
        if (i11 == 3) {
            return new YPuLKyXn();
        }
        U8IuGi0 u8IuGi0 = null;
        if (i11 == 4) {
            return new MoZI6DVe(u8IuGi0);
        }
        if (i11 != 5) {
            return null;
        }
        return zzb;
    }
}
