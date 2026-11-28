package t1b23036;

import android.media.Image;
import android.media.ImageWriter;
import android.view.Surface;
import irvr1b.SFMiYa;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public abstract class LNd998w {
    public static void dUI84(ImageWriter imageWriter, final ImageWriter.OnImageReleasedListener onImageReleasedListener, final Executor executor) {
        imageWriter.setOnImageReleasedListener(new ImageWriter.OnImageReleasedListener() { // from class: t1b23036.AAnYcst
            @Override // android.media.ImageWriter.OnImageReleasedListener
            public final void onImageReleased(ImageWriter imageWriter2) {
                executor.execute(new Runnable() { // from class: t1b23036.RFQ3AA8
                    @Override // java.lang.Runnable
                    public final void run() {
                        onImageReleasedListener.onImageReleased(imageWriter2);
                    }
                });
            }
        }, SFMiYa.eszJ2B0a());
    }

    public static void eLbhX59K(ImageWriter imageWriter) {
        imageWriter.close();
    }

    public static ImageWriter ivfTYNl(Surface surface, int i10) {
        return ImageWriter.newInstance(surface, i10);
    }

    public static void osx7Pl0E(ImageWriter imageWriter, Image image) {
        imageWriter.queueInputImage(image);
    }

    public static Image zDWsfFRp(ImageWriter imageWriter) {
        return imageWriter.dequeueInputImage();
    }
}
