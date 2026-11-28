package com.google.android.gms.internal.measurement;

import java.util.Collections;
import java.util.List;
import kotlin.io.ConstantsKt;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class XyHtCm extends XxnYoM8 implements DTIDQgE {
    private static final XyHtCm zzc;
    private static volatile OCAzv zzd;
    private int zze;
    private long zzf;
    private int zzh;
    private boolean zzm;
    private QKCGraM zzr;
    private IWl30kg zzs;
    private IeqQhX zzt;
    private TeLT1 zzu;
    private NrgHOGN zzv;
    private String zzg = "";
    private ND6vh zzi = XxnYoM8.mK94T();
    private ND6vh zzj = XxnYoM8.mK94T();
    private ND6vh zzk = XxnYoM8.mK94T();
    private String zzl = "";
    private ND6vh zzn = XxnYoM8.mK94T();
    private ND6vh zzo = XxnYoM8.mK94T();
    private String zzp = "";
    private String zzq = "";

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR extends XxnYoM8.AAnYcst implements DTIDQgE {
        public final MY3jR bsO5Vo() {
            mTWLV();
            XyHtCm.gA0EO((XyHtCm) this.vo5p9AUA);
            return this;
        }

        public final List c1pvtY() {
            return Collections.unmodifiableList(((XyHtCm) this.vo5p9AUA).m7KrVcu());
        }

        public final List eImdmIyv() {
            return Collections.unmodifiableList(((XyHtCm) this.vo5p9AUA).rrOpSI());
        }

        public final MY3jR n84TFkA9(int i10, ZzUok5.MY3jR mY3jR) {
            mTWLV();
            XyHtCm.fk0tr((XyHtCm) this.vo5p9AUA, i10, (ZzUok5) ((XxnYoM8) mY3jR.uYRSwDm()));
            return this;
        }

        public final ZzUok5 oyaOvpOs(int i10) {
            return ((XyHtCm) this.vo5p9AUA).jdF33N(i10);
        }

        public final int rtsRj() {
            return ((XyHtCm) this.vo5p9AUA).z3luKc();
        }

        public final String sMxPLer() {
            return ((XyHtCm) this.vo5p9AUA).sVizei();
        }

        public MY3jR() {
            super(XyHtCm.zzc);
        }
    }

    static {
        XyHtCm xyHtCm = new XyHtCm();
        zzc = xyHtCm;
        XxnYoM8.jAM6dcNA(XyHtCm.class, xyHtCm);
    }

    public static MY3jR f4bPf() {
        return (MY3jR) zzc.n84TFkA9();
    }

    public static /* synthetic */ void fk0tr(XyHtCm xyHtCm, int i10, ZzUok5 zzUok5) {
        zzUok5.getClass();
        ND6vh nD6vh = xyHtCm.zzj;
        if (!nD6vh.eszJ2B0a()) {
            xyHtCm.zzj = XxnYoM8.uYRSwDm(nD6vh);
        }
        xyHtCm.zzj.set(i10, zzUok5);
    }

    public static /* synthetic */ void gA0EO(XyHtCm xyHtCm) {
        xyHtCm.zzk = XxnYoM8.mK94T();
    }

    public static XyHtCm sgXstV() {
        return zzc;
    }

    public final String aNB31q() {
        return this.zzg;
    }

    public final boolean bzHsCEa() {
        return (this.zze & 128) != 0;
    }

    public final long ceTXybVl() {
        return this.zzf;
    }

    public final QKCGraM d3penA() {
        QKCGraM qKCGraM = this.zzr;
        return qKCGraM == null ? QKCGraM.gA0EO() : qKCGraM;
    }

    public final boolean gOqrBax() {
        return this.zzm;
    }

    public final List hOK23P5() {
        return this.zzn;
    }

    public final boolean jNLC3lHE() {
        return (this.zze & 2) != 0;
    }

    public final ZzUok5 jdF33N(int i10) {
        return (ZzUok5) this.zzj.get(i10);
    }

    public final boolean kOOHmYh() {
        return (this.zze & ConstantsKt.MINIMUM_BLOCK_SIZE) != 0;
    }

    public final List m7KrVcu() {
        return this.zzk;
    }

    public final List rrOpSI() {
        return this.zzo;
    }

    public final String sVizei() {
        return this.zzp;
    }

    public final boolean wZvYQ() {
        return (this.zze & 1) != 0;
    }

    public final IeqQhX ydGaB1bU() {
        IeqQhX ieqQhX = this.zzt;
        return ieqQhX == null ? IeqQhX.gA0EO() : ieqQhX;
    }

    public final List yiLiUsMh() {
        return this.zzi;
    }

    @Override // com.google.android.gms.internal.measurement.XxnYoM8
    public final Object yxejkub(int i10, Object obj, Object obj2) {
        OCAzv mY3jR;
        switch (C0PPI.eszJ2B0a[i10 - 1]) {
            case 1:
                return new XyHtCm();
            case 2:
                return new MY3jR();
            case 3:
                return XxnYoM8.mTWLV(zzc, "\u0004\u0011\u0000\u0001\u0001\u0013\u0011\u0000\u0005\u0000\u0001ဂ\u0000\u0002ဈ\u0001\u0003င\u0002\u0004\u001b\u0005\u001b\u0006\u001b\u0007ဈ\u0003\bဇ\u0004\t\u001b\n\u001b\u000bဈ\u0005\u000eဈ\u0006\u000fဉ\u0007\u0010ဉ\b\u0011ဉ\t\u0012ဉ\n\u0013ဉ\u000b", new Object[]{"zze", "zzf", "zzg", "zzh", "zzi", LuF0Mbnr.class, "zzj", ZzUok5.class, "zzk", JmDWKvbs.class, "zzl", "zzm", "zzn", BlcPEwBI.class, "zzo", WK4bFH.class, "zzp", "zzq", "zzr", "zzs", "zzt", "zzu", "zzv"});
            case 4:
                return zzc;
            case 5:
                OCAzv oCAzv = zzd;
                if (oCAzv != null) {
                    return oCAzv;
                }
                synchronized (XyHtCm.class) {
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
        return this.zzj.size();
    }

    public final int zPJpxWz() {
        return this.zzn.size();
    }
}
