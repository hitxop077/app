package com.google.android.gms.internal.measurement;

import java.util.List;
import kotlin.text.Typography;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class QxefRTf2 extends XxnYoM8 implements DTIDQgE {
    private static final QxefRTf2 zzc;
    private static volatile OCAzv zzd;
    private int zze;
    private int zzf;
    private ND6vh zzg = XxnYoM8.mK94T();
    private String zzh = "";
    private String zzi = "";
    private boolean zzj;
    private double zzk;

    /* JADX INFO: compiled from: Obfuscated */
    public enum AAnYcst implements UWnL2i {
        UNKNOWN(0),
        STRING(1),
        NUMBER(2),
        BOOLEAN(3),
        STATEMENT(4);

        private final int zzg;

        AAnYcst(int i10) {
            this.zzg = i10;
        }

        public static KvB4f zzb() {
            return HdNpBP.eszJ2B0a;
        }

        @Override // java.lang.Enum
        public final String toString() {
            return "<" + AAnYcst.class.getName() + '@' + Integer.toHexString(System.identityHashCode(this)) + " number=" + this.zzg + " name=" + name() + Typography.greater;
        }

        @Override // com.google.android.gms.internal.measurement.UWnL2i
        public final int zza() {
            return this.zzg;
        }

        public static AAnYcst zza(int i10) {
            if (i10 == 0) {
                return UNKNOWN;
            }
            if (i10 == 1) {
                return STRING;
            }
            if (i10 == 2) {
                return NUMBER;
            }
            if (i10 == 3) {
                return BOOLEAN;
            }
            if (i10 != 4) {
                return null;
            }
            return STATEMENT;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR extends XxnYoM8.AAnYcst implements DTIDQgE {
        public MY3jR() {
            super(QxefRTf2.zzc);
        }
    }

    static {
        QxefRTf2 qxefRTf2 = new QxefRTf2();
        zzc = qxefRTf2;
        XxnYoM8.jAM6dcNA(QxefRTf2.class, qxefRTf2);
    }

    public final String ceTXybVl() {
        return this.zzi;
    }

    public final List d3penA() {
        return this.zzg;
    }

    public final boolean f4bPf() {
        return this.zzj;
    }

    public final AAnYcst gA0EO() {
        AAnYcst aAnYcstZza = AAnYcst.zza(this.zzf);
        return aAnYcstZza == null ? AAnYcst.UNKNOWN : aAnYcstZza;
    }

    public final double jdF33N() {
        return this.zzk;
    }

    public final boolean myMyVU() {
        return (this.zze & 8) != 0;
    }

    public final boolean sgXstV() {
        return (this.zze & 16) != 0;
    }

    public final boolean ydGaB1bU() {
        return (this.zze & 4) != 0;
    }

    @Override // com.google.android.gms.internal.measurement.XxnYoM8
    public final Object yxejkub(int i10, Object obj, Object obj2) {
        OCAzv mY3jR;
        switch (WKileomV.eszJ2B0a[i10 - 1]) {
            case 1:
                return new QxefRTf2();
            case 2:
                return new MY3jR();
            case 3:
                return XxnYoM8.mTWLV(zzc, "\u0004\u0006\u0000\u0001\u0001\u0006\u0006\u0000\u0001\u0000\u0001᠌\u0000\u0002\u001b\u0003ဈ\u0001\u0004ဈ\u0002\u0005ဇ\u0003\u0006က\u0004", new Object[]{"zze", "zzf", AAnYcst.zzb(), "zzg", QxefRTf2.class, "zzh", "zzi", "zzj", "zzk"});
            case 4:
                return zzc;
            case 5:
                OCAzv oCAzv = zzd;
                if (oCAzv != null) {
                    return oCAzv;
                }
                synchronized (QxefRTf2.class) {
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

    public final String z3luKc() {
        return this.zzh;
    }
}
