package androidx.constraintlayout.utils.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Outline;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Shader;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.text.Layout;
import android.text.TextPaint;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewOutlineProvider;
import androidx.constraintlayout.widget.XbU7b;
import etmafb.RFQ3AA8;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public class MotionLabel extends View implements RFQ3AA8 {
    public Layout aunfN;
    public int bBHqyf;
    public int c7YX1WU9;
    public String cOkM2;
    public int ca3iT;
    public RectF dNE3s;
    public float dUMDR3;
    public float egwiL;
    public float fdmP9GD;
    public Matrix gWHlGdCk;
    public int gmzPK;
    public String gzG2nSGx;
    public float hPPIn;
    public float i2VlO;
    public float iAc5tE;
    public Rect iKLSkMU1;
    public float jac3rpKK;
    public float jjhZYMmG;
    public int kEFka3;
    public Paint kTQyJgB;
    public int lw3QOa;
    public int lxTJQA;
    public float mmRtg;
    public int nhkrxQ;
    public TextPaint njNibPNp;
    public Paint pl7gz;
    public ViewOutlineProvider pz7TsV;
    public float qIFPdAS;
    public int qLTwSRg;
    public int qfNLGfG;
    public float rIHX3;
    public BitmapShader rNBr2J6;
    public float rVVCuD;
    public boolean sRtu3PUY;
    public Drawable tEbMphw;
    public Bitmap tsE7SX;
    public boolean unpHX;
    public float utI2b6;
    public Path vo5p9AUA;
    public float vskcqLTQ;
    public Matrix vzUOf;
    public float xDFeab8G;
    public boolean xINpNt2d;
    public float xnFvJEz;
    public Rect ytgMq;
    public int zYD7SXW6;
    public float zigsCJW;

    /* JADX INFO: compiled from: Obfuscated */
    public class AAnYcst extends ViewOutlineProvider {
        public AAnYcst() {
        }

        @Override // android.view.ViewOutlineProvider
        public void getOutline(View view, Outline outline) {
            outline.setRoundRect(0, 0, MotionLabel.this.getWidth(), MotionLabel.this.getHeight(), MotionLabel.this.vskcqLTQ);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class MY3jR extends ViewOutlineProvider {
        public MY3jR() {
        }

        @Override // android.view.ViewOutlineProvider
        public void getOutline(View view, Outline outline) {
            int width = MotionLabel.this.getWidth();
            int height = MotionLabel.this.getHeight();
            outline.setRoundRect(0, 0, width, height, (Math.min(width, height) * MotionLabel.this.fdmP9GD) / 2.0f);
        }
    }

    public MotionLabel(Context context) {
        super(context);
        this.njNibPNp = new TextPaint();
        this.vo5p9AUA = new Path();
        this.gmzPK = 65535;
        this.zYD7SXW6 = 65535;
        this.xINpNt2d = false;
        this.fdmP9GD = 0.0f;
        this.vskcqLTQ = Float.NaN;
        this.i2VlO = 48.0f;
        this.zigsCJW = Float.NaN;
        this.xnFvJEz = 0.0f;
        this.cOkM2 = "Hello World";
        this.sRtu3PUY = true;
        this.ytgMq = new Rect();
        this.lw3QOa = 1;
        this.qLTwSRg = 1;
        this.kEFka3 = 1;
        this.nhkrxQ = 1;
        this.lxTJQA = 8388659;
        this.c7YX1WU9 = 0;
        this.unpHX = false;
        this.mmRtg = Float.NaN;
        this.iAc5tE = Float.NaN;
        this.jjhZYMmG = 0.0f;
        this.xDFeab8G = 0.0f;
        this.kTQyJgB = new Paint();
        this.qfNLGfG = 0;
        this.utI2b6 = Float.NaN;
        this.qIFPdAS = Float.NaN;
        this.rIHX3 = Float.NaN;
        this.rVVCuD = Float.NaN;
        dUI84(context, null);
    }

    private float getHorizontalOffset() {
        float f10 = Float.isNaN(this.zigsCJW) ? 1.0f : this.i2VlO / this.zigsCJW;
        TextPaint textPaint = this.njNibPNp;
        String str = this.cOkM2;
        return (((((Float.isNaN(this.egwiL) ? getMeasuredWidth() : this.egwiL) - getPaddingLeft()) - getPaddingRight()) - (f10 * textPaint.measureText(str, 0, str.length()))) * (this.jjhZYMmG + 1.0f)) / 2.0f;
    }

    private float getVerticalOffset() {
        float f10 = Float.isNaN(this.zigsCJW) ? 1.0f : this.i2VlO / this.zigsCJW;
        Paint.FontMetrics fontMetrics = this.njNibPNp.getFontMetrics();
        float measuredHeight = ((Float.isNaN(this.hPPIn) ? getMeasuredHeight() : this.hPPIn) - getPaddingTop()) - getPaddingBottom();
        float f11 = fontMetrics.descent;
        float f12 = fontMetrics.ascent;
        return (((measuredHeight - ((f11 - f12) * f10)) * (1.0f - this.xDFeab8G)) / 2.0f) - (f10 * f12);
    }

    public final void dUI84(Context context, AttributeSet attributeSet) {
        rjljd6i(context, attributeSet);
        if (attributeSet != null) {
            TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, XbU7b.MotionLabel);
            int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
            for (int i10 = 0; i10 < indexCount; i10++) {
                int index = typedArrayObtainStyledAttributes.getIndex(i10);
                if (index == XbU7b.MotionLabel_android_text) {
                    setText(typedArrayObtainStyledAttributes.getText(index));
                } else if (index == XbU7b.MotionLabel_android_fontFamily) {
                    this.gzG2nSGx = typedArrayObtainStyledAttributes.getString(index);
                } else if (index == XbU7b.MotionLabel_scaleFromTextSize) {
                    this.zigsCJW = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, (int) this.zigsCJW);
                } else if (index == XbU7b.MotionLabel_android_textSize) {
                    this.i2VlO = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, (int) this.i2VlO);
                } else if (index == XbU7b.MotionLabel_android_textStyle) {
                    this.ca3iT = typedArrayObtainStyledAttributes.getInt(index, this.ca3iT);
                } else if (index == XbU7b.MotionLabel_android_typeface) {
                    this.bBHqyf = typedArrayObtainStyledAttributes.getInt(index, this.bBHqyf);
                } else if (index == XbU7b.MotionLabel_android_textColor) {
                    this.gmzPK = typedArrayObtainStyledAttributes.getColor(index, this.gmzPK);
                } else if (index == XbU7b.MotionLabel_borderRound) {
                    float dimension = typedArrayObtainStyledAttributes.getDimension(index, this.vskcqLTQ);
                    this.vskcqLTQ = dimension;
                    setRound(dimension);
                } else if (index == XbU7b.MotionLabel_borderRoundPercent) {
                    float f10 = typedArrayObtainStyledAttributes.getFloat(index, this.fdmP9GD);
                    this.fdmP9GD = f10;
                    setRoundPercent(f10);
                } else if (index == XbU7b.MotionLabel_android_gravity) {
                    setGravity(typedArrayObtainStyledAttributes.getInt(index, -1));
                } else if (index == XbU7b.MotionLabel_android_autoSizeTextType) {
                    this.c7YX1WU9 = typedArrayObtainStyledAttributes.getInt(index, 0);
                } else if (index == XbU7b.MotionLabel_textOutlineColor) {
                    this.zYD7SXW6 = typedArrayObtainStyledAttributes.getInt(index, this.zYD7SXW6);
                    this.xINpNt2d = true;
                } else if (index == XbU7b.MotionLabel_textOutlineThickness) {
                    this.xnFvJEz = typedArrayObtainStyledAttributes.getDimension(index, this.xnFvJEz);
                    this.xINpNt2d = true;
                } else if (index == XbU7b.MotionLabel_textBackground) {
                    this.tEbMphw = typedArrayObtainStyledAttributes.getDrawable(index);
                    this.xINpNt2d = true;
                } else if (index == XbU7b.MotionLabel_textBackgroundPanX) {
                    this.utI2b6 = typedArrayObtainStyledAttributes.getFloat(index, this.utI2b6);
                } else if (index == XbU7b.MotionLabel_textBackgroundPanY) {
                    this.qIFPdAS = typedArrayObtainStyledAttributes.getFloat(index, this.qIFPdAS);
                } else if (index == XbU7b.MotionLabel_textPanX) {
                    this.jjhZYMmG = typedArrayObtainStyledAttributes.getFloat(index, this.jjhZYMmG);
                } else if (index == XbU7b.MotionLabel_textPanY) {
                    this.xDFeab8G = typedArrayObtainStyledAttributes.getFloat(index, this.xDFeab8G);
                } else if (index == XbU7b.MotionLabel_textBackgroundRotate) {
                    this.rVVCuD = typedArrayObtainStyledAttributes.getFloat(index, this.rVVCuD);
                } else if (index == XbU7b.MotionLabel_textBackgroundZoom) {
                    this.rIHX3 = typedArrayObtainStyledAttributes.getFloat(index, this.rIHX3);
                } else if (index == XbU7b.MotionLabel_textureHeight) {
                    this.mmRtg = typedArrayObtainStyledAttributes.getDimension(index, this.mmRtg);
                } else if (index == XbU7b.MotionLabel_textureWidth) {
                    this.iAc5tE = typedArrayObtainStyledAttributes.getDimension(index, this.iAc5tE);
                } else if (index == XbU7b.MotionLabel_textureEffect) {
                    this.qfNLGfG = typedArrayObtainStyledAttributes.getInt(index, this.qfNLGfG);
                }
            }
            typedArrayObtainStyledAttributes.recycle();
        }
        qLLw0g();
        zPJpxWz();
    }

    @Override // etmafb.RFQ3AA8
    public void eszJ2B0a(float f10, float f11, float f12, float f13) {
        int i10 = (int) (f10 + 0.5f);
        this.jac3rpKK = f10 - i10;
        int i11 = (int) (f12 + 0.5f);
        int i12 = i11 - i10;
        int i13 = (int) (f13 + 0.5f);
        int i14 = (int) (0.5f + f11);
        int i15 = i13 - i14;
        float f14 = f12 - f10;
        this.egwiL = f14;
        float f15 = f13 - f11;
        this.hPPIn = f15;
        zDWsfFRp(f10, f11, f12, f13);
        if (getMeasuredHeight() == i15 && getMeasuredWidth() == i12) {
            super.layout(i10, i14, i11, i13);
        } else {
            measure(View.MeasureSpec.makeMeasureSpec(i12, 1073741824), View.MeasureSpec.makeMeasureSpec(i15, 1073741824));
            super.layout(i10, i14, i11, i13);
        }
        if (this.unpHX) {
            if (this.iKLSkMU1 == null) {
                this.pl7gz = new Paint();
                this.iKLSkMU1 = new Rect();
                this.pl7gz.set(this.njNibPNp);
                this.dUMDR3 = this.pl7gz.getTextSize();
            }
            this.egwiL = f14;
            this.hPPIn = f15;
            Paint paint = this.pl7gz;
            String str = this.cOkM2;
            paint.getTextBounds(str, 0, str.length(), this.iKLSkMU1);
            int iWidth = this.iKLSkMU1.width();
            float fHeight = this.iKLSkMU1.height() * 1.3f;
            float f16 = (f14 - this.qLTwSRg) - this.lw3QOa;
            float f17 = (f15 - this.nhkrxQ) - this.kEFka3;
            float f18 = iWidth;
            if (f18 * f17 > fHeight * f16) {
                this.njNibPNp.setTextSize((this.dUMDR3 * f16) / f18);
            } else {
                this.njNibPNp.setTextSize((this.dUMDR3 * f17) / fHeight);
            }
            if (this.xINpNt2d || !Float.isNaN(this.zigsCJW)) {
                osx7Pl0E(Float.isNaN(this.zigsCJW) ? 1.0f : this.i2VlO / this.zigsCJW);
            }
        }
    }

    public float getRound() {
        return this.vskcqLTQ;
    }

    public float getRoundPercent() {
        return this.fdmP9GD;
    }

    public float getScaleFromTextSize() {
        return this.zigsCJW;
    }

    public float getTextBackgroundPanX() {
        return this.utI2b6;
    }

    public float getTextBackgroundPanY() {
        return this.qIFPdAS;
    }

    public float getTextBackgroundRotate() {
        return this.rVVCuD;
    }

    public float getTextBackgroundZoom() {
        return this.rIHX3;
    }

    public int getTextOutlineColor() {
        return this.zYD7SXW6;
    }

    public float getTextPanX() {
        return this.jjhZYMmG;
    }

    public float getTextPanY() {
        return this.xDFeab8G;
    }

    public float getTextureHeight() {
        return this.mmRtg;
    }

    public float getTextureWidth() {
        return this.iAc5tE;
    }

    public Typeface getTypeface() {
        return this.njNibPNp.getTypeface();
    }

    public Bitmap ivfTYNl(Bitmap bitmap, int i10) {
        System.nanoTime();
        int width = bitmap.getWidth() / 2;
        int height = bitmap.getHeight() / 2;
        Bitmap bitmapCreateScaledBitmap = Bitmap.createScaledBitmap(bitmap, width, height, true);
        for (int i11 = 0; i11 < i10 && width >= 32 && height >= 32; i11++) {
            width /= 2;
            height /= 2;
            bitmapCreateScaledBitmap = Bitmap.createScaledBitmap(bitmapCreateScaledBitmap, width, height, true);
        }
        return bitmapCreateScaledBitmap;
    }

    @Override // android.view.View
    public void layout(int i10, int i11, int i12, int i13) {
        super.layout(i10, i11, i12, i13);
        boolean zIsNaN = Float.isNaN(this.zigsCJW);
        float f10 = zIsNaN ? 1.0f : this.i2VlO / this.zigsCJW;
        this.egwiL = i12 - i10;
        this.hPPIn = i13 - i11;
        if (this.unpHX) {
            if (this.iKLSkMU1 == null) {
                this.pl7gz = new Paint();
                this.iKLSkMU1 = new Rect();
                this.pl7gz.set(this.njNibPNp);
                this.dUMDR3 = this.pl7gz.getTextSize();
            }
            Paint paint = this.pl7gz;
            String str = this.cOkM2;
            paint.getTextBounds(str, 0, str.length(), this.iKLSkMU1);
            int iWidth = this.iKLSkMU1.width();
            int iHeight = (int) (this.iKLSkMU1.height() * 1.3f);
            float f11 = (this.egwiL - this.qLTwSRg) - this.lw3QOa;
            float f12 = (this.hPPIn - this.nhkrxQ) - this.kEFka3;
            if (zIsNaN) {
                float f13 = iWidth;
                float f14 = iHeight;
                if (f13 * f12 > f14 * f11) {
                    this.njNibPNp.setTextSize((this.dUMDR3 * f11) / f13);
                } else {
                    this.njNibPNp.setTextSize((this.dUMDR3 * f12) / f14);
                }
            } else {
                float f15 = iWidth;
                float f16 = iHeight;
                f10 = f15 * f12 > f16 * f11 ? f11 / f15 : f12 / f16;
            }
        }
        if (this.xINpNt2d || !zIsNaN) {
            zDWsfFRp(i10, i11, i12, i13);
            osx7Pl0E(f10);
        }
    }

    public final void oZ7qYn(String str, int i10, int i11) {
        Typeface typefaceCreate;
        if (str != null) {
            typefaceCreate = Typeface.create(str, i11);
            if (typefaceCreate != null) {
                setTypeface(typefaceCreate);
                return;
            }
        } else {
            typefaceCreate = null;
        }
        if (i10 == 1) {
            typefaceCreate = Typeface.SANS_SERIF;
        } else if (i10 == 2) {
            typefaceCreate = Typeface.SERIF;
        } else if (i10 == 3) {
            typefaceCreate = Typeface.MONOSPACE;
        }
        if (i11 <= 0) {
            this.njNibPNp.setFakeBoldText(false);
            this.njNibPNp.setTextSkewX(0.0f);
            setTypeface(typefaceCreate);
        } else {
            Typeface typefaceDefaultFromStyle = typefaceCreate == null ? Typeface.defaultFromStyle(i11) : Typeface.create(typefaceCreate, i11);
            setTypeface(typefaceDefaultFromStyle);
            int i12 = (~(typefaceDefaultFromStyle != null ? typefaceDefaultFromStyle.getStyle() : 0)) & i11;
            this.njNibPNp.setFakeBoldText((i12 & 1) != 0);
            this.njNibPNp.setTextSkewX((i12 & 2) != 0 ? -0.25f : 0.0f);
        }
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        float f10 = Float.isNaN(this.zigsCJW) ? 1.0f : this.i2VlO / this.zigsCJW;
        super.onDraw(canvas);
        if (!this.xINpNt2d && f10 == 1.0f) {
            canvas.drawText(this.cOkM2, this.jac3rpKK + this.lw3QOa + getHorizontalOffset(), this.kEFka3 + getVerticalOffset(), this.njNibPNp);
            return;
        }
        if (this.sRtu3PUY) {
            osx7Pl0E(f10);
        }
        if (this.vzUOf == null) {
            this.vzUOf = new Matrix();
        }
        if (!this.xINpNt2d) {
            float horizontalOffset = this.lw3QOa + getHorizontalOffset();
            float verticalOffset = this.kEFka3 + getVerticalOffset();
            this.vzUOf.reset();
            this.vzUOf.preTranslate(horizontalOffset, verticalOffset);
            this.vo5p9AUA.transform(this.vzUOf);
            this.njNibPNp.setColor(this.gmzPK);
            this.njNibPNp.setStyle(Paint.Style.FILL_AND_STROKE);
            this.njNibPNp.setStrokeWidth(this.xnFvJEz);
            canvas.drawPath(this.vo5p9AUA, this.njNibPNp);
            this.vzUOf.reset();
            this.vzUOf.preTranslate(-horizontalOffset, -verticalOffset);
            this.vo5p9AUA.transform(this.vzUOf);
            return;
        }
        this.kTQyJgB.set(this.njNibPNp);
        this.vzUOf.reset();
        float horizontalOffset2 = this.lw3QOa + getHorizontalOffset();
        float verticalOffset2 = this.kEFka3 + getVerticalOffset();
        this.vzUOf.postTranslate(horizontalOffset2, verticalOffset2);
        this.vzUOf.preScale(f10, f10);
        this.vo5p9AUA.transform(this.vzUOf);
        if (this.rNBr2J6 != null) {
            this.njNibPNp.setFilterBitmap(true);
            this.njNibPNp.setShader(this.rNBr2J6);
        } else {
            this.njNibPNp.setColor(this.gmzPK);
        }
        this.njNibPNp.setStyle(Paint.Style.FILL);
        this.njNibPNp.setStrokeWidth(this.xnFvJEz);
        canvas.drawPath(this.vo5p9AUA, this.njNibPNp);
        if (this.rNBr2J6 != null) {
            this.njNibPNp.setShader(null);
        }
        this.njNibPNp.setColor(this.zYD7SXW6);
        this.njNibPNp.setStyle(Paint.Style.STROKE);
        this.njNibPNp.setStrokeWidth(this.xnFvJEz);
        canvas.drawPath(this.vo5p9AUA, this.njNibPNp);
        this.vzUOf.reset();
        this.vzUOf.postTranslate(-horizontalOffset2, -verticalOffset2);
        this.vo5p9AUA.transform(this.vzUOf);
        this.njNibPNp.set(this.kTQyJgB);
    }

    @Override // android.view.View
    public void onMeasure(int i10, int i11) {
        int mode = View.MeasureSpec.getMode(i10);
        int mode2 = View.MeasureSpec.getMode(i11);
        int size = View.MeasureSpec.getSize(i10);
        int size2 = View.MeasureSpec.getSize(i11);
        this.unpHX = false;
        this.lw3QOa = getPaddingLeft();
        this.qLTwSRg = getPaddingRight();
        this.kEFka3 = getPaddingTop();
        this.nhkrxQ = getPaddingBottom();
        if (mode != 1073741824 || mode2 != 1073741824) {
            TextPaint textPaint = this.njNibPNp;
            String str = this.cOkM2;
            textPaint.getTextBounds(str, 0, str.length(), this.ytgMq);
            if (mode != 1073741824) {
                size = (int) (this.ytgMq.width() + 0.99999f);
            }
            size += this.lw3QOa + this.qLTwSRg;
            if (mode2 != 1073741824) {
                int fontMetricsInt = (int) (this.njNibPNp.getFontMetricsInt(null) + 0.99999f);
                if (mode2 == Integer.MIN_VALUE) {
                    fontMetricsInt = Math.min(size2, fontMetricsInt);
                }
                size2 = this.kEFka3 + this.nhkrxQ + fontMetricsInt;
            }
        } else if (this.c7YX1WU9 != 0) {
            this.unpHX = true;
        }
        setMeasuredDimension(size, size2);
    }

    public void osx7Pl0E(float f10) {
        if (this.xINpNt2d || f10 != 1.0f) {
            this.vo5p9AUA.reset();
            String str = this.cOkM2;
            int length = str.length();
            this.njNibPNp.getTextBounds(str, 0, length, this.ytgMq);
            this.njNibPNp.getTextPath(str, 0, length, 0.0f, 0.0f, this.vo5p9AUA);
            if (f10 != 1.0f) {
                etmafb.MY3jR.eszJ2B0a();
                Matrix matrix = new Matrix();
                matrix.postScale(f10, f10);
                this.vo5p9AUA.transform(matrix);
            }
            Rect rect = this.ytgMq;
            rect.right--;
            rect.left++;
            rect.bottom++;
            rect.top--;
            RectF rectF = new RectF();
            rectF.bottom = getHeight();
            rectF.right = getWidth();
            this.sRtu3PUY = false;
        }
    }

    public final void q1ORKN() {
        float f10 = Float.isNaN(this.utI2b6) ? 0.0f : this.utI2b6;
        float f11 = Float.isNaN(this.qIFPdAS) ? 0.0f : this.qIFPdAS;
        float f12 = Float.isNaN(this.rIHX3) ? 1.0f : this.rIHX3;
        float f13 = Float.isNaN(this.rVVCuD) ? 0.0f : this.rVVCuD;
        this.gWHlGdCk.reset();
        float width = this.tsE7SX.getWidth();
        float height = this.tsE7SX.getHeight();
        float f14 = Float.isNaN(this.iAc5tE) ? this.egwiL : this.iAc5tE;
        float f15 = Float.isNaN(this.mmRtg) ? this.hPPIn : this.mmRtg;
        float f16 = f12 * (width * f15 < height * f14 ? f14 / width : f15 / height);
        this.gWHlGdCk.postScale(f16, f16);
        float f17 = width * f16;
        float f18 = f14 - f17;
        float f19 = f16 * height;
        float f20 = f15 - f19;
        if (!Float.isNaN(this.mmRtg)) {
            f20 = this.mmRtg / 2.0f;
        }
        if (!Float.isNaN(this.iAc5tE)) {
            f18 = this.iAc5tE / 2.0f;
        }
        this.gWHlGdCk.postTranslate((((f10 * f18) + f14) - f17) * 0.5f, (((f11 * f20) + f15) - f19) * 0.5f);
        this.gWHlGdCk.postRotate(f13, f14 / 2.0f, f15 / 2.0f);
        this.rNBr2J6.setLocalMatrix(this.gWHlGdCk);
    }

    public final void qLLw0g() {
        if (this.tEbMphw != null) {
            this.gWHlGdCk = new Matrix();
            int intrinsicWidth = this.tEbMphw.getIntrinsicWidth();
            int intrinsicHeight = this.tEbMphw.getIntrinsicHeight();
            if (intrinsicWidth <= 0 && (intrinsicWidth = getWidth()) == 0) {
                intrinsicWidth = Float.isNaN(this.iAc5tE) ? 128 : (int) this.iAc5tE;
            }
            if (intrinsicHeight <= 0 && (intrinsicHeight = getHeight()) == 0) {
                intrinsicHeight = Float.isNaN(this.mmRtg) ? 128 : (int) this.mmRtg;
            }
            if (this.qfNLGfG != 0) {
                intrinsicWidth /= 2;
                intrinsicHeight /= 2;
            }
            this.tsE7SX = Bitmap.createBitmap(intrinsicWidth, intrinsicHeight, Bitmap.Config.ARGB_8888);
            Canvas canvas = new Canvas(this.tsE7SX);
            this.tEbMphw.setBounds(0, 0, canvas.getWidth(), canvas.getHeight());
            this.tEbMphw.setFilterBitmap(true);
            this.tEbMphw.draw(canvas);
            if (this.qfNLGfG != 0) {
                this.tsE7SX = ivfTYNl(this.tsE7SX, 4);
            }
            Bitmap bitmap = this.tsE7SX;
            Shader.TileMode tileMode = Shader.TileMode.REPEAT;
            this.rNBr2J6 = new BitmapShader(bitmap, tileMode, tileMode);
        }
    }

    public final void rjljd6i(Context context, AttributeSet attributeSet) {
        TypedValue typedValue = new TypedValue();
        context.getTheme().resolveAttribute(phbrmr.MY3jR.colorPrimary, typedValue, true);
        TextPaint textPaint = this.njNibPNp;
        int i10 = typedValue.data;
        this.gmzPK = i10;
        textPaint.setColor(i10);
    }

    public void setGravity(int i10) {
        if ((i10 & 8388615) == 0) {
            i10 |= 8388611;
        }
        if ((i10 & 112) == 0) {
            i10 |= 48;
        }
        if (i10 != this.lxTJQA) {
            invalidate();
        }
        this.lxTJQA = i10;
        int i11 = i10 & 112;
        if (i11 == 48) {
            this.xDFeab8G = -1.0f;
        } else if (i11 != 80) {
            this.xDFeab8G = 0.0f;
        } else {
            this.xDFeab8G = 1.0f;
        }
        int i12 = i10 & 8388615;
        if (i12 != 3) {
            if (i12 != 5) {
                if (i12 != 8388611) {
                    if (i12 != 8388613) {
                        this.jjhZYMmG = 0.0f;
                        return;
                    }
                }
            }
            this.jjhZYMmG = 1.0f;
            return;
        }
        this.jjhZYMmG = -1.0f;
    }

    public void setRound(float f10) {
        if (Float.isNaN(f10)) {
            this.vskcqLTQ = f10;
            float f11 = this.fdmP9GD;
            this.fdmP9GD = -1.0f;
            setRoundPercent(f11);
            return;
        }
        boolean z10 = this.vskcqLTQ != f10;
        this.vskcqLTQ = f10;
        if (f10 != 0.0f) {
            if (this.vo5p9AUA == null) {
                this.vo5p9AUA = new Path();
            }
            if (this.dNE3s == null) {
                this.dNE3s = new RectF();
            }
            if (this.pz7TsV == null) {
                AAnYcst aAnYcst = new AAnYcst();
                this.pz7TsV = aAnYcst;
                setOutlineProvider(aAnYcst);
            }
            setClipToOutline(true);
            this.dNE3s.set(0.0f, 0.0f, getWidth(), getHeight());
            this.vo5p9AUA.reset();
            Path path = this.vo5p9AUA;
            RectF rectF = this.dNE3s;
            float f12 = this.vskcqLTQ;
            path.addRoundRect(rectF, f12, f12, Path.Direction.CW);
        } else {
            setClipToOutline(false);
        }
        if (z10) {
            invalidateOutline();
        }
    }

    public void setRoundPercent(float f10) {
        boolean z10 = this.fdmP9GD != f10;
        this.fdmP9GD = f10;
        if (f10 != 0.0f) {
            if (this.vo5p9AUA == null) {
                this.vo5p9AUA = new Path();
            }
            if (this.dNE3s == null) {
                this.dNE3s = new RectF();
            }
            if (this.pz7TsV == null) {
                MY3jR mY3jR = new MY3jR();
                this.pz7TsV = mY3jR;
                setOutlineProvider(mY3jR);
            }
            setClipToOutline(true);
            int width = getWidth();
            int height = getHeight();
            float fMin = (Math.min(width, height) * this.fdmP9GD) / 2.0f;
            this.dNE3s.set(0.0f, 0.0f, width, height);
            this.vo5p9AUA.reset();
            this.vo5p9AUA.addRoundRect(this.dNE3s, fMin, fMin, Path.Direction.CW);
        } else {
            setClipToOutline(false);
        }
        if (z10) {
            invalidateOutline();
        }
    }

    public void setScaleFromTextSize(float f10) {
        this.zigsCJW = f10;
    }

    public void setText(CharSequence charSequence) {
        this.cOkM2 = charSequence.toString();
        invalidate();
    }

    public void setTextBackgroundPanX(float f10) {
        this.utI2b6 = f10;
        q1ORKN();
        invalidate();
    }

    public void setTextBackgroundPanY(float f10) {
        this.qIFPdAS = f10;
        q1ORKN();
        invalidate();
    }

    public void setTextBackgroundRotate(float f10) {
        this.rVVCuD = f10;
        q1ORKN();
        invalidate();
    }

    public void setTextBackgroundZoom(float f10) {
        this.rIHX3 = f10;
        q1ORKN();
        invalidate();
    }

    public void setTextFillColor(int i10) {
        this.gmzPK = i10;
        invalidate();
    }

    public void setTextOutlineColor(int i10) {
        this.zYD7SXW6 = i10;
        this.xINpNt2d = true;
        invalidate();
    }

    public void setTextOutlineThickness(float f10) {
        this.xnFvJEz = f10;
        this.xINpNt2d = true;
        if (Float.isNaN(f10)) {
            this.xnFvJEz = 1.0f;
            this.xINpNt2d = false;
        }
        invalidate();
    }

    public void setTextPanX(float f10) {
        this.jjhZYMmG = f10;
        invalidate();
    }

    public void setTextPanY(float f10) {
        this.xDFeab8G = f10;
        invalidate();
    }

    public void setTextSize(float f10) {
        this.i2VlO = f10;
        etmafb.MY3jR.eszJ2B0a();
        TextPaint textPaint = this.njNibPNp;
        if (!Float.isNaN(this.zigsCJW)) {
            f10 = this.zigsCJW;
        }
        textPaint.setTextSize(f10);
        osx7Pl0E(Float.isNaN(this.zigsCJW) ? 1.0f : this.i2VlO / this.zigsCJW);
        requestLayout();
        invalidate();
    }

    public void setTextureHeight(float f10) {
        this.mmRtg = f10;
        q1ORKN();
        invalidate();
    }

    public void setTextureWidth(float f10) {
        this.iAc5tE = f10;
        q1ORKN();
        invalidate();
    }

    public void setTypeface(Typeface typeface) {
        if (this.njNibPNp.getTypeface() != typeface) {
            this.njNibPNp.setTypeface(typeface);
            if (this.aunfN != null) {
                this.aunfN = null;
                requestLayout();
                invalidate();
            }
        }
    }

    public final void zDWsfFRp(float f10, float f11, float f12, float f13) {
        if (this.gWHlGdCk == null) {
            return;
        }
        this.egwiL = f12 - f10;
        this.hPPIn = f13 - f11;
        q1ORKN();
    }

    public void zPJpxWz() {
        this.lw3QOa = getPaddingLeft();
        this.qLTwSRg = getPaddingRight();
        this.kEFka3 = getPaddingTop();
        this.nhkrxQ = getPaddingBottom();
        oZ7qYn(this.gzG2nSGx, this.bBHqyf, this.ca3iT);
        this.njNibPNp.setColor(this.gmzPK);
        this.njNibPNp.setStrokeWidth(this.xnFvJEz);
        this.njNibPNp.setStyle(Paint.Style.FILL_AND_STROKE);
        this.njNibPNp.setFlags(128);
        setTextSize(this.i2VlO);
        this.njNibPNp.setAntiAlias(true);
    }

    public MotionLabel(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.njNibPNp = new TextPaint();
        this.vo5p9AUA = new Path();
        this.gmzPK = 65535;
        this.zYD7SXW6 = 65535;
        this.xINpNt2d = false;
        this.fdmP9GD = 0.0f;
        this.vskcqLTQ = Float.NaN;
        this.i2VlO = 48.0f;
        this.zigsCJW = Float.NaN;
        this.xnFvJEz = 0.0f;
        this.cOkM2 = "Hello World";
        this.sRtu3PUY = true;
        this.ytgMq = new Rect();
        this.lw3QOa = 1;
        this.qLTwSRg = 1;
        this.kEFka3 = 1;
        this.nhkrxQ = 1;
        this.lxTJQA = 8388659;
        this.c7YX1WU9 = 0;
        this.unpHX = false;
        this.mmRtg = Float.NaN;
        this.iAc5tE = Float.NaN;
        this.jjhZYMmG = 0.0f;
        this.xDFeab8G = 0.0f;
        this.kTQyJgB = new Paint();
        this.qfNLGfG = 0;
        this.utI2b6 = Float.NaN;
        this.qIFPdAS = Float.NaN;
        this.rIHX3 = Float.NaN;
        this.rVVCuD = Float.NaN;
        dUI84(context, attributeSet);
    }

    public MotionLabel(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        this.njNibPNp = new TextPaint();
        this.vo5p9AUA = new Path();
        this.gmzPK = 65535;
        this.zYD7SXW6 = 65535;
        this.xINpNt2d = false;
        this.fdmP9GD = 0.0f;
        this.vskcqLTQ = Float.NaN;
        this.i2VlO = 48.0f;
        this.zigsCJW = Float.NaN;
        this.xnFvJEz = 0.0f;
        this.cOkM2 = "Hello World";
        this.sRtu3PUY = true;
        this.ytgMq = new Rect();
        this.lw3QOa = 1;
        this.qLTwSRg = 1;
        this.kEFka3 = 1;
        this.nhkrxQ = 1;
        this.lxTJQA = 8388659;
        this.c7YX1WU9 = 0;
        this.unpHX = false;
        this.mmRtg = Float.NaN;
        this.iAc5tE = Float.NaN;
        this.jjhZYMmG = 0.0f;
        this.xDFeab8G = 0.0f;
        this.kTQyJgB = new Paint();
        this.qfNLGfG = 0;
        this.utI2b6 = Float.NaN;
        this.qIFPdAS = Float.NaN;
        this.rIHX3 = Float.NaN;
        this.rVVCuD = Float.NaN;
        dUI84(context, attributeSet);
    }
}
