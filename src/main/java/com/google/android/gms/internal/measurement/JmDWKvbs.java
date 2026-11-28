package com.google.android.gms.internal.measurement;

import java.util.List;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class JmDWKvbs extends XxnYoM8 implements DTIDQgE {
    private static final JmDWKvbs zzc;
    private static volatile OCAzv zzd;
    private int zze;
    private int zzf;
    private ND6vh zzg = XxnYoM8.mK94T();
    private ND6vh zzh = XxnYoM8.mK94T();
    private boolean zzi;
    private boolean zzj;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR extends XxnYoM8.AAnYcst implements DTIDQgE {
        public final XHtY1tQ bsO5Vo(int i10) {
            return ((JmDWKvbs) this.vo5p9AUA).jdF33N(i10);
        }

        public final EmRtIy c1pvtY(int i10) {
            return ((JmDWKvbs) this.vo5p9AUA).ceTXybVl(i10);
        }

        public final MY3jR n84TFkA9(int i10, EmRtIy.MY3jR mY3jR) {
            mTWLV();
            JmDWKvbs.fk0tr((JmDWKvbs) this.vo5p9AUA, i10, (EmRtIy) ((XxnYoM8) mY3jR.uYRSwDm()));
            return this;
        }

        public final MY3jR oyaOvpOs(int i10, XHtY1tQ.MY3jR mY3jR) {
            mTWLV();
            JmDWKvbs.gA0EO((JmDWKvbs) this.vo5p9AUA, i10, (XHtY1tQ) ((XxnYoM8) mY3jR.uYRSwDm()));
            return this;
        }

        public final int rtsRj() {
            return ((JmDWKvbs) this.vo5p9AUA).z3luKc();
        }

        public final int sMxPLer() {
            return ((JmDWKvbs) this.vo5p9AUA).d3penA();
        }

        public MY3jR() {
            super(JmDWKvbs.zzc);
        }
    }

    static {
        JmDWKvbs jmDWKvbs = new JmDWKvbs();
        zzc = jmDWKvbs;
        XxnYoM8.jAM6dcNA(JmDWKvbs.class, jmDWKvbs);
    }

    public static /* synthetic */ void fk0tr(JmDWKvbs jmDWKvbs, int i10, EmRtIy emRtIy) {
        emRtIy.getClass();
        ND6vh nD6vh = jmDWKvbs.zzg;
        if (!nD6vh.eszJ2B0a()) {
            jmDWKvbs.zzg = XxnYoM8.uYRSwDm(nD6vh);
        }
        jmDWKvbs.zzg.set(i10, emRtIy);
    }

    public static /* synthetic */ void gA0EO(JmDWKvbs jmDWKvbs, int i10, XHtY1tQ xHtY1tQ) {
        xHtY1tQ.getClass();
        ND6vh nD6vh = jmDWKvbs.zzh;
        if (!nD6vh.eszJ2B0a()) {
            jmDWKvbs.zzh = XxnYoM8.uYRSwDm(nD6vh);
        }
        jmDWKvbs.zzh.set(i10, xHtY1tQ);
    }

    public final EmRtIy ceTXybVl(int i10) {
        return (EmRtIy) this.zzg.get(i10);
    }

    public final int d3penA() {
        return this.zzg.size();
    }

    public final XHtY1tQ jdF33N(int i10) {
        return (XHtY1tQ) this.zzh.get(i10);
    }

    public final List myMyVU() {
        return this.zzh;
    }

    public final List sgXstV() {
        return this.zzg;
    }

    public final boolean ydGaB1bU() {
        return (this.zze & 1) != 0;
    }

    @Override // com.google.android.gms.internal.measurement.XxnYoM8
    public final Object yxejkub(int i10, Object obj, Object obj2) {
        OCAzv mY3jR;
        switch (WEiZIW.eszJ2B0a[i10 - 1]) {
            case 1:
                return new JmDWKvbs();
            case 2:
                return new MY3jR();
            case 3:
                return XxnYoM8.mTWLV(zzc, "\u0004\u0005\u0000\u0001\u0001\u0005\u0005\u0000\u0002\u0000\u0001င\u0000\u0002\u001b\u0003\u001b\u0004ဇ\u0001\u0005ဇ\u0002", new Object[]{"zze", "zzf", "zzg", EmRtIy.class, "zzh", XHtY1tQ.class, "zzi", "zzj"});
            case 4:
                return zzc;
            case 5:
                OCAzv oCAzv = zzd;
                if (oCAzv != null) {
                    return oCAzv;
                }
                synchronized (JmDWKvbs.class) {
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

    public final int z3luKc() {
        return this.zzh.size();
    }

    public final int zPJpxWz() {
        return this.zzf;
    }
}
