package com.paytmbank.imageupload.croptool;

import android.graphics.Matrix;
import android.graphics.PointF;
import android.graphics.RectF;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
public final class N1vNRFSd {
    public static final Matrix dUI84 = new Matrix();
    public final float aXYSYCVY;
    public final float eLbhX59K;
    public final float eszJ2B0a;
    public final MY3jR ivfTYNl;
    public final PointF osx7Pl0E = new PointF();
    public final float zDWsfFRp;

    /* JADX INFO: compiled from: Obfuscated */
    public enum MY3jR {
        TOP_LEFT,
        TOP_RIGHT,
        BOTTOM_LEFT,
        BOTTOM_RIGHT,
        LEFT,
        TOP,
        RIGHT,
        BOTTOM,
        CENTER
    }

    public N1vNRFSd(MY3jR mY3jR, LNd998w lNd998w, float f10, float f11) {
        this.ivfTYNl = mY3jR;
        this.eszJ2B0a = lNd998w.yxejkub();
        this.aXYSYCVY = lNd998w.uYRSwDm();
        this.eLbhX59K = lNd998w.q1ORKN();
        this.zDWsfFRp = lNd998w.zPJpxWz();
        eLbhX59K(lNd998w.mTWLV(), f10, f11);
    }

    public static float eszJ2B0a(float f10, float f11, float f12, float f13) {
        return (f12 - f10) / (f13 - f11);
    }

    public final void aXYSYCVY(RectF rectF, float f10) {
        rectF.bottom = rectF.top + (rectF.width() / f10);
    }

    public final void dUI84(RectF rectF, float f10, RectF rectF2, float f11, float f12, boolean z10, boolean z11) {
        if (f10 < 0.0f) {
            f10 /= 1.05f;
            this.osx7Pl0E.x -= f10 / 1.1f;
        }
        float f13 = rectF2.left;
        if (f10 < f13) {
            this.osx7Pl0E.x -= (f10 - f13) / 2.0f;
        }
        if (f10 - f13 < f11) {
            f10 = f13;
        }
        float f14 = rectF.right;
        float f15 = f14 - f10;
        float f16 = this.eszJ2B0a;
        if (f15 < f16) {
            f10 = f14 - f16;
        }
        float f17 = f14 - f10;
        float f18 = this.eLbhX59K;
        if (f17 > f18) {
            f10 = f14 - f18;
        }
        if (f10 - f13 < f11) {
            f10 = f13;
        }
        if (f12 > 0.0f) {
            float f19 = (f14 - f10) / f12;
            float f20 = this.aXYSYCVY;
            if (f19 < f20) {
                f10 = Math.max(f13, f14 - (f20 * f12));
                f19 = (rectF.right - f10) / f12;
            }
            float f21 = this.zDWsfFRp;
            if (f19 > f21) {
                f10 = Math.max(rectF2.left, rectF.right - (f21 * f12));
                f19 = (rectF.right - f10) / f12;
            }
            if (z10 && z11) {
                f10 = Math.max(f10, Math.max(rectF2.left, rectF.right - (rectF2.height() * f12)));
            } else {
                if (z10) {
                    float f22 = rectF.bottom;
                    float f23 = f22 - f19;
                    float f24 = rectF2.top;
                    if (f23 < f24) {
                        f10 = Math.max(rectF2.left, rectF.right - ((f22 - f24) * f12));
                        f19 = (rectF.right - f10) / f12;
                    }
                }
                if (z11) {
                    float f25 = rectF.top;
                    float f26 = f19 + f25;
                    float f27 = rectF2.bottom;
                    if (f26 > f27) {
                        f10 = Math.max(f10, Math.max(rectF2.left, rectF.right - ((f27 - f25) * f12)));
                    }
                }
            }
        }
        rectF.left = f10;
    }

