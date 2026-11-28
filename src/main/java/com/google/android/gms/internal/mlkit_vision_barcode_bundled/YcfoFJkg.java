package com.google.android.gms.internal.mlkit_vision_barcode_bundled;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class YcfoFJkg extends MkXy0K3 implements TEyEX {
    private static final YcfoFJkg zzb;
    private int zzd;
    private boolean zze;
    private boolean zzf;

    static {
        YcfoFJkg ycfoFJkg = new YcfoFJkg();
        zzb = ycfoFJkg;
        MkXy0K3.eTQUrp(YcfoFJkg.class, ycfoFJkg);
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.MkXy0K3
    public final Object z3luKc(int i10, Object obj, Object obj2) {
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            return MkXy0K3.c1pvtY(zzb, "\u0001\u0002\u0000\u0001\u0005\u0006\u0002\u0000\u0000\u0000\u0005ဇ\u0000\u0006ဇ\u0001", new Object[]{"zzd", "zze", "zzf"});
        }
        if (i11 == 3) {
            return new YcfoFJkg();
        }
        JjvEnYw jjvEnYw = null;
        if (i11 == 4) {
            return new DbVfpSJ(jjvEnYw);
        }
        if (i11 != 5) {
            return null;
        }
        return zzb;
    }
}
