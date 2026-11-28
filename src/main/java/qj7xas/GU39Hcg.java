package qj7xas;

import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.ColorFilter;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import bdf11f7.Gyx10a;
import com.airbnb.lottie.FsJiNjAN;
import com.airbnb.lottie.QChIE25g;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public class GU39Hcg extends AAnYcst {
    public final N1vNRFSd ceTXybVl;
    public bdf11f7.MY3jR d3penA;
    public final Path egsKh;
    public bdf11f7.MY3jR f4bPf;
    public final Paint fk0tr;
    public final RectF gA0EO;
    public final float[] z3luKc;

    public GU39Hcg(QChIE25g qChIE25g, N1vNRFSd n1vNRFSd) {
        super(qChIE25g, n1vNRFSd);
        this.gA0EO = new RectF();
        w7alo.MY3jR mY3jR = new w7alo.MY3jR();
        this.fk0tr = mY3jR;
        this.z3luKc = new float[8];
        this.egsKh = new Path();
        this.ceTXybVl = n1vNRFSd;
        mY3jR.setAlpha(0);
        mY3jR.setStyle(Paint.Style.FILL);
        mY3jR.setColor(n1vNRFSd.mTWLV());
    }

    @Override // qj7xas.AAnYcst, f3xyot.N1vNRFSd
    public void aXYSYCVY(RectF rectF, Matrix matrix, boolean z10) {
        super.aXYSYCVY(rectF, matrix, z10);
        this.gA0EO.set(0.0f, 0.0f, this.ceTXybVl.jAM6dcNA(), this.ceTXybVl.rJCQt16());
        this.yxejkub.mapRect(this.gA0EO);
        rectF.set(this.gA0EO);
    }

    @Override // qj7xas.AAnYcst, h7sblt.XbU7b
    public void eszJ2B0a(Object obj, j87p84j.RFQ3AA8 rfq3aa8) {
        super.eszJ2B0a(obj, rfq3aa8);
        if (obj == FsJiNjAN.f4bPf) {
            if (rfq3aa8 == null) {
                this.d3penA = null;
                return;
            } else {
                this.d3penA = new Gyx10a(rfq3aa8);
                return;
            }
        }
        if (obj == FsJiNjAN.eszJ2B0a) {
            if (rfq3aa8 != null) {
                this.f4bPf = new Gyx10a(rfq3aa8);
            } else {
                this.f4bPf = null;
                this.fk0tr.setColor(this.ceTXybVl.mTWLV());
            }
        }
    }

    @Override // qj7xas.AAnYcst
    public void oyaOvpOs(Canvas canvas, Matrix matrix, int i10) {
        int iAlpha = Color.alpha(this.ceTXybVl.mTWLV());
        if (iAlpha == 0) {
            return;
        }
        bdf11f7.MY3jR mY3jR = this.f4bPf;
        Integer num = mY3jR == null ? null : (Integer) mY3jR.oZ7qYn();
        if (num != null) {
            this.fk0tr.setColor(num.intValue());
        } else {
            this.fk0tr.setColor(this.ceTXybVl.mTWLV());
        }
        int iIntValue = (int) ((i10 / 255.0f) * (((iAlpha / 255.0f) * (this.c1pvtY.oZ7qYn() == null ? 100 : ((Integer) this.c1pvtY.oZ7qYn().oZ7qYn()).intValue())) / 100.0f) * 255.0f);
        this.fk0tr.setAlpha(iIntValue);
        bdf11f7.MY3jR mY3jR2 = this.d3penA;
        if (mY3jR2 != null) {
            this.fk0tr.setColorFilter((ColorFilter) mY3jR2.oZ7qYn());
        }
        if (iIntValue > 0) {
            float[] fArr = this.z3luKc;
            fArr[0] = 0.0f;
            fArr[1] = 0.0f;
            fArr[2] = this.ceTXybVl.jAM6dcNA();
            float[] fArr2 = this.z3luKc;
            fArr2[3] = 0.0f;
            fArr2[4] = this.ceTXybVl.jAM6dcNA();
            this.z3luKc[5] = this.ceTXybVl.rJCQt16();
            float[] fArr3 = this.z3luKc;
            fArr3[6] = 0.0f;
            fArr3[7] = this.ceTXybVl.rJCQt16();
            matrix.mapPoints(this.z3luKc);
            this.egsKh.reset();
            Path path = this.egsKh;
            float[] fArr4 = this.z3luKc;
            path.moveTo(fArr4[0], fArr4[1]);
            Path path2 = this.egsKh;
            float[] fArr5 = this.z3luKc;
            path2.lineTo(fArr5[2], fArr5[3]);
            Path path3 = this.egsKh;
            float[] fArr6 = this.z3luKc;
            path3.lineTo(fArr6[4], fArr6[5]);
            Path path4 = this.egsKh;
            float[] fArr7 = this.z3luKc;
            path4.lineTo(fArr7[6], fArr7[7]);
            Path path5 = this.egsKh;
            float[] fArr8 = this.z3luKc;
            path5.lineTo(fArr8[0], fArr8[1]);
            this.egsKh.close();
            canvas.drawPath(this.egsKh, this.fk0tr);
        }
    }
}