    public final void eLbhX59K(RectF rectF, float f10, float f11) {
        float fCenterY;
        float f12;
        float f13;
        float fCenterX = 0.0f;
        switch (this.ivfTYNl) {
            case TOP_LEFT:
                fCenterX = rectF.left - f10;
                fCenterY = rectF.top;
                f13 = fCenterY - f11;
                break;
            case TOP_RIGHT:
                fCenterX = rectF.right - f10;
                fCenterY = rectF.top;
                f13 = fCenterY - f11;
                break;
            case BOTTOM_LEFT:
                fCenterX = rectF.left - f10;
                fCenterY = rectF.bottom;
                f13 = fCenterY - f11;
                break;
            case BOTTOM_RIGHT:
                fCenterX = rectF.right - f10;
                fCenterY = rectF.bottom;
                f13 = fCenterY - f11;
                break;
            case LEFT:
                f12 = rectF.left;
                fCenterX = f12 - f10;
                f13 = 0.0f;
                break;
            case TOP:
                fCenterY = rectF.top;
                f13 = fCenterY - f11;
                break;
            case RIGHT:
                f12 = rectF.right;
                fCenterX = f12 - f10;
                f13 = 0.0f;
                break;
            case BOTTOM:
                fCenterY = rectF.bottom;
                f13 = fCenterY - f11;
                break;
            case CENTER:
                fCenterX = rectF.centerX() - f10;
                fCenterY = rectF.centerY();
                f13 = fCenterY - f11;
                break;
            default:
                f13 = 0.0f;
                break;
        }
        PointF pointF = this.osx7Pl0E;
        pointF.x = fCenterX;
        pointF.y = f13;
    }

    public final void ivfTYNl(RectF rectF, float f10, float f11, RectF rectF2, int i10, int i11, float f12, float f13) {
        switch (this.ivfTYNl) {
            case TOP_LEFT:
                if (eszJ2B0a(f10, f11, rectF.right, rectF.bottom) >= f13) {
                    dUI84(rectF, f10, rectF2, f12, f13, true, false);
                    rJCQt16(rectF, f13);
                } else {
                    q1ORKN(rectF, f11, rectF2, f12, f13, true, false);
                    zPJpxWz(rectF, f13);
                }
                break;
            case TOP_RIGHT:
                if (eszJ2B0a(rectF.left, f11, f10, rectF.bottom) >= f13) {
                    uTIfLNK0(rectF, f10, rectF2, i10, f12, f13, true, false);
                    rJCQt16(rectF, f13);
                } else {
                    q1ORKN(rectF, f11, rectF2, f12, f13, false, true);
                    yxejkub(rectF, f13);
                }
                break;
            case BOTTOM_LEFT:
                if (eszJ2B0a(f10, rectF.top, rectF.right, f11) >= f13) {
                    dUI84(rectF, f10, rectF2, f12, f13, false, true);
                    aXYSYCVY(rectF, f13);
                } else {
                    oZ7qYn(rectF, f11, rectF2, i11, f12, f13, true, false);
                    zPJpxWz(rectF, f13);
                }
                break;
            case BOTTOM_RIGHT:
                if (eszJ2B0a(rectF.left, rectF.top, f10, f11) >= f13) {
                    uTIfLNK0(rectF, f10, rectF2, i10, f12, f13, false, true);
                    aXYSYCVY(rectF, f13);
                } else {
                    oZ7qYn(rectF, f11, rectF2, i11, f12, f13, false, true);
                    yxejkub(rectF, f13);
                }
                break;
            case LEFT:
                dUI84(rectF, f10, rectF2, f12, f13, true, true);
                uYRSwDm(rectF, rectF2, f13);
                break;
            case TOP:
                q1ORKN(rectF, f11, rectF2, f12, f13, true, true);
                rjljd6i(rectF, rectF2, f13);
                break;
            case RIGHT:
                uTIfLNK0(rectF, f10, rectF2, i10, f12, f13, true, true);
                uYRSwDm(rectF, rectF2, f13);
                break;
            case BOTTOM:
                oZ7qYn(rectF, f11, rectF2, i11, f12, f13, true, true);
                rjljd6i(rectF, rectF2, f13);
                break;
        }
    }

