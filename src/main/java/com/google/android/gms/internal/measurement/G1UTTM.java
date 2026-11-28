package com.google.android.gms.internal.measurement;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class G1UTTM implements Xn7Cv {
    public static final QFe8e aXYSYCVY;
    public static final QFe8e eLbhX59K;
    public static final QFe8e eszJ2B0a;
    public static final QFe8e zDWsfFRp;

    static {
        WywG0aI wywG0aIIvfTYNl = new WywG0aI(TjMcvU.eszJ2B0a("com.google.android.gms.measurement")).osx7Pl0E().ivfTYNl();
        eszJ2B0a = wywG0aIIvfTYNl.zDWsfFRp("measurement.sgtm.google_signal.enable", false);
        aXYSYCVY = wywG0aIIvfTYNl.zDWsfFRp("measurement.sgtm.preview_mode_enabled", true);
        eLbhX59K = wywG0aIIvfTYNl.zDWsfFRp("measurement.sgtm.service", true);
        zDWsfFRp = wywG0aIIvfTYNl.zDWsfFRp("measurement.sgtm.upload_queue", false);
        wywG0aIIvfTYNl.aXYSYCVY("measurement.id.sgtm", 0L);
    }

    @Override // com.google.android.gms.internal.measurement.Xn7Cv
    public final boolean aXYSYCVY() {
        return ((Boolean) eLbhX59K.osx7Pl0E()).booleanValue();
    }

    @Override // com.google.android.gms.internal.measurement.Xn7Cv
    public final boolean eLbhX59K() {
        return ((Boolean) zDWsfFRp.osx7Pl0E()).booleanValue();
    }

    @Override // com.google.android.gms.internal.measurement.Xn7Cv
    public final boolean eszJ2B0a() {
        return ((Boolean) aXYSYCVY.osx7Pl0E()).booleanValue();
    }

    @Override // com.google.android.gms.internal.measurement.Xn7Cv
    public final boolean zza() {
        return true;
    }

    @Override // com.google.android.gms.internal.measurement.Xn7Cv
    public final boolean zzb() {
        return ((Boolean) eszJ2B0a.osx7Pl0E()).booleanValue();
    }
}
