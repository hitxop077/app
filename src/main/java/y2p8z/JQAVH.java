package y2p8z;

import com.google.android.gms.internal.mlkit_vision_barcode_bundled.MkXy0K3;
import com.google.android.gms.internal.mlkit_vision_barcode_bundled.QeEV5ji;
import com.google.android.gms.internal.mlkit_vision_barcode_bundled.TEyEX;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class JQAVH extends MkXy0K3 implements TEyEX {
    private static final JQAVH zzb;
    private QeEV5ji zzd = MkXy0K3.n84TFkA9();

    static {
        JQAVH jqavh = new JQAVH();
        zzb = jqavh;
        MkXy0K3.eTQUrp(JQAVH.class, jqavh);
    }

    public static /* synthetic */ void d3penA(JQAVH jqavh, W7Cnq5 w7Cnq5) {
        w7Cnq5.getClass();
        QeEV5ji qeEV5ji = jqavh.zzd;
        if (!qeEV5ji.eszJ2B0a()) {
            jqavh.zzd = MkXy0K3.bsO5Vo(qeEV5ji);
        }
        jqavh.zzd.add(w7Cnq5);
    }

    public static HicDZW egsKh() {
        return (HicDZW) zzb.oZ7qYn();
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.MkXy0K3
    public final Object z3luKc(int i10, Object obj, Object obj2) {
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            return MkXy0K3.c1pvtY(zzb, "\u0004\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u001b", new Object[]{"zzd", W7Cnq5.class});
        }
        if (i11 == 3) {
            return new JQAVH();
        }
        GU39Hcg gU39Hcg = null;
        if (i11 == 4) {
            return new HicDZW(gU39Hcg);
        }
        if (i11 != 5) {
            return null;
        }
        return zzb;
    }
}
