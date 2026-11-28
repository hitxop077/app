package com.google.android.gms.internal.mlkit_vision_barcode_bundled;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class FsJiNjAN extends MkXy0K3 implements TEyEX {
    private static final FsJiNjAN zzb;
    private int zzd;
    private String zze = "";
    private String zzf = "";
    private String zzg = "";
    private String zzh = "";
    private String zzi = "";
    private String zzj = "";
    private String zzk = "";

    static {
        FsJiNjAN fsJiNjAN = new FsJiNjAN();
        zzb = fsJiNjAN;
        MkXy0K3.eTQUrp(FsJiNjAN.class, fsJiNjAN);
    }

    public static FsJiNjAN ceTXybVl() {
        return zzb;
    }

    public final String aNB31q() {
        return this.zzf;
    }

    public final String d3penA() {
        return this.zzh;
    }

    public final String f4bPf() {
        return this.zze;
    }

    public final String fIz14cTt() {
        return this.zzk;
    }

    public final String myMyVU() {
        return this.zzj;
    }

    public final String sgXstV() {
        return this.zzi;
    }

    public final String ydGaB1bU() {
        return this.zzg;
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.MkXy0K3
    public final Object z3luKc(int i10, Object obj, Object obj2) {
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            return MkXy0K3.c1pvtY(zzb, "\u0001\u0007\u0000\u0001\u0001\u0007\u0007\u0000\u0000\u0000\u0001ဈ\u0000\u0002ဈ\u0001\u0003ဈ\u0002\u0004ဈ\u0003\u0005ဈ\u0004\u0006ဈ\u0005\u0007ဈ\u0006", new Object[]{"zzd", "zze", "zzf", "zzg", "zzh", "zzi", "zzj", "zzk"});
        }
        if (i11 == 3) {
            return new FsJiNjAN();
        }
        UvR31Td uvR31Td = null;
        if (i11 == 4) {
            return new BgOcqi(uvR31Td);
        }
        if (i11 != 5) {
            return null;
        }
        return zzb;
    }
}
