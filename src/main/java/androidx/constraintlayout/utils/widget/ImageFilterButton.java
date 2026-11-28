package androidx.constraintlayout.utils.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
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
import androidx.appcompat.widget.AppCompatImageButton;
import androidx.constraintlayout.widget.XbU7b;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public class ImageFilterButton extends AppCompatImageButton {
    public boolean bBHqyf;
    public Drawable cOkM2;
    public LayerDrawable ca3iT;
    public ViewOutlineProvider dNE3s;
    public float fdmP9GD;
    public RectF i2VlO;
    public float lw3QOa;
    public Path pz7TsV;
    public float qLTwSRg;
    public float sRtu3PUY;
    public float vskcqLTQ;
    public float xINpNt2d;
    public Drawable xnFvJEz;
    public float ytgMq;
    public ImageFilterView.RFQ3AA8 zYD7SXW6;
    public Drawable[] zigsCJW;

    /* JADX INFO: compiled from: Obfuscated */
    public class AAnYcst extends ViewOutlineProvider {
        public AAnYcst() {
        }

        @Override // android.view.ViewOutlineProvider
        public void getOutline(View view, Outline outline) {
            outline.setRoundRect(0, 0, ImageFilterButton.this.getWidth(), ImageFilterButton.this.getHeight(), ImageFilterButton.this.vskcqLTQ);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class MY3jR extends ViewOutlineProvider {
        public MY3jR() {
        }

        @Override // android.view.ViewOutlineProvider
        public void getOutline(View view, Outline outline) {
            int width = ImageFilterButton.this.getWidth();
            int height = ImageFilterButton.this.getHeight();
            outline.setRoundRect(0, 0, width, height, (Math.min(width, height) * ImageFilterButton.this.fdmP9GD) / 2.0f);
        }
    }

    public ImageFilterButton(Context context) {
        super(context);
        this.zYD7SXW6 = new ImageFilterView.RFQ3AA8();
        this.xINpNt2d = 0.0f;
        this.fdmP9GD = 0.0f;
        this.vskcqLTQ = Float.NaN;
        this.zigsCJW = new Drawable[2];
        this.bBHqyf = true;
        this.xnFvJEz = null;
        this.cOkM2 = null;
        this.sRtu3PUY = Float.NaN;
        this.ytgMq = Float.NaN;
        this.lw3QOa = Float.NaN;
        this.qLTwSRg = Float.NaN;
        eLbhX59K(context, null);
    }

    private void eLbhX59K(Context context, AttributeSet attributeSet) {
        setPadding(0, 0, 0, 0);
        if (attributeSet != null) {
            TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, XbU7b.ImageFilterView);
            int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
            this.xnFvJEz = typedArrayObtainStyledAttributes.getDrawable(XbU7b.ImageFilterView_altSrc);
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
                } else if (index == XbU7b.ImageFilterView_round) {
                    setRound(typedArrayObtainStyledAttributes.getDimension(index, 0.0f));
                } else if (index == XbU7b.ImageFilterView_roundPercent) {
                    setRoundPercent(typedArrayObtainStyledAttributes.getFloat(index, 0.0f));
                } else if (index == XbU7b.ImageFilterView_overlay) {
                    setOverlay(typedArrayObtainStyledAttributes.getBoolean(index, this.bBHqyf));
                } else if (index == XbU7b.ImageFilterView_imagePanX) {
                    setImagePanX(typedArrayObtainStyledAttributes.getFloat(index, this.sRtu3PUY));
                } else if (index == XbU7b.ImageFilterView_imagePanY) {
                    setImagePanY(typedArrayObtainStyledAttributes.getFloat(index, this.ytgMq));
                } else if (index == XbU7b.ImageFilterView_imageRotate) {
                    setImageRotate(typedArrayObtainStyledAttributes.getFloat(index, this.qLTwSRg));
                } else if (index == XbU7b.ImageFilterView_imageZoom) {
                    setImageZoom(typedArrayObtainStyledAttributes.getFloat(index, this.lw3QOa));
                }
            }
            typedArrayObtainStyledAttributes.recycle();
            Drawable drawable = getDrawable();
            this.cOkM2 = drawable;
            if (this.xnFvJEz == null || drawable == null) {
                Drawable drawable2 = getDrawable();
                this.cOkM2 = drawable2;
                if (drawable2 != null) {
                    Drawable[] drawableArr = this.zigsCJW;
                    Drawable drawableMutate = drawable2.mutate();
                    this.cOkM2 = drawableMutate;
                    drawableArr[0] = drawableMutate;
                    return;
                }
                return;
            }
            Drawable[] drawableArr2 = this.zigsCJW;
            Drawable drawableMutate2 = getDrawable().mutate();
            this.cOkM2 = drawableMutate2;
            drawableArr2[0] = drawableMutate2;
            this.zigsCJW[1] = this.xnFvJEz.mutate();
            LayerDrawable layerDrawable = new LayerDrawable(this.zigsCJW);
            this.ca3iT = layerDrawable;
            layerDrawable.getDrawable(1).setAlpha((int) (this.xINpNt2d * 255.0f));
            if (!this.bBHqyf) {
                this.ca3iT.getDrawable(0).setAlpha((int) ((1.0f - this.xINpNt2d) * 255.0f));
            }
            super.setImageDrawable(this.ca3iT);
        }
    }

    private void setOverlay(boolean z10) {
        this.bBHqyf = z10;
    }

    @Override // android.view.View
    public void draw(Canvas canvas) {
        super.draw(canvas);
    }

    public float getContrast() {
        return this.zYD7SXW6.osx7Pl0E;
    }

    public float getCrossfade() {
        return this.xINpNt2d;
    }

    public float getImagePanX() {
        return this.sRtu3PUY;
    }

    public float getImagePanY() {
        return this.ytgMq;
    }

    public float getImageRotate() {
        return this.qLTwSRg;
    }

    public float getImageZoom() {
        return this.lw3QOa;
    }

    public float getRound() {
        return this.vskcqLTQ;
    }

    public float getRoundPercent() {
        return this.fdmP9GD;
    }

    public float getSaturation() {
        return this.zYD7SXW6.ivfTYNl;
    }

    public float getWarmth() {
        return this.zYD7SXW6.dUI84;
    }

    public final void ivfTYNl() {
        if (Float.isNaN(this.sRtu3PUY) && Float.isNaN(this.ytgMq) && Float.isNaN(this.lw3QOa) && Float.isNaN(this.qLTwSRg)) {
            setScaleType(ImageView.ScaleType.FIT_CENTER);
        } else {
            zDWsfFRp();
        }
    }

    @Override // android.view.View
    public void layout(int i10, int i11, int i12, int i13) {
        super.layout(i10, i11, i12, i13);
        zDWsfFRp();
    }

    public void setAltImageResource(int i10) {
        Drawable drawableMutate = epklhjf.MY3jR.aXYSYCVY(getContext(), i10).mutate();
        this.xnFvJEz = drawableMutate;
        Drawable[] drawableArr = this.zigsCJW;
        drawableArr[0] = this.cOkM2;
        drawableArr[1] = drawableMutate;
        LayerDrawable layerDrawable = new LayerDrawable(this.zigsCJW);
        this.ca3iT = layerDrawable;
        super.setImageDrawable(layerDrawable);
        setCrossfade(this.xINpNt2d);
    }

    public void setBrightness(float f10) {
        ImageFilterView.RFQ3AA8 rfq3aa8 = this.zYD7SXW6;
        rfq3aa8.zDWsfFRp = f10;
        rfq3aa8.eLbhX59K(this);
    }

    public void setContrast(float f10) {
        ImageFilterView.RFQ3AA8 rfq3aa8 = this.zYD7SXW6;
        rfq3aa8.osx7Pl0E = f10;
        rfq3aa8.eLbhX59K(this);
    }

    public void setCrossfade(float f10) {
        this.xINpNt2d = f10;
        if (this.zigsCJW != null) {
            if (!this.bBHqyf) {
                this.ca3iT.getDrawable(0).setAlpha((int) ((1.0f - this.xINpNt2d) * 255.0f));
            }
            this.ca3iT.getDrawable(1).setAlpha((int) (this.xINpNt2d * 255.0f));
            super.setImageDrawable(this.ca3iT);
        }
    }

    @Override // androidx.appcompat.widget.AppCompatImageButton, android.widget.ImageView
    public void setImageDrawable(Drawable drawable) {
        if (this.xnFvJEz == null || drawable == null) {
            super.setImageDrawable(drawable);
            return;
        }
        Drawable drawableMutate = drawable.mutate();
        this.cOkM2 = drawableMutate;
        Drawable[] drawableArr = this.zigsCJW;
        drawableArr[0] = drawableMutate;
        drawableArr[1] = this.xnFvJEz;
        LayerDrawable layerDrawable = new LayerDrawable(this.zigsCJW);
        this.ca3iT = layerDrawable;
        super.setImageDrawable(layerDrawable);
        setCrossfade(this.xINpNt2d);
    }

    public void setImagePanX(float f10) {
        this.sRtu3PUY = f10;
        ivfTYNl();
    }

    public void setImagePanY(float f10) {
        this.ytgMq = f10;
        ivfTYNl();
    }

    @Override // androidx.appcompat.widget.AppCompatImageButton, android.widget.ImageView
    public void setImageResource(int i10) {
        if (this.xnFvJEz == null) {
            super.setImageResource(i10);
            return;
        }
        Drawable drawableMutate = epklhjf.MY3jR.aXYSYCVY(getContext(), i10).mutate();
        this.cOkM2 = drawableMutate;
        Drawable[] drawableArr = this.zigsCJW;
        drawableArr[0] = drawableMutate;
        drawableArr[1] = this.xnFvJEz;
        LayerDrawable layerDrawable = new LayerDrawable(this.zigsCJW);
        this.ca3iT = layerDrawable;
        super.setImageDrawable(layerDrawable);
        setCrossfade(this.xINpNt2d);
    }

    public void setImageRotate(float f10) {
        this.qLTwSRg = f10;
        ivfTYNl();
    }

    public void setImageZoom(float f10) {
        this.lw3QOa = f10;
        ivfTYNl();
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
        ImageFilterView.RFQ3AA8 rfq3aa8 = this.zYD7SXW6;
        rfq3aa8.ivfTYNl = f10;
        rfq3aa8.eLbhX59K(this);
    }

    public void setWarmth(float f10) {
        ImageFilterView.RFQ3AA8 rfq3aa8 = this.zYD7SXW6;
        rfq3aa8.dUI84 = f10;
        rfq3aa8.eLbhX59K(this);
    }

    public final void zDWsfFRp() {
        if (Float.isNaN(this.sRtu3PUY) && Float.isNaN(this.ytgMq) && Float.isNaN(this.lw3QOa) && Float.isNaN(this.qLTwSRg)) {
            return;
        }
        float f10 = Float.isNaN(this.sRtu3PUY) ? 0.0f : this.sRtu3PUY;
        float f11 = Float.isNaN(this.ytgMq) ? 0.0f : this.ytgMq;
        float f12 = Float.isNaN(this.lw3QOa) ? 1.0f : this.lw3QOa;
        float f13 = Float.isNaN(this.qLTwSRg) ? 0.0f : this.qLTwSRg;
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

    public ImageFilterButton(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.zYD7SXW6 = new ImageFilterView.RFQ3AA8();
        this.xINpNt2d = 0.0f;
        this.fdmP9GD = 0.0f;
        this.vskcqLTQ = Float.NaN;
        this.zigsCJW = new Drawable[2];
        this.bBHqyf = true;
        this.xnFvJEz = null;
        this.cOkM2 = null;
        this.sRtu3PUY = Float.NaN;
        this.ytgMq = Float.NaN;
        this.lw3QOa = Float.NaN;
        this.qLTwSRg = Float.NaN;
        eLbhX59K(context, attributeSet);
    }

    public ImageFilterButton(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        this.zYD7SXW6 = new ImageFilterView.RFQ3AA8();
        this.xINpNt2d = 0.0f;
        this.fdmP9GD = 0.0f;
        this.vskcqLTQ = Float.NaN;
        this.zigsCJW = new Drawable[2];
        this.bBHqyf = true;
        this.xnFvJEz = null;
        this.cOkM2 = null;
        this.sRtu3PUY = Float.NaN;
        this.ytgMq = Float.NaN;
        this.lw3QOa = Float.NaN;
        this.qLTwSRg = Float.NaN;
        eLbhX59K(context, attributeSet);
    }
}
