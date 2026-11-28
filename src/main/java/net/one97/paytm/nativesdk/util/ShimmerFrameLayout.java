package net.one97.paytm.nativesdk.util;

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
import net.one97.paytm.nativesdk.R;
import p497q7.SFMiYa;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
public class ShimmerFrameLayout extends FrameLayout {
    private static final PorterDuffXfermode DST_IN_PORTER_DUFF_XFERMODE = new PorterDuffXfermode(PorterDuff.Mode.DST_IN);
    private static final String TAG = "ShimmerFrameLayout";
    private Paint mAlphaPaint;
    private boolean mAnimationStarted;
    protected ValueAnimator mAnimator;
    private boolean mAutoStart;
    private int mDuration;
    private ViewTreeObserver.OnGlobalLayoutListener mGlobalLayoutListener;
    private Mask mMask;
    protected Bitmap mMaskBitmap;
    private int mMaskOffsetX;
    private int mMaskOffsetY;
    private Paint mMaskPaint;
    private MaskTranslation mMaskTranslation;
    private Bitmap mRenderMaskBitmap;
    private Bitmap mRenderUnmaskBitmap;
    private int mRepeatCount;
    private int mRepeatDelay;
    private int mRepeatMode;

    /* JADX INFO: compiled from: Obfuscated */
    public static class Mask {
        public MaskAngle angle;
        public float dropoff;
        public int fixedHeight;
        public int fixedWidth;
        public float intensity;
        public float relativeHeight;
        public float relativeWidth;
        public MaskShape shape;
        public float tilt;

        public int[] getGradientColors() {
            return this.shape.ordinal() != 1 ? new int[]{0, SFMiYa.QR_KEY_BLACK, SFMiYa.QR_KEY_BLACK, 0} : new int[]{SFMiYa.QR_KEY_BLACK, SFMiYa.QR_KEY_BLACK, 0};
        }

        public float[] getGradientPositions() {
            return this.shape.ordinal() != 1 ? new float[]{Math.max(((1.0f - this.intensity) - this.dropoff) / 2.0f, 0.0f), Math.max((1.0f - this.intensity) / 2.0f, 0.0f), Math.min((this.intensity + 1.0f) / 2.0f, 1.0f), Math.min(((this.intensity + 1.0f) + this.dropoff) / 2.0f, 1.0f)} : new float[]{0.0f, Math.min(this.intensity, 1.0f), Math.min(this.intensity + this.dropoff, 1.0f)};
        }

        public int maskHeight(int i10) {
            int i11 = this.fixedHeight;
            return i11 > 0 ? i11 : (int) (i10 * this.relativeHeight);
        }

        public int maskWidth(int i10) {
            int i11 = this.fixedWidth;
            return i11 > 0 ? i11 : (int) (i10 * this.relativeWidth);
        }

