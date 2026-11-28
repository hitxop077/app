package y2p8z;

import com.google.android.gms.internal.mlkit_vision_barcode_bundled.MkXy0K3;
import com.google.android.gms.internal.mlkit_vision_barcode_bundled.TEyEX;
import com.google.android.gms.internal.mlkit_vision_barcode_bundled.UhFXwfhx;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class W7Cnq5 extends MkXy0K3 implements TEyEX {
    private static final W7Cnq5 zzb;
    private int zzd;
    private UhFXwfhx zze = MkXy0K3.yxejkub();
    private UhFXwfhx zzf = MkXy0K3.yxejkub();
    private int zzg;
    private int zzh;
    private int zzi;
    private int zzj;

    static {
        W7Cnq5 w7Cnq5 = new W7Cnq5();
        zzb = w7Cnq5;
        MkXy0K3.eTQUrp(W7Cnq5.class, w7Cnq5);
    }

    public static /* synthetic */ void d3penA(W7Cnq5 w7Cnq5, int i10) {
        w7Cnq5.zzd |= 2;
        w7Cnq5.zzh = i10;
    }

    public static XbU7b egsKh() {
        return (XbU7b) zzb.oZ7qYn();
    }

    public static /* synthetic */ void f4bPf(W7Cnq5 w7Cnq5, float f10) {
        UhFXwfhx uhFXwfhx = w7Cnq5.zze;
        if (!uhFXwfhx.eszJ2B0a()) {
            w7Cnq5.zze = MkXy0K3.rtsRj(uhFXwfhx);
        }
        w7Cnq5.zze.pIeOLUO0(f10);
    }

    public static /* synthetic */ void myMyVU(W7Cnq5 w7Cnq5, float f10) {
        UhFXwfhx uhFXwfhx = w7Cnq5.zzf;
        if (!uhFXwfhx.eszJ2B0a()) {
            w7Cnq5.zzf = MkXy0K3.rtsRj(uhFXwfhx);
        }
        w7Cnq5.zzf.pIeOLUO0(f10);
    }

    public static /* synthetic */ void sgXstV(W7Cnq5 w7Cnq5, int i10) {
        w7Cnq5.zzd |= 1;
        w7Cnq5.zzg = i10;
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.MkXy0K3
    public final Object z3luKc(int i10, Object obj, Object obj2) {
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            return MkXy0K3.c1pvtY(zzb, "\u0004\u0006\u0000\u0001\u0001\u0006\u0006\u0000\u0002\u0000\u0001\u0013\u0002\u0013\u0003ဋ\u0000\u0004ဋ\u0001\u0005ဋ\u0002\u0006ဋ\u0003", new Object[]{"zzd", "zze", "zzf", "zzg", "zzh", "zzi", "zzj"});
        }
        if (i11 == 3) {
            return new W7Cnq5();
        }
        AAnYcst aAnYcst = null;
        if (i11 == 4) {
            return new XbU7b(aAnYcst);
        }
        if (i11 != 5) {
            return null;
        }
        return zzb;
    }
}
