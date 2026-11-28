package com.google.android.gms.internal.mlkit_vision_barcode_bundled;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class Ln4GY extends MkXy0K3 implements TEyEX {
    private static final Ln4GY zzb;
    private int zzd;
    private String zze = "";
    private int zzf = 1;
    private boolean zzg;
    private int zzh;

    static {
        Ln4GY ln4GY = new Ln4GY();
        zzb = ln4GY;
        MkXy0K3.eTQUrp(Ln4GY.class, ln4GY);
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.MkXy0K3
    public final Object z3luKc(int i10, Object obj, Object obj2) {
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            return MkXy0K3.c1pvtY(zzb, "\u0001\u0004\u0000\u0001\u0001\u0004\u0004\u0000\u0000\u0000\u0001ဈ\u0000\u0002᠌\u0001\u0003ဇ\u0002\u0004င\u0003", new Object[]{"zzd", "zze", "zzf", EqoNERY.eszJ2B0a, "zzg", "zzh"});
        }
        if (i11 == 3) {
            return new Ln4GY();
        }
        JjvEnYw jjvEnYw = null;
        if (i11 == 4) {
            return new Y1YjOjK6(jjvEnYw);
        }
        if (i11 != 5) {
            return null;
        }
        return zzb;
    }
}
