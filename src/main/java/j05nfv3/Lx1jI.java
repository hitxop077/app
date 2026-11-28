package j05nfv3;

import android.graphics.Path;
import android.graphics.PointF;
import gvghbx0k.U080F;
import java.util.List;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public abstract class Lx1jI {
    public static final PointF eszJ2B0a = new PointF();

    public static float aXYSYCVY(float f10, float f11, float f12) {
        return Math.max(f11, Math.min(f12, f10));
    }

    public static int dUI84(int i10, int i11) {
        return i10 - (i11 * ivfTYNl(i10, i11));
    }

    public static int eLbhX59K(int i10, int i11, int i12) {
        return Math.max(i11, Math.min(i12, i10));
    }

    public static PointF eszJ2B0a(PointF pointF, PointF pointF2) {
        return new PointF(pointF.x + pointF2.x, pointF.y + pointF2.y);
    }

    public static int ivfTYNl(int i10, int i11) {
        int i12 = i10 / i11;
        return (((i10 ^ i11) >= 0) || i10 % i11 == 0) ? i12 : i12 - 1;
    }

    public static void oZ7qYn(U080F u080f, Path path) {
        Path path2;
        path.reset();
        PointF pointFAXYSYCVY = u080f.aXYSYCVY();
        path.moveTo(pointFAXYSYCVY.x, pointFAXYSYCVY.y);
        eszJ2B0a.set(pointFAXYSYCVY.x, pointFAXYSYCVY.y);
        int i10 = 0;
        while (i10 < u080f.eszJ2B0a().size()) {
            h7sblt.MY3jR mY3jR = (h7sblt.MY3jR) u080f.eszJ2B0a().get(i10);
            PointF pointFEszJ2B0a = mY3jR.eszJ2B0a();
            PointF pointFAXYSYCVY2 = mY3jR.aXYSYCVY();
            PointF pointFELbhX59K = mY3jR.eLbhX59K();
            PointF pointF = eszJ2B0a;
            if (pointFEszJ2B0a.equals(pointF) && pointFAXYSYCVY2.equals(pointFELbhX59K)) {
                path.lineTo(pointFELbhX59K.x, pointFELbhX59K.y);
                path2 = path;
            } else {
                path2 = path;
                path2.cubicTo(pointFEszJ2B0a.x, pointFEszJ2B0a.y, pointFAXYSYCVY2.x, pointFAXYSYCVY2.y, pointFELbhX59K.x, pointFELbhX59K.y);
            }
            pointF.set(pointFELbhX59K.x, pointFELbhX59K.y);
            i10++;
            path = path2;
        }
        Path path3 = path;
        if (u080f.zDWsfFRp()) {
            path3.close();
        }
    }

    public static int osx7Pl0E(float f10, float f11) {
        return dUI84((int) f10, (int) f11);
    }

    public static void qLLw0g(h7sblt.N1vNRFSd n1vNRFSd, int i10, List list, h7sblt.N1vNRFSd n1vNRFSd2, f3xyot.Lx1jI lx1jI) {
        if (n1vNRFSd.eLbhX59K(lx1jI.getName(), i10)) {
            list.add(n1vNRFSd2.eszJ2B0a(lx1jI.getName()).rjljd6i(lx1jI));
        }
    }

    public static float rjljd6i(float f10, float f11, float f12) {
        return f10 + (f12 * (f11 - f10));
    }

    public static boolean zDWsfFRp(float f10, float f11, float f12) {
        return f10 >= f11 && f10 <= f12;
    }

    public static int zPJpxWz(int i10, int i11, float f10) {
        return (int) (i10 + (f10 * (i11 - i10)));
    }
}
