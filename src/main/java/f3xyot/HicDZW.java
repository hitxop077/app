package f3xyot;

import android.graphics.Canvas;
import android.graphics.LinearGradient;
import android.graphics.Matrix;
import android.graphics.PointF;
import android.graphics.RadialGradient;
import android.graphics.RectF;
import android.graphics.Shader;
import androidx.collection.Jg4Z0Io9;
import com.airbnb.lottie.FsJiNjAN;
import com.airbnb.lottie.QChIE25g;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public class HicDZW extends MY3jR {
    public final RectF bsO5Vo;
    public final int c1pvtY;
    public final bdf11f7.MY3jR eImdmIyv;
    public final bdf11f7.MY3jR eTQUrp;
    public final String jAM6dcNA;
    public final bdf11f7.MY3jR mK94T;
    public final Jg4Z0Io9 n84TFkA9;
    public bdf11f7.Gyx10a nyeBEo;
    public final Jg4Z0Io9 oyaOvpOs;
    public final boolean rtsRj;
    public final gvghbx0k.W7Cnq5 sMxPLer;

    public HicDZW(QChIE25g qChIE25g, qj7xas.AAnYcst aAnYcst, gvghbx0k.XbU7b xbU7b) {
        super(qChIE25g, aAnYcst, xbU7b.aXYSYCVY().toPaintCap(), xbU7b.dUI84().toPaintJoin(), xbU7b.rjljd6i(), xbU7b.qLLw0g(), xbU7b.uTIfLNK0(), xbU7b.oZ7qYn(), xbU7b.eLbhX59K());
        this.oyaOvpOs = new Jg4Z0Io9();
        this.n84TFkA9 = new Jg4Z0Io9();
        this.bsO5Vo = new RectF();
        this.jAM6dcNA = xbU7b.zPJpxWz();
        this.sMxPLer = xbU7b.osx7Pl0E();
        this.rtsRj = xbU7b.uYRSwDm();
        this.c1pvtY = (int) (qChIE25g.fIz14cTt().zDWsfFRp() / 32.0f);
        bdf11f7.MY3jR mY3jREszJ2B0a = xbU7b.ivfTYNl().eszJ2B0a();
        this.eImdmIyv = mY3jREszJ2B0a;
        mY3jREszJ2B0a.eszJ2B0a(this);
        aAnYcst.rjljd6i(mY3jREszJ2B0a);
        bdf11f7.MY3jR mY3jREszJ2B0a2 = xbU7b.q1ORKN().eszJ2B0a();
        this.mK94T = mY3jREszJ2B0a2;
        mY3jREszJ2B0a2.eszJ2B0a(this);
        aAnYcst.rjljd6i(mY3jREszJ2B0a2);
        bdf11f7.MY3jR mY3jREszJ2B0a3 = xbU7b.zDWsfFRp().eszJ2B0a();
        this.eTQUrp = mY3jREszJ2B0a3;
        mY3jREszJ2B0a3.eszJ2B0a(this);
        aAnYcst.rjljd6i(mY3jREszJ2B0a3);
    }

    @Override // f3xyot.MY3jR, h7sblt.XbU7b
    public void eszJ2B0a(Object obj, j87p84j.RFQ3AA8 rfq3aa8) {
        super.eszJ2B0a(obj, rfq3aa8);
        if (obj == FsJiNjAN.myMyVU) {
            bdf11f7.Gyx10a gyx10a = this.nyeBEo;
            if (gyx10a != null) {
                this.osx7Pl0E.z3luKc(gyx10a);
            }
            if (rfq3aa8 == null) {
                this.nyeBEo = null;
                return;
            }
            bdf11f7.Gyx10a gyx10a2 = new bdf11f7.Gyx10a(rfq3aa8);
            this.nyeBEo = gyx10a2;
            gyx10a2.eszJ2B0a(this);
            this.osx7Pl0E.rjljd6i(this.nyeBEo);
        }
    }

    @Override // f3xyot.RFQ3AA8
    public String getName() {
        return this.jAM6dcNA;
    }

    @Override // f3xyot.MY3jR, f3xyot.N1vNRFSd
    public void ivfTYNl(Canvas canvas, Matrix matrix, int i10) {
        if (this.rtsRj) {
            return;
        }
        aXYSYCVY(this.bsO5Vo, matrix, false);
        this.rjljd6i.setShader(this.sMxPLer == gvghbx0k.W7Cnq5.LINEAR ? q1ORKN() : uTIfLNK0());
        super.ivfTYNl(canvas, matrix, i10);
    }

    public final LinearGradient q1ORKN() {
        long jQLLw0g = qLLw0g();
        LinearGradient linearGradient = (LinearGradient) this.oyaOvpOs.zDWsfFRp(jQLLw0g);
        if (linearGradient != null) {
            return linearGradient;
        }
        PointF pointF = (PointF) this.mK94T.oZ7qYn();
        PointF pointF2 = (PointF) this.eTQUrp.oZ7qYn();
        gvghbx0k.LNd998w lNd998w = (gvghbx0k.LNd998w) this.eImdmIyv.oZ7qYn();
        LinearGradient linearGradient2 = new LinearGradient(pointF.x, pointF.y, pointF2.x, pointF2.y, zPJpxWz(lNd998w.zDWsfFRp()), lNd998w.ivfTYNl(), Shader.TileMode.CLAMP);
        this.oyaOvpOs.rjljd6i(jQLLw0g, linearGradient2);
        return linearGradient2;
    }

    public final int qLLw0g() {
        int iRound = Math.round(this.mK94T.osx7Pl0E() * this.c1pvtY);
        int iRound2 = Math.round(this.eTQUrp.osx7Pl0E() * this.c1pvtY);
        int iRound3 = Math.round(this.eImdmIyv.osx7Pl0E() * this.c1pvtY);
        int i10 = iRound != 0 ? 527 * iRound : 17;
        if (iRound2 != 0) {
            i10 = i10 * 31 * iRound2;
        }
        return iRound3 != 0 ? i10 * 31 * iRound3 : i10;
    }

    public final RadialGradient uTIfLNK0() {
        long jQLLw0g = qLLw0g();
        RadialGradient radialGradient = (RadialGradient) this.n84TFkA9.zDWsfFRp(jQLLw0g);
        if (radialGradient != null) {
            return radialGradient;
        }
        PointF pointF = (PointF) this.mK94T.oZ7qYn();
        PointF pointF2 = (PointF) this.eTQUrp.oZ7qYn();
        gvghbx0k.LNd998w lNd998w = (gvghbx0k.LNd998w) this.eImdmIyv.oZ7qYn();
        int[] iArrZPJpxWz = zPJpxWz(lNd998w.zDWsfFRp());
        float[] fArrIvfTYNl = lNd998w.ivfTYNl();
        float f10 = pointF.x;
        float f11 = pointF.y;
        RadialGradient radialGradient2 = new RadialGradient(f10, f11, (float) Math.hypot(pointF2.x - f10, pointF2.y - f11), iArrZPJpxWz, fArrIvfTYNl, Shader.TileMode.CLAMP);
        this.n84TFkA9.rjljd6i(jQLLw0g, radialGradient2);
        return radialGradient2;
    }

    public final int[] zPJpxWz(int[] iArr) {
        bdf11f7.Gyx10a gyx10a = this.nyeBEo;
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
}
