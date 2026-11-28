package y2p8z;

import com.google.android.gms.internal.mlkit_vision_barcode_bundled.CPitRVD;
import com.google.android.gms.internal.mlkit_vision_barcode_bundled.DVb0tc;
import com.google.android.gms.internal.mlkit_vision_barcode_bundled.MkXy0K3;
import com.google.android.gms.internal.mlkit_vision_barcode_bundled.TEyEX;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class VVpVRy extends MkXy0K3 implements TEyEX {
    private static final VVpVRy zzb;
    private int zzd;
    private JQAVH zzj;
    private DVb0tc zzl;
    private String zze = "";
    private CPitRVD zzf = CPitRVD.zzb;
    private int zzg = 10;
    private float zzh = 0.5f;
    private float zzi = 0.05f;
    private int zzk = 1;
    private int zzm = 320;
    private int zzn = 4;
    private int zzo = 2;

    static {
        VVpVRy vVpVRy = new VVpVRy();
        zzb = vVpVRy;
        MkXy0K3.eTQUrp(VVpVRy.class, vVpVRy);
    }

    public static /* synthetic */ void d3penA(VVpVRy vVpVRy, JQAVH jqavh) {
        jqavh.getClass();
        vVpVRy.zzj = jqavh;
        vVpVRy.zzd |= 32;
    }

    public static Bv3FS egsKh() {
        return (Bv3FS) zzb.oZ7qYn();
    }

    public static /* synthetic */ void f4bPf(VVpVRy vVpVRy, CPitRVD cPitRVD) {
        cPitRVD.getClass();
        vVpVRy.zzd |= 2;
        vVpVRy.zzf = cPitRVD;
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.MkXy0K3
    public final Object z3luKc(int i10, Object obj, Object obj2) {
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            return MkXy0K3.c1pvtY(zzb, "\u0004\u000b\u0000\u0001\u0001\f\u000b\u0000\u0000\u0000\u0001ဈ\u0000\u0002ည\u0001\u0003ဋ\u0002\u0004ခ\u0003\u0005ခ\u0004\u0006ဉ\u0005\bင\u0006\tဉ\u0007\nင\b\u000bင\t\fင\n", new Object[]{"zzd", "zze", "zzf", "zzg", "zzh", "zzi", "zzj", "zzk", "zzl", "zzm", "zzn", "zzo"});
        }
        if (i11 == 3) {
            return new VVpVRy();
        }
        Lx1jI lx1jI = null;
        if (i11 == 4) {
            return new Bv3FS(lx1jI);
        }
        if (i11 != 5) {
            return null;
        }
        return zzb;
    }
}
