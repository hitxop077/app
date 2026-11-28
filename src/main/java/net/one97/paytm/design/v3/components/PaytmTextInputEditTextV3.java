package net.one97.paytm.design.v3.components;

import Ac.RFQ3AA8;
import Kc.AAnYcst;
import Kc.Bv3FS;
import Kc.LNd998w;
import Pc.W7Cnq5;
import Yc.N1vNRFSd;
import Yc.XbU7b;
import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import com.google.android.material.textfield.TextInputEditText;
import com.paytm.sprint.sdk.sdui.theme.FontDefaults;
import com.paytmbank.walletnew.utilitycommon.AddMoneyConstants;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.design.v3.components.PaytmTextInputEditTextV3;
import net.one97.storefront.utils.ItemViewHolderFactory;
import net.one97.storefront.utils.SFConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
@Metadata(d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0010\r\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b8\b\u0007\u0018\u00002\u00020\u0001B\u001d\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\n\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u0019\u0010\r\u001a\u00020\f2\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u001f\u0010\u0011\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\b2\u0006\u0010\u0010\u001a\u00020\bH\u0014¢\u0006\u0004\b\u0011\u0010\u0012J\u0019\u0010\u0015\u001a\u00020\f2\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013H\u0016¢\u0006\u0004\b\u0015\u0010\u0016J!\u0010\u0015\u001a\u00020\f2\b\u0010\u0014\u001a\u0004\u0018\u00010\u00132\u0006\u0010\u0017\u001a\u00020\bH\u0016¢\u0006\u0004\b\u0015\u0010\u0018J\u0017\u0010\u0019\u001a\u00020\f2\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ\u0019\u0010\u0019\u001a\u00020\f2\b\u0010\u001c\u001a\u0004\u0018\u00010\u001bH\u0016¢\u0006\u0004\b\u0019\u0010\u001dJ\u001f\u0010!\u001a\u00020\f2\u0006\u0010\u001e\u001a\u00020\b2\u0006\u0010 \u001a\u00020\u001fH\u0016¢\u0006\u0004\b!\u0010\"J\u0017\u0010$\u001a\u00020\f2\u0006\u0010#\u001a\u00020\bH\u0016¢\u0006\u0004\b$\u0010\u001aJ!\u0010$\u001a\u00020\f2\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010#\u001a\u00020\bH\u0016¢\u0006\u0004\b$\u0010%J\u0017\u0010&\u001a\u00020\f2\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b&\u0010\u001aJ\u001f\u0010)\u001a\u00020\f2\u0006\u0010'\u001a\u00020\u001f2\u0006\u0010(\u001a\u00020\u001fH\u0016¢\u0006\u0004\b)\u0010*J\u0017\u0010,\u001a\u00020\f2\u0006\u0010+\u001a\u00020\bH\u0016¢\u0006\u0004\b,\u0010\u001aJ\u0019\u0010.\u001a\u00020\f2\b\u0010-\u001a\u0004\u0018\u00010\u001bH\u0016¢\u0006\u0004\b.\u0010\u001dJ\u0017\u00101\u001a\u00020\f2\u0006\u00100\u001a\u00020/H\u0016¢\u0006\u0004\b1\u00102J\u0017\u00104\u001a\u00020\f2\u0006\u00103\u001a\u00020\u001fH\u0016¢\u0006\u0004\b4\u00105J\u0019\u00108\u001a\u00020\f2\b\u00107\u001a\u0004\u0018\u000106H\u0016¢\u0006\u0004\b8\u00109J#\u00108\u001a\u00020\f2\b\u00107\u001a\u0004\u0018\u0001062\b\u0010;\u001a\u0004\u0018\u00010:H\u0016¢\u0006\u0004\b8\u0010<J\u0017\u0010=\u001a\u00020\f2\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b=\u0010\u001aJ\u0019\u0010?\u001a\u00020\f2\b\u0010>\u001a\u0004\u0018\u00010:H\u0016¢\u0006\u0004\b?\u0010@J\u0019\u0010A\u001a\u00020\f2\b\u0010-\u001a\u0004\u0018\u00010\u001bH\u0016¢\u0006\u0004\bA\u0010\u001dJ7\u0010F\u001a\u00020\f2\b\u0010B\u001a\u0004\u0018\u00010:2\b\u0010C\u001a\u0004\u0018\u00010:2\b\u0010D\u001a\u0004\u0018\u00010:2\b\u0010E\u001a\u0004\u0018\u00010:H\u0016¢\u0006\u0004\bF\u0010GJ7\u0010H\u001a\u00020\f2\b\u0010B\u001a\u0004\u0018\u00010:2\b\u0010C\u001a\u0004\u0018\u00010:2\b\u0010D\u001a\u0004\u0018\u00010:2\b\u0010E\u001a\u0004\u0018\u00010:H\u0016¢\u0006\u0004\bH\u0010GJ/\u0010H\u001a\u00020\f2\u0006\u0010B\u001a\u00020\b2\u0006\u0010C\u001a\u00020\b2\u0006\u0010D\u001a\u00020\b2\u0006\u0010E\u001a\u00020\bH\u0016¢\u0006\u0004\bH\u0010IJ7\u0010L\u001a\u00020\f2\b\u0010J\u001a\u0004\u0018\u00010:2\b\u0010C\u001a\u0004\u0018\u00010:2\b\u0010K\u001a\u0004\u0018\u00010:2\b\u0010E\u001a\u0004\u0018\u00010:H\u0016¢\u0006\u0004\bL\u0010GJ7\u0010M\u001a\u00020\f2\b\u0010J\u001a\u0004\u0018\u00010:2\b\u0010C\u001a\u0004\u0018\u00010:2\b\u0010K\u001a\u0004\u0018\u00010:2\b\u0010E\u001a\u0004\u0018\u00010:H\u0016¢\u0006\u0004\bM\u0010GJ/\u0010M\u001a\u00020\f2\u0006\u0010J\u001a\u00020\b2\u0006\u0010C\u001a\u00020\b2\u0006\u0010K\u001a\u00020\b2\u0006\u0010E\u001a\u00020\bH\u0016¢\u0006\u0004\bM\u0010IJ\u0017\u0010O\u001a\u00020\f2\u0006\u0010N\u001a\u00020\bH\u0016¢\u0006\u0004\bO\u0010\u001aJ\u0015\u0010Q\u001a\u00020\f2\u0006\u0010P\u001a\u00020/¢\u0006\u0004\bQ\u00102R\u0014\u0010T\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bR\u0010SR\u0014\u0010V\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bU\u0010SR\u0014\u0010X\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bW\u0010SR\u0014\u0010Z\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bY\u0010SR\u0014\u0010\\\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b[\u0010SR\u0014\u0010^\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b]\u0010SR\u001b\u0010c\u001a\u00020\b8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b_\u0010`\u001a\u0004\ba\u0010bR\u0016\u0010f\u001a\u00020/8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bd\u0010eR(\u0010l\u001a\u00020\b8\u0006@\u0006X\u0086\u000e¢\u0006\u0018\n\u0004\bg\u0010S\u0012\u0004\bj\u0010k\u001a\u0004\bh\u0010b\"\u0004\bi\u0010\u001aR\"\u0010q\u001a\u00020/8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bm\u0010e\u001a\u0004\bn\u0010o\"\u0004\bp\u00102¨\u0006r"}, d2 = {"Lnet/one97/paytm/design/v3/components/PaytmTextInputEditTextV3;", "Lcom/google/android/material/textfield/TextInputEditText;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "", "color", "ivfTYNl", "(I)I", "", "zDWsfFRp", "(Landroid/util/AttributeSet;)V", "widthMeasureSpec", "heightMeasureSpec", "onMeasure", "(II)V", "Landroid/graphics/Typeface;", "tf", "setTypeface", "(Landroid/graphics/Typeface;)V", "style", "(Landroid/graphics/Typeface;I)V", "setTextColor", "(I)V", "Landroid/content/res/ColorStateList;", "colors", "(Landroid/content/res/ColorStateList;)V", RFQ3AA8.GTM_EVENT_UNIT_LABEL, "", "size", "setTextSize", "(IF)V", "resId", "setTextAppearance", "(Landroid/content/Context;I)V", "setHighlightColor", "add", "mult", "setLineSpacing", "(FF)V", "pad", "setCompoundDrawablePadding", "tint", "setCompoundDrawableTintList", "", "singleLine", "setSingleLine", "(Z)V", "alpha", "setAlpha", "(F)V", "", AddMoneyConstants.THIRD_PARTY_ERROR, "setError", "(Ljava/lang/CharSequence;)V", "Landroid/graphics/drawable/Drawable;", ItemViewHolderFactory.ITEM_VIEW_TYPE_ICON, "(Ljava/lang/CharSequence;Landroid/graphics/drawable/Drawable;)V", "setBackgroundColor", "foreground", "setForeground", "(Landroid/graphics/drawable/Drawable;)V", "setForegroundTintList", SFConstants.LEFT, SFConstants.TOP, SFConstants.RIGHT, "bottom", "setCompoundDrawables", "(Landroid/graphics/drawable/Drawable;Landroid/graphics/drawable/Drawable;Landroid/graphics/drawable/Drawable;Landroid/graphics/drawable/Drawable;)V", "setCompoundDrawablesWithIntrinsicBounds", "(IIII)V", "start", "end", "setCompoundDrawablesRelative", "setCompoundDrawablesRelativeWithIntrinsicBounds", "type", "setInputType", "isDisabled", "setDisabledStateForText", "njNibPNp", "I", "textAppearance", "vo5p9AUA", "normalBorderColor", "gmzPK", "errorBorderColor", "zYD7SXW6", "compoundDrawableTintColor", "xINpNt2d", "compoundDrawableDisabledTintColor", "fdmP9GD", "textColor", "vskcqLTQ", "Lkotlin/Lazy;", "getEditTextPadding", "()I", "editTextPadding", "pz7TsV", "Z", "enableKeyboardSuggestions", "dNE3s", "getEmphasis", "setEmphasis", "getEmphasis$annotations", "()V", "emphasis", "i2VlO", "getDisabled", "()Z", "setDisabled", "disabled", "design_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class PaytmTextInputEditTextV3 extends TextInputEditText {

    /* JADX INFO: renamed from: dNE3s, reason: from kotlin metadata */
    public int emphasis;

    /* JADX INFO: renamed from: fdmP9GD, reason: from kotlin metadata */
    public final int textColor;

    /* JADX INFO: renamed from: gmzPK, reason: from kotlin metadata */
    public final int errorBorderColor;

    /* JADX INFO: renamed from: i2VlO, reason: from kotlin metadata */
    public boolean disabled;

    /* JADX INFO: renamed from: njNibPNp, reason: from kotlin metadata */
    public final int textAppearance;

    /* JADX INFO: renamed from: pz7TsV, reason: from kotlin metadata */
    public boolean enableKeyboardSuggestions;

    /* JADX INFO: renamed from: vo5p9AUA, reason: from kotlin metadata */
    public final int normalBorderColor;

    /* JADX INFO: renamed from: vskcqLTQ, reason: from kotlin metadata */
    public final Lazy editTextPadding;

    /* JADX INFO: renamed from: xINpNt2d, reason: from kotlin metadata */
    public final int compoundDrawableDisabledTintColor;

    /* JADX INFO: renamed from: zYD7SXW6, reason: from kotlin metadata */
    public final int compoundDrawableTintColor;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public PaytmTextInputEditTextV3(Context context) {
        this(context, null, 2, 0 == true ? 1 : 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public static final int eLbhX59K(PaytmTextInputEditTextV3 paytmTextInputEditTextV3) {
        return N1vNRFSd.eszJ2B0a.zDWsfFRp(paytmTextInputEditTextV3, AAnYcst.editTextPadding);
    }

    private final int getEditTextPadding() {
        return ((Number) this.editTextPadding.getValue()).intValue();
    }

    public final boolean getDisabled() {
        return this.disabled;
    }

    public final int getEmphasis() {
        return this.emphasis;
    }

    public final int ivfTYNl(int color) {
        int i10 = this.errorBorderColor;
        return color == i10 ? i10 : this.normalBorderColor;
    }

    @Override // android.widget.TextView, android.view.View
    public void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
        super.onMeasure(widthMeasureSpec, heightMeasureSpec);
        if (getLayoutParams() != null) {
            setMinHeight(W7Cnq5.aXYSYCVY(this, LNd998w.textinput_edittext_height));
        }
    }

    @Override // android.view.View
    public void setBackgroundColor(int color) {
        super.setBackgroundColor(0);
    }

    @Override // android.widget.TextView
    public void setCompoundDrawablePadding(int pad) {
        super.setCompoundDrawablePadding(W7Cnq5.aXYSYCVY(this, LNd998w.textinput_edittext_drawable_padding));
    }

    @Override // android.widget.TextView
    public void setCompoundDrawableTintList(ColorStateList tint) {
        if (this.disabled) {
            super.setCompoundDrawableTintList(ColorStateList.valueOf(this.compoundDrawableDisabledTintColor));
        } else {
            super.setCompoundDrawableTintList(ColorStateList.valueOf(this.compoundDrawableTintColor));
        }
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

    public final void setDisabled(boolean z10) {
        this.disabled = z10;
    }

    public final void setDisabledStateForText(boolean isDisabled) {
        this.disabled = isDisabled;
        setTextColor(this.textColor);
        setCompoundDrawableTintList(null);
    }

    public final void setEmphasis(int i10) {
        this.emphasis = i10;
    }

    @Override // android.widget.TextView
    public void setError(CharSequence error) {
        super.setError(null);
        setHighlightColor(this.errorBorderColor);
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
        super.setHighlightColor(ivfTYNl(color));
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
        if (this.disabled) {
            super.setTextColor(XbU7b.eszJ2B0a.eLbhX59K(this, AAnYcst.textNeutralWeak));
        } else {
            super.setTextColor(this.textColor);
        }
    }

    @Override // android.widget.TextView
    public void setTextSize(int unit, float size) {
        super.setTextSize(0, this.emphasis == 0 ? getResources().getDimension(LNd998w.title_4_text_size) : getResources().getDimension(LNd998w.body_text_size));
    }

    @Override // android.widget.TextView
    public void setTypeface(Typeface tf2) {
        super.setTypeface(Typeface.create(FontDefaults.DEFAULT_FONT_FAMILY, 0));
    }

    public final void zDWsfFRp(AttributeSet attrs) {
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        int[] PaytmTextInputEditTextV3 = Bv3FS.PaytmTextInputEditTextV3;
        Intrinsics.checkNotNullExpressionValue(PaytmTextInputEditTextV3, "PaytmTextInputEditTextV3");
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attrs, PaytmTextInputEditTextV3, 0, 0);
        this.enableKeyboardSuggestions = typedArrayObtainStyledAttributes.getBoolean(Bv3FS.PaytmTextInputEditText_enableKeyboardSuggestions, false);
        this.emphasis = typedArrayObtainStyledAttributes.getInt(Bv3FS.PaytmTextInputEditTextV3_v3Emphasis, 0);
        this.disabled = typedArrayObtainStyledAttributes.getBoolean(Bv3FS.PaytmTextInputEditTextV3_v3EnabledState, false);
        typedArrayObtainStyledAttributes.recycle();
        Context context2 = getContext();
        Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
        TypedArray typedArrayObtainStyledAttributes2 = context2.obtainStyledAttributes(attrs, new int[]{R.attr.inputType}, 0, 0);
        setInputType(typedArrayObtainStyledAttributes2.getInt(0, 1));
        typedArrayObtainStyledAttributes2.recycle();
    }

    public /* synthetic */ PaytmTextInputEditTextV3(Context context, AttributeSet attributeSet, int i10, DefaultConstructorMarker defaultConstructorMarker) {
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

    @Override // androidx.appcompat.widget.AppCompatEditText, android.widget.TextView
    public void setTextAppearance(Context context, int resId) {
        super.setTextAppearance(context, this.textAppearance);
    }

    @Override // android.widget.TextView
    public void setTypeface(Typeface tf2, int style) {
        super.setTypeface(Typeface.create(FontDefaults.DEFAULT_FONT_FAMILY, 0), 0);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PaytmTextInputEditTextV3(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        int iOsx7Pl0E = N1vNRFSd.eszJ2B0a.osx7Pl0E(this, AAnYcst.paytmTextAppearanceTitle4);
        this.textAppearance = iOsx7Pl0E;
        XbU7b xbU7b = XbU7b.eszJ2B0a;
        this.normalBorderColor = xbU7b.eLbhX59K(this, AAnYcst.borderPrimaryStrong);
        this.errorBorderColor = xbU7b.eLbhX59K(this, AAnYcst.borderNegativeStrong);
        int iELbhX59K = xbU7b.eLbhX59K(this, AAnYcst.iconNeutralStrong);
        this.compoundDrawableTintColor = iELbhX59K;
        this.compoundDrawableDisabledTintColor = xbU7b.eLbhX59K(this, AAnYcst.iconNeutralWeak);
        int iELbhX59K2 = xbU7b.eLbhX59K(this, AAnYcst.textNeutralStrong);
        this.textColor = iELbhX59K2;
        this.editTextPadding = LazyKt.lazy(new Function0() { // from class: dd.O4Wup9pT
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Integer.valueOf(PaytmTextInputEditTextV3.eLbhX59K(this.njNibPNp));
            }
        });
        super.setAlpha(1.0f);
        zDWsfFRp(attributeSet);
        setSingleLine(true);
        setTextAppearance(iOsx7Pl0E);
        setTextColor(iELbhX59K2);
        setHighlightColor(0);
        setCompoundDrawablePadding(W7Cnq5.aXYSYCVY(this, LNd998w.textinput_edittext_drawable_padding));
        setCompoundDrawableTintList(ColorStateList.valueOf(iELbhX59K));
        super.setPadding(getEditTextPadding(), getEditTextPadding(), getEditTextPadding(), getEditTextPadding());
        setTextSize(0, 0.0f);
    }

    @Override // android.widget.TextView
    public void setError(CharSequence error, Drawable icon) {
        super.setError(null, null);
    }

    @Override // android.widget.TextView
    public void setTextColor(ColorStateList colors) {
        super.setTextColor(ColorStateList.valueOf(this.textColor));
    }

    public static /* synthetic */ void getEmphasis$annotations() {
    }

    @Override // android.view.View
    public void setAlpha(float alpha) {
    }

    @Override // android.widget.TextView
    public void setLineSpacing(float add, float mult) {
    }
}
