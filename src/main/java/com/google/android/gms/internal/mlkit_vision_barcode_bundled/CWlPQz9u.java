package com.google.android.gms.internal.mlkit_vision_barcode_bundled;

import java.util.List;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class CWlPQz9u extends MkXy0K3 implements TEyEX {
    private static final CWlPQz9u zzb;
    private int zzd;
    private int zze;
    private GAJbYy zzg;
    private byte zzh = 2;
    private QeEV5ji zzf = MkXy0K3.n84TFkA9();

    static {
        CWlPQz9u cWlPQz9u = new CWlPQz9u();
        zzb = cWlPQz9u;
        MkXy0K3.eTQUrp(CWlPQz9u.class, cWlPQz9u);
    }

    public final List ceTXybVl() {
        return this.zzf;
    }

    public final int d3penA() {
        int iEszJ2B0a = YcaGN.eszJ2B0a(this.zze);
        if (iEszJ2B0a == 0) {
            return 1;
        }
        return iEszJ2B0a;
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.MkXy0K3
    public final Object z3luKc(int i10, Object obj, Object obj2) {
        int i11 = i10 - 1;
        if (i11 == 0) {
            return Byte.valueOf(this.zzh);
        }
        if (i11 == 2) {
            return MkXy0K3.c1pvtY(zzb, "\u0001\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0001\u0001\u0001᠌\u0000\u0002\u001a\u0003ᐉ\u0001", new Object[]{"zzd", "zze", QLaNltKD.eszJ2B0a, "zzf", "zzg"});
        }
        if (i11 == 3) {
            return new CWlPQz9u();
        }
        UvR31Td uvR31Td = null;
        if (i11 == 4) {
            return new O0DWnU(uvR31Td);
        }
        if (i11 == 5) {
            return zzb;
        }
        this.zzh = obj == null ? (byte) 0 : (byte) 1;
        return null;
    }
}
