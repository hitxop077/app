package f3xyot;

import android.graphics.BlurMaskFilter;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.LinearGradient;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PointF;
import android.graphics.RadialGradient;
import android.graphics.RectF;
import android.graphics.Shader;
import androidx.collection.Jg4Z0Io9;
import com.airbnb.lottie.FsJiNjAN;
import com.airbnb.lottie.QChIE25g;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public class GU39Hcg implements N1vNRFSd, bdf11f7.MY3jR.AAnYcst, Lx1jI {
    public final boolean aXYSYCVY;
    public final Paint dUI84;
    public final qj7xas.AAnYcst eLbhX59K;
    public final String eszJ2B0a;
    public final int jAM6dcNA;
    public bdf11f7.Gyx10a mTWLV;
    public bdf11f7.RFQ3AA8 n84TFkA9;
    public final RectF oZ7qYn;
    public final Path osx7Pl0E;
    public float oyaOvpOs;
    public final bdf11f7.MY3jR q1ORKN;
    public final bdf11f7.MY3jR qLLw0g;
    public final QChIE25g rJCQt16;
    public final List rjljd6i;
    public bdf11f7.MY3jR rtsRj;
    public final bdf11f7.MY3jR uTIfLNK0;
    public final bdf11f7.MY3jR uYRSwDm;
    public bdf11f7.MY3jR yxejkub;
    public final gvghbx0k.W7Cnq5 zPJpxWz;
    public final Jg4Z0Io9 zDWsfFRp = new Jg4Z0Io9();
    public final Jg4Z0Io9 ivfTYNl = new Jg4Z0Io9();

    public GU39Hcg(QChIE25g qChIE25g, com.airbnb.lottie.HicDZW hicDZW, qj7xas.AAnYcst aAnYcst, gvghbx0k.N1vNRFSd n1vNRFSd) {
        Path path = new Path();
        this.osx7Pl0E = path;
        this.dUI84 = new w7alo.MY3jR(1);
        this.oZ7qYn = new RectF();
        this.rjljd6i = new ArrayList();
        this.oyaOvpOs = 0.0f;
        this.eLbhX59K = aAnYcst;
        this.eszJ2B0a = n1vNRFSd.osx7Pl0E();
        this.aXYSYCVY = n1vNRFSd.rjljd6i();
        this.rJCQt16 = qChIE25g;
        this.zPJpxWz = n1vNRFSd.ivfTYNl();
        path.setFillType(n1vNRFSd.eLbhX59K());
        this.jAM6dcNA = (int) (hicDZW.zDWsfFRp() / 32.0f);
        bdf11f7.MY3jR mY3jREszJ2B0a = n1vNRFSd.zDWsfFRp().eszJ2B0a();
        this.qLLw0g = mY3jREszJ2B0a;
        mY3jREszJ2B0a.eszJ2B0a(this);
        aAnYcst.rjljd6i(mY3jREszJ2B0a);
        bdf11f7.MY3jR mY3jREszJ2B0a2 = n1vNRFSd.dUI84().eszJ2B0a();
        this.q1ORKN = mY3jREszJ2B0a2;
        mY3jREszJ2B0a2.eszJ2B0a(this);
        aAnYcst.rjljd6i(mY3jREszJ2B0a2);
        bdf11f7.MY3jR mY3jREszJ2B0a3 = n1vNRFSd.oZ7qYn().eszJ2B0a();
        this.uTIfLNK0 = mY3jREszJ2B0a3;
        mY3jREszJ2B0a3.eszJ2B0a(this);
        aAnYcst.rjljd6i(mY3jREszJ2B0a3);
        bdf11f7.MY3jR mY3jREszJ2B0a4 = n1vNRFSd.aXYSYCVY().eszJ2B0a();
        this.uYRSwDm = mY3jREszJ2B0a4;
        mY3jREszJ2B0a4.eszJ2B0a(this);
        aAnYcst.rjljd6i(mY3jREszJ2B0a4);
        if (aAnYcst.sMxPLer() != null) {
            bdf11f7.LNd998w lNd998wEszJ2B0a = aAnYcst.sMxPLer().eszJ2B0a().eszJ2B0a();
            this.rtsRj = lNd998wEszJ2B0a;
            lNd998wEszJ2B0a.eszJ2B0a(this);
            aAnYcst.rjljd6i(this.rtsRj);
        }
        if (aAnYcst.eImdmIyv() != null) {
            this.n84TFkA9 = new bdf11f7.RFQ3AA8(this, aAnYcst, aAnYcst.eImdmIyv());
        }
    }

    private RadialGradient qLLw0g() {
        long jRjljd6i = rjljd6i();
        RadialGradient radialGradient = (RadialGradient) this.ivfTYNl.zDWsfFRp(jRjljd6i);
        if (radialGradient != null) {
            return radialGradient;
        }
        PointF pointF = (PointF) this.uTIfLNK0.oZ7qYn();
        PointF pointF2 = (PointF) this.uYRSwDm.oZ7qYn();
        gvghbx0k.LNd998w lNd998w = (gvghbx0k.LNd998w) this.qLLw0g.oZ7qYn();
        int[] iArrZDWsfFRp = zDWsfFRp(lNd998w.zDWsfFRp());
        float[] fArrIvfTYNl = lNd998w.ivfTYNl();
        float f10 = pointF.x;
        float f11 = pointF.y;
        float fHypot = (float) Math.hypot(pointF2.x - f10, pointF2.y - f11);
        if (fHypot <= 0.0f) {
            fHypot = 0.001f;
        }
        RadialGradient radialGradient2 = new RadialGradient(f10, f11, fHypot, iArrZDWsfFRp, fArrIvfTYNl, Shader.TileMode.CLAMP);
        this.ivfTYNl.rjljd6i(jRjljd6i, radialGradient2);
        return radialGradient2;
    }

    private int rjljd6i() {
        int iRound = Math.round(this.uTIfLNK0.osx7Pl0E() * this.jAM6dcNA);
        int iRound2 = Math.round(this.uYRSwDm.osx7Pl0E() * this.jAM6dcNA);
        int iRound3 = Math.round(this.qLLw0g.osx7Pl0E() * this.jAM6dcNA);
        int i10 = iRound != 0 ? 527 * iRound : 17;
        if (iRound2 != 0) {
            i10 = i10 * 31 * iRound2;
        }
        return iRound3 != 0 ? i10 * 31 * iRound3 : i10;
    }

    private int[] zDWsfFRp(int[] iArr) {
        bdf11f7.Gyx10a gyx10a = this.mTWLV;
        if (gyx10a != null) {
            Integer[] numArr = (Integer[]) gyx10a.oZ7qYn();
            int i10 = 0;
            if (iArr.length == numArr.length) {
                while (i10 < iArr.length) {
                    iArr[i10] = numArr[i10].intValue();
                    i10++;
                }
            } else {
                iArr = new int[numArr.length];
                while (i10 < numArr.length) {
                    iArr[i10] = numArr[i10].intValue();
                    i10++;
                }
            }
        }
        return iArr;
    }

    private LinearGradient zPJpxWz() {
        long jRjljd6i = rjljd6i();
        LinearGradient linearGradient = (LinearGradient) this.zDWsfFRp.zDWsfFRp(jRjljd6i);
        if (linearGradient != null) {
            return linearGradient;
        }
        PointF pointF = (PointF) this.uTIfLNK0.oZ7qYn();
        PointF pointF2 = (PointF) this.uYRSwDm.oZ7qYn();
        gvghbx0k.LNd998w lNd998w = (gvghbx0k.LNd998w) this.qLLw0g.oZ7qYn();
        LinearGradient linearGradient2 = new LinearGradient(pointF.x, pointF.y, pointF2.x, pointF2.y, zDWsfFRp(lNd998w.zDWsfFRp()), lNd998w.ivfTYNl(), Shader.TileMode.CLAMP);
        this.zDWsfFRp.rjljd6i(jRjljd6i, linearGradient2);
        return linearGradient2;
    }

    @Override // f3xyot.N1vNRFSd
    public void aXYSYCVY(RectF rectF, Matrix matrix, boolean z10) {
        this.osx7Pl0E.reset();
        for (int i10 = 0; i10 < this.rjljd6i.size(); i10++) {
            this.osx7Pl0E.addPath(((VVpVRy) this.rjljd6i.get(i10)).getPath(), matrix);
        }
        this.osx7Pl0E.computeBounds(rectF, false);
        rectF.set(rectF.left - 1.0f, rectF.top - 1.0f, rectF.right + 1.0f, rectF.bottom + 1.0f);
    }

    @Override // f3xyot.RFQ3AA8
    public void dUI84(List list, List list2) {
        for (int i10 = 0; i10 < list2.size(); i10++) {
            RFQ3AA8 rfq3aa8 = (RFQ3AA8) list2.get(i10);
            if (rfq3aa8 instanceof VVpVRy) {
                this.rjljd6i.add((VVpVRy) rfq3aa8);
            }
        }
    }

    @Override // h7sblt.XbU7b
    public void eLbhX59K(h7sblt.N1vNRFSd n1vNRFSd, int i10, List list, h7sblt.N1vNRFSd n1vNRFSd2) {
        j05nfv3.Lx1jI.qLLw0g(n1vNRFSd, i10, list, n1vNRFSd2, this);
    }

    @Override // h7sblt.XbU7b
    public void eszJ2B0a(Object obj, j87p84j.RFQ3AA8 rfq3aa8) {
        bdf11f7.RFQ3AA8 rfq3aa9;
        bdf11f7.RFQ3AA8 rfq3aa10;
        bdf11f7.RFQ3AA8 rfq3aa11;
        bdf11f7.RFQ3AA8 rfq3aa12;
        bdf11f7.RFQ3AA8 rfq3aa13;
        if (obj == FsJiNjAN.zDWsfFRp) {
            this.q1ORKN.yxejkub(rfq3aa8);
            return;
        }
        if (obj == FsJiNjAN.f4bPf) {
            bdf11f7.MY3jR mY3jR = this.yxejkub;
            if (mY3jR != null) {
                this.eLbhX59K.z3luKc(mY3jR);
            }
            if (rfq3aa8 == null) {
                this.yxejkub = null;
                return;
            }
            bdf11f7.Gyx10a gyx10a = new bdf11f7.Gyx10a(rfq3aa8);
            this.yxejkub = gyx10a;
            gyx10a.eszJ2B0a(this);
            this.eLbhX59K.rjljd6i(this.yxejkub);
            return;
        }
        if (obj == FsJiNjAN.myMyVU) {
            bdf11f7.Gyx10a gyx10a2 = this.mTWLV;
            if (gyx10a2 != null) {
                this.eLbhX59K.z3luKc(gyx10a2);
            }
            if (rfq3aa8 == null) {
                this.mTWLV = null;
                return;
            }
            this.zDWsfFRp.eszJ2B0a();
            this.ivfTYNl.eszJ2B0a();
            bdf11f7.Gyx10a gyx10a3 = new bdf11f7.Gyx10a(rfq3aa8);
            this.mTWLV = gyx10a3;
            gyx10a3.eszJ2B0a(this);
            this.eLbhX59K.rjljd6i(this.mTWLV);
            return;
        }
        if (obj == FsJiNjAN.zPJpxWz) {
            bdf11f7.MY3jR mY3jR2 = this.rtsRj;
            if (mY3jR2 != null) {
                mY3jR2.yxejkub(rfq3aa8);
                return;
            }
            bdf11f7.Gyx10a gyx10a4 = new bdf11f7.Gyx10a(rfq3aa8);
            this.rtsRj = gyx10a4;
            gyx10a4.eszJ2B0a(this);
            this.eLbhX59K.rjljd6i(this.rtsRj);
            return;
        }
        if (obj == FsJiNjAN.ivfTYNl && (rfq3aa13 = this.n84TFkA9) != null) {
            rfq3aa13.aXYSYCVY(rfq3aa8);
            return;
        }
        if (obj == FsJiNjAN.z3luKc && (rfq3aa12 = this.n84TFkA9) != null) {
            rfq3aa12.ivfTYNl(rfq3aa8);
            return;
        }
        if (obj == FsJiNjAN.egsKh && (rfq3aa11 = this.n84TFkA9) != null) {
            rfq3aa11.eLbhX59K(rfq3aa8);
            return;
        }
        if (obj == FsJiNjAN.ceTXybVl && (rfq3aa10 = this.n84TFkA9) != null) {
            rfq3aa10.zDWsfFRp(rfq3aa8);
        } else {
            if (obj != FsJiNjAN.d3penA || (rfq3aa9 = this.n84TFkA9) == null) {
                return;
            }
            rfq3aa9.dUI84(rfq3aa8);
        }
    }

    @Override // f3xyot.RFQ3AA8
    public String getName() {
        return this.eszJ2B0a;
    }

    @Override // f3xyot.N1vNRFSd
    public void ivfTYNl(Canvas canvas, Matrix matrix, int i10) {
        if (this.aXYSYCVY) {
            return;
        }
        if (com.airbnb.lottie.N1vNRFSd.oZ7qYn()) {
            com.airbnb.lottie.N1vNRFSd.aXYSYCVY("GradientFillContent#draw");
        }
        this.osx7Pl0E.reset();
        for (int i11 = 0; i11 < this.rjljd6i.size(); i11++) {
            this.osx7Pl0E.addPath(((VVpVRy) this.rjljd6i.get(i11)).getPath(), matrix);
        }
        this.osx7Pl0E.computeBounds(this.oZ7qYn, false);
        Shader shaderZPJpxWz = this.zPJpxWz == gvghbx0k.W7Cnq5.LINEAR ? zPJpxWz() : qLLw0g();
        shaderZPJpxWz.setLocalMatrix(matrix);
        this.dUI84.setShader(shaderZPJpxWz);
        bdf11f7.MY3jR mY3jR = this.yxejkub;
        if (mY3jR != null) {
            this.dUI84.setColorFilter((ColorFilter) mY3jR.oZ7qYn());
        }
        bdf11f7.MY3jR mY3jR2 = this.rtsRj;
        if (mY3jR2 != null) {
            float fFloatValue = ((Float) mY3jR2.oZ7qYn()).floatValue();
            if (fFloatValue == 0.0f) {
                this.dUI84.setMaskFilter(null);
            } else if (fFloatValue != this.oyaOvpOs) {
                this.dUI84.setMaskFilter(new BlurMaskFilter(fFloatValue, BlurMaskFilter.Blur.NORMAL));
            }
            this.oyaOvpOs = fFloatValue;
        }
        int iIntValue = (int) ((((i10 / 255.0f) * ((Integer) this.q1ORKN.oZ7qYn()).intValue()) / 100.0f) * 255.0f);
        this.dUI84.setAlpha(j05nfv3.Lx1jI.eLbhX59K(iIntValue, 0, 255));
        bdf11f7.RFQ3AA8 rfq3aa8 = this.n84TFkA9;
        if (rfq3aa8 != null) {
            rfq3aa8.eszJ2B0a(this.dUI84, matrix, j05nfv3.Bv3FS.q1ORKN(i10, iIntValue));
        }
        canvas.drawPath(this.osx7Pl0E, this.dUI84);
        if (com.airbnb.lottie.N1vNRFSd.oZ7qYn()) {
            com.airbnb.lottie.N1vNRFSd.eLbhX59K("GradientFillContent#draw");
        }
    }

    @Override // bdf11f7.MY3jR.AAnYcst
    public void osx7Pl0E() {
        this.rJCQt16.invalidateSelf();
    }
}
