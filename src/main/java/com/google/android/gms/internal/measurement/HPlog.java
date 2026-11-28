package com.google.android.gms.internal.measurement;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class HPlog implements KsLopZ {
    public static final QFe8e eszJ2B0a;

    static {
        WywG0aI wywG0aIIvfTYNl = new WywG0aI(TjMcvU.eszJ2B0a("com.google.android.gms.measurement")).osx7Pl0E().ivfTYNl();
        wywG0aIIvfTYNl.zDWsfFRp("measurement.collection.enable_session_stitching_token.client.dev", true);
        wywG0aIIvfTYNl.zDWsfFRp("measurement.collection.enable_session_stitching_token.first_open_fix", true);
        eszJ2B0a = wywG0aIIvfTYNl.zDWsfFRp("measurement.session_stitching_token_enabled", false);
        wywG0aIIvfTYNl.zDWsfFRp("measurement.link_sst_to_sid", true);
    }

    @Override // com.google.android.gms.internal.measurement.KsLopZ
    public final boolean zza() {
        return true;
    }

    @Override // com.google.android.gms.internal.measurement.KsLopZ
    public final boolean zzb() {
        return ((Boolean) eszJ2B0a.osx7Pl0E()).booleanValue();
    }
}
