package com.google.android.gms.internal.measurement;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Init of enum field 'zzb' uses external variables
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
public final class IFn8JoK {
    public static final IFn8JoK zza;
    public static final IFn8JoK zzb;
    public static final IFn8JoK zzc;
    public static final IFn8JoK zzd;
    public static final IFn8JoK zze;
    public static final IFn8JoK zzf;
    public static final IFn8JoK zzg;
    public static final IFn8JoK zzh;
    public static final IFn8JoK zzi;
    public static final IFn8JoK zzj;
    private static final /* synthetic */ IFn8JoK[] zzk;
    private final Class<?> zzl;

    static {
        IFn8JoK iFn8JoK = new IFn8JoK("VOID", 0, Void.class, Void.class, null);
        zza = iFn8JoK;
        Class cls = Integer.TYPE;
        IFn8JoK iFn8JoK2 = new IFn8JoK("INT", 1, cls, Integer.class, 0);
        zzb = iFn8JoK2;
        IFn8JoK iFn8JoK3 = new IFn8JoK("LONG", 2, Long.TYPE, Long.class, 0L);
        zzc = iFn8JoK3;
        IFn8JoK iFn8JoK4 = new IFn8JoK("FLOAT", 3, Float.TYPE, Float.class, Float.valueOf(0.0f));
        zzd = iFn8JoK4;
        IFn8JoK iFn8JoK5 = new IFn8JoK(p497q7.SFMiYa.WEEX_HANSEL_TYPE_DOUBLE, 4, Double.TYPE, Double.class, Double.valueOf(0.0d));
        zze = iFn8JoK5;
        IFn8JoK iFn8JoK6 = new IFn8JoK("BOOLEAN", 5, Boolean.TYPE, Boolean.class, Boolean.FALSE);
        zzf = iFn8JoK6;
        IFn8JoK iFn8JoK7 = new IFn8JoK("STRING", 6, String.class, String.class, "");
        zzg = iFn8JoK7;
        IFn8JoK iFn8JoK8 = new IFn8JoK("BYTE_STRING", 7, QYn9P.class, QYn9P.class, QYn9P.zza);
        zzh = iFn8JoK8;
        IFn8JoK iFn8JoK9 = new IFn8JoK("ENUM", 8, cls, Integer.class, null);
        zzi = iFn8JoK9;
        IFn8JoK iFn8JoK10 = new IFn8JoK("MESSAGE", 9, Object.class, Object.class, null);
        zzj = iFn8JoK10;
        zzk = new IFn8JoK[]{iFn8JoK, iFn8JoK2, iFn8JoK3, iFn8JoK4, iFn8JoK5, iFn8JoK6, iFn8JoK7, iFn8JoK8, iFn8JoK9, iFn8JoK10};
    }

    private IFn8JoK(String str, int i10, Class cls, Class cls2, Object obj) {
        super(str, i10);
        this.zzl = cls2;
    }

    public static IFn8JoK[] values() {
        return (IFn8JoK[]) zzk.clone();
    }

    public final Class<?> zza() {
        return this.zzl;
    }
}
