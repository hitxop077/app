package gvghbx0k;

import android.graphics.PointF;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public class U080F {
    public PointF aXYSYCVY;
    public boolean eLbhX59K;
    public final List eszJ2B0a;

    public U080F(PointF pointF, boolean z10, List list) {
        this.aXYSYCVY = pointF;
        this.eLbhX59K = z10;
        this.eszJ2B0a = new ArrayList(list);
    }

    public PointF aXYSYCVY() {
        return this.aXYSYCVY;
    }

    public void eLbhX59K(U080F u080f, U080F u080f2, float f10) {
        if (this.aXYSYCVY == null) {
            this.aXYSYCVY = new PointF();
        }
        this.eLbhX59K = u080f.zDWsfFRp() || u080f2.zDWsfFRp();
        if (u080f.eszJ2B0a().size() != u080f2.eszJ2B0a().size()) {
            j05nfv3.XbU7b.eLbhX59K("Curves must have the same number of control points. Shape 1: " + u080f.eszJ2B0a().size() + "\tShape 2: " + u080f2.eszJ2B0a().size());
        }
        int iMin = Math.min(u080f.eszJ2B0a().size(), u080f2.eszJ2B0a().size());
        if (this.eszJ2B0a.size() < iMin) {
            for (int size = this.eszJ2B0a.size(); size < iMin; size++) {
                this.eszJ2B0a.add(new h7sblt.MY3jR());
            }
        } else if (this.eszJ2B0a.size() > iMin) {
            for (int size2 = this.eszJ2B0a.size() - 1; size2 >= iMin; size2--) {
                List list = this.eszJ2B0a;
                list.remove(list.size() - 1);
            }
        }
        PointF pointFAXYSYCVY = u080f.aXYSYCVY();
        PointF pointFAXYSYCVY2 = u080f2.aXYSYCVY();
        osx7Pl0E(j05nfv3.Lx1jI.rjljd6i(pointFAXYSYCVY.x, pointFAXYSYCVY2.x, f10), j05nfv3.Lx1jI.rjljd6i(pointFAXYSYCVY.y, pointFAXYSYCVY2.y, f10));
        for (int size3 = this.eszJ2B0a.size() - 1; size3 >= 0; size3--) {
            h7sblt.MY3jR mY3jR = (h7sblt.MY3jR) u080f.eszJ2B0a().get(size3);
            h7sblt.MY3jR mY3jR2 = (h7sblt.MY3jR) u080f2.eszJ2B0a().get(size3);
            PointF pointFEszJ2B0a = mY3jR.eszJ2B0a();
            PointF pointFAXYSYCVY3 = mY3jR.aXYSYCVY();
            PointF pointFELbhX59K = mY3jR.eLbhX59K();
            PointF pointFEszJ2B0a2 = mY3jR2.eszJ2B0a();
            PointF pointFAXYSYCVY4 = mY3jR2.aXYSYCVY();
            PointF pointFELbhX59K2 = mY3jR2.eLbhX59K();
            ((h7sblt.MY3jR) this.eszJ2B0a.get(size3)).zDWsfFRp(j05nfv3.Lx1jI.rjljd6i(pointFEszJ2B0a.x, pointFEszJ2B0a2.x, f10), j05nfv3.Lx1jI.rjljd6i(pointFEszJ2B0a.y, pointFEszJ2B0a2.y, f10));
            ((h7sblt.MY3jR) this.eszJ2B0a.get(size3)).ivfTYNl(j05nfv3.Lx1jI.rjljd6i(pointFAXYSYCVY3.x, pointFAXYSYCVY4.x, f10), j05nfv3.Lx1jI.rjljd6i(pointFAXYSYCVY3.y, pointFAXYSYCVY4.y, f10));
            ((h7sblt.MY3jR) this.eszJ2B0a.get(size3)).osx7Pl0E(j05nfv3.Lx1jI.rjljd6i(pointFELbhX59K.x, pointFELbhX59K2.x, f10), j05nfv3.Lx1jI.rjljd6i(pointFELbhX59K.y, pointFELbhX59K2.y, f10));
        }
    }

    public List eszJ2B0a() {
        return this.eszJ2B0a;
    }

    public void ivfTYNl(boolean z10) {
        this.eLbhX59K = z10;
    }

    public void osx7Pl0E(float f10, float f11) {
        if (this.aXYSYCVY == null) {
            this.aXYSYCVY = new PointF();
        }
        this.aXYSYCVY.set(f10, f11);
    }

    public String toString() {
        return "ShapeData{numCurves=" + this.eszJ2B0a.size() + "closed=" + this.eLbhX59K + '}';
    }

    public boolean zDWsfFRp() {
        return this.eLbhX59K;
    }

    public U080F() {
        this.eszJ2B0a = new ArrayList();
    }
}
