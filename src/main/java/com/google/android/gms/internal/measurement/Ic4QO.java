package com.google.android.gms.internal.measurement;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class Ic4QO extends XxnYoM8 implements DTIDQgE {
    private static final Ic4QO zzc;
    private static volatile OCAzv zzd;
    private int zze;
    private boolean zzf;
    private boolean zzg;
    private boolean zzh;
    private boolean zzi;
    private boolean zzj;
    private boolean zzk;
    private boolean zzl;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR extends XxnYoM8.AAnYcst implements DTIDQgE {
        public final MY3jR bsO5Vo(boolean z10) {
            mTWLV();
            Ic4QO.f4bPf((Ic4QO) this.vo5p9AUA, z10);
            return this;
        }

        public final MY3jR c1pvtY(boolean z10) {
            mTWLV();
            Ic4QO.aNB31q((Ic4QO) this.vo5p9AUA, z10);
            return this;
        }

        public final MY3jR eImdmIyv(boolean z10) {
            mTWLV();
            Ic4QO.m7KrVcu((Ic4QO) this.vo5p9AUA, z10);
            return this;
        }

        public final MY3jR n84TFkA9(boolean z10) {
            mTWLV();
            Ic4QO.d3penA((Ic4QO) this.vo5p9AUA, z10);
            return this;
        }

        public final MY3jR oyaOvpOs(boolean z10) {
            mTWLV();
            Ic4QO.z3luKc((Ic4QO) this.vo5p9AUA, z10);
            return this;
        }

        public final MY3jR rtsRj(boolean z10) {
            mTWLV();
            Ic4QO.gA0EO((Ic4QO) this.vo5p9AUA, z10);
            return this;
        }

        public final MY3jR sMxPLer(boolean z10) {
            mTWLV();
            Ic4QO.sgXstV((Ic4QO) this.vo5p9AUA, z10);
            return this;
        }

        public MY3jR() {
            super(Ic4QO.zzc);
        }
    }

    static {
        Ic4QO ic4QO = new Ic4QO();
        zzc = ic4QO;
        XxnYoM8.jAM6dcNA(Ic4QO.class, ic4QO);
    }

    public static /* synthetic */ void aNB31q(Ic4QO ic4QO, boolean z10) {
        ic4QO.zze |= 4;
        ic4QO.zzh = z10;
    }

    public static Ic4QO ceTXybVl() {
        return zzc;
    }

    public static /* synthetic */ void d3penA(Ic4QO ic4QO, boolean z10) {
        ic4QO.zze |= 1;
        ic4QO.zzf = z10;
    }

    public static /* synthetic */ void f4bPf(Ic4QO ic4QO, boolean z10) {
        ic4QO.zze |= 64;
        ic4QO.zzl = z10;
    }

    public static /* synthetic */ void gA0EO(Ic4QO ic4QO, boolean z10) {
        ic4QO.zze |= 32;
        ic4QO.zzk = z10;
    }

    public static MY3jR jdF33N() {
        return (MY3jR) zzc.n84TFkA9();
    }

    public static /* synthetic */ void m7KrVcu(Ic4QO ic4QO, boolean z10) {
        ic4QO.zze |= 8;
        ic4QO.zzi = z10;
    }

    public static /* synthetic */ void sgXstV(Ic4QO ic4QO, boolean z10) {
        ic4QO.zze |= 2;
        ic4QO.zzg = z10;
    }

    public static /* synthetic */ void z3luKc(Ic4QO ic4QO, boolean z10) {
        ic4QO.zze |= 16;
        ic4QO.zzj = z10;
    }

    public final boolean gOqrBax() {
        return this.zzi;
    }

    public final boolean hOK23P5() {
        return this.zzg;
    }

    public final boolean myMyVU() {
        return this.zzk;
    }

    public final boolean rrOpSI() {
        return this.zzl;
    }

    public final boolean sVizei() {
        return this.zzf;
    }

    public final boolean ydGaB1bU() {
        return this.zzj;
    }

    public final boolean yiLiUsMh() {
        return this.zzh;
    }

    @Override // com.google.android.gms.internal.measurement.XxnYoM8
    public final Object yxejkub(int i10, Object obj, Object obj2) {
        OCAzv mY3jR;
        switch (ZCSXESq.eszJ2B0a[i10 - 1]) {
            case 1:
                return new Ic4QO();
            case 2:
                return new MY3jR();
            case 3:
                return XxnYoM8.mTWLV(zzc, "\u0004\u0007\u0000\u0001\u0001\u0007\u0007\u0000\u0000\u0000\u0001ဇ\u0000\u0002ဇ\u0001\u0003ဇ\u0002\u0004ဇ\u0003\u0005ဇ\u0004\u0006ဇ\u0005\u0007ဇ\u0006", new Object[]{"zze", "zzf", "zzg", "zzh", "zzi", "zzj", "zzk", "zzl"});
            case 4:
                return zzc;
            case 5:
                OCAzv oCAzv = zzd;
                if (oCAzv != null) {
                    return oCAzv;
                }
                synchronized (Ic4QO.class) {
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
}
