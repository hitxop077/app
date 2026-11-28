package N0;

import com.google.android.gms.internal.mlkit_vision_barcode_bundled.CPitRVD;
import com.google.android.gms.internal.mlkit_vision_barcode_bundled.MkXy0K3;
import com.google.android.gms.internal.mlkit_vision_barcode_bundled.OTtpwH;
import com.google.android.gms.internal.mlkit_vision_barcode_bundled.QeEV5ji;
import com.google.android.gms.internal.mlkit_vision_barcode_bundled.TEyEX;
import com.google.android.gms.internal.mlkit_vision_barcode_bundled.ZQB7k;
import com.paytm.network.utils.RedirectTrail;
import java.util.List;
import kotlin.io.ConstantsKt;
import net.one97.paytm.nativesdk.emiSubvention.utils.EmiUtil;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class O5Z56VT6 extends MkXy0K3 implements TEyEX {
    private static final O5Z56VT6 zzb;
    private byte zzA = 2;
    private int zzd;
    private int zze;
    private CPitRVD zzf;
    private String zzg;
    private XbU7b zzh;
    private int zzi;
    private ZKBAd zzj;
    private UjGBKKw zzk;
    private ZQB7k zzl;
    private JQAVH zzm;
    private Gyx10a zzn;
    private VVpVRy zzo;
    private QLaNltKD zzp;
    private ItX6BnZf zzq;
    private Qq2TyU2J zzr;
    private RkdvoZ zzs;
    private QeEV5ji zzt;
    private OTtpwH zzu;
    private String zzv;
    private QeEV5ji zzw;
    private boolean zzx;
    private double zzy;
    private CPitRVD zzz;

    static {
        O5Z56VT6 o5z56vt6 = new O5Z56VT6();
        zzb = o5z56vt6;
        MkXy0K3.eTQUrp(O5Z56VT6.class, o5z56vt6);
    }

    public O5Z56VT6() {
        CPitRVD cPitRVD = CPitRVD.zzb;
        this.zzf = cPitRVD;
        this.zzg = "";
        this.zzt = MkXy0K3.n84TFkA9();
        this.zzu = MkXy0K3.oyaOvpOs();
        this.zzv = "";
        this.zzw = MkXy0K3.n84TFkA9();
        this.zzx = true;
        this.zzz = cPitRVD;
    }

    public static /* synthetic */ void bzHsCEa(O5Z56VT6 o5z56vt6, int i10, GU39Hcg gU39Hcg) {
        gU39Hcg.getClass();
        QeEV5ji qeEV5ji = o5z56vt6.zzt;
        if (!qeEV5ji.eszJ2B0a()) {
            o5z56vt6.zzt = MkXy0K3.bsO5Vo(qeEV5ji);
        }
        o5z56vt6.zzt.set(i10, gU39Hcg);
    }

    public final UjGBKKw aNB31q() {
        UjGBKKw ujGBKKw = this.zzk;
        return ujGBKKw == null ? UjGBKKw.ceTXybVl() : ujGBKKw;
    }

    public final boolean akPTh9t() {
        return (this.zzd & 64) != 0;
    }

    public final boolean baBvqf() {
        return (this.zzd & ConstantsKt.MINIMUM_BLOCK_SIZE) != 0;
    }

    public final int ceTXybVl() {
        return this.zzt.size();
    }

    public final ZQB7k d3penA() {
        ZQB7k zQB7k = this.zzl;
        return zQB7k == null ? ZQB7k.ceTXybVl() : zQB7k;
    }

    public final boolean dhljW() {
        return (this.zzd & 256) != 0;
    }

    public final int egsKh() {
        int iEszJ2B0a = XR9Xco.eszJ2B0a(this.zzi);
        if (iEszJ2B0a == 0) {
            return 1;
        }
        return iEszJ2B0a;
    }

    public final QLaNltKD fIz14cTt() {
        QLaNltKD qLaNltKD = this.zzp;
        return qLaNltKD == null ? QLaNltKD.f4bPf() : qLaNltKD;
    }

    public final List gOqrBax() {
        return this.zzt;
    }

    public final CPitRVD hOK23P5() {
        return this.zzf;
    }

    public final boolean htsFy() {
        return (this.zzd & 128) != 0;
    }

    public final boolean jNLC3lHE() {
        return (this.zzd & 4096) != 0;
    }

    public final boolean kOOHmYh() {
        return (this.zzd & 32) != 0;
    }

    public final VVpVRy m7KrVcu() {
        VVpVRy vVpVRy = this.zzo;
        return vVpVRy == null ? VVpVRy.ceTXybVl() : vVpVRy;
    }

    public final ItX6BnZf myMyVU() {
        ItX6BnZf itX6BnZf = this.zzq;
        return itX6BnZf == null ? ItX6BnZf.f4bPf() : itX6BnZf;
    }

    public final boolean oqgjooY() {
        return (this.zzd & EmiUtil.EMI_PLAN_REQUEST_CODE) != 0;
    }

    public final boolean pXVfQS() {
        return (this.zzd & RedirectTrail.MAX_SERIALIZED_LEN) != 0;
    }

    public final Gyx10a rrOpSI() {
        Gyx10a gyx10a = this.zzn;
        return gyx10a == null ? Gyx10a.ceTXybVl() : gyx10a;
    }

    public final JQAVH sVizei() {
        JQAVH jqavh = this.zzm;
        return jqavh == null ? JQAVH.ceTXybVl() : jqavh;
    }

    public final ZKBAd sgXstV() {
        ZKBAd zKBAd = this.zzj;
        return zKBAd == null ? ZKBAd.d3penA() : zKBAd;
    }

    public final boolean wZvYQ() {
        return (this.zzd & 8192) != 0;
    }

    public final Qq2TyU2J ydGaB1bU() {
        Qq2TyU2J qq2TyU2J = this.zzr;
        return qq2TyU2J == null ? Qq2TyU2J.ceTXybVl() : qq2TyU2J;
    }

    public final String yiLiUsMh() {
        return this.zzg;
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.MkXy0K3
    public final Object z3luKc(int i10, Object obj, Object obj2) {
        int i11 = i10 - 1;
        if (i11 == 0) {
            return Byte.valueOf(this.zzA);
        }
        if (i11 == 2) {
            return MkXy0K3.c1pvtY(zzb, "\u0004\u0016\u0000\u0001\u0001\u0017\u0016\u0000\u0003\u000b\u0001ᴌ\u0000\u0002ᔊ\u0001\u0003ᔈ\u0002\u0004ᴌ\u0004\u0005ᐉ\u0005\u0006ဉ\u0006\u0007ဉ\u0007\bᐉ\b\tᐉ\t\nᐉ\n\u000bЛ\fဈ\u000f\rЛ\u000eည\u0012\u000fᐉ\u000b\u0010ဉ\f\u0011ဉ\r\u0012\u0016\u0013ဉ\u000e\u0014ဇ\u0010\u0015က\u0011\u0017ဉ\u0003", new Object[]{"zzd", "zze", AXWzg4r.eszJ2B0a, "zzf", "zzg", "zzi", Jg4Z0Io9.eszJ2B0a, "zzj", "zzk", "zzl", "zzm", "zzn", "zzo", "zzt", GU39Hcg.class, "zzv", "zzw", GU39Hcg.class, "zzz", "zzp", "zzq", "zzr", "zzu", "zzs", "zzx", "zzy", "zzh"});
        }
        if (i11 == 3) {
            return new O5Z56VT6();
        }
        AAnYcst aAnYcst = null;
        if (i11 == 4) {
            return new NUIvmoc(aAnYcst);
        }
        if (i11 == 5) {
            return zzb;
        }
        this.zzA = obj == null ? (byte) 0 : (byte) 1;
        return null;
    }

    public final int zlPyDfl() {
        int iEszJ2B0a = JmXmcSi.eszJ2B0a(this.zze);
        if (iEszJ2B0a == 0) {
            return 1;
        }
        return iEszJ2B0a;
    }
}
