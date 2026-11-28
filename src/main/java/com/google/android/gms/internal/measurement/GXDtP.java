package com.google.android.gms.internal.measurement;

import hby71.NwCF.cGjUweLtXwkulA;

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
public final class GXDtP {
    public static final GXDtP zza;
    private static final GXDtP zzaa;
    private static final GXDtP zzab;
    private static final GXDtP zzac;
    private static final GXDtP zzad;
    private static final GXDtP zzae;
    private static final GXDtP zzaf;
    private static final GXDtP zzag;
    private static final GXDtP zzah;
    private static final GXDtP zzai;
    private static final GXDtP zzaj;
    private static final GXDtP zzak;
    private static final GXDtP zzal;
    private static final GXDtP zzam;
    private static final GXDtP zzan;
    private static final GXDtP zzao;
    private static final GXDtP zzap;
    private static final GXDtP zzaq;
    private static final GXDtP zzar;
    private static final GXDtP zzas;
    private static final GXDtP zzat;
    private static final GXDtP zzau;
    private static final GXDtP zzav;
    private static final GXDtP zzaw;
    private static final GXDtP zzax;
    private static final GXDtP zzay;
    private static final GXDtP[] zzaz;
    public static final GXDtP zzb;
    private static final /* synthetic */ GXDtP[] zzba;
    private static final GXDtP zzc;
    private static final GXDtP zzd;
    private static final GXDtP zze;
    private static final GXDtP zzf;
    private static final GXDtP zzg;
    private static final GXDtP zzh;
    private static final GXDtP zzi;
    private static final GXDtP zzj;
    private static final GXDtP zzk;
    private static final GXDtP zzl;
    private static final GXDtP zzm;
    private static final GXDtP zzn;
    private static final GXDtP zzo;
    private static final GXDtP zzp;
    private static final GXDtP zzq;
    private static final GXDtP zzr;
    private static final GXDtP zzs;
    private static final GXDtP zzt;
    private static final GXDtP zzu;
    private static final GXDtP zzv;
    private static final GXDtP zzw;
    private static final GXDtP zzx;
    private static final GXDtP zzy;
    private static final GXDtP zzz;
    private final int zzbb;

    private GXDtP(String str, int i10, int i11, B7bW3g b7bW3g, IFn8JoK iFn8JoK) {
        super(str, i10);
        this.zzbb = i11;
        int iOrdinal = b7bW3g.ordinal();
        if (iOrdinal == 1 || iOrdinal == 3) {
            iFn8JoK.zza();
        }
        if (b7bW3g == B7bW3g.SCALAR) {
            int i12 = FkAZ9SA.eszJ2B0a[iFn8JoK.ordinal()];
        }
    }

    public static GXDtP[] values() {
        return (GXDtP[]) zzba.clone();
    }

    public final int zza() {
        return this.zzbb;
    }