        private Mask() {
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public enum MaskAngle {
        CW_0,
        CW_90,
        CW_180,
        CW_270
    }

    /* JADX INFO: compiled from: Obfuscated */
    public enum MaskShape {
        LINEAR,
        RADIAL
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static class MaskTranslation {
        public int fromX;
        public int fromY;
        public int toX;
        public int toY;

        public void set(int i10, int i11, int i12, int i13) {
            this.fromX = i10;
            this.fromY = i11;
            this.toX = i12;
            this.toY = i13;
        }

        private MaskTranslation() {
        }
    }

    public ShimmerFrameLayout(Context context) {
        this(context, null, 0);
    }

    private static float clamp(float f10, float f11, float f12) {
        return Math.min(f11, Math.max(f10, f12));
    }

    public static Bitmap createBitmapAndGcIfNecessary(int i10, int i11) {
        try {
            return Bitmap.createBitmap(i10, i11, Bitmap.Config.ARGB_8888);
        } catch (OutOfMemoryError unused) {
            System.gc();
            return null;
        }
    }

    private boolean dispatchDrawUsingBitmap(Canvas canvas) {
        Bitmap bitmapTryObtainRenderUnmaskBitmap = tryObtainRenderUnmaskBitmap();
        Bitmap bitmapTryObtainRenderMaskBitmap = tryObtainRenderMaskBitmap();
        if (bitmapTryObtainRenderUnmaskBitmap == null || bitmapTryObtainRenderMaskBitmap == null) {
            return false;
        }
        drawUnmasked(new Canvas(bitmapTryObtainRenderUnmaskBitmap));
        canvas.drawBitmap(bitmapTryObtainRenderUnmaskBitmap, 0.0f, 0.0f, this.mAlphaPaint);
        drawMasked(new Canvas(bitmapTryObtainRenderMaskBitmap));
        canvas.drawBitmap(bitmapTryObtainRenderMaskBitmap, 0.0f, 0.0f, (Paint) null);
        return true;
    }

    private void drawMasked(Canvas canvas) {
        Bitmap maskBitmap = getMaskBitmap();
        if (maskBitmap == null) {
            return;
        }
        int i10 = this.mMaskOffsetX;
        canvas.clipRect(i10, this.mMaskOffsetY, maskBitmap.getWidth() + i10, this.mMaskOffsetY + maskBitmap.getHeight());
        canvas.drawColor(0, PorterDuff.Mode.CLEAR);
        super.dispatchDraw(canvas);
        canvas.drawBitmap(maskBitmap, this.mMaskOffsetX, this.mMaskOffsetY, this.mMaskPaint);
    }

    private void drawUnmasked(Canvas canvas) {
        canvas.drawColor(0, PorterDuff.Mode.CLEAR);
        super.dispatchDraw(canvas);
    }

    private ViewTreeObserver.OnGlobalLayoutListener getLayoutListener() {
        return new ViewTreeObserver.OnGlobalLayoutListener() { // from class: net.one97.paytm.nativesdk.util.ShimmerFrameLayout.1
            @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
            public void onGlobalLayout() {
                boolean z10 = ShimmerFrameLayout.this.mAnimationStarted;
                ShimmerFrameLayout.this.resetAll();
                if (ShimmerFrameLayout.this.mAutoStart || z10) {
                    ShimmerFrameLayout.this.startShimmerAnimation();
                }
            }
        };
    }

    private Bitmap getMaskBitmap() {
        Shader radialGradient;
        int i10;
        int i11;
        int i12;
        Bitmap bitmap = this.mMaskBitmap;
        if (bitmap != null) {
            return bitmap;
        }
        int iMaskWidth = this.mMask.maskWidth(getWidth());
        int iMaskHeight = this.mMask.maskHeight(getHeight());
        Bitmap bitmapCreateBitmapAndGcIfNecessary = createBitmapAndGcIfNecessary(iMaskWidth, iMaskHeight);
        this.mMaskBitmap = bitmapCreateBitmapAndGcIfNecessary;
        if (bitmapCreateBitmapAndGcIfNecessary == null) {
            return null;
        }
        Canvas canvas = new Canvas(this.mMaskBitmap);
        if (this.mMask.shape.ordinal() != 1) {
            int iOrdinal = this.mMask.angle.ordinal();
            int i13 = 0;
            if (iOrdinal == 1) {
                i10 = iMaskHeight;
                i11 = 0;
                i12 = 0;
            } else if (iOrdinal == 2) {
                i11 = 0;
                i12 = 0;
                i10 = 0;
                i13 = iMaskWidth;
            } else if (iOrdinal != 3) {
                i12 = iMaskWidth;
                i11 = 0;
                i10 = 0;
            } else {
                i11 = iMaskHeight;
                i12 = 0;
                i10 = 0;
            }
            radialGradient = new LinearGradient(i13, i11, i12, i10, this.mMask.getGradientColors(), this.mMask.getGradientPositions(), Shader.TileMode.REPEAT);
        } else {
            radialGradient = new RadialGradient(iMaskWidth / 2, iMaskHeight / 2, (float) (((double) Math.max(iMaskWidth, iMaskHeight)) / Math.sqrt(2.0d)), this.mMask.getGradientColors(), this.mMask.getGradientPositions(), Shader.TileMode.REPEAT);
        }
        canvas.rotate(this.mMask.tilt, iMaskWidth / 2, iMaskHeight / 2);
        Paint paint = new Paint();
        paint.setShader(radialGradient);
        int iSqrt = ((int) (Math.sqrt(2.0d) * ((double) Math.max(iMaskWidth, iMaskHeight)))) / 2;
        float f10 = -iSqrt;
        canvas.drawRect(f10, f10, iMaskWidth + iSqrt, iMaskHeight + iSqrt, paint);
        return this.mMaskBitmap;
    }

    private Animator getShimmerAnimation() {
        ValueAnimator valueAnimator = this.mAnimator;
        if (valueAnimator != null) {
            return valueAnimator;
        }
        int width = getWidth();
        int height = getHeight();
        this.mMask.shape.ordinal();
        int iOrdinal = this.mMask.angle.ordinal();
        if (iOrdinal == 1) {
            this.mMaskTranslation.set(0, -height, 0, height);
        } else if (iOrdinal == 2) {
            this.mMaskTranslation.set(width, 0, -width, 0);
        } else if (iOrdinal != 3) {
            this.mMaskTranslation.set(-width, 0, width, 0);
        } else {
            this.mMaskTranslation.set(0, height, 0, -height);
        }
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, (this.mRepeatDelay / this.mDuration) + 1.0f);
        this.mAnimator = valueAnimatorOfFloat;
        valueAnimatorOfFloat.setDuration(this.mDuration + this.mRepeatDelay);
        this.mAnimator.setRepeatCount(this.mRepeatCount);
        this.mAnimator.setRepeatMode(this.mRepeatMode);
        this.mAnimator.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: net.one97.paytm.nativesdk.util.ShimmerFrameLayout.2
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public void onAnimationUpdate(ValueAnimator valueAnimator2) {
                float fMax = Math.max(0.0f, Math.min(1.0f, ((Float) valueAnimator2.getAnimatedValue()).floatValue()));
                ShimmerFrameLayout shimmerFrameLayout = ShimmerFrameLayout.this;
                float f10 = 1.0f - fMax;
                shimmerFrameLayout.setMaskOffsetX((int) ((shimmerFrameLayout.mMaskTranslation.fromX * f10) + (ShimmerFrameLayout.this.mMaskTranslation.toX * fMax)));
                ShimmerFrameLayout shimmerFrameLayout2 = ShimmerFrameLayout.this;
                shimmerFrameLayout2.setMaskOffsetY((int) ((shimmerFrameLayout2.mMaskTranslation.fromY * f10) + (ShimmerFrameLayout.this.mMaskTranslation.toY * fMax)));
            }
        });
        return this.mAnimator;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void resetAll() {
        stopShimmerAnimation();
        resetMaskBitmap();
        resetRenderedView();
    }

