package N0;

import com.google.android.gms.internal.mlkit_vision_barcode_bundled.CWlPQz9u;
import com.google.android.gms.internal.mlkit_vision_barcode_bundled.FsJiNjAN;
import com.google.android.gms.internal.mlkit_vision_barcode_bundled.MkXy0K3;
import com.google.android.gms.internal.mlkit_vision_barcode_bundled.QeEV5ji;
import com.google.android.gms.internal.mlkit_vision_barcode_bundled.TEyEX;
import com.google.android.gms.internal.mlkit_vision_barcode_bundled.ZQB7k;
import java.util.List;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class ZKBAd extends MkXy0K3 implements TEyEX {
    private static final ZKBAd zzb;
    private int zzd;
    private FsJiNjAN zze;
    private byte zzm = 2;
    private String zzf = "";
    private String zzg = "";
    private QeEV5ji zzh = MkXy0K3.n84TFkA9();
    private QeEV5ji zzi = MkXy0K3.n84TFkA9();
    private QeEV5ji zzj = MkXy0K3.n84TFkA9();
    private QeEV5ji zzk = MkXy0K3.n84TFkA9();
    private String zzl = "";

    static {
        ZKBAd zKBAd = new ZKBAd();
        zzb = zKBAd;
        MkXy0K3.eTQUrp(ZKBAd.class, zKBAd);
    }

    public static ZKBAd d3penA() {
        return zzb;
    }

    public final List aNB31q() {
        return this.zzh;
    }

    public final FsJiNjAN egsKh() {
        FsJiNjAN fsJiNjAN = this.zze;
        return fsJiNjAN == null ? FsJiNjAN.ceTXybVl() : fsJiNjAN;
    }

    public final String f4bPf() {
        return this.zzf;
    }

    public final List fIz14cTt() {
        return this.zzj;
    }

    public final String myMyVU() {
        return this.zzg;
    }

    public final List sgXstV() {
        return this.zzk;
    }

    public final List ydGaB1bU() {
        return this.zzi;
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.MkXy0K3
    public final Object z3luKc(int i10, Object obj, Object obj2) {
        int i11 = i10 - 1;
        if (i11 == 0) {
            return Byte.valueOf(this.zzm);
        }
        if (i11 == 2) {
            return MkXy0K3.c1pvtY(zzb, "\u0004\b\u0000\u0001\u0001\b\b\u0000\u0004\u0001\u0001ဉ\u0000\u0002ဈ\u0001\u0003ဈ\u0002\u0004\u001b\u0005\u001b\u0006\u001a\u0007Л\bဈ\u0003", new Object[]{"zzd", "zze", "zzf", "zzg", "zzh", ZQB7k.class, "zzi", UjGBKKw.class, "zzj", "zzk", CWlPQz9u.class, "zzl"});
        }
        if (i11 == 3) {
            return new ZKBAd();
        }
        AAnYcst aAnYcst = null;
        if (i11 == 4) {
            return new GMtmhHQ(aAnYcst);
        }
        if (i11 == 5) {
            return zzb;
        }
        this.zzm = obj == null ? (byte) 0 : (byte) 1;
        return null;
    }
}
