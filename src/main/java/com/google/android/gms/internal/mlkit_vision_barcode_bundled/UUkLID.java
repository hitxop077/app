package com.google.android.gms.internal.mlkit_vision_barcode_bundled;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class UUkLID extends MkXy0K3 implements TEyEX {
    private static final UUkLID zzb;
    private int zzd;
    private boolean zzf;
    private int zzg;
    private boolean zzj;
    private int zzm;
    private int zzn;
    private boolean zzo;
    private int zze = -1;
    private CPitRVD zzh = CPitRVD.zzb;
    private String zzi = "";
    private boolean zzk = true;
    private boolean zzl = true;

    static {
        UUkLID uUkLID = new UUkLID();
        zzb = uUkLID;
        MkXy0K3.eTQUrp(UUkLID.class, uUkLID);
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.MkXy0K3
    public final Object z3luKc(int i10, Object obj, Object obj2) {
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            Sk4GIh sk4GIh = AJaMBK.eszJ2B0a;
            Sk4GIh sk4GIh2 = IstGFG.eszJ2B0a;
            return MkXy0K3.c1pvtY(zzb, "\u0001\u000b\u0000\u0001\u0001\u000b\u000b\u0000\u0000\u0000\u0001င\u0000\u0002ဇ\u0001\u0003᠌\u0002\u0004ည\u0003\u0005ဈ\u0004\u0006ဇ\u0005\u0007ဇ\u0006\bဇ\u0007\t᠌\b\n᠌\t\u000bဇ\n", new Object[]{"zzd", "zze", "zzf", "zzg", sk4GIh, "zzh", "zzi", "zzj", "zzk", "zzl", "zzm", sk4GIh2, "zzn", sk4GIh2, "zzo"});
        }
        if (i11 == 3) {
            return new UUkLID();
        }
        JjvEnYw jjvEnYw = null;
        if (i11 == 4) {
            return new IulfvIP(jjvEnYw);
        }
        if (i11 != 5) {
            return null;
        }
        return zzb;
    }
}
