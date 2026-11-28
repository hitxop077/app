package com.google.android.gms.internal.mlkit_vision_barcode_bundled;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class VvllXs extends MkXy0K3 implements TEyEX {
    private static final VvllXs zzb;
    private int zzd;
    private String zze = "";
    private long zzf;
    private long zzg;
    private long zzh;

    static {
        VvllXs vvllXs = new VvllXs();
        zzb = vvllXs;
        MkXy0K3.eTQUrp(VvllXs.class, vvllXs);
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.MkXy0K3
    public final Object z3luKc(int i10, Object obj, Object obj2) {
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            return MkXy0K3.c1pvtY(zzb, "\u0001\u0004\u0000\u0001\u0001\u0004\u0004\u0000\u0000\u0000\u0001ဈ\u0000\u0002ဂ\u0001\u0003ဂ\u0002\u0004ဂ\u0003", new Object[]{"zzd", "zze", "zzf", "zzg", "zzh"});
        }
        if (i11 == 3) {
            return new VvllXs();
        }
        JjvEnYw jjvEnYw = null;
        if (i11 == 4) {
            return new HjFhl(jjvEnYw);
        }
        if (i11 != 5) {
            return null;
        }
        return zzb;
    }
}
