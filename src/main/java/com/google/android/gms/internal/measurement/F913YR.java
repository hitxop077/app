package com.google.android.gms.internal.measurement;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Init of enum field 'zzc' uses external variables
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
public class F913YR {
    public static final F913YR zza;
    public static final F913YR zzb;
    public static final F913YR zzc;
    public static final F913YR zzd;
    public static final F913YR zze;
    public static final F913YR zzf;
    public static final F913YR zzg;
    public static final F913YR zzh;
    public static final F913YR zzi;
    public static final F913YR zzj;
    public static final F913YR zzk;
    public static final F913YR zzl;
    public static final F913YR zzm;
    public static final F913YR zzn;
    public static final F913YR zzo;
    public static final F913YR zzp;
    public static final F913YR zzq;
    public static final F913YR zzr;
    private static final /* synthetic */ F913YR[] zzs;
    private final FZuAE74 zzt;
    private final int zzu;

    static {
        F913YR f913yr = new F913YR(p497q7.SFMiYa.WEEX_HANSEL_TYPE_DOUBLE, 0, FZuAE74.DOUBLE, 1);
        zza = f913yr;
        F913YR f913yr2 = new F913YR("FLOAT", 1, FZuAE74.FLOAT, 5);
        zzb = f913yr2;
        FZuAE74 fZuAE74 = FZuAE74.LONG;
        F913YR f913yr3 = new F913YR("INT64", 2, fZuAE74, 0);
        zzc = f913yr3;
        F913YR f913yr4 = new F913YR("UINT64", 3, fZuAE74, 0);
        zzd = f913yr4;
        FZuAE74 fZuAE75 = FZuAE74.INT;
        F913YR f913yr5 = new F913YR("INT32", 4, fZuAE75, 0);
        zze = f913yr5;
        F913YR f913yr6 = new F913YR("FIXED64", 5, fZuAE74, 1);
        zzf = f913yr6;
        F913YR f913yr7 = new F913YR("FIXED32", 6, fZuAE75, 5);
        zzg = f913yr7;
        F913YR f913yr8 = new F913YR("BOOL", 7, FZuAE74.BOOLEAN, 0);
        zzh = f913yr8;
        O9jrG2 o9jrG2 = new O9jrG2("STRING", FZuAE74.STRING);
        zzi = o9jrG2;
        FZuAE74 fZuAE76 = FZuAE74.MESSAGE;
        RxOSikXE rxOSikXE = new RxOSikXE("GROUP", fZuAE76);
        zzj = rxOSikXE;
        Pajtr pajtr = new Pajtr("MESSAGE", fZuAE76);
        zzk = pajtr;
        XgF5KhJB xgF5KhJB = new XgF5KhJB("BYTES", FZuAE74.BYTE_STRING);
        zzl = xgF5KhJB;
        F913YR f913yr9 = new F913YR("UINT32", 12, fZuAE75, 0);
        zzm = f913yr9;
        F913YR f913yr10 = new F913YR("ENUM", 13, FZuAE74.ENUM, 0);
        zzn = f913yr10;
        F913YR f913yr11 = new F913YR("SFIXED32", 14, fZuAE75, 5);
        zzo = f913yr11;
        F913YR f913yr12 = new F913YR("SFIXED64", 15, fZuAE74, 1);
        zzp = f913yr12;
        F913YR f913yr13 = new F913YR("SINT32", 16, fZuAE75, 0);
        zzq = f913yr13;
        F913YR f913yr14 = new F913YR("SINT64", 17, fZuAE74, 0);
        zzr = f913yr14;
        zzs = new F913YR[]{f913yr, f913yr2, f913yr3, f913yr4, f913yr5, f913yr6, f913yr7, f913yr8, o9jrG2, rxOSikXE, pajtr, xgF5KhJB, f913yr9, f913yr10, f913yr11, f913yr12, f913yr13, f913yr14};
    }

    public static F913YR[] values() {
        return (F913YR[]) zzs.clone();
    }

    public final int zza() {
        return this.zzu;
    }

    public final FZuAE74 zzb() {
        return this.zzt;
    }

    private F913YR(String str, int i10, FZuAE74 fZuAE74, int i11) {
        super(str, i10);
        this.zzt = fZuAE74;
        this.zzu = i11;
    }
}
