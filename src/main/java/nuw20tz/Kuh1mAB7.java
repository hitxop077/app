package nuw20tz;

import android.graphics.Matrix;
import android.graphics.Rect;
import android.graphics.RectF;
import android.media.ImageWriter;
import androidx.camera.core.ImageProcessingUtil;
import java.nio.ByteBuffer;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public abstract class Kuh1mAB7 implements androidx.camera.core.impl.IGmZk.MY3jR {
    public volatile int aXYSYCVY;
    public Executor dUI84;
    public volatile int eLbhX59K;
    public CWlPQz9u.MY3jR eszJ2B0a;
    public volatile boolean ivfTYNl;
    public ByteBuffer jAM6dcNA;
    public ByteBuffer mTWLV;
    public androidx.camera.core.XbU7b oZ7qYn;
    public volatile boolean osx7Pl0E;
    public ByteBuffer rJCQt16;
    public ImageWriter rjljd6i;
    public ByteBuffer rtsRj;
    public ByteBuffer uYRSwDm;
    public ByteBuffer yxejkub;
    public volatile int zDWsfFRp = 1;
    public Rect zPJpxWz = new Rect();
    public Rect qLLw0g = new Rect();
    public Matrix q1ORKN = new Matrix();
    public Matrix uTIfLNK0 = new Matrix();
    public final Object oyaOvpOs = new Object();
    public boolean n84TFkA9 = true;

    public static /* synthetic */ void aXYSYCVY(Kuh1mAB7 kuh1mAB7, androidx.camera.core.LNd998w lNd998w, Matrix matrix, androidx.camera.core.LNd998w lNd998w2, Rect rect, CWlPQz9u.MY3jR mY3jR, androidx.concurrent.futures.RFQ3AA8.MY3jR mY3jR2) {
        if (!kuh1mAB7.n84TFkA9) {
            mY3jR2.osx7Pl0E(new p4g65ppv.VVpVRy("ImageAnalysis is detached"));
            return;
        }
        FtzTzIH2 ftzTzIH2 = new FtzTzIH2(lNd998w2, VaiTyLF.osx7Pl0E(lNd998w.nCkWf().aXYSYCVY(), lNd998w.nCkWf().eszJ2B0a(), kuh1mAB7.ivfTYNl ? 0 : kuh1mAB7.aXYSYCVY, matrix, lNd998w.nCkWf().eLbhX59K()));
        if (!rect.isEmpty()) {
            ftzTzIH2.mO2eijT(rect);
        }
        mY3jR.zDWsfFRp(ftzTzIH2);
        mY3jR2.eLbhX59K(null);
    }

    public static /* synthetic */ Object eLbhX59K(final Kuh1mAB7 kuh1mAB7, Executor executor, final androidx.camera.core.LNd998w lNd998w, final Matrix matrix, final androidx.camera.core.LNd998w lNd998w2, final Rect rect, final CWlPQz9u.MY3jR mY3jR, final androidx.concurrent.futures.RFQ3AA8.MY3jR mY3jR2) {
        kuh1mAB7.getClass();
        executor.execute(new Runnable() { // from class: nuw20tz.FsJiNjAN
            @Override // java.lang.Runnable
            public final void run() {
                Kuh1mAB7.aXYSYCVY(this.njNibPNp, lNd998w, matrix, lNd998w2, rect, mY3jR, mY3jR2);
            }
        });
        return "analyzeImage";
    }

    public static androidx.camera.core.XbU7b oZ7qYn(int i10, int i11, int i12, int i13, int i14) {
        boolean z10 = i12 == 90 || i12 == 270;
        int i15 = z10 ? i11 : i10;
        if (!z10) {
            i10 = i11;
        }
        return new androidx.camera.core.XbU7b(PNhZ1c.eszJ2B0a(i15, i10, i13, i14));
    }

    public static Rect qLLw0g(Rect rect, Matrix matrix) {
        RectF rectF = new RectF(rect);
        matrix.mapRect(rectF);
        Rect rect2 = new Rect();
        rectF.round(rect2);
        return rect2;
    }

    public static Matrix zPJpxWz(int i10, int i11, int i12, int i13, int i14) {
        Matrix matrix = new Matrix();
        if (i14 > 0) {
            matrix.setRectToRect(new RectF(0.0f, 0.0f, i10, i11), irvr1b.RkdvoZ.eszJ2B0a, Matrix.ScaleToFit.FILL);
            matrix.postRotate(i14);
            matrix.postConcat(irvr1b.RkdvoZ.eLbhX59K(new RectF(0.0f, 0.0f, i12, i13)));
        }
        return matrix;
    }

    public void bsO5Vo(Rect rect) {
        synchronized (this.oyaOvpOs) {
            this.zPJpxWz = rect;
            this.qLLw0g = new Rect(this.zPJpxWz);
        }
    }

    public final void dUI84(androidx.camera.core.LNd998w lNd998w) {
        if (this.zDWsfFRp != 1 && this.zDWsfFRp != 3) {
            if (this.zDWsfFRp == 2 && this.uYRSwDm == null) {
                this.uYRSwDm = ByteBuffer.allocateDirect(lNd998w.getWidth() * lNd998w.getHeight() * 4);
                return;
            }
            return;
        }
        if (this.yxejkub == null) {
            this.yxejkub = ByteBuffer.allocateDirect(lNd998w.getWidth() * lNd998w.getHeight());
        }
        this.yxejkub.position(0);
        if (this.mTWLV == null) {
            this.mTWLV = ByteBuffer.allocateDirect((lNd998w.getWidth() * lNd998w.getHeight()) / 4);
        }
        this.mTWLV.position(0);
        if (this.rJCQt16 == null) {
            this.rJCQt16 = ByteBuffer.allocateDirect((lNd998w.getWidth() * lNd998w.getHeight()) / 4);
        }
        this.rJCQt16.position(0);
        if (this.zDWsfFRp == 3) {
            if (this.jAM6dcNA == null) {
                this.jAM6dcNA = ByteBuffer.allocateDirect(lNd998w.getWidth() * lNd998w.getHeight());
            }
            this.jAM6dcNA.position(0);
            if (this.rtsRj == null) {
                this.rtsRj = ByteBuffer.allocateDirect((lNd998w.getWidth() * lNd998w.getHeight()) / 2);
            }
            this.rtsRj.position(0);
        }
    }

    @Override // androidx.camera.core.impl.IGmZk.MY3jR
    public void eszJ2B0a(androidx.camera.core.impl.IGmZk iGmZk) {
        try {
            androidx.camera.core.LNd998w lNd998wZDWsfFRp = zDWsfFRp(iGmZk);
            if (lNd998wZDWsfFRp != null) {
                q1ORKN(lNd998wZDWsfFRp);
            }
        } catch (IllegalStateException e10) {
            BcXKTU.zDWsfFRp("ImageAnalysisAnalyzer", "Failed to acquire image.", e10);
        }
    }

    public kh5243.N1vNRFSd ivfTYNl(final androidx.camera.core.LNd998w lNd998w) throws Throwable {
        Object obj;
        final Executor executor;
        final CWlPQz9u.MY3jR mY3jR;
        boolean z10;
        androidx.camera.core.XbU7b xbU7b;
        ImageWriter imageWriter;
        ByteBuffer byteBuffer;
        ByteBuffer byteBuffer2;
        ByteBuffer byteBuffer3;
        ByteBuffer byteBuffer4;
        ByteBuffer byteBuffer5;
        ByteBuffer byteBuffer6;
        androidx.camera.core.LNd998w lNd998wYxejkub;
        androidx.camera.core.LNd998w lNd998w2;
        int i10 = this.ivfTYNl ? this.aXYSYCVY : 0;
        Object obj2 = this.oyaOvpOs;
        synchronized (obj2) {
            try {
                try {
                    executor = this.dUI84;
                    mY3jR = this.eszJ2B0a;
                    z10 = this.ivfTYNl && i10 != this.eLbhX59K;
                    if (z10) {
                        uYRSwDm(lNd998w, i10);
                    }
                    if (this.ivfTYNl || this.zDWsfFRp == 3) {
                        dUI84(lNd998w);
                    }
                    try {
                        xbU7b = this.oZ7qYn;
                        try {
                            imageWriter = this.rjljd6i;
                            byteBuffer = this.uYRSwDm;
                            byteBuffer2 = this.yxejkub;
                            byteBuffer3 = this.mTWLV;
                            byteBuffer4 = this.rJCQt16;
                            byteBuffer5 = this.jAM6dcNA;
                            byteBuffer6 = this.rtsRj;
                        } catch (Throwable th2) {
                            th = th2;
                            obj = obj2;
                            throw th;
                        }
                    } catch (Throwable th3) {
                        th = th3;
                        obj = obj2;
                    }
                } catch (Throwable th4) {
                    th = th4;
                    obj = obj2;
                }
            } catch (Throwable th5) {
                th = th5;
            }
        }
        if (mY3jR == null || executor == null || !this.n84TFkA9) {
            return z4yzqcs.SFMiYa.uYRSwDm(new p4g65ppv.VVpVRy("No analyzer or executor currently set."));
        }
        if (xbU7b != null) {
            if (this.zDWsfFRp == 2) {
                lNd998wYxejkub = ImageProcessingUtil.dUI84(lNd998w, xbU7b, byteBuffer, i10, this.osx7Pl0E);
            } else {
                if (this.zDWsfFRp == 1) {
                    if (this.osx7Pl0E) {
                        ImageProcessingUtil.eLbhX59K(lNd998w);
                    }
                    if (imageWriter != null && byteBuffer2 != null && byteBuffer3 != null && byteBuffer4 != null) {
                        lNd998wYxejkub = ImageProcessingUtil.uYRSwDm(lNd998w, xbU7b, imageWriter, byteBuffer2, byteBuffer3, byteBuffer4, i10);
                    }
                }
                lNd998w2 = null;
            }
            lNd998w2 = lNd998wYxejkub;
        } else {
            if (this.zDWsfFRp == 3) {
                if (this.osx7Pl0E) {
                    ImageProcessingUtil.eLbhX59K(lNd998w);
                }
                if (byteBuffer2 != null && byteBuffer3 != null && byteBuffer4 != null && byteBuffer5 != null && byteBuffer6 != null) {
                    lNd998wYxejkub = ImageProcessingUtil.yxejkub(lNd998w, byteBuffer2, byteBuffer3, byteBuffer4, byteBuffer5, byteBuffer6, i10);
                    lNd998w2 = lNd998wYxejkub;
                }
            }
            lNd998w2 = null;
        }
        boolean z11 = lNd998w2 == null;
        final androidx.camera.core.LNd998w lNd998w3 = z11 ? lNd998w : lNd998w2;
        final Rect rect = new Rect();
        final Matrix matrix = new Matrix();
        synchronized (this.oyaOvpOs) {
            if (z10 && !z11) {
                try {
                    uTIfLNK0(lNd998w.getWidth(), lNd998w.getHeight(), lNd998w3.getWidth(), lNd998w3.getHeight());
                } catch (Throwable th6) {
                    throw th6;
                }
            }
            this.eLbhX59K = i10;
            rect.set(this.qLLw0g);
            matrix.set(this.uTIfLNK0);
        }
        return androidx.concurrent.futures.RFQ3AA8.eszJ2B0a(new androidx.concurrent.futures.RFQ3AA8.InterfaceC0564RFQ3AA8() { // from class: nuw20tz.BgOcqi
            @Override // androidx.concurrent.futures.RFQ3AA8.InterfaceC0564RFQ3AA8
            public final Object eszJ2B0a(androidx.concurrent.futures.RFQ3AA8.MY3jR mY3jR2) {
                return Kuh1mAB7.eLbhX59K(this.eszJ2B0a, executor, lNd998w, matrix, lNd998w3, rect, mY3jR, mY3jR2);
            }
        });
    }

    public void jAM6dcNA(boolean z10) {
        this.ivfTYNl = z10;
    }

    public void mTWLV(boolean z10) {
        this.osx7Pl0E = z10;
    }

    public void n84TFkA9(Matrix matrix) {
        synchronized (this.oyaOvpOs) {
            this.q1ORKN = matrix;
            this.uTIfLNK0 = new Matrix(this.q1ORKN);
        }
    }

    public abstract void osx7Pl0E();

    public void oyaOvpOs(int i10) {
        this.aXYSYCVY = i10;
    }

    public abstract void q1ORKN(androidx.camera.core.LNd998w lNd998w);

    public void rJCQt16(int i10) {
        this.zDWsfFRp = i10;
    }

    public void rjljd6i() {
        this.n84TFkA9 = false;
        osx7Pl0E();
    }

    public void rtsRj(androidx.camera.core.XbU7b xbU7b) {
        synchronized (this.oyaOvpOs) {
            this.oZ7qYn = xbU7b;
        }
    }

    public final void uTIfLNK0(int i10, int i11, int i12, int i13) {
        Matrix matrixZPJpxWz = zPJpxWz(i10, i11, i12, i13, this.aXYSYCVY);
        this.qLLw0g = qLLw0g(this.zPJpxWz, matrixZPJpxWz);
        this.uTIfLNK0.setConcat(this.q1ORKN, matrixZPJpxWz);
    }

    public final void uYRSwDm(androidx.camera.core.LNd998w lNd998w, int i10) {
        androidx.camera.core.XbU7b xbU7b = this.oZ7qYn;
        if (xbU7b == null) {
            return;
        }
        xbU7b.zPJpxWz();
        this.oZ7qYn = oZ7qYn(lNd998w.getWidth(), lNd998w.getHeight(), i10, this.oZ7qYn.eszJ2B0a(), this.oZ7qYn.aXYSYCVY());
        if (this.zDWsfFRp == 1) {
            ImageWriter imageWriter = this.rjljd6i;
            if (imageWriter != null) {
                t1b23036.MY3jR.eszJ2B0a(imageWriter);
            }
            this.rjljd6i = t1b23036.MY3jR.eLbhX59K(this.oZ7qYn.getSurface(), this.oZ7qYn.aXYSYCVY());
        }
    }

    public void yxejkub(Executor executor, CWlPQz9u.MY3jR mY3jR) {
        if (mY3jR == null) {
            osx7Pl0E();
        }
        synchronized (this.oyaOvpOs) {
            this.eszJ2B0a = mY3jR;
            this.dUI84 = executor;
        }
    }

    public abstract androidx.camera.core.LNd998w zDWsfFRp(androidx.camera.core.impl.IGmZk iGmZk);
}
