package com.google.android.material.datepicker;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Paint;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class AAnYcst {
    public final MY3jR aXYSYCVY;
    public final MY3jR dUI84;
    public final MY3jR eLbhX59K;
    public final MY3jR eszJ2B0a;
    public final MY3jR ivfTYNl;
    public final Paint oZ7qYn;
    public final MY3jR osx7Pl0E;
    public final MY3jR zDWsfFRp;

    public AAnYcst(Context context) {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(qphrm.AAnYcst.zDWsfFRp(context, g13xi.RFQ3AA8.materialCalendarStyle, JQAVH.class.getCanonicalName()), g13xi.VVpVRy.MaterialCalendar);
        this.eszJ2B0a = MY3jR.eszJ2B0a(context, typedArrayObtainStyledAttributes.getResourceId(g13xi.VVpVRy.MaterialCalendar_dayStyle, 0));
        this.dUI84 = MY3jR.eszJ2B0a(context, typedArrayObtainStyledAttributes.getResourceId(g13xi.VVpVRy.MaterialCalendar_dayInvalidStyle, 0));
        this.aXYSYCVY = MY3jR.eszJ2B0a(context, typedArrayObtainStyledAttributes.getResourceId(g13xi.VVpVRy.MaterialCalendar_daySelectedStyle, 0));
        this.eLbhX59K = MY3jR.eszJ2B0a(context, typedArrayObtainStyledAttributes.getResourceId(g13xi.VVpVRy.MaterialCalendar_dayTodayStyle, 0));
        ColorStateList colorStateListEszJ2B0a = qphrm.RFQ3AA8.eszJ2B0a(context, typedArrayObtainStyledAttributes, g13xi.VVpVRy.MaterialCalendar_rangeFillColor);
        this.zDWsfFRp = MY3jR.eszJ2B0a(context, typedArrayObtainStyledAttributes.getResourceId(g13xi.VVpVRy.MaterialCalendar_yearStyle, 0));
        this.ivfTYNl = MY3jR.eszJ2B0a(context, typedArrayObtainStyledAttributes.getResourceId(g13xi.VVpVRy.MaterialCalendar_yearSelectedStyle, 0));
        this.osx7Pl0E = MY3jR.eszJ2B0a(context, typedArrayObtainStyledAttributes.getResourceId(g13xi.VVpVRy.MaterialCalendar_yearTodayStyle, 0));
        Paint paint = new Paint();
        this.oZ7qYn = paint;
        paint.setColor(colorStateListEszJ2B0a.getDefaultColor());
        typedArrayObtainStyledAttributes.recycle();
    }
}