    static {
        B7bW3g b7bW3g = B7bW3g.SCALAR;
        IFn8JoK iFn8JoK = IFn8JoK.zze;
        GXDtP gXDtP = new GXDtP(p497q7.SFMiYa.WEEX_HANSEL_TYPE_DOUBLE, 0, 0, b7bW3g, iFn8JoK);
        zzc = gXDtP;
        IFn8JoK iFn8JoK2 = IFn8JoK.zzd;
        GXDtP gXDtP2 = new GXDtP("FLOAT", 1, 1, b7bW3g, iFn8JoK2);
        zzd = gXDtP2;
        IFn8JoK iFn8JoK3 = IFn8JoK.zzc;
        GXDtP gXDtP3 = new GXDtP("INT64", 2, 2, b7bW3g, iFn8JoK3);
        zze = gXDtP3;
        GXDtP gXDtP4 = new GXDtP("UINT64", 3, 3, b7bW3g, iFn8JoK3);
        zzf = gXDtP4;
        IFn8JoK iFn8JoK4 = IFn8JoK.zzb;
        GXDtP gXDtP5 = new GXDtP("INT32", 4, 4, b7bW3g, iFn8JoK4);
        zzg = gXDtP5;
        GXDtP gXDtP6 = new GXDtP("FIXED64", 5, 5, b7bW3g, iFn8JoK3);
        zzh = gXDtP6;
        GXDtP gXDtP7 = new GXDtP("FIXED32", 6, 6, b7bW3g, iFn8JoK4);
        zzi = gXDtP7;
        IFn8JoK iFn8JoK5 = IFn8JoK.zzf;
        GXDtP gXDtP8 = new GXDtP("BOOL", 7, 7, b7bW3g, iFn8JoK5);
        zzj = gXDtP8;
        IFn8JoK iFn8JoK6 = IFn8JoK.zzg;
        GXDtP gXDtP9 = new GXDtP("STRING", 8, 8, b7bW3g, iFn8JoK6);
        zzk = gXDtP9;
        IFn8JoK iFn8JoK7 = IFn8JoK.zzj;
        GXDtP gXDtP10 = new GXDtP("MESSAGE", 9, 9, b7bW3g, iFn8JoK7);
        zzl = gXDtP10;
        IFn8JoK iFn8JoK8 = IFn8JoK.zzh;
        GXDtP gXDtP11 = new GXDtP("BYTES", 10, 10, b7bW3g, iFn8JoK8);
        zzm = gXDtP11;
        GXDtP gXDtP12 = new GXDtP("UINT32", 11, 11, b7bW3g, iFn8JoK4);
        zzn = gXDtP12;
        IFn8JoK iFn8JoK9 = IFn8JoK.zzi;
        GXDtP gXDtP13 = new GXDtP("ENUM", 12, 12, b7bW3g, iFn8JoK9);
        zzo = gXDtP13;
        GXDtP gXDtP14 = new GXDtP("SFIXED32", 13, 13, b7bW3g, iFn8JoK4);
        zzp = gXDtP14;
        GXDtP gXDtP15 = new GXDtP("SFIXED64", 14, 14, b7bW3g, iFn8JoK3);
        zzq = gXDtP15;
        GXDtP gXDtP16 = new GXDtP("SINT32", 15, 15, b7bW3g, iFn8JoK4);
        zzr = gXDtP16;
        GXDtP gXDtP17 = new GXDtP("SINT64", 16, 16, b7bW3g, iFn8JoK3);
        zzs = gXDtP17;
        GXDtP gXDtP18 = new GXDtP("GROUP", 17, 17, b7bW3g, iFn8JoK7);
        zzt = gXDtP18;
        B7bW3g b7bW3g2 = B7bW3g.VECTOR;
        GXDtP gXDtP19 = new GXDtP(cGjUweLtXwkulA.qOdxgs, 18, 18, b7bW3g2, iFn8JoK);
        zzu = gXDtP19;
        GXDtP gXDtP20 = new GXDtP("FLOAT_LIST", 19, 19, b7bW3g2, iFn8JoK2);
        zzv = gXDtP20;
        GXDtP gXDtP21 = new GXDtP("INT64_LIST", 20, 20, b7bW3g2, iFn8JoK3);
        zzw = gXDtP21;
        GXDtP gXDtP22 = new GXDtP("UINT64_LIST", 21, 21, b7bW3g2, iFn8JoK3);
        zzx = gXDtP22;
        GXDtP gXDtP23 = new GXDtP("INT32_LIST", 22, 22, b7bW3g2, iFn8JoK4);
        zzy = gXDtP23;
        GXDtP gXDtP24 = new GXDtP("FIXED64_LIST", 23, 23, b7bW3g2, iFn8JoK3);
        zzz = gXDtP24;
        GXDtP gXDtP25 = new GXDtP("FIXED32_LIST", 24, 24, b7bW3g2, iFn8JoK4);
        zzaa = gXDtP25;
        GXDtP gXDtP26 = new GXDtP("BOOL_LIST", 25, 25, b7bW3g2, iFn8JoK5);
        zzab = gXDtP26;
        GXDtP gXDtP27 = new GXDtP("STRING_LIST", 26, 26, b7bW3g2, iFn8JoK6);
        zzac = gXDtP27;
        GXDtP gXDtP28 = new GXDtP("MESSAGE_LIST", 27, 27, b7bW3g2, iFn8JoK7);
        zzad = gXDtP28;
        GXDtP gXDtP29 = new GXDtP("BYTES_LIST", 28, 28, b7bW3g2, iFn8JoK8);
        zzae = gXDtP29;
        GXDtP gXDtP30 = new GXDtP("UINT32_LIST", 29, 29, b7bW3g2, iFn8JoK4);
        zzaf = gXDtP30;
        GXDtP gXDtP31 = new GXDtP("ENUM_LIST", 30, 30, b7bW3g2, iFn8JoK9);
        zzag = gXDtP31;
        GXDtP gXDtP32 = new GXDtP("SFIXED32_LIST", 31, 31, b7bW3g2, iFn8JoK4);
        zzah = gXDtP32;
        GXDtP gXDtP33 = new GXDtP("SFIXED64_LIST", 32, 32, b7bW3g2, iFn8JoK3);
        zzai = gXDtP33;
        GXDtP gXDtP34 = new GXDtP("SINT32_LIST", 33, 33, b7bW3g2, iFn8JoK4);
        zzaj = gXDtP34;
        GXDtP gXDtP35 = new GXDtP("SINT64_LIST", 34, 34, b7bW3g2, iFn8JoK3);
        zzak = gXDtP35;
        B7bW3g b7bW3g3 = B7bW3g.PACKED_VECTOR;
        GXDtP gXDtP36 = new GXDtP("DOUBLE_LIST_PACKED", 35, 35, b7bW3g3, iFn8JoK);
        zza = gXDtP36;
        GXDtP gXDtP37 = new GXDtP("FLOAT_LIST_PACKED", 36, 36, b7bW3g3, iFn8JoK2);
        zzal = gXDtP37;
        GXDtP gXDtP38 = new GXDtP("INT64_LIST_PACKED", 37, 37, b7bW3g3, iFn8JoK3);
        zzam = gXDtP38;
        GXDtP gXDtP39 = new GXDtP("UINT64_LIST_PACKED", 38, 38, b7bW3g3, iFn8JoK3);
        zzan = gXDtP39;
        GXDtP gXDtP40 = new GXDtP("INT32_LIST_PACKED", 39, 39, b7bW3g3, iFn8JoK4);
        zzao = gXDtP40;
        GXDtP gXDtP41 = new GXDtP("FIXED64_LIST_PACKED", 40, 40, b7bW3g3, iFn8JoK3);
        zzap = gXDtP41;
        GXDtP gXDtP42 = new GXDtP("FIXED32_LIST_PACKED", 41, 41, b7bW3g3, iFn8JoK4);
        zzaq = gXDtP42;
        GXDtP gXDtP43 = new GXDtP("BOOL_LIST_PACKED", 42, 42, b7bW3g3, iFn8JoK5);
        zzar = gXDtP43;
        GXDtP gXDtP44 = new GXDtP("UINT32_LIST_PACKED", 43, 43, b7bW3g3, iFn8JoK4);
        zzas = gXDtP44;
        GXDtP gXDtP45 = new GXDtP("ENUM_LIST_PACKED", 44, 44, b7bW3g3, iFn8JoK9);
        zzat = gXDtP45;
        GXDtP gXDtP46 = new GXDtP("SFIXED32_LIST_PACKED", 45, 45, b7bW3g3, iFn8JoK4);
        zzau = gXDtP46;
        GXDtP gXDtP47 = new GXDtP("SFIXED64_LIST_PACKED", 46, 46, b7bW3g3, iFn8JoK3);
        zzav = gXDtP47;
        GXDtP gXDtP48 = new GXDtP("SINT32_LIST_PACKED", 47, 47, b7bW3g3, iFn8JoK4);
        zzaw = gXDtP48;
        GXDtP gXDtP49 = new GXDtP("SINT64_LIST_PACKED", 48, 48, b7bW3g3, iFn8JoK3);
        zzb = gXDtP49;
        GXDtP gXDtP50 = new GXDtP("GROUP_LIST", 49, 49, b7bW3g2, iFn8JoK7);
        zzax = gXDtP50;
        GXDtP gXDtP51 = new GXDtP("MAP", 50, 50, B7bW3g.MAP, IFn8JoK.zza);
        zzay = gXDtP51;
        zzba = new GXDtP[]{gXDtP, gXDtP2, gXDtP3, gXDtP4, gXDtP5, gXDtP6, gXDtP7, gXDtP8, gXDtP9, gXDtP10, gXDtP11, gXDtP12, gXDtP13, gXDtP14, gXDtP15, gXDtP16, gXDtP17, gXDtP18, gXDtP19, gXDtP20, gXDtP21, gXDtP22, gXDtP23, gXDtP24, gXDtP25, gXDtP26, gXDtP27, gXDtP28, gXDtP29, gXDtP30, gXDtP31, gXDtP32, gXDtP33, gXDtP34, gXDtP35, gXDtP36, gXDtP37, gXDtP38, gXDtP39, gXDtP40, gXDtP41, gXDtP42, gXDtP43, gXDtP44, gXDtP45, gXDtP46, gXDtP47, gXDtP48, gXDtP49, gXDtP50, gXDtP51};
        GXDtP[] gXDtPArrValues = values();
        zzaz = new GXDtP[gXDtPArrValues.length];
        for (GXDtP gXDtP52 : gXDtPArrValues) {
            zzaz[gXDtP52.zzbb] = gXDtP52;
        }
    }
}
