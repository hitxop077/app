package com.paytmbank.walletnew.p2b.view.CustomView;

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
import com.paytmbank.walletnew.MsY3Fb1M;
import p497q7.SFMiYa;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public class P2BShimmerFrameLayout extends FrameLayout {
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
            P2BShimmerFrameLayout p2BShimmerFrameLayout = P2BShimmerFrameLayout.this;
            W7Cnq5 w7Cnq5 = p2BShimmerFrameLayout.zYD7SXW6;
            float f10 = 1.0f - fMax;
            p2BShimmerFrameLayout.setMaskOffsetX((int) ((w7Cnq5.eszJ2B0a * f10) + (w7Cnq5.eLbhX59K * fMax)));
            P2BShimmerFrameLayout p2BShimmerFrameLayout2 = P2BShimmerFrameLayout.this;
            W7Cnq5 w7Cnq6 = p2BShimmerFrameLayout2.zYD7SXW6;
            p2BShimmerFrameLayout2.setMaskOffsetY((int) ((w7Cnq6.aXYSYCVY * f10) + (w7Cnq6.zDWsfFRp * fMax)));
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

        public int[] aXYSYCVY() {
            return RFQ3AA8.eszJ2B0a[this.rjljd6i.ordinal()] != 2 ? new int[]{0, SFMiYa.QR_KEY_BLACK, SFMiYa.QR_KEY_BLACK, 0} : new int[]{SFMiYa.QR_KEY_BLACK, SFMiYa.QR_KEY_BLACK, 0};
        }

        public int eLbhX59K(int i10) {
            int i11 = this.zDWsfFRp;
            return i11 > 0 ? i11 : (int) (i10 * this.dUI84);
        }

        public int eszJ2B0a(int i10) {
            int i11 = this.ivfTYNl;
            return i11 > 0 ? i11 : (int) (i10 * this.oZ7qYn);
        }

        public float[] zDWsfFRp() {
            return RFQ3AA8.eszJ2B0a[this.rjljd6i.ordinal()] != 2 ? new float[]{Math.max(((1.0f - this.osx7Pl0E) - this.eLbhX59K) / 2.0f, 0.0f), Math.max((1.0f - this.osx7Pl0E) / 2.0f, 0.0f), Math.min((this.osx7Pl0E + 1.0f) / 2.0f, 1.0f), Math.min(((this.osx7Pl0E + 1.0f) + this.eLbhX59K) / 2.0f, 1.0f)} : new float[]{0.0f, Math.min(this.osx7Pl0E, 1.0f), Math.min(this.osx7Pl0E + this.eLbhX59K, 1.0f)};
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class MY3jR implements ViewTreeObserver.OnGlobalLayoutListener {
        public MY3jR() {
        }

        @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
        public void onGlobalLayout() {
            P2BShimmerFrameLayout p2BShimmerFrameLayout = P2BShimmerFrameLayout.this;
            boolean z10 = p2BShimmerFrameLayout.xnFvJEz;
            p2BShimmerFrameLayout.ivfTYNl();
            P2BShimmerFrameLayout p2BShimmerFrameLayout2 = P2BShimmerFrameLayout.this;
            if (p2BShimmerFrameLayout2.vskcqLTQ || z10) {
                p2BShimmerFrameLayout2.qLLw0g();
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
    }

    /* JADX INFO: compiled from: Obfuscated */
    public enum XbU7b {
        LINEAR,
        RADIAL
    }

    public P2BShimmerFrameLayout(Context context) {
        this(context, null, 0);
    }

    public static float eLbhX59K(float f10, float f11, float f12) {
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
        int iELbhX59K = this.gmzPK.eLbhX59K(getWidth());
        int iEszJ2B0a = this.gmzPK.eszJ2B0a(getHeight());
        Bitmap bitmapZDWsfFRp = zDWsfFRp(iELbhX59K, iEszJ2B0a);
        this.ytgMq = bitmapZDWsfFRp;
        if (bitmapZDWsfFRp == null) {
            return null;
        }
        Canvas canvas = new Canvas(this.ytgMq);
        if (RFQ3AA8.eszJ2B0a[this.gmzPK.rjljd6i.ordinal()] != 2) {
            int i13 = RFQ3AA8.aXYSYCVY[this.gmzPK.eszJ2B0a.ordinal()];
            int i14 = 0;
            if (i13 == 2) {
                i10 = 0;
                i11 = 0;
                i12 = 0;
                i14 = iEszJ2B0a;
            } else if (i13 == 3) {
                i12 = iELbhX59K;
                i10 = 0;
                i11 = 0;
            } else if (i13 != 4) {
                i10 = iELbhX59K;
                i11 = 0;
                i12 = 0;
            } else {
                i11 = iEszJ2B0a;
                i10 = 0;
                i12 = 0;
            }
            radialGradient = new LinearGradient(i12, i11, i10, i14, this.gmzPK.aXYSYCVY(), this.gmzPK.zDWsfFRp(), Shader.TileMode.REPEAT);
        } else {
            radialGradient = new RadialGradient(iELbhX59K / 2, iEszJ2B0a / 2, (float) (((double) Math.max(iELbhX59K, iEszJ2B0a)) / Math.sqrt(2.0d)), this.gmzPK.aXYSYCVY(), this.gmzPK.zDWsfFRp(), Shader.TileMode.REPEAT);
        }
        canvas.rotate(this.gmzPK.aXYSYCVY, iELbhX59K / 2, iEszJ2B0a / 2);
        Paint paint = new Paint();
        paint.setShader(radialGradient);
        int iSqrt = ((int) (Math.sqrt(2.0d) * ((double) Math.max(iELbhX59K, iEszJ2B0a)))) / 2;
        float f10 = -iSqrt;
        canvas.drawRect(f10, f10, iELbhX59K + iSqrt, iEszJ2B0a + iSqrt, paint);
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

    public static Bitmap zDWsfFRp(int i10, int i11) {
        try {
            return Bitmap.createBitmap(i10, i11, Bitmap.Config.ARGB_8888);
        } catch (OutOfMemoryError unused) {
            System.gc();
            return null;
        }
    }

    public final void dUI84() {
        Bitmap bitmap = this.ytgMq;
        if (bitmap != null) {
            bitmap.recycle();
            this.ytgMq = null;
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void dispatchDraw(Canvas canvas) {
        if (!this.xnFvJEz || getWidth() <= 0 || getHeight() <= 0) {
            super.dispatchDraw(canvas);
        } else {
            osx7Pl0E(canvas);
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

    public final void ivfTYNl() {
        q1ORKN();
        dUI84();
        rjljd6i();
    }

    public void mTWLV() {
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
        ivfTYNl();
    }

    public final void oZ7qYn(Canvas canvas) {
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
        q1ORKN();
        if (this.cOkM2 != null) {
            getViewTreeObserver().removeGlobalOnLayoutListener(this.cOkM2);
            this.cOkM2 = null;
        }
        super.onDetachedFromWindow();
    }

    public final boolean osx7Pl0E(Canvas canvas) {
        Bitmap bitmapYxejkub = yxejkub();
        Bitmap bitmapUYRSwDm = uYRSwDm();
        if (bitmapYxejkub == null || bitmapUYRSwDm == null) {
            return false;
        }
        zPJpxWz(new Canvas(bitmapYxejkub));
        canvas.drawBitmap(bitmapYxejkub, 0.0f, 0.0f, this.njNibPNp);
        oZ7qYn(new Canvas(bitmapUYRSwDm));
        canvas.drawBitmap(bitmapUYRSwDm, 0.0f, 0.0f, (Paint) null);
        return true;
    }

    public void q1ORKN() {
        ValueAnimator valueAnimator = this.sRtu3PUY;
        if (valueAnimator != null) {
            valueAnimator.end();
            this.sRtu3PUY.removeAllUpdateListeners();
            this.sRtu3PUY.cancel();
        }
        this.sRtu3PUY = null;
        this.xnFvJEz = false;
    }

    public void qLLw0g() {
        if (this.xnFvJEz) {
            return;
        }
        getShimmerAnimation().start();
        this.xnFvJEz = true;
    }

    public final void rjljd6i() {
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

    public void setAngle(N1vNRFSd n1vNRFSd) {
        this.gmzPK.eszJ2B0a = n1vNRFSd;
        ivfTYNl();
    }

    public void setAutoStart(boolean z10) {
        this.vskcqLTQ = z10;
        ivfTYNl();
    }

    public void setBaseAlpha(float f10) {
        this.njNibPNp.setAlpha((int) (eLbhX59K(0.0f, 1.0f, f10) * 255.0f));
        ivfTYNl();
    }

    public void setDropoff(float f10) {
        this.gmzPK.eLbhX59K = f10;
        ivfTYNl();
    }

    public void setDuration(int i10) {
        this.pz7TsV = i10;
        ivfTYNl();
    }

    public void setFixedHeight(int i10) {
        this.gmzPK.ivfTYNl = i10;
        ivfTYNl();
    }

    public void setFixedWidth(int i10) {
        this.gmzPK.zDWsfFRp = i10;
        ivfTYNl();
    }

    public void setIntensity(float f10) {
        this.gmzPK.osx7Pl0E = f10;
        ivfTYNl();
    }

    public void setMaskShape(XbU7b xbU7b) {
        this.gmzPK.rjljd6i = xbU7b;
        ivfTYNl();
    }

    public void setRelativeHeight(int i10) {
        this.gmzPK.oZ7qYn = i10;
        ivfTYNl();
    }

    public void setRelativeWidth(int i10) {
        this.gmzPK.dUI84 = i10;
        ivfTYNl();
    }

    public void setRepeatCount(int i10) {
        this.dNE3s = i10;
        ivfTYNl();
    }

    public void setRepeatDelay(int i10) {
        this.i2VlO = i10;
        ivfTYNl();
    }

    public void setRepeatMode(int i10) {
        this.zigsCJW = i10;
        ivfTYNl();
    }

    public void setTilt(float f10) {
        this.gmzPK.aXYSYCVY = f10;
        ivfTYNl();
    }

    public final Bitmap uTIfLNK0() {
        try {
            return zDWsfFRp(getWidth(), getHeight());
        } catch (OutOfMemoryError unused) {
            for (StackTraceElement stackTraceElement : Thread.currentThread().getStackTrace()) {
                stackTraceElement.toString();
            }
            return null;
        }
    }

    public final Bitmap uYRSwDm() {
        if (this.xINpNt2d == null) {
            this.xINpNt2d = uTIfLNK0();
        }
        return this.xINpNt2d;
    }

    public final Bitmap yxejkub() {
        if (this.fdmP9GD == null) {
            this.fdmP9GD = uTIfLNK0();
        }
        return this.fdmP9GD;
    }

    public final void zPJpxWz(Canvas canvas) {
        canvas.drawColor(0, PorterDuff.Mode.CLEAR);
        super.dispatchDraw(canvas);
    }

    public P2BShimmerFrameLayout(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public P2BShimmerFrameLayout(Context context, AttributeSet attributeSet, int i10) {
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
        mTWLV();
        if (attributeSet != null) {
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, MsY3Fb1M.ShimmerFrameLayout, 0, 0);
            try {
                int i11 = MsY3Fb1M.ShimmerFrameLayout_auto_start;
                if (typedArrayObtainStyledAttributes.hasValue(i11)) {
                    setAutoStart(typedArrayObtainStyledAttributes.getBoolean(i11, false));
                }
                int i12 = MsY3Fb1M.ShimmerFrameLayout_base_alpha;
                if (typedArrayObtainStyledAttributes.hasValue(i12)) {
                    setBaseAlpha(typedArrayObtainStyledAttributes.getFloat(i12, 0.0f));
                }
                int i13 = MsY3Fb1M.ShimmerFrameLayout_shimmer_duration;
                if (typedArrayObtainStyledAttributes.hasValue(i13)) {
                    setDuration(typedArrayObtainStyledAttributes.getInt(i13, 0));
                }
                int i14 = MsY3Fb1M.ShimmerFrameLayout_repeat_count;
                if (typedArrayObtainStyledAttributes.hasValue(i14)) {
                    setRepeatCount(typedArrayObtainStyledAttributes.getInt(i14, 0));
                }
                int i15 = MsY3Fb1M.ShimmerFrameLayout_repeat_delay;
                if (typedArrayObtainStyledAttributes.hasValue(i15)) {
                    setRepeatDelay(typedArrayObtainStyledAttributes.getInt(i15, 0));
                }
                int i16 = MsY3Fb1M.ShimmerFrameLayout_repeat_mode;
                if (typedArrayObtainStyledAttributes.hasValue(i16)) {
                    setRepeatMode(typedArrayObtainStyledAttributes.getInt(i16, 0));
                }
                int i17 = MsY3Fb1M.ShimmerFrameLayout_angle;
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
                int i19 = MsY3Fb1M.ShimmerFrameLayout_shape;
                if (typedArrayObtainStyledAttributes.hasValue(i19)) {
                    if (typedArrayObtainStyledAttributes.getInt(i19, 0) != 1) {
                        this.gmzPK.rjljd6i = XbU7b.LINEAR;
                    } else {
                        this.gmzPK.rjljd6i = XbU7b.RADIAL;
                    }
                }
                int i20 = MsY3Fb1M.ShimmerFrameLayout_dropoff;
                if (typedArrayObtainStyledAttributes.hasValue(i20)) {
                    this.gmzPK.eLbhX59K = typedArrayObtainStyledAttributes.getFloat(i20, 0.0f);
                }
                int i21 = MsY3Fb1M.ShimmerFrameLayout_fixed_width;
                if (typedArrayObtainStyledAttributes.hasValue(i21)) {
                    this.gmzPK.zDWsfFRp = typedArrayObtainStyledAttributes.getDimensionPixelSize(i21, 0);
                }
                int i22 = MsY3Fb1M.ShimmerFrameLayout_fixed_height;
                if (typedArrayObtainStyledAttributes.hasValue(i22)) {
                    this.gmzPK.ivfTYNl = typedArrayObtainStyledAttributes.getDimensionPixelSize(i22, 0);
                }
                int i23 = MsY3Fb1M.ShimmerFrameLayout_intensity;
                if (typedArrayObtainStyledAttributes.hasValue(i23)) {
                    this.gmzPK.osx7Pl0E = typedArrayObtainStyledAttributes.getFloat(i23, 0.0f);
                }
                int i24 = MsY3Fb1M.ShimmerFrameLayout_relative_width;
                if (typedArrayObtainStyledAttributes.hasValue(i24)) {
                    this.gmzPK.dUI84 = typedArrayObtainStyledAttributes.getFloat(i24, 0.0f);
                }
                int i25 = MsY3Fb1M.ShimmerFrameLayout_relative_height;
                if (typedArrayObtainStyledAttributes.hasValue(i25)) {
                    this.gmzPK.oZ7qYn = typedArrayObtainStyledAttributes.getFloat(i25, 0.0f);
                }
                int i26 = MsY3Fb1M.ShimmerFrameLayout_tilt;
                if (typedArrayObtainStyledAttributes.hasValue(i26)) {
                    this.gmzPK.aXYSYCVY = typedArrayObtainStyledAttributes.getFloat(i26, 0.0f);
                }
            } finally {
                typedArrayObtainStyledAttributes.recycle();
            }
        }
    }
}
