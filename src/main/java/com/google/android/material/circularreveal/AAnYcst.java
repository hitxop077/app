package com.google.android.material.circularreveal;

import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.Shader;
import android.graphics.drawable.Drawable;
import android.view.View;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public class AAnYcst {
    public static final int zPJpxWz = 2;
    public final View aXYSYCVY;
    public Drawable dUI84;
    public final Path eLbhX59K;
    public final MY3jR eszJ2B0a;
    public final Paint ivfTYNl;
    public boolean oZ7qYn;
    public RFQ3AA8.N1vNRFSd osx7Pl0E;
    public boolean rjljd6i;
    public final Paint zDWsfFRp;

    /* JADX INFO: compiled from: Obfuscated */
    public interface MY3jR {
        void aXYSYCVY(Canvas canvas);

        boolean eLbhX59K();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public AAnYcst(MY3jR mY3jR) {
        this.eszJ2B0a = mY3jR;
        View view = (View) mY3jR;
        this.aXYSYCVY = view;
        view.setWillNotDraw(false);
        this.eLbhX59K = new Path();
        this.zDWsfFRp = new Paint(7);
        Paint paint = new Paint(1);
        this.ivfTYNl = paint;
        paint.setColor(0);
    }

    public void aXYSYCVY() {
        if (zPJpxWz == 0) {
            this.rjljd6i = false;
            this.aXYSYCVY.destroyDrawingCache();
            this.zDWsfFRp.setShader(null);
            this.aXYSYCVY.invalidate();
        }
    }

    public final float dUI84(RFQ3AA8.N1vNRFSd n1vNRFSd) {
        return xthhf.MY3jR.aXYSYCVY(n1vNRFSd.eszJ2B0a, n1vNRFSd.aXYSYCVY, 0.0f, 0.0f, this.aXYSYCVY.getWidth(), this.aXYSYCVY.getHeight());
    }

    public void eLbhX59K(Canvas canvas) {
        Canvas canvas2;
        if (uYRSwDm()) {
            int i10 = zPJpxWz;
            if (i10 == 0) {
                canvas2 = canvas;
                RFQ3AA8.N1vNRFSd n1vNRFSd = this.osx7Pl0E;
                canvas2.drawCircle(n1vNRFSd.eszJ2B0a, n1vNRFSd.aXYSYCVY, n1vNRFSd.eLbhX59K, this.zDWsfFRp);
                if (mTWLV()) {
                    RFQ3AA8.N1vNRFSd n1vNRFSd2 = this.osx7Pl0E;
                    canvas2.drawCircle(n1vNRFSd2.eszJ2B0a, n1vNRFSd2.aXYSYCVY, n1vNRFSd2.eLbhX59K, this.ivfTYNl);
                }
            } else if (i10 == 1) {
                canvas2 = canvas;
                int iSave = canvas2.save();
                canvas2.clipPath(this.eLbhX59K);
                this.eszJ2B0a.aXYSYCVY(canvas2);
                if (mTWLV()) {
                    canvas2.drawRect(0.0f, 0.0f, this.aXYSYCVY.getWidth(), this.aXYSYCVY.getHeight(), this.ivfTYNl);
                }
                canvas2.restoreToCount(iSave);
            } else {
                if (i10 != 2) {
                    throw new IllegalStateException("Unsupported strategy " + i10);
                }
                this.eszJ2B0a.aXYSYCVY(canvas);
                if (mTWLV()) {
                    canvas.drawRect(0.0f, 0.0f, this.aXYSYCVY.getWidth(), this.aXYSYCVY.getHeight(), this.ivfTYNl);
                    canvas2 = canvas;
                } else {
                    canvas2 = canvas;
                }
            }
        } else {
            canvas2 = canvas;
            this.eszJ2B0a.aXYSYCVY(canvas2);
            if (mTWLV()) {
                canvas2.drawRect(0.0f, 0.0f, this.aXYSYCVY.getWidth(), this.aXYSYCVY.getHeight(), this.ivfTYNl);
            }
        }
        zDWsfFRp(canvas2);
    }

    public void eszJ2B0a() {
        if (zPJpxWz == 0) {
            this.oZ7qYn = true;
            this.rjljd6i = false;
            this.aXYSYCVY.buildDrawingCache();
            Bitmap drawingCache = this.aXYSYCVY.getDrawingCache();
            if (drawingCache == null && this.aXYSYCVY.getWidth() != 0 && this.aXYSYCVY.getHeight() != 0) {
                drawingCache = Bitmap.createBitmap(this.aXYSYCVY.getWidth(), this.aXYSYCVY.getHeight(), Bitmap.Config.ARGB_8888);
                this.aXYSYCVY.draw(new Canvas(drawingCache));
            }
            if (drawingCache != null) {
                Paint paint = this.zDWsfFRp;
                Shader.TileMode tileMode = Shader.TileMode.CLAMP;
                paint.setShader(new BitmapShader(drawingCache, tileMode, tileMode));
            }
            this.oZ7qYn = false;
            this.rjljd6i = true;
        }
    }

    public Drawable ivfTYNl() {
        return this.dUI84;
    }

    public final boolean mTWLV() {
        return (this.oZ7qYn || Color.alpha(this.ivfTYNl.getColor()) == 0) ? false : true;
    }

    public RFQ3AA8.N1vNRFSd oZ7qYn() {
        RFQ3AA8.N1vNRFSd n1vNRFSd = this.osx7Pl0E;
        if (n1vNRFSd == null) {
            return null;
        }
        RFQ3AA8.N1vNRFSd n1vNRFSd2 = new RFQ3AA8.N1vNRFSd(n1vNRFSd);
        if (n1vNRFSd2.eszJ2B0a()) {
            n1vNRFSd2.eLbhX59K = dUI84(n1vNRFSd2);
        }
        return n1vNRFSd2;
    }

    public int osx7Pl0E() {
        return this.ivfTYNl.getColor();
    }

    public void q1ORKN(int i10) {
        this.ivfTYNl.setColor(i10);
        this.aXYSYCVY.invalidate();
    }

    public void qLLw0g(Drawable drawable) {
        this.dUI84 = drawable;
        this.aXYSYCVY.invalidate();
    }

    public final void rjljd6i() {
        if (zPJpxWz == 1) {
            this.eLbhX59K.rewind();
            RFQ3AA8.N1vNRFSd n1vNRFSd = this.osx7Pl0E;
            if (n1vNRFSd != null) {
                this.eLbhX59K.addCircle(n1vNRFSd.eszJ2B0a, n1vNRFSd.aXYSYCVY, n1vNRFSd.eLbhX59K, Path.Direction.CW);
            }
        }
        this.aXYSYCVY.invalidate();
    }

    public void uTIfLNK0(RFQ3AA8.N1vNRFSd n1vNRFSd) {
        if (n1vNRFSd == null) {
            this.osx7Pl0E = null;
        } else {
            RFQ3AA8.N1vNRFSd n1vNRFSd2 = this.osx7Pl0E;
            if (n1vNRFSd2 == null) {
                this.osx7Pl0E = new RFQ3AA8.N1vNRFSd(n1vNRFSd);
            } else {
                n1vNRFSd2.eLbhX59K(n1vNRFSd);
            }
            if (xthhf.MY3jR.eLbhX59K(n1vNRFSd.eLbhX59K, dUI84(n1vNRFSd), 1.0E-4f)) {
                this.osx7Pl0E.eLbhX59K = Float.MAX_VALUE;
            }
        }
        rjljd6i();
    }

    public final boolean uYRSwDm() {
        RFQ3AA8.N1vNRFSd n1vNRFSd = this.osx7Pl0E;
        boolean z10 = n1vNRFSd == null || n1vNRFSd.eszJ2B0a();
        if (zPJpxWz == 0) {
            return !z10 && this.rjljd6i;
        }
        return !z10;
    }

    public final boolean yxejkub() {
        return (this.oZ7qYn || this.dUI84 == null || this.osx7Pl0E == null) ? false : true;
    }

    public final void zDWsfFRp(Canvas canvas) {
        if (yxejkub()) {
            Rect bounds = this.dUI84.getBounds();
            float fWidth = this.osx7Pl0E.eszJ2B0a - (bounds.width() / 2.0f);
            float fHeight = this.osx7Pl0E.aXYSYCVY - (bounds.height() / 2.0f);
            canvas.translate(fWidth, fHeight);
            this.dUI84.draw(canvas);
            canvas.translate(-fWidth, -fHeight);
        }
    }

    public boolean zPJpxWz() {
        return this.eszJ2B0a.eLbhX59K() && !uYRSwDm();
    }
}
