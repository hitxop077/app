package bi7w9jc;

import android.graphics.Matrix;
import android.graphics.RectF;
import androidx.camera.core.LNd998w;
import irvr1b.RkdvoZ;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class AAnYcst {
    public boolean aXYSYCVY;
    public boolean eszJ2B0a;

    public static RectF eLbhX59K(RectF rectF, int i10) {
        return RkdvoZ.rjljd6i(i10) ? new RectF(0.0f, 0.0f, rectF.height(), rectF.width()) : new RectF(0.0f, 0.0f, rectF.width(), rectF.height());
    }

    public RFQ3AA8 aXYSYCVY(LNd998w lNd998w) {
        int iZDWsfFRp = zDWsfFRp(lNd998w);
        RectF rectFEszJ2B0a = eszJ2B0a(lNd998w);
        Matrix matrixZDWsfFRp = RkdvoZ.zDWsfFRp(rectFEszJ2B0a, eLbhX59K(rectFEszJ2B0a, iZDWsfFRp), iZDWsfFRp);
        matrixZDWsfFRp.preConcat(RkdvoZ.aXYSYCVY(lNd998w.rJZoEBN()));
        return new RFQ3AA8(matrixZDWsfFRp, RkdvoZ.uTIfLNK0(lNd998w.rJZoEBN()));
    }

    public final RectF eszJ2B0a(LNd998w lNd998w) {
        return this.eszJ2B0a ? new RectF(lNd998w.rJZoEBN()) : new RectF(0.0f, 0.0f, lNd998w.getWidth(), lNd998w.getHeight());
    }

    public final int zDWsfFRp(LNd998w lNd998w) {
        if (this.aXYSYCVY) {
            return lNd998w.nCkWf().ivfTYNl();
        }
        return 0;
    }
}
