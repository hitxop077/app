package com.google.android.gms.internal.mlkit_vision_barcode_bundled;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class UyXz6Ev extends MkXy0K3 implements TEyEX {
    private static final UyXz6Ev zzb;
    private int zzd;
    private QZbqw9bE zzj;
    private byte zzk = 2;
    private OTtpwH zze = MkXy0K3.oyaOvpOs();
    private UhFXwfhx zzf = MkXy0K3.yxejkub();
    private boolean zzg = true;
    private String zzh = "";
    private String zzi = "";

    static {
        UyXz6Ev uyXz6Ev = new UyXz6Ev();
        zzb = uyXz6Ev;
        MkXy0K3.eTQUrp(UyXz6Ev.class, uyXz6Ev);
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.MkXy0K3
    public final Object z3luKc(int i10, Object obj, Object obj2) {
        int i11 = i10 - 1;
        if (i11 == 0) {
            return Byte.valueOf(this.zzk);
        }
        if (i11 == 2) {
            return MkXy0K3.c1pvtY(zzb, "\u0001\u0006\u0000\u0001\u0001\u000f\u0006\u0000\u0002\u0001\u0001\u0016\u0002\u0013\u0003ဇ\u0000\u0004ဈ\u0001\u0005ဈ\u0002\u000fᐉ\u0003", new Object[]{"zzd", "zze", "zzf", "zzg", "zzh", "zzi", "zzj"});
        }
        if (i11 == 3) {
            return new UyXz6Ev();
        }
        L6ItbIS l6ItbIS = null;
        if (i11 == 4) {
            return new GYgUjW6(l6ItbIS);
        }
        if (i11 == 5) {
            return zzb;
        }
        this.zzk = obj == null ? (byte) 0 : (byte) 1;
        return null;
    }
}
