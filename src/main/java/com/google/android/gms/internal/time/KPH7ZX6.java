package com.google.android.gms.internal.time;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Init of enum field 'zzd' uses external variables
	at jadx.core.dex.visitors.EnumVisitor.createEnumFieldByConstructor(EnumVisitor.java:485)
	at jadx.core.dex.visitors.EnumVisitor.processEnumFieldByRegister(EnumVisitor.java:422)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromFilledArray(EnumVisitor.java:351)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromInsn(EnumVisitor.java:284)
	at jadx.core.dex.visitors.EnumVisitor.convertToEnum(EnumVisitor.java:153)
	at jadx.core.dex.visitors.EnumVisitor.visit(EnumVisitor.java:102)
 */
/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class KPH7ZX6 {
    public static final KPH7ZX6 zza;
    public static final KPH7ZX6 zzb;
    public static final KPH7ZX6 zzc;
    public static final KPH7ZX6 zzd;
    public static final KPH7ZX6 zze;
    public static final KPH7ZX6 zzf;
    public static final KPH7ZX6 zzg;
    public static final KPH7ZX6 zzh;
    public static final KPH7ZX6 zzi;
    public static final KPH7ZX6 zzj;
    private static final KPH7ZX6[] zzk;
    private static final /* synthetic */ KPH7ZX6[] zzl;
    private final char zzm;
    private final KeEzd6Yp zzn;
    private final int zzo;
    private final String zzp;

    static {
        KPH7ZX6 kph7zx6 = new KPH7ZX6("STRING", 0, 's', KeEzd6Yp.GENERAL, "-#", true);
        zza = kph7zx6;
        KPH7ZX6 kph7zx7 = new KPH7ZX6("BOOLEAN", 1, 'b', KeEzd6Yp.BOOLEAN, Ac.RFQ3AA8.GTM_CONSTANTS_SEPERATER, true);
        zzb = kph7zx7;
        KPH7ZX6 kph7zx8 = new KPH7ZX6("CHAR", 2, 'c', KeEzd6Yp.CHARACTER, Ac.RFQ3AA8.GTM_CONSTANTS_SEPERATER, true);
        zzc = kph7zx8;
        KeEzd6Yp keEzd6Yp = KeEzd6Yp.INTEGRAL;
        KPH7ZX6 kph7zx9 = new KPH7ZX6("DECIMAL", 3, 'd', keEzd6Yp, "-0+ ,(", false);
        zzd = kph7zx9;
        KPH7ZX6 kph7zx10 = new KPH7ZX6("OCTAL", 4, 'o', keEzd6Yp, "-#0(", false);
        zze = kph7zx10;
        KPH7ZX6 kph7zx11 = new KPH7ZX6("HEX", 5, 'x', keEzd6Yp, "-#0(", true);
        zzf = kph7zx11;
        KeEzd6Yp keEzd6Yp2 = KeEzd6Yp.FLOAT;
        KPH7ZX6 kph7zx12 = new KPH7ZX6("FLOAT", 6, 'f', keEzd6Yp2, "-#0+ ,(", false);
        zzg = kph7zx12;
        KPH7ZX6 kph7zx13 = new KPH7ZX6("EXPONENT", 7, 'e', keEzd6Yp2, "-#0+ (", true);
        zzh = kph7zx13;
        KPH7ZX6 kph7zx14 = new KPH7ZX6("GENERAL", 8, 'g', keEzd6Yp2, "-0+ ,(", true);
        zzi = kph7zx14;
        KPH7ZX6 kph7zx15 = new KPH7ZX6("EXPONENT_HEX", 9, 'a', keEzd6Yp2, "-#0+ ", true);
        zzj = kph7zx15;
        zzl = new KPH7ZX6[]{kph7zx6, kph7zx7, kph7zx8, kph7zx9, kph7zx10, kph7zx11, kph7zx12, kph7zx13, kph7zx14, kph7zx15};
        zzk = new KPH7ZX6[26];
        for (KPH7ZX6 kph7zx16 : values()) {
            zzk[zzf(kph7zx16.zzm)] = kph7zx16;
        }
    }

    private KPH7ZX6(String str, int i10, char c10, KeEzd6Yp keEzd6Yp, String str2, boolean z10) {
        super(str, i10);
        this.zzm = c10;
        this.zzn = keEzd6Yp;
        this.zzo = S9Hj6Bxi.zDWsfFRp(str2, z10);
        this.zzp = Ac.RFQ3AA8.GTM_LABEL_PERCENTAGE + c10;
    }

    public static KPH7ZX6[] values() {
        return (KPH7ZX6[]) zzl.clone();
    }

    public static KPH7ZX6 zzc(char c10) {
        KPH7ZX6 kph7zx6 = zzk[zzf(c10)];
        if ((c10 & ' ') != 0) {
            return kph7zx6;
        }
        if (kph7zx6 == null || (kph7zx6.zzo & 128) == 0) {
            return null;
        }
        return kph7zx6;
    }

    private static int zzf(char c10) {
        return (c10 | ' ') - 97;
    }

    public final char zza() {
        return this.zzm;
    }

    public final int zzb() {
        return this.zzo;
    }

    public final KeEzd6Yp zzd() {
        return this.zzn;
    }

    public final String zze() {
        return this.zzp;
    }
}
