package com.google.android.gms.internal.measurement;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class CIAsrc implements HQRep {
    public static final QFe8e aXYSYCVY;
    public static final QFe8e eszJ2B0a;

    static {
        WywG0aI wywG0aIIvfTYNl = new WywG0aI(TjMcvU.eszJ2B0a("com.google.android.gms.measurement")).osx7Pl0E().ivfTYNl();
        eszJ2B0a = wywG0aIIvfTYNl.zDWsfFRp("measurement.set_default_event_parameters_propagate_clear.client.dev", false);
        aXYSYCVY = wywG0aIIvfTYNl.zDWsfFRp("measurement.set_default_event_parameters_propagate_clear.service", false);
    }

    @Override // com.google.android.gms.internal.measurement.HQRep
    public final boolean zza() {
        return ((Boolean) eszJ2B0a.osx7Pl0E()).booleanValue();
    }

    @Override // com.google.android.gms.internal.measurement.HQRep
    public final boolean zzb() {
        return ((Boolean) aXYSYCVY.osx7Pl0E()).booleanValue();
    }
}
