package com.google.android.gms.internal.mlkit_vision_barcode_bundled;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class QFe8e extends MkXy0K3 implements TEyEX {
    private static final QFe8e zzb;
    private int zzd;
    private long zze;
    private long zzf;
    private QZbqw9bE zzg;
    private byte zzh = 2;

    static {
        QFe8e qFe8e = new QFe8e();
        zzb = qFe8e;
        MkXy0K3.eTQUrp(QFe8e.class, qFe8e);
        MkXy0K3.zPJpxWz(QZbqw9bE.d3penA(), qFe8e, qFe8e, null, 13258261, IY86dI.zzk, QFe8e.class);
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.MkXy0K3
    public final Object z3luKc(int i10, Object obj, Object obj2) {
        int i11 = i10 - 1;
        if (i11 == 0) {
            return Byte.valueOf(this.zzh);
        }
        if (i11 == 2) {
            return MkXy0K3.c1pvtY(zzb, "\u0001\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0000\u0003\u0001ᔅ\u0000\u0002ᔅ\u0001\u0003ᐉ\u0002", new Object[]{"zzd", "zze", "zzf", "zzg"});
        }
        if (i11 == 3) {
            return new QFe8e();
        }
        QLQNwrw qLQNwrw = null;
        if (i11 == 4) {
            return new CzMj7lJ(qLQNwrw);
        }
        if (i11 == 5) {
            return zzb;
        }
        this.zzh = obj == null ? (byte) 0 : (byte) 1;
        return null;
    }
}
