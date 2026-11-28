package com.paytm.android.pd.tomobile.widgets;

import android.animation.Animator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.RadialGradient;
import android.graphics.Shader;
import android.util.AttributeSet;
import android.view.ViewTreeObserver;
import android.widget.FrameLayout;
import p497q7.SFMiYa;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
public class ShimmerFrameLayout extends FrameLayout {
    public static final PorterDuffXfermode lw3QOa = new PorterDuffXfermode(PorterDuff.Mode.DST_IN);
    public int bBHqyf;
    public ViewTreeObserver.OnGlobalLayoutListener cOkM2;
    public int ca3iT;
    public int dNE3s;
    public Bitmap fdmP9GD;
    public MY3jR gmzPK;
    public int i2VlO;
    public Paint njNibPNp;
    public int pz7TsV;
    public ValueAnimator sRtu3PUY;
    public Paint vo5p9AUA;
    public boolean vskcqLTQ;
    public Bitmap xINpNt2d;
    public boolean xnFvJEz;
    public Bitmap ytgMq;
    public LNd998w zYD7SXW6;
    public int zigsCJW;

    /* JADX INFO: compiled from: Obfuscated */
    public enum AAnYcst {
        CW_0,
        CW_90,
        CW_180,
        CW_270
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static class LNd998w {
        public int aXYSYCVY;
        public int eLbhX59K;
        public int eszJ2B0a;
        public int zDWsfFRp;

        public void eszJ2B0a(int i10, int i11, int i12, int i13) {
            this.eszJ2B0a = i10;
            this.aXYSYCVY = i11;
            this.eLbhX59K = i12;
            this.zDWsfFRp = i13;
        }

        public LNd998w() {
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static class MY3jR {
        public float aXYSYCVY;
        public float dUI84;
        public float eLbhX59K;
        public AAnYcst eszJ2B0a;
        public int ivfTYNl;
        public float oZ7qYn;
        public float osx7Pl0E;
        public RFQ3AA8 rjljd6i;
        public int zDWsfFRp;

        public float[] aXYSYCVY() {
            return this.rjljd6i.ordinal() != 1 ? new float[]{Math.max(((1.0f - this.osx7Pl0E) - this.eLbhX59K) / 2.0f, 0.0f), Math.max((1.0f - this.osx7Pl0E) / 2.0f, 0.0f), Math.min((this.osx7Pl0E + 1.0f) / 2.0f, 1.0f), Math.min(((this.osx7Pl0E + 1.0f) + this.eLbhX59K) / 2.0f, 1.0f)} : new float[]{0.0f, Math.min(this.osx7Pl0E, 1.0f), Math.min(this.osx7Pl0E + this.eLbhX59K, 1.0f)};
        }

        public int eLbhX59K(int i10) {
            int i11 = this.ivfTYNl;
            return i11 > 0 ? i11 : (int) (i10 * this.oZ7qYn);
        }

        public int[] eszJ2B0a() {
            return this.rjljd6i.ordinal() != 1 ? new int[]{0, SFMiYa.QR_KEY_BLACK, SFMiYa.QR_KEY_BLACK, 0} : new int[]{SFMiYa.QR_KEY_BLACK, SFMiYa.QR_KEY_BLACK, 0};
        }

        public int zDWsfFRp(int i10) {
            int i11 = this.zDWsfFRp;
            return i11 > 0 ? i11 : (int) (i10 * this.dUI84);
        }

        public MY3jR() {
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public enum RFQ3AA8 {
        LINEAR,
        RADIAL
    }

    public ShimmerFrameLayout(Context context) {
        this(context, null, 0);
    }

    public static float eLbhX59K(float f10, float f11, float f12) {
        return Math.min(f11, Math.max(f10, f12));
    }

    private ViewTreeObserver.OnGlobalLayoutListener getLayoutListener() {
        return new ViewTreeObserver.OnGlobalLayoutListener() { // from class: l4.VVpVRy
            @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
            public final void onGlobalLayout() {
                this.njNibPNp.oZ7qYn();
            }
        };
    }

    private Bitmap getMaskBitmap() {
        Shader radialGradient;
        int i10;
        int i11;
        int i12;
        Bitmap bitmap = this.ytgMq;
        if (bitmap != null) {
            return bitmap;
        }
        int iZDWsfFRp = this.gmzPK.zDWsfFRp(getWidth());
        int iELbhX59K = this.gmzPK.eLbhX59K(getHeight());
        this.ytgMq = zDWsfFRp(iZDWsfFRp, iELbhX59K);
        Canvas canvas = new Canvas(this.ytgMq);
        if (this.gmzPK.rjljd6i.ordinal() != 1) {
            int iOrdinal = this.gmzPK.eszJ2B0a.ordinal();
            int i13 = 0;
            if (iOrdinal == 1) {
                i10 = iELbhX59K;
                i11 = 0;
                i12 = 0;
            } else if (iOrdinal == 2) {
                i11 = 0;
                i12 = 0;
                i10 = 0;
                i13 = iZDWsfFRp;
            } else if (iOrdinal != 3) {
                i12 = iZDWsfFRp;
                i11 = 0;
                i10 = 0;
            } else {
                i11 = iELbhX59K;
                i12 = 0;
                i10 = 0;
            }
            radialGradient = new LinearGradient(i13, i11, i12, i10, this.gmzPK.eszJ2B0a(), this.gmzPK.aXYSYCVY(), Shader.TileMode.REPEAT);
        } else {
            radialGradient = new RadialGradient(iZDWsfFRp / 2, iELbhX59K / 2, (float) (((double) Math.max(iZDWsfFRp, iELbhX59K)) / Math.sqrt(2.0d)), this.gmzPK.eszJ2B0a(), this.gmzPK.aXYSYCVY(), Shader.TileMode.REPEAT);
        }
        canvas.rotate(this.gmzPK.aXYSYCVY, iZDWsfFRp / 2, iELbhX59K / 2);
        Paint paint = new Paint();
        paint.setShader(radialGradient);
        int iSqrt = ((int) (Math.sqrt(2.0d) * ((double) Math.max(iZDWsfFRp, iELbhX59K)))) / 2;
        float f10 = -iSqrt;
        canvas.drawRect(f10, f10, iZDWsfFRp + iSqrt, iELbhX59K + iSqrt, paint);
        return this.ytgMq;
    }

    private Animator getShimmerAnimation() {
        ValueAnimator valueAnimator = this.sRtu3PUY;
        if (valueAnimator != null) {
            return valueAnimator;
        }
        int width = getWidth();
        int height = getHeight();
        this.gmzPK.rjljd6i.ordinal();
        int iOrdinal = this.gmzPK.eszJ2B0a.ordinal();
        if (iOrdinal == 1) {
            this.zYD7SXW6.eszJ2B0a(0, -height, 0, height);
        } else if (iOrdinal == 2) {
            this.zYD7SXW6.eszJ2B0a(width, 0, -width, 0);
        } else if (iOrdinal != 3) {
            this.zYD7SXW6.eszJ2B0a(-width, 0, width, 0);
        } else {
            this.zYD7SXW6.eszJ2B0a(0, height, 0, -height);
        }
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, (this.i2VlO / this.pz7TsV) + 1.0f);
        this.sRtu3PUY = valueAnimatorOfFloat;
        valueAnimatorOfFloat.setDuration(this.pz7TsV + this.i2VlO);
        this.sRtu3PUY.setRepeatCount(this.dNE3s);
        this.sRtu3PUY.setRepeatMode(this.zigsCJW);
        this.sRtu3PUY.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: l4.Bv3FS
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator2) {
                this.eszJ2B0a.rjljd6i(valueAnimator2);
            }
        });
        return this.sRtu3PUY;
    }

