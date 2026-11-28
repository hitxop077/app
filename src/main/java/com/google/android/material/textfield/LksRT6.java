package com.google.android.material.textfield;

import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.appcompat.widget.UvR31Td;
import androidx.core.view.B7egvu;
import com.google.android.material.internal.CheckableImageButton;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public class LksRT6 extends LinearLayout {
    public View.OnLongClickListener dNE3s;
    public PorterDuff.Mode fdmP9GD;
    public CharSequence gmzPK;
    public boolean i2VlO;
    public final TextInputLayout njNibPNp;
    public ImageView.ScaleType pz7TsV;
    public final TextView vo5p9AUA;
    public int vskcqLTQ;
    public ColorStateList xINpNt2d;
    public final CheckableImageButton zYD7SXW6;

    public LksRT6(TextInputLayout textInputLayout, UvR31Td uvR31Td) {
        super(textInputLayout.getContext());
        this.njNibPNp = textInputLayout;
        setVisibility(8);
        setOrientation(0);
        setLayoutParams(new FrameLayout.LayoutParams(-2, -1, 8388611));
        CheckableImageButton checkableImageButton = (CheckableImageButton) LayoutInflater.from(getContext()).inflate(g13xi.HicDZW.design_text_input_start_icon, (ViewGroup) this, false);
        this.zYD7SXW6 = checkableImageButton;
        AXWzg4r.ivfTYNl(checkableImageButton);
        AppCompatTextView appCompatTextView = new AppCompatTextView(getContext());
        this.vo5p9AUA = appCompatTextView;
        zPJpxWz(uvR31Td);
        rjljd6i(uvR31Td);
        addView(checkableImageButton);
        addView(appCompatTextView);
    }

    public ColorStateList aXYSYCVY() {
        return this.vo5p9AUA.getTextColors();
    }

    public void bsO5Vo(View.OnLongClickListener onLongClickListener) {
        this.dNE3s = onLongClickListener;
        AXWzg4r.rjljd6i(this.zYD7SXW6, onLongClickListener);
    }

    public void c1pvtY(ColorStateList colorStateList) {
        if (this.xINpNt2d != colorStateList) {
            this.xINpNt2d = colorStateList;
            AXWzg4r.eszJ2B0a(this.njNibPNp, this.zYD7SXW6, colorStateList, this.fdmP9GD);
        }
    }

    public int dUI84() {
        return this.vskcqLTQ;
    }

    public void eImdmIyv(PorterDuff.Mode mode) {
        if (this.fdmP9GD != mode) {
            this.fdmP9GD = mode;
            AXWzg4r.eszJ2B0a(this.njNibPNp, this.zYD7SXW6, this.xINpNt2d, mode);
        }
    }

    public int eLbhX59K() {
        return B7egvu.gA0EO(this) + B7egvu.gA0EO(this.vo5p9AUA) + (qLLw0g() ? this.zYD7SXW6.getMeasuredWidth() + androidx.core.view.XR9Xco.eszJ2B0a((ViewGroup.MarginLayoutParams) this.zYD7SXW6.getLayoutParams()) : 0);
    }

    public void eTQUrp(n61oxo9k.LksRT6 lksRT6) {
        if (this.vo5p9AUA.getVisibility() != 0) {
            lksRT6.fJF5ikJ(this.zYD7SXW6);
        } else {
            lksRT6.oZuW0(this.vo5p9AUA);
            lksRT6.fJF5ikJ(this.vo5p9AUA);
        }
    }

    public CharSequence eszJ2B0a() {
        return this.gmzPK;
    }

    public CharSequence ivfTYNl() {
        return this.zYD7SXW6.getContentDescription();
    }

    public void jAM6dcNA(CharSequence charSequence) {
        if (ivfTYNl() != charSequence) {
            this.zYD7SXW6.setContentDescription(charSequence);
        }
    }

    public void mK94T(boolean z10) {
        if (qLLw0g() != z10) {
            this.zYD7SXW6.setVisibility(z10 ? 0 : 8);
            nyeBEo();
            wtGiK9b();
        }
    }

    public void mTWLV(ColorStateList colorStateList) {
        this.vo5p9AUA.setTextColor(colorStateList);
    }

    public void n84TFkA9(View.OnClickListener onClickListener) {
        AXWzg4r.oZ7qYn(this.zYD7SXW6, onClickListener, this.dNE3s);
    }

    public void nyeBEo() {
        EditText editText = this.njNibPNp.zYD7SXW6;
        if (editText == null) {
            return;
        }
        B7egvu.gGesuy64(this.vo5p9AUA, qLLw0g() ? 0 : B7egvu.gA0EO(editText), editText.getCompoundPaddingTop(), getContext().getResources().getDimensionPixelSize(g13xi.N1vNRFSd.material_input_text_to_prefix_suffix_padding), editText.getCompoundPaddingBottom());
    }

    public ImageView.ScaleType oZ7qYn() {
        return this.pz7TsV;
    }

    @Override // android.widget.LinearLayout, android.view.View
    public void onMeasure(int i10, int i11) {
        super.onMeasure(i10, i11);
        nyeBEo();
    }

    public Drawable osx7Pl0E() {
        return this.zYD7SXW6.getDrawable();
    }

    public void oyaOvpOs(int i10) {
        if (i10 < 0) {
            throw new IllegalArgumentException("startIconSize cannot be less than 0");
        }
        if (i10 != this.vskcqLTQ) {
            this.vskcqLTQ = i10;
            AXWzg4r.dUI84(this.zYD7SXW6, i10);
        }
    }

    public void q1ORKN(boolean z10) {
        this.i2VlO = z10;
        wtGiK9b();
    }

    public boolean qLLw0g() {
        return this.zYD7SXW6.getVisibility() == 0;
    }

    public void rJCQt16(boolean z10) {
        this.zYD7SXW6.setCheckable(z10);
    }

    public final void rjljd6i(UvR31Td uvR31Td) {
        this.vo5p9AUA.setVisibility(8);
        this.vo5p9AUA.setId(g13xi.W7Cnq5.textinput_prefix_text);
        this.vo5p9AUA.setLayoutParams(new LinearLayout.LayoutParams(-2, -2));
        B7egvu.pGHyP(this.vo5p9AUA, 1);
        yxejkub(uvR31Td.uYRSwDm(g13xi.VVpVRy.TextInputLayout_prefixTextAppearance, 0));
        int i10 = g13xi.VVpVRy.TextInputLayout_prefixTextColor;
        if (uvR31Td.rtsRj(i10)) {
            mTWLV(uvR31Td.eLbhX59K(i10));
        }
        uYRSwDm(uvR31Td.mTWLV(g13xi.VVpVRy.TextInputLayout_prefixText));
    }

    public void rtsRj(Drawable drawable) {
        this.zYD7SXW6.setImageDrawable(drawable);
        if (drawable != null) {
            AXWzg4r.eszJ2B0a(this.njNibPNp, this.zYD7SXW6, this.xINpNt2d, this.fdmP9GD);
            mK94T(true);
            uTIfLNK0();
        } else {
            mK94T(false);
            n84TFkA9(null);
            bsO5Vo(null);
            jAM6dcNA(null);
        }
    }

    public void sMxPLer(ImageView.ScaleType scaleType) {
        this.pz7TsV = scaleType;
        AXWzg4r.zPJpxWz(this.zYD7SXW6, scaleType);
    }

    public void uTIfLNK0() {
        AXWzg4r.zDWsfFRp(this.njNibPNp, this.zYD7SXW6, this.xINpNt2d);
    }

    public void uYRSwDm(CharSequence charSequence) {
        this.gmzPK = TextUtils.isEmpty(charSequence) ? null : charSequence;
        this.vo5p9AUA.setText(charSequence);
        wtGiK9b();
    }

    public final void wtGiK9b() {
        int i10 = (this.gmzPK == null || this.i2VlO) ? 8 : 0;
        setVisibility((this.zYD7SXW6.getVisibility() == 0 || i10 == 0) ? 0 : 8);
        this.vo5p9AUA.setVisibility(i10);
        this.njNibPNp.iQPti();
    }

    public void yxejkub(int i10) {
        androidx.core.widget.Lx1jI.mTWLV(this.vo5p9AUA, i10);
    }

    public TextView zDWsfFRp() {
        return this.vo5p9AUA;
    }

    public final void zPJpxWz(UvR31Td uvR31Td) {
        if (qphrm.RFQ3AA8.zPJpxWz(getContext())) {
            androidx.core.view.XR9Xco.eLbhX59K((ViewGroup.MarginLayoutParams) this.zYD7SXW6.getLayoutParams(), 0);
        }
        n84TFkA9(null);
        bsO5Vo(null);
        int i10 = g13xi.VVpVRy.TextInputLayout_startIconTint;
        if (uvR31Td.rtsRj(i10)) {
            this.xINpNt2d = qphrm.RFQ3AA8.aXYSYCVY(getContext(), uvR31Td, i10);
        }
        int i11 = g13xi.VVpVRy.TextInputLayout_startIconTintMode;
        if (uvR31Td.rtsRj(i11)) {
            this.fdmP9GD = com.google.android.material.internal.ZKBAd.mTWLV(uvR31Td.qLLw0g(i11, -1), null);
        }
        int i12 = g13xi.VVpVRy.TextInputLayout_startIconDrawable;
        if (uvR31Td.rtsRj(i12)) {
            rtsRj(uvR31Td.dUI84(i12));
            int i13 = g13xi.VVpVRy.TextInputLayout_startIconContentDescription;
            if (uvR31Td.rtsRj(i13)) {
                jAM6dcNA(uvR31Td.mTWLV(i13));
            }
            rJCQt16(uvR31Td.eszJ2B0a(g13xi.VVpVRy.TextInputLayout_startIconCheckable, true));
        }
        oyaOvpOs(uvR31Td.osx7Pl0E(g13xi.VVpVRy.TextInputLayout_startIconMinSize, getResources().getDimensionPixelSize(g13xi.N1vNRFSd.mtrl_min_touch_target_size)));
        int i14 = g13xi.VVpVRy.TextInputLayout_startIconScaleType;
        if (uvR31Td.rtsRj(i14)) {
            sMxPLer(AXWzg4r.aXYSYCVY(uvR31Td.qLLw0g(i14, -1)));
        }
    }
}
