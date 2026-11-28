package com.google.android.gms.internal.measurement;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class U6RZ0emy implements P7pO8sMu {
    public static final QFe8e aXYSYCVY;
    public static final QFe8e eszJ2B0a;

    static {
        WywG0aI wywG0aIIvfTYNl = new WywG0aI(TjMcvU.eszJ2B0a("com.google.android.gms.measurement")).osx7Pl0E().ivfTYNl();
        wywG0aIIvfTYNl.zDWsfFRp("measurement.dma_consent.client", true);
        wywG0aIIvfTYNl.zDWsfFRp("measurement.dma_consent.client_bow_check2", true);
        wywG0aIIvfTYNl.zDWsfFRp("measurement.dma_consent.separate_service_calls_fix", true);
        wywG0aIIvfTYNl.zDWsfFRp("measurement.dma_consent.service", true);
        eszJ2B0a = wywG0aIIvfTYNl.zDWsfFRp("measurement.dma_consent.service_database_update_fix", true);
        wywG0aIIvfTYNl.zDWsfFRp("measurement.dma_consent.service_dcu_event", true);
        aXYSYCVY = wywG0aIIvfTYNl.zDWsfFRp("measurement.dma_consent.service_dcu_event2", true);
        wywG0aIIvfTYNl.zDWsfFRp("measurement.dma_consent.service_npa_remote_default", true);
        wywG0aIIvfTYNl.zDWsfFRp("measurement.dma_consent.service_split_batch_on_consent", true);
        wywG0aIIvfTYNl.zDWsfFRp("measurement.dma_consent.set_consent_inline_on_worker", true);
    }

    @Override // com.google.android.gms.internal.measurement.P7pO8sMu
    public final boolean zza() {
        return ((Boolean) eszJ2B0a.osx7Pl0E()).booleanValue();
    }

    @Override // com.google.android.gms.internal.measurement.P7pO8sMu
    public final boolean zzb() {
        return ((Boolean) aXYSYCVY.osx7Pl0E()).booleanValue();
    }
}
