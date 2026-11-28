package androidx.constraintlayout.utils.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.ColorMatrix;
import android.graphics.ColorMatrixColorFilter;
import android.graphics.Matrix;
import android.graphics.Outline;
import android.graphics.Path;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewOutlineProvider;
import android.widget.ImageView;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.constraintlayout.widget.XbU7b;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public class ImageFilterView extends AppCompatImageView {
    public float bBHqyf;
    public float cOkM2;
    public LayerDrawable ca3iT;
    public ViewOutlineProvider dNE3s;
    public float fdmP9GD;
    public Drawable gmzPK;
    public RectF i2VlO;
    public RFQ3AA8 njNibPNp;
    public Path pz7TsV;
    public float sRtu3PUY;
    public boolean vo5p9AUA;
    public float vskcqLTQ;
    public float xINpNt2d;
    public float xnFvJEz;
    public Drawable zYD7SXW6;
    public Drawable[] zigsCJW;

    /* JADX INFO: compiled from: Obfuscated */
    public class AAnYcst extends ViewOutlineProvider {
        public AAnYcst() {
        }

        @Override // android.view.ViewOutlineProvider
        public void getOutline(View view, Outline outline) {
            outline.setRoundRect(0, 0, ImageFilterView.this.getWidth(), ImageFilterView.this.getHeight(), ImageFilterView.this.vskcqLTQ);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class MY3jR extends ViewOutlineProvider {
        public MY3jR() {
        }

        @Override // android.view.ViewOutlineProvider
        public void getOutline(View view, Outline outline) {
            int width = ImageFilterView.this.getWidth();
            int height = ImageFilterView.this.getHeight();
            outline.setRoundRect(0, 0, width, height, (Math.min(width, height) * ImageFilterView.this.fdmP9GD) / 2.0f);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static class RFQ3AA8 {
        public float[] eszJ2B0a = new float[20];
        public ColorMatrix aXYSYCVY = new ColorMatrix();
        public ColorMatrix eLbhX59K = new ColorMatrix();
        public float zDWsfFRp = 1.0f;
        public float ivfTYNl = 1.0f;
        public float osx7Pl0E = 1.0f;
        public float dUI84 = 1.0f;

        public final void aXYSYCVY(float f10) {
            float f11 = 1.0f - f10;
            float f12 = 0.2999f * f11;
            float f13 = 0.587f * f11;
            float f14 = f11 * 0.114f;
            float[] fArr = this.eszJ2B0a;
            fArr[0] = f12 + f10;
            fArr[1] = f13;
            fArr[2] = f14;
            fArr[3] = 0.0f;
            fArr[4] = 0.0f;
            fArr[5] = f12;
            fArr[6] = f13 + f10;
            fArr[7] = f14;
            fArr[8] = 0.0f;
            fArr[9] = 0.0f;
            fArr[10] = f12;
            fArr[11] = f13;
            fArr[12] = f14 + f10;
            fArr[13] = 0.0f;
            fArr[14] = 0.0f;
            fArr[15] = 0.0f;
            fArr[16] = 0.0f;
            fArr[17] = 0.0f;
            fArr[18] = 1.0f;
            fArr[19] = 0.0f;
        }

        public void eLbhX59K(ImageView imageView) {
            boolean z10;
            this.aXYSYCVY.reset();
            float f10 = this.ivfTYNl;
            boolean z11 = true;
            if (f10 != 1.0f) {
                aXYSYCVY(f10);
                this.aXYSYCVY.set(this.eszJ2B0a);
                z10 = true;
            } else {
                z10 = false;
            }
            float f11 = this.osx7Pl0E;
            if (f11 != 1.0f) {
                this.eLbhX59K.setScale(f11, f11, f11, 1.0f);
                this.aXYSYCVY.postConcat(this.eLbhX59K);
                z10 = true;
            }
            float f12 = this.dUI84;
            if (f12 != 1.0f) {
                zDWsfFRp(f12);
                this.eLbhX59K.set(this.eszJ2B0a);
                this.aXYSYCVY.postConcat(this.eLbhX59K);
                z10 = true;
            }
            float f13 = this.zDWsfFRp;
            if (f13 != 1.0f) {
                eszJ2B0a(f13);
                this.eLbhX59K.set(this.eszJ2B0a);
                this.aXYSYCVY.postConcat(this.eLbhX59K);
            } else {
                z11 = z10;
            }
            if (z11) {
                imageView.setColorFilter(new ColorMatrixColorFilter(this.aXYSYCVY));
            } else {
                imageView.clearColorFilter();
            }
        }

        public final void eszJ2B0a(float f10) {
            float[] fArr = this.eszJ2B0a;
            fArr[0] = f10;
            fArr[1] = 0.0f;
            fArr[2] = 0.0f;
            fArr[3] = 0.0f;
            fArr[4] = 0.0f;
            fArr[5] = 0.0f;
            fArr[6] = f10;
            fArr[7] = 0.0f;
            fArr[8] = 0.0f;
            fArr[9] = 0.0f;
            fArr[10] = 0.0f;
            fArr[11] = 0.0f;
            fArr[12] = f10;
            fArr[13] = 0.0f;
            fArr[14] = 0.0f;
            fArr[15] = 0.0f;
            fArr[16] = 0.0f;
            fArr[17] = 0.0f;
            fArr[18] = 1.0f;
            fArr[19] = 0.0f;
        }

        public final void zDWsfFRp(float f10) {
            float fLog;
            float fPow;
            float fLog2;
            if (f10 <= 0.0f) {
                f10 = 0.01f;
            }
            float f11 = (5000.0f / f10) / 100.0f;
            if (f11 > 66.0f) {
                double d10 = f11 - 60.0f;
                fPow = ((float) Math.pow(d10, -0.13320475816726685d)) * 329.69873f;
                fLog = ((float) Math.pow(d10, 0.07551484555006027d)) * 288.12216f;
            } else {
                fLog = (((float) Math.log(f11)) * 99.4708f) - 161.11957f;
                fPow = 255.0f;
            }
            if (f11 < 66.0f) {
                fLog2 = f11 > 19.0f ? (((float) Math.log(f11 - 10.0f)) * 138.51773f) - 305.0448f : 0.0f;
            } else {
                fLog2 = 255.0f;
            }
            float fMin = Math.min(255.0f, Math.max(fPow, 0.0f));
            float fMin2 = Math.min(255.0f, Math.max(fLog, 0.0f));
            float fMin3 = Math.min(255.0f, Math.max(fLog2, 0.0f));
            float fLog3 = (((float) Math.log(50.0f)) * 99.4708f) - 161.11957f;
            float fLog4 = (((float) Math.log(40.0f)) * 138.51773f) - 305.0448f;
            float fMin4 = Math.min(255.0f, Math.max(255.0f, 0.0f));
            float fMin5 = Math.min(255.0f, Math.max(fLog3, 0.0f));
            float fMin6 = fMin3 / Math.min(255.0f, Math.max(fLog4, 0.0f));
            float[] fArr = this.eszJ2B0a;
            fArr[0] = fMin / fMin4;
            fArr[1] = 0.0f;
            fArr[2] = 0.0f;
            fArr[3] = 0.0f;
            fArr[4] = 0.0f;
            fArr[5] = 0.0f;
            fArr[6] = fMin2 / fMin5;
            fArr[7] = 0.0f;
            fArr[8] = 0.0f;
            fArr[9] = 0.0f;
            fArr[10] = 0.0f;
            fArr[11] = 0.0f;
            fArr[12] = fMin6;
            fArr[13] = 0.0f;
            fArr[14] = 0.0f;
            fArr[15] = 0.0f;
            fArr[16] = 0.0f;
            fArr[17] = 0.0f;
            fArr[18] = 1.0f;
            fArr[19] = 0.0f;
        }
    }

    public ImageFilterView(Context context) {
        super(context);
        this.njNibPNp = new RFQ3AA8();
        this.vo5p9AUA = true;
        this.gmzPK = null;
        this.zYD7SXW6 = null;
        this.xINpNt2d = 0.0f;
        this.fdmP9GD = 0.0f;
        this.vskcqLTQ = Float.NaN;
        this.zigsCJW = new Drawable[2];
        this.bBHqyf = Float.NaN;
        this.xnFvJEz = Float.NaN;
        this.cOkM2 = Float.NaN;
        this.sRtu3PUY = Float.NaN;
        init(context, null);
    }

    private void dUI84() {
        if (Float.isNaN(this.bBHqyf) && Float.isNaN(this.xnFvJEz) && Float.isNaN(this.cOkM2) && Float.isNaN(this.sRtu3PUY)) {
            return;
        }
        float f10 = Float.isNaN(this.bBHqyf) ? 0.0f : this.bBHqyf;
        float f11 = Float.isNaN(this.xnFvJEz) ? 0.0f : this.xnFvJEz;
        float f12 = Float.isNaN(this.cOkM2) ? 1.0f : this.cOkM2;
        float f13 = Float.isNaN(this.sRtu3PUY) ? 0.0f : this.sRtu3PUY;
        Matrix matrix = new Matrix();
        matrix.reset();
        float intrinsicWidth = getDrawable().getIntrinsicWidth();
        float intrinsicHeight = getDrawable().getIntrinsicHeight();
        float width = getWidth();
        float height = getHeight();
        float f14 = f12 * (intrinsicWidth * height < intrinsicHeight * width ? width / intrinsicWidth : height / intrinsicHeight);
        matrix.postScale(f14, f14);
        float f15 = intrinsicWidth * f14;
        float f16 = f14 * intrinsicHeight;
        matrix.postTranslate((((f10 * (width - f15)) + width) - f15) * 0.5f, (((f11 * (height - f16)) + height) - f16) * 0.5f);
        matrix.postRotate(f13, width / 2.0f, height / 2.0f);
        setImageMatrix(matrix);
        setScaleType(ImageView.ScaleType.MATRIX);
    }

    private void init(Context context, AttributeSet attributeSet) {
        if (attributeSet != null) {
            TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, XbU7b.ImageFilterView);
            int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
            this.gmzPK = typedArrayObtainStyledAttributes.getDrawable(XbU7b.ImageFilterView_altSrc);
            for (int i10 = 0; i10 < indexCount; i10++) {
                int index = typedArrayObtainStyledAttributes.getIndex(i10);
                if (index == XbU7b.ImageFilterView_crossfade) {
                    this.xINpNt2d = typedArrayObtainStyledAttributes.getFloat(index, 0.0f);
                } else if (index == XbU7b.ImageFilterView_warmth) {
                    setWarmth(typedArrayObtainStyledAttributes.getFloat(index, 0.0f));
                } else if (index == XbU7b.ImageFilterView_saturation) {
                    setSaturation(typedArrayObtainStyledAttributes.getFloat(index, 0.0f));
                } else if (index == XbU7b.ImageFilterView_contrast) {
                    setContrast(typedArrayObtainStyledAttributes.getFloat(index, 0.0f));
                } else if (index == XbU7b.ImageFilterView_brightness) {
                    setBrightness(typedArrayObtainStyledAttributes.getFloat(index, 0.0f));
                } else if (index == XbU7b.ImageFilterView_round) {
                    setRound(typedArrayObtainStyledAttributes.getDimension(index, 0.0f));
                } else if (index == XbU7b.ImageFilterView_roundPercent) {
                    setRoundPercent(typedArrayObtainStyledAttributes.getFloat(index, 0.0f));
                } else if (index == XbU7b.ImageFilterView_overlay) {
                    setOverlay(typedArrayObtainStyledAttributes.getBoolean(index, this.vo5p9AUA));
                } else if (index == XbU7b.ImageFilterView_imagePanX) {
                    setImagePanX(typedArrayObtainStyledAttributes.getFloat(index, this.bBHqyf));
                } else if (index == XbU7b.ImageFilterView_imagePanY) {
                    setImagePanY(typedArrayObtainStyledAttributes.getFloat(index, this.xnFvJEz));
                } else if (index == XbU7b.ImageFilterView_imageRotate) {
                    setImageRotate(typedArrayObtainStyledAttributes.getFloat(index, this.sRtu3PUY));
                } else if (index == XbU7b.ImageFilterView_imageZoom) {
                    setImageZoom(typedArrayObtainStyledAttributes.getFloat(index, this.cOkM2));
                }
            }
            typedArrayObtainStyledAttributes.recycle();
            Drawable drawable = getDrawable();
            this.zYD7SXW6 = drawable;
            if (this.gmzPK == null || drawable == null) {
                Drawable drawable2 = getDrawable();
                this.zYD7SXW6 = drawable2;
                if (drawable2 != null) {
                    Drawable[] drawableArr = this.zigsCJW;
                    Drawable drawableMutate = drawable2.mutate();
                    this.zYD7SXW6 = drawableMutate;
                    drawableArr[0] = drawableMutate;
                    return;
                }
                return;
            }
            Drawable[] drawableArr2 = this.zigsCJW;
            Drawable drawableMutate2 = getDrawable().mutate();
            this.zYD7SXW6 = drawableMutate2;
            drawableArr2[0] = drawableMutate2;
            this.zigsCJW[1] = this.gmzPK.mutate();
            LayerDrawable layerDrawable = new LayerDrawable(this.zigsCJW);
            this.ca3iT = layerDrawable;
            layerDrawable.getDrawable(1).setAlpha((int) (this.xINpNt2d * 255.0f));
            if (!this.vo5p9AUA) {
                this.ca3iT.getDrawable(0).setAlpha((int) ((1.0f - this.xINpNt2d) * 255.0f));
            }
            super.setImageDrawable(this.ca3iT);
        }
    }

    private void oZ7qYn() {
        if (Float.isNaN(this.bBHqyf) && Float.isNaN(this.xnFvJEz) && Float.isNaN(this.cOkM2) && Float.isNaN(this.sRtu3PUY)) {
            setScaleType(ImageView.ScaleType.FIT_CENTER);
        } else {
            dUI84();
        }
    }

    private void setOverlay(boolean z10) {
        this.vo5p9AUA = z10;
    }

    @Override // android.view.View
    public void draw(Canvas canvas) {
        super.draw(canvas);
    }

    public float getBrightness() {
        return this.njNibPNp.zDWsfFRp;
    }

    public float getContrast() {
        return this.njNibPNp.osx7Pl0E;
    }

    public float getCrossfade() {
        return this.xINpNt2d;
    }

    public float getImagePanX() {
        return this.bBHqyf;
    }

    public float getImagePanY() {
        return this.xnFvJEz;
    }

    public float getImageRotate() {
        return this.sRtu3PUY;
    }

    public float getImageZoom() {
        return this.cOkM2;
    }

    public float getRound() {
        return this.vskcqLTQ;
    }

    public float getRoundPercent() {
        return this.fdmP9GD;
    }

    public float getSaturation() {
        return this.njNibPNp.ivfTYNl;
    }

    public float getWarmth() {
        return this.njNibPNp.dUI84;
    }

    @Override // android.view.View
    public void layout(int i10, int i11, int i12, int i13) {
        super.layout(i10, i11, i12, i13);
        dUI84();
    }

    public void setAltImageResource(int i10) {
        Drawable drawableMutate = epklhjf.MY3jR.aXYSYCVY(getContext(), i10).mutate();
        this.gmzPK = drawableMutate;
        Drawable[] drawableArr = this.zigsCJW;
        drawableArr[0] = this.zYD7SXW6;
        drawableArr[1] = drawableMutate;
        LayerDrawable layerDrawable = new LayerDrawable(this.zigsCJW);
        this.ca3iT = layerDrawable;
        super.setImageDrawable(layerDrawable);
        setCrossfade(this.xINpNt2d);
    }

    public void setBrightness(float f10) {
        RFQ3AA8 rfq3aa8 = this.njNibPNp;
        rfq3aa8.zDWsfFRp = f10;
        rfq3aa8.eLbhX59K(this);
    }

    public void setContrast(float f10) {
        RFQ3AA8 rfq3aa8 = this.njNibPNp;
        rfq3aa8.osx7Pl0E = f10;
        rfq3aa8.eLbhX59K(this);
    }

    public void setCrossfade(float f10) {
        this.xINpNt2d = f10;
        if (this.zigsCJW != null) {
            if (!this.vo5p9AUA) {
                this.ca3iT.getDrawable(0).setAlpha((int) ((1.0f - this.xINpNt2d) * 255.0f));
            }
            this.ca3iT.getDrawable(1).setAlpha((int) (this.xINpNt2d * 255.0f));
            super.setImageDrawable(this.ca3iT);
        }
    }

    @Override // androidx.appcompat.widget.AppCompatImageView, android.widget.ImageView
    public void setImageDrawable(Drawable drawable) {
        if (this.gmzPK == null || drawable == null) {
            super.setImageDrawable(drawable);
            return;
        }
        Drawable drawableMutate = drawable.mutate();
        this.zYD7SXW6 = drawableMutate;
        Drawable[] drawableArr = this.zigsCJW;
        drawableArr[0] = drawableMutate;
        drawableArr[1] = this.gmzPK;
        LayerDrawable layerDrawable = new LayerDrawable(this.zigsCJW);
        this.ca3iT = layerDrawable;
        super.setImageDrawable(layerDrawable);
        setCrossfade(this.xINpNt2d);
    }

    public void setImagePanX(float f10) {
        this.bBHqyf = f10;
        oZ7qYn();
    }

    public void setImagePanY(float f10) {
        this.xnFvJEz = f10;
        oZ7qYn();
    }

    @Override // androidx.appcompat.widget.AppCompatImageView, android.widget.ImageView
    public void setImageResource(int i10) {
        if (this.gmzPK == null) {
            super.setImageResource(i10);
            return;
        }
        Drawable drawableMutate = epklhjf.MY3jR.aXYSYCVY(getContext(), i10).mutate();
        this.zYD7SXW6 = drawableMutate;
        Drawable[] drawableArr = this.zigsCJW;
        drawableArr[0] = drawableMutate;
        drawableArr[1] = this.gmzPK;
        LayerDrawable layerDrawable = new LayerDrawable(this.zigsCJW);
        this.ca3iT = layerDrawable;
        super.setImageDrawable(layerDrawable);
        setCrossfade(this.xINpNt2d);
    }

    public void setImageRotate(float f10) {
        this.sRtu3PUY = f10;
        oZ7qYn();
    }

    public void setImageZoom(float f10) {
        this.cOkM2 = f10;
        oZ7qYn();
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
            if (this.pz7TsV == null) {
                this.pz7TsV = new Path();
            }
            if (this.i2VlO == null) {
                this.i2VlO = new RectF();
            }
            if (this.dNE3s == null) {
                AAnYcst aAnYcst = new AAnYcst();
                this.dNE3s = aAnYcst;
                setOutlineProvider(aAnYcst);
            }
            setClipToOutline(true);
            this.i2VlO.set(0.0f, 0.0f, getWidth(), getHeight());
            this.pz7TsV.reset();
            Path path = this.pz7TsV;
            RectF rectF = this.i2VlO;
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
            if (this.pz7TsV == null) {
                this.pz7TsV = new Path();
            }
            if (this.i2VlO == null) {
                this.i2VlO = new RectF();
            }
            if (this.dNE3s == null) {
                MY3jR mY3jR = new MY3jR();
                this.dNE3s = mY3jR;
                setOutlineProvider(mY3jR);
            }
            setClipToOutline(true);
            int width = getWidth();
            int height = getHeight();
            float fMin = (Math.min(width, height) * this.fdmP9GD) / 2.0f;
            this.i2VlO.set(0.0f, 0.0f, width, height);
            this.pz7TsV.reset();
            this.pz7TsV.addRoundRect(this.i2VlO, fMin, fMin, Path.Direction.CW);
        } else {
            setClipToOutline(false);
        }
        if (z10) {
            invalidateOutline();
        }
    }

    public void setSaturation(float f10) {
        RFQ3AA8 rfq3aa8 = this.njNibPNp;
        rfq3aa8.ivfTYNl = f10;
        rfq3aa8.eLbhX59K(this);
    }

    public void setWarmth(float f10) {
        RFQ3AA8 rfq3aa8 = this.njNibPNp;
        rfq3aa8.dUI84 = f10;
        rfq3aa8.eLbhX59K(this);
    }

    public ImageFilterView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.njNibPNp = new RFQ3AA8();
        this.vo5p9AUA = true;
        this.gmzPK = null;
        this.zYD7SXW6 = null;
        this.xINpNt2d = 0.0f;
        this.fdmP9GD = 0.0f;
        this.vskcqLTQ = Float.NaN;
        this.zigsCJW = new Drawable[2];
        this.bBHqyf = Float.NaN;
        this.xnFvJEz = Float.NaN;
        this.cOkM2 = Float.NaN;
        this.sRtu3PUY = Float.NaN;
        init(context, attributeSet);
    }

    public ImageFilterView(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        this.njNibPNp = new RFQ3AA8();
        this.vo5p9AUA = true;
        this.gmzPK = null;
        this.zYD7SXW6 = null;
        this.xINpNt2d = 0.0f;
        this.fdmP9GD = 0.0f;
        this.vskcqLTQ = Float.NaN;
        this.zigsCJW = new Drawable[2];
        this.bBHqyf = Float.NaN;
        this.xnFvJEz = Float.NaN;
        this.cOkM2 = Float.NaN;
        this.sRtu3PUY = Float.NaN;
        init(context, attributeSet);
    }
}
