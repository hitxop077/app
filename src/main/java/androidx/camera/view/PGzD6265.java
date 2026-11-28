package androidx.camera.view;

import android.graphics.Bitmap;
import android.util.Size;
import android.view.View;
import android.widget.FrameLayout;
import java.util.concurrent.Executor;
import nuw20tz.Wl27nX2;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public abstract class PGzD6265 {
    public FrameLayout aXYSYCVY;
    public final JmXmcSi eLbhX59K;
    public Size eszJ2B0a;
    public boolean zDWsfFRp = false;

    /* JADX INFO: compiled from: Obfuscated */
    public interface MY3jR {
        void eszJ2B0a();
    }

    public PGzD6265(FrameLayout frameLayout, JmXmcSi jmXmcSi) {
        this.aXYSYCVY = frameLayout;
        this.eLbhX59K = jmXmcSi;
    }

    public abstract View aXYSYCVY();

    public abstract void dUI84(Wl27nX2 wl27nX2, MY3jR mY3jR);

    public abstract Bitmap eLbhX59K();

    public Bitmap eszJ2B0a() {
        Bitmap bitmapELbhX59K = eLbhX59K();
        if (bitmapELbhX59K == null) {
            return null;
        }
        return this.eLbhX59K.eszJ2B0a(bitmapELbhX59K, new Size(this.aXYSYCVY.getWidth(), this.aXYSYCVY.getHeight()), this.aXYSYCVY.getLayoutDirection());
    }

    public abstract void ivfTYNl();

    public void oZ7qYn() {
        View viewAXYSYCVY = aXYSYCVY();
        if (viewAXYSYCVY == null || !this.zDWsfFRp) {
            return;
        }
        this.eLbhX59K.rtsRj(new Size(this.aXYSYCVY.getWidth(), this.aXYSYCVY.getHeight()), this.aXYSYCVY.getLayoutDirection(), viewAXYSYCVY);
    }

    public void osx7Pl0E() {
        this.zDWsfFRp = true;
        oZ7qYn();
    }

    public abstract void rjljd6i(Executor executor, PreviewView.LNd998w lNd998w);

    public abstract void zDWsfFRp();

    public abstract kh5243.N1vNRFSd zPJpxWz();
}
