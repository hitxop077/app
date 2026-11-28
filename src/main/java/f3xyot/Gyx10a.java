package f3xyot;

import android.graphics.PointF;
import com.airbnb.lottie.QChIE25g;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public class Gyx10a implements O5Z56VT6, bdf11f7.MY3jR.AAnYcst {
    public final String aXYSYCVY;
    public final bdf11f7.MY3jR eLbhX59K;
    public final QChIE25g eszJ2B0a;
    public gvghbx0k.U080F zDWsfFRp;

    public Gyx10a(QChIE25g qChIE25g, qj7xas.AAnYcst aAnYcst, gvghbx0k.SFMiYa sFMiYa) {
        this.eszJ2B0a = qChIE25g;
        this.aXYSYCVY = sFMiYa.eLbhX59K();
        bdf11f7.MY3jR mY3jREszJ2B0a = sFMiYa.aXYSYCVY().eszJ2B0a();
        this.eLbhX59K = mY3jREszJ2B0a;
        aAnYcst.rjljd6i(mY3jREszJ2B0a);
        mY3jREszJ2B0a.eszJ2B0a(this);
    }

    public static int eLbhX59K(int i10, int i11) {
        return i10 - (eszJ2B0a(i10, i11) * i11);
    }

    public static int eszJ2B0a(int i10, int i11) {
        int i12 = i10 / i11;
        return ((i10 ^ i11) >= 0 || i11 * i12 == i10) ? i12 : i12 - 1;
    }

    /* JADX WARN: Code duplicated, block: B:27:0x00a1  */
    @Override // f3xyot.O5Z56VT6
    public gvghbx0k.U080F oZ7qYn(gvghbx0k.U080F u080f) {
        boolean z10;
        List listEszJ2B0a = u080f.eszJ2B0a();
        if (listEszJ2B0a.size() > 2) {
            float fFloatValue = ((Float) this.eLbhX59K.oZ7qYn()).floatValue();
            if (fFloatValue != 0.0f) {
                gvghbx0k.U080F u080fRjljd6i = rjljd6i(u080f);
                u080fRjljd6i.osx7Pl0E(u080f.aXYSYCVY().x, u080f.aXYSYCVY().y);
                List listEszJ2B0a2 = u080fRjljd6i.eszJ2B0a();
                boolean zZDWsfFRp = u080f.zDWsfFRp();
                int i10 = 0;
                int i11 = 0;
                while (i10 < listEszJ2B0a.size()) {
                    h7sblt.MY3jR mY3jR = (h7sblt.MY3jR) listEszJ2B0a.get(i10);
                    h7sblt.MY3jR mY3jR2 = (h7sblt.MY3jR) listEszJ2B0a.get(eLbhX59K(i10 - 1, listEszJ2B0a.size()));
                    h7sblt.MY3jR mY3jR3 = (h7sblt.MY3jR) listEszJ2B0a.get(eLbhX59K(i10 - 2, listEszJ2B0a.size()));
                    PointF pointFELbhX59K = (i10 != 0 || zZDWsfFRp) ? mY3jR2.eLbhX59K() : u080f.aXYSYCVY();
                    PointF pointFAXYSYCVY = (i10 != 0 || zZDWsfFRp) ? mY3jR2.aXYSYCVY() : pointFELbhX59K;
                    PointF pointFEszJ2B0a = mY3jR.eszJ2B0a();
                    PointF pointFELbhX59K2 = mY3jR3.eLbhX59K();
                    PointF pointFELbhX59K3 = mY3jR.eLbhX59K();
                    if (u080f.zDWsfFRp()) {
                        z10 = false;
                    } else {
                        z10 = true;
                        if (i10 != 0 && i10 != listEszJ2B0a.size() - 1) {
                            z10 = false;
                        }
                    }
                    if (pointFAXYSYCVY.equals(pointFELbhX59K) && pointFEszJ2B0a.equals(pointFELbhX59K) && !z10) {
                        float f10 = pointFELbhX59K.x;
                        float f11 = f10 - pointFELbhX59K2.x;
                        float f12 = pointFELbhX59K.y;
                        float f13 = f12 - pointFELbhX59K2.y;
                        float f14 = pointFELbhX59K3.x - f10;
                        float f15 = pointFELbhX59K3.y - f12;
                        float fHypot = (float) Math.hypot(f11, f13);
                        float fHypot2 = (float) Math.hypot(f14, f15);
                        float fMin = Math.min(fFloatValue / fHypot, 0.5f);
                        float fMin2 = Math.min(fFloatValue / fHypot2, 0.5f);
                        float f16 = pointFELbhX59K.x;
                        float f17 = ((pointFELbhX59K2.x - f16) * fMin) + f16;
                        float f18 = pointFELbhX59K.y;
                        float f19 = ((pointFELbhX59K2.y - f18) * fMin) + f18;
                        float f20 = ((pointFELbhX59K3.x - f16) * fMin2) + f16;
                        float f21 = ((pointFELbhX59K3.y - f18) * fMin2) + f18;
                        float f22 = f17 - ((f17 - f16) * 0.5519f);
                        float f23 = f19 - ((f19 - f18) * 0.5519f);
                        float f24 = f20 - ((f20 - f16) * 0.5519f);
                        float f25 = f21 - ((f21 - f18) * 0.5519f);
                        h7sblt.MY3jR mY3jR4 = (h7sblt.MY3jR) listEszJ2B0a2.get(eLbhX59K(i11 - 1, listEszJ2B0a2.size()));
                        h7sblt.MY3jR mY3jR5 = (h7sblt.MY3jR) listEszJ2B0a2.get(i11);
                        mY3jR4.ivfTYNl(f17, f19);
                        mY3jR4.osx7Pl0E(f17, f19);
                        if (i10 == 0) {
                            u080fRjljd6i.osx7Pl0E(f17, f19);
                        }
                        mY3jR5.zDWsfFRp(f22, f23);
                        h7sblt.MY3jR mY3jR6 = (h7sblt.MY3jR) listEszJ2B0a2.get(i11 + 1);
                        mY3jR5.ivfTYNl(f24, f25);
                        mY3jR5.osx7Pl0E(f20, f21);
                        mY3jR6.zDWsfFRp(f20, f21);
                        i11 += 2;
                    } else {
                        h7sblt.MY3jR mY3jR7 = (h7sblt.MY3jR) listEszJ2B0a2.get(eLbhX59K(i11 - 1, listEszJ2B0a2.size()));
                        h7sblt.MY3jR mY3jR8 = (h7sblt.MY3jR) listEszJ2B0a2.get(i11);
                        mY3jR7.ivfTYNl(mY3jR2.aXYSYCVY().x, mY3jR2.aXYSYCVY().y);
                        mY3jR7.osx7Pl0E(mY3jR2.eLbhX59K().x, mY3jR2.eLbhX59K().y);
                        mY3jR8.zDWsfFRp(mY3jR.eszJ2B0a().x, mY3jR.eszJ2B0a().y);
                        i11++;
                    }
                    i10++;
                    listEszJ2B0a = listEszJ2B0a;
                }
                return u080fRjljd6i;
            }
        }
        return u080f;
    }

    @Override // bdf11f7.MY3jR.AAnYcst
    public void osx7Pl0E() {
        this.eszJ2B0a.invalidateSelf();
    }

    public final gvghbx0k.U080F rjljd6i(gvghbx0k.U080F u080f) {
        List listEszJ2B0a = u080f.eszJ2B0a();
        boolean zZDWsfFRp = u080f.zDWsfFRp();
        int size = listEszJ2B0a.size() - 1;
        int i10 = 0;
        while (size >= 0) {
            h7sblt.MY3jR mY3jR = (h7sblt.MY3jR) listEszJ2B0a.get(size);
            h7sblt.MY3jR mY3jR2 = (h7sblt.MY3jR) listEszJ2B0a.get(eLbhX59K(size - 1, listEszJ2B0a.size()));
            PointF pointFELbhX59K = (size != 0 || zZDWsfFRp) ? mY3jR2.eLbhX59K() : u080f.aXYSYCVY();
            i10 = (((size != 0 || zZDWsfFRp) ? mY3jR2.aXYSYCVY() : pointFELbhX59K).equals(pointFELbhX59K) && mY3jR.eszJ2B0a().equals(pointFELbhX59K) && !(!u080f.zDWsfFRp() && (size == 0 || size == listEszJ2B0a.size() - 1))) ? i10 + 2 : i10 + 1;
            size--;
        }
        gvghbx0k.U080F u080f2 = this.zDWsfFRp;
        if (u080f2 == null || u080f2.eszJ2B0a().size() != i10) {
            ArrayList arrayList = new ArrayList(i10);
            for (int i11 = 0; i11 < i10; i11++) {
                arrayList.add(new h7sblt.MY3jR());
            }
            this.zDWsfFRp = new gvghbx0k.U080F(new PointF(0.0f, 0.0f), false, arrayList);
        }
        this.zDWsfFRp.ivfTYNl(zZDWsfFRp);
        return this.zDWsfFRp;
    }

    public bdf11f7.MY3jR zDWsfFRp() {
        return this.eLbhX59K;
    }

    @Override // f3xyot.RFQ3AA8
    public void dUI84(List list, List list2) {
    }
}
