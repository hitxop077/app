package com.google.android.gms.internal.mlkit_vision_barcode_bundled;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class GAJbYy extends MkXy0K3 implements TEyEX {
    private static final GAJbYy zzb;
    private int zzd;
    private QZbqw9bE zzi;
    private GAJbYy zzj;
    private NZ3tK zzk;
    private byte zzl = 2;
    private String zze = "";
    private QeEV5ji zzf = MkXy0K3.n84TFkA9();
    private QeEV5ji zzg = MkXy0K3.n84TFkA9();
    private QeEV5ji zzh = MkXy0K3.n84TFkA9();

    static {
        GAJbYy gAJbYy = new GAJbYy();
        zzb = gAJbYy;
        MkXy0K3.eTQUrp(GAJbYy.class, gAJbYy);
        MkXy0K3.zPJpxWz(QZbqw9bE.d3penA(), gAJbYy, gAJbYy, null, 12208774, IY86dI.zzk, GAJbYy.class);
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.MkXy0K3
    public final Object z3luKc(int i10, Object obj, Object obj2) {
        int i11 = i10 - 1;
        if (i11 == 0) {
            return Byte.valueOf(this.zzl);
        }
        if (i11 == 2) {
            return MkXy0K3.c1pvtY(zzb, "\u0001\u0007\u0000\u0001\u0002Ǵ\u0007\u0000\u0003\u0004\u0002Л\u0005Л\u0006\u001b\bᐉ\u0001\nဈ\u0000\u000bᐉ\u0002Ǵဉ\u0003", new Object[]{"zzd", "zzf", HX5kI.class, "zzh", HX5kI.class, "zzg", YPuLKyXn.class, "zzi", "zze", "zzj", "zzk"});
        }
        if (i11 == 3) {
            return new GAJbYy();
        }
        D4KLUvX d4KLUvX = null;
        if (i11 == 4) {
            return new EfnyevO(d4KLUvX);
        }
        if (i11 == 5) {
            return zzb;
        }
        this.zzl = obj == null ? (byte) 0 : (byte) 1;
        return null;
    }
}
