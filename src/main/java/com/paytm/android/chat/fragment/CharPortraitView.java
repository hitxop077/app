package com.paytm.android.chat.fragment;

import android.content.Context;
import android.graphics.Color;
import android.graphics.drawable.GradientDrawable;
import android.util.AttributeSet;
import android.view.View;
import androidx.appcompat.widget.AppCompatTextView;
import com.paytm.android.chat.IMpOqqn;
import kotlin.Pair;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
public class CharPortraitView extends AppCompatTextView {
    public p217h2.RFQ3AA8 gmzPK;
    public final Context njNibPNp;
    public String vo5p9AUA;

    public CharPortraitView(Context context) {
        this(context, null);
    }

    public final void dUI84() {
        String str = this.vo5p9AUA;
        if (str == null || "".equals(str)) {
            this.vo5p9AUA = "1";
        }
        CharSequence charSequenceYeAakhkZ = p497q7.Lx1jI.yeAakhkZ(this.vo5p9AUA);
        setGravity(17);
        setText(charSequenceYeAakhkZ);
        setBackgroundResource(com.paytm.android.chat.AXWzg4r.chat_shape_drawable);
        GradientDrawable gradientDrawable = (GradientDrawable) getBackground();
        setBackgroundDrawable(gradientDrawable);
        p217h2.RFQ3AA8 rfq3aa8 = this.gmzPK;
        if (rfq3aa8 != null) {
            int color = Color.parseColor(rfq3aa8.eszJ2B0a());
            int color2 = Color.parseColor(this.gmzPK.aXYSYCVY());
            gradientDrawable.setColor(color);
            setTextColor(color2);
            return;
        }
        Pair pairZDWsfFRp = Yc.W7Cnq5.zDWsfFRp(this.vo5p9AUA);
        int iIntValue = ((Integer) pairZDWsfFRp.getFirst()).intValue();
        int iIntValue2 = ((Integer) pairZDWsfFRp.getSecond()).intValue();
        gradientDrawable.setColor(iIntValue);
        setTextColor(iIntValue2);
    }

    public final void oZ7qYn(AttributeSet attributeSet) {
        this.njNibPNp.obtainStyledAttributes(attributeSet, IMpOqqn.CharPortraitView).recycle();
        setTextColor(this.njNibPNp.getResources().getColor(com.paytm.android.chat.NUIvmoc.white));
    }

    @Override // androidx.appcompat.widget.AppCompatTextView, android.widget.TextView, android.view.View
    public void onMeasure(int i10, int i11) {
        super.onMeasure(i10, i11);
        int iMin = Math.min(View.MeasureSpec.getSize(i10), View.MeasureSpec.getSize(i11));
        setMeasuredDimension(iMin, iMin);
    }

    public CharPortraitView rjljd6i(String str, p217h2.RFQ3AA8 rfq3aa8) {
        this.vo5p9AUA = str;
        this.gmzPK = rfq3aa8;
        dUI84();
        return this;
    }

    public CharPortraitView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.njNibPNp = context;
        oZ7qYn(attributeSet);
        dUI84();
    }
}