    private void resetMaskBitmap() {
        Bitmap bitmap = this.mMaskBitmap;
        if (bitmap != null) {
            bitmap.recycle();
            this.mMaskBitmap = null;
        }
    }

    private void resetRenderedView() {
        Bitmap bitmap = this.mRenderUnmaskBitmap;
        if (bitmap != null) {
            bitmap.recycle();
            this.mRenderUnmaskBitmap = null;
        }
        Bitmap bitmap2 = this.mRenderMaskBitmap;
        if (bitmap2 != null) {
            bitmap2.recycle();
            this.mRenderMaskBitmap = null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setMaskOffsetX(int i10) {
        if (this.mMaskOffsetX == i10) {
            return;
        }
        this.mMaskOffsetX = i10;
        invalidate();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setMaskOffsetY(int i10) {
        if (this.mMaskOffsetY == i10) {
            return;
        }
        this.mMaskOffsetY = i10;
        invalidate();
    }

    private Bitmap tryCreateRenderBitmap() {
        try {
            return createBitmapAndGcIfNecessary(getWidth(), getHeight());
        } catch (OutOfMemoryError unused) {
            for (StackTraceElement stackTraceElement : Thread.currentThread().getStackTrace()) {
                stackTraceElement.toString();
            }
            return null;
        }
    }

    private Bitmap tryObtainRenderMaskBitmap() {
        if (this.mRenderMaskBitmap == null) {
            this.mRenderMaskBitmap = tryCreateRenderBitmap();
        }
        return this.mRenderMaskBitmap;
    }

    private Bitmap tryObtainRenderUnmaskBitmap() {
        if (this.mRenderUnmaskBitmap == null) {
            this.mRenderUnmaskBitmap = tryCreateRenderBitmap();
        }
        return this.mRenderUnmaskBitmap;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void dispatchDraw(Canvas canvas) {
        if (!this.mAnimationStarted || getWidth() <= 0 || getHeight() <= 0) {
            super.dispatchDraw(canvas);
        } else {
            dispatchDrawUsingBitmap(canvas);
        }
    }

    public MaskAngle getAngle() {
        return this.mMask.angle;
    }

    public float getBaseAlpha() {
        return this.mAlphaPaint.getAlpha() / 255.0f;
    }

    public float getDropoff() {
        return this.mMask.dropoff;
    }

    public int getDuration() {
        return this.mDuration;
    }

    public int getFixedHeight() {
        return this.mMask.fixedHeight;
    }

    public int getFixedWidth() {
        return this.mMask.fixedWidth;
    }

    public float getIntensity() {
        return this.mMask.intensity;
    }

    public MaskShape getMaskShape() {
        return this.mMask.shape;
    }

    public float getRelativeHeight() {
        return this.mMask.relativeHeight;
    }

    public float getRelativeWidth() {
        return this.mMask.relativeWidth;
    }

    public int getRepeatCount() {
        return this.mRepeatCount;
    }

    public int getRepeatDelay() {
        return this.mRepeatDelay;
    }

    public int getRepeatMode() {
        return this.mRepeatMode;
    }

    public float getTilt() {
        return this.mMask.tilt;
    }

    public boolean isAnimationStarted() {
        return this.mAnimationStarted;
    }

    public boolean isAutoStart() {
        return this.mAutoStart;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (this.mGlobalLayoutListener == null) {
            this.mGlobalLayoutListener = getLayoutListener();
        }
        getViewTreeObserver().addOnGlobalLayoutListener(this.mGlobalLayoutListener);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        stopShimmerAnimation();
        if (this.mGlobalLayoutListener != null) {
            getViewTreeObserver().removeGlobalOnLayoutListener(this.mGlobalLayoutListener);
            this.mGlobalLayoutListener = null;
        }
        super.onDetachedFromWindow();
    }

    public void setAngle(MaskAngle maskAngle) {
        this.mMask.angle = maskAngle;
        resetAll();
    }

    public void setAutoStart(boolean z10) {
        this.mAutoStart = z10;
        resetAll();
    }

    public void setBaseAlpha(float f10) {
        this.mAlphaPaint.setAlpha((int) (clamp(0.0f, 1.0f, f10) * 255.0f));
        resetAll();
    }

    public void setDropoff(float f10) {
        this.mMask.dropoff = f10;
        resetAll();
    }

    public void setDuration(int i10) {
        this.mDuration = i10;
        resetAll();
    }

    public void setFixedHeight(int i10) {
        this.mMask.fixedHeight = i10;
        resetAll();
    }

    public void setFixedWidth(int i10) {
        this.mMask.fixedWidth = i10;
        resetAll();
    }

    public void setIntensity(float f10) {
        this.mMask.intensity = f10;
        resetAll();
    }

    public void setMaskShape(MaskShape maskShape) {
        this.mMask.shape = maskShape;
        resetAll();
    }

    public void setRelativeHeight(int i10) {
        this.mMask.relativeHeight = i10;
        resetAll();
    }

    public void setRelativeWidth(int i10) {
        this.mMask.relativeWidth = i10;
        resetAll();
    }

    public void setRepeatCount(int i10) {
        this.mRepeatCount = i10;
        resetAll();
    }

    public void setRepeatDelay(int i10) {
        this.mRepeatDelay = i10;
        resetAll();
    }

    public void setRepeatMode(int i10) {
        this.mRepeatMode = i10;
        resetAll();
    }

    public void setTilt(float f10) {
        this.mMask.tilt = f10;
        resetAll();
    }

    public void startShimmerAnimation() {
        if (this.mAnimationStarted) {
            return;
        }
        getShimmerAnimation().start();
        this.mAnimationStarted = true;
    }

    public void stopShimmerAnimation() {
        ValueAnimator valueAnimator = this.mAnimator;
        if (valueAnimator != null) {
            valueAnimator.end();
            this.mAnimator.removeAllUpdateListeners();
            this.mAnimator.cancel();
        }
        this.mAnimator = null;
        this.mAnimationStarted = false;
    }

    public void useDefaults() {
        setAutoStart(false);
        setDuration(1000);
        setRepeatCount(-1);
        setRepeatDelay(0);
        setRepeatMode(1);
        Mask mask = this.mMask;
        mask.angle = MaskAngle.CW_0;
        mask.shape = MaskShape.LINEAR;
        mask.dropoff = 0.5f;
        mask.fixedWidth = 0;
        mask.fixedHeight = 0;
        mask.intensity = 0.0f;
        mask.relativeWidth = 1.0f;
        mask.relativeHeight = 1.0f;
        mask.tilt = 20.0f;
        this.mMaskTranslation = new MaskTranslation();
        setBaseAlpha(0.3f);
        resetAll();
    }

    public ShimmerFrameLayout(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public ShimmerFrameLayout(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        setWillNotDraw(false);
        this.mMask = new Mask();
        this.mAlphaPaint = new Paint();
        Paint paint = new Paint();
        this.mMaskPaint = paint;
        paint.setAntiAlias(true);
        this.mMaskPaint.setDither(true);
        this.mMaskPaint.setFilterBitmap(true);
        this.mMaskPaint.setXfermode(DST_IN_PORTER_DUFF_XFERMODE);
        useDefaults();
        if (attributeSet != null) {
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R.styleable.ShimmerFrameLayout, 0, 0);
            try {
                int i11 = R.styleable.ShimmerFrameLayout_auto_start;
                if (typedArrayObtainStyledAttributes.hasValue(i11)) {
                    setAutoStart(typedArrayObtainStyledAttributes.getBoolean(i11, false));
                }
                int i12 = R.styleable.ShimmerFrameLayout_base_alpha;
                if (typedArrayObtainStyledAttributes.hasValue(i12)) {
                    setBaseAlpha(typedArrayObtainStyledAttributes.getFloat(i12, 0.0f));
                }
                int i13 = R.styleable.ShimmerFrameLayout_shimmer_duration;
                if (typedArrayObtainStyledAttributes.hasValue(i13)) {
                    setDuration(typedArrayObtainStyledAttributes.getInt(i13, 0));
                }
                int i14 = R.styleable.ShimmerFrameLayout_repeat_count;
                if (typedArrayObtainStyledAttributes.hasValue(i14)) {
                    setRepeatCount(typedArrayObtainStyledAttributes.getInt(i14, 0));
                }
                int i15 = R.styleable.ShimmerFrameLayout_repeat_delay;
                if (typedArrayObtainStyledAttributes.hasValue(i15)) {
                    setRepeatDelay(typedArrayObtainStyledAttributes.getInt(i15, 0));
                }
                int i16 = R.styleable.ShimmerFrameLayout_repeat_mode;
                if (typedArrayObtainStyledAttributes.hasValue(i16)) {
                    setRepeatMode(typedArrayObtainStyledAttributes.getInt(i16, 0));
                }
                int i17 = R.styleable.ShimmerFrameLayout_angle;
                if (typedArrayObtainStyledAttributes.hasValue(i17)) {
                    int i18 = typedArrayObtainStyledAttributes.getInt(i17, 0);
                    if (i18 == 90) {
                        this.mMask.angle = MaskAngle.CW_90;
                    } else if (i18 == 180) {
                        this.mMask.angle = MaskAngle.CW_180;
                    } else if (i18 != 270) {
                        this.mMask.angle = MaskAngle.CW_0;
                    } else {
                        this.mMask.angle = MaskAngle.CW_270;
                    }
                }
                int i19 = R.styleable.ShimmerFrameLayout_shape;
                if (typedArrayObtainStyledAttributes.hasValue(i19)) {
                    if (typedArrayObtainStyledAttributes.getInt(i19, 0) != 1) {
                        this.mMask.shape = MaskShape.LINEAR;
                    } else {
                        this.mMask.shape = MaskShape.RADIAL;
                    }
                }
                int i20 = R.styleable.ShimmerFrameLayout_dropoff;
                if (typedArrayObtainStyledAttributes.hasValue(i20)) {
                    this.mMask.dropoff = typedArrayObtainStyledAttributes.getFloat(i20, 0.0f);
                }
                int i21 = R.styleable.ShimmerFrameLayout_fixed_width;
                if (typedArrayObtainStyledAttributes.hasValue(i21)) {
                    this.mMask.fixedWidth = typedArrayObtainStyledAttributes.getDimensionPixelSize(i21, 0);
                }
                int i22 = R.styleable.ShimmerFrameLayout_fixed_height;
                if (typedArrayObtainStyledAttributes.hasValue(i22)) {
                    this.mMask.fixedHeight = typedArrayObtainStyledAttributes.getDimensionPixelSize(i22, 0);
                }
                int i23 = R.styleable.ShimmerFrameLayout_intensity;
                if (typedArrayObtainStyledAttributes.hasValue(i23)) {
                    this.mMask.intensity = typedArrayObtainStyledAttributes.getFloat(i23, 0.0f);
                }
                int i24 = R.styleable.ShimmerFrameLayout_relative_width;
                if (typedArrayObtainStyledAttributes.hasValue(i24)) {
                    this.mMask.relativeWidth = typedArrayObtainStyledAttributes.getFloat(i24, 0.0f);
                }
                int i25 = R.styleable.ShimmerFrameLayout_relative_height;
                if (typedArrayObtainStyledAttributes.hasValue(i25)) {
                    this.mMask.relativeHeight = typedArrayObtainStyledAttributes.getFloat(i25, 0.0f);
                }
                int i26 = R.styleable.ShimmerFrameLayout_tilt;
                if (typedArrayObtainStyledAttributes.hasValue(i26)) {
                    this.mMask.tilt = typedArrayObtainStyledAttributes.getFloat(i26, 0.0f);
                }
            } finally {
                typedArrayObtainStyledAttributes.recycle();
            }
        }
    }
}
