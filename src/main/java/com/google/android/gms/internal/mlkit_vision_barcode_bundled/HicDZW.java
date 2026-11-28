package com.google.android.gms.internal.mlkit_vision_barcode_bundled;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class HicDZW extends MkXy0K3 implements TEyEX {
    private static final HicDZW zzb;
    private int zzd;
    private NZ3tK zzj;
    private QZbqw9bE zzk;
    private byte zzl = 2;
    private String zze = "";
    private String zzf = "";
    private OTtpwH zzg = MkXy0K3.oyaOvpOs();
    private String zzh = "";
    private String zzi = "";

    static {
        HicDZW hicDZW = new HicDZW();
        zzb = hicDZW;
        MkXy0K3.eTQUrp(HicDZW.class, hicDZW);
        MkXy0K3.zPJpxWz(QZbqw9bE.d3penA(), hicDZW, hicDZW, null, 308676116, IY86dI.zzk, HicDZW.class);
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.MkXy0K3
    public final Object z3luKc(int i10, Object obj, Object obj2) {
        int i11 = i10 - 1;
        if (i11 == 0) {
            return Byte.valueOf(this.zzl);
        }
        if (i11 == 2) {
            return MkXy0K3.c1pvtY(zzb, "\u0001\u0007\u0000\u0001\u0001Ǵ\u0007\u0000\u0001\u0002\u0001ᔈ\u0000\u0002ဈ\u0001\u0003ࠞ\u0005ဈ\u0002\u0006ဈ\u0003\u000fᐉ\u0005Ǵဉ\u0004", new Object[]{"zzd", "zze", "zzf", "zzg", GU39Hcg.eszJ2B0a, "zzh", "zzi", "zzk", "zzj"});
        }
        if (i11 == 3) {
            return new HicDZW();
        }
        XbU7b xbU7b = null;
        if (i11 == 4) {
            return new W7Cnq5(xbU7b);
        }
        if (i11 == 5) {
            return zzb;
        }
        this.zzl = obj == null ? (byte) 0 : (byte) 1;
        return null;
    }
}
