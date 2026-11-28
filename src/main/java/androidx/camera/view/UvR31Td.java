package androidx.camera.view;

import android.graphics.Bitmap;
import android.os.Handler;
import android.os.HandlerThread;
import android.util.Size;
import android.view.PixelCopy;
import android.view.Surface;
import android.view.SurfaceHolder;
import android.view.SurfaceView;
import android.view.View;
import android.widget.FrameLayout;
import java.util.Objects;
import java.util.concurrent.Executor;
import java.util.concurrent.Semaphore;
import java.util.concurrent.TimeUnit;
import nuw20tz.BcXKTU;
import nuw20tz.Wl27nX2;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class UvR31Td extends PGzD6265 {
    public SurfaceView ivfTYNl;
    public final AAnYcst osx7Pl0E;

    /* JADX INFO: compiled from: Obfuscated */
    public class AAnYcst implements SurfaceHolder.Callback {
        public Wl27nX2 gmzPK;
        public Size njNibPNp;
        public Wl27nX2 vo5p9AUA;
        public Size xINpNt2d;
        public PGzD6265.MY3jR zYD7SXW6;
        public boolean fdmP9GD = false;
        public boolean vskcqLTQ = false;

        public AAnYcst() {
        }

        public static /* synthetic */ void eszJ2B0a(PGzD6265.MY3jR mY3jR, Wl27nX2.W7Cnq5 w7Cnq5) {
            BcXKTU.eszJ2B0a("SurfaceViewImpl", "Safe to release surface.");
            if (mY3jR != null) {
                mY3jR.eszJ2B0a();
            }
        }

        public final boolean aXYSYCVY() {
            return (this.fdmP9GD || this.vo5p9AUA == null || !Objects.equals(this.njNibPNp, this.xINpNt2d)) ? false : true;
        }

        public final void eLbhX59K() {
            PGzD6265.MY3jR mY3jR;
            if (this.vo5p9AUA != null) {
                BcXKTU.eszJ2B0a("SurfaceViewImpl", "Request canceled: " + this.vo5p9AUA);
                if (!this.vo5p9AUA.mK94T() || (mY3jR = this.zYD7SXW6) == null) {
                    return;
                }
                mY3jR.eszJ2B0a();
            }
        }

        public void ivfTYNl(Wl27nX2 wl27nX2, PGzD6265.MY3jR mY3jR) {
            eLbhX59K();
            if (this.vskcqLTQ) {
                this.vskcqLTQ = false;
                wl27nX2.oyaOvpOs();
                return;
            }
            this.vo5p9AUA = wl27nX2;
            this.zYD7SXW6 = mY3jR;
            Size sizeRJCQt16 = wl27nX2.rJCQt16();
            this.njNibPNp = sizeRJCQt16;
            this.fdmP9GD = false;
            if (osx7Pl0E()) {
                return;
            }
            BcXKTU.eszJ2B0a("SurfaceViewImpl", "Wait for new Surface creation.");
            UvR31Td.this.ivfTYNl.getHolder().setFixedSize(sizeRJCQt16.getWidth(), sizeRJCQt16.getHeight());
        }

        public final boolean osx7Pl0E() {
            Surface surface = UvR31Td.this.ivfTYNl.getHolder().getSurface();
            if (!aXYSYCVY()) {
                return false;
            }
            BcXKTU.eszJ2B0a("SurfaceViewImpl", "Surface set on Preview.");
            final PGzD6265.MY3jR mY3jR = this.zYD7SXW6;
            Wl27nX2 wl27nX2 = this.vo5p9AUA;
            Objects.requireNonNull(wl27nX2);
            wl27nX2.sMxPLer(surface, fc6oya3h.RFQ3AA8.rjljd6i(UvR31Td.this.ivfTYNl.getContext()), new wodoxfe.MY3jR() { // from class: androidx.camera.view.O0DWnU
                @Override // wodoxfe.MY3jR
                public final void accept(Object obj) {
                    UvR31Td.AAnYcst.eszJ2B0a(mY3jR, (Wl27nX2.W7Cnq5) obj);
                }
            });
            this.fdmP9GD = true;
            UvR31Td.this.osx7Pl0E();
            return true;
        }

        @Override // android.view.SurfaceHolder.Callback
        public void surfaceChanged(SurfaceHolder surfaceHolder, int i10, int i11, int i12) {
            BcXKTU.eszJ2B0a("SurfaceViewImpl", "Surface changed. Size: " + i11 + "x" + i12);
            this.xINpNt2d = new Size(i11, i12);
            osx7Pl0E();
        }

        @Override // android.view.SurfaceHolder.Callback
        public void surfaceCreated(SurfaceHolder surfaceHolder) {
            Wl27nX2 wl27nX2;
            BcXKTU.eszJ2B0a("SurfaceViewImpl", "Surface created.");
            if (!this.vskcqLTQ || (wl27nX2 = this.gmzPK) == null) {
                return;
            }
            wl27nX2.oyaOvpOs();
            this.gmzPK = null;
            this.vskcqLTQ = false;
        }

        @Override // android.view.SurfaceHolder.Callback
        public void surfaceDestroyed(SurfaceHolder surfaceHolder) {
            BcXKTU.eszJ2B0a("SurfaceViewImpl", "Surface destroyed.");
            if (this.fdmP9GD) {
                zDWsfFRp();
            } else {
                eLbhX59K();
            }
            this.vskcqLTQ = true;
            Wl27nX2 wl27nX2 = this.vo5p9AUA;
            if (wl27nX2 != null) {
                this.gmzPK = wl27nX2;
            }
            this.fdmP9GD = false;
            this.vo5p9AUA = null;
            this.zYD7SXW6 = null;
            this.xINpNt2d = null;
            this.njNibPNp = null;
        }

        public final void zDWsfFRp() {
            if (this.vo5p9AUA != null) {
                BcXKTU.eszJ2B0a("SurfaceViewImpl", "Surface closed " + this.vo5p9AUA);
                this.vo5p9AUA.uYRSwDm().zDWsfFRp();
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static class MY3jR {
        public static void eszJ2B0a(SurfaceView surfaceView, Bitmap bitmap, PixelCopy.OnPixelCopyFinishedListener onPixelCopyFinishedListener, Handler handler) {
            PixelCopy.request(surfaceView, bitmap, onPixelCopyFinishedListener, handler);
        }
    }

    public UvR31Td(FrameLayout frameLayout, JmXmcSi jmXmcSi) {
        super(frameLayout, jmXmcSi);
        this.osx7Pl0E = new AAnYcst();
    }

    public static /* synthetic */ void q1ORKN(Semaphore semaphore, int i10) {
        if (i10 == 0) {
            BcXKTU.eszJ2B0a("SurfaceViewImpl", "PreviewView.SurfaceViewImplementation.getBitmap() succeeded");
        } else {
            BcXKTU.eLbhX59K("SurfaceViewImpl", "PreviewView.SurfaceViewImplementation.getBitmap() failed with error " + i10);
        }
        semaphore.release();
    }

    public static boolean uYRSwDm(SurfaceView surfaceView, Size size, Wl27nX2 wl27nX2) {
        return surfaceView != null && Objects.equals(size, wl27nX2.rJCQt16());
    }

    @Override // androidx.camera.view.PGzD6265
    public View aXYSYCVY() {
        return this.ivfTYNl;
    }

    @Override // androidx.camera.view.PGzD6265
    public void dUI84(final Wl27nX2 wl27nX2, final PGzD6265.MY3jR mY3jR) {
        if (!uYRSwDm(this.ivfTYNl, this.eszJ2B0a, wl27nX2)) {
            this.eszJ2B0a = wl27nX2.rJCQt16();
            uTIfLNK0();
        }
        if (mY3jR != null) {
            wl27nX2.qLLw0g(fc6oya3h.RFQ3AA8.rjljd6i(this.ivfTYNl.getContext()), new Runnable() { // from class: androidx.camera.view.I1KGSb0S
                @Override // java.lang.Runnable
                public final void run() {
                    mY3jR.eszJ2B0a();
                }
            });
        }
        this.ivfTYNl.post(new Runnable() { // from class: androidx.camera.view.UjGBKKw
            @Override // java.lang.Runnable
            public final void run() {
                this.njNibPNp.osx7Pl0E.ivfTYNl(wl27nX2, mY3jR);
            }
        });
    }

    @Override // androidx.camera.view.PGzD6265
    public Bitmap eLbhX59K() {
        SurfaceView surfaceView = this.ivfTYNl;
        if (surfaceView == null || surfaceView.getHolder().getSurface() == null || !this.ivfTYNl.getHolder().getSurface().isValid()) {
            return null;
        }
        final Semaphore semaphore = new Semaphore(0);
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(this.ivfTYNl.getWidth(), this.ivfTYNl.getHeight(), Bitmap.Config.ARGB_8888);
        HandlerThread handlerThread = new HandlerThread("pixelCopyRequest Thread");
        handlerThread.start();
        MY3jR.eszJ2B0a(this.ivfTYNl, bitmapCreateBitmap, new PixelCopy.OnPixelCopyFinishedListener() { // from class: androidx.camera.view.QChIE25g
            @Override // android.view.PixelCopy.OnPixelCopyFinishedListener
            public final void onPixelCopyFinished(int i10) {
                UvR31Td.q1ORKN(semaphore, i10);
            }
        }, new Handler(handlerThread.getLooper()));
        try {
            if (!semaphore.tryAcquire(1, 100L, TimeUnit.MILLISECONDS)) {
                BcXKTU.eLbhX59K("SurfaceViewImpl", "Timed out while trying to acquire screenshot.");
            }
            return bitmapCreateBitmap;
        } catch (InterruptedException e10) {
            BcXKTU.zDWsfFRp("SurfaceViewImpl", "Interrupted while trying to acquire screenshot.", e10);
            return bitmapCreateBitmap;
        } finally {
            handlerThread.quitSafely();
        }
    }

    @Override // androidx.camera.view.PGzD6265
    public void rjljd6i(Executor executor, PreviewView.LNd998w lNd998w) {
        throw new IllegalArgumentException("SurfaceView doesn't support frame update listener");
    }

    public void uTIfLNK0() {
        wodoxfe.HicDZW.dUI84(this.aXYSYCVY);
        wodoxfe.HicDZW.dUI84(this.eszJ2B0a);
        SurfaceView surfaceView = new SurfaceView(this.aXYSYCVY.getContext());
        this.ivfTYNl = surfaceView;
        surfaceView.setLayoutParams(new FrameLayout.LayoutParams(this.eszJ2B0a.getWidth(), this.eszJ2B0a.getHeight()));
        this.aXYSYCVY.removeAllViews();
        this.aXYSYCVY.addView(this.ivfTYNl);
        this.ivfTYNl.getHolder().addCallback(this.osx7Pl0E);
    }

    @Override // androidx.camera.view.PGzD6265
    public kh5243.N1vNRFSd zPJpxWz() {
        return z4yzqcs.SFMiYa.mTWLV(null);
    }

    @Override // androidx.camera.view.PGzD6265
    public void ivfTYNl() {
    }

    @Override // androidx.camera.view.PGzD6265
    public void zDWsfFRp() {
    }
}