    public final void mTWLV(RectF rectF, RectF rectF2, float f10) {
        float f11 = rectF.left;
        float f12 = rectF2.left;
        if (f11 < f12 + f10) {
            rectF.offset(f12 - f11, 0.0f);
        }
        float f13 = rectF.top;
        float f14 = rectF2.top;
        if (f13 < f14 + f10) {
            rectF.offset(0.0f, f14 - f13);
        }
        float f15 = rectF.right;
        float f16 = rectF2.right;
        if (f15 > f16 - f10) {
            rectF.offset(f16 - f15, 0.0f);
        }
        float f17 = rectF.bottom;
        float f18 = rectF2.bottom;
        if (f17 > f18 - f10) {
            rectF.offset(0.0f, f18 - f17);
        }
    }

    public final void oZ7qYn(RectF rectF, float f10, RectF rectF2, int i10, float f11, float f12, boolean z10, boolean z11) {
        float f13 = i10;
        if (f10 > f13) {
            f10 = ((f10 - f13) / 1.05f) + f13;
            this.osx7Pl0E.y -= (f10 - f13) / 1.1f;
        }
        float f14 = rectF2.bottom;
        if (f10 > f14) {
            this.osx7Pl0E.y -= (f10 - f14) / 2.0f;
        }
        if (f14 - f10 < f11) {
            f10 = f14;
        }
        float f15 = rectF.top;
        float f16 = f10 - f15;
        float f17 = this.aXYSYCVY;
        if (f16 < f17) {
            f10 = f15 + f17;
        }
        float f18 = f10 - f15;
        float f19 = this.zDWsfFRp;
        if (f18 > f19) {
            f10 = f15 + f19;
        }
        if (f14 - f10 < f11) {
            f10 = f14;
        }
        if (f12 > 0.0f) {
            float f20 = (f10 - f15) * f12;
            float f21 = this.eszJ2B0a;
            if (f20 < f21) {
                f10 = Math.min(f14, f15 + (f21 / f12));
                f20 = (f10 - rectF.top) * f12;
            }
            float f22 = this.eLbhX59K;
            if (f20 > f22) {
                f10 = Math.min(rectF2.bottom, rectF.top + (f22 / f12));
                f20 = (f10 - rectF.top) * f12;
            }
            if (z10 && z11) {
                f10 = Math.min(f10, Math.min(rectF2.bottom, rectF.top + (rectF2.width() / f12)));
            } else {
                if (z10) {
                    float f23 = rectF.right;
                    float f24 = f23 - f20;
                    float f25 = rectF2.left;
                    if (f24 < f25) {
                        f10 = Math.min(rectF2.bottom, rectF.top + ((f23 - f25) / f12));
                        f20 = (f10 - rectF.top) * f12;
                    }
                }
                if (z11) {
                    float f26 = rectF.left;
                    float f27 = f20 + f26;
                    float f28 = rectF2.right;
                    if (f27 > f28) {
                        f10 = Math.min(f10, Math.min(rectF2.bottom, rectF.top + ((f28 - f26) / f12)));
                    }
                }
            }
        }
        rectF.bottom = f10;
    }

    public void osx7Pl0E(RectF rectF, float f10, float f11, RectF rectF2, int i10, int i11, float f12, boolean z10, float f13) {
        PointF pointF = this.osx7Pl0E;
        float f14 = pointF.x + f10;
        float f15 = f11 + pointF.y;
        if (this.ivfTYNl == MY3jR.CENTER) {
            zDWsfFRp(rectF, f14, f15, rectF2, i10, i11, f12);
        } else if (z10) {
            ivfTYNl(rectF, f14, f15, rectF2, i10, i11, f12, f13);
        } else {
            qLLw0g(rectF, f14, f15, rectF2, i10, i11, f12);
        }
    }

