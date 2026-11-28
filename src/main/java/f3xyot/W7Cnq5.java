package f3xyot;

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import com.airbnb.lottie.FsJiNjAN;
import com.airbnb.lottie.QChIE25g;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public class W7Cnq5 implements N1vNRFSd, bdf11f7.MY3jR.AAnYcst, Lx1jI {
    public final Paint aXYSYCVY;
    public final bdf11f7.MY3jR dUI84;
    public final qj7xas.AAnYcst eLbhX59K;
    public final Path eszJ2B0a;
    public final boolean ivfTYNl;
    public final bdf11f7.MY3jR oZ7qYn;
    public final List osx7Pl0E;
    public float q1ORKN;
    public bdf11f7.MY3jR qLLw0g;
    public bdf11f7.MY3jR rjljd6i;
    public bdf11f7.RFQ3AA8 uTIfLNK0;
    public final String zDWsfFRp;
    public final QChIE25g zPJpxWz;

    public W7Cnq5(QChIE25g qChIE25g, qj7xas.AAnYcst aAnYcst, gvghbx0k.VI3TfJlk vI3TfJlk) {
        Path path = new Path();
        this.eszJ2B0a = path;
        this.aXYSYCVY = new w7alo.MY3jR(1);
        this.osx7Pl0E = new ArrayList();
        this.eLbhX59K = aAnYcst;
        this.zDWsfFRp = vI3TfJlk.zDWsfFRp();
        this.ivfTYNl = vI3TfJlk.osx7Pl0E();
        this.zPJpxWz = qChIE25g;
        if (aAnYcst.sMxPLer() != null) {
            bdf11f7.LNd998w lNd998wEszJ2B0a = aAnYcst.sMxPLer().eszJ2B0a().eszJ2B0a();
            this.qLLw0g = lNd998wEszJ2B0a;
            lNd998wEszJ2B0a.eszJ2B0a(this);
            aAnYcst.rjljd6i(this.qLLw0g);
        }
        if (aAnYcst.eImdmIyv() != null) {
            this.uTIfLNK0 = new bdf11f7.RFQ3AA8(this, aAnYcst, aAnYcst.eImdmIyv());
        }
        if (vI3TfJlk.aXYSYCVY() == null || vI3TfJlk.ivfTYNl() == null) {
            this.dUI84 = null;
            this.oZ7qYn = null;
            return;
        }
        path.setFillType(vI3TfJlk.eLbhX59K());
        bdf11f7.MY3jR mY3jREszJ2B0a = vI3TfJlk.aXYSYCVY().eszJ2B0a();
        this.dUI84 = mY3jREszJ2B0a;
        mY3jREszJ2B0a.eszJ2B0a(this);
        aAnYcst.rjljd6i(mY3jREszJ2B0a);
        bdf11f7.MY3jR mY3jREszJ2B0a2 = vI3TfJlk.ivfTYNl().eszJ2B0a();
        this.oZ7qYn = mY3jREszJ2B0a2;
        mY3jREszJ2B0a2.eszJ2B0a(this);
        aAnYcst.rjljd6i(mY3jREszJ2B0a2);
    }

    @Override // f3xyot.N1vNRFSd
    public void aXYSYCVY(RectF rectF, Matrix matrix, boolean z10) {
        this.eszJ2B0a.reset();
        for (int i10 = 0; i10 < this.osx7Pl0E.size(); i10++) {
            this.eszJ2B0a.addPath(((VVpVRy) this.osx7Pl0E.get(i10)).getPath(), matrix);
        }
        this.eszJ2B0a.computeBounds(rectF, false);
        rectF.set(rectF.left - 1.0f, rectF.top - 1.0f, rectF.right + 1.0f, rectF.bottom + 1.0f);
    }

    @Override // f3xyot.RFQ3AA8
    public void dUI84(List list, List list2) {
        for (int i10 = 0; i10 < list2.size(); i10++) {
            RFQ3AA8 rfq3aa8 = (RFQ3AA8) list2.get(i10);
            if (rfq3aa8 instanceof VVpVRy) {
                this.osx7Pl0E.add((VVpVRy) rfq3aa8);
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
        if (obj == FsJiNjAN.eszJ2B0a) {
            this.dUI84.yxejkub(rfq3aa8);
            return;
        }
        if (obj == FsJiNjAN.zDWsfFRp) {
            this.oZ7qYn.yxejkub(rfq3aa8);
            return;
        }
        if (obj == FsJiNjAN.f4bPf) {
            bdf11f7.MY3jR mY3jR = this.rjljd6i;
            if (mY3jR != null) {
                this.eLbhX59K.z3luKc(mY3jR);
            }
            if (rfq3aa8 == null) {
                this.rjljd6i = null;
                return;
            }
            bdf11f7.Gyx10a gyx10a = new bdf11f7.Gyx10a(rfq3aa8);
            this.rjljd6i = gyx10a;
            gyx10a.eszJ2B0a(this);
            this.eLbhX59K.rjljd6i(this.rjljd6i);
            return;
        }
        if (obj == FsJiNjAN.zPJpxWz) {
            bdf11f7.MY3jR mY3jR2 = this.qLLw0g;
            if (mY3jR2 != null) {
                mY3jR2.yxejkub(rfq3aa8);
                return;
            }
            bdf11f7.Gyx10a gyx10a2 = new bdf11f7.Gyx10a(rfq3aa8);
            this.qLLw0g = gyx10a2;
            gyx10a2.eszJ2B0a(this);
            this.eLbhX59K.rjljd6i(this.qLLw0g);
            return;
        }
        if (obj == FsJiNjAN.ivfTYNl && (rfq3aa13 = this.uTIfLNK0) != null) {
            rfq3aa13.aXYSYCVY(rfq3aa8);
            return;
        }
        if (obj == FsJiNjAN.z3luKc && (rfq3aa12 = this.uTIfLNK0) != null) {
            rfq3aa12.ivfTYNl(rfq3aa8);
            return;
        }
        if (obj == FsJiNjAN.egsKh && (rfq3aa11 = this.uTIfLNK0) != null) {
            rfq3aa11.eLbhX59K(rfq3aa8);
            return;
        }
        if (obj == FsJiNjAN.ceTXybVl && (rfq3aa10 = this.uTIfLNK0) != null) {
            rfq3aa10.zDWsfFRp(rfq3aa8);
        } else {
            if (obj != FsJiNjAN.d3penA || (rfq3aa9 = this.uTIfLNK0) == null) {
                return;
            }
            rfq3aa9.dUI84(rfq3aa8);
        }
    }

    @Override // f3xyot.RFQ3AA8
    public String getName() {
        return this.zDWsfFRp;
    }

    @Override // f3xyot.N1vNRFSd
    public void ivfTYNl(Canvas canvas, Matrix matrix, int i10) {
        if (this.ivfTYNl) {
            return;
        }
        if (com.airbnb.lottie.N1vNRFSd.oZ7qYn()) {
            com.airbnb.lottie.N1vNRFSd.aXYSYCVY("FillContent#draw");
        }
        int iRJCQt16 = ((bdf11f7.AAnYcst) this.dUI84).rJCQt16();
        int iIntValue = (int) ((((i10 / 255.0f) * ((Integer) this.oZ7qYn.oZ7qYn()).intValue()) / 100.0f) * 255.0f);
        this.aXYSYCVY.setColor((iRJCQt16 & 16777215) | (j05nfv3.Lx1jI.eLbhX59K(iIntValue, 0, 255) << 24));
        bdf11f7.MY3jR mY3jR = this.rjljd6i;
        if (mY3jR != null) {
            this.aXYSYCVY.setColorFilter((ColorFilter) mY3jR.oZ7qYn());
        }
        bdf11f7.MY3jR mY3jR2 = this.qLLw0g;
        if (mY3jR2 != null) {
            float fFloatValue = ((Float) mY3jR2.oZ7qYn()).floatValue();
            if (fFloatValue == 0.0f) {
                this.aXYSYCVY.setMaskFilter(null);
            } else if (fFloatValue != this.q1ORKN) {
                this.aXYSYCVY.setMaskFilter(this.eLbhX59K.c1pvtY(fFloatValue));
            }
            this.q1ORKN = fFloatValue;
        }
        bdf11f7.RFQ3AA8 rfq3aa8 = this.uTIfLNK0;
        if (rfq3aa8 != null) {
            rfq3aa8.eszJ2B0a(this.aXYSYCVY, matrix, j05nfv3.Bv3FS.q1ORKN(i10, iIntValue));
        }
        this.eszJ2B0a.reset();
        for (int i11 = 0; i11 < this.osx7Pl0E.size(); i11++) {
            this.eszJ2B0a.addPath(((VVpVRy) this.osx7Pl0E.get(i11)).getPath(), matrix);
        }
        canvas.drawPath(this.eszJ2B0a, this.aXYSYCVY);
        if (com.airbnb.lottie.N1vNRFSd.oZ7qYn()) {
            com.airbnb.lottie.N1vNRFSd.eLbhX59K("FillContent#draw");
        }
    }

    @Override // bdf11f7.MY3jR.AAnYcst
    public void osx7Pl0E() {
        this.zPJpxWz.invalidateSelf();
    }
}
