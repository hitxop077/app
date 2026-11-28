package l0cqwz;

import android.graphics.Matrix;
import android.graphics.Rect;
import android.graphics.RectF;
import android.util.Size;
import java.io.IOException;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class I1KGSb0S implements nhyo99.LksRT6 {
    public static nhyo99.RkdvoZ aXYSYCVY(Kuh1mAB7 kuh1mAB7, irvr1b.XbU7b xbU7b, androidx.camera.core.LNd998w lNd998w) {
        return nhyo99.RkdvoZ.qLLw0g(lNd998w, xbU7b, kuh1mAB7.aXYSYCVY(), kuh1mAB7.osx7Pl0E(), kuh1mAB7.oZ7qYn(), zDWsfFRp(lNd998w));
    }

    public static Matrix dUI84(Matrix matrix, Matrix matrix2) {
        Matrix matrix3 = new Matrix(matrix);
        matrix3.postConcat(matrix2);
        return matrix3;
    }

    public static nhyo99.RkdvoZ eLbhX59K(Kuh1mAB7 kuh1mAB7, irvr1b.XbU7b xbU7b, androidx.camera.core.LNd998w lNd998w) {
        Size size = new Size(lNd998w.getWidth(), lNd998w.getHeight());
        int iOsx7Pl0E = kuh1mAB7.osx7Pl0E() - xbU7b.rtsRj();
        Size sizeIvfTYNl = ivfTYNl(iOsx7Pl0E, size);
        Matrix matrixZDWsfFRp = irvr1b.RkdvoZ.zDWsfFRp(new RectF(0.0f, 0.0f, size.getWidth(), size.getHeight()), new RectF(0.0f, 0.0f, sizeIvfTYNl.getWidth(), sizeIvfTYNl.getHeight()), iOsx7Pl0E);
        return nhyo99.RkdvoZ.q1ORKN(lNd998w, xbU7b, sizeIvfTYNl, osx7Pl0E(kuh1mAB7.aXYSYCVY(), matrixZDWsfFRp), xbU7b.rtsRj(), dUI84(kuh1mAB7.oZ7qYn(), matrixZDWsfFRp), zDWsfFRp(lNd998w));
    }

    public static Size ivfTYNl(int i10, Size size) {
        return irvr1b.RkdvoZ.rjljd6i(irvr1b.RkdvoZ.bsO5Vo(i10)) ? new Size(size.getHeight(), size.getWidth()) : size;
    }

    public static Rect osx7Pl0E(Rect rect, Matrix matrix) {
        RectF rectF = new RectF(rect);
        matrix.mapRect(rectF);
        rectF.sort();
        Rect rect2 = new Rect();
        rectF.round(rect2);
        return rect2;
    }

    public static androidx.camera.core.impl.PGzD6265 zDWsfFRp(androidx.camera.core.LNd998w lNd998w) {
        return lNd998w.nCkWf() instanceof o6e1e5.RFQ3AA8 ? ((o6e1e5.RFQ3AA8) lNd998w.nCkWf()).osx7Pl0E() : androidx.camera.core.impl.PGzD6265.MY3jR.q1ORKN();
    }

    @Override // nhyo99.LksRT6
    /* JADX INFO: renamed from: eszJ2B0a, reason: merged with bridge method [inline-methods] */
    public nhyo99.RkdvoZ apply(FsJiNjAN.AAnYcst aAnYcst) throws nuw20tz.TPlO3 {
        irvr1b.XbU7b xbU7bZPJpxWz;
        androidx.camera.core.LNd998w lNd998wEszJ2B0a = aAnYcst.eszJ2B0a();
        Kuh1mAB7 kuh1mAB7AXYSYCVY = aAnYcst.aXYSYCVY();
        if (jo3h9.AAnYcst.rjljd6i(lNd998wEszJ2B0a.getFormat())) {
            try {
                xbU7bZPJpxWz = irvr1b.XbU7b.zPJpxWz(lNd998wEszJ2B0a);
                lNd998wEszJ2B0a.pv6OM()[0].zDWsfFRp().rewind();
            } catch (IOException e10) {
                throw new nuw20tz.TPlO3(1, "Failed to extract EXIF data.", e10);
            }
        } else {
            xbU7bZPJpxWz = null;
        }
        if (!AliKj1I.dUI84.aXYSYCVY(lNd998wEszJ2B0a)) {
            return aXYSYCVY(kuh1mAB7AXYSYCVY, xbU7bZPJpxWz, lNd998wEszJ2B0a);
        }
        wodoxfe.HicDZW.oZ7qYn(xbU7bZPJpxWz, "JPEG image must have exif.");
        return eLbhX59K(kuh1mAB7AXYSYCVY, xbU7bZPJpxWz, lNd998wEszJ2B0a);
    }
}
