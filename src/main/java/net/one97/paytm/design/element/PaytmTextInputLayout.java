package net.one97.paytm.design.element;

import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.google.android.material.textfield.TextInputLayout;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.storefront.utils.SFConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
@Metadata(d1 = {"\u0000d\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\r\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0017\n\u0002\u0018\u0002\n\u0002\b\u001e\n\u0002\u0010\u0007\n\u0002\b\"\n\u0002\u0018\u0002\n\u0002\b#\b\u0007\u0018\u00002\u00020\u0001B'\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u000b\u001a\u00020\nH\u0014¢\u0006\u0004\b\u000b\u0010\fJ'\u0010\u0012\u001a\u00020\n2\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u000f\u001a\u00020\u00062\u0006\u0010\u0011\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u0017\u0010\u0015\u001a\u00020\n2\u0006\u0010\u0014\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0015\u0010\u0016J\u0017\u0010\u0019\u001a\u00020\n2\u0006\u0010\u0018\u001a\u00020\u0017H\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ\u0017\u0010\u001b\u001a\u00020\n2\u0006\u0010\u0018\u001a\u00020\u0017H\u0016¢\u0006\u0004\b\u001b\u0010\u001aJ\u0017\u0010\u001c\u001a\u00020\n2\u0006\u0010\u0018\u001a\u00020\u0017H\u0016¢\u0006\u0004\b\u001c\u0010\u001aJ\u0019\u0010\u001f\u001a\u00020\n2\b\u0010\u001e\u001a\u0004\u0018\u00010\u001dH\u0016¢\u0006\u0004\b\u001f\u0010 J\u0017\u0010\"\u001a\u00020\n2\u0006\u0010!\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\"\u0010\u0016J\u0017\u0010%\u001a\u00020\n2\u0006\u0010$\u001a\u00020#H\u0016¢\u0006\u0004\b%\u0010&J\u0019\u0010(\u001a\u00020\n2\b\u0010'\u001a\u0004\u0018\u00010\u001dH\u0016¢\u0006\u0004\b(\u0010 J\u0017\u0010*\u001a\u00020\n2\u0006\u0010)\u001a\u00020\u0006H\u0016¢\u0006\u0004\b*\u0010\u0016J\u0017\u0010,\u001a\u00020\n2\u0006\u0010+\u001a\u00020#H\u0016¢\u0006\u0004\b,\u0010&J\u0019\u0010.\u001a\u00020\n2\b\u0010-\u001a\u0004\u0018\u00010\u001dH\u0016¢\u0006\u0004\b.\u0010 J\u0017\u00100\u001a\u00020\n2\u0006\u0010/\u001a\u00020\u0006H\u0016¢\u0006\u0004\b0\u0010\u0016J\u0019\u00102\u001a\u00020\n2\b\u00101\u001a\u0004\u0018\u00010#H\u0016¢\u0006\u0004\b2\u0010&J\u0017\u00104\u001a\u00020\n2\u0006\u00103\u001a\u00020\u0006H\u0016¢\u0006\u0004\b4\u0010\u0016J\u0019\u00106\u001a\u00020\n2\b\u00105\u001a\u0004\u0018\u00010#H\u0016¢\u0006\u0004\b6\u0010&J\u0017\u00108\u001a\u00020\n2\u0006\u00107\u001a\u00020\u0006H\u0016¢\u0006\u0004\b8\u0010\u0016J\u0019\u0010:\u001a\u00020\n2\b\u00109\u001a\u0004\u0018\u00010#H\u0016¢\u0006\u0004\b:\u0010&J\u0019\u0010=\u001a\u00020\n2\b\u0010<\u001a\u0004\u0018\u00010;H\u0016¢\u0006\u0004\b=\u0010>J\u0017\u0010=\u001a\u00020\n2\u0006\u0010\u0014\u001a\u00020\u0006H\u0016¢\u0006\u0004\b=\u0010\u0016J\u0019\u0010@\u001a\u00020\n2\b\u0010?\u001a\u0004\u0018\u00010#H\u0016¢\u0006\u0004\b@\u0010&J\u0017\u0010B\u001a\u00020\n2\u0006\u0010A\u001a\u00020\u0017H\u0016¢\u0006\u0004\bB\u0010\u001aJ\u0017\u0010D\u001a\u00020\n2\u0006\u0010C\u001a\u00020\u0017H\u0016¢\u0006\u0004\bD\u0010\u001aJ\u0017\u0010E\u001a\u00020\n2\u0006\u0010\u0014\u001a\u00020\u0006H\u0016¢\u0006\u0004\bE\u0010\u0016J\u0019\u0010E\u001a\u00020\n2\b\u0010F\u001a\u0004\u0018\u00010;H\u0016¢\u0006\u0004\bE\u0010>J\u0019\u0010H\u001a\u00020\n2\b\u0010G\u001a\u0004\u0018\u00010#H\u0016¢\u0006\u0004\bH\u0010&J\u0017\u0010J\u001a\u00020\n2\u0006\u0010I\u001a\u00020\u0017H\u0016¢\u0006\u0004\bJ\u0010\u001aJ\u0017\u0010K\u001a\u00020\n2\u0006\u0010\u0014\u001a\u00020\u0006H\u0016¢\u0006\u0004\bK\u0010\u0016J\u0019\u0010K\u001a\u00020\n2\b\u0010L\u001a\u0004\u0018\u00010;H\u0016¢\u0006\u0004\bK\u0010>J\u0019\u0010N\u001a\u00020\n2\b\u0010M\u001a\u0004\u0018\u00010#H\u0016¢\u0006\u0004\bN\u0010&J\u0017\u0010O\u001a\u00020\n2\u0006\u0010A\u001a\u00020\u0017H\u0016¢\u0006\u0004\bO\u0010\u001aJ\u0017\u0010Q\u001a\u00020\n2\u0006\u0010P\u001a\u00020\u0006H\u0016¢\u0006\u0004\bQ\u0010\u0016J\u0017\u0010S\u001a\u00020\n2\u0006\u0010R\u001a\u00020\u0006H\u0016¢\u0006\u0004\bS\u0010\u0016J\u0017\u0010U\u001a\u00020\n2\u0006\u0010T\u001a\u00020\u0006H\u0016¢\u0006\u0004\bU\u0010\u0016J\u0017\u0010W\u001a\u00020\n2\u0006\u0010V\u001a\u00020#H\u0016¢\u0006\u0004\bW\u0010&J\u0017\u0010Y\u001a\u00020\n2\u0006\u0010X\u001a\u00020\u0006H\u0016¢\u0006\u0004\bY\u0010\u0016J/\u0010_\u001a\u00020\n2\u0006\u0010[\u001a\u00020Z2\u0006\u0010\\\u001a\u00020Z2\u0006\u0010]\u001a\u00020Z2\u0006\u0010^\u001a\u00020ZH\u0016¢\u0006\u0004\b_\u0010`J/\u0010e\u001a\u00020\n2\u0006\u0010a\u001a\u00020\u00062\u0006\u0010b\u001a\u00020\u00062\u0006\u0010c\u001a\u00020\u00062\u0006\u0010d\u001a\u00020\u0006H\u0016¢\u0006\u0004\be\u0010fJ\u0017\u0010h\u001a\u00020\n2\u0006\u0010g\u001a\u00020\u0006H\u0016¢\u0006\u0004\bh\u0010\u0016J\u0017\u0010j\u001a\u00020\n2\u0006\u0010i\u001a\u00020#H\u0016¢\u0006\u0004\bj\u0010&J\u0017\u0010l\u001a\u00020\n2\u0006\u0010k\u001a\u00020\u0006H\u0016¢\u0006\u0004\bl\u0010\u0016J\u0017\u0010n\u001a\u00020\n2\u0006\u0010m\u001a\u00020\u0006H\u0016¢\u0006\u0004\bn\u0010\u0016J\u0017\u0010p\u001a\u00020\n2\u0006\u0010o\u001a\u00020\u0006H\u0016¢\u0006\u0004\bp\u0010\u0016J\u0017\u0010r\u001a\u00020\n2\u0006\u0010q\u001a\u00020\u0006H\u0016¢\u0006\u0004\br\u0010\u0016J\u0019\u0010t\u001a\u00020\n2\b\u0010s\u001a\u0004\u0018\u00010#H\u0016¢\u0006\u0004\bt\u0010&J\u0017\u0010v\u001a\u00020\n2\u0006\u0010u\u001a\u00020ZH\u0016¢\u0006\u0004\bv\u0010wJ\u0019\u0010y\u001a\u00020\n2\b\u0010x\u001a\u0004\u0018\u00010#H\u0016¢\u0006\u0004\by\u0010&J\u0019\u0010{\u001a\u00020\n2\b\u0010z\u001a\u0004\u0018\u00010;H\u0016¢\u0006\u0004\b{\u0010>J\u0019\u0010|\u001a\u00020\n2\b\u0010x\u001a\u0004\u0018\u00010#H\u0016¢\u0006\u0004\b|\u0010&J\u001a\u0010\u007f\u001a\u00020\n2\b\u0010~\u001a\u0004\u0018\u00010}H\u0016¢\u0006\u0005\b\u007f\u0010\u0080\u0001J\u0019\u0010\u0081\u0001\u001a\u00020\n2\u0006\u0010\u0018\u001a\u00020\u0017H\u0016¢\u0006\u0005\b\u0081\u0001\u0010\u001aJ\u001a\u0010\u0083\u0001\u001a\u00020\n2\u0007\u0010\u0082\u0001\u001a\u00020\u0006H\u0016¢\u0006\u0005\b\u0083\u0001\u0010\u0016J\u001c\u0010\u0085\u0001\u001a\u00020\n2\t\u0010\u0084\u0001\u001a\u0004\u0018\u00010#H\u0016¢\u0006\u0005\b\u0085\u0001\u0010&J\u001a\u0010\u0087\u0001\u001a\u00020\n2\u0007\u0010\u0086\u0001\u001a\u00020\u0006H\u0016¢\u0006\u0005\b\u0087\u0001\u0010\u0016J\u001c\u0010\u0089\u0001\u001a\u00020\n2\t\u0010\u0088\u0001\u001a\u0004\u0018\u00010#H\u0016¢\u0006\u0005\b\u0089\u0001\u0010&J\u001a\u0010\u008b\u0001\u001a\u00020\n2\u0007\u0010\u008a\u0001\u001a\u00020\u0006H\u0016¢\u0006\u0005\b\u008b\u0001\u0010\u0016J\u001c\u0010\u008d\u0001\u001a\u00020\n2\t\u0010\u008c\u0001\u001a\u0004\u0018\u00010\u001dH\u0016¢\u0006\u0005\b\u008d\u0001\u0010 J\u001d\u0010\u008f\u0001\u001a\u00020\n2\t\u0010\u008e\u0001\u001a\u0004\u0018\u00010\rH\u0002¢\u0006\u0006\b\u008f\u0001\u0010\u0090\u0001J\u001a\u0010\u0092\u0001\u001a\u00020\n2\u0007\u0010\u0091\u0001\u001a\u00020\u0017H\u0002¢\u0006\u0005\b\u0092\u0001\u0010\u001aR\u0017\u0010\u0095\u0001\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0093\u0001\u0010\u0094\u0001R\u0017\u0010\u0097\u0001\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0096\u0001\u0010\u0094\u0001R\u0019\u0010\u009a\u0001\u001a\u0004\u0018\u00010#8\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0098\u0001\u0010\u0099\u0001R\u0017\u0010\u009c\u0001\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u009b\u0001\u0010\u0094\u0001R\u0016\u00105\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u009d\u0001\u0010\u0094\u0001R\u0017\u0010\u009f\u0001\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u009e\u0001\u0010\u0094\u0001¨\u0006 \u0001"}, d2 = {"Lnet/one97/paytm/design/element/PaytmTextInputLayout;", "Lcom/google/android/material/textfield/TextInputLayout;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "", "onFinishInflate", "()V", "Landroid/view/View;", "child", "index", "Landroid/view/ViewGroup$LayoutParams;", "params", "addView", "(Landroid/view/View;ILandroid/view/ViewGroup$LayoutParams;)V", "resId", "setHintTextAppearance", "(I)V", "", p497q7.SFMiYa.DEFAULT_RECHARGE_CLP_DATA_ADDON, "setExpandedHintEnabled", "(Z)V", "setHintEnabled", "setHintAnimationEnabled", "", "prefixText", "setPrefixText", "(Ljava/lang/CharSequence;)V", "prefixTextAppearance", "setPrefixTextAppearance", "Landroid/content/res/ColorStateList;", "prefixTextColor", "setPrefixTextColor", "(Landroid/content/res/ColorStateList;)V", "suffixText", "setSuffixText", "suffixTextAppearance", "setSuffixTextAppearance", "suffixTextColor", "setSuffixTextColor", "placeholderText", "setPlaceholderText", "placeholderTextAppearance", "setPlaceholderTextAppearance", "placeholderTextColor", "setPlaceholderTextColor", "helperTextTextAppearance", "setHelperTextTextAppearance", "helperTextColor", "setHelperTextColor", "errorTextAppearance", "setErrorTextAppearance", "errorTextColor", "setErrorTextColor", "Landroid/graphics/drawable/Drawable;", "errorIconDrawable", "setErrorIconDrawable", "(Landroid/graphics/drawable/Drawable;)V", "errorIconTintList", "setErrorIconTintList", p497q7.SFMiYa.WEEX_VIEW_VISIBLE_KEY, "setStartIconVisible", "startIconCheckable", "setStartIconCheckable", "setStartIconDrawable", "startIconDrawable", "startIconTintList", "setStartIconTintList", "endIconCheckable", "setEndIconCheckable", "setEndIconDrawable", "endIconDrawable", "endIconTintList", "setEndIconTintList", "setEndIconVisible", "endIconMode", "setEndIconMode", "boxBackgroundColor", "setBoxBackgroundColor", "boxBackgroundColorId", "setBoxBackgroundColorResource", "boxBackgroundColorStateList", "setBoxBackgroundColorStateList", "boxBackgroundMode", "setBoxBackgroundMode", "", "boxCornerRadiusTopStart", "boxCornerRadiusTopEnd", "boxCornerRadiusBottomStart", "boxCornerRadiusBottomEnd", "setBoxCornerRadii", "(FFFF)V", "boxCornerRadiusTopStartId", "boxCornerRadiusTopEndId", "boxCornerRadiusBottomEndId", "boxCornerRadiusBottomStartId", "setBoxCornerRadiiResources", "(IIII)V", "boxStrokeColor", "setBoxStrokeColor", "boxStrokeColorStateList", "setBoxStrokeColorStateList", "boxStrokeWidth", "setBoxStrokeWidth", "boxStrokeWidthResId", "setBoxStrokeWidthResource", "boxStrokeWidthFocused", "setBoxStrokeWidthFocused", "boxStrokeWidthFocusedResId", "setBoxStrokeWidthFocusedResource", "strokeErrorColor", "setBoxStrokeErrorColor", "alpha", "setAlpha", "(F)V", "tint", "setBackgroundTintList", "foreground", "setForeground", "setForegroundTintList", "Landroid/graphics/Typeface;", "typeface", "setTypeface", "(Landroid/graphics/Typeface;)V", "setCounterEnabled", "maxLength", "setCounterMaxLength", "counterTextColor", "setCounterTextColor", "counterTextAppearance", "setCounterTextAppearance", "counterOverflowTextColor", "setCounterOverflowTextColor", "counterOverflowTextAppearance", "setCounterOverflowTextAppearance", "errorText", "setError", SFConstants.VIEW, "nZaGFW", "(Landroid/view/View;)V", "isErrorNull", "setHintColor", "cb8NZGY", "I", "boxStrokeWidthPx", "kZTVc", "textAppearanceSubText", "jMJwZ", "Landroid/content/res/ColorStateList;", "hintTextColorStateList", "uvpAZ", "textNegativeColor", "v8p4FNN", "xcLzV", "borderColor", "design_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class PaytmTextInputLayout extends TextInputLayout {

    /* JADX INFO: renamed from: cb8NZGY, reason: from kotlin metadata */
    public final int boxStrokeWidthPx;

    /* JADX INFO: renamed from: jMJwZ, reason: from kotlin metadata */
    public final ColorStateList hintTextColorStateList;

    /* JADX INFO: renamed from: kZTVc, reason: from kotlin metadata */
    public final int textAppearanceSubText;

    /* JADX INFO: renamed from: uvpAZ, reason: from kotlin metadata */
    public final int textNegativeColor;

    /* JADX INFO: renamed from: v8p4FNN, reason: from kotlin metadata */
    public final int helperTextColor;

    /* JADX INFO: renamed from: xcLzV, reason: from kotlin metadata */
    public final int borderColor;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public PaytmTextInputLayout(Context context) {
        this(context, null, 0, 6, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: Code duplicated, block: B:9:0x0028  */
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
        } catch (Exception e10) {
            e10.getMessage();
        }
    }

    @Override // com.google.android.material.textfield.TextInputLayout, android.view.ViewGroup
    public void addView(View child, int index, ViewGroup.LayoutParams params) {
        Intrinsics.checkNotNullParameter(child, "child");
        Intrinsics.checkNotNullParameter(params, "params");
        nZaGFW(child);
        super.addView(child, index, params);
    }

    public final void nZaGFW(View view) {
        if (view != null) {
            Yc.RFQ3AA8 rfq3aa8 = Yc.RFQ3AA8.eszJ2B0a;
        }
    }

    @Override // android.view.View
    public void onFinishInflate() {
        super.onFinishInflate();
        nZaGFW(getEditText());
    }

    @Override // com.google.android.material.textfield.TextInputLayout
    public void setBoxBackgroundColor(int boxBackgroundColor) {
        super.setBoxBackgroundColor(fc6oya3h.RFQ3AA8.eLbhX59K(getContext(), R.color.transparent));
    }

    @Override // com.google.android.material.textfield.TextInputLayout
    public void setBoxBackgroundColorResource(int boxBackgroundColorId) {
        super.setBoxBackgroundColorResource(R.color.transparent);
    }

    @Override // com.google.android.material.textfield.TextInputLayout
    public void setBoxBackgroundColorStateList(ColorStateList boxBackgroundColorStateList) {
        Intrinsics.checkNotNullParameter(boxBackgroundColorStateList, "boxBackgroundColorStateList");
        ColorStateList colorStateListZDWsfFRp = fc6oya3h.RFQ3AA8.zDWsfFRp(getContext(), R.color.transparent);
        if (colorStateListZDWsfFRp == null) {
            return;
        }
        super.setBoxBackgroundColorStateList(colorStateListZDWsfFRp);
    }

    @Override // com.google.android.material.textfield.TextInputLayout
    public void setBoxBackgroundMode(int boxBackgroundMode) {
        super.setBoxBackgroundMode(2);
    }

    @Override // com.google.android.material.textfield.TextInputLayout
    public void setBoxCornerRadii(float boxCornerRadiusTopStart, float boxCornerRadiusTopEnd, float boxCornerRadiusBottomStart, float boxCornerRadiusBottomEnd) {
        float fAXYSYCVY = Pc.W7Cnq5.aXYSYCVY(this, Kc.LNd998w.textinput_radius);
        super.setBoxCornerRadii(fAXYSYCVY, fAXYSYCVY, fAXYSYCVY, fAXYSYCVY);
    }

    @Override // com.google.android.material.textfield.TextInputLayout
    public void setBoxCornerRadiiResources(int boxCornerRadiusTopStartId, int boxCornerRadiusTopEndId, int boxCornerRadiusBottomEndId, int boxCornerRadiusBottomStartId) {
        int i10 = Kc.LNd998w.textinput_radius;
        super.setBoxCornerRadiiResources(i10, i10, i10, i10);
    }

    @Override // com.google.android.material.textfield.TextInputLayout
    public void setBoxStrokeColor(int boxStrokeColor) {
        super.setBoxStrokeColor(this.borderColor);
    }

    @Override // com.google.android.material.textfield.TextInputLayout
    public void setBoxStrokeColorStateList(ColorStateList boxStrokeColorStateList) {
        Intrinsics.checkNotNullParameter(boxStrokeColorStateList, "boxStrokeColorStateList");
        ColorStateList colorStateListZDWsfFRp = fc6oya3h.RFQ3AA8.zDWsfFRp(getContext(), Kc.RFQ3AA8.textinputlayout_box_stroke_color);
        if (colorStateListZDWsfFRp == null) {
            return;
        }
        super.setBoxStrokeColorStateList(colorStateListZDWsfFRp);
    }

    @Override // com.google.android.material.textfield.TextInputLayout
    public void setBoxStrokeErrorColor(ColorStateList strokeErrorColor) {
        super.setBoxStrokeErrorColor(ColorStateList.valueOf(Yc.XbU7b.eszJ2B0a.eLbhX59K(this, Kc.AAnYcst.borderNegativeStrong)));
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
        super.setBoxStrokeWidthFocusedResource(Kc.LNd998w.textinput_stroke_width);
    }

    @Override // com.google.android.material.textfield.TextInputLayout
    public void setBoxStrokeWidthResource(int boxStrokeWidthResId) {
        super.setBoxStrokeWidthResource(Kc.LNd998w.textinput_stroke_width);
    }

    @Override // com.google.android.material.textfield.TextInputLayout
    public void setCounterEnabled(boolean enabled) {
        super.setCounterEnabled(false);
    }

    @Override // com.google.android.material.textfield.TextInputLayout
    public void setCounterMaxLength(int maxLength) {
        super.setCounterMaxLength(0);
    }

    @Override // com.google.android.material.textfield.TextInputLayout
    public void setCounterOverflowTextAppearance(int counterOverflowTextAppearance) {
        super.setCounterOverflowTextAppearance(Kc.AAnYcst.paytmTextAppearanceSubText);
    }

    @Override // com.google.android.material.textfield.TextInputLayout
    public void setCounterOverflowTextColor(ColorStateList counterOverflowTextColor) {
        super.setCounterOverflowTextColor(null);
    }

    @Override // com.google.android.material.textfield.TextInputLayout
    public void setCounterTextAppearance(int counterTextAppearance) {
        super.setCounterTextAppearance(Kc.AAnYcst.paytmTextAppearanceSubText);
    }

    @Override // com.google.android.material.textfield.TextInputLayout
    public void setCounterTextColor(ColorStateList counterTextColor) {
        super.setCounterTextColor(null);
    }

    @Override // com.google.android.material.textfield.TextInputLayout
    public void setEndIconCheckable(boolean endIconCheckable) {
        super.setEndIconCheckable(false);
    }

    @Override // com.google.android.material.textfield.TextInputLayout
    public void setEndIconDrawable(int resId) {
        super.setEndIconDrawable(0);
    }

    @Override // com.google.android.material.textfield.TextInputLayout
    public void setEndIconMode(int endIconMode) {
        super.setEndIconMode(0);
    }

    @Override // com.google.android.material.textfield.TextInputLayout
    public void setEndIconTintList(ColorStateList endIconTintList) {
        super.setEndIconTintList(null);
    }

    @Override // com.google.android.material.textfield.TextInputLayout
    public void setEndIconVisible(boolean visible) {
        super.setEndIconVisible(false);
    }

    @Override // com.google.android.material.textfield.TextInputLayout
    public void setError(CharSequence errorText) {
        setHintColor(TextUtils.isEmpty(errorText));
        super.setError(errorText);
    }

    @Override // com.google.android.material.textfield.TextInputLayout
    public void setErrorIconDrawable(Drawable errorIconDrawable) {
        super.setErrorIconDrawable((Drawable) null);
    }

    @Override // com.google.android.material.textfield.TextInputLayout
    public void setErrorTextAppearance(int errorTextAppearance) {
        super.setErrorTextAppearance(this.textAppearanceSubText);
    }

    @Override // com.google.android.material.textfield.TextInputLayout
    public void setErrorTextColor(ColorStateList errorTextColor) {
        super.setErrorTextColor(ColorStateList.valueOf(this.textNegativeColor));
    }

    @Override // com.google.android.material.textfield.TextInputLayout
    public void setExpandedHintEnabled(boolean enabled) {
        super.setExpandedHintEnabled(aNB31q());
    }

    @Override // android.view.View
    public void setForeground(Drawable foreground) {
        super.setForeground(null);
    }

    @Override // android.view.View
    public void setForegroundTintList(ColorStateList tint) {
        super.setForegroundTintList(null);
    }

    @Override // com.google.android.material.textfield.TextInputLayout
    public void setHelperTextColor(ColorStateList helperTextColor) {
        if (helperTextColor != null) {
            Yc.RFQ3AA8 rfq3aa8 = Yc.RFQ3AA8.eszJ2B0a;
        }
        super.setHelperTextColor(helperTextColor);
    }

    @Override // com.google.android.material.textfield.TextInputLayout
    public void setHelperTextTextAppearance(int helperTextTextAppearance) {
        super.setHelperTextTextAppearance(this.textAppearanceSubText);
    }

    @Override // com.google.android.material.textfield.TextInputLayout
    public void setHintAnimationEnabled(boolean enabled) {
        super.setHintAnimationEnabled(sVizei());
    }

    @Override // com.google.android.material.textfield.TextInputLayout
    public void setHintEnabled(boolean enabled) {
        super.setHintEnabled(m7KrVcu());
    }

    @Override // com.google.android.material.textfield.TextInputLayout
    public void setHintTextAppearance(int resId) {
        super.setHintTextAppearance(this.textAppearanceSubText);
    }

    @Override // com.google.android.material.textfield.TextInputLayout
    public void setPrefixTextColor(ColorStateList prefixTextColor) {
        Intrinsics.checkNotNullParameter(prefixTextColor, "prefixTextColor");
    }

    @Override // com.google.android.material.textfield.TextInputLayout
    public void setStartIconCheckable(boolean startIconCheckable) {
        super.setStartIconCheckable(false);
    }

    @Override // com.google.android.material.textfield.TextInputLayout
    public void setStartIconDrawable(int resId) {
        super.setStartIconDrawable(0);
    }

    @Override // com.google.android.material.textfield.TextInputLayout
    public void setStartIconTintList(ColorStateList startIconTintList) {
        super.setStartIconTintList(null);
    }

    @Override // com.google.android.material.textfield.TextInputLayout
    public void setStartIconVisible(boolean visible) {
        super.setStartIconVisible(false);
    }

    @Override // com.google.android.material.textfield.TextInputLayout
    public void setSuffixTextColor(ColorStateList suffixTextColor) {
        Intrinsics.checkNotNullParameter(suffixTextColor, "suffixTextColor");
    }

    @Override // com.google.android.material.textfield.TextInputLayout
    public void setTypeface(Typeface typeface) {
        super.setTypeface(Typeface.SANS_SERIF);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public PaytmTextInputLayout(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    @Override // com.google.android.material.textfield.TextInputLayout
    public void setEndIconDrawable(Drawable endIconDrawable) {
        super.setEndIconDrawable((Drawable) null);
    }

    @Override // com.google.android.material.textfield.TextInputLayout
    public void setErrorIconDrawable(int resId) {
        super.setErrorIconDrawable(0);
    }

    @Override // com.google.android.material.textfield.TextInputLayout
    public void setStartIconDrawable(Drawable startIconDrawable) {
        super.setStartIconDrawable((Drawable) null);
    }

    public /* synthetic */ PaytmTextInputLayout(Context context, AttributeSet attributeSet, int i10, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i11 & 2) != 0 ? null : attributeSet, (i11 & 4) != 0 ? Kc.AAnYcst.textInputStyle : i10);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PaytmTextInputLayout(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        Intrinsics.checkNotNullParameter(context, "context");
        int i11 = Kc.LNd998w.textinput_stroke_width;
        this.boxStrokeWidthPx = Pc.W7Cnq5.aXYSYCVY(this, i11);
        int iOsx7Pl0E = Yc.N1vNRFSd.eszJ2B0a.osx7Pl0E(this, Kc.AAnYcst.paytmTextAppearanceSubText);
        this.textAppearanceSubText = iOsx7Pl0E;
        ColorStateList colorStateListZDWsfFRp = fc6oya3h.RFQ3AA8.zDWsfFRp(context, Kc.RFQ3AA8.textfield_hint_color);
        this.hintTextColorStateList = colorStateListZDWsfFRp;
        Yc.XbU7b xbU7b = Yc.XbU7b.eszJ2B0a;
        int iELbhX59K = xbU7b.eLbhX59K(this, Kc.AAnYcst.textNegativeStrong);
        this.textNegativeColor = iELbhX59K;
        int iELbhX59K2 = xbU7b.eLbhX59K(this, Kc.AAnYcst.textNeutralMedium);
        this.helperTextColor = iELbhX59K2;
        int iELbhX59K3 = xbU7b.eLbhX59K(this, Kc.AAnYcst.borderPrimaryStrong);
        this.borderColor = iELbhX59K3;
        super.setAlpha(1.0f);
        setBoxBackgroundMode(2);
        setBoxBackgroundColorResource(R.color.transparent);
        setBoxStrokeColor(iELbhX59K3);
        setBoxStrokeErrorColor(ColorStateList.valueOf(xbU7b.eLbhX59K(this, Kc.AAnYcst.borderNegativeStrong)));
        setBoxStrokeWidthResource(i11);
        setBoxStrokeWidthFocusedResource(i11);
        int i12 = Kc.LNd998w.textinput_radius;
        setBoxCornerRadiiResources(i12, i12, i12, i12);
        setHintTextAppearance(iOsx7Pl0E);
        setPlaceholderTextAppearance(Kc.Lx1jI.Subtext);
        setHelperTextTextAppearance(iOsx7Pl0E);
        setHelperTextColor(ColorStateList.valueOf(iELbhX59K2));
        setErrorTextAppearance(iOsx7Pl0E);
        setDefaultHintTextColor(colorStateListZDWsfFRp);
        setHintTextColor(colorStateListZDWsfFRp);
        setPlaceholderTextColor(null);
        setErrorTextColor(ColorStateList.valueOf(iELbhX59K));
        setHintEnabled(false);
        setExpandedHintEnabled(false);
        setHintAnimationEnabled(false);
        setHelperTextEnabled(true);
        setErrorEnabled(true);
        setErrorIconDrawable((Drawable) null);
        setStartIconDrawable((Drawable) null);
        setStartIconVisible(false);
        setStartIconCheckable(false);
        setEndIconDrawable((Drawable) null);
        setEndIconMode(0);
        setEndIconVisible(false);
        setEndIconCheckable(false);
    }

    @Override // android.view.View
    public void setAlpha(float alpha) {
    }

    @Override // android.view.View
    public void setBackgroundTintList(ColorStateList tint) {
    }

    @Override // com.google.android.material.textfield.TextInputLayout
    public void setErrorIconTintList(ColorStateList errorIconTintList) {
    }

    @Override // com.google.android.material.textfield.TextInputLayout
    public void setPlaceholderText(CharSequence placeholderText) {
    }

    @Override // com.google.android.material.textfield.TextInputLayout
    public void setPlaceholderTextAppearance(int placeholderTextAppearance) {
    }

    @Override // com.google.android.material.textfield.TextInputLayout
    public void setPlaceholderTextColor(ColorStateList placeholderTextColor) {
    }

    @Override // com.google.android.material.textfield.TextInputLayout
    public void setPrefixText(CharSequence prefixText) {
    }

    @Override // com.google.android.material.textfield.TextInputLayout
    public void setPrefixTextAppearance(int prefixTextAppearance) {
    }

    @Override // com.google.android.material.textfield.TextInputLayout
    public void setSuffixText(CharSequence suffixText) {
    }

    @Override // com.google.android.material.textfield.TextInputLayout
    public void setSuffixTextAppearance(int suffixTextAppearance) {
    }
}
