package com.google.android.gms.internal.measurement;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class EqoNERY extends XxnYoM8 implements DTIDQgE {
    private static final EqoNERY zzc;
    private static volatile OCAzv zzd;
    private int zze;
    private String zzf = "";
    private long zzg;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR extends XxnYoM8.AAnYcst implements DTIDQgE {
        public final MY3jR oyaOvpOs(String str) {
            mTWLV();
            EqoNERY.fk0tr((EqoNERY) this.vo5p9AUA, str);
            return this;
        }

        public final MY3jR rtsRj(long j10) {
            mTWLV();
            EqoNERY.gA0EO((EqoNERY) this.vo5p9AUA, j10);
            return this;
        }

        public MY3jR() {
            super(EqoNERY.zzc);
        }
    }

    static {
        EqoNERY eqoNERY = new EqoNERY();
        zzc = eqoNERY;
        XxnYoM8.jAM6dcNA(EqoNERY.class, eqoNERY);
    }

    public static /* synthetic */ void fk0tr(EqoNERY eqoNERY, String str) {
        str.getClass();
        eqoNERY.zze |= 1;
        eqoNERY.zzf = str;
    }

    public static /* synthetic */ void gA0EO(EqoNERY eqoNERY, long j10) {
        eqoNERY.zze |= 2;
        eqoNERY.zzg = j10;
    }

    public static MY3jR jdF33N() {
        return (MY3jR) zzc.n84TFkA9();
    }

    @Override // com.google.android.gms.internal.measurement.XxnYoM8
    public final Object yxejkub(int i10, Object obj, Object obj2) {
        OCAzv mY3jR;
        switch (ZCSXESq.eszJ2B0a[i10 - 1]) {
            case 1:
                return new EqoNERY();
            case 2:
                return new MY3jR();
            case 3:
                return XxnYoM8.mTWLV(zzc, "\u0004\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001ဈ\u0000\u0002ဂ\u0001", new Object[]{"zze", "zzf", "zzg"});
            case 4:
                return zzc;
            case 5:
                OCAzv oCAzv = zzd;
                if (oCAzv != null) {
                    return oCAzv;
                }
                synchronized (EqoNERY.class) {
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
