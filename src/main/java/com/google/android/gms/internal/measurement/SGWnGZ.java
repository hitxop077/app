package com.google.android.gms.internal.measurement;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class SGWnGZ implements QOSZnybR {
    public static final QFe8e aXYSYCVY;
    public static final QFe8e eLbhX59K;
    public static final QFe8e eszJ2B0a;
    public static final QFe8e zDWsfFRp;

    static {
        WywG0aI wywG0aIIvfTYNl = new WywG0aI(TjMcvU.eszJ2B0a("com.google.android.gms.measurement")).osx7Pl0E().ivfTYNl();
        eszJ2B0a = wywG0aIIvfTYNl.zDWsfFRp("measurement.consent.stop_reset_on_storage_denied.client", true);
        aXYSYCVY = wywG0aIIvfTYNl.zDWsfFRp("measurement.consent.stop_reset_on_storage_denied.service", true);
        eLbhX59K = wywG0aIIvfTYNl.zDWsfFRp("measurement.consent.scrub_audience_data_analytics_consent", true);
        zDWsfFRp = wywG0aIIvfTYNl.zDWsfFRp("measurement.consent.fix_first_open_count_from_snapshot", true);
    }

    @Override // com.google.android.gms.internal.measurement.QOSZnybR
    public final boolean aXYSYCVY() {
        return ((Boolean) eLbhX59K.osx7Pl0E()).booleanValue();
    }

    @Override // com.google.android.gms.internal.measurement.QOSZnybR
    public final boolean eLbhX59K() {
        return ((Boolean) zDWsfFRp.osx7Pl0E()).booleanValue();
    }

    @Override // com.google.android.gms.internal.measurement.QOSZnybR
    public final boolean eszJ2B0a() {
        return ((Boolean) aXYSYCVY.osx7Pl0E()).booleanValue();
    }

    @Override // com.google.android.gms.internal.measurement.QOSZnybR
    public final boolean zza() {
        return true;
    }

    @Override // com.google.android.gms.internal.measurement.QOSZnybR
    public final boolean zzb() {
        return ((Boolean) eszJ2B0a.osx7Pl0E()).booleanValue();
    }
}
