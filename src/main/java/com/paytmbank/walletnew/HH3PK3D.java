package com.paytmbank.walletnew;

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public final class HH3PK3D extends Drawable {
    public static final MY3jR rtsRj = new MY3jR(null);
    public int dUI84;
    public float eLbhX59K;
    public float ivfTYNl;
    public int jAM6dcNA;
    public int mTWLV;
    public int osx7Pl0E;
    public float rJCQt16;
    public float zDWsfFRp;
    public final Paint eszJ2B0a = new Paint(1);
    public final Path aXYSYCVY = new Path();
    public int oZ7qYn = 1;
    public int rjljd6i = 2;
    public int zPJpxWz = 3;
    public float[] qLLw0g = {0.0f, 0.0f, 0.0f, 0.0f};
    public final RectF q1ORKN = new RectF();
    public final RectF uTIfLNK0 = new RectF();
    public final RectF uYRSwDm = new RectF();
    public final RectF yxejkub = new RectF();

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR {
        public /* synthetic */ MY3jR(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public MY3jR() {
        }
    }

    public final void aXYSYCVY(float f10) {
        this.rJCQt16 = f10;
    }

    public final void dUI84(int i10) {
        this.mTWLV = i10;
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        eszJ2B0a();
        this.aXYSYCVY.reset();
        Path path = this.aXYSYCVY;
        RectF rectF = this.q1ORKN;
        path.moveTo(rectF.left, rectF.bottom - this.qLLw0g[this.dUI84]);
        this.aXYSYCVY.arcTo(this.q1ORKN, 180.0f, 90.0f);
        if (this.osx7Pl0E == 0) {
            float f10 = 2;
            this.aXYSYCVY.lineTo((getBounds().left + (getBounds().width() * this.ivfTYNl)) - (this.eLbhX59K / f10), getBounds().top + this.zDWsfFRp);
            this.aXYSYCVY.lineTo(getBounds().left + (getBounds().width() * this.ivfTYNl), getBounds().top);
            this.aXYSYCVY.lineTo(getBounds().left + (getBounds().width() * this.ivfTYNl) + (this.eLbhX59K / f10), getBounds().top + this.zDWsfFRp);
        }
        Path path2 = this.aXYSYCVY;
        RectF rectF2 = this.uTIfLNK0;
        path2.lineTo(rectF2.left + this.qLLw0g[this.oZ7qYn], rectF2.top);
        this.aXYSYCVY.arcTo(this.uTIfLNK0, 270.0f, 90.0f);
        if (this.osx7Pl0E == 1) {
            float f11 = 2;
            this.aXYSYCVY.lineTo(this.uTIfLNK0.right, (getBounds().top + (getBounds().height() * this.ivfTYNl)) - (this.zDWsfFRp / f11));
            this.aXYSYCVY.lineTo(getBounds().right - this.rJCQt16, getBounds().top + (getBounds().height() * this.ivfTYNl));
            this.aXYSYCVY.lineTo(this.uYRSwDm.right, getBounds().top + (getBounds().height() * this.ivfTYNl) + (this.zDWsfFRp / f11));
        }
        Path path3 = this.aXYSYCVY;
        RectF rectF3 = this.uYRSwDm;
        path3.lineTo(rectF3.right, rectF3.top + this.qLLw0g[this.rjljd6i]);
        this.aXYSYCVY.arcTo(this.uYRSwDm, 0.0f, 90.0f);
        if (this.osx7Pl0E == 2) {
            float f12 = 2;
            this.aXYSYCVY.lineTo((getBounds().right - (getBounds().width() * this.ivfTYNl)) + (this.eLbhX59K / f12), this.uYRSwDm.bottom);
            this.aXYSYCVY.lineTo(getBounds().right - (getBounds().width() * this.ivfTYNl), getBounds().bottom - this.rJCQt16);
            this.aXYSYCVY.lineTo((getBounds().right - (getBounds().width() * this.ivfTYNl)) - (this.eLbhX59K / f12), this.uYRSwDm.bottom);
        }
        Path path4 = this.aXYSYCVY;
        RectF rectF4 = this.yxejkub;
        path4.lineTo(rectF4.right - this.qLLw0g[this.zPJpxWz], rectF4.bottom);
        this.aXYSYCVY.arcTo(this.yxejkub, 90.0f, 90.0f);
        if (this.osx7Pl0E == 3) {
            Path path5 = this.aXYSYCVY;
            RectF rectF5 = this.yxejkub;
            float f13 = 2;
            path5.lineTo(rectF5.left, (rectF5.bottom - (getBounds().height() * this.ivfTYNl)) + (this.zDWsfFRp / f13));
            this.aXYSYCVY.lineTo(getBounds().left, this.yxejkub.bottom - (getBounds().height() * this.ivfTYNl));
            this.aXYSYCVY.lineTo(this.q1ORKN.left, (this.yxejkub.bottom - (getBounds().height() * this.ivfTYNl)) - (this.zDWsfFRp / f13));
        }
        this.aXYSYCVY.close();
        this.eszJ2B0a.setColor(this.jAM6dcNA);
        this.eszJ2B0a.setStyle(Paint.Style.FILL);
        canvas.drawPath(this.aXYSYCVY, this.eszJ2B0a);
        this.eszJ2B0a.setColor(this.mTWLV);
        this.eszJ2B0a.setStyle(Paint.Style.STROKE);
        this.eszJ2B0a.setStrokeWidth(this.rJCQt16 / 2.0f);
        canvas.drawPath(this.aXYSYCVY, this.eszJ2B0a);
    }

    public final void eLbhX59K(int i10) {
        this.jAM6dcNA = i10;
    }

    public final void eszJ2B0a() {
        oZ7qYn();
        uTIfLNK0();
        qLLw0g();
        ivfTYNl();
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        return -3;
    }

    public final void ivfTYNl() {
        Rect bounds = getBounds();
        RectF rectF = this.yxejkub;
        int i10 = this.osx7Pl0E;
        float f10 = i10 == 3 ? bounds.left + this.eLbhX59K : bounds.left;
        rectF.left = f10;
        float f11 = i10 == 2 ? bounds.bottom - this.zDWsfFRp : bounds.bottom;
        rectF.bottom = f11;
        float f12 = this.qLLw0g[this.zPJpxWz] * 2;
        float f13 = this.rJCQt16;
        rectF.left = f10 + f13;
        rectF.right = f12 + f10 + f13;
        rectF.top = (f11 - f12) - f13;
        rectF.bottom = f11 - f13;
    }

    public final void oZ7qYn() {
        float f10;
        float f11;
        Rect bounds = getBounds();
        RectF rectF = this.q1ORKN;
        int i10 = this.osx7Pl0E;
        float f12 = i10 == 3 ? bounds.left + this.eLbhX59K : bounds.left;
        rectF.left = f12;
        if (i10 == 0) {
            f10 = bounds.top;
            f11 = this.zDWsfFRp;
        } else {
            f10 = bounds.top;
            f11 = this.rJCQt16;
        }
        float f13 = f10 + f11;
        rectF.top = f13;
        float f14 = this.qLLw0g[this.dUI84] * 2;
        rectF.bottom = f13 + f14;
        float f15 = this.rJCQt16;
        rectF.left = f12 + f15;
        rectF.right = f12 + f14 + f15;
    }

    public final void osx7Pl0E(float f10) {
        this.ivfTYNl = f10;
    }

    public final void q1ORKN(float f10) {
        this.eLbhX59K = f10;
    }

    public final void qLLw0g() {
        Rect bounds = getBounds();
        RectF rectF = this.uYRSwDm;
        int i10 = this.osx7Pl0E;
        float f10 = i10 == 1 ? bounds.right - this.eLbhX59K : bounds.right;
        rectF.right = f10;
        float f11 = i10 == 2 ? bounds.bottom - this.zDWsfFRp : bounds.bottom;
        rectF.bottom = f11;
        float f12 = this.qLLw0g[this.rjljd6i] * 2;
        float f13 = this.rJCQt16;
        rectF.left = (f10 - f12) - f13;
        rectF.right = f10 - f13;
        rectF.top = (f11 - f12) - f13;
        rectF.bottom = f11 - f13;
    }

    public final void rjljd6i(float f10) {
        this.zDWsfFRp = f10;
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i10) {
        this.eszJ2B0a.setAlpha(i10);
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
        this.eszJ2B0a.setColorFilter(colorFilter);
    }

    public final void uTIfLNK0() {
        float f10;
        float f11;
        Rect bounds = getBounds();
        RectF rectF = this.uTIfLNK0;
        int i10 = this.osx7Pl0E;
        float f12 = i10 == 1 ? bounds.right - this.eLbhX59K : bounds.right;
        rectF.right = f12;
        if (i10 == 0) {
            f10 = bounds.top;
            f11 = this.zDWsfFRp;
        } else {
            f10 = bounds.top;
            f11 = this.rJCQt16;
        }
        float f13 = f10 + f11;
        rectF.top = f13;
        float f14 = this.qLLw0g[this.oZ7qYn] * 2;
        rectF.bottom = f13 + f14;
        float f15 = this.rJCQt16;
        rectF.left = (f12 - f14) - f15;
        rectF.right = f12 - f15;
    }

    public final void zDWsfFRp(float[] corners) {
        Intrinsics.checkNotNullParameter(corners, "corners");
        if (corners.length != 4) {
            return;
        }
        this.qLLw0g = corners;
    }

    public final void zPJpxWz(int i10) {
        this.osx7Pl0E = i10;
    }
}
