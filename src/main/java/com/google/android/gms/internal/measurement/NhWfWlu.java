package com.google.android.gms.internal.measurement;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class NhWfWlu implements ELNnP {
    public static final QFe8e aXYSYCVY;
    public static final QFe8e eszJ2B0a;

    static {
        WywG0aI wywG0aIIvfTYNl = new WywG0aI(TjMcvU.eszJ2B0a("com.google.android.gms.measurement")).osx7Pl0E().ivfTYNl();
        wywG0aIIvfTYNl.zDWsfFRp("measurement.client.sessions.background_sessions_enabled", true);
        eszJ2B0a = wywG0aIIvfTYNl.zDWsfFRp("measurement.client.sessions.enable_fix_background_engagement", false);
        wywG0aIIvfTYNl.zDWsfFRp("measurement.client.sessions.immediate_start_enabled_foreground", true);
        aXYSYCVY = wywG0aIIvfTYNl.zDWsfFRp("measurement.client.sessions.enable_pause_engagement_in_background", true);
        wywG0aIIvfTYNl.zDWsfFRp("measurement.client.sessions.remove_expired_session_properties_enabled", true);
        wywG0aIIvfTYNl.zDWsfFRp("measurement.client.sessions.session_id_enabled", true);
        wywG0aIIvfTYNl.aXYSYCVY("measurement.id.client.sessions.enable_fix_background_engagement", 0L);
    }

    @Override // com.google.android.gms.internal.measurement.ELNnP
    public final boolean zza() {
        return ((Boolean) eszJ2B0a.osx7Pl0E()).booleanValue();
    }

    @Override // com.google.android.gms.internal.measurement.ELNnP
    public final boolean zzb() {
        return ((Boolean) aXYSYCVY.osx7Pl0E()).booleanValue();
    }
}
