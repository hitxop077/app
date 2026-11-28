package t1b23036;

import android.media.Image;
import android.media.ImageWriter;
import android.view.Surface;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public abstract class MY3jR {
    public static Image aXYSYCVY(ImageWriter imageWriter) {
        return LNd998w.zDWsfFRp(imageWriter);
    }

    public static ImageWriter eLbhX59K(Surface surface, int i10) {
        return LNd998w.ivfTYNl(surface, i10);
    }

    public static void eszJ2B0a(ImageWriter imageWriter) {
        LNd998w.eLbhX59K(imageWriter);
    }

    public static void ivfTYNl(ImageWriter imageWriter, ImageWriter.OnImageReleasedListener onImageReleasedListener, Executor executor) {
        LNd998w.dUI84(imageWriter, onImageReleasedListener, executor);
    }

    public static void zDWsfFRp(ImageWriter imageWriter, Image image) {
        LNd998w.osx7Pl0E(imageWriter, image);
    }
}
