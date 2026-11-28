package com.google.android.gms.internal.measurement;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class UN5kb implements BiWEAZZL {
    public static final QFe8e eszJ2B0a;

    static {
        WywG0aI wywG0aIIvfTYNl = new WywG0aI(TjMcvU.eszJ2B0a("com.google.android.gms.measurement")).osx7Pl0E().ivfTYNl();
        wywG0aIIvfTYNl.zDWsfFRp("measurement.client.consent_state_v1", true);
        wywG0aIIvfTYNl.zDWsfFRp("measurement.client.3p_consent_state_v1", true);
        wywG0aIIvfTYNl.zDWsfFRp("measurement.service.consent_state_v1_W36", true);
        eszJ2B0a = wywG0aIIvfTYNl.aXYSYCVY("measurement.service.storage_consent_support_version", 203600L);
    }

    @Override // com.google.android.gms.internal.measurement.BiWEAZZL
    public final long zza() {
        return ((Long) eszJ2B0a.osx7Pl0E()).longValue();
    }
}
