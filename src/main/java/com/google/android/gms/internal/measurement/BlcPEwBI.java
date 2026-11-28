package com.google.android.gms.internal.measurement;

import java.util.List;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class BlcPEwBI extends XxnYoM8 implements DTIDQgE {
    private static final BlcPEwBI zzc;
    private static volatile OCAzv zzd;
    private int zze;
    private ND6vh zzf = XxnYoM8.mK94T();
    private IstGFG zzg;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR extends XxnYoM8.AAnYcst implements DTIDQgE {
        public MY3jR() {
            super(BlcPEwBI.zzc);
        }
    }

    static {
        BlcPEwBI blcPEwBI = new BlcPEwBI();
        zzc = blcPEwBI;
        XxnYoM8.jAM6dcNA(BlcPEwBI.class, blcPEwBI);
    }

    public final List fk0tr() {
        return this.zzf;
    }

    public final IstGFG jdF33N() {
        IstGFG istGFG = this.zzg;
        return istGFG == null ? IstGFG.gA0EO() : istGFG;
    }

    @Override // com.google.android.gms.internal.measurement.XxnYoM8
    public final Object yxejkub(int i10, Object obj, Object obj2) {
        OCAzv mY3jR;
        switch (WKileomV.eszJ2B0a[i10 - 1]) {
            case 1:
                return new BlcPEwBI();
            case 2:
                return new MY3jR();
            case 3:
                return XxnYoM8.mTWLV(zzc, "\u0004\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0001\u0000\u0001\u001b\u0002ဉ\u0000", new Object[]{"zze", "zzf", QxefRTf2.class, "zzg"});
            case 4:
                return zzc;
            case 5:
                OCAzv oCAzv = zzd;
                if (oCAzv != null) {
                    return oCAzv;
                }
                synchronized (BlcPEwBI.class) {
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
