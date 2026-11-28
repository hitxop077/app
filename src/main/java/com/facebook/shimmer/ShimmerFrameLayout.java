package com.facebook.shimmer;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.widget.FrameLayout;
import d1ox5kto.AAnYcst;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public class ShimmerFrameLayout extends FrameLayout {
    public boolean gmzPK;
    public final Paint njNibPNp;
    public final AAnYcst vo5p9AUA;

    public ShimmerFrameLayout(Context context) {
        super(context);
        this.njNibPNp = new Paint();
        this.vo5p9AUA = new AAnYcst();
        this.gmzPK = true;
        eszJ2B0a(context, null);
    }

    public ShimmerFrameLayout aXYSYCVY(MY3jR mY3jR) {
        this.vo5p9AUA.zDWsfFRp(mY3jR);
        if (mY3jR == null || !mY3jR.yxejkub) {
            setLayerType(0, null);
            return this;
        }
        setLayerType(2, this.njNibPNp);
        return this;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
        if (this.gmzPK) {
            this.vo5p9AUA.draw(canvas);
        }
    }

    public void eLbhX59K() {
        this.vo5p9AUA.ivfTYNl();
    }

    public final void eszJ2B0a(Context context, AttributeSet attributeSet) {
        setWillNotDraw(false);
        this.vo5p9AUA.setCallback(this);
        if (attributeSet == null) {
            aXYSYCVY(new MY3jR.C0839MY3jR().eszJ2B0a());
            return;
        }
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, d1ox5kto.MY3jR.ShimmerFrameLayout, 0, 0);
        try {
            int i10 = d1ox5kto.MY3jR.ShimmerFrameLayout_shimmer_colored;
            aXYSYCVY(((typedArrayObtainStyledAttributes.hasValue(i10) && typedArrayObtainStyledAttributes.getBoolean(i10, false)) ? new MY3jR.RFQ3AA8() : new MY3jR.C0839MY3jR()).eLbhX59K(typedArrayObtainStyledAttributes).eszJ2B0a());
        } finally {
            typedArrayObtainStyledAttributes.recycle();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.vo5p9AUA.aXYSYCVY();
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        zDWsfFRp();
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public void onLayout(boolean z10, int i10, int i11, int i12, int i13) {
        super.onLayout(z10, i10, i11, i12, i13);
        this.vo5p9AUA.setBounds(0, 0, getWidth(), getHeight());
    }

    @Override // android.view.View
    public boolean verifyDrawable(Drawable drawable) {
        return super.verifyDrawable(drawable) || drawable == this.vo5p9AUA;
    }

    public void zDWsfFRp() {
        this.vo5p9AUA.osx7Pl0E();
    }

    public ShimmerFrameLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.njNibPNp = new Paint();
        this.vo5p9AUA = new AAnYcst();
        this.gmzPK = true;
        eszJ2B0a(context, attributeSet);
    }

    public ShimmerFrameLayout(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        this.njNibPNp = new Paint();
        this.vo5p9AUA = new AAnYcst();
        this.gmzPK = true;
        eszJ2B0a(context, attributeSet);
    }
}
