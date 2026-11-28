package com.google.android.gms.internal.measurement;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class LuF0Mbnr extends XxnYoM8 implements DTIDQgE {
    private static final LuF0Mbnr zzc;
    private static volatile OCAzv zzd;
    private int zze;
    private String zzf = "";
    private String zzg = "";

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR extends XxnYoM8.AAnYcst implements DTIDQgE {
        public MY3jR() {
            super(LuF0Mbnr.zzc);
        }
    }

    static {
        LuF0Mbnr luF0Mbnr = new LuF0Mbnr();
        zzc = luF0Mbnr;
        XxnYoM8.jAM6dcNA(LuF0Mbnr.class, luF0Mbnr);
    }

    public final String fk0tr() {
        return this.zzg;
    }

    public final String gA0EO() {
        return this.zzf;
    }

    @Override // com.google.android.gms.internal.measurement.XxnYoM8
    public final Object yxejkub(int i10, Object obj, Object obj2) {
        OCAzv mY3jR;
        switch (C0PPI.eszJ2B0a[i10 - 1]) {
            case 1:
                return new LuF0Mbnr();
            case 2:
                return new MY3jR();
            case 3:
                return XxnYoM8.mTWLV(zzc, "\u0004\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001ဈ\u0000\u0002ဈ\u0001", new Object[]{"zze", "zzf", "zzg"});
            case 4:
                return zzc;
            case 5:
                OCAzv oCAzv = zzd;
                if (oCAzv != null) {
                    return oCAzv;
                }
                synchronized (LuF0Mbnr.class) {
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
