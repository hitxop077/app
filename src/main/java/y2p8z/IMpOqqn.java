package y2p8z;

import com.google.android.gms.internal.mlkit_vision_barcode_bundled.CPitRVD;
import com.google.android.gms.internal.mlkit_vision_barcode_bundled.DVb0tc;
import com.google.android.gms.internal.mlkit_vision_barcode_bundled.MkXy0K3;
import com.google.android.gms.internal.mlkit_vision_barcode_bundled.TEyEX;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class IMpOqqn extends MkXy0K3 implements TEyEX {
    private static final IMpOqqn zzb;
    private int zzd;
    private DVb0tc zzf;
    private CPitRVD zze = CPitRVD.zzb;
    private int zzg = 1;
    private float zzh = 0.75f;
    private boolean zzi = true;

    static {
        IMpOqqn iMpOqqn = new IMpOqqn();
        zzb = iMpOqqn;
        MkXy0K3.eTQUrp(IMpOqqn.class, iMpOqqn);
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.MkXy0K3
    public final Object z3luKc(int i10, Object obj, Object obj2) {
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            return MkXy0K3.c1pvtY(zzb, "\u0001\u0005\u0000\u0001\u0001\u0005\u0005\u0000\u0000\u0000\u0001ည\u0000\u0002ဉ\u0001\u0003င\u0002\u0004ခ\u0003\u0005ဇ\u0004", new Object[]{"zzd", "zze", "zzf", "zzg", "zzh", "zzi"});
        }
        if (i11 == 3) {
            return new IMpOqqn();
        }
        LksRT6 lksRT6 = null;
        if (i11 == 4) {
            return new RkdvoZ(lksRT6);
        }
        if (i11 != 5) {
            return null;
        }
        return zzb;
    }
}
