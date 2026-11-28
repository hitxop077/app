package f3xyot;

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Matrix;
import com.airbnb.lottie.FsJiNjAN;
import com.airbnb.lottie.QChIE25g;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public class AXWzg4r extends MY3jR {
    public bdf11f7.MY3jR bsO5Vo;
    public final qj7xas.AAnYcst jAM6dcNA;
    public final bdf11f7.MY3jR n84TFkA9;
    public final boolean oyaOvpOs;
    public final String rtsRj;

    public AXWzg4r(QChIE25g qChIE25g, qj7xas.AAnYcst aAnYcst, gvghbx0k.O5Z56VT6 o5z56vt6) {
        super(qChIE25g, aAnYcst, o5z56vt6.aXYSYCVY().toPaintCap(), o5z56vt6.ivfTYNl().toPaintJoin(), o5z56vt6.dUI84(), o5z56vt6.rjljd6i(), o5z56vt6.zPJpxWz(), o5z56vt6.osx7Pl0E(), o5z56vt6.zDWsfFRp());
        this.jAM6dcNA = aAnYcst;
        this.rtsRj = o5z56vt6.oZ7qYn();
        this.oyaOvpOs = o5z56vt6.qLLw0g();
        bdf11f7.MY3jR mY3jREszJ2B0a = o5z56vt6.eLbhX59K().eszJ2B0a();
        this.n84TFkA9 = mY3jREszJ2B0a;
        mY3jREszJ2B0a.eszJ2B0a(this);
        aAnYcst.rjljd6i(mY3jREszJ2B0a);
    }

    @Override // f3xyot.MY3jR, h7sblt.XbU7b
    public void eszJ2B0a(Object obj, j87p84j.RFQ3AA8 rfq3aa8) {
        super.eszJ2B0a(obj, rfq3aa8);
        if (obj == FsJiNjAN.aXYSYCVY) {
            this.n84TFkA9.yxejkub(rfq3aa8);
            return;
        }
        if (obj == FsJiNjAN.f4bPf) {
            bdf11f7.MY3jR mY3jR = this.bsO5Vo;
            if (mY3jR != null) {
                this.jAM6dcNA.z3luKc(mY3jR);
            }
            if (rfq3aa8 == null) {
                this.bsO5Vo = null;
                return;
            }
            bdf11f7.Gyx10a gyx10a = new bdf11f7.Gyx10a(rfq3aa8);
            this.bsO5Vo = gyx10a;
            gyx10a.eszJ2B0a(this);
            this.jAM6dcNA.rjljd6i(this.n84TFkA9);
        }
    }

    @Override // f3xyot.RFQ3AA8
    public String getName() {
        return this.rtsRj;
    }

    @Override // f3xyot.MY3jR, f3xyot.N1vNRFSd
    public void ivfTYNl(Canvas canvas, Matrix matrix, int i10) {
        if (this.oyaOvpOs) {
            return;
        }
        this.rjljd6i.setColor(((bdf11f7.AAnYcst) this.n84TFkA9).rJCQt16());
        bdf11f7.MY3jR mY3jR = this.bsO5Vo;
        if (mY3jR != null) {
            this.rjljd6i.setColorFilter((ColorFilter) mY3jR.oZ7qYn());
        }
        super.ivfTYNl(canvas, matrix, i10);
    }
}
