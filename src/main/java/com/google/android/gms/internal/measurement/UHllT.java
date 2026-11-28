package com.google.android.gms.internal.measurement;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class UHllT implements Lz95qjo {
    public static final QFe8e aXYSYCVY;
    public static final QFe8e eLbhX59K;
    public static final QFe8e eszJ2B0a;
    public static final QFe8e ivfTYNl;
    public static final QFe8e osx7Pl0E;
    public static final QFe8e zDWsfFRp;

    static {
        WywG0aI wywG0aIIvfTYNl = new WywG0aI(TjMcvU.eszJ2B0a("com.google.android.gms.measurement")).osx7Pl0E().ivfTYNl();
        eszJ2B0a = wywG0aIIvfTYNl.zDWsfFRp("measurement.test.boolean_flag", false);
        aXYSYCVY = wywG0aIIvfTYNl.aXYSYCVY("measurement.test.cached_long_flag", -1L);
        eLbhX59K = wywG0aIIvfTYNl.eszJ2B0a("measurement.test.double_flag", -3.0d);
        zDWsfFRp = wywG0aIIvfTYNl.aXYSYCVY("measurement.test.int_flag", -2L);
        ivfTYNl = wywG0aIIvfTYNl.aXYSYCVY("measurement.test.long_flag", -1L);
        osx7Pl0E = wywG0aIIvfTYNl.eLbhX59K("measurement.test.string_flag", "---");
    }

    @Override // com.google.android.gms.internal.measurement.Lz95qjo
    public final long aXYSYCVY() {
        return ((Long) ivfTYNl.osx7Pl0E()).longValue();
    }

    @Override // com.google.android.gms.internal.measurement.Lz95qjo
    public final String eLbhX59K() {
        return (String) osx7Pl0E.osx7Pl0E();
    }

    @Override // com.google.android.gms.internal.measurement.Lz95qjo
    public final long eszJ2B0a() {
        return ((Long) zDWsfFRp.osx7Pl0E()).longValue();
    }

    @Override // com.google.android.gms.internal.measurement.Lz95qjo
    public final boolean zDWsfFRp() {
        return ((Boolean) eszJ2B0a.osx7Pl0E()).booleanValue();
    }

    @Override // com.google.android.gms.internal.measurement.Lz95qjo
    public final double zza() {
        return ((Double) eLbhX59K.osx7Pl0E()).doubleValue();
    }

    @Override // com.google.android.gms.internal.measurement.Lz95qjo
    public final long zzb() {
        return ((Long) aXYSYCVY.osx7Pl0E()).longValue();
    }
}
