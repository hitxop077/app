package com.google.android.gms.internal.measurement;

import java.util.List;
import kotlin.text.Typography;
import net.one97.paytm.homepage.helper.LE.lqJkkIVotwJU;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class LoLNhIF extends XxnYoM8 implements DTIDQgE {
    private static final LoLNhIF zzc;
    private static volatile OCAzv zzd;
    private int zze;
    private int zzf;
    private boolean zzh;
    private String zzg = "";
    private ND6vh zzi = XxnYoM8.mK94T();

    /* JADX INFO: compiled from: Obfuscated */
    public enum AAnYcst implements UWnL2i {
        UNKNOWN_MATCH_TYPE(0),
        REGEXP(1),
        BEGINS_WITH(2),
        ENDS_WITH(3),
        PARTIAL(4),
        EXACT(5),
        IN_LIST(6);

        private final int zzi;

        AAnYcst(int i10) {
            this.zzi = i10;
        }

        public static KvB4f zzb() {
            return FjpcyPCD.eszJ2B0a;
        }

        @Override // java.lang.Enum
        public final String toString() {
            return "<" + AAnYcst.class.getName() + '@' + Integer.toHexString(System.identityHashCode(this)) + " number=" + this.zzi + " name=" + name() + Typography.greater;
        }

        @Override // com.google.android.gms.internal.measurement.UWnL2i
        public final int zza() {
            return this.zzi;
        }

        public static AAnYcst zza(int i10) {
            switch (i10) {
                case 0:
                    return UNKNOWN_MATCH_TYPE;
                case 1:
                    return REGEXP;
                case 2:
                    return BEGINS_WITH;
                case 3:
                    return ENDS_WITH;
                case 4:
                    return PARTIAL;
                case 5:
                    return EXACT;
                case 6:
                    return IN_LIST;
                default:
                    return null;
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR extends XxnYoM8.AAnYcst implements DTIDQgE {
        public MY3jR() {
            super(LoLNhIF.zzc);
        }
    }

    static {
        LoLNhIF loLNhIF = new LoLNhIF();
        zzc = loLNhIF;
        XxnYoM8.jAM6dcNA(LoLNhIF.class, loLNhIF);
    }

    public static LoLNhIF fk0tr() {
        return zzc;
    }

    public final List ceTXybVl() {
        return this.zzi;
    }

    public final boolean d3penA() {
        return this.zzh;
    }

    public final boolean f4bPf() {
        return (this.zze & 4) != 0;
    }

    public final AAnYcst jdF33N() {
        AAnYcst aAnYcstZza = AAnYcst.zza(this.zzf);
        return aAnYcstZza == null ? AAnYcst.UNKNOWN_MATCH_TYPE : aAnYcstZza;
    }

    public final boolean myMyVU() {
        return (this.zze & 2) != 0;
    }

    public final boolean sgXstV() {
        return (this.zze & 1) != 0;
    }

    public final String z3luKc() {
        return this.zzg;
    }

    public final int zPJpxWz() {
        return this.zzi.size();
    }

    @Override // com.google.android.gms.internal.measurement.XxnYoM8
    public final Object yxejkub(int i10, Object obj, Object obj2) {
        OCAzv mY3jR;
        switch (WEiZIW.eszJ2B0a[i10 - 1]) {
            case 1:
                return new LoLNhIF();
            case 2:
                return new MY3jR();
            case 3:
                return XxnYoM8.mTWLV(zzc, "\u0004\u0004\u0000\u0001\u0001\u0004\u0004\u0000\u0001\u0000\u0001᠌\u0000\u0002ဈ\u0001\u0003ဇ\u0002\u0004\u001a", new Object[]{"zze", "zzf", AAnYcst.zzb(), "zzg", lqJkkIVotwJU.zNrgentxDiKzg, "zzi"});
            case 4:
                return zzc;
            case 5:
                OCAzv oCAzv = zzd;
                if (oCAzv != null) {
                    return oCAzv;
                }
                synchronized (LoLNhIF.class) {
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
