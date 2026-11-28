package com.google.android.gms.internal.measurement;

import java.util.List;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class UUkLID extends XxnYoM8 implements DTIDQgE {
    private static final UUkLID zzc;
    private static volatile OCAzv zzd;
    private int zze;
    private String zzf = "";
    private ND6vh zzg = XxnYoM8.mK94T();

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR extends XxnYoM8.AAnYcst implements DTIDQgE {
        public MY3jR() {
            super(UUkLID.zzc);
        }
    }

    static {
        UUkLID uUkLID = new UUkLID();
        zzc = uUkLID;
        XxnYoM8.jAM6dcNA(UUkLID.class, uUkLID);
    }

    public final List fk0tr() {
        return this.zzg;
    }

    public final String gA0EO() {
        return this.zzf;
    }

    @Override // com.google.android.gms.internal.measurement.XxnYoM8
    public final Object yxejkub(int i10, Object obj, Object obj2) {
        OCAzv mY3jR;
        switch (WKileomV.eszJ2B0a[i10 - 1]) {
            case 1:
                return new UUkLID();
            case 2:
                return new MY3jR();
            case 3:
                return XxnYoM8.mTWLV(zzc, "\u0004\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0001\u0000\u0001ဈ\u0000\u0002\u001b", new Object[]{"zze", "zzf", "zzg", QxefRTf2.class});
            case 4:
                return zzc;
            case 5:
                OCAzv oCAzv = zzd;
                if (oCAzv != null) {
                    return oCAzv;
                }
                synchronized (UUkLID.class) {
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
