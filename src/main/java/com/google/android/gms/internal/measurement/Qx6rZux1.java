package com.google.android.gms.internal.measurement;

import java.util.List;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class Qx6rZux1 extends XxnYoM8 implements DTIDQgE {
    private static final Qx6rZux1 zzc;
    private static volatile OCAzv zzd;
    private int zze;
    private int zzf;
    private ITxD9 zzg = XxnYoM8.eImdmIyv();

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR extends XxnYoM8.AAnYcst implements DTIDQgE {
        public final MY3jR oyaOvpOs(Iterable iterable) {
            mTWLV();
            Qx6rZux1.fk0tr((Qx6rZux1) this.vo5p9AUA, iterable);
            return this;
        }

        public final MY3jR rtsRj(int i10) {
            mTWLV();
            Qx6rZux1.gA0EO((Qx6rZux1) this.vo5p9AUA, i10);
            return this;
        }

        public MY3jR() {
            super(Qx6rZux1.zzc);
        }
    }

    static {
        Qx6rZux1 qx6rZux1 = new Qx6rZux1();
        zzc = qx6rZux1;
        XxnYoM8.jAM6dcNA(Qx6rZux1.class, qx6rZux1);
    }

    public static MY3jR ceTXybVl() {
        return (MY3jR) zzc.n84TFkA9();
    }

    public static /* synthetic */ void fk0tr(Qx6rZux1 qx6rZux1, Iterable iterable) {
        ITxD9 iTxD9 = qx6rZux1.zzg;
        if (!iTxD9.eszJ2B0a()) {
            qx6rZux1.zzg = XxnYoM8.uTIfLNK0(iTxD9);
        }
        PYjlD.osx7Pl0E(iterable, qx6rZux1.zzg);
    }

    public static /* synthetic */ void gA0EO(Qx6rZux1 qx6rZux1, int i10) {
        qx6rZux1.zze |= 1;
        qx6rZux1.zzf = i10;
    }

    public final List f4bPf() {
        return this.zzg;
    }

    public final long jdF33N(int i10) {
        return this.zzg.rjljd6i(i10);
    }

    public final boolean myMyVU() {
        return (this.zze & 1) != 0;
    }

    @Override // com.google.android.gms.internal.measurement.XxnYoM8
    public final Object yxejkub(int i10, Object obj, Object obj2) {
        OCAzv mY3jR;
        switch (ZCSXESq.eszJ2B0a[i10 - 1]) {
            case 1:
                return new Qx6rZux1();
            case 2:
                return new MY3jR();
            case 3:
                return XxnYoM8.mTWLV(zzc, "\u0004\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0001\u0000\u0001င\u0000\u0002\u0014", new Object[]{"zze", "zzf", "zzg"});
            case 4:
                return zzc;
            case 5:
                OCAzv oCAzv = zzd;
                if (oCAzv != null) {
                    return oCAzv;
                }
                synchronized (Qx6rZux1.class) {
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

    public final int z3luKc() {
        return this.zzf;
    }

    public final int zPJpxWz() {
        return this.zzg.size();
    }
}