    public final void q1ORKN(RectF rectF, float f10, RectF rectF2, float f11, float f12, boolean z10, boolean z11) {
        if (f10 < 0.0f) {
            f10 /= 1.05f;
            this.osx7Pl0E.y -= f10 / 1.1f;
        }
        float f13 = rectF2.top;
        if (f10 < f13) {
            this.osx7Pl0E.y -= (f10 - f13) / 2.0f;
        }
        if (f10 - f13 < f11) {
            f10 = f13;
        }
        float f14 = rectF.bottom;
        float f15 = f14 - f10;
        float f16 = this.aXYSYCVY;
        if (f15 < f16) {
            f10 = f14 - f16;
        }
        float f17 = f14 - f10;
        float f18 = this.zDWsfFRp;
        if (f17 > f18) {
            f10 = f14 - f18;
        }
        if (f10 - f13 < f11) {
            f10 = f13;
        }
        if (f12 > 0.0f) {
            float f19 = (f14 - f10) * f12;
            float f20 = this.eszJ2B0a;
            if (f19 < f20) {
                f10 = Math.max(f13, f14 - (f20 / f12));
                f19 = (rectF.bottom - f10) * f12;
            }
            float f21 = this.eLbhX59K;
            if (f19 > f21) {
                f10 = Math.max(rectF2.top, rectF.bottom - (f21 / f12));
                f19 = (rectF.bottom - f10) * f12;
            }
            if (z10 && z11) {
                f10 = Math.max(f10, Math.max(rectF2.top, rectF.bottom - (rectF2.width() / f12)));
            } else {
                if (z10) {
                    float f22 = rectF.right;
                    float f23 = f22 - f19;
                    float f24 = rectF2.left;
                    if (f23 < f24) {
                        f10 = Math.max(rectF2.top, rectF.bottom - ((f22 - f24) / f12));
                        f19 = (rectF.bottom - f10) * f12;
                    }
                }
                if (z11) {
                    float f25 = rectF.left;
                    float f26 = f19 + f25;
                    float f27 = rectF2.right;
                    if (f26 > f27) {
                        f10 = Math.max(f10, Math.max(rectF2.top, rectF.bottom - ((f27 - f25) / f12)));
                    }
                }
            }
        }
        rectF.top = f10;
    }

    public final void qLLw0g(RectF rectF, float f10, float f11, RectF rectF2, int i10, int i11, float f12) {
        switch (this.ivfTYNl) {
            case TOP_LEFT:
                q1ORKN(rectF, f11, rectF2, f12, 0.0f, false, false);
                dUI84(rectF, f10, rectF2, f12, 0.0f, false, false);
                break;
            case TOP_RIGHT:
                q1ORKN(rectF, f11, rectF2, f12, 0.0f, false, false);
                uTIfLNK0(rectF, f10, rectF2, i10, f12, 0.0f, false, false);
                break;
            case BOTTOM_LEFT:
                oZ7qYn(rectF, f11, rectF2, i11, f12, 0.0f, false, false);
                dUI84(rectF, f10, rectF2, f12, 0.0f, false, false);
                break;
            case BOTTOM_RIGHT:
                oZ7qYn(rectF, f11, rectF2, i11, f12, 0.0f, false, false);
                uTIfLNK0(rectF, f10, rectF2, i10, f12, 0.0f, false, false);
                break;
            case LEFT:
                dUI84(rectF, f10, rectF2, f12, 0.0f, false, false);
                break;
            case TOP:
                q1ORKN(rectF, f11, rectF2, f12, 0.0f, false, false);
                break;
            case RIGHT:
                uTIfLNK0(rectF, f10, rectF2, i10, f12, 0.0f, false, false);
                break;
            case BOTTOM:
                oZ7qYn(rectF, f11, rectF2, i11, f12, 0.0f, false, false);
                break;
        }
    }

    public final void rJCQt16(RectF rectF, float f10) {
        rectF.top = rectF.bottom - (rectF.width() / f10);
    }

    public final void rjljd6i(RectF rectF, RectF rectF2, float f10) {
        rectF.inset((rectF.width() - (rectF.height() * f10)) / 2.0f, 0.0f);
        float f11 = rectF.left;
        float f12 = rectF2.left;
        if (f11 < f12) {
            rectF.offset(f12 - f11, 0.0f);
        }
        float f13 = rectF.right;
        float f14 = rectF2.right;
        if (f13 > f14) {
            rectF.offset(f14 - f13, 0.0f);
        }
    }

