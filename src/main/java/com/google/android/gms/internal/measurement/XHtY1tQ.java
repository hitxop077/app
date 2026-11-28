package com.google.android.gms.internal.measurement;

import java.util.List;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class XHtY1tQ extends XxnYoM8 implements DTIDQgE {
    private static final XHtY1tQ zzc;
    private static volatile OCAzv zzd;
    private int zze;
    private int zzf;
    private String zzg = "";
    private ND6vh zzh = XxnYoM8.mK94T();
    private boolean zzi;
    private TYys0Y zzj;
    private boolean zzk;
    private boolean zzl;
    private boolean zzm;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR extends XxnYoM8.AAnYcst implements DTIDQgE {
        public final ZwLPSrZ bsO5Vo(int i10) {
            return ((XHtY1tQ) this.vo5p9AUA).jdF33N(i10);
        }

        public final MY3jR n84TFkA9(String str) {
            mTWLV();
            XHtY1tQ.fk0tr((XHtY1tQ) this.vo5p9AUA, str);
            return this;
        }

        public final MY3jR oyaOvpOs(int i10, ZwLPSrZ zwLPSrZ) {
            mTWLV();
            XHtY1tQ.gA0EO((XHtY1tQ) this.vo5p9AUA, i10, zwLPSrZ);
            return this;
        }

        public final int rtsRj() {
            return ((XHtY1tQ) this.vo5p9AUA).zPJpxWz();
        }

        public final String sMxPLer() {
            return ((XHtY1tQ) this.vo5p9AUA).myMyVU();
        }

        public MY3jR() {
            super(XHtY1tQ.zzc);
        }
    }

    static {
        XHtY1tQ xHtY1tQ = new XHtY1tQ();
        zzc = xHtY1tQ;
        XxnYoM8.jAM6dcNA(XHtY1tQ.class, xHtY1tQ);
    }

    public static MY3jR ceTXybVl() {
        return (MY3jR) zzc.n84TFkA9();
    }

    public static /* synthetic */ void fk0tr(XHtY1tQ xHtY1tQ, String str) {
        str.getClass();
        xHtY1tQ.zze |= 2;
        xHtY1tQ.zzg = str;
    }

    public static /* synthetic */ void gA0EO(XHtY1tQ xHtY1tQ, int i10, ZwLPSrZ zwLPSrZ) {
        zwLPSrZ.getClass();
        ND6vh nD6vh = xHtY1tQ.zzh;
        if (!nD6vh.eszJ2B0a()) {
            xHtY1tQ.zzh = XxnYoM8.uYRSwDm(nD6vh);
        }
        xHtY1tQ.zzh.set(i10, zwLPSrZ);
    }

    public final boolean aNB31q() {
        return this.zzl;
    }

    public final TYys0Y f4bPf() {
        TYys0Y tYys0Y = this.zzj;
        return tYys0Y == null ? TYys0Y.fk0tr() : tYys0Y;
    }

    public final boolean hOK23P5() {
        return (this.zze & 64) != 0;
    }

    public final ZwLPSrZ jdF33N(int i10) {
        return (ZwLPSrZ) this.zzh.get(i10);
    }

    public final boolean m7KrVcu() {
        return (this.zze & 8) != 0;
    }

    public final String myMyVU() {
        return this.zzg;
    }

    public final boolean rrOpSI() {
        return (this.zze & 1) != 0;
    }

    public final boolean sVizei() {
        return this.zzm;
    }

    public final List sgXstV() {
        return this.zzh;
    }

    public final boolean ydGaB1bU() {
        return this.zzk;
    }

    @Override // com.google.android.gms.internal.measurement.XxnYoM8
    public final Object yxejkub(int i10, Object obj, Object obj2) {
        OCAzv mY3jR;
        switch (WEiZIW.eszJ2B0a[i10 - 1]) {
            case 1:
                return new XHtY1tQ();
            case 2:
                return new MY3jR();
            case 3:
                return XxnYoM8.mTWLV(zzc, "\u0004\b\u0000\u0001\u0001\b\b\u0000\u0001\u0000\u0001င\u0000\u0002ဈ\u0001\u0003\u001b\u0004ဇ\u0002\u0005ဉ\u0003\u0006ဇ\u0004\u0007ဇ\u0005\bဇ\u0006", new Object[]{"zze", "zzf", "zzg", "zzh", ZwLPSrZ.class, "zzi", "zzj", "zzk", "zzl", "zzm"});
            case 4:
                return zzc;
            case 5:
                OCAzv oCAzv = zzd;
                if (oCAzv != null) {
                    return oCAzv;
                }
                synchronized (XHtY1tQ.class) {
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
        return this.zzf;
    }

    public final int zPJpxWz() {
        return this.zzh.size();
    }
}
