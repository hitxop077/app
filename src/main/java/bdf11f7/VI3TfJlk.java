package bdf11f7;

import android.graphics.Matrix;
import android.graphics.PointF;
import com.airbnb.lottie.FsJiNjAN;
import java.util.Collections;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public class VI3TfJlk {
    public final Matrix aXYSYCVY;
    public MY3jR dUI84;
    public final Matrix eLbhX59K;
    public final Matrix eszJ2B0a = new Matrix();
    public final float[] ivfTYNl;
    public MY3jR oZ7qYn;
    public MY3jR osx7Pl0E;
    public LNd998w q1ORKN;
    public LNd998w qLLw0g;
    public MY3jR rjljd6i;
    public MY3jR uTIfLNK0;
    public MY3jR uYRSwDm;
    public final boolean yxejkub;
    public final Matrix zDWsfFRp;
    public MY3jR zPJpxWz;

    public VI3TfJlk(ue0wz.SFMiYa sFMiYa) {
        this.osx7Pl0E = sFMiYa.eLbhX59K() == null ? null : sFMiYa.eLbhX59K().eszJ2B0a();
        this.dUI84 = sFMiYa.osx7Pl0E() == null ? null : sFMiYa.osx7Pl0E().eszJ2B0a();
        this.oZ7qYn = sFMiYa.oZ7qYn() == null ? null : sFMiYa.oZ7qYn().eszJ2B0a();
        this.rjljd6i = sFMiYa.dUI84() == null ? null : sFMiYa.dUI84().eszJ2B0a();
        this.qLLw0g = sFMiYa.rjljd6i() == null ? null : sFMiYa.rjljd6i().eszJ2B0a();
        this.yxejkub = sFMiYa.q1ORKN();
        if (this.qLLw0g != null) {
            this.aXYSYCVY = new Matrix();
            this.eLbhX59K = new Matrix();
            this.zDWsfFRp = new Matrix();
            this.ivfTYNl = new float[9];
        } else {
            this.aXYSYCVY = null;
            this.eLbhX59K = null;
            this.zDWsfFRp = null;
            this.ivfTYNl = null;
        }
        this.q1ORKN = sFMiYa.zPJpxWz() == null ? null : sFMiYa.zPJpxWz().eszJ2B0a();
        if (sFMiYa.ivfTYNl() != null) {
            this.zPJpxWz = sFMiYa.ivfTYNl().eszJ2B0a();
        }
        if (sFMiYa.qLLw0g() != null) {
            this.uTIfLNK0 = sFMiYa.qLLw0g().eszJ2B0a();
        } else {
            this.uTIfLNK0 = null;
        }
        if (sFMiYa.zDWsfFRp() != null) {
            this.uYRSwDm = sFMiYa.zDWsfFRp().eszJ2B0a();
        } else {
            this.uYRSwDm = null;
        }
    }

    public void aXYSYCVY(MY3jR.AAnYcst aAnYcst) {
        MY3jR mY3jR = this.zPJpxWz;
        if (mY3jR != null) {
            mY3jR.eszJ2B0a(aAnYcst);
        }
        MY3jR mY3jR2 = this.uTIfLNK0;
        if (mY3jR2 != null) {
            mY3jR2.eszJ2B0a(aAnYcst);
        }
        MY3jR mY3jR3 = this.uYRSwDm;
        if (mY3jR3 != null) {
            mY3jR3.eszJ2B0a(aAnYcst);
        }
        MY3jR mY3jR4 = this.osx7Pl0E;
        if (mY3jR4 != null) {
            mY3jR4.eszJ2B0a(aAnYcst);
        }
        MY3jR mY3jR5 = this.dUI84;
        if (mY3jR5 != null) {
            mY3jR5.eszJ2B0a(aAnYcst);
        }
        MY3jR mY3jR6 = this.oZ7qYn;
        if (mY3jR6 != null) {
            mY3jR6.eszJ2B0a(aAnYcst);
        }
        MY3jR mY3jR7 = this.rjljd6i;
        if (mY3jR7 != null) {
            mY3jR7.eszJ2B0a(aAnYcst);
        }
        LNd998w lNd998w = this.qLLw0g;
        if (lNd998w != null) {
            lNd998w.eszJ2B0a(aAnYcst);
        }
        LNd998w lNd998w2 = this.q1ORKN;
        if (lNd998w2 != null) {
            lNd998w2.eszJ2B0a(aAnYcst);
        }
    }

    public Matrix dUI84(float f10) {
        MY3jR mY3jR = this.dUI84;
        PointF pointF = mY3jR == null ? null : (PointF) mY3jR.oZ7qYn();
        MY3jR mY3jR2 = this.oZ7qYn;
        j87p84j.LNd998w lNd998w = mY3jR2 == null ? null : (j87p84j.LNd998w) mY3jR2.oZ7qYn();
        this.eszJ2B0a.reset();
        if (pointF != null) {
            this.eszJ2B0a.preTranslate(pointF.x * f10, pointF.y * f10);
        }
        if (lNd998w != null) {
            double d10 = f10;
            this.eszJ2B0a.preScale((float) Math.pow(lNd998w.aXYSYCVY(), d10), (float) Math.pow(lNd998w.eLbhX59K(), d10));
        }
        MY3jR mY3jR3 = this.rjljd6i;
        if (mY3jR3 != null) {
            float fFloatValue = ((Float) mY3jR3.oZ7qYn()).floatValue();
            MY3jR mY3jR4 = this.osx7Pl0E;
            PointF pointF2 = mY3jR4 != null ? (PointF) mY3jR4.oZ7qYn() : null;
            this.eszJ2B0a.preRotate(fFloatValue * f10, pointF2 == null ? 0.0f : pointF2.x, pointF2 != null ? pointF2.y : 0.0f);
        }
        return this.eszJ2B0a;
    }

    public boolean eLbhX59K(Object obj, j87p84j.RFQ3AA8 rfq3aa8) {
        if (obj == FsJiNjAN.osx7Pl0E) {
            MY3jR mY3jR = this.osx7Pl0E;
            if (mY3jR == null) {
                this.osx7Pl0E = new Gyx10a(rfq3aa8, new PointF());
                return true;
            }
            mY3jR.yxejkub(rfq3aa8);
            return true;
        }
        if (obj == FsJiNjAN.dUI84) {
            MY3jR mY3jR2 = this.dUI84;
            if (mY3jR2 == null) {
                this.dUI84 = new Gyx10a(rfq3aa8, new PointF());
                return true;
            }
            mY3jR2.yxejkub(rfq3aa8);
            return true;
        }
        if (obj == FsJiNjAN.oZ7qYn) {
            MY3jR mY3jR3 = this.dUI84;
            if (mY3jR3 instanceof SFMiYa) {
                ((SFMiYa) mY3jR3).rtsRj(rfq3aa8);
                return true;
            }
        }
        if (obj == FsJiNjAN.rjljd6i) {
            MY3jR mY3jR4 = this.dUI84;
            if (mY3jR4 instanceof SFMiYa) {
                ((SFMiYa) mY3jR4).oyaOvpOs(rfq3aa8);
                return true;
            }
        }
        if (obj == FsJiNjAN.yxejkub) {
            MY3jR mY3jR5 = this.oZ7qYn;
            if (mY3jR5 == null) {
                this.oZ7qYn = new Gyx10a(rfq3aa8, new j87p84j.LNd998w());
                return true;
            }
            mY3jR5.yxejkub(rfq3aa8);
            return true;
        }
        if (obj == FsJiNjAN.mTWLV) {
            MY3jR mY3jR6 = this.rjljd6i;
            if (mY3jR6 == null) {
                this.rjljd6i = new Gyx10a(rfq3aa8, Float.valueOf(0.0f));
                return true;
            }
            mY3jR6.yxejkub(rfq3aa8);
            return true;
        }
        if (obj == FsJiNjAN.eLbhX59K) {
            MY3jR mY3jR7 = this.zPJpxWz;
            if (mY3jR7 == null) {
                this.zPJpxWz = new Gyx10a(rfq3aa8, 100);
                return true;
            }
            mY3jR7.yxejkub(rfq3aa8);
            return true;
        }
        if (obj == FsJiNjAN.wtGiK9b) {
            MY3jR mY3jR8 = this.uTIfLNK0;
            if (mY3jR8 == null) {
                this.uTIfLNK0 = new Gyx10a(rfq3aa8, Float.valueOf(100.0f));
                return true;
            }
            mY3jR8.yxejkub(rfq3aa8);
            return true;
        }
        if (obj == FsJiNjAN.jdF33N) {
            MY3jR mY3jR9 = this.uYRSwDm;
            if (mY3jR9 == null) {
                this.uYRSwDm = new Gyx10a(rfq3aa8, Float.valueOf(100.0f));
                return true;
            }
            mY3jR9.yxejkub(rfq3aa8);
            return true;
        }
        if (obj == FsJiNjAN.rJCQt16) {
            if (this.qLLw0g == null) {
                this.qLLw0g = new LNd998w(Collections.singletonList(new j87p84j.MY3jR(Float.valueOf(0.0f))));
            }
            this.qLLw0g.yxejkub(rfq3aa8);
            return true;
        }
        if (obj != FsJiNjAN.jAM6dcNA) {
            return false;
        }
        if (this.q1ORKN == null) {
            this.q1ORKN = new LNd998w(Collections.singletonList(new j87p84j.MY3jR(Float.valueOf(0.0f))));
        }
        this.q1ORKN.yxejkub(rfq3aa8);
        return true;
    }

    public void eszJ2B0a(qj7xas.AAnYcst aAnYcst) {
        aAnYcst.rjljd6i(this.zPJpxWz);
        aAnYcst.rjljd6i(this.uTIfLNK0);
        aAnYcst.rjljd6i(this.uYRSwDm);
        aAnYcst.rjljd6i(this.osx7Pl0E);
        aAnYcst.rjljd6i(this.dUI84);
        aAnYcst.rjljd6i(this.oZ7qYn);
        aAnYcst.rjljd6i(this.rjljd6i);
        aAnYcst.rjljd6i(this.qLLw0g);
        aAnYcst.rjljd6i(this.q1ORKN);
    }

    public MY3jR ivfTYNl() {
        return this.uYRSwDm;
    }

    public MY3jR oZ7qYn() {
        return this.zPJpxWz;
    }

    public Matrix osx7Pl0E() {
        PointF pointF;
        j87p84j.LNd998w lNd998w;
        PointF pointF2;
        this.eszJ2B0a.reset();
        MY3jR mY3jR = this.dUI84;
        if (mY3jR != null && (pointF2 = (PointF) mY3jR.oZ7qYn()) != null) {
            float f10 = pointF2.x;
            if (f10 != 0.0f || pointF2.y != 0.0f) {
                this.eszJ2B0a.preTranslate(f10, pointF2.y);
            }
        }
        if (!this.yxejkub) {
            MY3jR mY3jR2 = this.rjljd6i;
            if (mY3jR2 != null) {
                float fFloatValue = mY3jR2 instanceof Gyx10a ? ((Float) mY3jR2.oZ7qYn()).floatValue() : ((LNd998w) mY3jR2).rJCQt16();
                if (fFloatValue != 0.0f) {
                    this.eszJ2B0a.preRotate(fFloatValue);
                }
            }
        } else if (mY3jR != null) {
            float fOsx7Pl0E = mY3jR.osx7Pl0E();
            PointF pointF3 = (PointF) mY3jR.oZ7qYn();
            float f11 = pointF3.x;
            float f12 = pointF3.y;
            mY3jR.uYRSwDm(1.0E-4f + fOsx7Pl0E);
            PointF pointF4 = (PointF) mY3jR.oZ7qYn();
            mY3jR.uYRSwDm(fOsx7Pl0E);
            this.eszJ2B0a.preRotate((float) Math.toDegrees(Math.atan2(pointF4.y - f12, pointF4.x - f11)));
        }
        LNd998w lNd998w2 = this.qLLw0g;
        if (lNd998w2 != null) {
            LNd998w lNd998w3 = this.q1ORKN;
            float fCos = lNd998w3 == null ? 0.0f : (float) Math.cos(Math.toRadians((-lNd998w3.rJCQt16()) + 90.0f));
            LNd998w lNd998w4 = this.q1ORKN;
            float fSin = lNd998w4 == null ? 1.0f : (float) Math.sin(Math.toRadians((-lNd998w4.rJCQt16()) + 90.0f));
            float fTan = (float) Math.tan(Math.toRadians(lNd998w2.rJCQt16()));
            zDWsfFRp();
            float[] fArr = this.ivfTYNl;
            fArr[0] = fCos;
            fArr[1] = fSin;
            float f13 = -fSin;
            fArr[3] = f13;
            fArr[4] = fCos;
            fArr[8] = 1.0f;
            this.aXYSYCVY.setValues(fArr);
            zDWsfFRp();
            float[] fArr2 = this.ivfTYNl;
            fArr2[0] = 1.0f;
            fArr2[3] = fTan;
            fArr2[4] = 1.0f;
            fArr2[8] = 1.0f;
            this.eLbhX59K.setValues(fArr2);
            zDWsfFRp();
            float[] fArr3 = this.ivfTYNl;
            fArr3[0] = fCos;
            fArr3[1] = f13;
            fArr3[3] = fSin;
            fArr3[4] = fCos;
            fArr3[8] = 1.0f;
            this.zDWsfFRp.setValues(fArr3);
            this.eLbhX59K.preConcat(this.aXYSYCVY);
            this.zDWsfFRp.preConcat(this.eLbhX59K);
            this.eszJ2B0a.preConcat(this.zDWsfFRp);
        }
        MY3jR mY3jR3 = this.oZ7qYn;
        if (mY3jR3 != null && (lNd998w = (j87p84j.LNd998w) mY3jR3.oZ7qYn()) != null && (lNd998w.aXYSYCVY() != 1.0f || lNd998w.eLbhX59K() != 1.0f)) {
            this.eszJ2B0a.preScale(lNd998w.aXYSYCVY(), lNd998w.eLbhX59K());
        }
        MY3jR mY3jR4 = this.osx7Pl0E;
        if (mY3jR4 != null && (pointF = (PointF) mY3jR4.oZ7qYn()) != null) {
            float f14 = pointF.x;
            if (f14 != 0.0f || pointF.y != 0.0f) {
                this.eszJ2B0a.preTranslate(-f14, -pointF.y);
            }
        }
        return this.eszJ2B0a;
    }

    public MY3jR rjljd6i() {
        return this.uTIfLNK0;
    }

    public final void zDWsfFRp() {
        for (int i10 = 0; i10 < 9; i10++) {
            this.ivfTYNl[i10] = 0.0f;
        }
    }

    public void zPJpxWz(float f10) {
        MY3jR mY3jR = this.zPJpxWz;
        if (mY3jR != null) {
            mY3jR.uYRSwDm(f10);
        }
        MY3jR mY3jR2 = this.uTIfLNK0;
        if (mY3jR2 != null) {
            mY3jR2.uYRSwDm(f10);
        }
        MY3jR mY3jR3 = this.uYRSwDm;
        if (mY3jR3 != null) {
            mY3jR3.uYRSwDm(f10);
        }
        MY3jR mY3jR4 = this.osx7Pl0E;
        if (mY3jR4 != null) {
            mY3jR4.uYRSwDm(f10);
        }
        MY3jR mY3jR5 = this.dUI84;
        if (mY3jR5 != null) {
            mY3jR5.uYRSwDm(f10);
        }
        MY3jR mY3jR6 = this.oZ7qYn;
        if (mY3jR6 != null) {
            mY3jR6.uYRSwDm(f10);
        }
        MY3jR mY3jR7 = this.rjljd6i;
        if (mY3jR7 != null) {
            mY3jR7.uYRSwDm(f10);
        }
        LNd998w lNd998w = this.qLLw0g;
        if (lNd998w != null) {
            lNd998w.uYRSwDm(f10);
        }
        LNd998w lNd998w2 = this.q1ORKN;
        if (lNd998w2 != null) {
            lNd998w2.uYRSwDm(f10);
        }
    }
}
