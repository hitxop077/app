package F0;

import J0.AAnYcst;
import android.graphics.Matrix;
import android.graphics.Point;
import android.graphics.Rect;
import f5zilcb.VVpVRy;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public class MY3jR {
    public final Rect aXYSYCVY;
    public final Point[] eLbhX59K;
    public final G0.MY3jR eszJ2B0a;

    public MY3jR(G0.MY3jR mY3jR, Matrix matrix) {
        this.eszJ2B0a = (G0.MY3jR) VVpVRy.uTIfLNK0(mY3jR);
        Rect rectAXYSYCVY = mY3jR.aXYSYCVY();
        if (rectAXYSYCVY != null && matrix != null) {
            AAnYcst.eLbhX59K(rectAXYSYCVY, matrix);
        }
        this.aXYSYCVY = rectAXYSYCVY;
        Point[] pointArrZDWsfFRp = mY3jR.zDWsfFRp();
        if (pointArrZDWsfFRp != null && matrix != null) {
            AAnYcst.aXYSYCVY(pointArrZDWsfFRp, matrix);
        }
        this.eLbhX59K = pointArrZDWsfFRp;
    }

    public int aXYSYCVY() {
        int format = this.eszJ2B0a.getFormat();
        if (format > 4096 || format == 0) {
            return -1;
        }
        return format;
    }

    public String eLbhX59K() {
        return this.eszJ2B0a.eLbhX59K();
    }

    public Point[] eszJ2B0a() {
        return this.eLbhX59K;
    }

    public int zDWsfFRp() {
        return this.eszJ2B0a.eszJ2B0a();
    }
}
