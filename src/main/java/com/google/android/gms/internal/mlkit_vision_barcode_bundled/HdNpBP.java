package com.google.android.gms.internal.mlkit_vision_barcode_bundled;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class HdNpBP extends MkXy0K3 implements TEyEX {
    private static final HdNpBP zzb;
    private int zzd;
    private QeEV5ji zze = MkXy0K3.n84TFkA9();
    private VvllXs zzf;
    private Kzoay5 zzg;

    static {
        HdNpBP hdNpBP = new HdNpBP();
        zzb = hdNpBP;
        MkXy0K3.eTQUrp(HdNpBP.class, hdNpBP);
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.MkXy0K3
    public final Object z3luKc(int i10, Object obj, Object obj2) {
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            return MkXy0K3.c1pvtY(zzb, "\u0001\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0001\u0000\u0001\u001b\u0002ဉ\u0000\u0003ဉ\u0001", new Object[]{"zzd", "zze", UpCEL.class, "zzf", "zzg"});
        }
        if (i11 == 3) {
            return new HdNpBP();
        }
        JjvEnYw jjvEnYw = null;
        if (i11 == 4) {
            return new PiBgHC(jjvEnYw);
        }
        if (i11 != 5) {
            return null;
        }
        return zzb;
    }
}
