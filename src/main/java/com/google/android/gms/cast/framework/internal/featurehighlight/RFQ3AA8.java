package com.google.android.gms.cast.framework.internal.featurehighlight;

import android.content.res.Resources;
import android.graphics.Rect;
import android.view.View;
import android.view.ViewGroup;
import n6gcj6.XbU7b;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class RFQ3AA8 {
    public final int aXYSYCVY;
    public final int eLbhX59K;
    public final Rect eszJ2B0a = new Rect();
    public final int ivfTYNl;
    public final zzh osx7Pl0E;
    public final int zDWsfFRp;

    public RFQ3AA8(zzh zzhVar) {
        this.osx7Pl0E = zzhVar;
        Resources resources = zzhVar.getResources();
        this.aXYSYCVY = resources.getDimensionPixelSize(XbU7b.cast_libraries_material_featurehighlight_inner_radius);
        this.eLbhX59K = resources.getDimensionPixelOffset(XbU7b.cast_libraries_material_featurehighlight_inner_margin);
        this.zDWsfFRp = resources.getDimensionPixelSize(XbU7b.cast_libraries_material_featurehighlight_text_max_width);
        this.ivfTYNl = resources.getDimensionPixelSize(XbU7b.cast_libraries_material_featurehighlight_text_horizontal_offset);
    }

    public final int aXYSYCVY(View view, int i10, int i11, int i12, int i13) {
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
        int i14 = i12 / 2;
        int i15 = i13 - i10 <= i11 - i13 ? (i13 - i14) + this.ivfTYNl : (i13 - i14) - this.ivfTYNl;
        int i16 = marginLayoutParams.leftMargin;
        if (i15 - i16 < i10) {
            return i10 + i16;
        }
        int i17 = marginLayoutParams.rightMargin;
        return (i15 + i12) + i17 > i11 ? (i11 - i12) - i17 : i15;
    }

    public final void eLbhX59K(View view, int i10, int i11) {
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
        view.measure(View.MeasureSpec.makeMeasureSpec(Math.min((i10 - marginLayoutParams.leftMargin) - marginLayoutParams.rightMargin, this.zDWsfFRp), 1073741824), View.MeasureSpec.makeMeasureSpec(i11, Integer.MIN_VALUE));
    }

    public final void eszJ2B0a(Rect rect, Rect rect2) {
        RFQ3AA8 rfq3aa8;
        View viewEszJ2B0a = this.osx7Pl0E.eszJ2B0a();
        if (rect.isEmpty() || rect2.isEmpty()) {
            rfq3aa8 = this;
            viewEszJ2B0a.layout(0, 0, 0, 0);
        } else {
            int iCenterY = rect.centerY();
            int iCenterX = rect.centerX();
            int iCenterY2 = rect2.centerY();
            int iHeight = rect.height();
            int i10 = this.aXYSYCVY;
            int iMax = Math.max(i10 + i10, iHeight) / 2;
            int i11 = this.eLbhX59K;
            int i12 = iCenterY + iMax + i11;
            if (iCenterY < iCenterY2) {
                eLbhX59K(viewEszJ2B0a, rect2.width(), rect2.bottom - i12);
                rfq3aa8 = this;
                int iAXYSYCVY = rfq3aa8.aXYSYCVY(viewEszJ2B0a, rect2.left, rect2.right, viewEszJ2B0a.getMeasuredWidth(), iCenterX);
                viewEszJ2B0a.layout(iAXYSYCVY, i12, viewEszJ2B0a.getMeasuredWidth() + iAXYSYCVY, viewEszJ2B0a.getMeasuredHeight() + i12);
            } else {
                rfq3aa8 = this;
                int i13 = (iCenterY - iMax) - i11;
                eLbhX59K(viewEszJ2B0a, rect2.width(), i13 - rect2.top);
                int iAXYSYCVY2 = rfq3aa8.aXYSYCVY(viewEszJ2B0a, rect2.left, rect2.right, viewEszJ2B0a.getMeasuredWidth(), iCenterX);
                viewEszJ2B0a.layout(iAXYSYCVY2, i13 - viewEszJ2B0a.getMeasuredHeight(), viewEszJ2B0a.getMeasuredWidth() + iAXYSYCVY2, i13);
            }
        }
        rfq3aa8.eszJ2B0a.set(viewEszJ2B0a.getLeft(), viewEszJ2B0a.getTop(), viewEszJ2B0a.getRight(), viewEszJ2B0a.getBottom());
        rfq3aa8.osx7Pl0E.ivfTYNl().eLbhX59K(rect, rfq3aa8.eszJ2B0a);
        rfq3aa8.osx7Pl0E.eLbhX59K().eszJ2B0a(rect);
    }
}
