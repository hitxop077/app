package N0;

import com.google.android.gms.internal.mlkit_vision_barcode_bundled.MkXy0K3;
import com.google.android.gms.internal.mlkit_vision_barcode_bundled.TEyEX;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class UjGBKKw extends MkXy0K3 implements TEyEX {
    private static final UjGBKKw zzb;
    private int zzd;
    private int zze;
    private String zzf = "";
    private String zzg = "";
    private String zzh = "";

    static {
        UjGBKKw ujGBKKw = new UjGBKKw();
        zzb = ujGBKKw;
        MkXy0K3.eTQUrp(UjGBKKw.class, ujGBKKw);
    }

    public static UjGBKKw ceTXybVl() {
        return zzb;
    }

    public final String d3penA() {
        return this.zzf;
    }

    public final String f4bPf() {
        return this.zzh;
    }

    public final String myMyVU() {
        return this.zzg;
    }

    public final int sgXstV() {
        int iEszJ2B0a = I1KGSb0S.eszJ2B0a(this.zze);
        if (iEszJ2B0a == 0) {
            return 1;
        }
        return iEszJ2B0a;
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.MkXy0K3
    public final Object z3luKc(int i10, Object obj, Object obj2) {
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            return MkXy0K3.c1pvtY(zzb, "\u0004\u0004\u0000\u0001\u0001\u0004\u0004\u0000\u0000\u0000\u0001᠌\u0000\u0002ဈ\u0001\u0003ဈ\u0002\u0004ဈ\u0003", new Object[]{"zzd", "zze", RNKsLmd.eszJ2B0a, "zzf", "zzg", "zzh"});
        }
        if (i11 == 3) {
            return new UjGBKKw();
        }
        AAnYcst aAnYcst = null;
        if (i11 == 4) {
            return new AfGFIA(aAnYcst);
        }
        if (i11 != 5) {
            return null;
        }
        return zzb;
    }
}
