package nhyo99;

import android.graphics.Bitmap;
import android.graphics.Matrix;
import android.graphics.Rect;
import android.util.Size;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public abstract class RkdvoZ {
    public static RkdvoZ q1ORKN(androidx.camera.core.LNd998w lNd998w, irvr1b.XbU7b xbU7b, Size size, Rect rect, int i10, Matrix matrix, androidx.camera.core.impl.PGzD6265 pGzD6265) {
        if (jo3h9.AAnYcst.rjljd6i(lNd998w.getFormat())) {
            wodoxfe.HicDZW.oZ7qYn(xbU7b, "JPEG image must have Exif.");
        }
        return new AAnYcst(lNd998w, xbU7b, lNd998w.getFormat(), size, rect, i10, matrix, pGzD6265);
    }

    public static RkdvoZ qLLw0g(androidx.camera.core.LNd998w lNd998w, irvr1b.XbU7b xbU7b, Rect rect, int i10, Matrix matrix, androidx.camera.core.impl.PGzD6265 pGzD6265) {
        return q1ORKN(lNd998w, xbU7b, new Size(lNd998w.getWidth(), lNd998w.getHeight()), rect, i10, matrix, pGzD6265);
    }

    public static RkdvoZ uTIfLNK0(byte[] bArr, irvr1b.XbU7b xbU7b, int i10, Size size, Rect rect, int i11, Matrix matrix, androidx.camera.core.impl.PGzD6265 pGzD6265) {
        return new AAnYcst(bArr, xbU7b, i10, size, rect, i11, matrix, pGzD6265);
    }

    public static RkdvoZ zPJpxWz(Bitmap bitmap, irvr1b.XbU7b xbU7b, Rect rect, int i10, Matrix matrix, androidx.camera.core.impl.PGzD6265 pGzD6265) {
        return new AAnYcst(bitmap, xbU7b, 42, new Size(bitmap.getWidth(), bitmap.getHeight()), rect, i10, matrix, pGzD6265);
    }

    public abstract Rect aXYSYCVY();

    public abstract Matrix dUI84();

    public abstract Object eLbhX59K();

    public abstract androidx.camera.core.impl.PGzD6265 eszJ2B0a();

    public abstract int ivfTYNl();

    public abstract Size oZ7qYn();

    public abstract int osx7Pl0E();

    public boolean rjljd6i() {
        return irvr1b.RkdvoZ.oZ7qYn(aXYSYCVY(), oZ7qYn());
    }

    public abstract irvr1b.XbU7b zDWsfFRp();
}
