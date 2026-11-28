package com.google.android.gms.internal.measurement;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class ZzUok5 extends XxnYoM8 implements DTIDQgE {
    private static final ZzUok5 zzc;
    private static volatile OCAzv zzd;
    private int zze;
    private String zzf = "";
    private boolean zzg;
    private boolean zzh;
    private int zzi;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR extends XxnYoM8.AAnYcst implements DTIDQgE {
        public final boolean bsO5Vo() {
            return ((ZzUok5) this.vo5p9AUA).z3luKc();
        }

        public final boolean c1pvtY() {
            return ((ZzUok5) this.vo5p9AUA).d3penA();
        }

        public final boolean eImdmIyv() {
            return ((ZzUok5) this.vo5p9AUA).f4bPf();
        }

        public final boolean mK94T() {
            return ((ZzUok5) this.vo5p9AUA).myMyVU();
        }

        public final String n84TFkA9() {
            return ((ZzUok5) this.vo5p9AUA).fk0tr();
        }

        public final MY3jR oyaOvpOs(String str) {
            mTWLV();
            ZzUok5.jdF33N((ZzUok5) this.vo5p9AUA, str);
            return this;
        }

        public final int rtsRj() {
            return ((ZzUok5) this.vo5p9AUA).zPJpxWz();
        }

        public final boolean sMxPLer() {
            return ((ZzUok5) this.vo5p9AUA).ceTXybVl();
        }

        public MY3jR() {
            super(ZzUok5.zzc);
        }
    }

    static {
        ZzUok5 zzUok5 = new ZzUok5();
        zzc = zzUok5;
        XxnYoM8.jAM6dcNA(ZzUok5.class, zzUok5);
    }

    public static /* synthetic */ void jdF33N(ZzUok5 zzUok5, String str) {
        str.getClass();
        zzUok5.zze |= 1;
        zzUok5.zzf = str;
    }

    public final boolean ceTXybVl() {
        return this.zzh;
    }

    public final boolean d3penA() {
        return (this.zze & 2) != 0;
    }

    public final boolean f4bPf() {
        return (this.zze & 4) != 0;
    }

    public final String fk0tr() {
        return this.zzf;
    }

    public final boolean myMyVU() {
        return (this.zze & 8) != 0;
    }

    @Override // com.google.android.gms.internal.measurement.XxnYoM8
    public final Object yxejkub(int i10, Object obj, Object obj2) {
        OCAzv mY3jR;
        switch (C0PPI.eszJ2B0a[i10 - 1]) {
            case 1:
                return new ZzUok5();
            case 2:
                return new MY3jR();
            case 3:
                return XxnYoM8.mTWLV(zzc, "\u0004\u0004\u0000\u0001\u0001\u0004\u0004\u0000\u0000\u0000\u0001ဈ\u0000\u0002ဇ\u0001\u0003ဇ\u0002\u0004င\u0003", new Object[]{"zze", "zzf", "zzg", "zzh", "zzi"});
            case 4:
                return zzc;
            case 5:
                OCAzv oCAzv = zzd;
                if (oCAzv != null) {
                    return oCAzv;
                }
                synchronized (ZzUok5.class) {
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

    public final boolean z3luKc() {
        return this.zzg;
    }

    public final int zPJpxWz() {
        return this.zzi;
    }
}
