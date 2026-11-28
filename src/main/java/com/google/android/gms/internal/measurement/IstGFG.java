package com.google.android.gms.internal.measurement;

import java.util.List;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class IstGFG extends XxnYoM8 implements DTIDQgE {
    private static final IstGFG zzc;
    private static volatile OCAzv zzd;
    private ND6vh zze = XxnYoM8.mK94T();

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR extends XxnYoM8.AAnYcst implements DTIDQgE {
        public MY3jR() {
            super(IstGFG.zzc);
        }
    }

    static {
        IstGFG istGFG = new IstGFG();
        zzc = istGFG;
        XxnYoM8.jAM6dcNA(IstGFG.class, istGFG);
    }

    public static IstGFG gA0EO() {
        return zzc;
    }

    public final List fk0tr() {
        return this.zze;
    }

    @Override // com.google.android.gms.internal.measurement.XxnYoM8
    public final Object yxejkub(int i10, Object obj, Object obj2) {
        OCAzv mY3jR;
        switch (WKileomV.eszJ2B0a[i10 - 1]) {
            case 1:
                return new IstGFG();
            case 2:
                return new MY3jR();
            case 3:
                return XxnYoM8.mTWLV(zzc, "\u0004\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u001b", new Object[]{"zze", UUkLID.class});
            case 4:
                return zzc;
            case 5:
                OCAzv oCAzv = zzd;
                if (oCAzv != null) {
                    return oCAzv;
                }
                synchronized (IstGFG.class) {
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
        return this.zze.size();
    }
}
