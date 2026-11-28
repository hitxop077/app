package N0;

import com.google.android.gms.internal.mlkit_vision_barcode_bundled.MkXy0K3;
import com.google.android.gms.internal.mlkit_vision_barcode_bundled.QeEV5ji;
import com.google.android.gms.internal.mlkit_vision_barcode_bundled.TEyEX;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class RkdvoZ extends MkXy0K3 implements TEyEX {
    private static final RkdvoZ zzb;
    private int zzd;
    private String zze = "";
    private QeEV5ji zzf = MkXy0K3.n84TFkA9();

    static {
        RkdvoZ rkdvoZ = new RkdvoZ();
        zzb = rkdvoZ;
        MkXy0K3.eTQUrp(RkdvoZ.class, rkdvoZ);
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.MkXy0K3
    public final Object z3luKc(int i10, Object obj, Object obj2) {
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            return MkXy0K3.c1pvtY(zzb, "\u0004\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0001\u0000\u0001ဈ\u0000\u0002\u001b", new Object[]{"zzd", "zze", "zzf", UvR31Td.class});
        }
        if (i11 == 3) {
            return new RkdvoZ();
        }
        AAnYcst aAnYcst = null;
        if (i11 == 4) {
            return new LksRT6(aAnYcst);
        }
        if (i11 != 5) {
            return null;
        }
        return zzb;
    }
}
