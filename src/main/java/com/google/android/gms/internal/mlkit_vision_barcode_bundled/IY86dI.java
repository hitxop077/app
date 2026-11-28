package com.google.android.gms.internal.mlkit_vision_barcode_bundled;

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
public final class IY86dI {
    public static final IY86dI zza;
    public static final IY86dI zzb;
    public static final IY86dI zzc;
    public static final IY86dI zzd;
    public static final IY86dI zze;
    public static final IY86dI zzf;
    public static final IY86dI zzg;
    public static final IY86dI zzh;
    public static final IY86dI zzi;
    public static final IY86dI zzj;
    public static final IY86dI zzk;
    public static final IY86dI zzl;
    public static final IY86dI zzm;
    public static final IY86dI zzn;
    public static final IY86dI zzo;
    public static final IY86dI zzp;
    public static final IY86dI zzq;
    public static final IY86dI zzr;
    private static final /* synthetic */ IY86dI[] zzs;
    private final Sg6cNNJ zzt;

    static {
        IY86dI iY86dI = new IY86dI(p497q7.SFMiYa.WEEX_HANSEL_TYPE_DOUBLE, 0, Sg6cNNJ.DOUBLE, 1);
        zza = iY86dI;
        IY86dI iY86dI2 = new IY86dI("FLOAT", 1, Sg6cNNJ.FLOAT, 5);
        zzb = iY86dI2;
        Sg6cNNJ sg6cNNJ = Sg6cNNJ.LONG;
        IY86dI iY86dI3 = new IY86dI("INT64", 2, sg6cNNJ, 0);
        zzc = iY86dI3;
        IY86dI iY86dI4 = new IY86dI("UINT64", 3, sg6cNNJ, 0);
        zzd = iY86dI4;
        Sg6cNNJ sg6cNNJ2 = Sg6cNNJ.INT;
        IY86dI iY86dI5 = new IY86dI("INT32", 4, sg6cNNJ2, 0);
        zze = iY86dI5;
        IY86dI iY86dI6 = new IY86dI("FIXED64", 5, sg6cNNJ, 1);
        zzf = iY86dI6;
        IY86dI iY86dI7 = new IY86dI("FIXED32", 6, sg6cNNJ2, 5);
        zzg = iY86dI7;
        IY86dI iY86dI8 = new IY86dI("BOOL", 7, Sg6cNNJ.BOOLEAN, 0);
        zzh = iY86dI8;
        IY86dI iY86dI9 = new IY86dI("STRING", 8, Sg6cNNJ.STRING, 2);
        zzi = iY86dI9;
        Sg6cNNJ sg6cNNJ3 = Sg6cNNJ.MESSAGE;
        IY86dI iY86dI10 = new IY86dI("GROUP", 9, sg6cNNJ3, 3);
        zzj = iY86dI10;
        IY86dI iY86dI11 = new IY86dI("MESSAGE", 10, sg6cNNJ3, 2);
        zzk = iY86dI11;
        IY86dI iY86dI12 = new IY86dI("BYTES", 11, Sg6cNNJ.BYTE_STRING, 2);
        zzl = iY86dI12;
        IY86dI iY86dI13 = new IY86dI("UINT32", 12, sg6cNNJ2, 0);
        zzm = iY86dI13;
        IY86dI iY86dI14 = new IY86dI("ENUM", 13, Sg6cNNJ.ENUM, 0);
        zzn = iY86dI14;
        IY86dI iY86dI15 = new IY86dI("SFIXED32", 14, sg6cNNJ2, 5);
        zzo = iY86dI15;
        IY86dI iY86dI16 = new IY86dI("SFIXED64", 15, sg6cNNJ, 1);
        zzp = iY86dI16;
        IY86dI iY86dI17 = new IY86dI("SINT32", 16, sg6cNNJ2, 0);
        zzq = iY86dI17;
        IY86dI iY86dI18 = new IY86dI("SINT64", 17, sg6cNNJ, 0);
        zzr = iY86dI18;
        zzs = new IY86dI[]{iY86dI, iY86dI2, iY86dI3, iY86dI4, iY86dI5, iY86dI6, iY86dI7, iY86dI8, iY86dI9, iY86dI10, iY86dI11, iY86dI12, iY86dI13, iY86dI14, iY86dI15, iY86dI16, iY86dI17, iY86dI18};
    }

    private IY86dI(String str, int i10, Sg6cNNJ sg6cNNJ, int i11) {
        super(str, i10);
        this.zzt = sg6cNNJ;
    }

    public static IY86dI[] values() {
        return (IY86dI[]) zzs.clone();
    }

    public final Sg6cNNJ zza() {
        return this.zzt;
    }
}
