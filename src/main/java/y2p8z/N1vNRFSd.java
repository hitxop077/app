package y2p8z;

import com.google.android.gms.internal.mlkit_vision_barcode_bundled.CPitRVD;
import com.google.android.gms.internal.mlkit_vision_barcode_bundled.MkXy0K3;
import com.google.android.gms.internal.mlkit_vision_barcode_bundled.TEyEX;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class N1vNRFSd extends MkXy0K3 implements TEyEX {
    private static final N1vNRFSd zzb;
    private int zzd;
    private String zze = "";
    private CPitRVD zzf;
    private String zzg;
    private CPitRVD zzh;
    private float zzi;
    private float zzj;
    private float zzk;
    private float zzl;
    private int zzm;

    static {
        N1vNRFSd n1vNRFSd = new N1vNRFSd();
        zzb = n1vNRFSd;
        MkXy0K3.eTQUrp(N1vNRFSd.class, n1vNRFSd);
    }

    public N1vNRFSd() {
        CPitRVD cPitRVD = CPitRVD.zzb;
        this.zzf = cPitRVD;
        this.zzg = "";
        this.zzh = cPitRVD;
        this.zzi = 0.25f;
        this.zzj = 0.25f;
        this.zzk = 0.5f;
        this.zzl = 0.85f;
        this.zzm = 1;
    }

    public static /* synthetic */ void d3penA(N1vNRFSd n1vNRFSd, CPitRVD cPitRVD) {
        cPitRVD.getClass();
        n1vNRFSd.zzd |= 2;
        n1vNRFSd.zzf = cPitRVD;
    }

    public static LNd998w egsKh() {
        return (LNd998w) zzb.oZ7qYn();
    }

    public static /* synthetic */ void f4bPf(N1vNRFSd n1vNRFSd, CPitRVD cPitRVD) {
        cPitRVD.getClass();
        n1vNRFSd.zzd |= 8;
        n1vNRFSd.zzh = cPitRVD;
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.MkXy0K3
    public final Object z3luKc(int i10, Object obj, Object obj2) {
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            return MkXy0K3.c1pvtY(zzb, "\u0004\t\u0000\u0001\u0001\t\t\u0000\u0000\u0000\u0001ဈ\u0000\u0002ည\u0001\u0003ဈ\u0002\u0004ည\u0003\u0005ခ\u0004\u0006ခ\u0005\u0007ခ\u0006\bခ\u0007\tင\b", new Object[]{"zzd", "zze", "zzf", "zzg", "zzh", "zzi", "zzj", "zzk", "zzl", "zzm"});
        }
        if (i11 == 3) {
            return new N1vNRFSd();
        }
        RFQ3AA8 rfq3aa8 = null;
        if (i11 == 4) {
            return new LNd998w(rfq3aa8);
        }
        if (i11 != 5) {
            return null;
        }
        return zzb;
    }
}
