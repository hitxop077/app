package com.google.android.gms.internal.mlkit_vision_barcode_bundled;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class JH85XRg6 extends MkXy0K3 implements TEyEX {
    private static final JH85XRg6 zzb;
    private int zzd;
    private String zze = "";
    private OSWQdga zzf;

    static {
        JH85XRg6 jH85XRg6 = new JH85XRg6();
        zzb = jH85XRg6;
        MkXy0K3.eTQUrp(JH85XRg6.class, jH85XRg6);
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.MkXy0K3
    public final Object z3luKc(int i10, Object obj, Object obj2) {
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            return MkXy0K3.c1pvtY(zzb, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001ဈ\u0000\u0002ဉ\u0001", new Object[]{"zzd", "zze", "zzf"});
        }
        if (i11 == 3) {
            return new JH85XRg6();
        }
        JjvEnYw jjvEnYw = null;
        if (i11 == 4) {
            return new XLs0bX(jjvEnYw);
        }
        if (i11 != 5) {
            return null;
        }
        return zzb;
    }
}
