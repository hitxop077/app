package N0;

import com.google.android.gms.internal.mlkit_vision_barcode_bundled.MkXy0K3;
import com.google.android.gms.internal.mlkit_vision_barcode_bundled.TEyEX;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class VVpVRy extends MkXy0K3 implements TEyEX {
    private static final VVpVRy zzb;
    private int zzd;
    private byte zzg = 2;
    private String zze = "";
    private String zzf = "";

    static {
        VVpVRy vVpVRy = new VVpVRy();
        zzb = vVpVRy;
        MkXy0K3.eTQUrp(VVpVRy.class, vVpVRy);
    }

    public static VVpVRy ceTXybVl() {
        return zzb;
    }

    public final String d3penA() {
        return this.zze;
    }

    public final String f4bPf() {
        return this.zzf;
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.MkXy0K3
    public final Object z3luKc(int i10, Object obj, Object obj2) {
        int i11 = i10 - 1;
        if (i11 == 0) {
            return Byte.valueOf(this.zzg);
        }
        if (i11 == 2) {
            return MkXy0K3.c1pvtY(zzb, "\u0004\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0001\u0001ဈ\u0000\u0002ᔈ\u0001", new Object[]{"zzd", "zze", "zzf"});
        }
        if (i11 == 3) {
            return new VVpVRy();
        }
        AAnYcst aAnYcst = null;
        if (i11 == 4) {
            return new Bv3FS(aAnYcst);
        }
        if (i11 == 5) {
            return zzb;
        }
        this.zzg = obj == null ? (byte) 0 : (byte) 1;
        return null;
    }
}
