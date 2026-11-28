package qj7xas;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import bdf11f7.Gyx10a;
import com.airbnb.lottie.FsJiNjAN;
import com.airbnb.lottie.QChIE25g;
import com.airbnb.lottie.QLaNltKD;
import j05nfv3.Bv3FS;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public class LNd998w extends AAnYcst {
    public bdf11f7.MY3jR ceTXybVl;
    public bdf11f7.MY3jR d3penA;
    public final QLaNltKD egsKh;
    public bdf11f7.RFQ3AA8 f4bPf;
    public final Rect fk0tr;
    public final Paint gA0EO;
    public final Rect z3luKc;

    public LNd998w(QChIE25g qChIE25g, N1vNRFSd n1vNRFSd) {
        super(qChIE25g, n1vNRFSd);
        this.gA0EO = new w7alo.MY3jR(3);
        this.fk0tr = new Rect();
        this.z3luKc = new Rect();
        this.egsKh = qChIE25g.gOqrBax(n1vNRFSd.uYRSwDm());
        if (eImdmIyv() != null) {
            this.f4bPf = new bdf11f7.RFQ3AA8(this, this, eImdmIyv());
        }
    }

    public final Bitmap aNB31q() {
        Bitmap bitmap;
        bdf11f7.MY3jR mY3jR = this.d3penA;
        if (mY3jR != null && (bitmap = (Bitmap) mY3jR.oZ7qYn()) != null) {
            return bitmap;
        }
        Bitmap bitmapSgXstV = this.mTWLV.sgXstV(this.rJCQt16.uYRSwDm());
        if (bitmapSgXstV != null) {
            return bitmapSgXstV;
        }
        QLaNltKD qLaNltKD = this.egsKh;
        if (qLaNltKD != null) {
            return qLaNltKD.aXYSYCVY();
        }
        return null;
    }

    @Override // qj7xas.AAnYcst, f3xyot.N1vNRFSd
    public void aXYSYCVY(RectF rectF, Matrix matrix, boolean z10) {
        super.aXYSYCVY(rectF, matrix, z10);
        if (this.egsKh != null) {
            float fIvfTYNl = Bv3FS.ivfTYNl();
            rectF.set(0.0f, 0.0f, this.egsKh.osx7Pl0E() * fIvfTYNl, this.egsKh.zDWsfFRp() * fIvfTYNl);
            this.yxejkub.mapRect(rectF);
        }
    }

    @Override // qj7xas.AAnYcst, h7sblt.XbU7b
    public void eszJ2B0a(Object obj, j87p84j.RFQ3AA8 rfq3aa8) {
        super.eszJ2B0a(obj, rfq3aa8);
        if (obj == FsJiNjAN.f4bPf) {
            if (rfq3aa8 == null) {
                this.ceTXybVl = null;
                return;
            } else {
                this.ceTXybVl = new Gyx10a(rfq3aa8);
                return;
            }
        }
        if (obj == FsJiNjAN.ydGaB1bU) {
            if (rfq3aa8 == null) {
                this.d3penA = null;
            } else {
                this.d3penA = new Gyx10a(rfq3aa8);
            }
        }
    }

    @Override // qj7xas.AAnYcst
    public void oyaOvpOs(Canvas canvas, Matrix matrix, int i10) {
        Bitmap bitmapANB31q = aNB31q();
        if (bitmapANB31q == null || bitmapANB31q.isRecycled() || this.egsKh == null) {
            return;
        }
        float fIvfTYNl = Bv3FS.ivfTYNl();
        this.gA0EO.setAlpha(i10);
        bdf11f7.MY3jR mY3jR = this.ceTXybVl;
        if (mY3jR != null) {
            this.gA0EO.setColorFilter((ColorFilter) mY3jR.oZ7qYn());
        }
        canvas.save();
        canvas.concat(matrix);
        this.fk0tr.set(0, 0, bitmapANB31q.getWidth(), bitmapANB31q.getHeight());
        if (this.mTWLV.bzHsCEa()) {
            this.z3luKc.set(0, 0, (int) (this.egsKh.osx7Pl0E() * fIvfTYNl), (int) (this.egsKh.zDWsfFRp() * fIvfTYNl));
        } else {
            this.z3luKc.set(0, 0, (int) (bitmapANB31q.getWidth() * fIvfTYNl), (int) (bitmapANB31q.getHeight() * fIvfTYNl));
        }
        bdf11f7.RFQ3AA8 rfq3aa8 = this.f4bPf;
        if (rfq3aa8 != null) {
            rfq3aa8.eszJ2B0a(this.gA0EO, matrix, i10);
        }
        canvas.drawBitmap(bitmapANB31q, this.fk0tr, this.z3luKc, this.gA0EO);
        canvas.restore();
    }
}
