package net.one97.paytm.pluginupi.common.widget;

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
import net.one97.paytm.pluginupi.common.utils.O0DWnU;
import p363lp.JQAVH;
import p497q7.SFMiYa;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
public class UpiPluginShimmerFrameLayout extends FrameLayout {
    public static final PorterDuffXfermode lw3QOa = new PorterDuffXfermode(PorterDuff.Mode.DST_IN);
    public int bBHqyf;
    public int cOkM2;
    public int ca3iT;
    public boolean dNE3s;
    public XbU7b fdmP9GD;
    public final Paint gmzPK;
    public int i2VlO;
    public ValueAnimator njNibPNp;
    public Bitmap pz7TsV;
    public boolean sRtu3PUY;
    public Bitmap vo5p9AUA;
    public Bitmap vskcqLTQ;
    public final RFQ3AA8 xINpNt2d;
    public int xnFvJEz;
    public ViewTreeObserver.OnGlobalLayoutListener ytgMq;
    public final Paint zYD7SXW6;
    public int zigsCJW;

    /* JADX INFO: compiled from: Obfuscated */
    public class AAnYcst implements ValueAnimator.AnimatorUpdateListener {
        public AAnYcst() {
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            float fMax = Math.max(0.0f, Math.min(1.0f, ((Float) valueAnimator.getAnimatedValue()).floatValue()));
            UpiPluginShimmerFrameLayout upiPluginShimmerFrameLayout = UpiPluginShimmerFrameLayout.this;
            float f10 = 1.0f - fMax;
            upiPluginShimmerFrameLayout.setMaskOffsetX((int) ((upiPluginShimmerFrameLayout.fdmP9GD.eszJ2B0a * f10) + (UpiPluginShimmerFrameLayout.this.fdmP9GD.eLbhX59K * fMax)));
            UpiPluginShimmerFrameLayout upiPluginShimmerFrameLayout2 = UpiPluginShimmerFrameLayout.this;
            upiPluginShimmerFrameLayout2.setMaskOffsetY((int) ((upiPluginShimmerFrameLayout2.fdmP9GD.aXYSYCVY * f10) + (UpiPluginShimmerFrameLayout.this.fdmP9GD.zDWsfFRp * fMax)));
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public enum LNd998w {
        CW_0,
        CW_90,
        CW_180,
        CW_270
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class MY3jR implements ViewTreeObserver.OnGlobalLayoutListener {
        public MY3jR() {
        }

        @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
        public void onGlobalLayout() {
            boolean z10 = UpiPluginShimmerFrameLayout.this.sRtu3PUY;
            UpiPluginShimmerFrameLayout.this.q1ORKN();
            if (UpiPluginShimmerFrameLayout.this.dNE3s || z10) {
                UpiPluginShimmerFrameLayout.this.yxejkub();
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public enum N1vNRFSd {
        LINEAR,
        RADIAL
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static class RFQ3AA8 {
        public float aXYSYCVY;
        public float dUI84;
        public float eLbhX59K;
        public LNd998w eszJ2B0a;
        public int ivfTYNl;
        public float oZ7qYn;
        public float osx7Pl0E;
        public N1vNRFSd rjljd6i;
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

        public RFQ3AA8() {
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static class XbU7b {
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

        public XbU7b() {
        }
    }

    public UpiPluginShimmerFrameLayout(Context context) {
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
        Bitmap bitmap = this.vo5p9AUA;
        if (bitmap != null) {
            return bitmap;
        }
        int iZDWsfFRp = this.xINpNt2d.zDWsfFRp(getWidth());
        int iELbhX59K = this.xINpNt2d.eLbhX59K(getHeight());
        Bitmap bitmapOZ7qYn = oZ7qYn(iZDWsfFRp, iELbhX59K);
        this.vo5p9AUA = bitmapOZ7qYn;
        if (bitmapOZ7qYn == null) {
            return null;
        }
        Canvas canvas = new Canvas(this.vo5p9AUA);
        if (this.xINpNt2d.rjljd6i.ordinal() != 1) {
            int iOrdinal = this.xINpNt2d.eszJ2B0a.ordinal();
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
            radialGradient = new LinearGradient(i13, i11, i12, i10, this.xINpNt2d.eszJ2B0a(), this.xINpNt2d.aXYSYCVY(), Shader.TileMode.REPEAT);
        } else {
            radialGradient = new RadialGradient(iZDWsfFRp / 2, iELbhX59K / 2, (float) (((double) Math.max(iZDWsfFRp, iELbhX59K)) / Math.sqrt(2.0d)), this.xINpNt2d.eszJ2B0a(), this.xINpNt2d.aXYSYCVY(), Shader.TileMode.REPEAT);
        }
        canvas.rotate(this.xINpNt2d.aXYSYCVY, iZDWsfFRp / 2, iELbhX59K / 2);
        Paint paint = new Paint();
        paint.setShader(radialGradient);
        int iSqrt = ((int) (Math.sqrt(2.0d) * ((double) Math.max(iZDWsfFRp, iELbhX59K)))) / 2;
        float f10 = -iSqrt;
        canvas.drawRect(f10, f10, iZDWsfFRp + iSqrt, iELbhX59K + iSqrt, paint);
        return this.vo5p9AUA;
    }

    private Animator getShimmerAnimation() {
        ValueAnimator valueAnimator = this.njNibPNp;
        if (valueAnimator != null) {
            return valueAnimator;
        }
        int width = getWidth();
        int height = getHeight();
        this.xINpNt2d.rjljd6i.ordinal();
        int iOrdinal = this.xINpNt2d.eszJ2B0a.ordinal();
        if (iOrdinal == 1) {
            this.fdmP9GD.eszJ2B0a(0, -height, 0, height);
        } else if (iOrdinal == 2) {
            this.fdmP9GD.eszJ2B0a(width, 0, -width, 0);
        } else if (iOrdinal != 3) {
            this.fdmP9GD.eszJ2B0a(-width, 0, width, 0);
        } else {
            this.fdmP9GD.eszJ2B0a(0, height, 0, -height);
        }
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, (this.ca3iT / this.i2VlO) + 1.0f);
        this.njNibPNp = valueAnimatorOfFloat;
        valueAnimatorOfFloat.setDuration(this.i2VlO + this.ca3iT);
        this.njNibPNp.setRepeatCount(this.zigsCJW);
        this.njNibPNp.setRepeatMode(this.bBHqyf);
        this.njNibPNp.addUpdateListener(new AAnYcst());
        return this.njNibPNp;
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
        if (this.xnFvJEz == i10) {
            return;
        }
        this.xnFvJEz = i10;
        invalidate();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setMaskOffsetY(int i10) {
        if (this.cOkM2 == i10) {
            return;
        }
        this.cOkM2 = i10;
        invalidate();
    }

    @Override // android.view.ViewGroup, android.view.View
    public void dispatchDraw(Canvas canvas) {
        if (!this.sRtu3PUY || getWidth() <= 0 || getHeight() <= 0) {
            super.dispatchDraw(canvas);
        } else {
            rjljd6i(canvas);
        }
    }

    public LNd998w getAngle() {
        return this.xINpNt2d.eszJ2B0a;
    }

    public float getBaseAlpha() {
        return this.gmzPK.getAlpha() / 255.0f;
    }

    public float getDropoff() {
        return this.xINpNt2d.eLbhX59K;
    }

    public int getDuration() {
        return this.i2VlO;
    }

    public int getFixedHeight() {
        return this.xINpNt2d.ivfTYNl;
    }

    public int getFixedWidth() {
        return this.xINpNt2d.zDWsfFRp;
    }

    public float getIntensity() {
        return this.xINpNt2d.osx7Pl0E;
    }

    public N1vNRFSd getMaskShape() {
        return this.xINpNt2d.rjljd6i;
    }

    public float getRelativeHeight() {
        return this.xINpNt2d.oZ7qYn;
    }

    public float getRelativeWidth() {
        return this.xINpNt2d.dUI84;
    }

    public int getRepeatCount() {
        return this.zigsCJW;
    }

    public int getRepeatDelay() {
        return this.ca3iT;
    }

    public int getRepeatMode() {
        return this.bBHqyf;
    }

    public float getTilt() {
        return this.xINpNt2d.aXYSYCVY;
    }

    public final Bitmap jAM6dcNA() {
        if (this.vskcqLTQ == null) {
            this.vskcqLTQ = rJCQt16();
        }
        return this.vskcqLTQ;
    }

    public void mTWLV() {
        ValueAnimator valueAnimator = this.njNibPNp;
        if (valueAnimator != null) {
            valueAnimator.end();
            this.njNibPNp.removeAllUpdateListeners();
            this.njNibPNp.cancel();
        }
        this.njNibPNp = null;
        this.sRtu3PUY = false;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (this.ytgMq == null) {
            this.ytgMq = getLayoutListener();
        }
        getViewTreeObserver().addOnGlobalLayoutListener(this.ytgMq);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        mTWLV();
        if (this.ytgMq != null) {
            getViewTreeObserver().removeGlobalOnLayoutListener(this.ytgMq);
            this.ytgMq = null;
        }
        super.onDetachedFromWindow();
    }

    public void oyaOvpOs() {
        setAutoStart(false);
        setDuration(1000);
        setRepeatCount(-1);
        setRepeatDelay(0);
        setRepeatMode(1);
        RFQ3AA8 rfq3aa8 = this.xINpNt2d;
        rfq3aa8.eszJ2B0a = LNd998w.CW_0;
        rfq3aa8.rjljd6i = N1vNRFSd.LINEAR;
        rfq3aa8.eLbhX59K = 0.5f;
        rfq3aa8.zDWsfFRp = 0;
        rfq3aa8.ivfTYNl = 0;
        rfq3aa8.osx7Pl0E = 0.0f;
        rfq3aa8.dUI84 = 1.0f;
        rfq3aa8.oZ7qYn = 1.0f;
        rfq3aa8.aXYSYCVY = 20.0f;
        this.fdmP9GD = new XbU7b();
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
        int width = getWidth();
        int height = getHeight();
        try {
            return oZ7qYn(width, height);
        } catch (OutOfMemoryError unused) {
            StringBuilder sb2 = new StringBuilder("ShimmerFrameLayout failed to create working bitmap");
            sb2.append(" (width = ");
            sb2.append(width);
            sb2.append(", height = ");
            sb2.append(height);
            sb2.append(")\n\n");
            for (StackTraceElement stackTraceElement : Thread.currentThread().getStackTrace()) {
                sb2.append(stackTraceElement.toString());
                sb2.append("\n");
            }
            O0DWnU.eszJ2B0a("ShimmerFrameLayout", sb2.toString());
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
        canvas.drawBitmap(bitmapRtsRj, 0.0f, 0.0f, this.gmzPK);
        zPJpxWz(new Canvas(bitmapJAM6dcNA));
        canvas.drawBitmap(bitmapJAM6dcNA, 0.0f, 0.0f, (Paint) null);
        return true;
    }

    public final Bitmap rtsRj() {
        if (this.pz7TsV == null) {
            this.pz7TsV = rJCQt16();
        }
        return this.pz7TsV;
    }

    public void setAngle(LNd998w lNd998w) {
        this.xINpNt2d.eszJ2B0a = lNd998w;
        q1ORKN();
    }

    public void setAutoStart(boolean z10) {
        this.dNE3s = z10;
        q1ORKN();
    }

    public void setBaseAlpha(float f10) {
        Paint paint = this.gmzPK;
        if (paint != null) {
            paint.setAlpha((int) (dUI84(0.0f, 1.0f, f10) * 255.0f));
        }
        q1ORKN();
    }

    public void setDropoff(float f10) {
        this.xINpNt2d.eLbhX59K = f10;
        q1ORKN();
    }

    public void setDuration(int i10) {
        this.i2VlO = i10;
        q1ORKN();
    }

    public void setFixedHeight(int i10) {
        this.xINpNt2d.ivfTYNl = i10;
        q1ORKN();
    }

    public void setFixedWidth(int i10) {
        this.xINpNt2d.zDWsfFRp = i10;
        q1ORKN();
    }

    public void setIntensity(float f10) {
        RFQ3AA8 rfq3aa8 = this.xINpNt2d;
        if (rfq3aa8 != null) {
            rfq3aa8.osx7Pl0E = f10;
        }
        q1ORKN();
    }

    public void setMaskShape(N1vNRFSd n1vNRFSd) {
        this.xINpNt2d.rjljd6i = n1vNRFSd;
        q1ORKN();
    }

    public void setRelativeHeight(int i10) {
        this.xINpNt2d.oZ7qYn = i10;
        q1ORKN();
    }

    public void setRelativeWidth(int i10) {
        this.xINpNt2d.dUI84 = i10;
        q1ORKN();
    }

    public void setRepeatCount(int i10) {
        this.zigsCJW = i10;
        q1ORKN();
    }

    public void setRepeatDelay(int i10) {
        this.ca3iT = i10;
        q1ORKN();
    }

    public void setRepeatMode(int i10) {
        this.bBHqyf = i10;
        q1ORKN();
    }

    public void setTilt(float f10) {
        this.xINpNt2d.aXYSYCVY = f10;
        q1ORKN();
    }

    public final void uTIfLNK0() {
        Bitmap bitmap = this.vo5p9AUA;
        if (bitmap != null) {
            bitmap.recycle();
            this.vo5p9AUA = null;
        }
    }

    public final void uYRSwDm() {
        Bitmap bitmap = this.pz7TsV;
        if (bitmap != null) {
            bitmap.recycle();
            this.pz7TsV = null;
        }
        Bitmap bitmap2 = this.vskcqLTQ;
        if (bitmap2 != null) {
            bitmap2.recycle();
            this.vskcqLTQ = null;
        }
    }

    public void yxejkub() {
        if (this.sRtu3PUY) {
            return;
        }
        getShimmerAnimation().start();
        this.sRtu3PUY = true;
    }

    public final void zPJpxWz(Canvas canvas) {
        Bitmap maskBitmap = getMaskBitmap();
        if (maskBitmap == null) {
            return;
        }
        int i10 = this.xnFvJEz;
        canvas.clipRect(i10, this.cOkM2, maskBitmap.getWidth() + i10, this.cOkM2 + maskBitmap.getHeight());
        canvas.drawColor(0, PorterDuff.Mode.CLEAR);
        super.dispatchDraw(canvas);
        canvas.drawBitmap(maskBitmap, this.xnFvJEz, this.cOkM2, this.zYD7SXW6);
    }

    public UpiPluginShimmerFrameLayout(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public UpiPluginShimmerFrameLayout(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        setWillNotDraw(false);
        RFQ3AA8 rfq3aa8 = new RFQ3AA8();
        this.xINpNt2d = rfq3aa8;
        this.gmzPK = new Paint();
        Paint paint = new Paint();
        this.zYD7SXW6 = paint;
        paint.setAntiAlias(true);
        paint.setDither(true);
        paint.setFilterBitmap(true);
        paint.setXfermode(lw3QOa);
        oyaOvpOs();
        if (attributeSet != null) {
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, JQAVH.ShimmerFrameLayout, 0, 0);
            try {
                int i11 = JQAVH.ShimmerFrameLayout_auto_start;
                if (typedArrayObtainStyledAttributes.hasValue(i11)) {
                    setAutoStart(typedArrayObtainStyledAttributes.getBoolean(i11, false));
                }
                int i12 = JQAVH.ShimmerFrameLayout_base_alpha;
                if (typedArrayObtainStyledAttributes.hasValue(i12)) {
                    setBaseAlpha(typedArrayObtainStyledAttributes.getFloat(i12, 0.0f));
                }
                int i13 = JQAVH.ShimmerFrameLayout_shimmer_duration;
                if (typedArrayObtainStyledAttributes.hasValue(i13)) {
                    setDuration(typedArrayObtainStyledAttributes.getInt(i13, 0));
                }
                int i14 = JQAVH.ShimmerFrameLayout_repeat_count;
                if (typedArrayObtainStyledAttributes.hasValue(i14)) {
                    setRepeatCount(typedArrayObtainStyledAttributes.getInt(i14, 0));
                }
                int i15 = JQAVH.ShimmerFrameLayout_repeat_delay;
                if (typedArrayObtainStyledAttributes.hasValue(i15)) {
                    setRepeatDelay(typedArrayObtainStyledAttributes.getInt(i15, 0));
                }
                int i16 = JQAVH.ShimmerFrameLayout_repeat_mode;
                if (typedArrayObtainStyledAttributes.hasValue(i16)) {
                    setRepeatMode(typedArrayObtainStyledAttributes.getInt(i16, 0));
                }
                int i17 = JQAVH.ShimmerFrameLayout_angle;
                if (typedArrayObtainStyledAttributes.hasValue(i17)) {
                    int i18 = typedArrayObtainStyledAttributes.getInt(i17, 0);
                    if (i18 == 90) {
                        rfq3aa8.eszJ2B0a = LNd998w.CW_90;
                    } else if (i18 == 180) {
                        rfq3aa8.eszJ2B0a = LNd998w.CW_180;
                    } else if (i18 != 270) {
                        rfq3aa8.eszJ2B0a = LNd998w.CW_0;
                    } else {
                        rfq3aa8.eszJ2B0a = LNd998w.CW_270;
                    }
                }
                int i19 = JQAVH.ShimmerFrameLayout_shape;
                if (typedArrayObtainStyledAttributes.hasValue(i19)) {
                    if (typedArrayObtainStyledAttributes.getInt(i19, 0) != 1) {
                        rfq3aa8.rjljd6i = N1vNRFSd.LINEAR;
                    } else {
                        rfq3aa8.rjljd6i = N1vNRFSd.RADIAL;
                    }
                }
                int i20 = JQAVH.ShimmerFrameLayout_dropoff;
                if (typedArrayObtainStyledAttributes.hasValue(i20)) {
                    rfq3aa8.eLbhX59K = typedArrayObtainStyledAttributes.getFloat(i20, 0.0f);
                }
                int i21 = JQAVH.ShimmerFrameLayout_fixed_width;
                if (typedArrayObtainStyledAttributes.hasValue(i21)) {
                    rfq3aa8.zDWsfFRp = typedArrayObtainStyledAttributes.getDimensionPixelSize(i21, 0);
                }
                int i22 = JQAVH.ShimmerFrameLayout_fixed_height;
                if (typedArrayObtainStyledAttributes.hasValue(i22)) {
                    rfq3aa8.ivfTYNl = typedArrayObtainStyledAttributes.getDimensionPixelSize(i22, 0);
                }
                int i23 = JQAVH.ShimmerFrameLayout_intensity;
                if (typedArrayObtainStyledAttributes.hasValue(i23)) {
                    rfq3aa8.osx7Pl0E = typedArrayObtainStyledAttributes.getFloat(i23, 0.0f);
                }
                int i24 = JQAVH.ShimmerFrameLayout_relative_width;
                if (typedArrayObtainStyledAttributes.hasValue(i24)) {
                    rfq3aa8.dUI84 = typedArrayObtainStyledAttributes.getFloat(i24, 0.0f);
                }
                int i25 = JQAVH.ShimmerFrameLayout_relative_height;
                if (typedArrayObtainStyledAttributes.hasValue(i25)) {
                    rfq3aa8.oZ7qYn = typedArrayObtainStyledAttributes.getFloat(i25, 0.0f);
                }
                int i26 = JQAVH.ShimmerFrameLayout_tilt;
                if (typedArrayObtainStyledAttributes.hasValue(i26)) {
                    rfq3aa8.aXYSYCVY = typedArrayObtainStyledAttributes.getFloat(i26, 0.0f);
                }
            } finally {
                typedArrayObtainStyledAttributes.recycle();
            }
        }
    }
}
