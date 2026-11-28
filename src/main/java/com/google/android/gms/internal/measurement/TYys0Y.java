package com.google.android.gms.internal.measurement;

import kotlin.text.Typography;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class TYys0Y extends XxnYoM8 implements DTIDQgE {
    private static final TYys0Y zzc;
    private static volatile OCAzv zzd;
    private int zze;
    private int zzf;
    private boolean zzg;
    private String zzh = "";
    private String zzi = "";
    private String zzj = "";

    /* JADX INFO: compiled from: Obfuscated */
    public enum AAnYcst implements UWnL2i {
        UNKNOWN_COMPARISON_TYPE(0),
        LESS_THAN(1),
        GREATER_THAN(2),
        EQUAL(3),
        BETWEEN(4);

        private final int zzg;

        AAnYcst(int i10) {
            this.zzg = i10;
        }

        public static KvB4f zzb() {
            return Mxizm49z.eszJ2B0a;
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
                return UNKNOWN_COMPARISON_TYPE;
            }
            if (i10 == 1) {
                return LESS_THAN;
            }
            if (i10 == 2) {
                return GREATER_THAN;
            }
            if (i10 == 3) {
                return EQUAL;
            }
            if (i10 != 4) {
                return null;
            }
            return BETWEEN;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR extends XxnYoM8.AAnYcst implements DTIDQgE {
        public MY3jR() {
            super(TYys0Y.zzc);
        }
    }

    static {
        TYys0Y tYys0Y = new TYys0Y();
        zzc = tYys0Y;
        XxnYoM8.jAM6dcNA(TYys0Y.class, tYys0Y);
    }

    public static TYys0Y fk0tr() {
        return zzc;
    }

    public final boolean aNB31q() {
        return (this.zze & 16) != 0;
    }

    public final String ceTXybVl() {
        return this.zzj;
    }

    public final String d3penA() {
        return this.zzi;
    }

    public final boolean f4bPf() {
        return this.zzg;
    }

    public final AAnYcst jdF33N() {
        AAnYcst aAnYcstZza = AAnYcst.zza(this.zzf);
        return aAnYcstZza == null ? AAnYcst.UNKNOWN_COMPARISON_TYPE : aAnYcstZza;
    }

    public final boolean myMyVU() {
        return (this.zze & 1) != 0;
    }

    public final boolean sVizei() {
        return (this.zze & 8) != 0;
    }

    public final boolean sgXstV() {
        return (this.zze & 4) != 0;
    }

    public final boolean ydGaB1bU() {
        return (this.zze & 2) != 0;
    }

    @Override // com.google.android.gms.internal.measurement.XxnYoM8
    public final Object yxejkub(int i10, Object obj, Object obj2) {
        OCAzv mY3jR;
        switch (WEiZIW.eszJ2B0a[i10 - 1]) {
            case 1:
                return new TYys0Y();
            case 2:
                return new MY3jR();
            case 3:
                return XxnYoM8.mTWLV(zzc, "\u0004\u0005\u0000\u0001\u0001\u0005\u0005\u0000\u0000\u0000\u0001᠌\u0000\u0002ဇ\u0001\u0003ဈ\u0002\u0004ဈ\u0003\u0005ဈ\u0004", new Object[]{"zze", "zzf", AAnYcst.zzb(), "zzg", "zzh", "zzi", "zzj"});
            case 4:
                return zzc;
            case 5:
                OCAzv oCAzv = zzd;
                if (oCAzv != null) {
                    return oCAzv;
                }
                synchronized (TYys0Y.class) {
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
