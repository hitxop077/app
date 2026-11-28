package androidx.camera.view;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.util.Size;
import android.view.Display;
import android.view.TextureView;
import android.view.View;
import nuw20tz.BcXKTU;
import nuw20tz.Wl27nX2;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class JmXmcSi {
    public static final PreviewView.N1vNRFSd rjljd6i = PreviewView.N1vNRFSd.FILL_CENTER;
    public Rect aXYSYCVY;
    public boolean dUI84;
    public int eLbhX59K;
    public Size eszJ2B0a;
    public int ivfTYNl;
    public PreviewView.N1vNRFSd oZ7qYn = rjljd6i;
    public boolean osx7Pl0E;
    public Matrix zDWsfFRp;

    /* JADX INFO: compiled from: Obfuscated */
    public static /* synthetic */ class MY3jR {
        public static final /* synthetic */ int[] eszJ2B0a;

        static {
            int[] iArr = new int[PreviewView.N1vNRFSd.values().length];
            eszJ2B0a = iArr;
            try {
                iArr[PreviewView.N1vNRFSd.FIT_CENTER.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                eszJ2B0a[PreviewView.N1vNRFSd.FILL_CENTER.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                eszJ2B0a[PreviewView.N1vNRFSd.FIT_END.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                eszJ2B0a[PreviewView.N1vNRFSd.FILL_END.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                eszJ2B0a[PreviewView.N1vNRFSd.FIT_START.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                eszJ2B0a[PreviewView.N1vNRFSd.FILL_START.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
        }
    }

    public static RectF aXYSYCVY(RectF rectF, float f10) {
        float f11 = f10 + f10;
        return new RectF(f11 - rectF.right, rectF.top, f11 - rectF.left, rectF.bottom);
    }

    public static void mTWLV(Matrix matrix, RectF rectF, RectF rectF2, PreviewView.N1vNRFSd n1vNRFSd) {
        Matrix.ScaleToFit scaleToFit;
        switch (MY3jR.eszJ2B0a[n1vNRFSd.ordinal()]) {
            case 1:
            case 2:
                scaleToFit = Matrix.ScaleToFit.CENTER;
                break;
            case 3:
            case 4:
                scaleToFit = Matrix.ScaleToFit.END;
                break;
            case 5:
            case 6:
                scaleToFit = Matrix.ScaleToFit.START;
                break;
            default:
                BcXKTU.eLbhX59K("PreviewTransform", "Unexpected crop rect: " + n1vNRFSd);
                scaleToFit = Matrix.ScaleToFit.FILL;
                break;
        }
        if (n1vNRFSd == PreviewView.N1vNRFSd.FIT_CENTER || n1vNRFSd == PreviewView.N1vNRFSd.FIT_START || n1vNRFSd == PreviewView.N1vNRFSd.FIT_END) {
            matrix.setRectToRect(rectF, rectF2, scaleToFit);
        } else {
            matrix.setRectToRect(rectF2, rectF, scaleToFit);
            matrix.invert(matrix);
        }
    }

    public PreviewView.N1vNRFSd dUI84() {
        return this.oZ7qYn;
    }

    public Matrix eLbhX59K(Size size, int i10, Rect rect) {
        if (!uTIfLNK0()) {
            return null;
        }
        Matrix matrix = new Matrix();
        oZ7qYn(size, i10).invert(matrix);
        Matrix matrix2 = new Matrix();
        matrix2.setRectToRect(new RectF(0.0f, 0.0f, rect.width(), rect.height()), new RectF(0.0f, 0.0f, 1.0f, 1.0f), Matrix.ScaleToFit.FILL);
        matrix.postConcat(matrix2);
        return matrix;
    }

    public Bitmap eszJ2B0a(Bitmap bitmap, Size size, int i10) {
        if (!uTIfLNK0()) {
            return bitmap;
        }
        Matrix matrixQLLw0g = qLLw0g();
        RectF rectFQ1ORKN = q1ORKN(size, i10);
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(size.getWidth(), size.getHeight(), bitmap.getConfig());
        Canvas canvas = new Canvas(bitmapCreateBitmap);
        Matrix matrix = new Matrix();
        matrix.postConcat(matrixQLLw0g);
        matrix.postScale(rectFQ1ORKN.width() / this.eszJ2B0a.getWidth(), rectFQ1ORKN.height() / this.eszJ2B0a.getHeight());
        matrix.postTranslate(rectFQ1ORKN.left, rectFQ1ORKN.top);
        canvas.drawBitmap(bitmap, matrix, new Paint(7));
        return bitmapCreateBitmap;
    }

    public final int ivfTYNl() {
        return !this.dUI84 ? this.eLbhX59K : -irvr1b.RFQ3AA8.aXYSYCVY(this.ivfTYNl);
    }

    public void jAM6dcNA(Wl27nX2.GU39Hcg gU39Hcg, Size size, boolean z10) {
        BcXKTU.eszJ2B0a("PreviewTransform", "Transformation info set: " + gU39Hcg + " " + size + " " + z10);
        this.aXYSYCVY = gU39Hcg.eszJ2B0a();
        this.eLbhX59K = gU39Hcg.aXYSYCVY();
        this.ivfTYNl = gU39Hcg.zDWsfFRp();
        this.eszJ2B0a = size;
        this.osx7Pl0E = z10;
        this.dUI84 = gU39Hcg.ivfTYNl();
        this.zDWsfFRp = gU39Hcg.eLbhX59K();
    }

    public Matrix oZ7qYn(Size size, int i10) {
        if (!uTIfLNK0()) {
            return null;
        }
        Matrix matrix = new Matrix(this.zDWsfFRp);
        matrix.postConcat(zPJpxWz(size, i10));
        return matrix;
    }

    public final Size osx7Pl0E() {
        return irvr1b.RkdvoZ.rjljd6i(this.eLbhX59K) ? new Size(this.aXYSYCVY.height(), this.aXYSYCVY.width()) : new Size(this.aXYSYCVY.width(), this.aXYSYCVY.height());
    }

    public final RectF q1ORKN(Size size, int i10) {
        wodoxfe.HicDZW.rjljd6i(uTIfLNK0());
        Matrix matrixZPJpxWz = zPJpxWz(size, i10);
        RectF rectF = new RectF(0.0f, 0.0f, this.eszJ2B0a.getWidth(), this.eszJ2B0a.getHeight());
        matrixZPJpxWz.mapRect(rectF);
        return rectF;
    }

    public Matrix qLLw0g() {
        wodoxfe.HicDZW.rjljd6i(uTIfLNK0());
        RectF rectF = new RectF(0.0f, 0.0f, this.eszJ2B0a.getWidth(), this.eszJ2B0a.getHeight());
        return irvr1b.RkdvoZ.zDWsfFRp(rectF, rectF, ivfTYNl());
    }

    public void rJCQt16(PreviewView.N1vNRFSd n1vNRFSd) {
        this.oZ7qYn = n1vNRFSd;
    }

    public Rect rjljd6i() {
        return this.aXYSYCVY;
    }

    public void rtsRj(Size size, int i10, View view) {
        if (size.getHeight() == 0 || size.getWidth() == 0) {
            BcXKTU.q1ORKN("PreviewTransform", "Transform not applied due to PreviewView size: " + size);
            return;
        }
        if (uTIfLNK0()) {
            if (view instanceof TextureView) {
                ((TextureView) view).setTransform(qLLw0g());
            } else {
                Display display = view.getDisplay();
                boolean z10 = false;
                boolean z11 = (!this.dUI84 || display == null || display.getRotation() == this.ivfTYNl) ? false : true;
                if (!this.dUI84 && ivfTYNl() != 0) {
                    z10 = true;
                }
                if (z11 || z10) {
                    BcXKTU.eLbhX59K("PreviewTransform", "Custom rotation not supported with SurfaceView/PERFORMANCE mode.");
                }
            }
            RectF rectFQ1ORKN = q1ORKN(size, i10);
            view.setPivotX(0.0f);
            view.setPivotY(0.0f);
            view.setScaleX(rectFQ1ORKN.width() / this.eszJ2B0a.getWidth());
            view.setScaleY(rectFQ1ORKN.height() / this.eszJ2B0a.getHeight());
            view.setTranslationX(rectFQ1ORKN.left - view.getLeft());
            view.setTranslationY(rectFQ1ORKN.top - view.getTop());
        }
    }

    public final boolean uTIfLNK0() {
        return (this.aXYSYCVY == null || this.eszJ2B0a == null || !(!this.dUI84 || this.ivfTYNl != -1)) ? false : true;
    }

    public boolean uYRSwDm(Size size) {
        return irvr1b.RkdvoZ.qLLw0g(size, true, osx7Pl0E(), false);
    }

    public void yxejkub(int i10, int i11) {
        if (this.dUI84) {
            this.eLbhX59K = i10;
            this.ivfTYNl = i11;
        }
    }

    public RectF zDWsfFRp(Size size, int i10) {
        RectF rectF = new RectF(0.0f, 0.0f, size.getWidth(), size.getHeight());
        Size sizeOsx7Pl0E = osx7Pl0E();
        RectF rectF2 = new RectF(0.0f, 0.0f, sizeOsx7Pl0E.getWidth(), sizeOsx7Pl0E.getHeight());
        Matrix matrix = new Matrix();
        mTWLV(matrix, rectF2, rectF, this.oZ7qYn);
        matrix.mapRect(rectF2);
        return i10 == 1 ? aXYSYCVY(rectF2, size.getWidth() / 2.0f) : rectF2;
    }

    public Matrix zPJpxWz(Size size, int i10) {
        wodoxfe.HicDZW.rjljd6i(uTIfLNK0());
        Matrix matrixZDWsfFRp = irvr1b.RkdvoZ.zDWsfFRp(new RectF(this.aXYSYCVY), uYRSwDm(size) ? new RectF(0.0f, 0.0f, size.getWidth(), size.getHeight()) : zDWsfFRp(size, i10), this.eLbhX59K);
        if (this.osx7Pl0E && this.dUI84) {
            if (irvr1b.RkdvoZ.rjljd6i(this.eLbhX59K)) {
                matrixZDWsfFRp.preScale(1.0f, -1.0f, this.aXYSYCVY.centerX(), this.aXYSYCVY.centerY());
                return matrixZDWsfFRp;
            }
            matrixZDWsfFRp.preScale(-1.0f, 1.0f, this.aXYSYCVY.centerX(), this.aXYSYCVY.centerY());
        }
        return matrixZDWsfFRp;
    }
}
