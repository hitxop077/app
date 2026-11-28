package com.google.android.gms.internal.measurement;

import kotlin.text.Typography;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class BfwhFBL extends XxnYoM8 implements DTIDQgE {
    private static final BfwhFBL zzc;
    private static volatile OCAzv zzd;
    private int zze;
    private int zzf = 1;
    private ND6vh zzg = XxnYoM8.mK94T();

    /* JADX INFO: compiled from: Obfuscated */
    public enum AAnYcst implements UWnL2i {
        RADS(1),
        PROVISIONING(2);

        private final int zzd;

        AAnYcst(int i10) {
            this.zzd = i10;
        }

        public static KvB4f zzb() {
            return RwTuuqnz.eszJ2B0a;
        }

        @Override // java.lang.Enum
        public final String toString() {
            return "<" + AAnYcst.class.getName() + '@' + Integer.toHexString(System.identityHashCode(this)) + " number=" + this.zzd + " name=" + name() + Typography.greater;
        }

        @Override // com.google.android.gms.internal.measurement.UWnL2i
        public final int zza() {
            return this.zzd;
        }

        public static AAnYcst zza(int i10) {
            if (i10 == 1) {
                return RADS;
            }
            if (i10 != 2) {
                return null;
            }
            return PROVISIONING;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR extends XxnYoM8.AAnYcst implements DTIDQgE {
        public final MY3jR rtsRj(EqoNERY.MY3jR mY3jR) {
            mTWLV();
            BfwhFBL.gA0EO((BfwhFBL) this.vo5p9AUA, (EqoNERY) ((XxnYoM8) mY3jR.uYRSwDm()));
            return this;
        }

        public MY3jR() {
            super(BfwhFBL.zzc);
        }
    }

    static {
        BfwhFBL bfwhFBL = new BfwhFBL();
        zzc = bfwhFBL;
        XxnYoM8.jAM6dcNA(BfwhFBL.class, bfwhFBL);
    }

    public static /* synthetic */ void gA0EO(BfwhFBL bfwhFBL, EqoNERY eqoNERY) {
        eqoNERY.getClass();
        ND6vh nD6vh = bfwhFBL.zzg;
        if (!nD6vh.eszJ2B0a()) {
            bfwhFBL.zzg = XxnYoM8.uYRSwDm(nD6vh);
        }
        bfwhFBL.zzg.add(eqoNERY);
    }

    public static MY3jR jdF33N() {
        return (MY3jR) zzc.n84TFkA9();
    }

    @Override // com.google.android.gms.internal.measurement.XxnYoM8
    public final Object yxejkub(int i10, Object obj, Object obj2) {
        OCAzv mY3jR;
        switch (ZCSXESq.eszJ2B0a[i10 - 1]) {
            case 1:
                return new BfwhFBL();
            case 2:
                return new MY3jR();
            case 3:
                return XxnYoM8.mTWLV(zzc, "\u0004\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0001\u0000\u0001᠌\u0000\u0002\u001b", new Object[]{"zze", "zzf", AAnYcst.zzb(), "zzg", EqoNERY.class});
            case 4:
                return zzc;
            case 5:
                OCAzv oCAzv = zzd;
                if (oCAzv != null) {
                    return oCAzv;
                }
                synchronized (BfwhFBL.class) {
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
