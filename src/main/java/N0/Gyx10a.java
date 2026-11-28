package N0;

import com.google.android.gms.internal.mlkit_vision_barcode_bundled.MkXy0K3;
import com.google.android.gms.internal.mlkit_vision_barcode_bundled.TEyEX;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class Gyx10a extends MkXy0K3 implements TEyEX {
    private static final Gyx10a zzb;
    private int zzd;
    private int zzf;
    private boolean zzh;
    private byte zzi = 2;
    private String zze = "";
    private String zzg = "";

    static {
        Gyx10a gyx10a = new Gyx10a();
        zzb = gyx10a;
        MkXy0K3.eTQUrp(Gyx10a.class, gyx10a);
    }

    public static Gyx10a ceTXybVl() {
        return zzb;
    }

    public final String d3penA() {
        return this.zzg;
    }

    public final String f4bPf() {
        return this.zze;
    }

    public final int myMyVU() {
        int iEszJ2B0a = VI3TfJlk.eszJ2B0a(this.zzf);
        if (iEszJ2B0a == 0) {
            return 1;
        }
        return iEszJ2B0a;
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.MkXy0K3
    public final Object z3luKc(int i10, Object obj, Object obj2) {
        int i11 = i10 - 1;
        if (i11 == 0) {
            return Byte.valueOf(this.zzi);
        }
        if (i11 == 2) {
            return MkXy0K3.c1pvtY(zzb, "\u0004\u0004\u0000\u0001\u0001\u0004\u0004\u0000\u0000\u0001\u0001ᔈ\u0000\u0002᠌\u0001\u0003ဈ\u0002\u0004ဇ\u0003", new Object[]{"zzd", "zze", "zzf", U080F.eszJ2B0a, "zzg", "zzh"});
        }
        if (i11 == 3) {
            return new Gyx10a();
        }
        AAnYcst aAnYcst = null;
        if (i11 == 4) {
            return new SFMiYa(aAnYcst);
        }
        if (i11 == 5) {
            return zzb;
        }
        this.zzi = obj == null ? (byte) 0 : (byte) 1;
        return null;
    }
}
