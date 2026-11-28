package l0cqwz;

import android.hardware.camera2.CameraCharacteristics;
import android.hardware.camera2.CaptureResult;
import android.hardware.camera2.DngCreator;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public class H8UuVVi implements nhyo99.LksRT6 {
    public DngCreator eszJ2B0a;

    /* JADX INFO: compiled from: Obfuscated */
    public static abstract class MY3jR {
        public static MY3jR zDWsfFRp(androidx.camera.core.LNd998w lNd998w, int i10, nuw20tz.B7egvu.GU39Hcg gU39Hcg) {
            return new RFQ3AA8(lNd998w, i10, gU39Hcg);
        }

        public abstract nuw20tz.B7egvu.GU39Hcg aXYSYCVY();

        public abstract int eLbhX59K();

        public abstract androidx.camera.core.LNd998w eszJ2B0a();
    }

    public H8UuVVi(CameraCharacteristics cameraCharacteristics, CaptureResult captureResult) {
        this(new DngCreator(cameraCharacteristics, captureResult));
    }

    public static int aXYSYCVY(int i10) {
        if (i10 == 0) {
            return 1;
        }
        if (i10 == 90) {
            return 6;
        }
        if (i10 != 180) {
            return i10 != 270 ? 0 : 8;
        }
        return 3;
    }

    public final void eLbhX59K(File file, androidx.camera.core.LNd998w lNd998w, int i10) {
        try {
            try {
                FileOutputStream fileOutputStream = new FileOutputStream(file);
                try {
                    this.eszJ2B0a.setOrientation(aXYSYCVY(i10));
                    this.eszJ2B0a.writeImage(fileOutputStream, lNd998w.sgXstV());
                    fileOutputStream.close();
                    lNd998w.close();
                } catch (Throwable th2) {
                    try {
                        fileOutputStream.close();
                    } catch (Throwable th3) {
                        th2.addSuppressed(th3);
                    }
                    throw th2;
                }
            } catch (IOException e10) {
                throw new nuw20tz.TPlO3(1, "Failed to write to temp file", e10);
            } catch (IllegalArgumentException e11) {
                throw new nuw20tz.TPlO3(1, "Image with an unsupported format was used", e11);
            } catch (IllegalStateException e12) {
                throw new nuw20tz.TPlO3(1, "Not enough metadata information has been set to write a well-formatted DNG file", e12);
            }
        } catch (Throwable th4) {
            lNd998w.close();
            throw th4;
        }
    }

    @Override // nhyo99.LksRT6
    /* JADX INFO: renamed from: eszJ2B0a, reason: merged with bridge method [inline-methods] */
    public nuw20tz.B7egvu.HicDZW apply(MY3jR mY3jR) {
        nuw20tz.B7egvu.GU39Hcg gU39HcgAXYSYCVY = mY3jR.aXYSYCVY();
        File fileIvfTYNl = LksRT6.ivfTYNl(gU39HcgAXYSYCVY);
        eLbhX59K(fileIvfTYNl, mY3jR.eszJ2B0a(), mY3jR.eLbhX59K());
        return new nuw20tz.B7egvu.HicDZW(LksRT6.zPJpxWz(fileIvfTYNl, gU39HcgAXYSYCVY), 32);
    }

    public H8UuVVi(DngCreator dngCreator) {
        this.eszJ2B0a = dngCreator;
    }
}
