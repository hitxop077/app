package N0;

import com.google.android.gms.internal.mlkit_vision_barcode_bundled.MkXy0K3;
import com.google.android.gms.internal.mlkit_vision_barcode_bundled.TEyEX;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class QLaNltKD extends MkXy0K3 implements TEyEX {
    private static final QLaNltKD zzb;
    private int zzd;
    private double zze;
    private double zzf;
    private byte zzg = 2;

    static {
        QLaNltKD qLaNltKD = new QLaNltKD();
        zzb = qLaNltKD;
        MkXy0K3.eTQUrp(QLaNltKD.class, qLaNltKD);
    }

    public static QLaNltKD f4bPf() {
        return zzb;
    }

    public final double ceTXybVl() {
        return this.zzf;
    }

    public final double egsKh() {
        return this.zze;
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.MkXy0K3
    public final Object z3luKc(int i10, Object obj, Object obj2) {
        int i11 = i10 - 1;
        if (i11 == 0) {
            return Byte.valueOf(this.zzg);
        }
        if (i11 == 2) {
            return MkXy0K3.c1pvtY(zzb, "\u0004\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0002\u0001ᔀ\u0000\u0002ᔀ\u0001", new Object[]{"zzd", "zze", "zzf"});
        }
        if (i11 == 3) {
            return new QLaNltKD();
        }
        AAnYcst aAnYcst = null;
        if (i11 == 4) {
            return new O0DWnU(aAnYcst);
        }
        if (i11 == 5) {
            return zzb;
        }
        this.zzg = obj == null ? (byte) 0 : (byte) 1;
        return null;
    }
}
