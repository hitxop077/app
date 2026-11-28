package com.google.android.gms.internal.measurement;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class JWMyM extends XxnYoM8 implements DTIDQgE {
    private static final JWMyM zzc;
    private static volatile OCAzv zzd;
    private int zze;
    private int zzf;
    private TL9Sj zzg;
    private TL9Sj zzh;
    private boolean zzi;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR extends XxnYoM8.AAnYcst implements DTIDQgE {
        public final MY3jR bsO5Vo(boolean z10) {
            mTWLV();
            JWMyM.fk0tr((JWMyM) this.vo5p9AUA, z10);
            return this;
        }

        public final MY3jR n84TFkA9(TL9Sj tL9Sj) {
            mTWLV();
            JWMyM.ceTXybVl((JWMyM) this.vo5p9AUA, tL9Sj);
            return this;
        }

        public final MY3jR oyaOvpOs(TL9Sj.MY3jR mY3jR) {
            mTWLV();
            JWMyM.gA0EO((JWMyM) this.vo5p9AUA, (TL9Sj) ((XxnYoM8) mY3jR.uYRSwDm()));
            return this;
        }

        public final MY3jR rtsRj(int i10) {
            mTWLV();
            JWMyM.jdF33N((JWMyM) this.vo5p9AUA, i10);
            return this;
        }

        public MY3jR() {
            super(JWMyM.zzc);
        }
    }

    static {
        JWMyM jWMyM = new JWMyM();
        zzc = jWMyM;
        XxnYoM8.jAM6dcNA(JWMyM.class, jWMyM);
    }

    public static /* synthetic */ void ceTXybVl(JWMyM jWMyM, TL9Sj tL9Sj) {
        tL9Sj.getClass();
        jWMyM.zzh = tL9Sj;
        jWMyM.zze |= 4;
    }

    public static /* synthetic */ void fk0tr(JWMyM jWMyM, boolean z10) {
        jWMyM.zze |= 8;
        jWMyM.zzi = z10;
    }

    public static /* synthetic */ void gA0EO(JWMyM jWMyM, TL9Sj tL9Sj) {
        tL9Sj.getClass();
        jWMyM.zzg = tL9Sj;
        jWMyM.zze |= 2;
    }

    public static /* synthetic */ void jdF33N(JWMyM jWMyM, int i10) {
        jWMyM.zze |= 1;
        jWMyM.zzf = i10;
    }

    public static MY3jR z3luKc() {
        return (MY3jR) zzc.n84TFkA9();
    }

    public final boolean aNB31q() {
        return (this.zze & 8) != 0;
    }

    public final TL9Sj f4bPf() {
        TL9Sj tL9Sj = this.zzg;
        return tL9Sj == null ? TL9Sj.rrOpSI() : tL9Sj;
    }

    public final TL9Sj myMyVU() {
        TL9Sj tL9Sj = this.zzh;
        return tL9Sj == null ? TL9Sj.rrOpSI() : tL9Sj;
    }

    public final boolean sVizei() {
        return (this.zze & 4) != 0;
    }

    public final boolean sgXstV() {
        return this.zzi;
    }

    public final boolean ydGaB1bU() {
        return (this.zze & 1) != 0;
    }

    @Override // com.google.android.gms.internal.measurement.XxnYoM8
    public final Object yxejkub(int i10, Object obj, Object obj2) {
        OCAzv mY3jR;
        switch (ZCSXESq.eszJ2B0a[i10 - 1]) {
            case 1:
                return new JWMyM();
            case 2:
                return new MY3jR();
            case 3:
                return XxnYoM8.mTWLV(zzc, "\u0004\u0004\u0000\u0001\u0001\u0004\u0004\u0000\u0000\u0000\u0001င\u0000\u0002ဉ\u0001\u0003ဉ\u0002\u0004ဇ\u0003", new Object[]{"zze", "zzf", "zzg", "zzh", "zzi"});
            case 4:
                return zzc;
            case 5:
                OCAzv oCAzv = zzd;
                if (oCAzv != null) {
                    return oCAzv;
                }
                synchronized (JWMyM.class) {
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
