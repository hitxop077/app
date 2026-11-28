package l0cqwz;

import android.graphics.Rect;
import android.util.Size;
import androidx.camera.core.impl.DuA2vx;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.util.Objects;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class IMpOqqn implements nhyo99.LksRT6 {
    public final fshvj5bu.LNd998w eszJ2B0a;

    /* JADX INFO: compiled from: Obfuscated */
    public static abstract class MY3jR {
        public static MY3jR eLbhX59K(nhyo99.RkdvoZ rkdvoZ, int i10) {
            return new LNd998w(rkdvoZ, i10);
        }

        public abstract nhyo99.RkdvoZ aXYSYCVY();

        public abstract int eszJ2B0a();
    }

    public IMpOqqn(DuA2vx duA2vx) {
        this.eszJ2B0a = new fshvj5bu.LNd998w(duA2vx);
    }

    public static irvr1b.XbU7b aXYSYCVY(byte[] bArr) throws nuw20tz.TPlO3 {
        try {
            return irvr1b.XbU7b.qLLw0g(new ByteArrayInputStream(bArr));
        } catch (IOException e10) {
            throw new nuw20tz.TPlO3(0, "Failed to extract Exif from YUV-generated JPEG", e10);
        }
    }

    public final nhyo99.RkdvoZ eLbhX59K(MY3jR mY3jR, int i10) {
        nhyo99.RkdvoZ rkdvoZAXYSYCVY = mY3jR.aXYSYCVY();
        byte[] bArrEszJ2B0a = this.eszJ2B0a.eszJ2B0a((androidx.camera.core.LNd998w) rkdvoZAXYSYCVY.eLbhX59K());
        irvr1b.XbU7b xbU7bZDWsfFRp = rkdvoZAXYSYCVY.zDWsfFRp();
        Objects.requireNonNull(xbU7bZDWsfFRp);
        return nhyo99.RkdvoZ.uTIfLNK0(bArrEszJ2B0a, xbU7bZDWsfFRp, i10, rkdvoZAXYSYCVY.oZ7qYn(), rkdvoZAXYSYCVY.aXYSYCVY(), rkdvoZAXYSYCVY.osx7Pl0E(), rkdvoZAXYSYCVY.dUI84(), rkdvoZAXYSYCVY.eszJ2B0a());
    }

    @Override // nhyo99.LksRT6
    /* JADX INFO: renamed from: eszJ2B0a, reason: merged with bridge method [inline-methods] */
    public nhyo99.RkdvoZ apply(MY3jR mY3jR) {
        nhyo99.RkdvoZ rkdvoZZDWsfFRp;
        try {
            int iIvfTYNl = mY3jR.aXYSYCVY().ivfTYNl();
            if (iIvfTYNl != 35) {
                if (iIvfTYNl != 256 && iIvfTYNl != 4101) {
                    throw new IllegalArgumentException("Unexpected format: " + iIvfTYNl);
                }
                rkdvoZZDWsfFRp = eLbhX59K(mY3jR, iIvfTYNl);
            } else {
                rkdvoZZDWsfFRp = zDWsfFRp(mY3jR);
            }
            ((androidx.camera.core.LNd998w) mY3jR.aXYSYCVY().eLbhX59K()).close();
            return rkdvoZZDWsfFRp;
        } catch (Throwable th2) {
            ((androidx.camera.core.LNd998w) mY3jR.aXYSYCVY().eLbhX59K()).close();
            throw th2;
        }
    }

    public final nhyo99.RkdvoZ zDWsfFRp(MY3jR mY3jR) throws nuw20tz.TPlO3 {
        nhyo99.RkdvoZ rkdvoZAXYSYCVY = mY3jR.aXYSYCVY();
        androidx.camera.core.LNd998w lNd998w = (androidx.camera.core.LNd998w) rkdvoZAXYSYCVY.eLbhX59K();
        Rect rectAXYSYCVY = rkdvoZAXYSYCVY.aXYSYCVY();
        try {
            byte[] bArrUTIfLNK0 = jo3h9.AAnYcst.uTIfLNK0(lNd998w, rectAXYSYCVY, mY3jR.eszJ2B0a(), rkdvoZAXYSYCVY.osx7Pl0E());
            return nhyo99.RkdvoZ.uTIfLNK0(bArrUTIfLNK0, aXYSYCVY(bArrUTIfLNK0), 256, new Size(rectAXYSYCVY.width(), rectAXYSYCVY.height()), new Rect(0, 0, rectAXYSYCVY.width(), rectAXYSYCVY.height()), rkdvoZAXYSYCVY.osx7Pl0E(), irvr1b.RkdvoZ.n84TFkA9(rkdvoZAXYSYCVY.dUI84(), rectAXYSYCVY), rkdvoZAXYSYCVY.eszJ2B0a());
        } catch (jo3h9.AAnYcst.MY3jR e10) {
            throw new nuw20tz.TPlO3(1, "Failed to encode the image to JPEG.", e10);
        }
    }
}
