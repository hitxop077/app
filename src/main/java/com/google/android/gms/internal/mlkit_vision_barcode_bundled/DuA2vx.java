package com.google.android.gms.internal.mlkit_vision_barcode_bundled;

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
public final class DuA2vx {
    public static final DuA2vx zza;
    public static final DuA2vx zzb;
    public static final DuA2vx zzc;
    public static final DuA2vx zzd;
    public static final DuA2vx zze;
    public static final DuA2vx zzf;
    public static final DuA2vx zzg;
    public static final DuA2vx zzh;
    public static final DuA2vx zzi;
    public static final DuA2vx zzj;
    private static final /* synthetic */ DuA2vx[] zzk;
    private final Class zzl;

    static {
        DuA2vx duA2vx = new DuA2vx("VOID", 0, Void.class, Void.class, null);
        zza = duA2vx;
        Class cls = Integer.TYPE;
        DuA2vx duA2vx2 = new DuA2vx("INT", 1, cls, Integer.class, 0);
        zzb = duA2vx2;
        DuA2vx duA2vx3 = new DuA2vx("LONG", 2, Long.TYPE, Long.class, 0L);
        zzc = duA2vx3;
        DuA2vx duA2vx4 = new DuA2vx("FLOAT", 3, Float.TYPE, Float.class, Float.valueOf(0.0f));
        zzd = duA2vx4;
        DuA2vx duA2vx5 = new DuA2vx(p497q7.SFMiYa.WEEX_HANSEL_TYPE_DOUBLE, 4, Double.TYPE, Double.class, Double.valueOf(0.0d));
        zze = duA2vx5;
        DuA2vx duA2vx6 = new DuA2vx("BOOLEAN", 5, Boolean.TYPE, Boolean.class, Boolean.FALSE);
        zzf = duA2vx6;
        DuA2vx duA2vx7 = new DuA2vx("STRING", 6, String.class, String.class, "");
        zzg = duA2vx7;
        DuA2vx duA2vx8 = new DuA2vx("BYTE_STRING", 7, CPitRVD.class, CPitRVD.class, CPitRVD.zzb);
        zzh = duA2vx8;
        DuA2vx duA2vx9 = new DuA2vx("ENUM", 8, cls, Integer.class, null);
        zzi = duA2vx9;
        DuA2vx duA2vx10 = new DuA2vx("MESSAGE", 9, Object.class, Object.class, null);
        zzj = duA2vx10;
        zzk = new DuA2vx[]{duA2vx, duA2vx2, duA2vx3, duA2vx4, duA2vx5, duA2vx6, duA2vx7, duA2vx8, duA2vx9, duA2vx10};
    }

    private DuA2vx(String str, int i10, Class cls, Class cls2, Object obj) {
        super(str, i10);
        this.zzl = cls2;
    }

    public static DuA2vx[] values() {
        return (DuA2vx[]) zzk.clone();
    }

    public final Class zza() {
        return this.zzl;
    }
}
