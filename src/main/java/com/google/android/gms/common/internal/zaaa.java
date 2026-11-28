package com.google.android.gms.common.internal;

import an89d.JQAVH;
import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.graphics.PorterDuff;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.widget.Button;
import f5zilcb.VVpVRy;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class zaaa extends Button {
    public zaaa(Context context, AttributeSet attributeSet) {
        super(context, null, R.attr.buttonStyle);
    }

    public static final int aXYSYCVY(int i10, int i11, int i12, int i13) {
        if (i10 == 0) {
            return i11;
        }
        if (i10 == 1) {
            return i12;
        }
        if (i10 == 2) {
            return i13;
        }
        throw new IllegalStateException("Unknown color scheme: " + i10);
    }

    public final void eszJ2B0a(Resources resources, int i10, int i11) {
        setTypeface(Typeface.DEFAULT_BOLD);
        setTextSize(14.0f);
        int i12 = (int) ((resources.getDisplayMetrics().density * 48.0f) + 0.5f);
        setMinHeight(i12);
        setMinWidth(i12);
        int i13 = tsx2poc.AAnYcst.common_google_signin_btn_icon_dark;
        int i14 = tsx2poc.AAnYcst.common_google_signin_btn_icon_light;
        int iAXYSYCVY = aXYSYCVY(i11, i13, i14, i14);
        int i15 = tsx2poc.AAnYcst.common_google_signin_btn_text_dark;
        int i16 = tsx2poc.AAnYcst.common_google_signin_btn_text_light;
        int iAXYSYCVY2 = aXYSYCVY(i11, i15, i16, i16);
        if (i10 == 0 || i10 == 1) {
            iAXYSYCVY = iAXYSYCVY2;
        } else if (i10 != 2) {
            throw new IllegalStateException("Unknown button size: " + i10);
        }
        Drawable drawableJAM6dcNA = kvnq9ju.MY3jR.jAM6dcNA(resources.getDrawable(iAXYSYCVY));
        kvnq9ju.MY3jR.yxejkub(drawableJAM6dcNA, resources.getColorStateList(tsx2poc.MY3jR.common_google_signin_btn_tint));
        kvnq9ju.MY3jR.mTWLV(drawableJAM6dcNA, PorterDuff.Mode.SRC_ATOP);
        setBackgroundDrawable(drawableJAM6dcNA);
        int i17 = tsx2poc.MY3jR.common_google_signin_btn_text_dark;
        int i18 = tsx2poc.MY3jR.common_google_signin_btn_text_light;
        setTextColor((ColorStateList) VVpVRy.uTIfLNK0(resources.getColorStateList(aXYSYCVY(i11, i17, i18, i18))));
        if (i10 == 0) {
            setText(resources.getString(tsx2poc.RFQ3AA8.common_signin_button_text));
        } else if (i10 == 1) {
            setText(resources.getString(tsx2poc.RFQ3AA8.common_signin_button_text_long));
        } else {
            if (i10 != 2) {
                throw new IllegalStateException("Unknown button size: " + i10);
            }
            setText((CharSequence) null);
        }
        setTransformationMethod(null);
        if (JQAVH.eLbhX59K(getContext())) {
            setGravity(19);
        }
    }
}
