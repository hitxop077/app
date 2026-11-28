package com.google.android.material.internal;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.View;
import android.widget.FrameLayout;
import androidx.core.view.B7egvu;
import androidx.core.view.HTDmd;
import androidx.core.view.RNKsLmd;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public class ScrimInsetsFrameLayout extends FrameLayout {
    public boolean fdmP9GD;
    public Rect gmzPK;
    public Drawable njNibPNp;
    public Rect vo5p9AUA;
    public boolean vskcqLTQ;
    public boolean xINpNt2d;
    public boolean zYD7SXW6;

    /* JADX INFO: compiled from: Obfuscated */
    public class MY3jR implements RNKsLmd {
        public MY3jR() {
        }

        @Override // androidx.core.view.RNKsLmd
        public HTDmd onApplyWindowInsets(View view, HTDmd hTDmd) {
            ScrimInsetsFrameLayout scrimInsetsFrameLayout = ScrimInsetsFrameLayout.this;
            if (scrimInsetsFrameLayout.vo5p9AUA == null) {
                scrimInsetsFrameLayout.vo5p9AUA = new Rect();
            }
            ScrimInsetsFrameLayout.this.vo5p9AUA.set(hTDmd.qLLw0g(), hTDmd.uTIfLNK0(), hTDmd.q1ORKN(), hTDmd.zPJpxWz());
            ScrimInsetsFrameLayout.this.eszJ2B0a(hTDmd);
            ScrimInsetsFrameLayout.this.setWillNotDraw(!hTDmd.uYRSwDm() || ScrimInsetsFrameLayout.this.njNibPNp == null);
            B7egvu.zlPyDfl(ScrimInsetsFrameLayout.this);
            return hTDmd.eLbhX59K();
        }
    }

    public ScrimInsetsFrameLayout(Context context) {
        this(context, null);
    }

    @Override // android.view.View
    public void draw(Canvas canvas) {
        super.draw(canvas);
        int width = getWidth();
        int height = getHeight();
        if (this.vo5p9AUA == null || this.njNibPNp == null) {
            return;
        }
        int iSave = canvas.save();
        canvas.translate(getScrollX(), getScrollY());
        if (this.zYD7SXW6) {
            this.gmzPK.set(0, 0, width, this.vo5p9AUA.top);
            this.njNibPNp.setBounds(this.gmzPK);
            this.njNibPNp.draw(canvas);
        }
        if (this.xINpNt2d) {
            this.gmzPK.set(0, height - this.vo5p9AUA.bottom, width, height);
            this.njNibPNp.setBounds(this.gmzPK);
            this.njNibPNp.draw(canvas);
        }
        if (this.fdmP9GD) {
            Rect rect = this.gmzPK;
            Rect rect2 = this.vo5p9AUA;
            rect.set(0, rect2.top, rect2.left, height - rect2.bottom);
            this.njNibPNp.setBounds(this.gmzPK);
            this.njNibPNp.draw(canvas);
        }
        if (this.vskcqLTQ) {
            Rect rect3 = this.gmzPK;
            Rect rect4 = this.vo5p9AUA;
            rect3.set(width - rect4.right, rect4.top, width, height - rect4.bottom);
            this.njNibPNp.setBounds(this.gmzPK);
            this.njNibPNp.draw(canvas);
        }
        canvas.restoreToCount(iSave);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        Drawable drawable = this.njNibPNp;
        if (drawable != null) {
            drawable.setCallback(this);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        Drawable drawable = this.njNibPNp;
        if (drawable != null) {
            drawable.setCallback(null);
        }
    }

    public void setDrawBottomInsetForeground(boolean z10) {
        this.xINpNt2d = z10;
    }

    public void setDrawLeftInsetForeground(boolean z10) {
        this.fdmP9GD = z10;
    }

    public void setDrawRightInsetForeground(boolean z10) {
        this.vskcqLTQ = z10;
    }

    public void setDrawTopInsetForeground(boolean z10) {
        this.zYD7SXW6 = z10;
    }

    public void setScrimInsetForeground(Drawable drawable) {
        this.njNibPNp = drawable;
    }

    public ScrimInsetsFrameLayout(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public ScrimInsetsFrameLayout(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        this.gmzPK = new Rect();
        this.zYD7SXW6 = true;
        this.xINpNt2d = true;
        this.fdmP9GD = true;
        this.vskcqLTQ = true;
        TypedArray typedArrayRjljd6i = IMpOqqn.rjljd6i(context, attributeSet, g13xi.VVpVRy.ScrimInsetsFrameLayout, i10, g13xi.Bv3FS.Widget_Design_ScrimInsetsFrameLayout, new int[0]);
        this.njNibPNp = typedArrayRjljd6i.getDrawable(g13xi.VVpVRy.ScrimInsetsFrameLayout_insetForeground);
        typedArrayRjljd6i.recycle();
        setWillNotDraw(true);
        B7egvu.oG3PNj(this, new MY3jR());
    }

    public void eszJ2B0a(HTDmd hTDmd) {
    }
}
