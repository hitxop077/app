package com.google.android.gms.internal.measurement;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class ZwLPSrZ extends XxnYoM8 implements DTIDQgE {
    private static final ZwLPSrZ zzc;
    private static volatile OCAzv zzd;
    private int zze;
    private LoLNhIF zzf;
    private TYys0Y zzg;
    private boolean zzh;
    private String zzi = "";

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR extends XxnYoM8.AAnYcst implements DTIDQgE {
        public final MY3jR rtsRj(String str) {
            mTWLV();
            ZwLPSrZ.gA0EO((ZwLPSrZ) this.vo5p9AUA, str);
            return this;
        }

        public MY3jR() {
            super(ZwLPSrZ.zzc);
        }
    }

    static {
        ZwLPSrZ zwLPSrZ = new ZwLPSrZ();
        zzc = zwLPSrZ;
        XxnYoM8.jAM6dcNA(ZwLPSrZ.class, zwLPSrZ);
    }

    public static ZwLPSrZ fk0tr() {
        return zzc;
    }

    public static /* synthetic */ void gA0EO(ZwLPSrZ zwLPSrZ, String str) {
        str.getClass();
        zwLPSrZ.zze |= 8;
        zwLPSrZ.zzi = str;
    }

    public final boolean aNB31q() {
        return (this.zze & 1) != 0;
    }

    public final LoLNhIF ceTXybVl() {
        LoLNhIF loLNhIF = this.zzf;
        return loLNhIF == null ? LoLNhIF.fk0tr() : loLNhIF;
    }

    public final String d3penA() {
        return this.zzi;
    }

    public final boolean f4bPf() {
        return this.zzh;
    }

    public final boolean myMyVU() {
        return (this.zze & 4) != 0;
    }

    public final boolean sgXstV() {
        return (this.zze & 2) != 0;
    }

    public final boolean ydGaB1bU() {
        return (this.zze & 8) != 0;
    }

    @Override // com.google.android.gms.internal.measurement.XxnYoM8
    public final Object yxejkub(int i10, Object obj, Object obj2) {
        OCAzv mY3jR;
        switch (WEiZIW.eszJ2B0a[i10 - 1]) {
            case 1:
                return new ZwLPSrZ();
            case 2:
                return new MY3jR();
            case 3:
                return XxnYoM8.mTWLV(zzc, "\u0004\u0004\u0000\u0001\u0001\u0004\u0004\u0000\u0000\u0000\u0001ဉ\u0000\u0002ဉ\u0001\u0003ဇ\u0002\u0004ဈ\u0003", new Object[]{"zze", "zzf", "zzg", "zzh", "zzi"});
            case 4:
                return zzc;
            case 5:
                OCAzv oCAzv = zzd;
                if (oCAzv != null) {
                    return oCAzv;
                }
                synchronized (ZwLPSrZ.class) {
                    try {
                        mY3jR = zzd;
                        if (mY3jR == null) {
                            mY3jR = new XxnYoM8.MY3jR(zzc);
                            zzd = mY3jR;
                        }
                    } catch (Throwable th2) {
                        throw th2;
                    }
                    break;
                }
                return mY3jR;
            case 6:
                return (byte) 1;
            case 7:
                return null;
            default:
                throw new UnsupportedOperationException();
        }
    }

    public final TYys0Y z3luKc() {
        TYys0Y tYys0Y = this.zzg;
        return tYys0Y == null ? TYys0Y.fk0tr() : tYys0Y;
    }
}
