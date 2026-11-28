package com.google.android.gms.internal.measurement;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class EmRtIy extends XxnYoM8 implements DTIDQgE {
    private static final EmRtIy zzc;
    private static volatile OCAzv zzd;
    private int zze;
    private int zzf;
    private String zzg = "";
    private ZwLPSrZ zzh;
    private boolean zzi;
    private boolean zzj;
    private boolean zzk;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR extends XxnYoM8.AAnYcst implements DTIDQgE {
        public final MY3jR rtsRj(String str) {
            mTWLV();
            EmRtIy.jdF33N((EmRtIy) this.vo5p9AUA, str);
            return this;
        }

        public MY3jR() {
            super(EmRtIy.zzc);
        }
    }

    static {
        EmRtIy emRtIy = new EmRtIy();
        zzc = emRtIy;
        XxnYoM8.jAM6dcNA(EmRtIy.class, emRtIy);
    }

    public static MY3jR fk0tr() {
        return (MY3jR) zzc.n84TFkA9();
    }

    public static /* synthetic */ void jdF33N(EmRtIy emRtIy, String str) {
        str.getClass();
        emRtIy.zze |= 2;
        emRtIy.zzg = str;
    }

    public final String ceTXybVl() {
        return this.zzg;
    }

    public final boolean d3penA() {
        return this.zzi;
    }

    public final boolean f4bPf() {
        return this.zzj;
    }

    public final ZwLPSrZ gA0EO() {
        ZwLPSrZ zwLPSrZ = this.zzh;
        return zwLPSrZ == null ? ZwLPSrZ.fk0tr() : zwLPSrZ;
    }

    public final boolean myMyVU() {
        return this.zzk;
    }

    public final boolean sgXstV() {
        return (this.zze & 1) != 0;
    }

    public final boolean ydGaB1bU() {
        return (this.zze & 32) != 0;
    }

    @Override // com.google.android.gms.internal.measurement.XxnYoM8
    public final Object yxejkub(int i10, Object obj, Object obj2) {
        OCAzv mY3jR;
        switch (WEiZIW.eszJ2B0a[i10 - 1]) {
            case 1:
                return new EmRtIy();
            case 2:
                return new MY3jR();
            case 3:
                return XxnYoM8.mTWLV(zzc, "\u0004\u0006\u0000\u0001\u0001\u0006\u0006\u0000\u0000\u0000\u0001င\u0000\u0002ဈ\u0001\u0003ဉ\u0002\u0004ဇ\u0003\u0005ဇ\u0004\u0006ဇ\u0005", new Object[]{"zze", "zzf", "zzg", "zzh", "zzi", "zzj", "zzk"});
            case 4:
                return zzc;
            case 5:
                OCAzv oCAzv = zzd;
                if (oCAzv != null) {
                    return oCAzv;
                }
                synchronized (EmRtIy.class) {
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

    public final int zPJpxWz() {
        return this.zzf;
    }
}
