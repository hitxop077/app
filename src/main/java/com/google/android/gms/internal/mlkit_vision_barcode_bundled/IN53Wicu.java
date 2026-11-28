package com.google.android.gms.internal.mlkit_vision_barcode_bundled;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class IN53Wicu extends MkXy0K3 implements TEyEX {
    private static final IN53Wicu zzb;
    private int zzd;
    private String zze = "";
    private String zzf = "";

    static {
        IN53Wicu iN53Wicu = new IN53Wicu();
        zzb = iN53Wicu;
        MkXy0K3.eTQUrp(IN53Wicu.class, iN53Wicu);
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.MkXy0K3
    public final Object z3luKc(int i10, Object obj, Object obj2) {
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            return MkXy0K3.c1pvtY(zzb, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001ဈ\u0000\u0002ဈ\u0001", new Object[]{"zzd", "zze", "zzf"});
        }
        if (i11 == 3) {
            return new IN53Wicu();
        }
        JjvEnYw jjvEnYw = null;
        if (i11 == 4) {
            return new VxC6IxVA(jjvEnYw);
        }
        if (i11 != 5) {
            return null;
        }
        return zzb;
    }
}
