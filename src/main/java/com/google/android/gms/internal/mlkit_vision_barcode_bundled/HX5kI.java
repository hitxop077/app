package com.google.android.gms.internal.mlkit_vision_barcode_bundled;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class HX5kI extends MkXy0K3 implements TEyEX {
    private static final HX5kI zzb;
    private int zzd;
    private int zzg;
    private QFe8e zzh;
    private UyXz6Ev zzi;
    private QZbqw9bE zzj;
    private int zzk;
    private byte zzm = 2;
    private int zze = 17;
    private QeEV5ji zzf = MkXy0K3.n84TFkA9();
    private QeEV5ji zzl = MkXy0K3.n84TFkA9();

    static {
        HX5kI hX5kI = new HX5kI();
        zzb = hX5kI;
        MkXy0K3.eTQUrp(HX5kI.class, hX5kI);
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.MkXy0K3
    public final Object z3luKc(int i10, Object obj, Object obj2) {
        int i11 = i10 - 1;
        if (i11 == 0) {
            return Byte.valueOf(this.zzm);
        }
        if (i11 == 2) {
            return MkXy0K3.c1pvtY(zzb, "\u0001\b\u0000\u0001\u0001\u000f\b\u0000\u0002\u0004\u0001᠌\u0000\u0003Л\u0004င\u0001\u0005ᐉ\u0002\u0006ᐉ\u0003\u0007င\u0005\b\u001b\u000fᐉ\u0004", new Object[]{"zzd", "zze", C5n1dZn.eszJ2B0a, "zzf", HicDZW.class, "zzg", "zzh", "zzi", "zzk", "zzl", Bv3FS.class, "zzj"});
        }
        if (i11 == 3) {
            return new HX5kI();
        }
        XHtY1tQ xHtY1tQ = null;
        if (i11 == 4) {
            return new T7aDR(xHtY1tQ);
        }
        if (i11 == 5) {
            return zzb;
        }
        this.zzm = obj == null ? (byte) 0 : (byte) 1;
        return null;
    }
}
