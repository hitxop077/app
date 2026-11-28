package com.google.android.exoplayer2.ui;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.View;
import android.widget.FrameLayout;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class AspectRatioFrameLayout extends FrameLayout {
    public int gmzPK;
    public final RFQ3AA8 njNibPNp;
    public float vo5p9AUA;

    /* JADX INFO: compiled from: Obfuscated */
    public interface AAnYcst {
    }

    /* JADX INFO: compiled from: Obfuscated */
    public final class RFQ3AA8 implements Runnable {
        public boolean gmzPK;
        public float njNibPNp;
        public float vo5p9AUA;
        public boolean zYD7SXW6;

        public RFQ3AA8() {
        }

        public void eszJ2B0a(float f10, float f11, boolean z10) {
            this.njNibPNp = f10;
            this.vo5p9AUA = f11;
            this.gmzPK = z10;
            if (this.zYD7SXW6) {
                return;
            }
            this.zYD7SXW6 = true;
            AspectRatioFrameLayout.this.post(this);
        }

        @Override // java.lang.Runnable
        public void run() {
            this.zYD7SXW6 = false;
            AspectRatioFrameLayout.eszJ2B0a(AspectRatioFrameLayout.this);
        }
    }

    public AspectRatioFrameLayout(Context context) {
        this(context, null);
    }

    public static /* synthetic */ AAnYcst eszJ2B0a(AspectRatioFrameLayout aspectRatioFrameLayout) {
        aspectRatioFrameLayout.getClass();
        return null;
    }

    public int getResizeMode() {
        return this.gmzPK;
    }

    @Override // android.widget.FrameLayout, android.view.View
    public void onMeasure(int i10, int i11) {
        float f10;
        float f11;
        super.onMeasure(i10, i11);
        if (this.vo5p9AUA <= 0.0f) {
            return;
        }
        int measuredWidth = getMeasuredWidth();
        int measuredHeight = getMeasuredHeight();
        float f12 = measuredWidth;
        float f13 = measuredHeight;
        float f14 = f12 / f13;
        float f15 = (this.vo5p9AUA / f14) - 1.0f;
        if (Math.abs(f15) <= 0.01f) {
            this.njNibPNp.eszJ2B0a(this.vo5p9AUA, f14, false);
            return;
        }
        int i12 = this.gmzPK;
        if (i12 != 0) {
            if (i12 != 1) {
                if (i12 == 2) {
                    f10 = this.vo5p9AUA;
                } else if (i12 == 4) {
                    if (f15 > 0.0f) {
                        f10 = this.vo5p9AUA;
                    } else {
                        f11 = this.vo5p9AUA;
                    }
                }
                measuredWidth = (int) (f13 * f10);
            } else {
                f11 = this.vo5p9AUA;
            }
            measuredHeight = (int) (f12 / f11);
        } else if (f15 > 0.0f) {
            f11 = this.vo5p9AUA;
            measuredHeight = (int) (f12 / f11);
        } else {
            f10 = this.vo5p9AUA;
            measuredWidth = (int) (f13 * f10);
        }
        this.njNibPNp.eszJ2B0a(this.vo5p9AUA, f14, true);
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(measuredWidth, 1073741824), View.MeasureSpec.makeMeasureSpec(measuredHeight, 1073741824));
    }

    public void setAspectRatio(float f10) {
        if (this.vo5p9AUA != f10) {
            this.vo5p9AUA = f10;
            requestLayout();
        }
    }

    public void setResizeMode(int i10) {
        if (this.gmzPK != i10) {
            this.gmzPK = i10;
            requestLayout();
        }
    }

    public AspectRatioFrameLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.gmzPK = 0;
        if (attributeSet != null) {
            TypedArray typedArrayObtainStyledAttributes = context.getTheme().obtainStyledAttributes(attributeSet, JmXmcSi.AspectRatioFrameLayout, 0, 0);
            try {
                this.gmzPK = typedArrayObtainStyledAttributes.getInt(JmXmcSi.AspectRatioFrameLayout_resize_mode, 0);
                typedArrayObtainStyledAttributes.recycle();
            } catch (Throwable th2) {
                typedArrayObtainStyledAttributes.recycle();
                throw th2;
            }
        }
        this.njNibPNp = new RFQ3AA8();
    }

    public void setAspectRatioListener(AAnYcst aAnYcst) {
    }
}