    private void setMaskOffsetX(int i10) {
        if (this.ca3iT == i10) {
            return;
        }
        this.ca3iT = i10;
        invalidate();
    }

    private void setMaskOffsetY(int i10) {
        if (this.bBHqyf == i10) {
            return;
        }
        this.bBHqyf = i10;
        invalidate();
    }

    public static Bitmap zDWsfFRp(int i10, int i11) {
        try {
            return Bitmap.createBitmap(i10, i11, Bitmap.Config.ARGB_8888);
        } catch (OutOfMemoryError unused) {
            System.gc();
            return Bitmap.createBitmap(i10, i11, Bitmap.Config.ARGB_8888);
        }
    }

    public final void dUI84(Canvas canvas) {
        canvas.drawColor(0, PorterDuff.Mode.CLEAR);
        super.dispatchDraw(canvas);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void dispatchDraw(Canvas canvas) {
        if (!this.xnFvJEz || getWidth() <= 0 || getHeight() <= 0) {
            super.dispatchDraw(canvas);
        } else {
            ivfTYNl(canvas);
        }
    }

    public AAnYcst getAngle() {
        return this.gmzPK.eszJ2B0a;
    }

    public float getBaseAlpha() {
        return this.njNibPNp.getAlpha() / 255.0f;
    }

    public float getDropoff() {
        return this.gmzPK.eLbhX59K;
    }

    public int getDuration() {
        return this.pz7TsV;
    }

    public int getFixedHeight() {
        return this.gmzPK.ivfTYNl;
    }

    public int getFixedWidth() {
        return this.gmzPK.zDWsfFRp;
    }

    public float getIntensity() {
        return this.gmzPK.osx7Pl0E;
    }

    public RFQ3AA8 getMaskShape() {
        return this.gmzPK.rjljd6i;
    }

    public float getRelativeHeight() {
        return this.gmzPK.oZ7qYn;
    }

    public float getRelativeWidth() {
        return this.gmzPK.dUI84;
    }

    public int getRepeatCount() {
        return this.dNE3s;
    }

    public int getRepeatDelay() {
        return this.i2VlO;
    }

    public int getRepeatMode() {
        return this.zigsCJW;
    }

    public float getTilt() {
        return this.gmzPK.aXYSYCVY;
    }

    public final boolean ivfTYNl(Canvas canvas) {
        Bitmap bitmapRJCQt16 = rJCQt16();
        Bitmap bitmapMTWLV = mTWLV();
        if (bitmapRJCQt16 == null || bitmapMTWLV == null) {
            return false;
        }
        dUI84(new Canvas(bitmapRJCQt16));
        canvas.drawBitmap(bitmapRJCQt16, 0.0f, 0.0f, this.njNibPNp);
        osx7Pl0E(new Canvas(bitmapMTWLV));
        canvas.drawBitmap(bitmapMTWLV, 0.0f, 0.0f, (Paint) null);
        return true;
    }

    public void jAM6dcNA() {
        setAutoStart(false);
        setDuration(1000);
        setRepeatCount(-1);
        setRepeatDelay(0);
        setRepeatMode(1);
        MY3jR mY3jR = this.gmzPK;
        mY3jR.eszJ2B0a = AAnYcst.CW_0;
        mY3jR.rjljd6i = RFQ3AA8.LINEAR;
        mY3jR.eLbhX59K = 0.5f;
        mY3jR.zDWsfFRp = 0;
        mY3jR.ivfTYNl = 0;
        mY3jR.osx7Pl0E = 0.0f;
        mY3jR.dUI84 = 1.0f;
        mY3jR.oZ7qYn = 1.0f;
        mY3jR.aXYSYCVY = 20.0f;
        this.zYD7SXW6 = new LNd998w();
        setBaseAlpha(0.3f);
        zPJpxWz();
    }

    public final Bitmap mTWLV() {
        if (this.xINpNt2d == null) {
            this.xINpNt2d = yxejkub();
        }
        return this.xINpNt2d;
    }

    public final /* synthetic */ void oZ7qYn() {
        boolean z10 = this.xnFvJEz;
        zPJpxWz();
        if (this.vskcqLTQ || z10) {
            uTIfLNK0();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (this.cOkM2 == null) {
            this.cOkM2 = getLayoutListener();
        }
        getViewTreeObserver().addOnGlobalLayoutListener(this.cOkM2);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        uYRSwDm();
        if (this.cOkM2 != null) {
            getViewTreeObserver().removeGlobalOnLayoutListener(this.cOkM2);
            this.cOkM2 = null;
        }
        super.onDetachedFromWindow();
    }

    public final void osx7Pl0E(Canvas canvas) {
        Bitmap maskBitmap = getMaskBitmap();
        if (maskBitmap == null) {
            return;
        }
        int i10 = this.ca3iT;
        canvas.clipRect(i10, this.bBHqyf, maskBitmap.getWidth() + i10, this.bBHqyf + maskBitmap.getHeight());
        canvas.drawColor(0, PorterDuff.Mode.CLEAR);
        super.dispatchDraw(canvas);
        canvas.drawBitmap(maskBitmap, this.ca3iT, this.bBHqyf, this.vo5p9AUA);
    }

    public final void q1ORKN() {
        Bitmap bitmap = this.fdmP9GD;
        if (bitmap != null) {
            bitmap.recycle();
            this.fdmP9GD = null;
        }
        Bitmap bitmap2 = this.xINpNt2d;
        if (bitmap2 != null) {
            bitmap2.recycle();
            this.xINpNt2d = null;
        }
    }

    public final void qLLw0g() {
        Bitmap bitmap = this.ytgMq;
        if (bitmap != null) {
            bitmap.recycle();
            this.ytgMq = null;
        }
    }

    public final Bitmap rJCQt16() {
        if (this.fdmP9GD == null) {
            this.fdmP9GD = yxejkub();
        }
        return this.fdmP9GD;
    }

    public final /* synthetic */ void rjljd6i(ValueAnimator valueAnimator) {
        float fMax = Math.max(0.0f, Math.min(1.0f, ((Float) valueAnimator.getAnimatedValue()).floatValue()));
        LNd998w lNd998w = this.zYD7SXW6;
        float f10 = 1.0f - fMax;
        setMaskOffsetX((int) ((lNd998w.eszJ2B0a * f10) + (lNd998w.eLbhX59K * fMax)));
        LNd998w lNd998w2 = this.zYD7SXW6;
        setMaskOffsetY((int) ((lNd998w2.aXYSYCVY * f10) + (lNd998w2.zDWsfFRp * fMax)));
    }

    public void setAngle(AAnYcst aAnYcst) {
        this.gmzPK.eszJ2B0a = aAnYcst;
        zPJpxWz();
    }

    public void setAutoStart(boolean z10) {
        this.vskcqLTQ = z10;
        zPJpxWz();
    }

    public void setBaseAlpha(float f10) {
        this.njNibPNp.setAlpha((int) (eLbhX59K(0.0f, 1.0f, f10) * 255.0f));
        zPJpxWz();
    }

    public void setDropoff(float f10) {
        this.gmzPK.eLbhX59K = f10;
        zPJpxWz();
    }

    public void setDuration(int i10) {
        this.pz7TsV = i10;
        zPJpxWz();
    }

    public void setFixedHeight(int i10) {
        this.gmzPK.ivfTYNl = i10;
        zPJpxWz();
    }

    public void setFixedWidth(int i10) {
        this.gmzPK.zDWsfFRp = i10;
        zPJpxWz();
    }

    public void setIntensity(float f10) {
        this.gmzPK.osx7Pl0E = f10;
        zPJpxWz();
    }

    public void setMaskShape(RFQ3AA8 rfq3aa8) {
        this.gmzPK.rjljd6i = rfq3aa8;
        zPJpxWz();
    }

    public void setRelativeHeight(int i10) {
        this.gmzPK.oZ7qYn = i10;
        zPJpxWz();
    }

    public void setRelativeWidth(int i10) {
        this.gmzPK.dUI84 = i10;
        zPJpxWz();
    }

    public void setRepeatCount(int i10) {
        this.dNE3s = i10;
        zPJpxWz();
    }

    public void setRepeatDelay(int i10) {
        this.i2VlO = i10;
        zPJpxWz();
    }

    public void setRepeatMode(int i10) {
        this.zigsCJW = i10;
        zPJpxWz();
    }

    public void setTilt(float f10) {
        this.gmzPK.aXYSYCVY = f10;
        zPJpxWz();
    }

    public void uTIfLNK0() {
        if (this.xnFvJEz) {
            return;
        }
        getShimmerAnimation().start();
        this.xnFvJEz = true;
    }

    public void uYRSwDm() {
        ValueAnimator valueAnimator = this.sRtu3PUY;
        if (valueAnimator != null) {
            valueAnimator.end();
            this.sRtu3PUY.removeAllUpdateListeners();
            this.sRtu3PUY.cancel();
        }
        this.sRtu3PUY = null;
        this.xnFvJEz = false;
    }

    public final Bitmap yxejkub() {
        try {
            return zDWsfFRp(getWidth(), getHeight());
        } catch (OutOfMemoryError unused) {
            for (StackTraceElement stackTraceElement : Thread.currentThread().getStackTrace()) {
                stackTraceElement.toString();
            }
            return null;
        }
    }

    public final void zPJpxWz() {
        uYRSwDm();
        qLLw0g();
        q1ORKN();
    }

    public ShimmerFrameLayout(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public ShimmerFrameLayout(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        setWillNotDraw(false);
        this.gmzPK = new MY3jR();
        this.njNibPNp = new Paint();
        Paint paint = new Paint();
        this.vo5p9AUA = paint;
        paint.setAntiAlias(true);
        this.vo5p9AUA.setDither(true);
        this.vo5p9AUA.setFilterBitmap(true);
        this.vo5p9AUA.setXfermode(lw3QOa);
        jAM6dcNA();
        if (attributeSet != null) {
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, Fc.AAnYcst.ShimmerFrameLayout, 0, 0);
            try {
                int i11 = Fc.AAnYcst.ShimmerFrameLayout_auto_start;
                if (typedArrayObtainStyledAttributes.hasValue(i11)) {
                    setAutoStart(typedArrayObtainStyledAttributes.getBoolean(i11, false));
                }
                int i12 = Fc.AAnYcst.ShimmerFrameLayout_base_alpha;
                if (typedArrayObtainStyledAttributes.hasValue(i12)) {
                    setBaseAlpha(typedArrayObtainStyledAttributes.getFloat(i12, 0.0f));
                }
                int i13 = Fc.AAnYcst.ShimmerFrameLayout_shimmer_duration;
                if (typedArrayObtainStyledAttributes.hasValue(i13)) {
                    setDuration(typedArrayObtainStyledAttributes.getInt(i13, 0));
                }
                int i14 = Fc.AAnYcst.ShimmerFrameLayout_repeat_count;
                if (typedArrayObtainStyledAttributes.hasValue(i14)) {
                    setRepeatCount(typedArrayObtainStyledAttributes.getInt(i14, 0));
                }
                int i15 = Fc.AAnYcst.ShimmerFrameLayout_repeat_delay;
                if (typedArrayObtainStyledAttributes.hasValue(i15)) {
                    setRepeatDelay(typedArrayObtainStyledAttributes.getInt(i15, 0));
                }
                int i16 = Fc.AAnYcst.ShimmerFrameLayout_repeat_mode;
                if (typedArrayObtainStyledAttributes.hasValue(i16)) {
                    setRepeatMode(typedArrayObtainStyledAttributes.getInt(i16, 0));
                }
                int i17 = Fc.AAnYcst.ShimmerFrameLayout_angle;
                if (typedArrayObtainStyledAttributes.hasValue(i17)) {
                    int i18 = typedArrayObtainStyledAttributes.getInt(i17, 0);
                    if (i18 == 90) {
                        this.gmzPK.eszJ2B0a = AAnYcst.CW_90;
                    } else if (i18 == 180) {
                        this.gmzPK.eszJ2B0a = AAnYcst.CW_180;
                    } else if (i18 != 270) {
                        this.gmzPK.eszJ2B0a = AAnYcst.CW_0;
                    } else {
                        this.gmzPK.eszJ2B0a = AAnYcst.CW_270;
                    }
                }
                int i19 = Fc.AAnYcst.ShimmerFrameLayout_shape;
                if (typedArrayObtainStyledAttributes.hasValue(i19)) {
                    if (typedArrayObtainStyledAttributes.getInt(i19, 0) != 1) {
                        this.gmzPK.rjljd6i = RFQ3AA8.LINEAR;
                    } else {
                        this.gmzPK.rjljd6i = RFQ3AA8.RADIAL;
                    }
                }
                int i20 = Fc.AAnYcst.ShimmerFrameLayout_dropoff;
                if (typedArrayObtainStyledAttributes.hasValue(i20)) {
                    this.gmzPK.eLbhX59K = typedArrayObtainStyledAttributes.getFloat(i20, 0.0f);
                }
                int i21 = Fc.AAnYcst.ShimmerFrameLayout_fixed_width;
                if (typedArrayObtainStyledAttributes.hasValue(i21)) {
                    this.gmzPK.zDWsfFRp = typedArrayObtainStyledAttributes.getDimensionPixelSize(i21, 0);
                }
                int i22 = Fc.AAnYcst.ShimmerFrameLayout_fixed_height;
                if (typedArrayObtainStyledAttributes.hasValue(i22)) {
                    this.gmzPK.ivfTYNl = typedArrayObtainStyledAttributes.getDimensionPixelSize(i22, 0);
                }
                int i23 = Fc.AAnYcst.ShimmerFrameLayout_intensity;
                if (typedArrayObtainStyledAttributes.hasValue(i23)) {
                    this.gmzPK.osx7Pl0E = typedArrayObtainStyledAttributes.getFloat(i23, 0.0f);
                }
                int i24 = Fc.AAnYcst.ShimmerFrameLayout_relative_width;
                if (typedArrayObtainStyledAttributes.hasValue(i24)) {
                    this.gmzPK.dUI84 = typedArrayObtainStyledAttributes.getFloat(i24, 0.0f);
                }
                int i25 = Fc.AAnYcst.ShimmerFrameLayout_relative_height;
                if (typedArrayObtainStyledAttributes.hasValue(i25)) {
                    this.gmzPK.oZ7qYn = typedArrayObtainStyledAttributes.getFloat(i25, 0.0f);
                }
                int i26 = Fc.AAnYcst.ShimmerFrameLayout_tilt;
                if (typedArrayObtainStyledAttributes.hasValue(i26)) {
                    this.gmzPK.aXYSYCVY = typedArrayObtainStyledAttributes.getFloat(i26, 0.0f);
                }
            } finally {
                typedArrayObtainStyledAttributes.recycle();
            }
        }
    }
}
