package com.google.android.gms.internal.measurement;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class GOAYge extends XxnYoM8 implements DTIDQgE {
    private static final GOAYge zzc;
    private static volatile OCAzv zzd;
    private int zze;
    private int zzf;
    private long zzg;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR extends XxnYoM8.AAnYcst implements DTIDQgE {
        public final MY3jR oyaOvpOs(long j10) {
            mTWLV();
            GOAYge.gA0EO((GOAYge) this.vo5p9AUA, j10);
            return this;
        }

        public final MY3jR rtsRj(int i10) {
            mTWLV();
            GOAYge.jdF33N((GOAYge) this.vo5p9AUA, i10);
            return this;
        }

        public MY3jR() {
            super(GOAYge.zzc);
        }
    }

    static {
        GOAYge gOAYge = new GOAYge();
        zzc = gOAYge;
        XxnYoM8.jAM6dcNA(GOAYge.class, gOAYge);
    }

    public static /* synthetic */ void gA0EO(GOAYge gOAYge, long j10) {
        gOAYge.zze |= 2;
        gOAYge.zzg = j10;
    }

    public static /* synthetic */ void jdF33N(GOAYge gOAYge, int i10) {
        gOAYge.zze |= 1;
        gOAYge.zzf = i10;
    }

    public static MY3jR z3luKc() {
        return (MY3jR) zzc.n84TFkA9();
    }

    public final boolean d3penA() {
        return (this.zze & 2) != 0;
    }

    public final boolean f4bPf() {
        return (this.zze & 1) != 0;
    }

    public final long fk0tr() {
        return this.zzg;
    }

    @Override // com.google.android.gms.internal.measurement.XxnYoM8
    public final Object yxejkub(int i10, Object obj, Object obj2) {
        OCAzv mY3jR;
        switch (ZCSXESq.eszJ2B0a[i10 - 1]) {
            case 1:
                return new GOAYge();
            case 2:
                return new MY3jR();
            case 3:
                return XxnYoM8.mTWLV(zzc, "\u0004\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001င\u0000\u0002ဂ\u0001", new Object[]{"zze", "zzf", "zzg"});
            case 4:
                return zzc;
            case 5:
                OCAzv oCAzv = zzd;
                if (oCAzv != null) {
                    return oCAzv;
                }
                synchronized (GOAYge.class) {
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
