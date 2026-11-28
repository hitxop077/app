package com.google.android.gms.internal.measurement;

import java.util.List;
import kotlin.text.Typography;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class QKCGraM extends XxnYoM8 implements DTIDQgE {
    private static final QKCGraM zzc;
    private static volatile OCAzv zzd;
    private int zze;
    private boolean zzi;
    private ND6vh zzf = XxnYoM8.mK94T();
    private ND6vh zzg = XxnYoM8.mK94T();
    private ND6vh zzh = XxnYoM8.mK94T();
    private ND6vh zzj = XxnYoM8.mK94T();

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst extends XxnYoM8 implements DTIDQgE {
        private static final AAnYcst zzc;
        private static volatile OCAzv zzd;
        private int zze;
        private int zzf;
        private int zzg;

        /* JADX INFO: compiled from: Obfuscated */
        public static final class MY3jR extends XxnYoM8.AAnYcst implements DTIDQgE {
            public MY3jR() {
                super(AAnYcst.zzc);
            }
        }

        static {
            AAnYcst aAnYcst = new AAnYcst();
            zzc = aAnYcst;
            XxnYoM8.jAM6dcNA(AAnYcst.class, aAnYcst);
        }

        public final N1vNRFSd fk0tr() {
            N1vNRFSd n1vNRFSdZza = N1vNRFSd.zza(this.zzf);
            return n1vNRFSdZza == null ? N1vNRFSd.CONSENT_TYPE_UNSPECIFIED : n1vNRFSdZza;
        }

        public final LNd998w gA0EO() {
            LNd998w lNd998wZza = LNd998w.zza(this.zzg);
            return lNd998wZza == null ? LNd998w.CONSENT_STATUS_UNSPECIFIED : lNd998wZza;
        }

        @Override // com.google.android.gms.internal.measurement.XxnYoM8
        public final Object yxejkub(int i10, Object obj, Object obj2) {
            OCAzv mY3jR;
            switch (C0PPI.eszJ2B0a[i10 - 1]) {
                case 1:
                    return new AAnYcst();
                case 2:
                    return new MY3jR();
                case 3:
                    return XxnYoM8.mTWLV(zzc, "\u0004\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001᠌\u0000\u0002᠌\u0001", new Object[]{"zze", "zzf", N1vNRFSd.zzb(), "zzg", LNd998w.zzb()});
                case 4:
                    return zzc;
                case 5:
                    OCAzv oCAzv = zzd;
                    if (oCAzv != null) {
                        return oCAzv;
                    }
                    synchronized (AAnYcst.class) {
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

    /* JADX INFO: compiled from: Obfuscated */
    public enum LNd998w implements UWnL2i {
        CONSENT_STATUS_UNSPECIFIED(0),
        GRANTED(1),
        DENIED(2);

        private final int zze;

        LNd998w(int i10) {
            this.zze = i10;
        }

        public static KvB4f zzb() {
            return Acgsei.eszJ2B0a;
        }

        @Override // java.lang.Enum
        public final String toString() {
            return "<" + LNd998w.class.getName() + '@' + Integer.toHexString(System.identityHashCode(this)) + " number=" + this.zze + " name=" + name() + Typography.greater;
        }

        @Override // com.google.android.gms.internal.measurement.UWnL2i
        public final int zza() {
            return this.zze;
        }

        public static LNd998w zza(int i10) {
            if (i10 == 0) {
                return CONSENT_STATUS_UNSPECIFIED;
            }
            if (i10 == 1) {
                return GRANTED;
            }
            if (i10 != 2) {
                return null;
            }
            return DENIED;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR extends XxnYoM8.AAnYcst implements DTIDQgE {
        public MY3jR() {
            super(QKCGraM.zzc);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public enum N1vNRFSd implements UWnL2i {
        CONSENT_TYPE_UNSPECIFIED(0),
        AD_STORAGE(1),
        ANALYTICS_STORAGE(2),
        AD_USER_DATA(3),
        AD_PERSONALIZATION(4);

        private final int zzg;

        N1vNRFSd(int i10) {
            this.zzg = i10;
        }

        public static KvB4f zzb() {
            return XlD7V.eszJ2B0a;
        }

        @Override // java.lang.Enum
        public final String toString() {
            return "<" + N1vNRFSd.class.getName() + '@' + Integer.toHexString(System.identityHashCode(this)) + " number=" + this.zzg + " name=" + name() + Typography.greater;
        }

        @Override // com.google.android.gms.internal.measurement.UWnL2i
        public final int zza() {
            return this.zzg;
        }

        public static N1vNRFSd zza(int i10) {
            if (i10 == 0) {
                return CONSENT_TYPE_UNSPECIFIED;
            }
            if (i10 == 1) {
                return AD_STORAGE;
            }
            if (i10 == 2) {
                return ANALYTICS_STORAGE;
            }
            if (i10 == 3) {
                return AD_USER_DATA;
            }
            if (i10 != 4) {
                return null;
            }
            return AD_PERSONALIZATION;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class RFQ3AA8 extends XxnYoM8 implements DTIDQgE {
        private static final RFQ3AA8 zzc;
        private static volatile OCAzv zzd;
        private int zze;
        private int zzf;
        private int zzg;

        /* JADX INFO: compiled from: Obfuscated */
        public static final class MY3jR extends XxnYoM8.AAnYcst implements DTIDQgE {
            public MY3jR() {
                super(RFQ3AA8.zzc);
            }
        }

        static {
            RFQ3AA8 rfq3aa8 = new RFQ3AA8();
            zzc = rfq3aa8;
            XxnYoM8.jAM6dcNA(RFQ3AA8.class, rfq3aa8);
        }

        public final N1vNRFSd fk0tr() {
            N1vNRFSd n1vNRFSdZza = N1vNRFSd.zza(this.zzf);
            return n1vNRFSdZza == null ? N1vNRFSd.CONSENT_TYPE_UNSPECIFIED : n1vNRFSdZza;
        }

        public final N1vNRFSd gA0EO() {
            N1vNRFSd n1vNRFSdZza = N1vNRFSd.zza(this.zzg);
            return n1vNRFSdZza == null ? N1vNRFSd.CONSENT_TYPE_UNSPECIFIED : n1vNRFSdZza;
        }

        @Override // com.google.android.gms.internal.measurement.XxnYoM8
        public final Object yxejkub(int i10, Object obj, Object obj2) {
            OCAzv mY3jR;
            switch (C0PPI.eszJ2B0a[i10 - 1]) {
                case 1:
                    return new RFQ3AA8();
                case 2:
                    return new MY3jR();
                case 3:
                    return XxnYoM8.mTWLV(zzc, "\u0004\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001᠌\u0000\u0002᠌\u0001", new Object[]{"zze", "zzf", N1vNRFSd.zzb(), "zzg", N1vNRFSd.zzb()});
                case 4:
                    return zzc;
                case 5:
                    OCAzv oCAzv = zzd;
                    if (oCAzv != null) {
                        return oCAzv;
                    }
                    synchronized (RFQ3AA8.class) {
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

    /* JADX INFO: compiled from: Obfuscated */
    public static final class XbU7b extends XxnYoM8 implements DTIDQgE {
        private static final XbU7b zzc;
        private static volatile OCAzv zzd;
        private int zze;
        private String zzf = "";
        private String zzg = "";

        /* JADX INFO: compiled from: Obfuscated */
        public static final class MY3jR extends XxnYoM8.AAnYcst implements DTIDQgE {
            public MY3jR() {
                super(XbU7b.zzc);
            }
        }

        static {
            XbU7b xbU7b = new XbU7b();
            zzc = xbU7b;
            XxnYoM8.jAM6dcNA(XbU7b.class, xbU7b);
        }

        public final String gA0EO() {
            return this.zzf;
        }

        @Override // com.google.android.gms.internal.measurement.XxnYoM8
        public final Object yxejkub(int i10, Object obj, Object obj2) {
            OCAzv mY3jR;
            switch (C0PPI.eszJ2B0a[i10 - 1]) {
                case 1:
                    return new XbU7b();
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
                    synchronized (XbU7b.class) {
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

    static {
        QKCGraM qKCGraM = new QKCGraM();
        zzc = qKCGraM;
        XxnYoM8.jAM6dcNA(QKCGraM.class, qKCGraM);
    }

    public static QKCGraM gA0EO() {
        return zzc;
    }

    public final List ceTXybVl() {
        return this.zzg;
    }

    public final List d3penA() {
        return this.zzj;
    }

    public final boolean f4bPf() {
        return this.zzi;
    }

    public final List fk0tr() {
        return this.zzh;
    }

    public final boolean myMyVU() {
        return (this.zze & 1) != 0;
    }

    @Override // com.google.android.gms.internal.measurement.XxnYoM8
    public final Object yxejkub(int i10, Object obj, Object obj2) {
        OCAzv mY3jR;
        switch (C0PPI.eszJ2B0a[i10 - 1]) {
            case 1:
                return new QKCGraM();
            case 2:
                return new MY3jR();
            case 3:
                return XxnYoM8.mTWLV(zzc, "\u0004\u0005\u0000\u0001\u0001\u0005\u0005\u0000\u0004\u0000\u0001\u001b\u0002\u001b\u0003\u001b\u0004ဇ\u0000\u0005\u001b", new Object[]{"zze", "zzf", AAnYcst.class, "zzg", RFQ3AA8.class, "zzh", XbU7b.class, "zzi", "zzj", AAnYcst.class});
            case 4:
                return zzc;
            case 5:
                OCAzv oCAzv = zzd;
                if (oCAzv != null) {
                    return oCAzv;
                }
                synchronized (QKCGraM.class) {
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

    public final List z3luKc() {
        return this.zzf;
    }
}
