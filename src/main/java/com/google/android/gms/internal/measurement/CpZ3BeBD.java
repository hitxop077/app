package com.google.android.gms.internal.measurement;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class CpZ3BeBD implements V5yw5Kcl {
    public static final QFe8e eszJ2B0a;

    static {
        WywG0aI wywG0aIIvfTYNl = new WywG0aI(TjMcvU.eszJ2B0a("com.google.android.gms.measurement")).osx7Pl0E().ivfTYNl();
        wywG0aIIvfTYNl.zDWsfFRp("measurement.sdk.collection.enable_extend_user_property_size", true);
        wywG0aIIvfTYNl.zDWsfFRp("measurement.sdk.collection.last_deep_link_referrer2", true);
        eszJ2B0a = wywG0aIIvfTYNl.zDWsfFRp("measurement.sdk.collection.last_deep_link_referrer_campaign2", false);
        wywG0aIIvfTYNl.aXYSYCVY("measurement.id.sdk.collection.last_deep_link_referrer2", 0L);
    }

    @Override // com.google.android.gms.internal.measurement.V5yw5Kcl
    public final boolean zza() {
        return ((Boolean) eszJ2B0a.osx7Pl0E()).booleanValue();
    }
}
