package N0;

import com.google.android.gms.internal.mlkit_vision_barcode_bundled.CPitRVD;
import com.google.android.gms.internal.mlkit_vision_barcode_bundled.IvVqPzQ;
import com.google.android.gms.internal.mlkit_vision_barcode_bundled.MkXy0K3;
import com.google.android.gms.internal.mlkit_vision_barcode_bundled.QeEV5ji;
import com.google.android.gms.internal.mlkit_vision_barcode_bundled.TEyEX;
import java.util.List;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class MY3jR extends MkXy0K3 implements TEyEX {
    private static final MY3jR zzb;
    private int zzd;
    private int zzf;
    private byte zzi = 2;
    private QeEV5ji zze = MkXy0K3.n84TFkA9();
    private String zzg = "";
    private CPitRVD zzh = CPitRVD.zzb;

    static {
        MY3jR mY3jR = new MY3jR();
        zzb = mY3jR;
        MkXy0K3.eTQUrp(MY3jR.class, mY3jR);
    }

    public static MY3jR ceTXybVl(byte[] bArr, IvVqPzQ ivVqPzQ) {
        return (MY3jR) MkXy0K3.uYRSwDm(zzb, bArr, ivVqPzQ);
    }

    public final List d3penA() {
        return this.zze;
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.MkXy0K3
    public final Object z3luKc(int i10, Object obj, Object obj2) {
        int i11 = i10 - 1;
        if (i11 == 0) {
            return Byte.valueOf(this.zzi);
        }
        if (i11 == 2) {
            return MkXy0K3.c1pvtY(zzb, "\u0004\u0004\u0000\u0001\u0001\u0004\u0004\u0000\u0001\u0002\u0001Л\u0002ᴌ\u0000\u0003ဈ\u0001\u0004ည\u0002", new Object[]{"zzd", "zze", O5Z56VT6.class, "zzf", Lx1jI.eszJ2B0a, "zzg", "zzh"});
        }
        if (i11 == 3) {
            return new MY3jR();
        }
        AAnYcst aAnYcst = null;
        if (i11 == 4) {
            return new H8UuVVi(aAnYcst);
        }
        if (i11 == 5) {
            return zzb;
        }
        this.zzi = obj == null ? (byte) 0 : (byte) 1;
        return null;
    }
}
