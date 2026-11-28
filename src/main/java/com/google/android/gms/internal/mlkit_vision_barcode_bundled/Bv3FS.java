package com.google.android.gms.internal.mlkit_vision_barcode_bundled;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class Bv3FS extends MkXy0K3 implements TEyEX {
    private static final Bv3FS zzb;
    private int zzd;
    private String zze = "";
    private String zzf = "";
    private String zzg = "";

    static {
        Bv3FS bv3FS = new Bv3FS();
        zzb = bv3FS;
        MkXy0K3.eTQUrp(Bv3FS.class, bv3FS);
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.MkXy0K3
    public final Object z3luKc(int i10, Object obj, Object obj2) {
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            return MkXy0K3.c1pvtY(zzb, "\u0001\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0000\u0000\u0001ဈ\u0000\u0002ဈ\u0001\u0003ဈ\u0002", new Object[]{"zzd", "zze", "zzf", "zzg"});
        }
        if (i11 == 3) {
            return new Bv3FS();
        }
        JQAVH jqavh = null;
        if (i11 == 4) {
            return new Lx1jI(jqavh);
        }
        if (i11 != 5) {
            return null;
        }
        return zzb;
    }
}
