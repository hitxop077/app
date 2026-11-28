package f3xyot;

import android.graphics.Path;
import android.graphics.PathMeasure;
import android.graphics.PointF;
import com.airbnb.lottie.FsJiNjAN;
import com.airbnb.lottie.QChIE25g;
import java.util.List;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public class SFMiYa implements VVpVRy, bdf11f7.MY3jR.AAnYcst, Lx1jI {
    public final gvghbx0k.Lx1jI.MY3jR dUI84;
    public final String ivfTYNl;
    public boolean jAM6dcNA;
    public final bdf11f7.MY3jR mTWLV;
    public final boolean oZ7qYn;
    public final QChIE25g osx7Pl0E;
    public final bdf11f7.MY3jR q1ORKN;
    public final bdf11f7.MY3jR qLLw0g;
    public final boolean rjljd6i;
    public final bdf11f7.MY3jR uTIfLNK0;
    public final bdf11f7.MY3jR uYRSwDm;
    public final bdf11f7.MY3jR yxejkub;
    public final bdf11f7.MY3jR zPJpxWz;
    public final Path eszJ2B0a = new Path();
    public final Path aXYSYCVY = new Path();
    public final PathMeasure eLbhX59K = new PathMeasure();
    public final float[] zDWsfFRp = new float[2];
    public final AAnYcst rJCQt16 = new AAnYcst();

    /* JADX INFO: compiled from: Obfuscated */
    public static /* synthetic */ class MY3jR {
        public static final /* synthetic */ int[] eszJ2B0a;

        static {
            int[] iArr = new int[gvghbx0k.Lx1jI.MY3jR.values().length];
            eszJ2B0a = iArr;
            try {
                iArr[gvghbx0k.Lx1jI.MY3jR.STAR.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                eszJ2B0a[gvghbx0k.Lx1jI.MY3jR.POLYGON.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    public SFMiYa(QChIE25g qChIE25g, qj7xas.AAnYcst aAnYcst, gvghbx0k.Lx1jI lx1jI) {
        this.osx7Pl0E = qChIE25g;
        this.ivfTYNl = lx1jI.zDWsfFRp();
        gvghbx0k.Lx1jI.MY3jR mY3jRZPJpxWz = lx1jI.zPJpxWz();
        this.dUI84 = mY3jRZPJpxWz;
        this.oZ7qYn = lx1jI.qLLw0g();
        this.rjljd6i = lx1jI.q1ORKN();
        bdf11f7.LNd998w lNd998wEszJ2B0a = lx1jI.dUI84().eszJ2B0a();
        this.zPJpxWz = lNd998wEszJ2B0a;
        bdf11f7.MY3jR mY3jREszJ2B0a = lx1jI.oZ7qYn().eszJ2B0a();
        this.qLLw0g = mY3jREszJ2B0a;
        bdf11f7.LNd998w lNd998wEszJ2B0a2 = lx1jI.rjljd6i().eszJ2B0a();
        this.q1ORKN = lNd998wEszJ2B0a2;
        bdf11f7.LNd998w lNd998wEszJ2B0a3 = lx1jI.ivfTYNl().eszJ2B0a();
        this.uYRSwDm = lNd998wEszJ2B0a3;
        bdf11f7.LNd998w lNd998wEszJ2B0a4 = lx1jI.osx7Pl0E().eszJ2B0a();
        this.mTWLV = lNd998wEszJ2B0a4;
        gvghbx0k.Lx1jI.MY3jR mY3jR = gvghbx0k.Lx1jI.MY3jR.STAR;
        if (mY3jRZPJpxWz == mY3jR) {
            this.uTIfLNK0 = lx1jI.aXYSYCVY().eszJ2B0a();
            this.yxejkub = lx1jI.eLbhX59K().eszJ2B0a();
        } else {
            this.uTIfLNK0 = null;
            this.yxejkub = null;
        }
        aAnYcst.rjljd6i(lNd998wEszJ2B0a);
        aAnYcst.rjljd6i(mY3jREszJ2B0a);
        aAnYcst.rjljd6i(lNd998wEszJ2B0a2);
        aAnYcst.rjljd6i(lNd998wEszJ2B0a3);
        aAnYcst.rjljd6i(lNd998wEszJ2B0a4);
        if (mY3jRZPJpxWz == mY3jR) {
            aAnYcst.rjljd6i(this.uTIfLNK0);
            aAnYcst.rjljd6i(this.yxejkub);
        }
        lNd998wEszJ2B0a.eszJ2B0a(this);
        mY3jREszJ2B0a.eszJ2B0a(this);
        lNd998wEszJ2B0a2.eszJ2B0a(this);
        lNd998wEszJ2B0a3.eszJ2B0a(this);
        lNd998wEszJ2B0a4.eszJ2B0a(this);
        if (mY3jRZPJpxWz == mY3jR) {
            this.uTIfLNK0.eszJ2B0a(this);
            this.yxejkub.eszJ2B0a(this);
        }
    }

    private void zPJpxWz() {
        this.jAM6dcNA = false;
        this.osx7Pl0E.invalidateSelf();
    }

    @Override // f3xyot.RFQ3AA8
    public void dUI84(List list, List list2) {
        for (int i10 = 0; i10 < list.size(); i10++) {
            RFQ3AA8 rfq3aa8 = (RFQ3AA8) list.get(i10);
            if (rfq3aa8 instanceof JmXmcSi) {
                JmXmcSi jmXmcSi = (JmXmcSi) rfq3aa8;
                if (jmXmcSi.zPJpxWz() == gvghbx0k.AXWzg4r.MY3jR.SIMULTANEOUSLY) {
                    this.rJCQt16.eszJ2B0a(jmXmcSi);
                    jmXmcSi.eszJ2B0a(this);
                }
            }
        }
    }

    @Override // h7sblt.XbU7b
    public void eLbhX59K(h7sblt.N1vNRFSd n1vNRFSd, int i10, List list, h7sblt.N1vNRFSd n1vNRFSd2) {
        j05nfv3.Lx1jI.qLLw0g(n1vNRFSd, i10, list, n1vNRFSd2, this);
    }

    @Override // h7sblt.XbU7b
    public void eszJ2B0a(Object obj, j87p84j.RFQ3AA8 rfq3aa8) {
        bdf11f7.MY3jR mY3jR;
        bdf11f7.MY3jR mY3jR2;
        if (obj == FsJiNjAN.sMxPLer) {
            this.zPJpxWz.yxejkub(rfq3aa8);
            return;
        }
        if (obj == FsJiNjAN.c1pvtY) {
            this.q1ORKN.yxejkub(rfq3aa8);
            return;
        }
        if (obj == FsJiNjAN.uYRSwDm) {
            this.qLLw0g.yxejkub(rfq3aa8);
            return;
        }
        if (obj == FsJiNjAN.eImdmIyv && (mY3jR2 = this.uTIfLNK0) != null) {
            mY3jR2.yxejkub(rfq3aa8);
            return;
        }
        if (obj == FsJiNjAN.mK94T) {
            this.uYRSwDm.yxejkub(rfq3aa8);
            return;
        }
        if (obj == FsJiNjAN.eTQUrp && (mY3jR = this.yxejkub) != null) {
            mY3jR.yxejkub(rfq3aa8);
        } else if (obj == FsJiNjAN.nyeBEo) {
            this.mTWLV.yxejkub(rfq3aa8);
        }
    }

    @Override // f3xyot.RFQ3AA8
    public String getName() {
        return this.ivfTYNl;
    }

    @Override // f3xyot.VVpVRy
    public Path getPath() {
        if (this.jAM6dcNA) {
            return this.eszJ2B0a;
        }
        this.eszJ2B0a.reset();
        if (this.oZ7qYn) {
            this.jAM6dcNA = true;
            return this.eszJ2B0a;
        }
        int i10 = MY3jR.eszJ2B0a[this.dUI84.ordinal()];
        if (i10 == 1) {
            rjljd6i();
        } else if (i10 == 2) {
            zDWsfFRp();
        }
        this.eszJ2B0a.close();
        this.rJCQt16.aXYSYCVY(this.eszJ2B0a);
        this.jAM6dcNA = true;
        return this.eszJ2B0a;
    }

    @Override // bdf11f7.MY3jR.AAnYcst
    public void osx7Pl0E() {
        zPJpxWz();
    }

    public final void rjljd6i() {
        float f10;
        float f11;
        float fCos;
        float fSin;
        float f12;
        double d10;
        float f13;
        float f14;
        float f15;
        float fFloatValue = ((Float) this.zPJpxWz.oZ7qYn()).floatValue();
        bdf11f7.MY3jR mY3jR = this.q1ORKN;
        double radians = Math.toRadians((mY3jR == null ? 0.0d : ((Float) mY3jR.oZ7qYn()).floatValue()) - 90.0d);
        double d11 = fFloatValue;
        float f16 = (float) (6.283185307179586d / d11);
        if (this.rjljd6i) {
            f16 *= -1.0f;
        }
        float f17 = f16 / 2.0f;
        float f18 = fFloatValue - ((int) fFloatValue);
        if (f18 != 0.0f) {
            radians += (double) ((1.0f - f18) * f17);
        }
        float fFloatValue2 = ((Float) this.uYRSwDm.oZ7qYn()).floatValue();
        float fFloatValue3 = ((Float) this.uTIfLNK0.oZ7qYn()).floatValue();
        bdf11f7.MY3jR mY3jR2 = this.yxejkub;
        float fFloatValue4 = mY3jR2 != null ? ((Float) mY3jR2.oZ7qYn()).floatValue() / 100.0f : 0.0f;
        bdf11f7.MY3jR mY3jR3 = this.mTWLV;
        float fFloatValue5 = mY3jR3 != null ? ((Float) mY3jR3.oZ7qYn()).floatValue() / 100.0f : 0.0f;
        if (f18 != 0.0f) {
            f13 = ((fFloatValue2 - fFloatValue3) * f18) + fFloatValue3;
            f11 = 0.0f;
            double d12 = f13;
            f10 = 2.0f;
            float fCos2 = (float) (d12 * Math.cos(radians));
            fSin = (float) (d12 * Math.sin(radians));
            this.eszJ2B0a.moveTo(fCos2, fSin);
            d10 = radians + ((double) ((f16 * f18) / 2.0f));
            fCos = fCos2;
            f12 = f17;
        } else {
            f10 = 2.0f;
            f11 = 0.0f;
            double d13 = fFloatValue2;
            fCos = (float) (Math.cos(radians) * d13);
            fSin = (float) (d13 * Math.sin(radians));
            this.eszJ2B0a.moveTo(fCos, fSin);
            f12 = f17;
            d10 = radians + ((double) f12);
            f13 = 0.0f;
        }
        double dCeil = Math.ceil(d11) * 2.0d;
        int i10 = 0;
        boolean z10 = false;
        double d14 = d10;
        float f19 = fSin;
        float f20 = fCos;
        double d15 = d14;
        while (true) {
            double d16 = i10;
            if (d16 >= dCeil) {
                PointF pointF = (PointF) this.qLLw0g.oZ7qYn();
                this.eszJ2B0a.offset(pointF.x, pointF.y);
                this.eszJ2B0a.close();
                return;
            }
            float f21 = z10 ? fFloatValue2 : fFloatValue3;
            float f22 = (f13 == f11 || d16 != dCeil - 2.0d) ? f12 : (f16 * f18) / f10;
            double d17 = (f13 == f11 || d16 != dCeil - 1.0d) ? f21 : f13;
            float fCos3 = (float) (d17 * Math.cos(d15));
            float f23 = f16;
            float fSin2 = (float) (d17 * Math.sin(d15));
            if (fFloatValue4 == f11 && fFloatValue5 == f11) {
                this.eszJ2B0a.lineTo(fCos3, fSin2);
                f15 = fCos3;
                f14 = fSin2;
            } else {
                double dAtan2 = (float) (Math.atan2(f19, f20) - 1.5707963267948966d);
                float fCos4 = (float) Math.cos(dAtan2);
                float fSin3 = (float) Math.sin(dAtan2);
                float f24 = f20;
                float f25 = f19;
                f14 = fSin2;
                double dAtan3 = (float) (Math.atan2(fSin2, fCos3) - 1.5707963267948966d);
                float fCos5 = (float) Math.cos(dAtan3);
                float fSin4 = (float) Math.sin(dAtan3);
                float f26 = z10 ? fFloatValue4 : fFloatValue5;
                float f27 = z10 ? fFloatValue5 : fFloatValue4;
                float f28 = (z10 ? fFloatValue3 : fFloatValue2) * f26 * 0.47829f;
                float f29 = fCos4 * f28;
                float f30 = f28 * fSin3;
                float f31 = (z10 ? fFloatValue2 : fFloatValue3) * f27 * 0.47829f;
                float f32 = fCos5 * f31;
                float f33 = f31 * fSin4;
                if (f18 != 0.0f) {
                    if (i10 == 0) {
                        f29 *= f18;
                        f30 *= f18;
                    } else if (d16 == dCeil - 1.0d) {
                        f32 *= f18;
                        f33 *= f18;
                    }
                }
                f15 = fCos3;
                this.eszJ2B0a.cubicTo(f24 - f29, f25 - f30, fCos3 + f32, f14 + f33, f15, f14);
            }
            d15 += (double) f22;
            z10 = !z10;
            i10++;
            f12 = f12;
            f20 = f15;
            f19 = f14;
            f16 = f23;
        }
    }

    public final void zDWsfFRp() {
        double d10;
        float f10;
        float f11;
        float f12;
        int iFloor = (int) Math.floor(((Float) this.zPJpxWz.oZ7qYn()).floatValue());
        bdf11f7.MY3jR mY3jR = this.q1ORKN;
        double radians = Math.toRadians((mY3jR == null ? 0.0d : ((Float) mY3jR.oZ7qYn()).floatValue()) - 90.0d);
        double d11 = iFloor;
        float fFloatValue = ((Float) this.mTWLV.oZ7qYn()).floatValue() / 100.0f;
        float fFloatValue2 = ((Float) this.uYRSwDm.oZ7qYn()).floatValue();
        double d12 = fFloatValue2;
        float fCos = (float) (Math.cos(radians) * d12);
        float fSin = (float) (Math.sin(radians) * d12);
        this.eszJ2B0a.moveTo(fCos, fSin);
        double d13 = (float) (6.283185307179586d / d11);
        double dCeil = Math.ceil(d11);
        double d14 = radians + d13;
        int i10 = 0;
        while (true) {
            double d15 = i10;
            if (d15 >= dCeil) {
                PointF pointF = (PointF) this.qLLw0g.oZ7qYn();
                this.eszJ2B0a.offset(pointF.x, pointF.y);
                this.eszJ2B0a.close();
                return;
            }
            float fCos2 = (float) (d12 * Math.cos(d14));
            float fSin2 = (float) (Math.sin(d14) * d12);
            if (fFloatValue != 0.0f) {
                d10 = dCeil;
                f10 = fFloatValue;
                double dAtan2 = (float) (Math.atan2(fSin, fCos) - 1.5707963267948966d);
                float fCos3 = (float) Math.cos(dAtan2);
                float fSin3 = (float) Math.sin(dAtan2);
                double dAtan3 = (float) (Math.atan2(fSin2, fCos2) - 1.5707963267948966d);
                float f13 = fFloatValue2 * f10 * 0.25f;
                float f14 = f13 * fCos3;
                float f15 = f13 * fSin3;
                float fCos4 = ((float) Math.cos(dAtan3)) * f13;
                float fSin4 = f13 * ((float) Math.sin(dAtan3));
                if (d15 == d10 - 1.0d) {
                    this.aXYSYCVY.reset();
                    this.aXYSYCVY.moveTo(fCos, fSin);
                    float f16 = fCos - f14;
                    float f17 = fSin - f15;
                    float f18 = fCos2 + fCos4;
                    float f19 = fSin2 + fSin4;
                    f11 = fCos2;
                    f12 = fSin2;
                    this.aXYSYCVY.cubicTo(f16, f17, f18, f19, f11, f12);
                    this.eLbhX59K.setPath(this.aXYSYCVY, false);
                    PathMeasure pathMeasure = this.eLbhX59K;
                    pathMeasure.getPosTan(pathMeasure.getLength() * 0.9999f, this.zDWsfFRp, null);
                    Path path = this.eszJ2B0a;
                    float[] fArr = this.zDWsfFRp;
                    path.cubicTo(f16, f17, f18, f19, fArr[0], fArr[1]);
                } else {
                    f11 = fCos2;
                    f12 = fSin2;
                    this.eszJ2B0a.cubicTo(fCos - f14, fSin - f15, f11 + fCos4, f12 + fSin4, f11, f12);
                }
                fCos = f11;
                fSin = f12;
            } else {
                fCos = fCos2;
                fSin = fSin2;
                d10 = dCeil;
                f10 = fFloatValue;
                if (d15 != d10 - 1.0d) {
                    this.eszJ2B0a.lineTo(fCos, fSin);
                }
                i10++;
                dCeil = d10;
                fFloatValue = f10;
            }
            d14 += d13;
            i10++;
            dCeil = d10;
            fFloatValue = f10;
        }
    }
}
