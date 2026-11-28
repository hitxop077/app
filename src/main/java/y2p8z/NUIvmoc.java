package y2p8z;

import com.google.android.gms.internal.mlkit_vision_barcode_bundled.MkXy0K3;
import com.google.android.gms.internal.mlkit_vision_barcode_bundled.TEyEX;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class NUIvmoc extends MkXy0K3 implements TEyEX {
    private static final NUIvmoc zzb;
    private int zzd = 0;
    private Object zze;

    static {
        NUIvmoc nUIvmoc = new NUIvmoc();
        zzb = nUIvmoc;
        MkXy0K3.eTQUrp(NUIvmoc.class, nUIvmoc);
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.MkXy0K3
    public final Object z3luKc(int i10, Object obj, Object obj2) {
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            return MkXy0K3.c1pvtY(zzb, "\u0001\u0003\u0001\u0000\u0001\u0003\u0003\u0000\u0000\u0000\u0001<\u0000\u0002<\u0000\u0003<\u0000", new Object[]{"zze", "zzd", H8UuVVi.class, ItX6BnZf.class, IMpOqqn.class});
        }
        if (i11 == 3) {
            return new NUIvmoc();
        }
        VI3TfJlk vI3TfJlk = null;
        if (i11 == 4) {
            return new Gyx10a(vI3TfJlk);
        }
        if (i11 != 5) {
            return null;
        }
        return zzb;
    }
}
