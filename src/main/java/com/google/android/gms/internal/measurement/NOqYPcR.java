package com.google.android.gms.internal.measurement;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class NOqYPcR implements PtCoT {
    public static final QFe8e aXYSYCVY;
    public static final QFe8e eszJ2B0a;

    static {
        WywG0aI wywG0aIIvfTYNl = new WywG0aI(TjMcvU.eszJ2B0a("com.google.android.gms.measurement")).osx7Pl0E().ivfTYNl();
        eszJ2B0a = wywG0aIIvfTYNl.zDWsfFRp("measurement.gbraid_campaign.gbraid.client", false);
        aXYSYCVY = wywG0aIIvfTYNl.zDWsfFRp("measurement.gbraid_campaign.gbraid.service", false);
        wywG0aIIvfTYNl.aXYSYCVY("measurement.id.gbraid_campaign.service", 0L);
    }

    @Override // com.google.android.gms.internal.measurement.PtCoT
    public final boolean eszJ2B0a() {
        return ((Boolean) aXYSYCVY.osx7Pl0E()).booleanValue();
    }

    @Override // com.google.android.gms.internal.measurement.PtCoT
    public final boolean zza() {
        return true;
    }

    @Override // com.google.android.gms.internal.measurement.PtCoT
    public final boolean zzb() {
        return ((Boolean) eszJ2B0a.osx7Pl0E()).booleanValue();
    }
}
