package N0;

import com.google.android.gms.internal.mlkit_vision_barcode_bundled.MkXy0K3;
import com.google.android.gms.internal.mlkit_vision_barcode_bundled.TEyEX;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class ItX6BnZf extends MkXy0K3 implements TEyEX {
    private static final ItX6BnZf zzb;
    private int zzd;
    private String zze = "";
    private String zzf = "";
    private String zzg = "";
    private String zzh = "";
    private String zzi = "";
    private PGzD6265 zzj;
    private PGzD6265 zzk;

    static {
        ItX6BnZf itX6BnZf = new ItX6BnZf();
        zzb = itX6BnZf;
        MkXy0K3.eTQUrp(ItX6BnZf.class, itX6BnZf);
    }

    public static ItX6BnZf f4bPf() {
        return zzb;
    }

    public final String aNB31q() {
        return this.zzi;
    }

    public final PGzD6265 ceTXybVl() {
        PGzD6265 pGzD6265 = this.zzj;
        return pGzD6265 == null ? PGzD6265.aNB31q() : pGzD6265;
    }

    public final PGzD6265 egsKh() {
        PGzD6265 pGzD6265 = this.zzk;
        return pGzD6265 == null ? PGzD6265.aNB31q() : pGzD6265;
    }

    public final String fIz14cTt() {
        return this.zze;
    }

    public final String myMyVU() {
        return this.zzf;
    }

    public final String sgXstV() {
        return this.zzg;
    }

    public final String ydGaB1bU() {
        return this.zzh;
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.MkXy0K3
    public final Object z3luKc(int i10, Object obj, Object obj2) {
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            return MkXy0K3.c1pvtY(zzb, "\u0004\u0007\u0000\u0001\u0001\u0007\u0007\u0000\u0000\u0000\u0001ဈ\u0000\u0002ဈ\u0001\u0003ဈ\u0002\u0004ဈ\u0003\u0005ဈ\u0004\u0006ဉ\u0005\u0007ဉ\u0006", new Object[]{"zzd", "zze", "zzf", "zzg", "zzh", "zzi", "zzj", "zzk"});
        }
        if (i11 == 3) {
            return new ItX6BnZf();
        }
        AAnYcst aAnYcst = null;
        if (i11 == 4) {
            return new AliKj1I(aAnYcst);
        }
        if (i11 != 5) {
            return null;
        }
        return zzb;
    }
}
