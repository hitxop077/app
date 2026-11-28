package N0;

import com.google.android.gms.internal.mlkit_vision_barcode_bundled.MkXy0K3;
import com.google.android.gms.internal.mlkit_vision_barcode_bundled.TEyEX;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class GU39Hcg extends MkXy0K3 implements TEyEX {
    private static final GU39Hcg zzb;
    private int zzd;
    private int zze;
    private int zzf;
    private byte zzg = 2;

    static {
        GU39Hcg gU39Hcg = new GU39Hcg();
        zzb = gU39Hcg;
        MkXy0K3.eTQUrp(GU39Hcg.class, gU39Hcg);
    }

    public static W7Cnq5 d3penA() {
        return (W7Cnq5) zzb.oZ7qYn();
    }

    public static /* synthetic */ void myMyVU(GU39Hcg gU39Hcg, int i10) {
        gU39Hcg.zzd |= 1;
        gU39Hcg.zze = i10;
    }

    public static /* synthetic */ void sgXstV(GU39Hcg gU39Hcg, int i10) {
        gU39Hcg.zzd |= 2;
        gU39Hcg.zzf = i10;
    }

    public final int ceTXybVl() {
        return this.zzf;
    }

    public final int egsKh() {
        return this.zze;
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.MkXy0K3
    public final Object z3luKc(int i10, Object obj, Object obj2) {
        int i11 = i10 - 1;
        if (i11 == 0) {
            return Byte.valueOf(this.zzg);
        }
        if (i11 == 2) {
            return MkXy0K3.c1pvtY(zzb, "\u0004\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0002\u0001ᔄ\u0000\u0002ᔄ\u0001", new Object[]{"zzd", "zze", "zzf"});
        }
        if (i11 == 3) {
            return new GU39Hcg();
        }
        AAnYcst aAnYcst = null;
        if (i11 == 4) {
            return new W7Cnq5(aAnYcst);
        }
        if (i11 == 5) {
            return zzb;
        }
        this.zzg = obj == null ? (byte) 0 : (byte) 1;
        return null;
    }
}
