package y2p8z;

import com.google.android.gms.internal.mlkit_vision_barcode_bundled.MkXy0K3;
import com.google.android.gms.internal.mlkit_vision_barcode_bundled.TEyEX;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class ItX6BnZf extends MkXy0K3 implements TEyEX {
    private static final ItX6BnZf zzb;

    static {
        ItX6BnZf itX6BnZf = new ItX6BnZf();
        zzb = itX6BnZf;
        MkXy0K3.eTQUrp(ItX6BnZf.class, itX6BnZf);
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.MkXy0K3
    public final Object z3luKc(int i10, Object obj, Object obj2) {
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        PGzD6265 pGzD6265 = null;
        if (i11 == 2) {
            return MkXy0K3.c1pvtY(zzb, "\u0001\u0000", null);
        }
        if (i11 == 3) {
            return new ItX6BnZf();
        }
        if (i11 == 4) {
            return new AliKj1I(pGzD6265);
        }
        if (i11 != 5) {
            return null;
        }
        return zzb;
    }
}
