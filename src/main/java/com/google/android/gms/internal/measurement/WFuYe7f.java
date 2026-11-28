package com.google.android.gms.internal.measurement;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class WFuYe7f implements BD4iT {
    public static final QFe8e aXYSYCVY;
    public static final QFe8e eLbhX59K;
    public static final QFe8e eszJ2B0a;

    static {
        WywG0aI wywG0aIIvfTYNl = new WywG0aI(TjMcvU.eszJ2B0a("com.google.android.gms.measurement")).osx7Pl0E().ivfTYNl();
        wywG0aIIvfTYNl.zDWsfFRp("measurement.service.audience.fix_skip_audience_with_failed_filters", true);
        eszJ2B0a = wywG0aIIvfTYNl.zDWsfFRp("measurement.audience.refresh_event_count_filters_timestamp", false);
        aXYSYCVY = wywG0aIIvfTYNl.zDWsfFRp("measurement.audience.use_bundle_end_timestamp_for_non_sequence_property_filters", false);
        eLbhX59K = wywG0aIIvfTYNl.zDWsfFRp("measurement.audience.use_bundle_timestamp_for_event_count_filters", false);
    }

    @Override // com.google.android.gms.internal.measurement.BD4iT
    public final boolean aXYSYCVY() {
        return ((Boolean) eLbhX59K.osx7Pl0E()).booleanValue();
    }

    @Override // com.google.android.gms.internal.measurement.BD4iT
    public final boolean eszJ2B0a() {
        return ((Boolean) aXYSYCVY.osx7Pl0E()).booleanValue();
    }

    @Override // com.google.android.gms.internal.measurement.BD4iT
    public final boolean zza() {
        return true;
    }

    @Override // com.google.android.gms.internal.measurement.BD4iT
    public final boolean zzb() {
        return ((Boolean) eszJ2B0a.osx7Pl0E()).booleanValue();
    }
}
