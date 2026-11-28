package net.one97.paytm.common.views;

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
import net.one97.paytm.common.widgets.Jg4Z0Io9;
import p497q7.SFMiYa;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public class ShimmerFrameLayout extends FrameLayout {
    public static final PorterDuffXfermode lw3QOa = new PorterDuffXfermode(PorterDuff.Mode.DST_IN);
    public int bBHqyf;
    public ViewTreeObserver.OnGlobalLayoutListener cOkM2;
    public int ca3iT;
    public int dNE3s;
    public Bitmap fdmP9GD;
    public LNd998w gmzPK;
    public int i2VlO;
    public Paint njNibPNp;
    public int pz7TsV;
    public ValueAnimator sRtu3PUY;
    public Paint vo5p9AUA;
    public boolean vskcqLTQ;
    public Bitmap xINpNt2d;
    public boolean xnFvJEz;
    public Bitmap ytgMq;
    public W7Cnq5 zYD7SXW6;
    public int zigsCJW;

    /* JADX INFO: compiled from: Obfuscated */
    public class AAnYcst implements ValueAnimator.AnimatorUpdateListener {
        public AAnYcst() {
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            float fMax = Math.max(0.0f, Math.min(1.0f, ((Float) valueAnimator.getAnimatedValue()).floatValue()));
            ShimmerFrameLayout shimmerFrameLayout = ShimmerFrameLayout.this;
            float f10 = 1.0f - fMax;
            shimmerFrameLayout.setMaskOffsetX((int) ((shimmerFrameLayout.zYD7SXW6.eszJ2B0a * f10) + (ShimmerFrameLayout.this.zYD7SXW6.eLbhX59K * fMax)));
            ShimmerFrameLayout shimmerFrameLayout2 = ShimmerFrameLayout.this;
            shimmerFrameLayout2.setMaskOffsetY((int) ((shimmerFrameLayout2.zYD7SXW6.aXYSYCVY * f10) + (ShimmerFrameLayout.this.zYD7SXW6.zDWsfFRp * fMax)));
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static class LNd998w {
        public float aXYSYCVY;
        public float dUI84;
        public float eLbhX59K;
        public N1vNRFSd eszJ2B0a;
        public int ivfTYNl;
        public float oZ7qYn;
        public float osx7Pl0E;
        public XbU7b rjljd6i;
        public int zDWsfFRp;

        public float[] aXYSYCVY() {
            return RFQ3AA8.eszJ2B0a[this.rjljd6i.ordinal()] != 2 ? new float[]{Math.max(((1.0f - this.osx7Pl0E) - this.eLbhX59K) / 2.0f, 0.0f), Math.max((1.0f - this.osx7Pl0E) / 2.0f, 0.0f), Math.min((this.osx7Pl0E + 1.0f) / 2.0f, 1.0f), Math.min(((this.osx7Pl0E + 1.0f) + this.eLbhX59K) / 2.0f, 1.0f)} : new float[]{0.0f, Math.min(this.osx7Pl0E, 1.0f), Math.min(this.osx7Pl0E + this.eLbhX59K, 1.0f)};
        }

        public int eLbhX59K(int i10) {
            int i11 = this.ivfTYNl;
            return i11 > 0 ? i11 : (int) (i10 * this.oZ7qYn);
        }

        public int[] eszJ2B0a() {
            return RFQ3AA8.eszJ2B0a[this.rjljd6i.ordinal()] != 2 ? new int[]{0, SFMiYa.QR_KEY_BLACK, SFMiYa.QR_KEY_BLACK, 0} : new int[]{SFMiYa.QR_KEY_BLACK, SFMiYa.QR_KEY_BLACK, 0};
        }

        public int zDWsfFRp(int i10) {
            int i11 = this.zDWsfFRp;
            return i11 > 0 ? i11 : (int) (i10 * this.dUI84);
        }

        public LNd998w() {
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class MY3jR implements ViewTreeObserver.OnGlobalLayoutListener {
        public MY3jR() {
        }

        @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
        public void onGlobalLayout() {
            boolean z10 = ShimmerFrameLayout.this.xnFvJEz;
            ShimmerFrameLayout.this.q1ORKN();
            if (ShimmerFrameLayout.this.vskcqLTQ || z10) {
                ShimmerFrameLayout.this.yxejkub();
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public enum N1vNRFSd {
        CW_0,
        CW_90,
        CW_180,
        CW_270
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static /* synthetic */ class RFQ3AA8 {
        public static final /* synthetic */ int[] aXYSYCVY;
        public static final /* synthetic */ int[] eszJ2B0a;

        static {
            int[] iArr = new int[N1vNRFSd.values().length];
            aXYSYCVY = iArr;
            try {
                iArr[N1vNRFSd.CW_0.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                aXYSYCVY[N1vNRFSd.CW_90.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                aXYSYCVY[N1vNRFSd.CW_180.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                aXYSYCVY[N1vNRFSd.CW_270.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            int[] iArr2 = new int[XbU7b.values().length];
            eszJ2B0a = iArr2;
            try {
                iArr2[XbU7b.LINEAR.ordinal()] = 1;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                eszJ2B0a[XbU7b.RADIAL.ordinal()] = 2;
            } catch (NoSuchFieldError unused6) {
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static class W7Cnq5 {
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

        public W7Cnq5() {
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes2.dex */
    public enum XbU7b {
        LINEAR,
        RADIAL
    }

    public ShimmerFrameLayout(Context context) {
        this(context, null, 0);
    }

    public static float dUI84(float f10, float f11, float f12) {
        return Math.min(f11, Math.max(f10, f12));
    }

    private ViewTreeObserver.OnGlobalLayoutListener getLayoutListener() {
        return new MY3jR();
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
        Bitmap bitmapOZ7qYn = oZ7qYn(iZDWsfFRp, iELbhX59K);
        this.ytgMq = bitmapOZ7qYn;
        if (bitmapOZ7qYn == null) {
            return null;
        }
        Canvas canvas = new Canvas(this.ytgMq);
        if (RFQ3AA8.eszJ2B0a[this.gmzPK.rjljd6i.ordinal()] != 2) {
            int i13 = RFQ3AA8.aXYSYCVY[this.gmzPK.eszJ2B0a.ordinal()];
            int i14 = 0;
            if (i13 == 2) {
                i10 = iELbhX59K;
                i11 = 0;
                i12 = 0;
            } else if (i13 == 3) {
                i11 = 0;
                i12 = 0;
                i10 = 0;
                i14 = iZDWsfFRp;
            } else if (i13 != 4) {
                i12 = iZDWsfFRp;
                i11 = 0;
                i10 = 0;
            } else {
                i11 = iELbhX59K;
                i12 = 0;
                i10 = 0;
            }
            radialGradient = new LinearGradient(i14, i11, i12, i10, this.gmzPK.eszJ2B0a(), this.gmzPK.aXYSYCVY(), Shader.TileMode.REPEAT);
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
        int i10 = RFQ3AA8.eszJ2B0a[this.gmzPK.rjljd6i.ordinal()];
        int i11 = RFQ3AA8.aXYSYCVY[this.gmzPK.eszJ2B0a.ordinal()];
        if (i11 == 2) {
            this.zYD7SXW6.eszJ2B0a(0, -height, 0, height);
        } else if (i11 == 3) {
            this.zYD7SXW6.eszJ2B0a(width, 0, -width, 0);
        } else if (i11 != 4) {
            this.zYD7SXW6.eszJ2B0a(-width, 0, width, 0);
        } else {
            this.zYD7SXW6.eszJ2B0a(0, height, 0, -height);
        }
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, (this.i2VlO / this.pz7TsV) + 1.0f);
        this.sRtu3PUY = valueAnimatorOfFloat;
        valueAnimatorOfFloat.setDuration(this.pz7TsV + this.i2VlO);
        this.sRtu3PUY.setRepeatCount(this.dNE3s);
        this.sRtu3PUY.setRepeatMode(this.zigsCJW);
        this.sRtu3PUY.addUpdateListener(new AAnYcst());
        return this.sRtu3PUY;
    }

    public static Bitmap oZ7qYn(int i10, int i11) {
        try {
            return Bitmap.createBitmap(i10, i11, Bitmap.Config.ARGB_8888);
        } catch (OutOfMemoryError unused) {
            System.gc();
            return null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setMaskOffsetX(int i10) {
        if (this.ca3iT == i10) {
            return;
        }
        this.ca3iT = i10;
        invalidate();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setMaskOffsetY(int i10) {
        if (this.bBHqyf == i10) {
            return;
        }
        this.bBHqyf = i10;
        invalidate();
    }

    @Override // android.view.ViewGroup, android.view.View
    public void dispatchDraw(Canvas canvas) {
        if (!this.xnFvJEz || getWidth() <= 0 || getHeight() <= 0) {
            super.dispatchDraw(canvas);
        } else {
            rjljd6i(canvas);
        }
    }

    public N1vNRFSd getAngle() {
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

    public XbU7b getMaskShape() {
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

    public final Bitmap jAM6dcNA() {
        if (this.xINpNt2d == null) {
            this.xINpNt2d = rJCQt16();
        }
        return this.xINpNt2d;
    }

    public void mTWLV() {
        ValueAnimator valueAnimator = this.sRtu3PUY;
        if (valueAnimator != null) {
            valueAnimator.end();
            this.sRtu3PUY.removeAllUpdateListeners();
            this.sRtu3PUY.cancel();
        }
        this.sRtu3PUY = null;
        this.xnFvJEz = false;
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
        mTWLV();
        if (this.cOkM2 != null) {
            getViewTreeObserver().removeGlobalOnLayoutListener(this.cOkM2);
            this.cOkM2 = null;
        }
        super.onDetachedFromWindow();
    }

    public void oyaOvpOs() {
        setAutoStart(false);
        setDuration(1000);
        setRepeatCount(-1);
        setRepeatDelay(0);
        setRepeatMode(1);
        LNd998w lNd998w = this.gmzPK;
        lNd998w.eszJ2B0a = N1vNRFSd.CW_0;
        lNd998w.rjljd6i = XbU7b.LINEAR;
        lNd998w.eLbhX59K = 0.5f;
        lNd998w.zDWsfFRp = 0;
        lNd998w.ivfTYNl = 0;
        lNd998w.osx7Pl0E = 0.0f;
        lNd998w.dUI84 = 1.0f;
        lNd998w.oZ7qYn = 1.0f;
        lNd998w.aXYSYCVY = 20.0f;
        this.zYD7SXW6 = new W7Cnq5();
        setBaseAlpha(0.3f);
        q1ORKN();
    }

    public final void q1ORKN() {
        mTWLV();
        uTIfLNK0();
        uYRSwDm();
    }

    public final void qLLw0g(Canvas canvas) {
        canvas.drawColor(0, PorterDuff.Mode.CLEAR);
        super.dispatchDraw(canvas);
    }

    public final Bitmap rJCQt16() {
        try {
            return oZ7qYn(getWidth(), getHeight());
        } catch (OutOfMemoryError unused) {
            for (StackTraceElement stackTraceElement : Thread.currentThread().getStackTrace()) {
                stackTraceElement.toString();
            }
            return null;
        }
    }

    public final boolean rjljd6i(Canvas canvas) {
        Bitmap bitmapRtsRj = rtsRj();
        Bitmap bitmapJAM6dcNA = jAM6dcNA();
        if (bitmapRtsRj == null || bitmapJAM6dcNA == null) {
            return false;
        }
        qLLw0g(new Canvas(bitmapRtsRj));
        canvas.drawBitmap(bitmapRtsRj, 0.0f, 0.0f, this.njNibPNp);
        zPJpxWz(new Canvas(bitmapJAM6dcNA));
        canvas.drawBitmap(bitmapJAM6dcNA, 0.0f, 0.0f, (Paint) null);
        return true;
    }

    public final Bitmap rtsRj() {
        if (this.fdmP9GD == null) {
            this.fdmP9GD = rJCQt16();
        }
        return this.fdmP9GD;
    }

    public void setAngle(N1vNRFSd n1vNRFSd) {
        this.gmzPK.eszJ2B0a = n1vNRFSd;
        q1ORKN();
    }

    public void setAutoStart(boolean z10) {
        this.vskcqLTQ = z10;
        q1ORKN();
    }

    public void setBaseAlpha(float f10) {
        this.njNibPNp.setAlpha((int) (dUI84(0.0f, 1.0f, f10) * 255.0f));
        q1ORKN();
    }

    public void setDropoff(float f10) {
        this.gmzPK.eLbhX59K = f10;
        q1ORKN();
    }

    public void setDuration(int i10) {
        this.pz7TsV = i10;
        q1ORKN();
    }

    public void setFixedHeight(int i10) {
        this.gmzPK.ivfTYNl = i10;
        q1ORKN();
    }

    public void setFixedWidth(int i10) {
        this.gmzPK.zDWsfFRp = i10;
        q1ORKN();
    }

    public void setIntensity(float f10) {
        this.gmzPK.osx7Pl0E = f10;
        q1ORKN();
    }

    public void setMaskShape(XbU7b xbU7b) {
        this.gmzPK.rjljd6i = xbU7b;
        q1ORKN();
    }

    public void setRelativeHeight(int i10) {
        this.gmzPK.oZ7qYn = i10;
        q1ORKN();
    }

    public void setRelativeWidth(int i10) {
        this.gmzPK.dUI84 = i10;
        q1ORKN();
    }

    public void setRepeatCount(int i10) {
        this.dNE3s = i10;
        q1ORKN();
    }

    public void setRepeatDelay(int i10) {
        this.i2VlO = i10;
        q1ORKN();
    }

    public void setRepeatMode(int i10) {
        this.zigsCJW = i10;
        q1ORKN();
    }

    public void setTilt(float f10) {
        this.gmzPK.aXYSYCVY = f10;
        q1ORKN();
    }

    public final void uTIfLNK0() {
        Bitmap bitmap = this.ytgMq;
        if (bitmap != null) {
            bitmap.recycle();
            this.ytgMq = null;
        }
    }

    public final void uYRSwDm() {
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

    public void yxejkub() {
        if (this.xnFvJEz) {
            return;
        }
        getShimmerAnimation().start();
        this.xnFvJEz = true;
    }

    public final void zPJpxWz(Canvas canvas) {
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

    public ShimmerFrameLayout(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public ShimmerFrameLayout(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        setWillNotDraw(false);
        this.gmzPK = new LNd998w();
        this.njNibPNp = new Paint();
        Paint paint = new Paint();
        this.vo5p9AUA = paint;
        paint.setAntiAlias(true);
        this.vo5p9AUA.setDither(true);
        this.vo5p9AUA.setFilterBitmap(true);
        this.vo5p9AUA.setXfermode(lw3QOa);
        oyaOvpOs();
        if (attributeSet != null) {
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, Jg4Z0Io9.ShimmerFrameLayout, 0, 0);
            try {
                int i11 = Jg4Z0Io9.ShimmerFrameLayout_auto_start;
                if (typedArrayObtainStyledAttributes.hasValue(i11)) {
                    setAutoStart(typedArrayObtainStyledAttributes.getBoolean(i11, false));
                }
                int i12 = Jg4Z0Io9.ShimmerFrameLayout_base_alpha;
                if (typedArrayObtainStyledAttributes.hasValue(i12)) {
                    setBaseAlpha(typedArrayObtainStyledAttributes.getFloat(i12, 0.0f));
                }
                int i13 = Jg4Z0Io9.ShimmerFrameLayout_shimmer_duration;
                if (typedArrayObtainStyledAttributes.hasValue(i13)) {
                    setDuration(typedArrayObtainStyledAttributes.getInt(i13, 0));
                }
                int i14 = Jg4Z0Io9.ShimmerFrameLayout_repeat_count;
                if (typedArrayObtainStyledAttributes.hasValue(i14)) {
                    setRepeatCount(typedArrayObtainStyledAttributes.getInt(i14, 0));
                }
                int i15 = Jg4Z0Io9.ShimmerFrameLayout_repeat_delay;
                if (typedArrayObtainStyledAttributes.hasValue(i15)) {
                    setRepeatDelay(typedArrayObtainStyledAttributes.getInt(i15, 0));
                }
                int i16 = Jg4Z0Io9.ShimmerFrameLayout_repeat_mode;
                if (typedArrayObtainStyledAttributes.hasValue(i16)) {
                    setRepeatMode(typedArrayObtainStyledAttributes.getInt(i16, 0));
                }
                int i17 = Jg4Z0Io9.ShimmerFrameLayout_angle;
                if (typedArrayObtainStyledAttributes.hasValue(i17)) {
                    int i18 = typedArrayObtainStyledAttributes.getInt(i17, 0);
                    if (i18 == 90) {
                        this.gmzPK.eszJ2B0a = N1vNRFSd.CW_90;
                    } else if (i18 == 180) {
                        this.gmzPK.eszJ2B0a = N1vNRFSd.CW_180;
                    } else if (i18 != 270) {
                        this.gmzPK.eszJ2B0a = N1vNRFSd.CW_0;
                    } else {
                        this.gmzPK.eszJ2B0a = N1vNRFSd.CW_270;
                    }
                }
                int i19 = Jg4Z0Io9.ShimmerFrameLayout_shape;
                if (typedArrayObtainStyledAttributes.hasValue(i19)) {
                    if (typedArrayObtainStyledAttributes.getInt(i19, 0) != 1) {
                        this.gmzPK.rjljd6i = XbU7b.LINEAR;
                    } else {
                        this.gmzPK.rjljd6i = XbU7b.RADIAL;
                    }
                }
                int i20 = Jg4Z0Io9.ShimmerFrameLayout_dropoff;
                if (typedArrayObtainStyledAttributes.hasValue(i20)) {
                    this.gmzPK.eLbhX59K = typedArrayObtainStyledAttributes.getFloat(i20, 0.0f);
                }
                int i21 = Jg4Z0Io9.ShimmerFrameLayout_fixed_width;
                if (typedArrayObtainStyledAttributes.hasValue(i21)) {
                    this.gmzPK.zDWsfFRp = typedArrayObtainStyledAttributes.getDimensionPixelSize(i21, 0);
                }
                int i22 = Jg4Z0Io9.ShimmerFrameLayout_fixed_height;
                if (typedArrayObtainStyledAttributes.hasValue(i22)) {
                    this.gmzPK.ivfTYNl = typedArrayObtainStyledAttributes.getDimensionPixelSize(i22, 0);
                }
                int i23 = Jg4Z0Io9.ShimmerFrameLayout_intensity;
                if (typedArrayObtainStyledAttributes.hasValue(i23)) {
                    this.gmzPK.osx7Pl0E = typedArrayObtainStyledAttributes.getFloat(i23, 0.0f);
                }
                int i24 = Jg4Z0Io9.ShimmerFrameLayout_relative_width;
                if (typedArrayObtainStyledAttributes.hasValue(i24)) {
                    this.gmzPK.dUI84 = typedArrayObtainStyledAttributes.getFloat(i24, 0.0f);
                }
                int i25 = Jg4Z0Io9.ShimmerFrameLayout_relative_height;
                if (typedArrayObtainStyledAttributes.hasValue(i25)) {
                    this.gmzPK.oZ7qYn = typedArrayObtainStyledAttributes.getFloat(i25, 0.0f);
                }
                int i26 = Jg4Z0Io9.ShimmerFrameLayout_tilt;
                if (typedArrayObtainStyledAttributes.hasValue(i26)) {
                    this.gmzPK.aXYSYCVY = typedArrayObtainStyledAttributes.getFloat(i26, 0.0f);
                }
            } finally {
                typedArrayObtainStyledAttributes.recycle();
            }
        }
    }
}
