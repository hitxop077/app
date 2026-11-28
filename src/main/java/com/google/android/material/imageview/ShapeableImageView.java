package com.google.android.material.imageview;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Outline;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.Rect;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewOutlineProvider;
import androidx.appcompat.widget.AppCompatImageView;
import g13xi.Bv3FS;
import g13xi.VVpVRy;
import q2br1ibc.Gyx10a;
import q2br1ibc.HicDZW;
import q2br1ibc.SFMiYa;
import q2br1ibc.U080F;
import qphrm.RFQ3AA8;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public class ShapeableImageView extends AppCompatImageView implements Gyx10a {
    public static final int qLTwSRg = Bv3FS.Widget_MaterialComponents_ShapeableImageView;
    public int bBHqyf;
    public int cOkM2;
    public int ca3iT;
    public SFMiYa dNE3s;
    public final Path fdmP9GD;
    public final RectF gmzPK;
    public float i2VlO;
    public boolean lw3QOa;
    public final U080F njNibPNp;
    public HicDZW pz7TsV;
    public int sRtu3PUY;
    public final RectF vo5p9AUA;
    public ColorStateList vskcqLTQ;
    public final Paint xINpNt2d;
    public int xnFvJEz;
    public int ytgMq;
    public final Paint zYD7SXW6;
    public Path zigsCJW;

    /* JADX INFO: compiled from: Obfuscated */
    public class MY3jR extends ViewOutlineProvider {
        public final Rect eszJ2B0a = new Rect();

        public MY3jR() {
        }

        @Override // android.view.ViewOutlineProvider
        public void getOutline(View view, Outline outline) {
            if (ShapeableImageView.this.dNE3s == null) {
                return;
            }
            if (ShapeableImageView.this.pz7TsV == null) {
                ShapeableImageView.this.pz7TsV = new HicDZW(ShapeableImageView.this.dNE3s);
            }
            ShapeableImageView.this.vo5p9AUA.round(this.eszJ2B0a);
            ShapeableImageView.this.pz7TsV.setBounds(this.eszJ2B0a);
            ShapeableImageView.this.pz7TsV.getOutline(outline);
        }
    }

    public ShapeableImageView(Context context) {
        this(context, null, 0);
    }

    private boolean qLLw0g() {
        return getLayoutDirection() == 1;
    }

    public int getContentPaddingBottom() {
        return this.cOkM2;
    }

    public final int getContentPaddingEnd() {
        int i10 = this.ytgMq;
        if (i10 != Integer.MIN_VALUE) {
            return i10;
        }
        return qLLw0g() ? this.ca3iT : this.xnFvJEz;
    }

    public int getContentPaddingLeft() {
        int i10;
        int i11;
        if (zPJpxWz()) {
            if (qLLw0g() && (i11 = this.ytgMq) != Integer.MIN_VALUE) {
                return i11;
            }
            if (!qLLw0g() && (i10 = this.sRtu3PUY) != Integer.MIN_VALUE) {
                return i10;
            }
        }
        return this.ca3iT;
    }

    public int getContentPaddingRight() {
        int i10;
        int i11;
        if (zPJpxWz()) {
            if (qLLw0g() && (i11 = this.sRtu3PUY) != Integer.MIN_VALUE) {
                return i11;
            }
            if (!qLLw0g() && (i10 = this.ytgMq) != Integer.MIN_VALUE) {
                return i10;
            }
        }
        return this.xnFvJEz;
    }

    public final int getContentPaddingStart() {
        int i10 = this.sRtu3PUY;
        if (i10 != Integer.MIN_VALUE) {
            return i10;
        }
        return qLLw0g() ? this.xnFvJEz : this.ca3iT;
    }

    public int getContentPaddingTop() {
        return this.bBHqyf;
    }

    @Override // android.view.View
    public int getPaddingBottom() {
        return super.getPaddingBottom() - getContentPaddingBottom();
    }

    @Override // android.view.View
    public int getPaddingEnd() {
        return super.getPaddingEnd() - getContentPaddingEnd();
    }

    @Override // android.view.View
    public int getPaddingLeft() {
        return super.getPaddingLeft() - getContentPaddingLeft();
    }

    @Override // android.view.View
    public int getPaddingRight() {
        return super.getPaddingRight() - getContentPaddingRight();
    }

    @Override // android.view.View
    public int getPaddingStart() {
        return super.getPaddingStart() - getContentPaddingStart();
    }

    @Override // android.view.View
    public int getPaddingTop() {
        return super.getPaddingTop() - getContentPaddingTop();
    }

    public SFMiYa getShapeAppearanceModel() {
        return this.dNE3s;
    }

    public ColorStateList getStrokeColor() {
        return this.vskcqLTQ;
    }

    public float getStrokeWidth() {
        return this.i2VlO;
    }

    @Override // android.widget.ImageView, android.view.View
    public void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        canvas.drawPath(this.zigsCJW, this.xINpNt2d);
        rjljd6i(canvas);
    }

    @Override // android.widget.ImageView, android.view.View
    public void onMeasure(int i10, int i11) {
        super.onMeasure(i10, i11);
        if (!this.lw3QOa && isLayoutDirectionResolved()) {
            this.lw3QOa = true;
            if (isPaddingRelative() || zPJpxWz()) {
                setPaddingRelative(super.getPaddingStart(), super.getPaddingTop(), super.getPaddingEnd(), super.getPaddingBottom());
            } else {
                setPadding(super.getPaddingLeft(), super.getPaddingTop(), super.getPaddingRight(), super.getPaddingBottom());
            }
        }
    }

    @Override // android.view.View
    public void onSizeChanged(int i10, int i11, int i12, int i13) {
        super.onSizeChanged(i10, i11, i12, i13);
        q1ORKN(i10, i11);
    }

    public final void q1ORKN(int i10, int i11) {
        this.vo5p9AUA.set(getPaddingLeft(), getPaddingTop(), i10 - getPaddingRight(), i11 - getPaddingBottom());
        this.njNibPNp.zDWsfFRp(this.dNE3s, 1.0f, this.vo5p9AUA, this.fdmP9GD);
        this.zigsCJW.rewind();
        this.zigsCJW.addPath(this.fdmP9GD);
        this.gmzPK.set(0.0f, 0.0f, i10, i11);
        this.zigsCJW.addRect(this.gmzPK, Path.Direction.CCW);
    }

    public final void rjljd6i(Canvas canvas) {
        if (this.vskcqLTQ == null) {
            return;
        }
        this.zYD7SXW6.setStrokeWidth(this.i2VlO);
        int colorForState = this.vskcqLTQ.getColorForState(getDrawableState(), this.vskcqLTQ.getDefaultColor());
        if (this.i2VlO <= 0.0f || colorForState == 0) {
            return;
        }
        this.zYD7SXW6.setColor(colorForState);
        canvas.drawPath(this.fdmP9GD, this.zYD7SXW6);
    }

    public void setContentPadding(int i10, int i11, int i12, int i13) {
        this.sRtu3PUY = Integer.MIN_VALUE;
        this.ytgMq = Integer.MIN_VALUE;
        super.setPadding((super.getPaddingLeft() - this.ca3iT) + i10, (super.getPaddingTop() - this.bBHqyf) + i11, (super.getPaddingRight() - this.xnFvJEz) + i12, (super.getPaddingBottom() - this.cOkM2) + i13);
        this.ca3iT = i10;
        this.bBHqyf = i11;
        this.xnFvJEz = i12;
        this.cOkM2 = i13;
    }

    public void setContentPaddingRelative(int i10, int i11, int i12, int i13) {
        super.setPaddingRelative((super.getPaddingStart() - getContentPaddingStart()) + i10, (super.getPaddingTop() - this.bBHqyf) + i11, (super.getPaddingEnd() - getContentPaddingEnd()) + i12, (super.getPaddingBottom() - this.cOkM2) + i13);
        this.ca3iT = qLLw0g() ? i12 : i10;
        this.bBHqyf = i11;
        if (!qLLw0g()) {
            i10 = i12;
        }
        this.xnFvJEz = i10;
        this.cOkM2 = i13;
    }

    @Override // android.view.View
    public void setPadding(int i10, int i11, int i12, int i13) {
        super.setPadding(i10 + getContentPaddingLeft(), i11 + getContentPaddingTop(), i12 + getContentPaddingRight(), i13 + getContentPaddingBottom());
    }

    @Override // android.view.View
    public void setPaddingRelative(int i10, int i11, int i12, int i13) {
        super.setPaddingRelative(i10 + getContentPaddingStart(), i11 + getContentPaddingTop(), i12 + getContentPaddingEnd(), i13 + getContentPaddingBottom());
    }

    @Override // q2br1ibc.Gyx10a
    public void setShapeAppearanceModel(SFMiYa sFMiYa) {
        this.dNE3s = sFMiYa;
        HicDZW hicDZW = this.pz7TsV;
        if (hicDZW != null) {
            hicDZW.setShapeAppearanceModel(sFMiYa);
        }
        q1ORKN(getWidth(), getHeight());
        invalidate();
        invalidateOutline();
    }

    public void setStrokeColor(ColorStateList colorStateList) {
        this.vskcqLTQ = colorStateList;
        invalidate();
    }

    public void setStrokeColorResource(int i10) {
        setStrokeColor(epklhjf.MY3jR.eszJ2B0a(getContext(), i10));
    }

    public void setStrokeWidth(float f10) {
        if (this.i2VlO != f10) {
            this.i2VlO = f10;
            invalidate();
        }
    }

    public void setStrokeWidthResource(int i10) {
        setStrokeWidth(getResources().getDimensionPixelSize(i10));
    }

    public final boolean zPJpxWz() {
        return (this.sRtu3PUY == Integer.MIN_VALUE && this.ytgMq == Integer.MIN_VALUE) ? false : true;
    }

    public ShapeableImageView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public ShapeableImageView(Context context, AttributeSet attributeSet, int i10) {
        int i11 = qLTwSRg;
        super(v8wlk89.MY3jR.eLbhX59K(context, attributeSet, i10, i11), attributeSet, i10);
        this.njNibPNp = U080F.qLLw0g();
        this.fdmP9GD = new Path();
        this.lw3QOa = false;
        Context context2 = getContext();
        Paint paint = new Paint();
        this.xINpNt2d = paint;
        paint.setAntiAlias(true);
        paint.setColor(-1);
        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_OUT));
        this.vo5p9AUA = new RectF();
        this.gmzPK = new RectF();
        this.zigsCJW = new Path();
        TypedArray typedArrayObtainStyledAttributes = context2.obtainStyledAttributes(attributeSet, VVpVRy.ShapeableImageView, i10, i11);
        setLayerType(2, null);
        this.vskcqLTQ = RFQ3AA8.eszJ2B0a(context2, typedArrayObtainStyledAttributes, VVpVRy.ShapeableImageView_strokeColor);
        this.i2VlO = typedArrayObtainStyledAttributes.getDimensionPixelSize(VVpVRy.ShapeableImageView_strokeWidth, 0);
        int dimensionPixelSize = typedArrayObtainStyledAttributes.getDimensionPixelSize(VVpVRy.ShapeableImageView_contentPadding, 0);
        this.ca3iT = dimensionPixelSize;
        this.bBHqyf = dimensionPixelSize;
        this.xnFvJEz = dimensionPixelSize;
        this.cOkM2 = dimensionPixelSize;
        this.ca3iT = typedArrayObtainStyledAttributes.getDimensionPixelSize(VVpVRy.ShapeableImageView_contentPaddingLeft, dimensionPixelSize);
        this.bBHqyf = typedArrayObtainStyledAttributes.getDimensionPixelSize(VVpVRy.ShapeableImageView_contentPaddingTop, dimensionPixelSize);
        this.xnFvJEz = typedArrayObtainStyledAttributes.getDimensionPixelSize(VVpVRy.ShapeableImageView_contentPaddingRight, dimensionPixelSize);
        this.cOkM2 = typedArrayObtainStyledAttributes.getDimensionPixelSize(VVpVRy.ShapeableImageView_contentPaddingBottom, dimensionPixelSize);
        this.sRtu3PUY = typedArrayObtainStyledAttributes.getDimensionPixelSize(VVpVRy.ShapeableImageView_contentPaddingStart, Integer.MIN_VALUE);
        this.ytgMq = typedArrayObtainStyledAttributes.getDimensionPixelSize(VVpVRy.ShapeableImageView_contentPaddingEnd, Integer.MIN_VALUE);
        typedArrayObtainStyledAttributes.recycle();
        Paint paint2 = new Paint();
        this.zYD7SXW6 = paint2;
        paint2.setStyle(Paint.Style.STROKE);
        paint2.setAntiAlias(true);
        this.dNE3s = SFMiYa.ivfTYNl(context2, attributeSet, i10, i11).uTIfLNK0();
        setOutlineProvider(new MY3jR());
    }
}
