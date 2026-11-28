package com.google.android.gms.internal.measurement;

import java.util.Collections;
import java.util.List;
import n6gcj6.sMYe.vCeOCsg;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class Y1YjOjK6 extends XxnYoM8 implements DTIDQgE {
    private static final Y1YjOjK6 zzc;
    private static volatile OCAzv zzd;
    private int zze;
    private ND6vh zzf = XxnYoM8.mK94T();
    private String zzg = "";
    private long zzh;
    private long zzi;
    private int zzj;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR extends XxnYoM8.AAnYcst implements DTIDQgE {
        public final MY3jR bsO5Vo(int i10, Ln4GY ln4GY) {
            mTWLV();
            Y1YjOjK6.z3luKc((Y1YjOjK6) this.vo5p9AUA, i10, ln4GY);
            return this;
        }

        public final MY3jR c1pvtY(Ln4GY.MY3jR mY3jR) {
            mTWLV();
            Y1YjOjK6.d3penA((Y1YjOjK6) this.vo5p9AUA, (Ln4GY) ((XxnYoM8) mY3jR.uYRSwDm()));
            return this;
        }

        public final List ceTXybVl() {
            return Collections.unmodifiableList(((Y1YjOjK6) this.vo5p9AUA).yiLiUsMh());
        }

        public final boolean d3penA() {
            return ((Y1YjOjK6) this.vo5p9AUA).jNLC3lHE();
        }

        public final MY3jR eImdmIyv(Ln4GY ln4GY) {
            mTWLV();
            Y1YjOjK6.d3penA((Y1YjOjK6) this.vo5p9AUA, ln4GY);
            return this;
        }

        public final MY3jR eTQUrp(String str) {
            mTWLV();
            Y1YjOjK6.myMyVU((Y1YjOjK6) this.vo5p9AUA, str);
            return this;
        }

        public final MY3jR fk0tr() {
            mTWLV();
            Y1YjOjK6.gA0EO((Y1YjOjK6) this.vo5p9AUA);
            return this;
        }

        public final long gA0EO() {
            return ((Y1YjOjK6) this.vo5p9AUA).sVizei();
        }

        public final Ln4GY jdF33N(int i10) {
            return ((Y1YjOjK6) this.vo5p9AUA).jdF33N(i10);
        }

        public final MY3jR mK94T(Iterable iterable) {
            mTWLV();
            Y1YjOjK6.f4bPf((Y1YjOjK6) this.vo5p9AUA, iterable);
            return this;
        }

        public final MY3jR n84TFkA9(int i10, Ln4GY.MY3jR mY3jR) {
            mTWLV();
            Y1YjOjK6.z3luKc((Y1YjOjK6) this.vo5p9AUA, i10, (Ln4GY) ((XxnYoM8) mY3jR.uYRSwDm()));
            return this;
        }

        public final long nyeBEo() {
            return ((Y1YjOjK6) this.vo5p9AUA).aNB31q();
        }

        public final MY3jR oyaOvpOs(int i10) {
            mTWLV();
            Y1YjOjK6.fk0tr((Y1YjOjK6) this.vo5p9AUA, i10);
            return this;
        }

        public final int rtsRj() {
            return ((Y1YjOjK6) this.vo5p9AUA).sgXstV();
        }

        public final MY3jR sMxPLer(long j10) {
            mTWLV();
            Y1YjOjK6.ceTXybVl((Y1YjOjK6) this.vo5p9AUA, j10);
            return this;
        }

        public final MY3jR wtGiK9b(long j10) {
            mTWLV();
            Y1YjOjK6.ydGaB1bU((Y1YjOjK6) this.vo5p9AUA, j10);
            return this;
        }

        public final String z3luKc() {
            return ((Y1YjOjK6) this.vo5p9AUA).hOK23P5();
        }

        public MY3jR() {
            super(Y1YjOjK6.zzc);
        }
    }

    static {
        Y1YjOjK6 y1YjOjK6 = new Y1YjOjK6();
        zzc = y1YjOjK6;
        XxnYoM8.jAM6dcNA(Y1YjOjK6.class, y1YjOjK6);
    }

    public static /* synthetic */ void ceTXybVl(Y1YjOjK6 y1YjOjK6, long j10) {
        y1YjOjK6.zze |= 4;
        y1YjOjK6.zzi = j10;
    }

    public static /* synthetic */ void d3penA(Y1YjOjK6 y1YjOjK6, Ln4GY ln4GY) {
        ln4GY.getClass();
        y1YjOjK6.kOOHmYh();
        y1YjOjK6.zzf.add(ln4GY);
    }

    public static /* synthetic */ void f4bPf(Y1YjOjK6 y1YjOjK6, Iterable iterable) {
        y1YjOjK6.kOOHmYh();
        PYjlD.osx7Pl0E(iterable, y1YjOjK6.zzf);
    }

    public static /* synthetic */ void fk0tr(Y1YjOjK6 y1YjOjK6, int i10) {
        y1YjOjK6.kOOHmYh();
        y1YjOjK6.zzf.remove(i10);
    }

    public static /* synthetic */ void gA0EO(Y1YjOjK6 y1YjOjK6) {
        y1YjOjK6.zzf = XxnYoM8.mK94T();
    }

    public static MY3jR m7KrVcu() {
        return (MY3jR) zzc.n84TFkA9();
    }

    public static /* synthetic */ void myMyVU(Y1YjOjK6 y1YjOjK6, String str) {
        str.getClass();
        y1YjOjK6.zze |= 1;
        y1YjOjK6.zzg = str;
    }

    public static /* synthetic */ void ydGaB1bU(Y1YjOjK6 y1YjOjK6, long j10) {
        y1YjOjK6.zze |= 2;
        y1YjOjK6.zzh = j10;
    }

    public static /* synthetic */ void z3luKc(Y1YjOjK6 y1YjOjK6, int i10, Ln4GY ln4GY) {
        ln4GY.getClass();
        y1YjOjK6.kOOHmYh();
        y1YjOjK6.zzf.set(i10, ln4GY);
    }

    public final long aNB31q() {
        return this.zzi;
    }

    public final boolean bzHsCEa() {
        return (this.zze & 4) != 0;
    }

    public final boolean gOqrBax() {
        return (this.zze & 8) != 0;
    }

    public final String hOK23P5() {
        return this.zzg;
    }

    public final boolean jNLC3lHE() {
        return (this.zze & 2) != 0;
    }

    public final Ln4GY jdF33N(int i10) {
        return (Ln4GY) this.zzf.get(i10);
    }

    public final void kOOHmYh() {
        ND6vh nD6vh = this.zzf;
        if (nD6vh.eszJ2B0a()) {
            return;
        }
        this.zzf = XxnYoM8.uYRSwDm(nD6vh);
    }

    public final long sVizei() {
        return this.zzh;
    }

    public final int sgXstV() {
        return this.zzf.size();
    }

    public final List yiLiUsMh() {
        return this.zzf;
    }

    public final int zPJpxWz() {
        return this.zzj;
    }

    @Override // com.google.android.gms.internal.measurement.XxnYoM8
    public final Object yxejkub(int i10, Object obj, Object obj2) {
        OCAzv mY3jR;
        switch (ZCSXESq.eszJ2B0a[i10 - 1]) {
            case 1:
                return new Y1YjOjK6();
            case 2:
                return new MY3jR();
            case 3:
                return XxnYoM8.mTWLV(zzc, "\u0004\u0005\u0000\u0001\u0001\u0005\u0005\u0000\u0001\u0000\u0001\u001b\u0002ဈ\u0000\u0003ဂ\u0001\u0004ဂ\u0002\u0005င\u0003", new Object[]{"zze", vCeOCsg.Opt, Ln4GY.class, "zzg", "zzh", "zzi", "zzj"});
            case 4:
                return zzc;
            case 5:
                OCAzv oCAzv = zzd;
                if (oCAzv != null) {
                    return oCAzv;
                }
                synchronized (Y1YjOjK6.class) {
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
