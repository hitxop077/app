package com.google.android.gms.internal.measurement;

import java.util.Collections;
import java.util.List;
import kotlin.text.Typography;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class WNxFDvX extends XxnYoM8 implements DTIDQgE {
    private static final WNxFDvX zzc;
    private static volatile OCAzv zzd;
    private int zze;
    private ND6vh zzf = XxnYoM8.mK94T();
    private String zzg = "";
    private String zzh = "";
    private int zzi;

    /* JADX INFO: compiled from: Obfuscated */
    public enum AAnYcst implements UWnL2i {
        SDK(0),
        SGTM(1);

        private final int zzd;

        AAnYcst(int i10) {
            this.zzd = i10;
        }

        public static KvB4f zzb() {
            return IxACKa.eszJ2B0a;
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
            if (i10 == 0) {
                return SDK;
            }
            if (i10 != 1) {
                return null;
            }
            return SGTM;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR extends XxnYoM8.AAnYcst implements DTIDQgE {
        public final MY3jR bsO5Vo(String str) {
            mTWLV();
            WNxFDvX.ceTXybVl((WNxFDvX) this.vo5p9AUA, str);
            return this;
        }

        public final MY3jR c1pvtY() {
            mTWLV();
            WNxFDvX.f4bPf((WNxFDvX) this.vo5p9AUA);
            return this;
        }

        public final MY3jR eImdmIyv(String str) {
            mTWLV();
            WNxFDvX.myMyVU((WNxFDvX) this.vo5p9AUA, str);
            return this;
        }

        public final List eTQUrp() {
            return Collections.unmodifiableList(((WNxFDvX) this.vo5p9AUA).sVizei());
        }

        public final String mK94T() {
            return ((WNxFDvX) this.vo5p9AUA).ydGaB1bU();
        }

        public final MY3jR n84TFkA9(Iterable iterable) {
            mTWLV();
            WNxFDvX.z3luKc((WNxFDvX) this.vo5p9AUA, iterable);
            return this;
        }

        public final MY3jR oyaOvpOs(MF0hzK.MY3jR mY3jR) {
            mTWLV();
            WNxFDvX.fk0tr((WNxFDvX) this.vo5p9AUA, (MF0hzK) ((XxnYoM8) mY3jR.uYRSwDm()));
            return this;
        }

        public final int rtsRj() {
            return ((WNxFDvX) this.vo5p9AUA).zPJpxWz();
        }

        public final MF0hzK sMxPLer(int i10) {
            return ((WNxFDvX) this.vo5p9AUA).gA0EO(0);
        }

        public MY3jR() {
            super(WNxFDvX.zzc);
        }
    }

    static {
        WNxFDvX wNxFDvX = new WNxFDvX();
        zzc = wNxFDvX;
        XxnYoM8.jAM6dcNA(WNxFDvX.class, wNxFDvX);
    }

    public static /* synthetic */ void ceTXybVl(WNxFDvX wNxFDvX, String str) {
        str.getClass();
        wNxFDvX.zze |= 1;
        wNxFDvX.zzg = str;
    }

    public static MY3jR d3penA() {
        return (MY3jR) zzc.n84TFkA9();
    }

    public static /* synthetic */ void f4bPf(WNxFDvX wNxFDvX) {
        wNxFDvX.zzf = XxnYoM8.mK94T();
    }

    public static /* synthetic */ void fk0tr(WNxFDvX wNxFDvX, MF0hzK mF0hzK) {
        mF0hzK.getClass();
        wNxFDvX.hOK23P5();
        wNxFDvX.zzf.add(mF0hzK);
    }

    public static MY3jR jdF33N(WNxFDvX wNxFDvX) {
        return (MY3jR) zzc.qLLw0g(wNxFDvX);
    }

    public static /* synthetic */ void myMyVU(WNxFDvX wNxFDvX, String str) {
        str.getClass();
        wNxFDvX.zze |= 2;
        wNxFDvX.zzh = str;
    }

    public static /* synthetic */ void z3luKc(WNxFDvX wNxFDvX, Iterable iterable) {
        wNxFDvX.hOK23P5();
        PYjlD.osx7Pl0E(iterable, wNxFDvX.zzf);
    }

    public final String aNB31q() {
        return this.zzh;
    }

    public final MF0hzK gA0EO(int i10) {
        return (MF0hzK) this.zzf.get(0);
    }

    public final void hOK23P5() {
        ND6vh nD6vh = this.zzf;
        if (nD6vh.eszJ2B0a()) {
            return;
        }
        this.zzf = XxnYoM8.uYRSwDm(nD6vh);
    }

    public final boolean m7KrVcu() {
        return (this.zze & 1) != 0;
    }

    public final boolean rrOpSI() {
        return (this.zze & 2) != 0;
    }

    public final List sVizei() {
        return this.zzf;
    }

    public final String ydGaB1bU() {
        return this.zzg;
    }

    @Override // com.google.android.gms.internal.measurement.XxnYoM8
    public final Object yxejkub(int i10, Object obj, Object obj2) {
        OCAzv mY3jR;
        switch (ZCSXESq.eszJ2B0a[i10 - 1]) {
            case 1:
                return new WNxFDvX();
            case 2:
                return new MY3jR();
            case 3:
                return XxnYoM8.mTWLV(zzc, "\u0004\u0004\u0000\u0001\u0001\t\u0004\u0000\u0001\u0000\u0001\u001b\u0007ဈ\u0000\bဈ\u0001\t᠌\u0002", new Object[]{"zze", "zzf", MF0hzK.class, "zzg", "zzh", "zzi", AAnYcst.zzb()});
            case 4:
                return zzc;
            case 5:
                OCAzv oCAzv = zzd;
                if (oCAzv != null) {
                    return oCAzv;
                }
                synchronized (WNxFDvX.class) {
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
        return this.zzf.size();
    }
}
