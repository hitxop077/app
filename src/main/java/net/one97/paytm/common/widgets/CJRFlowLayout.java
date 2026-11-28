package net.one97.paytm.common.widgets;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
public class CJRFlowLayout extends ViewGroup {
    public Paint gmzPK;
    public int njNibPNp;
    public int vo5p9AUA;

    public CJRFlowLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, Jg4Z0Io9.FlowLayout);
        try {
            this.njNibPNp = typedArrayObtainStyledAttributes.getDimensionPixelSize(Jg4Z0Io9.FlowLayout_horizontalSpacing, 0);
            this.vo5p9AUA = typedArrayObtainStyledAttributes.getDimensionPixelSize(Jg4Z0Io9.FlowLayout_verticalSpacing, 0);
            typedArrayObtainStyledAttributes.recycle();
            Paint paint = new Paint();
            this.gmzPK = paint;
            paint.setAntiAlias(true);
            this.gmzPK.setColor(-65536);
            this.gmzPK.setStrokeWidth(2.0f);
        } catch (Throwable th2) {
            typedArrayObtainStyledAttributes.recycle();
            throw th2;
        }
    }

    @Override // android.view.ViewGroup
    /* JADX INFO: renamed from: aXYSYCVY, reason: merged with bridge method [inline-methods] */
    public LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        return new LayoutParams(getContext(), attributeSet);
    }

    @Override // android.view.ViewGroup
    public boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return layoutParams instanceof LayoutParams;
    }

    @Override // android.view.ViewGroup
    public boolean drawChild(Canvas canvas, View view, long j10) {
        boolean zDrawChild = super.drawChild(canvas, view, j10);
        LayoutParams layoutParams = (LayoutParams) view.getLayoutParams();
        if (layoutParams.eLbhX59K > 0) {
            float right = view.getRight();
            float top = view.getTop() + (view.getHeight() / 2.0f);
            float f10 = top - 4.0f;
            float f11 = top + 4.0f;
            canvas.drawLine(right, f10, right, f11, this.gmzPK);
            canvas.drawLine(right, top, right + layoutParams.eLbhX59K, top, this.gmzPK);
            int i10 = layoutParams.eLbhX59K;
            canvas.drawLine(right + i10, f10, right + i10, f11, this.gmzPK);
        }
        if (layoutParams.zDWsfFRp) {
            float right2 = view.getRight();
            float top2 = view.getTop() + (view.getHeight() / 2.0f);
            float f12 = top2 + 6.0f;
            canvas.drawLine(right2, top2, right2, f12, this.gmzPK);
            canvas.drawLine(right2, f12, right2 + 6.0f, f12, this.gmzPK);
        }
        return zDrawChild;
    }

    @Override // android.view.ViewGroup
    /* JADX INFO: renamed from: eLbhX59K, reason: merged with bridge method [inline-methods] */
    public LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return new LayoutParams(layoutParams.width, layoutParams.height);
    }

    @Override // android.view.ViewGroup
    /* JADX INFO: renamed from: eszJ2B0a, reason: merged with bridge method [inline-methods] */
    public LayoutParams generateDefaultLayoutParams() {
        return new LayoutParams(-2, -2);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onLayout(boolean z10, int i10, int i11, int i12, int i13) {
        int childCount = getChildCount();
        for (int i14 = 0; i14 < childCount; i14++) {
            View childAt = getChildAt(i14);
            LayoutParams layoutParams = (LayoutParams) childAt.getLayoutParams();
            int i15 = layoutParams.eszJ2B0a;
            childAt.layout(i15, layoutParams.aXYSYCVY, childAt.getMeasuredWidth() + i15, layoutParams.aXYSYCVY + childAt.getMeasuredHeight());
        }
    }

    @Override // android.view.View
    public void onMeasure(int i10, int i11) {
        boolean z10;
        int size = View.MeasureSpec.getSize(i10) - getPaddingRight();
        boolean z11 = View.MeasureSpec.getMode(i10) != 0;
        int paddingLeft = getPaddingLeft();
        int paddingTop = getPaddingTop();
        int childCount = getChildCount();
        int i12 = 0;
        boolean z12 = false;
        int iMax = 0;
        int i13 = 0;
        int iMax2 = 0;
        boolean z13 = false;
        while (i12 < childCount) {
            View childAt = getChildAt(i12);
            measureChild(childAt, i10, i11);
            LayoutParams layoutParams = (LayoutParams) childAt.getLayoutParams();
            int i14 = this.njNibPNp;
            int i15 = layoutParams.eLbhX59K;
            if (i15 >= 0) {
                i14 = i15;
            }
            if (!z11 || (!z13 && childAt.getMeasuredWidth() + paddingLeft <= size)) {
                z10 = false;
            } else {
                paddingTop += iMax2 + this.vo5p9AUA;
                iMax = Math.max(iMax, paddingLeft - i14);
                paddingLeft = getPaddingLeft();
                z10 = true;
                iMax2 = 0;
            }
            iMax2 = Math.max(iMax2, childAt.getMeasuredHeight());
            layoutParams.eszJ2B0a = paddingLeft;
            layoutParams.aXYSYCVY = paddingTop;
            paddingLeft += childAt.getMeasuredWidth() + i14;
            z13 = layoutParams.zDWsfFRp;
            i12++;
            i13 = i14;
            z12 = z10;
        }
        if (!z12) {
            iMax = Math.max(iMax, paddingLeft - i13);
        }
        setMeasuredDimension(View.resolveSize(iMax + getPaddingRight(), i10), View.resolveSize(paddingTop + iMax2 + getPaddingBottom(), i11));
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static class LayoutParams extends ViewGroup.LayoutParams {
        public int aXYSYCVY;
        public int eLbhX59K;
        public int eszJ2B0a;
        public boolean zDWsfFRp;

        public LayoutParams(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, Jg4Z0Io9.FlowLayout_LayoutParams);
            try {
                this.eLbhX59K = typedArrayObtainStyledAttributes.getDimensionPixelSize(Jg4Z0Io9.FlowLayout_LayoutParams_layout_horizontalSpacing, -1);
                this.zDWsfFRp = typedArrayObtainStyledAttributes.getBoolean(Jg4Z0Io9.FlowLayout_LayoutParams_layout_breakLine, false);
            } finally {
                typedArrayObtainStyledAttributes.recycle();
            }
        }

        public LayoutParams(int i10, int i11) {
            super(i10, i11);
        }
    }
}
