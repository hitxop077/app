package com.paytm.android.ebd.ui;

import Kc.AAnYcst;
import Kc.LNd998w;
import Kc.Lx1jI;
import Yc.N1vNRFSd;
import Yc.XbU7b;
import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.graphics.Typeface;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.View;
import android.widget.FrameLayout;
import com.google.android.material.textfield.TextInputLayout;
import com.paytm.android.ebd.utils.HicDZW;
import com.paytm.sprint.sdk.sdui.theme.FontDefaults;
import fc6oya3h.RFQ3AA8;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.design.element.PaytmTextInputEditTextHighEmphasis;
import p760z3.Gyx10a;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0015\n\u0002\u0010\u0007\n\u0002\b \n\u0002\u0010\r\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0017\b\u0007\u0018\u00002\u00020\u0001B'\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\r\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0010\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u0019\u0010\u0014\u001a\u00020\f2\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012H\u0016¢\u0006\u0004\b\u0014\u0010\u0015J\u0019\u0010\u0017\u001a\u00020\f2\b\u0010\u0016\u001a\u0004\u0018\u00010\u0012H\u0016¢\u0006\u0004\b\u0017\u0010\u0015J\u0019\u0010\u0019\u001a\u00020\f2\b\u0010\u0018\u001a\u0004\u0018\u00010\u0012H\u0016¢\u0006\u0004\b\u0019\u0010\u0015J\u0017\u0010\u001b\u001a\u00020\f2\u0006\u0010\u001a\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u001b\u0010\u0011J\u0017\u0010\u001d\u001a\u00020\f2\u0006\u0010\u001c\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u001d\u0010\u0011J\u0019\u0010\u001f\u001a\u00020\f2\b\u0010\u001e\u001a\u0004\u0018\u00010\u0012H\u0016¢\u0006\u0004\b\u001f\u0010\u0015J\u0017\u0010!\u001a\u00020\f2\u0006\u0010 \u001a\u00020\u0006H\u0016¢\u0006\u0004\b!\u0010\u0011J\u0017\u0010#\u001a\u00020\f2\u0006\u0010\"\u001a\u00020\u0006H\u0016¢\u0006\u0004\b#\u0010\u0011J\u0017\u0010%\u001a\u00020\f2\u0006\u0010$\u001a\u00020\u0012H\u0016¢\u0006\u0004\b%\u0010\u0015J\u0017\u0010'\u001a\u00020\f2\u0006\u0010&\u001a\u00020\u0006H\u0016¢\u0006\u0004\b'\u0010\u0011J/\u0010-\u001a\u00020\f2\u0006\u0010)\u001a\u00020(2\u0006\u0010*\u001a\u00020(2\u0006\u0010+\u001a\u00020(2\u0006\u0010,\u001a\u00020(H\u0016¢\u0006\u0004\b-\u0010.J/\u00103\u001a\u00020\f2\u0006\u0010/\u001a\u00020\u00062\u0006\u00100\u001a\u00020\u00062\u0006\u00101\u001a\u00020\u00062\u0006\u00102\u001a\u00020\u0006H\u0016¢\u0006\u0004\b3\u00104J\u0017\u00106\u001a\u00020\f2\u0006\u00105\u001a\u00020\u0006H\u0016¢\u0006\u0004\b6\u0010\u0011J\u0017\u00108\u001a\u00020\f2\u0006\u00107\u001a\u00020\u0012H\u0016¢\u0006\u0004\b8\u0010\u0015J\u0017\u0010:\u001a\u00020\f2\u0006\u00109\u001a\u00020\u0006H\u0016¢\u0006\u0004\b:\u0010\u0011J\u0017\u0010<\u001a\u00020\f2\u0006\u0010;\u001a\u00020\u0006H\u0016¢\u0006\u0004\b<\u0010\u0011J\u0017\u0010>\u001a\u00020\f2\u0006\u0010=\u001a\u00020\u0006H\u0016¢\u0006\u0004\b>\u0010\u0011J\u0017\u0010@\u001a\u00020\f2\u0006\u0010?\u001a\u00020\u0006H\u0016¢\u0006\u0004\b@\u0010\u0011J\u0019\u0010B\u001a\u00020\f2\b\u0010A\u001a\u0004\u0018\u00010\u0012H\u0016¢\u0006\u0004\bB\u0010\u0015J\u0017\u0010D\u001a\u00020\f2\u0006\u0010C\u001a\u00020\u0006H\u0016¢\u0006\u0004\bD\u0010\u0011J\u0019\u0010F\u001a\u00020\f2\b\u0010E\u001a\u0004\u0018\u00010\u0012H\u0016¢\u0006\u0004\bF\u0010\u0015J\u0017\u0010H\u001a\u00020\f2\u0006\u0010G\u001a\u00020\u0006H\u0016¢\u0006\u0004\bH\u0010\u0011J\u0019\u0010K\u001a\u00020\f2\b\u0010J\u001a\u0004\u0018\u00010IH\u0016¢\u0006\u0004\bK\u0010LJ\u0019\u0010O\u001a\u00020\f2\b\u0010N\u001a\u0004\u0018\u00010MH\u0016¢\u0006\u0004\bO\u0010PR\u0014\u0010S\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bQ\u0010RR\u0014\u0010U\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bT\u0010RR\u0014\u0010W\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bV\u0010RR\u0016\u0010Z\u001a\u0004\u0018\u00010\u00128\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bX\u0010YR\u0016\u0010\\\u001a\u0004\u0018\u00010\u00128\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b[\u0010YR\u0014\u0010^\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b]\u0010RR\u0014\u0010\u0013\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b_\u0010RR\u001c\u0010c\u001a\n `*\u0004\u0018\u00010M0M8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\ba\u0010b¨\u0006d"}, d2 = {"Lcom/paytm/android/ebd/ui/EBDTextInputLayout;", "Lcom/google/android/material/textfield/TextInputLayout;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "", "isErrorNull", "", "setHintColor", "(Z)V", "resId", "setHintTextAppearance", "(I)V", "Landroid/content/res/ColorStateList;", "helperTextColor", "setHelperTextColor", "(Landroid/content/res/ColorStateList;)V", "hintTextColor", "setHintTextColor", "defaultHintTextColor", "setDefaultHintTextColor", "helperTextTextAppearance", "setHelperTextTextAppearance", "errorTextAppearance", "setErrorTextAppearance", "errorTextColor", "setErrorTextColor", "boxBackgroundColor", "setBoxBackgroundColor", "boxBackgroundColorId", "setBoxBackgroundColorResource", "boxBackgroundColorStateList", "setBoxBackgroundColorStateList", "boxBackgroundMode", "setBoxBackgroundMode", "", "boxCornerRadiusTopStart", "boxCornerRadiusTopEnd", "boxCornerRadiusBottomStart", "boxCornerRadiusBottomEnd", "setBoxCornerRadii", "(FFFF)V", "boxCornerRadiusTopStartId", "boxCornerRadiusTopEndId", "boxCornerRadiusBottomEndId", "boxCornerRadiusBottomStartId", "setBoxCornerRadiiResources", "(IIII)V", "boxStrokeColor", "setBoxStrokeColor", "boxStrokeColorStateList", "setBoxStrokeColorStateList", "boxStrokeWidth", "setBoxStrokeWidth", "boxStrokeWidthResId", "setBoxStrokeWidthResource", "boxStrokeWidthFocused", "setBoxStrokeWidthFocused", "boxStrokeWidthFocusedResId", "setBoxStrokeWidthFocusedResource", "strokeErrorColor", "setBoxStrokeErrorColor", "counterTextAppearance", "setCounterTextAppearance", "counterOverflowTextColor", "setCounterOverflowTextColor", "counterOverflowTextAppearance", "setCounterOverflowTextAppearance", "", "errorText", "setError", "(Ljava/lang/CharSequence;)V", "Landroid/graphics/Typeface;", "tf", "setTypeface", "(Landroid/graphics/Typeface;)V", "cb8NZGY", "I", "boxStrokeWidthPx", "kZTVc", "textAppearanceSubText", "jMJwZ", "textAppearanceBodyRegular", "uvpAZ", "Landroid/content/res/ColorStateList;", "hintTextColorStateList", "v8p4FNN", "defaultHintTextColorStateList", "xcLzV", "textNegativeColor", "dJso1", "kotlin.jvm.PlatformType", "sKXAQ1t", "Landroid/graphics/Typeface;", "interTypeface", "paytm-discovery_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class EBDTextInputLayout extends TextInputLayout {

    /* JADX INFO: renamed from: cb8NZGY, reason: from kotlin metadata */
    public final int boxStrokeWidthPx;

    /* JADX INFO: renamed from: dJso1, reason: from kotlin metadata */
    public final int helperTextColor;

    /* JADX INFO: renamed from: jMJwZ, reason: from kotlin metadata */
    public final int textAppearanceBodyRegular;

    /* JADX INFO: renamed from: kZTVc, reason: from kotlin metadata */
    public final int textAppearanceSubText;

    /* JADX INFO: renamed from: sKXAQ1t, reason: from kotlin metadata */
    public final Typeface interTypeface;

    /* JADX INFO: renamed from: uvpAZ, reason: from kotlin metadata */
    public final ColorStateList hintTextColorStateList;

    /* JADX INFO: renamed from: v8p4FNN, reason: from kotlin metadata */
    public final ColorStateList defaultHintTextColorStateList;

    /* JADX INFO: renamed from: xcLzV, reason: from kotlin metadata */
    public final int textNegativeColor;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public EBDTextInputLayout(Context context) {
        this(context, null, 0, 6, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0026  */
    private final void setHintColor(boolean isErrorNull) {
        PaytmTextInputEditTextHighEmphasis paytmTextInputEditTextHighEmphasis;
        try {
            if (getChildCount() > 0) {
                View childAt = getChildAt(0);
                Intrinsics.checkNotNull(childAt, "null cannot be cast to non-null type android.widget.FrameLayout");
                FrameLayout frameLayout = (FrameLayout) childAt;
                if (frameLayout.getChildAt(0) instanceof PaytmTextInputEditTextHighEmphasis) {
                    View childAt2 = frameLayout.getChildAt(0);
                    Intrinsics.checkNotNull(childAt2, "null cannot be cast to non-null type net.one97.paytm.design.element.PaytmTextInputEditTextHighEmphasis");
                    paytmTextInputEditTextHighEmphasis = (PaytmTextInputEditTextHighEmphasis) childAt2;
                } else {
                    paytmTextInputEditTextHighEmphasis = null;
                }
            } else {
                paytmTextInputEditTextHighEmphasis = null;
            }
            if (isErrorNull) {
                if (paytmTextInputEditTextHighEmphasis != null) {
                    paytmTextInputEditTextHighEmphasis.setHintDefaultColor();
                }
            } else if (paytmTextInputEditTextHighEmphasis != null) {
                paytmTextInputEditTextHighEmphasis.setHintErrorColor();
            }
        } catch (Exception unused) {
        }
    }

    @Override // com.google.android.material.textfield.TextInputLayout
    public void setBoxBackgroundColor(int boxBackgroundColor) {
        super.setBoxBackgroundColor(RFQ3AA8.eLbhX59K(getContext(), R.color.transparent));
    }

    @Override // com.google.android.material.textfield.TextInputLayout
    public void setBoxBackgroundColorResource(int boxBackgroundColorId) {
        super.setBoxBackgroundColorResource(R.color.transparent);
    }

    @Override // com.google.android.material.textfield.TextInputLayout
    public void setBoxBackgroundColorStateList(ColorStateList boxBackgroundColorStateList) {
        Intrinsics.checkNotNullParameter(boxBackgroundColorStateList, "boxBackgroundColorStateList");
        ColorStateList colorStateListZDWsfFRp = RFQ3AA8.zDWsfFRp(getContext(), R.color.transparent);
        if (colorStateListZDWsfFRp != null) {
            super.setBoxBackgroundColorStateList(colorStateListZDWsfFRp);
        }
    }

    @Override // com.google.android.material.textfield.TextInputLayout
    public void setBoxBackgroundMode(int boxBackgroundMode) {
        super.setBoxBackgroundMode(2);
    }

    @Override // com.google.android.material.textfield.TextInputLayout
    public void setBoxCornerRadii(float boxCornerRadiusTopStart, float boxCornerRadiusTopEnd, float boxCornerRadiusBottomStart, float boxCornerRadiusBottomEnd) {
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        float fRJCQt16 = HicDZW.rJCQt16(context, LNd998w.dimen_12dp);
        super.setBoxCornerRadii(fRJCQt16, fRJCQt16, fRJCQt16, fRJCQt16);
    }

    @Override // com.google.android.material.textfield.TextInputLayout
    public void setBoxCornerRadiiResources(int boxCornerRadiusTopStartId, int boxCornerRadiusTopEndId, int boxCornerRadiusBottomEndId, int boxCornerRadiusBottomStartId) {
        int i10 = LNd998w.dimen_12dp;
        super.setBoxCornerRadiiResources(i10, i10, i10, i10);
    }

    @Override // com.google.android.material.textfield.TextInputLayout
    public void setBoxStrokeColor(int boxStrokeColor) {
        super.setBoxStrokeColor(XbU7b.eszJ2B0a.zDWsfFRp(this, AAnYcst.borderPrimaryStrong, getResources().getColor(Kc.RFQ3AA8.border_primary, getContext().getTheme())));
    }

    @Override // com.google.android.material.textfield.TextInputLayout
    public void setBoxStrokeColorStateList(ColorStateList boxStrokeColorStateList) {
        Intrinsics.checkNotNullParameter(boxStrokeColorStateList, "boxStrokeColorStateList");
        ColorStateList colorStateListZDWsfFRp = RFQ3AA8.zDWsfFRp(getContext(), p760z3.HicDZW.custom_textinputlayout_state_list);
        if (colorStateListZDWsfFRp != null) {
            super.setBoxStrokeColorStateList(colorStateListZDWsfFRp);
        }
    }

    @Override // com.google.android.material.textfield.TextInputLayout
    public void setBoxStrokeErrorColor(ColorStateList strokeErrorColor) {
        super.setBoxStrokeErrorColor(ColorStateList.valueOf(XbU7b.eszJ2B0a.zDWsfFRp(this, AAnYcst.borderNegativeStrong, getResources().getColor(Kc.RFQ3AA8.border_negative, getContext().getTheme()))));
    }

    @Override // com.google.android.material.textfield.TextInputLayout
    public void setBoxStrokeWidth(int boxStrokeWidth) {
        super.setBoxStrokeWidth(this.boxStrokeWidthPx);
    }

    @Override // com.google.android.material.textfield.TextInputLayout
    public void setBoxStrokeWidthFocused(int boxStrokeWidthFocused) {
        super.setBoxStrokeWidthFocused(this.boxStrokeWidthPx);
    }

    @Override // com.google.android.material.textfield.TextInputLayout
    public void setBoxStrokeWidthFocusedResource(int boxStrokeWidthFocusedResId) {
        super.setBoxStrokeWidthFocusedResource(LNd998w.textinput_stroke_width);
    }

    @Override // com.google.android.material.textfield.TextInputLayout
    public void setBoxStrokeWidthResource(int boxStrokeWidthResId) {
        super.setBoxStrokeWidthResource(LNd998w.textinput_stroke_width);
    }

    @Override // com.google.android.material.textfield.TextInputLayout
    public void setCounterOverflowTextAppearance(int counterOverflowTextAppearance) {
        super.setCounterOverflowTextAppearance(this.textAppearanceSubText);
    }

    @Override // com.google.android.material.textfield.TextInputLayout
    public void setCounterOverflowTextColor(ColorStateList counterOverflowTextColor) {
        super.setCounterOverflowTextColor(null);
    }

    @Override // com.google.android.material.textfield.TextInputLayout
    public void setCounterTextAppearance(int counterTextAppearance) {
        super.setCounterTextAppearance(this.textAppearanceSubText);
    }

    @Override // com.google.android.material.textfield.TextInputLayout
    public void setDefaultHintTextColor(ColorStateList defaultHintTextColor) {
        if (defaultHintTextColor != null) {
            super.setDefaultHintTextColor(defaultHintTextColor);
        } else {
            super.setDefaultHintTextColor(getDefaultHintTextColor());
        }
    }

    @Override // com.google.android.material.textfield.TextInputLayout
    public void setError(CharSequence errorText) {
        setHintColor(TextUtils.isEmpty(errorText));
        super.setError(errorText);
    }

    @Override // com.google.android.material.textfield.TextInputLayout
    public void setErrorTextAppearance(int errorTextAppearance) {
        super.setErrorTextAppearance(this.textAppearanceBodyRegular);
    }

    @Override // com.google.android.material.textfield.TextInputLayout
    public void setErrorTextColor(ColorStateList errorTextColor) {
        super.setErrorTextColor(ColorStateList.valueOf(this.textNegativeColor));
    }

    @Override // com.google.android.material.textfield.TextInputLayout
    public void setHelperTextColor(ColorStateList helperTextColor) {
        if (helperTextColor != null) {
            super.setHelperTextColor(helperTextColor);
        } else {
            super.setHelperTextColor(ColorStateList.valueOf(this.helperTextColor));
        }
    }

    @Override // com.google.android.material.textfield.TextInputLayout
    public void setHelperTextTextAppearance(int helperTextTextAppearance) {
        super.setHelperTextTextAppearance(this.textAppearanceSubText);
    }

    @Override // com.google.android.material.textfield.TextInputLayout
    public void setHintTextAppearance(int resId) {
        super.setHintTextAppearance(this.textAppearanceSubText);
    }

    @Override // com.google.android.material.textfield.TextInputLayout
    public void setHintTextColor(ColorStateList hintTextColor) {
        if (hintTextColor != null) {
            super.setHintTextColor(hintTextColor);
        } else {
            super.setHintTextColor(this.hintTextColorStateList);
        }
    }

    @Override // com.google.android.material.textfield.TextInputLayout
    public void setTypeface(Typeface tf2) {
        super.setTypeface(this.interTypeface);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public EBDTextInputLayout(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public /* synthetic */ EBDTextInputLayout(Context context, AttributeSet attributeSet, int i10, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i11 & 2) != 0 ? null : attributeSet, (i11 & 4) != 0 ? AAnYcst.textInputStyle : i10);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public EBDTextInputLayout(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        Intrinsics.checkNotNullParameter(context, "context");
        int i11 = LNd998w.textinput_stroke_width;
        this.boxStrokeWidthPx = HicDZW.rJCQt16(context, i11);
        N1vNRFSd n1vNRFSd = N1vNRFSd.eszJ2B0a;
        TypedValue typedValueAXYSYCVY = n1vNRFSd.aXYSYCVY(context, AAnYcst.paytmTextAppearanceSubText);
        int i12 = typedValueAXYSYCVY != null ? typedValueAXYSYCVY.data : Gyx10a.CustomTextInputLayoutTextAppearanceSubText;
        this.textAppearanceSubText = i12;
        TypedValue typedValueAXYSYCVY2 = n1vNRFSd.aXYSYCVY(context, AAnYcst.paytmTextAppearanceBody);
        int i13 = typedValueAXYSYCVY2 != null ? typedValueAXYSYCVY2.data : Gyx10a.CustomTextInputLayoutTextAppearanceSubText;
        this.textAppearanceBodyRegular = i13;
        XbU7b xbU7b = XbU7b.eszJ2B0a;
        int i14 = AAnYcst.textNeutralModerate;
        Resources resources = getResources();
        int i15 = Kc.RFQ3AA8.textfield_hint_color;
        ColorStateList colorStateListValueOf = ColorStateList.valueOf(xbU7b.zDWsfFRp(this, i14, resources.getColor(i15, context.getTheme())));
        this.hintTextColorStateList = colorStateListValueOf;
        ColorStateList colorStateListValueOf2 = ColorStateList.valueOf(xbU7b.zDWsfFRp(this, AAnYcst.textNeutralMedium, getResources().getColor(i15, context.getTheme())));
        this.defaultHintTextColorStateList = colorStateListValueOf2;
        int iZDWsfFRp = xbU7b.zDWsfFRp(this, AAnYcst.textNegativeStrong, getResources().getColor(Kc.RFQ3AA8.text_negative, context.getTheme()));
        this.textNegativeColor = iZDWsfFRp;
        int iZDWsfFRp2 = xbU7b.zDWsfFRp(this, AAnYcst.textNeutralStrong, getResources().getColor(Kc.RFQ3AA8.text_dark_medium_emphasis, context.getTheme()));
        this.helperTextColor = iZDWsfFRp2;
        Typeface typefaceCreate = Typeface.create(FontDefaults.DEFAULT_FONT_FAMILY, 0);
        this.interTypeface = typefaceCreate;
        super.setAlpha(1.0f);
        setBoxBackgroundMode(2);
        setBoxBackgroundColorResource(R.color.transparent);
        int i16 = AAnYcst.borderPrimaryStrong;
        Resources resources2 = getResources();
        int i17 = Kc.RFQ3AA8.border_primary;
        setBoxStrokeColor(xbU7b.zDWsfFRp(this, i16, resources2.getColor(i17, context.getTheme())));
        setBoxStrokeErrorColor(ColorStateList.valueOf(xbU7b.zDWsfFRp(this, AAnYcst.borderNegativeStrong, getResources().getColor(Kc.RFQ3AA8.border_negative, context.getTheme()))));
        setBoxStrokeWidthResource(i11);
        setBoxStrokeWidthFocusedResource(i11);
        int i18 = LNd998w.dimen_12dp;
        setBoxCornerRadiiResources(i18, i18, i18, i18);
        setHintTextAppearance(i12);
        setPlaceholderTextAppearance(Lx1jI.Subtext);
        setHelperTextTextAppearance(i12);
        setHelperTextColor(ColorStateList.valueOf(iZDWsfFRp2));
        setErrorTextAppearance(i13);
        setDefaultHintTextColor(colorStateListValueOf2);
        setHintTextColor(colorStateListValueOf);
        setPlaceholderTextColor(null);
        setErrorTextColor(ColorStateList.valueOf(iZDWsfFRp));
        setHintAnimationEnabled(false);
        setHelperTextEnabled(false);
        setErrorEnabled(false);
        setEndIconMode(-1);
        setEndIconCheckable(false);
        setStartIconCheckable(false);
        setStartIconTintList(null);
        setStartIconTintMode(null);
        setTypeface(typefaceCreate);
        setEndIconTintList(ColorStateList.valueOf(xbU7b.zDWsfFRp(this, AAnYcst.iconPrimaryMedium, getResources().getColor(i17, context.getTheme()))));
        setPlaceholderText(null);
    }
}
