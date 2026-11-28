package com.google.android.gms.internal.measurement;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class Ob1LI9Ui implements APwJ2z {
    public static final QFe8e aXYSYCVY;
    public static final QFe8e eszJ2B0a;

    static {
        WywG0aI wywG0aIIvfTYNl = new WywG0aI(TjMcvU.eszJ2B0a("com.google.android.gms.measurement")).osx7Pl0E().ivfTYNl();
        eszJ2B0a = wywG0aIIvfTYNl.zDWsfFRp("measurement.set_default_event_parameters_with_backfill.client.dev", false);
        aXYSYCVY = wywG0aIIvfTYNl.zDWsfFRp("measurement.set_default_event_parameters_with_backfill.service", false);
    }

    @Override // com.google.android.gms.internal.measurement.APwJ2z
    public final boolean eszJ2B0a() {
        return ((Boolean) aXYSYCVY.osx7Pl0E()).booleanValue();
    }

    @Override // com.google.android.gms.internal.measurement.APwJ2z
    public final boolean zza() {
        return true;
    }

    @Override // com.google.android.gms.internal.measurement.APwJ2z
    public final boolean zzb() {
        return ((Boolean) eszJ2B0a.osx7Pl0E()).booleanValue();
    }
}
