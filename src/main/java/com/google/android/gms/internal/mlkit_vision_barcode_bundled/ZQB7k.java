package com.google.android.gms.internal.mlkit_vision_barcode_bundled;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class ZQB7k extends MkXy0K3 implements TEyEX {
    private static final ZQB7k zzb;
    private int zzd;
    private int zze;
    private String zzf = "";

    static {
        ZQB7k zQB7k = new ZQB7k();
        zzb = zQB7k;
        MkXy0K3.eTQUrp(ZQB7k.class, zQB7k);
    }

    public static ZQB7k ceTXybVl() {
        return zzb;
    }

    public final String d3penA() {
        return this.zzf;
    }

    public final int f4bPf() {
        int iEszJ2B0a = ZTkvew3.eszJ2B0a(this.zze);
        if (iEszJ2B0a == 0) {
            return 1;
        }
        return iEszJ2B0a;
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.MkXy0K3
    public final Object z3luKc(int i10, Object obj, Object obj2) {
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            return MkXy0K3.c1pvtY(zzb, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001᠌\u0000\u0002ဈ\u0001", new Object[]{"zzd", "zze", ECK8f.eszJ2B0a, "zzf"});
        }
        if (i11 == 3) {
            return new ZQB7k();
        }
        UvR31Td uvR31Td = null;
        if (i11 == 4) {
            return new Kuh1mAB7(uvR31Td);
        }
        if (i11 != 5) {
            return null;
        }
        return zzb;
    }
}