    public final void uTIfLNK0(RectF rectF, float f10, RectF rectF2, int i10, float f11, float f12, boolean z10, boolean z11) {
        float f13 = i10;
        if (f10 > f13) {
            f10 = ((f10 - f13) / 1.05f) + f13;
            this.osx7Pl0E.x -= (f10 - f13) / 1.1f;
        }
        float f14 = rectF2.right;
        if (f10 > f14) {
            this.osx7Pl0E.x -= (f10 - f14) / 2.0f;
        }
        if (f14 - f10 < f11) {
            f10 = f14;
        }
        float f15 = rectF.left;
        float f16 = f10 - f15;
        float f17 = this.eszJ2B0a;
        if (f16 < f17) {
            f10 = f15 + f17;
        }
        float f18 = f10 - f15;
        float f19 = this.eLbhX59K;
        if (f18 > f19) {
            f10 = f15 + f19;
        }
        if (f14 - f10 < f11) {
            f10 = f14;
        }
        if (f12 > 0.0f) {
            float f20 = (f10 - f15) / f12;
            float f21 = this.aXYSYCVY;
            if (f20 < f21) {
                f10 = Math.min(f14, f15 + (f21 * f12));
                f20 = (f10 - rectF.left) / f12;
            }
            float f22 = this.zDWsfFRp;
            if (f20 > f22) {
                f10 = Math.min(rectF2.right, rectF.left + (f22 * f12));
                f20 = (f10 - rectF.left) / f12;
            }
            if (z10 && z11) {
                f10 = Math.min(f10, Math.min(rectF2.right, rectF.left + (rectF2.height() * f12)));
            } else {
                if (z10) {
                    float f23 = rectF.bottom;
                    float f24 = f23 - f20;
                    float f25 = rectF2.top;
                    if (f24 < f25) {
                        f10 = Math.min(rectF2.right, rectF.left + ((f23 - f25) * f12));
                        f20 = (f10 - rectF.left) / f12;
                    }
                }
                if (z11) {
                    float f26 = rectF.top;
                    float f27 = f20 + f26;
                    float f28 = rectF2.bottom;
                    if (f27 > f28) {
                        f10 = Math.min(f10, Math.min(rectF2.right, rectF.left + ((f28 - f26) * f12)));
                    }
                }
            }
        }
        rectF.right = f10;
    }

    public final void uYRSwDm(RectF rectF, RectF rectF2, float f10) {
        rectF.inset(0.0f, (rectF.height() - (rectF.width() / f10)) / 2.0f);
        float f11 = rectF.top;
        float f12 = rectF2.top;
        if (f11 < f12) {
            rectF.offset(0.0f, f12 - f11);
        }
        float f13 = rectF.bottom;
        float f14 = rectF2.bottom;
        if (f13 > f14) {
            rectF.offset(0.0f, f14 - f13);
        }
    }

    public final void yxejkub(RectF rectF, float f10) {
        rectF.right = rectF.left + (rectF.height() * f10);
    }

    /* JADX WARN: Code duplicated, block: B:10:0x002b  */
    /* JADX WARN: Code duplicated, block: B:19:0x0050  */
    public final void zDWsfFRp(RectF rectF, float f10, float f11, RectF rectF2, int i10, int i11, float f12) {
        float fCenterX = f10 - rectF.centerX();
        float fCenterY = f11 - rectF.centerY();
        float f13 = rectF.left + fCenterX;
        if (f13 >= 0.0f) {
            float f14 = rectF.right + fCenterX;
            if (f14 > i10 || f13 < rectF2.left || f14 > rectF2.right) {
                fCenterX /= 1.05f;
                this.osx7Pl0E.x -= fCenterX / 2.0f;
            }
        } else {
            fCenterX /= 1.05f;
            this.osx7Pl0E.x -= fCenterX / 2.0f;
        }
        float f15 = rectF.top + fCenterY;
        if (f15 >= 0.0f) {
            float f16 = rectF.bottom + fCenterY;
            if (f16 > i11 || f15 < rectF2.top || f16 > rectF2.bottom) {
                fCenterY /= 1.05f;
                this.osx7Pl0E.y -= fCenterY / 2.0f;
            }
        } else {
            fCenterY /= 1.05f;
            this.osx7Pl0E.y -= fCenterY / 2.0f;
        }
        rectF.offset(fCenterX, fCenterY);
        mTWLV(rectF, rectF2, f12);
    }

    public final void zPJpxWz(RectF rectF, float f10) {
        rectF.left = rectF.right - (rectF.height() * f10);
    }
}
