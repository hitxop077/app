package f3xyot;

import android.graphics.Path;
import android.graphics.PointF;
import com.airbnb.lottie.FsJiNjAN;
import com.airbnb.lottie.QChIE25g;
import java.util.List;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public class XbU7b implements VVpVRy, bdf11f7.MY3jR.AAnYcst, Lx1jI {
    public final String aXYSYCVY;
    public final QChIE25g eLbhX59K;
    public final bdf11f7.MY3jR ivfTYNl;
    public boolean oZ7qYn;
    public final gvghbx0k.AAnYcst osx7Pl0E;
    public final bdf11f7.MY3jR zDWsfFRp;
    public final Path eszJ2B0a = new Path();
    public final AAnYcst dUI84 = new AAnYcst();

    public XbU7b(QChIE25g qChIE25g, qj7xas.AAnYcst aAnYcst, gvghbx0k.AAnYcst aAnYcst2) {
        this.aXYSYCVY = aAnYcst2.aXYSYCVY();
        this.eLbhX59K = qChIE25g;
        bdf11f7.MY3jR mY3jREszJ2B0a = aAnYcst2.zDWsfFRp().eszJ2B0a();
        this.zDWsfFRp = mY3jREszJ2B0a;
        bdf11f7.MY3jR mY3jREszJ2B0a2 = aAnYcst2.eLbhX59K().eszJ2B0a();
        this.ivfTYNl = mY3jREszJ2B0a2;
        this.osx7Pl0E = aAnYcst2;
        aAnYcst.rjljd6i(mY3jREszJ2B0a);
        aAnYcst.rjljd6i(mY3jREszJ2B0a2);
        mY3jREszJ2B0a.eszJ2B0a(this);
        mY3jREszJ2B0a2.eszJ2B0a(this);
    }

    @Override // f3xyot.RFQ3AA8
    public void dUI84(List list, List list2) {
        for (int i10 = 0; i10 < list.size(); i10++) {
            RFQ3AA8 rfq3aa8 = (RFQ3AA8) list.get(i10);
            if (rfq3aa8 instanceof JmXmcSi) {
                JmXmcSi jmXmcSi = (JmXmcSi) rfq3aa8;
                if (jmXmcSi.zPJpxWz() == gvghbx0k.AXWzg4r.MY3jR.SIMULTANEOUSLY) {
                    this.dUI84.eszJ2B0a(jmXmcSi);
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
        if (obj == FsJiNjAN.qLLw0g) {
            this.zDWsfFRp.yxejkub(rfq3aa8);
        } else if (obj == FsJiNjAN.uYRSwDm) {
            this.ivfTYNl.yxejkub(rfq3aa8);
        }
    }

    @Override // f3xyot.RFQ3AA8
    public String getName() {
        return this.aXYSYCVY;
    }

    @Override // f3xyot.VVpVRy
    public Path getPath() {
        if (this.oZ7qYn) {
            return this.eszJ2B0a;
        }
        this.eszJ2B0a.reset();
        if (this.osx7Pl0E.ivfTYNl()) {
            this.oZ7qYn = true;
            return this.eszJ2B0a;
        }
        PointF pointF = (PointF) this.zDWsfFRp.oZ7qYn();
        float f10 = pointF.x / 2.0f;
        float f11 = pointF.y / 2.0f;
        float f12 = f10 * 0.55228f;
        float f13 = 0.55228f * f11;
        this.eszJ2B0a.reset();
        if (this.osx7Pl0E.osx7Pl0E()) {
            float f14 = -f11;
            this.eszJ2B0a.moveTo(0.0f, f14);
            float f15 = 0.0f - f12;
            float f16 = -f10;
            float f17 = 0.0f - f13;
            this.eszJ2B0a.cubicTo(f15, f14, f16, f17, f16, 0.0f);
            float f18 = f13 + 0.0f;
            this.eszJ2B0a.cubicTo(f16, f18, f15, f11, 0.0f, f11);
            float f19 = f12 + 0.0f;
            this.eszJ2B0a.cubicTo(f19, f11, f10, f18, f10, 0.0f);
            this.eszJ2B0a.cubicTo(f10, f17, f19, f14, 0.0f, f14);
        } else {
            float f20 = -f11;
            this.eszJ2B0a.moveTo(0.0f, f20);
            float f21 = f12 + 0.0f;
            float f22 = 0.0f - f13;
            this.eszJ2B0a.cubicTo(f21, f20, f10, f22, f10, 0.0f);
            float f23 = f13 + 0.0f;
            this.eszJ2B0a.cubicTo(f10, f23, f21, f11, 0.0f, f11);
            float f24 = 0.0f - f12;
            float f25 = -f10;
            this.eszJ2B0a.cubicTo(f24, f11, f25, f23, f25, 0.0f);
            this.eszJ2B0a.cubicTo(f25, f22, f24, f20, 0.0f, f20);
        }
        PointF pointF2 = (PointF) this.ivfTYNl.oZ7qYn();
        this.eszJ2B0a.offset(pointF2.x, pointF2.y);
        this.eszJ2B0a.close();
        this.dUI84.aXYSYCVY(this.eszJ2B0a);
        this.oZ7qYn = true;
        return this.eszJ2B0a;
    }

    @Override // bdf11f7.MY3jR.AAnYcst
    public void osx7Pl0E() {
        zDWsfFRp();
    }

    public final void zDWsfFRp() {
        this.oZ7qYn = false;
        this.eLbhX59K.invalidateSelf();
    }
}
