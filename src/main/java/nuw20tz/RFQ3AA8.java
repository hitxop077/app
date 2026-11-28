package nuw20tz;

import android.media.Image;
import android.media.ImageReader;
import android.view.Surface;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public class RFQ3AA8 implements androidx.camera.core.impl.IGmZk {
    public final Object aXYSYCVY = new Object();
    public boolean eLbhX59K = true;
    public final ImageReader eszJ2B0a;

    public RFQ3AA8(ImageReader imageReader) {
        this.eszJ2B0a = imageReader;
    }

    public static /* synthetic */ void oZ7qYn(RFQ3AA8 rfq3aa8, androidx.camera.core.impl.IGmZk.MY3jR mY3jR) {
        rfq3aa8.getClass();
        mY3jR.eszJ2B0a(rfq3aa8);
    }

    public static /* synthetic */ void osx7Pl0E(final RFQ3AA8 rfq3aa8, Executor executor, final androidx.camera.core.impl.IGmZk.MY3jR mY3jR, ImageReader imageReader) {
        synchronized (rfq3aa8.aXYSYCVY) {
            try {
                if (!rfq3aa8.eLbhX59K) {
                    executor.execute(new Runnable() { // from class: nuw20tz.AAnYcst
                        @Override // java.lang.Runnable
                        public final void run() {
                            RFQ3AA8.oZ7qYn(this.njNibPNp, mY3jR);
                        }
                    });
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // androidx.camera.core.impl.IGmZk
    public int aXYSYCVY() {
        int maxImages;
        synchronized (this.aXYSYCVY) {
            maxImages = this.eszJ2B0a.getMaxImages();
        }
        return maxImages;
    }

    @Override // androidx.camera.core.impl.IGmZk
    public void close() {
        synchronized (this.aXYSYCVY) {
            this.eszJ2B0a.close();
        }
    }

    @Override // androidx.camera.core.impl.IGmZk
    public void dUI84(final androidx.camera.core.impl.IGmZk.MY3jR mY3jR, final Executor executor) {
        synchronized (this.aXYSYCVY) {
            this.eLbhX59K = false;
            this.eszJ2B0a.setOnImageAvailableListener(new ImageReader.OnImageAvailableListener() { // from class: nuw20tz.MY3jR
                @Override // android.media.ImageReader.OnImageAvailableListener
                public final void onImageAvailable(ImageReader imageReader) {
                    RFQ3AA8.osx7Pl0E(this.eszJ2B0a, executor, mY3jR, imageReader);
                }
            }, irvr1b.SFMiYa.eszJ2B0a());
        }
    }

    @Override // androidx.camera.core.impl.IGmZk
    public androidx.camera.core.LNd998w eLbhX59K() {
        Image imageAcquireNextImage;
        synchronized (this.aXYSYCVY) {
            try {
                imageAcquireNextImage = this.eszJ2B0a.acquireNextImage();
            } catch (RuntimeException e10) {
                if (!rjljd6i(e10)) {
                    throw e10;
                }
                imageAcquireNextImage = null;
            }
            if (imageAcquireNextImage == null) {
                return null;
            }
            return new androidx.camera.core.MY3jR(imageAcquireNextImage);
        }
    }

    @Override // androidx.camera.core.impl.IGmZk
    public int eszJ2B0a() {
        int imageFormat;
        synchronized (this.aXYSYCVY) {
            imageFormat = this.eszJ2B0a.getImageFormat();
        }
        return imageFormat;
    }

    @Override // androidx.camera.core.impl.IGmZk
    public int getHeight() {
        int height;
        synchronized (this.aXYSYCVY) {
            height = this.eszJ2B0a.getHeight();
        }
        return height;
    }

    @Override // androidx.camera.core.impl.IGmZk
    public Surface getSurface() {
        Surface surface;
        synchronized (this.aXYSYCVY) {
            surface = this.eszJ2B0a.getSurface();
        }
        return surface;
    }

    @Override // androidx.camera.core.impl.IGmZk
    public int getWidth() {
        int width;
        synchronized (this.aXYSYCVY) {
            width = this.eszJ2B0a.getWidth();
        }
        return width;
    }

    @Override // androidx.camera.core.impl.IGmZk
    public void ivfTYNl() {
        synchronized (this.aXYSYCVY) {
            this.eLbhX59K = true;
            this.eszJ2B0a.setOnImageAvailableListener(null, null);
        }
    }

    public final boolean rjljd6i(RuntimeException runtimeException) {
        return "ImageReaderContext is not initialized".equals(runtimeException.getMessage());
    }

    @Override // androidx.camera.core.impl.IGmZk
    public androidx.camera.core.LNd998w zDWsfFRp() {
        Image imageAcquireLatestImage;
        synchronized (this.aXYSYCVY) {
            try {
                imageAcquireLatestImage = this.eszJ2B0a.acquireLatestImage();
            } catch (RuntimeException e10) {
                if (!rjljd6i(e10)) {
                    throw e10;
                }
                imageAcquireLatestImage = null;
            }
            if (imageAcquireLatestImage == null) {
                return null;
            }
            return new androidx.camera.core.MY3jR(imageAcquireLatestImage);
        }
    }
}
