package y2p8z;

import com.google.android.gms.internal.mlkit_vision_barcode_bundled.MkXy0K3;
import com.google.android.gms.internal.mlkit_vision_barcode_bundled.TEyEX;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class H8UuVVi extends MkXy0K3 implements TEyEX {
    private static final H8UuVVi zzb;

    static {
        H8UuVVi h8UuVVi = new H8UuVVi();
        zzb = h8UuVVi;
        MkXy0K3.eTQUrp(H8UuVVi.class, h8UuVVi);
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.MkXy0K3
    public final Object z3luKc(int i10, Object obj, Object obj2) {
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        Jg4Z0Io9 jg4Z0Io9 = null;
        if (i11 == 2) {
            return MkXy0K3.c1pvtY(zzb, "\u0001\u0000", null);
        }
        if (i11 == 3) {
            return new H8UuVVi();
        }
        if (i11 == 4) {
            return new XR9Xco(jg4Z0Io9);
        }
        if (i11 != 5) {
            return null;
        }
        return zzb;
    }
}
