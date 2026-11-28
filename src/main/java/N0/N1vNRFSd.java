package N0;

import com.google.android.gms.internal.mlkit_vision_barcode_bundled.CPitRVD;
import com.google.android.gms.internal.mlkit_vision_barcode_bundled.MkXy0K3;
import com.google.android.gms.internal.mlkit_vision_barcode_bundled.TEyEX;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class N1vNRFSd extends MkXy0K3 implements TEyEX {
    private static final N1vNRFSd zzb;
    private int zzd;
    private int zze;
    private CPitRVD zzf = CPitRVD.zzb;

    static {
        N1vNRFSd n1vNRFSd = new N1vNRFSd();
        zzb = n1vNRFSd;
        MkXy0K3.eTQUrp(N1vNRFSd.class, n1vNRFSd);
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.MkXy0K3
    public final Object z3luKc(int i10, Object obj, Object obj2) {
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            return MkXy0K3.c1pvtY(zzb, "\u0004\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001င\u0000\u0002ည\u0001", new Object[]{"zzd", "zze", "zzf"});
        }
        if (i11 == 3) {
            return new N1vNRFSd();
        }
        AAnYcst aAnYcst = null;
        if (i11 == 4) {
            return new LNd998w(aAnYcst);
        }
        if (i11 != 5) {
            return null;
        }
        return zzb;
    }
}
