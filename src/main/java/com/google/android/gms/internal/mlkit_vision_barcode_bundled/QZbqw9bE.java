package com.google.android.gms.internal.mlkit_vision_barcode_bundled;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class QZbqw9bE extends XaeRKn implements TEyEX {
    private static final QZbqw9bE zzd;
    private byte zze = 2;

    static {
        QZbqw9bE qZbqw9bE = new QZbqw9bE();
        zzd = qZbqw9bE;
        MkXy0K3.eTQUrp(QZbqw9bE.class, qZbqw9bE);
    }

    public static QZbqw9bE d3penA() {
        return zzd;
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.MkXy0K3
    public final Object z3luKc(int i10, Object obj, Object obj2) {
        int i11 = i10 - 1;
        if (i11 == 0) {
            return Byte.valueOf(this.zze);
        }
        G3aFYR0 g3aFYR0 = null;
        if (i11 == 2) {
            return MkXy0K3.c1pvtY(zzd, "\u0003\u0000", null);
        }
        if (i11 == 3) {
            return new QZbqw9bE();
        }
        if (i11 == 4) {
            return new MsY3Fb1M(g3aFYR0);
        }
        if (i11 == 5) {
            return zzd;
        }
        this.zze = obj == null ? (byte) 0 : (byte) 1;
        return null;
    }
}
