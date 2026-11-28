package N0;

import com.google.android.gms.internal.mlkit_vision_barcode_bundled.MkXy0K3;
import com.google.android.gms.internal.mlkit_vision_barcode_bundled.QeEV5ji;
import com.google.android.gms.internal.mlkit_vision_barcode_bundled.TEyEX;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class XbU7b extends MkXy0K3 implements TEyEX {
    private static final XbU7b zzb;
    private QeEV5ji zzd = MkXy0K3.n84TFkA9();

    static {
        XbU7b xbU7b = new XbU7b();
        zzb = xbU7b;
        MkXy0K3.eTQUrp(XbU7b.class, xbU7b);
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.MkXy0K3
    public final Object z3luKc(int i10, Object obj, Object obj2) {
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            return MkXy0K3.c1pvtY(zzb, "\u0004\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u001b", new Object[]{"zzd", N1vNRFSd.class});
        }
        if (i11 == 3) {
            return new XbU7b();
        }
        AAnYcst aAnYcst = null;
        if (i11 == 4) {
            return new RFQ3AA8(aAnYcst);
        }
        if (i11 != 5) {
            return null;
        }
        return zzb;
    }
}
