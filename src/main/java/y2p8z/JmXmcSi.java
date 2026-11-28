package y2p8z;

import com.google.android.gms.internal.mlkit_vision_barcode_bundled.MkXy0K3;
import com.google.android.gms.internal.mlkit_vision_barcode_bundled.QeEV5ji;
import com.google.android.gms.internal.mlkit_vision_barcode_bundled.TEyEX;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class JmXmcSi extends MkXy0K3 implements TEyEX {
    private static final JmXmcSi zzb;
    private QeEV5ji zzd = MkXy0K3.n84TFkA9();
    private QeEV5ji zze = MkXy0K3.n84TFkA9();

    static {
        JmXmcSi jmXmcSi = new JmXmcSi();
        zzb = jmXmcSi;
        MkXy0K3.eTQUrp(JmXmcSi.class, jmXmcSi);
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.MkXy0K3
    public final Object z3luKc(int i10, Object obj, Object obj2) {
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            return MkXy0K3.c1pvtY(zzb, "\u0004\u0002\u0000\u0000\u0001\u0002\u0002\u0000\u0002\u0000\u0001\u001b\u0002\u001b", new Object[]{"zzd", NUIvmoc.class, "zze", NUIvmoc.class});
        }
        if (i11 == 3) {
            return new JmXmcSi();
        }
        O5Z56VT6 o5z56vt6 = null;
        if (i11 == 4) {
            return new AXWzg4r(o5z56vt6);
        }
        if (i11 != 5) {
            return null;
        }
        return zzb;
    }
}
