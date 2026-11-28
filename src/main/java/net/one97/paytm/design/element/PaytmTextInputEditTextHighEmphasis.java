package net.one97.paytm.design.element;

import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import com.google.android.material.textfield.TextInputEditText;
import com.paytmbank.walletnew.utilitycommon.AddMoneyConstants;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.storefront.utils.ItemViewHolderFactory;
import net.one97.storefront.utils.SFConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
@Metadata(d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0010\r\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b'\b\u0007\u0018\u00002\u00020\u0001B\u001d\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u001f\u0010\f\u001a\u00020\u000b2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\bH\u0014¢\u0006\u0004\b\f\u0010\rJ\r\u0010\u000e\u001a\u00020\u000b¢\u0006\u0004\b\u000e\u0010\u000fJ\r\u0010\u0010\u001a\u00020\u000b¢\u0006\u0004\b\u0010\u0010\u000fJ\u0019\u0010\u0013\u001a\u00020\u000b2\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J!\u0010\u0013\u001a\u00020\u000b2\b\u0010\u0012\u001a\u0004\u0018\u00010\u00112\u0006\u0010\u0015\u001a\u00020\bH\u0016¢\u0006\u0004\b\u0013\u0010\u0016J\u0017\u0010\u0018\u001a\u00020\u000b2\u0006\u0010\u0017\u001a\u00020\bH\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u0019\u0010\u0018\u001a\u00020\u000b2\b\u0010\u001b\u001a\u0004\u0018\u00010\u001aH\u0016¢\u0006\u0004\b\u0018\u0010\u001cJ\u001f\u0010 \u001a\u00020\u000b2\u0006\u0010\u001d\u001a\u00020\b2\u0006\u0010\u001f\u001a\u00020\u001eH\u0016¢\u0006\u0004\b \u0010!J\u0017\u0010#\u001a\u00020\u000b2\u0006\u0010\"\u001a\u00020\bH\u0016¢\u0006\u0004\b#\u0010\u0019J!\u0010#\u001a\u00020\u000b2\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\"\u001a\u00020\bH\u0016¢\u0006\u0004\b#\u0010$J\u0017\u0010%\u001a\u00020\u000b2\u0006\u0010\u0017\u001a\u00020\bH\u0016¢\u0006\u0004\b%\u0010\u0019J\u001f\u0010(\u001a\u00020\u000b2\u0006\u0010&\u001a\u00020\u001e2\u0006\u0010'\u001a\u00020\u001eH\u0016¢\u0006\u0004\b(\u0010)J\u0017\u0010+\u001a\u00020\u000b2\u0006\u0010*\u001a\u00020\bH\u0016¢\u0006\u0004\b+\u0010\u0019J\u0019\u0010-\u001a\u00020\u000b2\b\u0010,\u001a\u0004\u0018\u00010\u001aH\u0016¢\u0006\u0004\b-\u0010\u001cJ\u0017\u00100\u001a\u00020\u000b2\u0006\u0010/\u001a\u00020.H\u0016¢\u0006\u0004\b0\u00101J\u0017\u00103\u001a\u00020\u000b2\u0006\u00102\u001a\u00020\u001eH\u0016¢\u0006\u0004\b3\u00104J\u0019\u00107\u001a\u00020\u000b2\b\u00106\u001a\u0004\u0018\u000105H\u0016¢\u0006\u0004\b7\u00108J#\u00107\u001a\u00020\u000b2\b\u00106\u001a\u0004\u0018\u0001052\b\u0010:\u001a\u0004\u0018\u000109H\u0016¢\u0006\u0004\b7\u0010;J\u0017\u0010<\u001a\u00020\u000b2\u0006\u0010\u0017\u001a\u00020\bH\u0016¢\u0006\u0004\b<\u0010\u0019J\u0019\u0010>\u001a\u00020\u000b2\b\u0010=\u001a\u0004\u0018\u000109H\u0016¢\u0006\u0004\b>\u0010?J\u0019\u0010@\u001a\u00020\u000b2\b\u0010,\u001a\u0004\u0018\u00010\u001aH\u0016¢\u0006\u0004\b@\u0010\u001cJ7\u0010E\u001a\u00020\u000b2\b\u0010A\u001a\u0004\u0018\u0001092\b\u0010B\u001a\u0004\u0018\u0001092\b\u0010C\u001a\u0004\u0018\u0001092\b\u0010D\u001a\u0004\u0018\u000109H\u0016¢\u0006\u0004\bE\u0010FJ7\u0010G\u001a\u00020\u000b2\b\u0010A\u001a\u0004\u0018\u0001092\b\u0010B\u001a\u0004\u0018\u0001092\b\u0010C\u001a\u0004\u0018\u0001092\b\u0010D\u001a\u0004\u0018\u000109H\u0016¢\u0006\u0004\bG\u0010FJ/\u0010G\u001a\u00020\u000b2\u0006\u0010A\u001a\u00020\b2\u0006\u0010B\u001a\u00020\b2\u0006\u0010C\u001a\u00020\b2\u0006\u0010D\u001a\u00020\bH\u0016¢\u0006\u0004\bG\u0010HJ7\u0010K\u001a\u00020\u000b2\b\u0010I\u001a\u0004\u0018\u0001092\b\u0010B\u001a\u0004\u0018\u0001092\b\u0010J\u001a\u0004\u0018\u0001092\b\u0010D\u001a\u0004\u0018\u000109H\u0016¢\u0006\u0004\bK\u0010FJ7\u0010L\u001a\u00020\u000b2\b\u0010I\u001a\u0004\u0018\u0001092\b\u0010B\u001a\u0004\u0018\u0001092\b\u0010J\u001a\u0004\u0018\u0001092\b\u0010D\u001a\u0004\u0018\u000109H\u0016¢\u0006\u0004\bL\u0010FJ/\u0010L\u001a\u00020\u000b2\u0006\u0010I\u001a\u00020\b2\u0006\u0010B\u001a\u00020\b2\u0006\u0010J\u001a\u00020\b2\u0006\u0010D\u001a\u00020\bH\u0016¢\u0006\u0004\bL\u0010HJ\u0017\u0010N\u001a\u00020\u000b2\u0006\u0010M\u001a\u00020\bH\u0016¢\u0006\u0004\bN\u0010\u0019R\u0014\u0010Q\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bO\u0010PR\u0014\u0010S\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bR\u0010PR\u0014\u0010U\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bT\u0010PR\u0014\u0010W\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bV\u0010PR\u001b\u0010\\\u001a\u00020\b8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bX\u0010Y\u001a\u0004\bZ\u0010[R\u0016\u0010_\u001a\u00020.8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b]\u0010^¨\u0006`"}, d2 = {"Lnet/one97/paytm/design/element/PaytmTextInputEditTextHighEmphasis;", "Lcom/google/android/material/textfield/TextInputEditText;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "", "widthMeasureSpec", "heightMeasureSpec", "", "onMeasure", "(II)V", "setHintDefaultColor", "()V", "setHintErrorColor", "Landroid/graphics/Typeface;", "tf", "setTypeface", "(Landroid/graphics/Typeface;)V", "style", "(Landroid/graphics/Typeface;I)V", "color", "setTextColor", "(I)V", "Landroid/content/res/ColorStateList;", "colors", "(Landroid/content/res/ColorStateList;)V", Ac.RFQ3AA8.GTM_EVENT_UNIT_LABEL, "", "size", "setTextSize", "(IF)V", "resId", "setTextAppearance", "(Landroid/content/Context;I)V", "setHighlightColor", "add", "mult", "setLineSpacing", "(FF)V", "pad", "setCompoundDrawablePadding", "tint", "setCompoundDrawableTintList", "", "singleLine", "setSingleLine", "(Z)V", "alpha", "setAlpha", "(F)V", "", AddMoneyConstants.THIRD_PARTY_ERROR, "setError", "(Ljava/lang/CharSequence;)V", "Landroid/graphics/drawable/Drawable;", ItemViewHolderFactory.ITEM_VIEW_TYPE_ICON, "(Ljava/lang/CharSequence;Landroid/graphics/drawable/Drawable;)V", "setBackgroundColor", "foreground", "setForeground", "(Landroid/graphics/drawable/Drawable;)V", "setForegroundTintList", SFConstants.LEFT, SFConstants.TOP, SFConstants.RIGHT, "bottom", "setCompoundDrawables", "(Landroid/graphics/drawable/Drawable;Landroid/graphics/drawable/Drawable;Landroid/graphics/drawable/Drawable;Landroid/graphics/drawable/Drawable;)V", "setCompoundDrawablesWithIntrinsicBounds", "(IIII)V", "start", "end", "setCompoundDrawablesRelative", "setCompoundDrawablesRelativeWithIntrinsicBounds", "type", "setInputType", "njNibPNp", "I", "textAppearance", "vo5p9AUA", "hlColor", "gmzPK", "compoundDrawableTintColor", "zYD7SXW6", "textColor", "xINpNt2d", "Lkotlin/Lazy;", "getEditTextPadding", "()I", "editTextPadding", "fdmP9GD", "Z", "enableKeyboardSuggestions", "design_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class PaytmTextInputEditTextHighEmphasis extends TextInputEditText {

    /* JADX INFO: renamed from: fdmP9GD, reason: from kotlin metadata */
    public boolean enableKeyboardSuggestions;

    /* JADX INFO: renamed from: gmzPK, reason: from kotlin metadata */
    public final int compoundDrawableTintColor;

    /* JADX INFO: renamed from: njNibPNp, reason: from kotlin metadata */
    public final int textAppearance;

    /* JADX INFO: renamed from: vo5p9AUA, reason: from kotlin metadata */
    public final int hlColor;

    /* JADX INFO: renamed from: xINpNt2d, reason: from kotlin metadata */
    public final Lazy editTextPadding;

    /* JADX INFO: renamed from: zYD7SXW6, reason: from kotlin metadata */
    public final int textColor;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public PaytmTextInputEditTextHighEmphasis(Context context) {
        this(context, null, 2, 0 == true ? 1 : 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public static final int eLbhX59K(PaytmTextInputEditTextHighEmphasis paytmTextInputEditTextHighEmphasis) {
        return Yc.N1vNRFSd.eszJ2B0a.zDWsfFRp(paytmTextInputEditTextHighEmphasis, Kc.AAnYcst.editTextPadding);
    }

    private final int getEditTextPadding() {
        return ((Number) this.editTextPadding.getValue()).intValue();
    }

    @Override // android.widget.TextView, android.view.View
    public void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
        super.onMeasure(widthMeasureSpec, heightMeasureSpec);
        if (getLayoutParams() != null) {
            setMinHeight(Pc.W7Cnq5.aXYSYCVY(this, Kc.LNd998w.textinput_edittext_height));
        }
    }

    @Override // android.view.View
    public void setBackgroundColor(int color) {
        super.setBackgroundColor(0);
    }

    @Override // android.widget.TextView
    public void setCompoundDrawablePadding(int pad) {
        super.setCompoundDrawablePadding(Pc.W7Cnq5.aXYSYCVY(this, Kc.LNd998w.textinput_edittext_drawable_padding));
    }

    @Override // android.widget.TextView
    public void setCompoundDrawableTintList(ColorStateList tint) {
        super.setCompoundDrawableTintList(ColorStateList.valueOf(this.compoundDrawableTintColor));
    }

    @Override // androidx.appcompat.widget.AppCompatEditText, android.widget.TextView
    public void setCompoundDrawables(Drawable left, Drawable top, Drawable right, Drawable bottom) {
        super.setCompoundDrawables(left, null, right, null);
    }

    @Override // androidx.appcompat.widget.AppCompatEditText, android.widget.TextView
    public void setCompoundDrawablesRelative(Drawable start, Drawable top, Drawable end, Drawable bottom) {
        super.setCompoundDrawablesRelative(start, null, end, null);
    }

    @Override // android.widget.TextView
    public void setCompoundDrawablesRelativeWithIntrinsicBounds(Drawable start, Drawable top, Drawable end, Drawable bottom) {
        super.setCompoundDrawablesRelativeWithIntrinsicBounds(start, (Drawable) null, end, (Drawable) null);
    }

    @Override // android.widget.TextView
    public void setCompoundDrawablesWithIntrinsicBounds(Drawable left, Drawable top, Drawable right, Drawable bottom) {
        super.setCompoundDrawablesWithIntrinsicBounds(left, (Drawable) null, right, (Drawable) null);
    }

    @Override // android.widget.TextView
    public void setError(CharSequence error) {
        super.setError(null);
    }

    @Override // android.view.View
    public void setForeground(Drawable foreground) {
        super.setForeground(null);
    }

    @Override // android.view.View
    public void setForegroundTintList(ColorStateList tint) {
        super.setForegroundTintList(null);
    }

    @Override // android.widget.TextView
    public void setHighlightColor(int color) {
        super.setHighlightColor(this.hlColor);
    }

    public final void setHintDefaultColor() {
        setHintTextColor(fc6oya3h.RFQ3AA8.zDWsfFRp(getContext(), Kc.RFQ3AA8.textfield_hint_color_high_empesis));
    }

    public final void setHintErrorColor() {
        setHintTextColor(fc6oya3h.RFQ3AA8.zDWsfFRp(getContext(), Kc.RFQ3AA8.textfield_hint_color_error_high_empesis));
    }

    @Override // android.widget.TextView
    public void setInputType(int type) {
        if (this.enableKeyboardSuggestions) {
            super.setInputType(type);
        } else if (type == 16 || type == 128 || type == 224) {
            super.setInputType(type);
        } else {
            super.setInputType(type | 524432);
        }
    }

    @Override // android.widget.TextView
    public void setSingleLine(boolean singleLine) {
        super.setSingleLine(true);
    }

    @Override // android.widget.TextView
    public void setTextAppearance(int resId) {
        super.setTextAppearance(this.textAppearance);
    }

    @Override // android.widget.TextView
    public void setTextColor(int color) {
        super.setTextColor(this.textColor);
    }

    @Override // android.widget.TextView
    public void setTextSize(int unit, float size) {
        super.setTextSize(2, Pc.W7Cnq5.aXYSYCVY(this, Kc.LNd998w.title_4_text_size));
    }

    @Override // android.widget.TextView
    public void setTypeface(Typeface tf2) {
        super.setTypeface(Typeface.create("sans-serif", 0));
    }

    public /* synthetic */ PaytmTextInputEditTextHighEmphasis(Context context, AttributeSet attributeSet, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i10 & 2) != 0 ? null : attributeSet);
    }

    @Override // android.widget.TextView
    public void setCompoundDrawablesRelativeWithIntrinsicBounds(int start, int top, int end, int bottom) {
        super.setCompoundDrawablesRelativeWithIntrinsicBounds(start, 0, end, 0);
    }

    @Override // android.widget.TextView
    public void setCompoundDrawablesWithIntrinsicBounds(int left, int top, int right, int bottom) {
        super.setCompoundDrawablesWithIntrinsicBounds(left, 0, right, 0);
    }

    @Override // android.widget.TextView
    public void setError(CharSequence error, Drawable icon) {
        super.setError(null, null);
    }

    @Override // androidx.appcompat.widget.AppCompatEditText, android.widget.TextView
    public void setTextAppearance(Context context, int resId) {
        super.setTextAppearance(context, this.textAppearance);
    }

    @Override // android.widget.TextView
    public void setTextColor(ColorStateList colors) {
        super.setTextColor(ColorStateList.valueOf(this.textColor));
    }

    @Override // android.widget.TextView
    public void setTypeface(Typeface tf2, int style) {
        super.setTypeface(Typeface.create("sans-serif", 0), 0);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PaytmTextInputEditTextHighEmphasis(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        int iOsx7Pl0E = Yc.N1vNRFSd.eszJ2B0a.osx7Pl0E(this, Kc.AAnYcst.paytmTextAppearanceTitle4SemiBold);
        this.textAppearance = iOsx7Pl0E;
        Yc.XbU7b xbU7b = Yc.XbU7b.eszJ2B0a;
        int iELbhX59K = xbU7b.eLbhX59K(this, Kc.AAnYcst.backgroundPrimaryWeak);
        this.hlColor = iELbhX59K;
        int iELbhX59K2 = xbU7b.eLbhX59K(this, Kc.AAnYcst.iconNeutralStrong);
        this.compoundDrawableTintColor = iELbhX59K2;
        int iELbhX59K3 = xbU7b.eLbhX59K(this, Kc.AAnYcst.textNeutralStrong);
        this.textColor = iELbhX59K3;
        this.editTextPadding = LazyKt.lazy(new Function0() { // from class: net.one97.paytm.design.element.WK4bFH
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Integer.valueOf(PaytmTextInputEditTextHighEmphasis.eLbhX59K(this.njNibPNp));
            }
        });
        super.setAlpha(1.0f);
        setSingleLine(true);
        setTextAppearance(iOsx7Pl0E);
        setTextColor(iELbhX59K3);
        setHighlightColor(iELbhX59K);
        setCompoundDrawablePadding(Pc.W7Cnq5.aXYSYCVY(this, Kc.LNd998w.textinput_edittext_drawable_padding));
        setCompoundDrawableTintList(ColorStateList.valueOf(iELbhX59K2));
        setHintTextColor(fc6oya3h.RFQ3AA8.eLbhX59K(context, Kc.RFQ3AA8.textfield_hint_color_high_empesis));
        super.setPadding(getEditTextPadding(), getEditTextPadding(), getEditTextPadding(), getEditTextPadding());
        setHintDefaultColor();
        int[] PaytmTextInputEditText = Kc.Bv3FS.PaytmTextInputEditText;
        Intrinsics.checkNotNullExpressionValue(PaytmTextInputEditText, "PaytmTextInputEditText");
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, PaytmTextInputEditText, 0, 0);
        this.enableKeyboardSuggestions = typedArrayObtainStyledAttributes.getBoolean(Kc.Bv3FS.PaytmTextInputEditText_enableKeyboardSuggestions, false);
        typedArrayObtainStyledAttributes.recycle();
        TypedArray typedArrayObtainStyledAttributes2 = context.obtainStyledAttributes(attributeSet, new int[]{R.attr.inputType}, 0, 0);
        setInputType(typedArrayObtainStyledAttributes2.getInt(0, 1));
        typedArrayObtainStyledAttributes2.recycle();
    }

    @Override // android.view.View
    public void setAlpha(float alpha) {
    }

    @Override // android.widget.TextView
    public void setLineSpacing(float add, float mult) {
    }
}
