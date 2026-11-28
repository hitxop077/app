package com.paytmbank.imageupload.croptool;

import android.graphics.RectF;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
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

    public static boolean oZ7qYn(float f10, float f11, float f12, float f13, float f14) {
        return Math.abs(f10 - f12) <= f14 && Math.abs(f11 - f13) <= f14;
    }

    public static boolean qLLw0g(float f10, float f11, float f12, float f13, float f14, float f15) {
        return f10 > f12 && f10 < f13 && Math.abs(f11 - f14) <= f15;
    }

    public static boolean rjljd6i(float f10, float f11, float f12, float f13, float f14, float f15) {
        return f10 > f12 && f10 < f14 && f11 > f13 && f11 < f15;
    }

    public static boolean uTIfLNK0(float f10, float f11, float f12, float f13, float f14, float f15) {
        return Math.abs(f10 - f12) <= f15 && f11 > f13 && f11 < f14;
    }

    public final N1vNRFSd.MY3jR aXYSYCVY(float f10, float f11, float f12) {
        RectF rectF = this.eszJ2B0a;
        if (oZ7qYn(f10, f11, rectF.left, rectF.top, f12)) {
            return N1vNRFSd.MY3jR.TOP_LEFT;
        }
        RectF rectF2 = this.eszJ2B0a;
        if (oZ7qYn(f10, f11, rectF2.right, rectF2.top, f12)) {
            return N1vNRFSd.MY3jR.TOP_RIGHT;
        }
        RectF rectF3 = this.eszJ2B0a;
        if (oZ7qYn(f10, f11, rectF3.left, rectF3.bottom, f12)) {
            return N1vNRFSd.MY3jR.BOTTOM_LEFT;
        }
        RectF rectF4 = this.eszJ2B0a;
        if (oZ7qYn(f10, f11, rectF4.right, rectF4.bottom, f12)) {
            return N1vNRFSd.MY3jR.BOTTOM_RIGHT;
        }
        RectF rectF5 = this.eszJ2B0a;
        if (rjljd6i(f10, f11, rectF5.left, rectF5.top, rectF5.right, rectF5.bottom) && dUI84()) {
            return N1vNRFSd.MY3jR.CENTER;
        }
        RectF rectF6 = this.eszJ2B0a;
        if (qLLw0g(f10, f11, rectF6.left, rectF6.right, rectF6.top, f12)) {
            return N1vNRFSd.MY3jR.TOP;
        }
        RectF rectF7 = this.eszJ2B0a;
        if (qLLw0g(f10, f11, rectF7.left, rectF7.right, rectF7.bottom, f12)) {
            return N1vNRFSd.MY3jR.BOTTOM;
        }
        RectF rectF8 = this.eszJ2B0a;
        if (uTIfLNK0(f10, f11, rectF8.left, rectF8.top, rectF8.bottom, f12)) {
            return N1vNRFSd.MY3jR.LEFT;
        }
        RectF rectF9 = this.eszJ2B0a;
        if (uTIfLNK0(f10, f11, rectF9.right, rectF9.top, rectF9.bottom, f12)) {
            return N1vNRFSd.MY3jR.RIGHT;
        }
        RectF rectF10 = this.eszJ2B0a;
        if (!rjljd6i(f10, f11, rectF10.left, rectF10.top, rectF10.right, rectF10.bottom) || dUI84()) {
            return null;
        }
        return N1vNRFSd.MY3jR.CENTER;
    }

    public final boolean dUI84() {
        return !rtsRj();
    }

    public N1vNRFSd eLbhX59K(float f10, float f11, float f12, PBCropImageView.AAnYcst aAnYcst) {
        N1vNRFSd.MY3jR mY3jREszJ2B0a = aAnYcst == PBCropImageView.AAnYcst.OVAL ? eszJ2B0a(f10, f11) : aXYSYCVY(f10, f11, f12);
        if (mY3jREszJ2B0a != null) {
            return new N1vNRFSd(mY3jREszJ2B0a, this, f10, f11);
        }
        return null;
    }

    public final N1vNRFSd.MY3jR eszJ2B0a(float f10, float f11) {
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

    public void ivfTYNl(RectF rectF) {
        this.eszJ2B0a.set(rectF);
    }

    public float jAM6dcNA() {
        return this.qLLw0g;
    }

    public RectF mTWLV() {
        this.aXYSYCVY.set(this.eszJ2B0a);
        return this.aXYSYCVY;
    }

    public void osx7Pl0E(e eVar) {
        this.eLbhX59K = eVar.lxTJQA;
        this.zDWsfFRp = eVar.c7YX1WU9;
        this.dUI84 = eVar.unpHX;
        this.oZ7qYn = eVar.jac3rpKK;
        this.rjljd6i = eVar.egwiL;
        this.zPJpxWz = eVar.hPPIn;
    }

    public float q1ORKN() {
        return Math.min(this.ivfTYNl, this.rjljd6i / this.qLLw0g);
    }

    public float rJCQt16() {
        return this.q1ORKN;
    }

    public boolean rtsRj() {
        return this.eszJ2B0a.width() >= 100.0f && this.eszJ2B0a.height() >= 100.0f;
    }

    public float uYRSwDm() {
        return Math.max(this.zDWsfFRp, this.oZ7qYn / this.q1ORKN);
    }

    public float yxejkub() {
        return Math.max(this.eLbhX59K, this.dUI84 / this.qLLw0g);
    }

    public void zDWsfFRp(float f10, float f11, float f12, float f13) {
        this.ivfTYNl = f10;
        this.osx7Pl0E = f11;
        this.qLLw0g = f12;
        this.q1ORKN = f13;
    }

    public float zPJpxWz() {
        return Math.min(this.osx7Pl0E, this.zPJpxWz / this.q1ORKN);
    }
}
