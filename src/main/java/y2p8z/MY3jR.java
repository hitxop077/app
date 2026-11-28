package y2p8z;

import com.google.android.gms.internal.mlkit_vision_barcode_bundled.MkXy0K3;
import com.google.android.gms.internal.mlkit_vision_barcode_bundled.TEyEX;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class MY3jR extends MkXy0K3 implements TEyEX {
    private static final MY3jR zzb;
    private int zzd;
    private VVpVRy zze;
    private N1vNRFSd zzf;
    private JmXmcSi zzg;

    static {
        MY3jR mY3jR = new MY3jR();
        zzb = mY3jR;
        MkXy0K3.eTQUrp(MY3jR.class, mY3jR);
    }

    public static /* synthetic */ void d3penA(MY3jR mY3jR, VVpVRy vVpVRy) {
        vVpVRy.getClass();
        mY3jR.zze = vVpVRy;
        mY3jR.zzd |= 1;
    }

    public static U080F egsKh() {
        return (U080F) zzb.oZ7qYn();
    }

    public static /* synthetic */ void f4bPf(MY3jR mY3jR, N1vNRFSd n1vNRFSd) {
        n1vNRFSd.getClass();
        mY3jR.zzf = n1vNRFSd;
        mY3jR.zzd |= 2;
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.MkXy0K3
    public final Object z3luKc(int i10, Object obj, Object obj2) {
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            return MkXy0K3.c1pvtY(zzb, "\u0004\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0000\u0000\u0001ဉ\u0000\u0002ဉ\u0001\u0003ဉ\u0002", new Object[]{"zzd", "zze", "zzf", "zzg"});
        }
        if (i11 == 3) {
            return new MY3jR();
        }
        SFMiYa sFMiYa = null;
        if (i11 == 4) {
            return new U080F(sFMiYa);
        }
        if (i11 != 5) {
            return null;
        }
        return zzb;
    }
}
