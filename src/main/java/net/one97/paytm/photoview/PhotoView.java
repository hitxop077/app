package net.one97.paytm.photoview;

import android.content.Context;
import android.graphics.Matrix;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.util.AttributeSet;
import android.view.View;
import android.widget.ImageView;
import p264ij.XbU7b;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public class PhotoView extends ImageView {
    public final MY3jR njNibPNp;
    public ImageView.ScaleType vo5p9AUA;

    public PhotoView(Context context) {
        this(context, null);
    }

    public Matrix getDisplayMatrix() {
        return this.njNibPNp.mTWLV();
    }

    public RectF getDisplayRect() {
        return this.njNibPNp.uYRSwDm();
    }

    @Deprecated
    public float getMaxScale() {
        return getMaximumScale();
    }

    public float getMaximumScale() {
        return this.njNibPNp.oyaOvpOs();
    }

    public float getMediumScale() {
        return this.njNibPNp.n84TFkA9();
    }

    @Deprecated
    public float getMidScale() {
        return getMediumScale();
    }

    @Deprecated
    public float getMinScale() {
        return getMinimumScale();
    }

    public float getMinimumScale() {
        return this.njNibPNp.bsO5Vo();
    }

    public float getScale() {
        return this.njNibPNp.sMxPLer();
    }

    @Override // android.widget.ImageView
    public ImageView.ScaleType getScaleType() {
        return this.njNibPNp.c1pvtY();
    }

    @Override // android.widget.ImageView, android.view.View
    public void onDetachedFromWindow() {
        this.njNibPNp.uTIfLNK0();
        super.onDetachedFromWindow();
    }

    public void setAllowParentInterceptOnEdge(boolean z10) {
        this.njNibPNp.wtGiK9b(z10);
    }

    @Override // android.widget.ImageView
    public void setImageDrawable(Drawable drawable) {
        super.setImageDrawable(drawable);
        MY3jR mY3jR = this.njNibPNp;
        if (mY3jR != null) {
            mY3jR.hOK23P5();
        }
    }

    @Override // android.widget.ImageView
    public void setImageResource(int i10) {
        super.setImageResource(i10);
        MY3jR mY3jR = this.njNibPNp;
        if (mY3jR != null) {
            mY3jR.hOK23P5();
        }
    }

    @Override // android.widget.ImageView
    public void setImageURI(Uri uri) {
        super.setImageURI(uri);
        MY3jR mY3jR = this.njNibPNp;
        if (mY3jR != null) {
            mY3jR.hOK23P5();
        }
    }

    @Deprecated
    public void setMaxScale(float f10) {
        setMaximumScale(f10);
    }

    public void setMaximumScale(float f10) {
        this.njNibPNp.fk0tr(f10);
    }

    public void setMediumScale(float f10) {
        this.njNibPNp.z3luKc(f10);
    }

    @Deprecated
    public void setMidScale(float f10) {
        setMediumScale(f10);
    }

    @Deprecated
    public void setMinScale(float f10) {
        setMinimumScale(f10);
    }

    public void setMinimumScale(float f10) {
        this.njNibPNp.egsKh(f10);
    }

    @Override // android.view.View
    public void setOnLongClickListener(View.OnLongClickListener onLongClickListener) {
        this.njNibPNp.ceTXybVl(onLongClickListener);
    }

    public void setOnMatrixChangeListener(MY3jR.N1vNRFSd n1vNRFSd) {
        this.njNibPNp.d3penA(n1vNRFSd);
    }

    public void setOnPhotoTapListener(MY3jR.XbU7b xbU7b) {
        this.njNibPNp.f4bPf(xbU7b);
    }

    public void setOnScaleChangeListener(XbU7b xbU7b) {
        this.njNibPNp.myMyVU(xbU7b);
    }

    public void setOnViewTapListener(MY3jR.W7Cnq5 w7Cnq5) {
        this.njNibPNp.sgXstV(w7Cnq5);
    }

    public void setPhotoViewRotation(float f10) {
        this.njNibPNp.ydGaB1bU(f10);
    }

    public void setScale(float f10) {
        this.njNibPNp.aNB31q(f10);
    }

    @Override // android.widget.ImageView
    public void setScaleType(ImageView.ScaleType scaleType) {
        MY3jR mY3jR = this.njNibPNp;
        if (mY3jR != null) {
            mY3jR.m7KrVcu(scaleType);
        } else {
            this.vo5p9AUA = scaleType;
        }
    }

    public void setZoomable(boolean z10) {
        this.njNibPNp.rrOpSI(z10);
    }

    public PhotoView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public void setScale(float f10, boolean z10) {
        this.njNibPNp.sVizei(f10, z10);
    }

    public PhotoView(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        super.setScaleType(ImageView.ScaleType.MATRIX);
        this.njNibPNp = new MY3jR(this);
        ImageView.ScaleType scaleType = this.vo5p9AUA;
        if (scaleType != null) {
            setScaleType(scaleType);
            this.vo5p9AUA = null;
        }
    }

    public void setScale(float f10, float f11, float f12, boolean z10) {
        this.njNibPNp.fIz14cTt(f10, f11, f12, z10);
    }
}
