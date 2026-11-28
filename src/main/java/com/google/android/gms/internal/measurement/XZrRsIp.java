package com.google.android.gms.internal.measurement;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class XZrRsIp implements WwUhR {
    public static final QFe8e aXYSYCVY;
    public static final QFe8e eLbhX59K;
    public static final QFe8e eszJ2B0a;

    static {
        WywG0aI wywG0aIIvfTYNl = new WywG0aI(TjMcvU.eszJ2B0a("com.google.android.gms.measurement")).osx7Pl0E().ivfTYNl();
        wywG0aIIvfTYNl.zDWsfFRp("measurement.client.ad_id_consent_fix", true);
        wywG0aIIvfTYNl.zDWsfFRp("measurement.service.consent.aiid_reset_fix", false);
        wywG0aIIvfTYNl.zDWsfFRp("measurement.service.consent.aiid_reset_fix2", true);
        eszJ2B0a = wywG0aIIvfTYNl.zDWsfFRp("measurement.service.consent.app_start_fix", true);
        aXYSYCVY = wywG0aIIvfTYNl.zDWsfFRp("measurement.service.consent.params_on_fx", true);
        eLbhX59K = wywG0aIIvfTYNl.zDWsfFRp("measurement.service.consent.pfo_on_fx", true);
    }

    @Override // com.google.android.gms.internal.measurement.WwUhR
    public final boolean eszJ2B0a() {
        return ((Boolean) eLbhX59K.osx7Pl0E()).booleanValue();
    }

    @Override // com.google.android.gms.internal.measurement.WwUhR
    public final boolean zza() {
        return ((Boolean) eszJ2B0a.osx7Pl0E()).booleanValue();
    }

    @Override // com.google.android.gms.internal.measurement.WwUhR
    public final boolean zzb() {
        return ((Boolean) aXYSYCVY.osx7Pl0E()).booleanValue();
    }
}
