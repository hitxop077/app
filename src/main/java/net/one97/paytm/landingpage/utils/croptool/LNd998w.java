package net.one97.paytm.landingpage.utils.croptool;

import android.graphics.RectF;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
public final class LNd998w {
    public float dUI84;
    public float eLbhX59K;
    public float ivfTYNl;
    public float oZ7qYn;
    public float osx7Pl0E;
    public float rjljd6i;
    public float zDWsfFRp;
    public float zPJpxWz;
    public final RectF eszJ2B0a = new RectF();
    public final RectF aXYSYCVY = new RectF();
    public float qLLw0g = 1.0f;
    public float q1ORKN = 1.0f;

    public static boolean q1ORKN(float f10, float f11, float f12, float f13, float f14, float f15) {
        return f10 > f12 && f10 < f14 && f11 > f13 && f11 < f15;
    }

    public static boolean uTIfLNK0(float f10, float f11, float f12, float f13, float f14) {
        return Math.abs(f10 - f12) <= f14 && Math.abs(f11 - f13) <= f14;
    }

    public static boolean uYRSwDm(float f10, float f11, float f12, float f13, float f14, float f15) {
        return f10 > f12 && f10 < f13 && Math.abs(f11 - f14) <= f15;
    }

    public static boolean yxejkub(float f10, float f11, float f12, float f13, float f14, float f15) {
        return Math.abs(f10 - f12) <= f15 && f11 > f13 && f11 < f14;
    }

    public float aXYSYCVY() {
        return Math.min(this.osx7Pl0E, this.zPJpxWz / this.q1ORKN);
    }

    public final N1vNRFSd.MY3jR dUI84(float f10, float f11) {
        float fWidth = this.eszJ2B0a.width() / 6.0f;
        RectF rectF = this.eszJ2B0a;
        float f12 = rectF.left;
        float f13 = f12 + fWidth;
        float f14 = f12 + (fWidth * 5.0f);
        float fHeight = rectF.height() / 6.0f;
        float f15 = this.eszJ2B0a.top;
        float f16 = f15 + fHeight;
        float f17 = f15 + (fHeight * 5.0f);
        if (f10 < f13) {
            if (f11 < f16) {
                return N1vNRFSd.MY3jR.TOP_LEFT;
            }
            return f11 < f17 ? N1vNRFSd.MY3jR.LEFT : N1vNRFSd.MY3jR.BOTTOM_LEFT;
        }
        if (f10 < f14) {
            if (f11 < f16) {
                return N1vNRFSd.MY3jR.TOP;
            }
            return f11 < f17 ? N1vNRFSd.MY3jR.CENTER : N1vNRFSd.MY3jR.BOTTOM;
        }
        if (f11 < f16) {
            return N1vNRFSd.MY3jR.TOP_RIGHT;
        }
        return f11 < f17 ? N1vNRFSd.MY3jR.RIGHT : N1vNRFSd.MY3jR.BOTTOM_RIGHT;
    }

    public float eLbhX59K() {
        return Math.min(this.ivfTYNl, this.rjljd6i / this.qLLw0g);
    }

    public final boolean eszJ2B0a() {
        return !n84TFkA9();
    }

    public float ivfTYNl() {
        return Math.max(this.eLbhX59K, this.dUI84 / this.qLLw0g);
    }

    public void jAM6dcNA(int i10, int i11) {
        this.rjljd6i = i10;
        this.zPJpxWz = i11;
    }

    public void mTWLV(float f10, float f11, float f12, float f13) {
        this.ivfTYNl = f10;
        this.osx7Pl0E = f11;
        this.qLLw0g = f12;
        this.q1ORKN = f13;
    }

    public boolean n84TFkA9() {
        return this.eszJ2B0a.width() >= 100.0f && this.eszJ2B0a.height() >= 100.0f;
    }

    public RectF oZ7qYn() {
        this.aXYSYCVY.set(this.eszJ2B0a);
        return this.aXYSYCVY;
    }

