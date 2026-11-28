package com.google.android.material.datepicker;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.InsetDrawable;
import android.graphics.drawable.RippleDrawable;
import android.widget.TextView;
import androidx.core.view.B7egvu;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class MY3jR {
    public final ColorStateList aXYSYCVY;
    public final ColorStateList eLbhX59K;
    public final Rect eszJ2B0a;
    public final int ivfTYNl;
    public final q2br1ibc.SFMiYa osx7Pl0E;
    public final ColorStateList zDWsfFRp;

    public MY3jR(ColorStateList colorStateList, ColorStateList colorStateList2, ColorStateList colorStateList3, int i10, q2br1ibc.SFMiYa sFMiYa, Rect rect) {
        wodoxfe.HicDZW.zDWsfFRp(rect.left);
        wodoxfe.HicDZW.zDWsfFRp(rect.top);
        wodoxfe.HicDZW.zDWsfFRp(rect.right);
        wodoxfe.HicDZW.zDWsfFRp(rect.bottom);
        this.eszJ2B0a = rect;
        this.aXYSYCVY = colorStateList2;
        this.eLbhX59K = colorStateList;
        this.zDWsfFRp = colorStateList3;
        this.ivfTYNl = i10;
        this.osx7Pl0E = sFMiYa;
    }

    public static MY3jR eszJ2B0a(Context context, int i10) {
        wodoxfe.HicDZW.aXYSYCVY(i10 != 0, "Cannot create a CalendarItemStyle with a styleResId of 0");
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(i10, g13xi.VVpVRy.MaterialCalendarItem);
        Rect rect = new Rect(typedArrayObtainStyledAttributes.getDimensionPixelOffset(g13xi.VVpVRy.MaterialCalendarItem_android_insetLeft, 0), typedArrayObtainStyledAttributes.getDimensionPixelOffset(g13xi.VVpVRy.MaterialCalendarItem_android_insetTop, 0), typedArrayObtainStyledAttributes.getDimensionPixelOffset(g13xi.VVpVRy.MaterialCalendarItem_android_insetRight, 0), typedArrayObtainStyledAttributes.getDimensionPixelOffset(g13xi.VVpVRy.MaterialCalendarItem_android_insetBottom, 0));
        ColorStateList colorStateListEszJ2B0a = qphrm.RFQ3AA8.eszJ2B0a(context, typedArrayObtainStyledAttributes, g13xi.VVpVRy.MaterialCalendarItem_itemFillColor);
        ColorStateList colorStateListEszJ2B0a2 = qphrm.RFQ3AA8.eszJ2B0a(context, typedArrayObtainStyledAttributes, g13xi.VVpVRy.MaterialCalendarItem_itemTextColor);
        ColorStateList colorStateListEszJ2B0a3 = qphrm.RFQ3AA8.eszJ2B0a(context, typedArrayObtainStyledAttributes, g13xi.VVpVRy.MaterialCalendarItem_itemStrokeColor);
        int dimensionPixelSize = typedArrayObtainStyledAttributes.getDimensionPixelSize(g13xi.VVpVRy.MaterialCalendarItem_itemStrokeWidth, 0);
        q2br1ibc.SFMiYa sFMiYaUTIfLNK0 = q2br1ibc.SFMiYa.aXYSYCVY(context, typedArrayObtainStyledAttributes.getResourceId(g13xi.VVpVRy.MaterialCalendarItem_itemShapeAppearance, 0), typedArrayObtainStyledAttributes.getResourceId(g13xi.VVpVRy.MaterialCalendarItem_itemShapeAppearanceOverlay, 0)).uTIfLNK0();
        typedArrayObtainStyledAttributes.recycle();
        return new MY3jR(colorStateListEszJ2B0a, colorStateListEszJ2B0a2, colorStateListEszJ2B0a3, dimensionPixelSize, sFMiYaUTIfLNK0, rect);
    }

    public int aXYSYCVY() {
        return this.eszJ2B0a.bottom;
    }

    public int eLbhX59K() {
        return this.eszJ2B0a.top;
    }

    public void ivfTYNl(TextView textView, ColorStateList colorStateList, ColorStateList colorStateList2) {
        q2br1ibc.HicDZW hicDZW = new q2br1ibc.HicDZW();
        q2br1ibc.HicDZW hicDZW2 = new q2br1ibc.HicDZW();
        hicDZW.setShapeAppearanceModel(this.osx7Pl0E);
        hicDZW2.setShapeAppearanceModel(this.osx7Pl0E);
        if (colorStateList == null) {
            colorStateList = this.eLbhX59K;
        }
        hicDZW.oqgjooY(colorStateList);
        hicDZW.cn2fu(this.ivfTYNl, this.zDWsfFRp);
        if (colorStateList2 == null) {
            colorStateList2 = this.aXYSYCVY;
        }
        textView.setTextColor(colorStateList2);
        RippleDrawable rippleDrawable = new RippleDrawable(this.aXYSYCVY.withAlpha(30), hicDZW, hicDZW2);
        Rect rect = this.eszJ2B0a;
        B7egvu.ax4dV(textView, new InsetDrawable((Drawable) rippleDrawable, rect.left, rect.top, rect.right, rect.bottom));
    }

    public void zDWsfFRp(TextView textView) {
        ivfTYNl(textView, null, null);
    }
}
