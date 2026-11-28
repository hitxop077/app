package com.google.android.gms.internal.measurement;

import java.util.List;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class Ln4GY extends XxnYoM8 implements DTIDQgE {
    private static final Ln4GY zzc;
    private static volatile OCAzv zzd;
    private int zze;
    private long zzh;
    private float zzi;
    private double zzj;
    private String zzf = "";
    private String zzg = "";
    private ND6vh zzk = XxnYoM8.mK94T();

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR extends XxnYoM8.AAnYcst implements DTIDQgE {
        public final MY3jR bsO5Vo(MY3jR mY3jR) {
            mTWLV();
            Ln4GY.ceTXybVl((Ln4GY) this.vo5p9AUA, (Ln4GY) ((XxnYoM8) mY3jR.uYRSwDm()));
            return this;
        }

        public final MY3jR c1pvtY(String str) {
            mTWLV();
            Ln4GY.f4bPf((Ln4GY) this.vo5p9AUA, str);
            return this;
        }

        public final MY3jR eImdmIyv() {
            mTWLV();
            Ln4GY.gA0EO((Ln4GY) this.vo5p9AUA);
            return this;
        }

        public final MY3jR eTQUrp() {
            mTWLV();
            Ln4GY.sgXstV((Ln4GY) this.vo5p9AUA);
            return this;
        }

        public final String gA0EO() {
            return ((Ln4GY) this.vo5p9AUA).bzHsCEa();
        }

        public final String jdF33N() {
            return ((Ln4GY) this.vo5p9AUA).gOqrBax();
        }

        public final MY3jR mK94T(String str) {
            mTWLV();
            Ln4GY.ydGaB1bU((Ln4GY) this.vo5p9AUA, str);
            return this;
        }

        public final MY3jR n84TFkA9(long j10) {
            mTWLV();
            Ln4GY.z3luKc((Ln4GY) this.vo5p9AUA, j10);
            return this;
        }

        public final MY3jR nyeBEo() {
            mTWLV();
            Ln4GY.sVizei((Ln4GY) this.vo5p9AUA);
            return this;
        }

        public final MY3jR oyaOvpOs(double d10) {
            mTWLV();
            Ln4GY.fk0tr((Ln4GY) this.vo5p9AUA, d10);
            return this;
        }

        public final int rtsRj() {
            return ((Ln4GY) this.vo5p9AUA).aNB31q();
        }

        public final MY3jR sMxPLer(Iterable iterable) {
            mTWLV();
            Ln4GY.d3penA((Ln4GY) this.vo5p9AUA, iterable);
            return this;
        }

        public final MY3jR wtGiK9b() {
            mTWLV();
            Ln4GY.rrOpSI((Ln4GY) this.vo5p9AUA);
            return this;
        }

        public MY3jR() {
            super(Ln4GY.zzc);
        }
    }

    static {
        Ln4GY ln4GY = new Ln4GY();
        zzc = ln4GY;
        XxnYoM8.jAM6dcNA(Ln4GY.class, ln4GY);
    }

    public static /* synthetic */ void ceTXybVl(Ln4GY ln4GY, Ln4GY ln4GY2) {
        ln4GY2.getClass();
        ln4GY.dhljW();
        ln4GY.zzk.add(ln4GY2);
    }

    public static /* synthetic */ void d3penA(Ln4GY ln4GY, Iterable iterable) {
        ln4GY.dhljW();
        PYjlD.osx7Pl0E(iterable, ln4GY.zzk);
    }

    public static /* synthetic */ void f4bPf(Ln4GY ln4GY, String str) {
        str.getClass();
        ln4GY.zze |= 1;
        ln4GY.zzf = str;
    }

    public static /* synthetic */ void fk0tr(Ln4GY ln4GY, double d10) {
        ln4GY.zze |= 16;
        ln4GY.zzj = d10;
    }

    public static /* synthetic */ void gA0EO(Ln4GY ln4GY) {
        ln4GY.zze &= -17;
        ln4GY.zzj = 0.0d;
    }

    public static MY3jR hOK23P5() {
        return (MY3jR) zzc.n84TFkA9();
    }

    public static /* synthetic */ void rrOpSI(Ln4GY ln4GY) {
        ln4GY.zze &= -3;
        ln4GY.zzg = zzc.zzg;
    }

    public static /* synthetic */ void sVizei(Ln4GY ln4GY) {
        ln4GY.zzk = XxnYoM8.mK94T();
    }

    public static /* synthetic */ void sgXstV(Ln4GY ln4GY) {
        ln4GY.zze &= -5;
        ln4GY.zzh = 0L;
    }

    public static /* synthetic */ void ydGaB1bU(Ln4GY ln4GY, String str) {
        str.getClass();
        ln4GY.zze |= 2;
        ln4GY.zzg = str;
    }

    public static /* synthetic */ void z3luKc(Ln4GY ln4GY, long j10) {
        ln4GY.zze |= 4;
        ln4GY.zzh = j10;
    }

    public final int aNB31q() {
        return this.zzk.size();
    }

    public final boolean akPTh9t() {
        return (this.zze & 4) != 0;
    }

    public final String bzHsCEa() {
        return this.zzg;
    }

    public final void dhljW() {
        ND6vh nD6vh = this.zzk;
        if (nD6vh.eszJ2B0a()) {
            return;
        }
        this.zzk = XxnYoM8.uYRSwDm(nD6vh);
    }

    public final String gOqrBax() {
        return this.zzf;
    }

    public final boolean htsFy() {
        return (this.zze & 2) != 0;
    }

    public final List jNLC3lHE() {
        return this.zzk;
    }

    public final double jdF33N() {
        return this.zzj;
    }

    public final boolean kOOHmYh() {
        return (this.zze & 16) != 0;
    }

    public final long m7KrVcu() {
        return this.zzh;
    }

    public final float myMyVU() {
        return this.zzi;
    }

    public final boolean oqgjooY() {
        return (this.zze & 1) != 0;
    }

    public final boolean wZvYQ() {
        return (this.zze & 8) != 0;
    }

    @Override // com.google.android.gms.internal.measurement.XxnYoM8
    public final Object yxejkub(int i10, Object obj, Object obj2) {
        OCAzv mY3jR;
        switch (ZCSXESq.eszJ2B0a[i10 - 1]) {
            case 1:
                return new Ln4GY();
            case 2:
                return new MY3jR();
            case 3:
                return XxnYoM8.mTWLV(zzc, "\u0004\u0006\u0000\u0001\u0001\u0006\u0006\u0000\u0001\u0000\u0001ဈ\u0000\u0002ဈ\u0001\u0003ဂ\u0002\u0004ခ\u0003\u0005က\u0004\u0006\u001b", new Object[]{"zze", "zzf", "zzg", "zzh", "zzi", "zzj", "zzk", Ln4GY.class});
            case 4:
                return zzc;
            case 5:
                OCAzv oCAzv = zzd;
                if (oCAzv != null) {
                    return oCAzv;
                }
                synchronized (Ln4GY.class) {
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