    public N1vNRFSd osx7Pl0E(float f10, float f11, float f12, CropImageView.RFQ3AA8 rfq3aa8) {
        N1vNRFSd.MY3jR mY3jRDUI84 = rfq3aa8 == CropImageView.RFQ3AA8.OVAL ? dUI84(f10, f11) : rjljd6i(f10, f11, f12);
        if (mY3jRDUI84 != null) {
            return new N1vNRFSd(mY3jRDUI84, this, f10, f11);
        }
        return null;
    }

    public void oyaOvpOs(RectF rectF) {
        this.eszJ2B0a.set(rectF);
    }

    public float qLLw0g() {
        return this.qLLw0g;
    }

    public void rJCQt16(CropImageOptions cropImageOptions) {
        this.eLbhX59K = cropImageOptions.lxTJQA;
        this.zDWsfFRp = cropImageOptions.c7YX1WU9;
        this.dUI84 = cropImageOptions.unpHX;
        this.oZ7qYn = cropImageOptions.jac3rpKK;
        this.rjljd6i = cropImageOptions.egwiL;
        this.zPJpxWz = cropImageOptions.hPPIn;
    }

    public final N1vNRFSd.MY3jR rjljd6i(float f10, float f11, float f12) {
        RectF rectF = this.eszJ2B0a;
        if (uTIfLNK0(f10, f11, rectF.left, rectF.top, f12)) {
            return N1vNRFSd.MY3jR.TOP_LEFT;
        }
        RectF rectF2 = this.eszJ2B0a;
        if (uTIfLNK0(f10, f11, rectF2.right, rectF2.top, f12)) {
            return N1vNRFSd.MY3jR.TOP_RIGHT;
        }
        RectF rectF3 = this.eszJ2B0a;
        if (uTIfLNK0(f10, f11, rectF3.left, rectF3.bottom, f12)) {
            return N1vNRFSd.MY3jR.BOTTOM_LEFT;
        }
        RectF rectF4 = this.eszJ2B0a;
        if (uTIfLNK0(f10, f11, rectF4.right, rectF4.bottom, f12)) {
            return N1vNRFSd.MY3jR.BOTTOM_RIGHT;
        }
        RectF rectF5 = this.eszJ2B0a;
        if (q1ORKN(f10, f11, rectF5.left, rectF5.top, rectF5.right, rectF5.bottom) && eszJ2B0a()) {
            return N1vNRFSd.MY3jR.CENTER;
        }
        RectF rectF6 = this.eszJ2B0a;
        if (uYRSwDm(f10, f11, rectF6.left, rectF6.right, rectF6.top, f12)) {
            return N1vNRFSd.MY3jR.TOP;
        }
        RectF rectF7 = this.eszJ2B0a;
        if (uYRSwDm(f10, f11, rectF7.left, rectF7.right, rectF7.bottom, f12)) {
            return N1vNRFSd.MY3jR.BOTTOM;
        }
        RectF rectF8 = this.eszJ2B0a;
        if (yxejkub(f10, f11, rectF8.left, rectF8.top, rectF8.bottom, f12)) {
            return N1vNRFSd.MY3jR.LEFT;
        }
        RectF rectF9 = this.eszJ2B0a;
        if (yxejkub(f10, f11, rectF9.right, rectF9.top, rectF9.bottom, f12)) {
            return N1vNRFSd.MY3jR.RIGHT;
        }
        RectF rectF10 = this.eszJ2B0a;
        if (!q1ORKN(f10, f11, rectF10.left, rectF10.top, rectF10.right, rectF10.bottom) || eszJ2B0a()) {
            return null;
        }
        return N1vNRFSd.MY3jR.CENTER;
    }

    public void rtsRj(int i10, int i11) {
        this.dUI84 = i10;
        this.oZ7qYn = i11;
    }

    public float zDWsfFRp() {
        return Math.max(this.zDWsfFRp, this.oZ7qYn / this.q1ORKN);
    }

    public float zPJpxWz() {
        return this.q1ORKN;
    }
}
