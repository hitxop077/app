package l0cqwz;

import android.graphics.Bitmap;
import androidx.camera.core.ImageProcessingUtil;
import java.nio.ByteBuffer;
import nuw20tz.PNhZ1c;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public class RkdvoZ implements nhyo99.LksRT6 {
    @Override // nhyo99.LksRT6
    /* JADX INFO: renamed from: eszJ2B0a, reason: merged with bridge method [inline-methods] */
    public Bitmap apply(nhyo99.RkdvoZ rkdvoZ) throws Throwable {
        androidx.camera.core.XbU7b xbU7b;
        Bitmap bitmapQ1ORKN;
        androidx.camera.core.XbU7b xbU7b2 = null;
        try {
            try {
                int iIvfTYNl = rkdvoZ.ivfTYNl();
                if (iIvfTYNl == 35) {
                    androidx.camera.core.LNd998w lNd998w = (androidx.camera.core.LNd998w) rkdvoZ.eLbhX59K();
                    boolean z10 = rkdvoZ.osx7Pl0E() % 180 != 0;
                    xbU7b = new androidx.camera.core.XbU7b(PNhZ1c.eszJ2B0a(z10 ? lNd998w.getHeight() : lNd998w.getWidth(), z10 ? lNd998w.getWidth() : lNd998w.getHeight(), 1, 2));
                    try {
                        androidx.camera.core.LNd998w lNd998wDUI84 = ImageProcessingUtil.dUI84(lNd998w, xbU7b, ByteBuffer.allocateDirect(lNd998w.getWidth() * lNd998w.getHeight() * 4), rkdvoZ.osx7Pl0E(), false);
                        lNd998w.close();
                        if (lNd998wDUI84 == null) {
                            throw new nuw20tz.TPlO3(0, "Can't covert YUV to RGB", null);
                        }
                        bitmapQ1ORKN = jo3h9.AAnYcst.aXYSYCVY(lNd998wDUI84);
                        lNd998wDUI84.close();
                    } catch (UnsupportedOperationException e10) {
                        e = e10;
                        throw new nuw20tz.TPlO3(0, "Can't convert " + (rkdvoZ.ivfTYNl() == 35 ? "YUV" : "JPEG") + " to bitmap", e);
                    } catch (Throwable th2) {
                        th = th2;
                        xbU7b2 = xbU7b;
                        if (xbU7b2 != null) {
                            xbU7b2.close();
                        }
                        throw th;
                    }
                } else {
                    if (iIvfTYNl != 256 && iIvfTYNl != 4101) {
                        throw new IllegalArgumentException("Invalid postview image format : " + rkdvoZ.ivfTYNl());
                    }
                    androidx.camera.core.LNd998w lNd998w2 = (androidx.camera.core.LNd998w) rkdvoZ.eLbhX59K();
                    Bitmap bitmapAXYSYCVY = jo3h9.AAnYcst.aXYSYCVY(lNd998w2);
                    lNd998w2.close();
                    xbU7b = null;
                    bitmapQ1ORKN = jo3h9.AAnYcst.q1ORKN(bitmapAXYSYCVY, rkdvoZ.osx7Pl0E());
                }
                if (xbU7b != null) {
                    xbU7b.close();
                }
                return bitmapQ1ORKN;
            } catch (UnsupportedOperationException e11) {
                e = e11;
            }
        } catch (Throwable th3) {
            th = th3;
        }
    }
}
