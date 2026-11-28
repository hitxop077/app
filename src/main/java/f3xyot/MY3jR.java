package f3xyot;

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.DashPathEffect;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PathMeasure;
import android.graphics.RectF;
import com.airbnb.lottie.FsJiNjAN;
import com.airbnb.lottie.QChIE25g;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public abstract class MY3jR implements bdf11f7.MY3jR.AAnYcst, Lx1jI, N1vNRFSd {
    public final QChIE25g ivfTYNl;
    public float mTWLV;
    public final float[] oZ7qYn;
    public final qj7xas.AAnYcst osx7Pl0E;
    public final List q1ORKN;
    public final bdf11f7.MY3jR qLLw0g;
    public bdf11f7.RFQ3AA8 rJCQt16;
    public final Paint rjljd6i;
    public final bdf11f7.MY3jR uTIfLNK0;
    public bdf11f7.MY3jR uYRSwDm;
    public bdf11f7.MY3jR yxejkub;
    public final bdf11f7.MY3jR zPJpxWz;
    public final PathMeasure eszJ2B0a = new PathMeasure();
    public final Path aXYSYCVY = new Path();
    public final Path eLbhX59K = new Path();
    public final RectF zDWsfFRp = new RectF();
    public final List dUI84 = new ArrayList();

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst {
        public final JmXmcSi aXYSYCVY;
        public final List eszJ2B0a;

        public AAnYcst(JmXmcSi jmXmcSi) {
            this.eszJ2B0a = new ArrayList();
            this.aXYSYCVY = jmXmcSi;
        }
    }

    public MY3jR(QChIE25g qChIE25g, qj7xas.AAnYcst aAnYcst, Paint.Cap cap, Paint.Join join, float f10, ue0wz.LNd998w lNd998w, ue0wz.AAnYcst aAnYcst2, List list, ue0wz.AAnYcst aAnYcst3) {
        w7alo.MY3jR mY3jR = new w7alo.MY3jR(1);
        this.rjljd6i = mY3jR;
        this.mTWLV = 0.0f;
        this.ivfTYNl = qChIE25g;
        this.osx7Pl0E = aAnYcst;
        mY3jR.setStyle(Paint.Style.STROKE);
        mY3jR.setStrokeCap(cap);
        mY3jR.setStrokeJoin(join);
        mY3jR.setStrokeMiter(f10);
        this.qLLw0g = lNd998w.eszJ2B0a();
        this.zPJpxWz = aAnYcst2.eszJ2B0a();
        if (aAnYcst3 == null) {
            this.uTIfLNK0 = null;
        } else {
            this.uTIfLNK0 = aAnYcst3.eszJ2B0a();
        }
        this.q1ORKN = new ArrayList(list.size());
        this.oZ7qYn = new float[list.size()];
        for (int i10 = 0; i10 < list.size(); i10++) {
            this.q1ORKN.add(((ue0wz.AAnYcst) list.get(i10)).eszJ2B0a());
        }
        aAnYcst.rjljd6i(this.qLLw0g);
        aAnYcst.rjljd6i(this.zPJpxWz);
        for (int i11 = 0; i11 < this.q1ORKN.size(); i11++) {
            aAnYcst.rjljd6i((bdf11f7.MY3jR) this.q1ORKN.get(i11));
        }
        bdf11f7.MY3jR mY3jR2 = this.uTIfLNK0;
        if (mY3jR2 != null) {
            aAnYcst.rjljd6i(mY3jR2);
        }
        this.qLLw0g.eszJ2B0a(this);
        this.zPJpxWz.eszJ2B0a(this);
        for (int i12 = 0; i12 < list.size(); i12++) {
            ((bdf11f7.MY3jR) this.q1ORKN.get(i12)).eszJ2B0a(this);
        }
        bdf11f7.MY3jR mY3jR3 = this.uTIfLNK0;
        if (mY3jR3 != null) {
            mY3jR3.eszJ2B0a(this);
        }
        if (aAnYcst.sMxPLer() != null) {
            bdf11f7.LNd998w lNd998wEszJ2B0a = aAnYcst.sMxPLer().eszJ2B0a().eszJ2B0a();
            this.yxejkub = lNd998wEszJ2B0a;
            lNd998wEszJ2B0a.eszJ2B0a(this);
            aAnYcst.rjljd6i(this.yxejkub);
        }
        if (aAnYcst.eImdmIyv() != null) {
            this.rJCQt16 = new bdf11f7.RFQ3AA8(this, aAnYcst, aAnYcst.eImdmIyv());
        }
    }

    @Override // f3xyot.N1vNRFSd
    public void aXYSYCVY(RectF rectF, Matrix matrix, boolean z10) {
        if (com.airbnb.lottie.N1vNRFSd.oZ7qYn()) {
            com.airbnb.lottie.N1vNRFSd.aXYSYCVY("StrokeContent#getBounds");
        }
        this.aXYSYCVY.reset();
        for (int i10 = 0; i10 < this.dUI84.size(); i10++) {
            AAnYcst aAnYcst = (AAnYcst) this.dUI84.get(i10);
            for (int i11 = 0; i11 < aAnYcst.eszJ2B0a.size(); i11++) {
                this.aXYSYCVY.addPath(((VVpVRy) aAnYcst.eszJ2B0a.get(i11)).getPath(), matrix);
            }
        }
        this.aXYSYCVY.computeBounds(this.zDWsfFRp, false);
        float fRJCQt16 = ((bdf11f7.LNd998w) this.zPJpxWz).rJCQt16();
        RectF rectF2 = this.zDWsfFRp;
        float f10 = fRJCQt16 / 2.0f;
        rectF2.set(rectF2.left - f10, rectF2.top - f10, rectF2.right + f10, rectF2.bottom + f10);
        rectF.set(this.zDWsfFRp);
        rectF.set(rectF.left - 1.0f, rectF.top - 1.0f, rectF.right + 1.0f, rectF.bottom + 1.0f);
        if (com.airbnb.lottie.N1vNRFSd.oZ7qYn()) {
            com.airbnb.lottie.N1vNRFSd.eLbhX59K("StrokeContent#getBounds");
        }
    }

    /* JADX WARN: Code duplicated, block: B:21:0x0055  */
    /* JADX WARN: Code duplicated, block: B:23:0x0059 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:24:0x005b  */
    /* JADX WARN: Code duplicated, block: B:37:0x0069 A[SYNTHETIC] */
    @Override // f3xyot.RFQ3AA8
    public void dUI84(List list, List list2) {
        JmXmcSi jmXmcSi = null;
        for (int size = list.size() - 1; size >= 0; size--) {
            RFQ3AA8 rfq3aa8 = (RFQ3AA8) list.get(size);
            if (rfq3aa8 instanceof JmXmcSi) {
                JmXmcSi jmXmcSi2 = (JmXmcSi) rfq3aa8;
                if (jmXmcSi2.zPJpxWz() == gvghbx0k.AXWzg4r.MY3jR.INDIVIDUALLY) {
                    jmXmcSi = jmXmcSi2;
                }
            }
        }
        if (jmXmcSi != null) {
            jmXmcSi.eszJ2B0a(this);
        }
        AAnYcst aAnYcst = null;
        for (int size2 = list2.size() - 1; size2 >= 0; size2--) {
            RFQ3AA8 rfq3aa9 = (RFQ3AA8) list2.get(size2);
            if (rfq3aa9 instanceof JmXmcSi) {
                JmXmcSi jmXmcSi3 = (JmXmcSi) rfq3aa9;
                if (jmXmcSi3.zPJpxWz() == gvghbx0k.AXWzg4r.MY3jR.INDIVIDUALLY) {
                    if (aAnYcst != null) {
                        this.dUI84.add(aAnYcst);
                    }
                    aAnYcst = new AAnYcst(jmXmcSi3);
                    jmXmcSi3.eszJ2B0a(this);
                } else if (!(rfq3aa9 instanceof VVpVRy)) {
                    if (aAnYcst == null) {
                        aAnYcst = new AAnYcst(jmXmcSi);
                    }
                    aAnYcst.eszJ2B0a.add((VVpVRy) rfq3aa9);
                }
            } else if (!(rfq3aa9 instanceof VVpVRy)) {
                if (aAnYcst == null) {
                    aAnYcst = new AAnYcst(jmXmcSi);
                }
                aAnYcst.eszJ2B0a.add((VVpVRy) rfq3aa9);
            }
        }
        if (aAnYcst != null) {
            this.dUI84.add(aAnYcst);
        }
    }

    @Override // h7sblt.XbU7b
    public void eLbhX59K(h7sblt.N1vNRFSd n1vNRFSd, int i10, List list, h7sblt.N1vNRFSd n1vNRFSd2) {
        j05nfv3.Lx1jI.qLLw0g(n1vNRFSd, i10, list, n1vNRFSd2, this);
    }

    public void eszJ2B0a(Object obj, j87p84j.RFQ3AA8 rfq3aa8) {
        bdf11f7.RFQ3AA8 rfq3aa9;
        bdf11f7.RFQ3AA8 rfq3aa10;
        bdf11f7.RFQ3AA8 rfq3aa11;
        bdf11f7.RFQ3AA8 rfq3aa12;
        bdf11f7.RFQ3AA8 rfq3aa13;
        if (obj == FsJiNjAN.zDWsfFRp) {
            this.qLLw0g.yxejkub(rfq3aa8);
            return;
        }
        if (obj == FsJiNjAN.rtsRj) {
            this.zPJpxWz.yxejkub(rfq3aa8);
            return;
        }
        if (obj == FsJiNjAN.f4bPf) {
            bdf11f7.MY3jR mY3jR = this.uYRSwDm;
            if (mY3jR != null) {
                this.osx7Pl0E.z3luKc(mY3jR);
            }
            if (rfq3aa8 == null) {
                this.uYRSwDm = null;
                return;
            }
            bdf11f7.Gyx10a gyx10a = new bdf11f7.Gyx10a(rfq3aa8);
            this.uYRSwDm = gyx10a;
            gyx10a.eszJ2B0a(this);
            this.osx7Pl0E.rjljd6i(this.uYRSwDm);
            return;
        }
        if (obj == FsJiNjAN.zPJpxWz) {
            bdf11f7.MY3jR mY3jR2 = this.yxejkub;
            if (mY3jR2 != null) {
                mY3jR2.yxejkub(rfq3aa8);
                return;
            }
            bdf11f7.Gyx10a gyx10a2 = new bdf11f7.Gyx10a(rfq3aa8);
            this.yxejkub = gyx10a2;
            gyx10a2.eszJ2B0a(this);
            this.osx7Pl0E.rjljd6i(this.yxejkub);
            return;
        }
        if (obj == FsJiNjAN.ivfTYNl && (rfq3aa13 = this.rJCQt16) != null) {
            rfq3aa13.aXYSYCVY(rfq3aa8);
            return;
        }
        if (obj == FsJiNjAN.z3luKc && (rfq3aa12 = this.rJCQt16) != null) {
            rfq3aa12.ivfTYNl(rfq3aa8);
            return;
        }
        if (obj == FsJiNjAN.egsKh && (rfq3aa11 = this.rJCQt16) != null) {
            rfq3aa11.eLbhX59K(rfq3aa8);
            return;
        }
        if (obj == FsJiNjAN.ceTXybVl && (rfq3aa10 = this.rJCQt16) != null) {
            rfq3aa10.zDWsfFRp(rfq3aa8);
        } else {
            if (obj != FsJiNjAN.d3penA || (rfq3aa9 = this.rJCQt16) == null) {
                return;
            }
            rfq3aa9.dUI84(rfq3aa8);
        }
    }

    public void ivfTYNl(Canvas canvas, Matrix matrix, int i10) {
        if (com.airbnb.lottie.N1vNRFSd.oZ7qYn()) {
            com.airbnb.lottie.N1vNRFSd.aXYSYCVY("StrokeContent#draw");
        }
        if (j05nfv3.Bv3FS.oZ7qYn(matrix)) {
            if (com.airbnb.lottie.N1vNRFSd.oZ7qYn()) {
                com.airbnb.lottie.N1vNRFSd.eLbhX59K("StrokeContent#draw");
                return;
            }
            return;
        }
        int iRJCQt16 = (int) ((((i10 / 255.0f) * ((bdf11f7.XbU7b) this.qLLw0g).rJCQt16()) / 100.0f) * 255.0f);
        this.rjljd6i.setAlpha(j05nfv3.Lx1jI.eLbhX59K(iRJCQt16, 0, 255));
        this.rjljd6i.setStrokeWidth(((bdf11f7.LNd998w) this.zPJpxWz).rJCQt16());
        if (this.rjljd6i.getStrokeWidth() <= 0.0f) {
            if (com.airbnb.lottie.N1vNRFSd.oZ7qYn()) {
                com.airbnb.lottie.N1vNRFSd.eLbhX59K("StrokeContent#draw");
                return;
            }
            return;
        }
        zDWsfFRp();
        bdf11f7.MY3jR mY3jR = this.uYRSwDm;
        if (mY3jR != null) {
            this.rjljd6i.setColorFilter((ColorFilter) mY3jR.oZ7qYn());
        }
        bdf11f7.MY3jR mY3jR2 = this.yxejkub;
        if (mY3jR2 != null) {
            float fFloatValue = ((Float) mY3jR2.oZ7qYn()).floatValue();
            if (fFloatValue == 0.0f) {
                this.rjljd6i.setMaskFilter(null);
            } else if (fFloatValue != this.mTWLV) {
                this.rjljd6i.setMaskFilter(this.osx7Pl0E.c1pvtY(fFloatValue));
            }
            this.mTWLV = fFloatValue;
        }
        bdf11f7.RFQ3AA8 rfq3aa8 = this.rJCQt16;
        if (rfq3aa8 != null) {
            rfq3aa8.eszJ2B0a(this.rjljd6i, matrix, j05nfv3.Bv3FS.q1ORKN(i10, iRJCQt16));
        }
        canvas.save();
        canvas.concat(matrix);
        for (int i11 = 0; i11 < this.dUI84.size(); i11++) {
            AAnYcst aAnYcst = (AAnYcst) this.dUI84.get(i11);
            if (aAnYcst.aXYSYCVY != null) {
                rjljd6i(canvas, aAnYcst);
            } else {
                if (com.airbnb.lottie.N1vNRFSd.oZ7qYn()) {
                    com.airbnb.lottie.N1vNRFSd.aXYSYCVY("StrokeContent#buildPath");
                }
                this.aXYSYCVY.reset();
                for (int size = aAnYcst.eszJ2B0a.size() - 1; size >= 0; size--) {
                    this.aXYSYCVY.addPath(((VVpVRy) aAnYcst.eszJ2B0a.get(size)).getPath());
                }
                if (com.airbnb.lottie.N1vNRFSd.oZ7qYn()) {
                    com.airbnb.lottie.N1vNRFSd.eLbhX59K("StrokeContent#buildPath");
                    com.airbnb.lottie.N1vNRFSd.aXYSYCVY("StrokeContent#drawPath");
                }
                canvas.drawPath(this.aXYSYCVY, this.rjljd6i);
                if (com.airbnb.lottie.N1vNRFSd.oZ7qYn()) {
                    com.airbnb.lottie.N1vNRFSd.eLbhX59K("StrokeContent#drawPath");
                }
            }
        }
        canvas.restore();
        if (com.airbnb.lottie.N1vNRFSd.oZ7qYn()) {
            com.airbnb.lottie.N1vNRFSd.eLbhX59K("StrokeContent#draw");
        }
    }

    @Override // bdf11f7.MY3jR.AAnYcst
    public void osx7Pl0E() {
        this.ivfTYNl.invalidateSelf();
    }

    /* JADX WARN: Code duplicated, block: B:39:0x0123  */
    public final void rjljd6i(Canvas canvas, AAnYcst aAnYcst) {
        float f10;
        if (com.airbnb.lottie.N1vNRFSd.oZ7qYn()) {
            com.airbnb.lottie.N1vNRFSd.aXYSYCVY("StrokeContent#applyTrimPath");
        }
        if (aAnYcst.aXYSYCVY == null) {
            if (com.airbnb.lottie.N1vNRFSd.oZ7qYn()) {
                com.airbnb.lottie.N1vNRFSd.eLbhX59K("StrokeContent#applyTrimPath");
                return;
            }
            return;
        }
        this.aXYSYCVY.reset();
        for (int size = aAnYcst.eszJ2B0a.size() - 1; size >= 0; size--) {
            this.aXYSYCVY.addPath(((VVpVRy) aAnYcst.eszJ2B0a.get(size)).getPath());
        }
        float fFloatValue = ((Float) aAnYcst.aXYSYCVY.rjljd6i().oZ7qYn()).floatValue() / 100.0f;
        float fFloatValue2 = ((Float) aAnYcst.aXYSYCVY.eLbhX59K().oZ7qYn()).floatValue() / 100.0f;
        float fFloatValue3 = ((Float) aAnYcst.aXYSYCVY.zDWsfFRp().oZ7qYn()).floatValue() / 360.0f;
        if (fFloatValue < 0.01f && fFloatValue2 > 0.99f) {
            canvas.drawPath(this.aXYSYCVY, this.rjljd6i);
            if (com.airbnb.lottie.N1vNRFSd.oZ7qYn()) {
                com.airbnb.lottie.N1vNRFSd.eLbhX59K("StrokeContent#applyTrimPath");
                return;
            }
            return;
        }
        this.eszJ2B0a.setPath(this.aXYSYCVY, false);
        float length = this.eszJ2B0a.getLength();
        while (this.eszJ2B0a.nextContour()) {
            length += this.eszJ2B0a.getLength();
        }
        float f11 = fFloatValue3 * length;
        float f12 = (fFloatValue * length) + f11;
        float fMin = Math.min((fFloatValue2 * length) + f11, (f12 + length) - 1.0f);
        float f13 = 0.0f;
        for (int size2 = aAnYcst.eszJ2B0a.size() - 1; size2 >= 0; size2--) {
            this.eLbhX59K.set(((VVpVRy) aAnYcst.eszJ2B0a.get(size2)).getPath());
            this.eszJ2B0a.setPath(this.eLbhX59K, false);
            float length2 = this.eszJ2B0a.getLength();
            if (fMin > length) {
                float f14 = fMin - length;
                if (f14 >= f13 + length2 || f13 >= f14) {
                    f10 = f13 + length2;
                    if (f10 < f12 && f13 <= fMin) {
                        if (f10 > fMin || f12 >= f13) {
                            j05nfv3.Bv3FS.eszJ2B0a(this.eLbhX59K, f12 < f13 ? 0.0f : (f12 - f13) / length2, fMin > f10 ? 1.0f : (fMin - f13) / length2, 0.0f);
                            canvas.drawPath(this.eLbhX59K, this.rjljd6i);
                        } else {
                            canvas.drawPath(this.eLbhX59K, this.rjljd6i);
                        }
                    }
                } else {
                    j05nfv3.Bv3FS.eszJ2B0a(this.eLbhX59K, f12 > length ? (f12 - length) / length2 : 0.0f, Math.min(f14 / length2, 1.0f), 0.0f);
                    canvas.drawPath(this.eLbhX59K, this.rjljd6i);
                }
            } else {
                f10 = f13 + length2;
                if (f10 < f12) {
                }
            }
            f13 += length2;
        }
        if (com.airbnb.lottie.N1vNRFSd.oZ7qYn()) {
            com.airbnb.lottie.N1vNRFSd.eLbhX59K("StrokeContent#applyTrimPath");
        }
    }

    public final void zDWsfFRp() {
        if (com.airbnb.lottie.N1vNRFSd.oZ7qYn()) {
            com.airbnb.lottie.N1vNRFSd.aXYSYCVY("StrokeContent#applyDashPattern");
        }
        if (this.q1ORKN.isEmpty()) {
            if (com.airbnb.lottie.N1vNRFSd.oZ7qYn()) {
                com.airbnb.lottie.N1vNRFSd.eLbhX59K("StrokeContent#applyDashPattern");
                return;
            }
            return;
        }
        for (int i10 = 0; i10 < this.q1ORKN.size(); i10++) {
            this.oZ7qYn[i10] = ((Float) ((bdf11f7.MY3jR) this.q1ORKN.get(i10)).oZ7qYn()).floatValue();
            if (i10 % 2 == 0) {
                float[] fArr = this.oZ7qYn;
                if (fArr[i10] < 1.0f) {
                    fArr[i10] = 1.0f;
                }
            } else {
                float[] fArr2 = this.oZ7qYn;
                if (fArr2[i10] < 0.1f) {
                    fArr2[i10] = 0.1f;
                }
            }
        }
        bdf11f7.MY3jR mY3jR = this.uTIfLNK0;
        this.rjljd6i.setPathEffect(new DashPathEffect(this.oZ7qYn, mY3jR == null ? 0.0f : ((Float) mY3jR.oZ7qYn()).floatValue()));
        if (com.airbnb.lottie.N1vNRFSd.oZ7qYn()) {
            com.airbnb.lottie.N1vNRFSd.eLbhX59K("StrokeContent#applyDashPattern");
        }
    }
}
