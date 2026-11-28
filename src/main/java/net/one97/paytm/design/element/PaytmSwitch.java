package net.one97.paytm.design.element;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.widget.TextView;
import com.google.android.material.switchmaterial.SwitchMaterial;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.storefront.utils.SFConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
@Metadata(d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0010\u0007\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0014\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\r\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B'\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\r\u001a\u00020\nH\u0002¢\u0006\u0004\b\r\u0010\fJ\u0017\u0010\u0010\u001a\u00020\n2\u0006\u0010\u000f\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u0017\u0010\u0013\u001a\u00020\n2\u0006\u0010\u0012\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u001f\u0010\u0013\u001a\u00020\n2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0012\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0013\u0010\u0015J\u0017\u0010\u0018\u001a\u00020\n2\u0006\u0010\u0017\u001a\u00020\u0016H\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u001f\u0010\u001c\u001a\u00020\n2\u0006\u0010\u001a\u001a\u00020\u00162\u0006\u0010\u001b\u001a\u00020\u0016H\u0016¢\u0006\u0004\b\u001c\u0010\u001dJ\u0019\u0010 \u001a\u00020\n2\b\u0010\u001f\u001a\u0004\u0018\u00010\u001eH\u0016¢\u0006\u0004\b \u0010!J!\u0010 \u001a\u00020\n2\b\u0010\u001f\u001a\u0004\u0018\u00010\u001e2\u0006\u0010\"\u001a\u00020\u0006H\u0016¢\u0006\u0004\b \u0010#J\u0017\u0010%\u001a\u00020\n2\u0006\u0010$\u001a\u00020\u0016H\u0016¢\u0006\u0004\b%\u0010\u0019J\u001f\u0010%\u001a\u00020\n2\u0006\u0010&\u001a\u00020\u00062\u0006\u0010$\u001a\u00020\u0016H\u0016¢\u0006\u0004\b%\u0010'J\u0017\u0010)\u001a\u00020\n2\u0006\u0010(\u001a\u00020\u0006H\u0016¢\u0006\u0004\b)\u0010\u0014J\u0019\u0010,\u001a\u00020\n2\b\u0010+\u001a\u0004\u0018\u00010*H\u0016¢\u0006\u0004\b,\u0010-J\u0019\u0010.\u001a\u00020\n2\b\u0010+\u001a\u0004\u0018\u00010*H\u0016¢\u0006\u0004\b.\u0010-J\u0017\u0010/\u001a\u00020\n2\u0006\u0010\u0012\u001a\u00020\u0006H\u0016¢\u0006\u0004\b/\u0010\u0014J7\u00104\u001a\u00020\n2\b\u00100\u001a\u0004\u0018\u00010*2\b\u00101\u001a\u0004\u0018\u00010*2\b\u00102\u001a\u0004\u0018\u00010*2\b\u00103\u001a\u0004\u0018\u00010*H\u0016¢\u0006\u0004\b4\u00105J\u0017\u00107\u001a\u00020\n2\u0006\u00106\u001a\u00020\u0006H\u0016¢\u0006\u0004\b7\u0010\u0014J\u0017\u00108\u001a\u00020\n2\u0006\u0010\u0012\u001a\u00020\u0006H\u0016¢\u0006\u0004\b8\u0010\u0014J\u0019\u00108\u001a\u00020\n2\b\u00109\u001a\u0004\u0018\u00010*H\u0016¢\u0006\u0004\b8\u0010-J\u0017\u0010;\u001a\u00020\n2\u0006\u0010:\u001a\u00020\u000eH\u0016¢\u0006\u0004\b;\u0010\u0011J\u0019\u0010=\u001a\u00020\n2\b\u0010<\u001a\u0004\u0018\u00010*H\u0016¢\u0006\u0004\b=\u0010-J\u0017\u0010>\u001a\u00020\n2\u0006\u0010\u0012\u001a\u00020\u0006H\u0016¢\u0006\u0004\b>\u0010\u0014J\u0019\u0010A\u001a\u00020\n2\b\u0010@\u001a\u0004\u0018\u00010?H\u0016¢\u0006\u0004\bA\u0010BJ\u0019\u0010D\u001a\u00020\n2\b\u0010C\u001a\u0004\u0018\u00010*H\u0016¢\u0006\u0004\bD\u0010-J\u0017\u0010E\u001a\u00020\n2\u0006\u0010\u0012\u001a\u00020\u0006H\u0016¢\u0006\u0004\bE\u0010\u0014J\u0019\u0010F\u001a\u00020\n2\b\u0010@\u001a\u0004\u0018\u00010?H\u0016¢\u0006\u0004\bF\u0010BJ\u0017\u0010H\u001a\u00020\n2\u0006\u0010G\u001a\u00020\u0006H\u0016¢\u0006\u0004\bH\u0010\u0014J\u0019\u0010K\u001a\u00020\n2\b\u0010J\u001a\u0004\u0018\u00010IH\u0016¢\u0006\u0004\bK\u0010LJ\u0019\u0010N\u001a\u00020\n2\b\u0010M\u001a\u0004\u0018\u00010IH\u0016¢\u0006\u0004\bN\u0010LJ#\u0010R\u001a\u00020\n2\b\u0010O\u001a\u0004\u0018\u00010I2\b\u0010Q\u001a\u0004\u0018\u00010PH\u0016¢\u0006\u0004\bR\u0010S¨\u0006T"}, d2 = {"Lnet/one97/paytm/design/element/PaytmSwitch;", "Lcom/google/android/material/switchmaterial/SwitchMaterial;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "", "rJCQt16", "()V", "mTWLV", "", "showText", "setShowText", "(Z)V", "resId", "setTextAppearance", "(I)V", "(Landroid/content/Context;I)V", "", "letterSpacing", "setLetterSpacing", "(F)V", "add", "mult", "setLineSpacing", "(FF)V", "Landroid/graphics/Typeface;", "tf", "setTypeface", "(Landroid/graphics/Typeface;)V", "style", "(Landroid/graphics/Typeface;I)V", "size", "setTextSize", Ac.RFQ3AA8.GTM_EVENT_UNIT_LABEL, "(IF)V", "color", "setBackgroundColor", "Landroid/graphics/drawable/Drawable;", "background", "setBackground", "(Landroid/graphics/drawable/Drawable;)V", "setBackgroundDrawable", "setBackgroundResource", SFConstants.LEFT, SFConstants.TOP, SFConstants.RIGHT, "bottom", "setCompoundDrawables", "(Landroid/graphics/drawable/Drawable;Landroid/graphics/drawable/Drawable;Landroid/graphics/drawable/Drawable;Landroid/graphics/drawable/Drawable;)V", "pad", "setCompoundDrawablePadding", "setButtonDrawable", "buttonDrawable", "splitTrack", "setSplitTrack", "thumb", "setThumbDrawable", "setThumbResource", "Landroid/content/res/ColorStateList;", "tint", "setThumbTintList", "(Landroid/content/res/ColorStateList;)V", "track", "setTrackDrawable", "setTrackResource", "setTrackTintList", "pixels", "setSwitchMinWidth", "", "textOn", "setTextOn", "(Ljava/lang/CharSequence;)V", "textOff", "setTextOff", "text", "Landroid/widget/TextView$BufferType;", "type", "setText", "(Ljava/lang/CharSequence;Landroid/widget/TextView$BufferType;)V", "design_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class PaytmSwitch extends SwitchMaterial {
    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public PaytmSwitch(Context context) {
        this(context, null, 0, 6, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public final void mTWLV() {
        super.setShowText(false);
        super.setTextOn(null);
        super.setTextOff(null);
        super.setText((CharSequence) null);
        super.setTextSize(0, 0.0f);
    }

    public final void rJCQt16() {
        super.setTrackDrawable(fc6oya3h.RFQ3AA8.osx7Pl0E(getContext(), Kc.N1vNRFSd.paytm_switch_track));
        super.setThumbDrawable(fc6oya3h.RFQ3AA8.osx7Pl0E(getContext(), Kc.N1vNRFSd.paytm_switch_thumb));
        mTWLV();
    }

    @Override // androidx.appcompat.widget.SwitchCompat
    public void setShowText(boolean showText) {
        super.setShowText(false);
    }

    @Override // android.widget.TextView
    public void setText(CharSequence text, TextView.BufferType type) {
        super.setText((CharSequence) null, (TextView.BufferType) null);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public PaytmSwitch(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    @Override // android.widget.CompoundButton
    public void setButtonDrawable(Drawable buttonDrawable) {
    }

    @Override // android.widget.TextView
    public void setTextAppearance(Context context, int resId) {
        Intrinsics.checkNotNullParameter(context, "context");
    }

    @Override // android.widget.TextView
    public void setTextSize(int unit, float size) {
    }

    @Override // android.widget.TextView
    public void setTypeface(Typeface tf2, int style) {
    }

    public /* synthetic */ PaytmSwitch(Context context, AttributeSet attributeSet, int i10, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i11 & 2) != 0 ? null : attributeSet, (i11 & 4) != 0 ? Kc.AAnYcst.switchStyle : i10);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PaytmSwitch(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        Intrinsics.checkNotNullParameter(context, "context");
        setUseMaterialThemeColors(false);
        rJCQt16();
    }

    @Override // android.view.View
    public void setBackground(Drawable background) {
    }

    @Override // android.view.View
    public void setBackgroundColor(int color) {
    }

    @Override // android.view.View
    public void setBackgroundDrawable(Drawable background) {
    }

    @Override // android.view.View
    public void setBackgroundResource(int resId) {
    }

    @Override // android.widget.CompoundButton
    public void setButtonDrawable(int resId) {
    }

    @Override // android.widget.TextView
    public void setCompoundDrawablePadding(int pad) {
    }

    @Override // android.widget.TextView
    public void setLetterSpacing(float letterSpacing) {
    }

    @Override // androidx.appcompat.widget.SwitchCompat
    public void setSplitTrack(boolean splitTrack) {
    }

    @Override // androidx.appcompat.widget.SwitchCompat
    public void setSwitchMinWidth(int pixels) {
    }

    @Override // android.widget.TextView
    public void setTextAppearance(int resId) {
    }

    @Override // androidx.appcompat.widget.SwitchCompat
    public void setTextOff(CharSequence textOff) {
    }

    @Override // androidx.appcompat.widget.SwitchCompat
    public void setTextOn(CharSequence textOn) {
    }

    @Override // android.widget.TextView
    public void setTextSize(float size) {
    }

    @Override // androidx.appcompat.widget.SwitchCompat
    public void setThumbDrawable(Drawable thumb) {
    }

    @Override // androidx.appcompat.widget.SwitchCompat
    public void setThumbResource(int resId) {
    }

    @Override // androidx.appcompat.widget.SwitchCompat
    public void setThumbTintList(ColorStateList tint) {
    }

    @Override // androidx.appcompat.widget.SwitchCompat
    public void setTrackDrawable(Drawable track) {
    }

    @Override // androidx.appcompat.widget.SwitchCompat
    public void setTrackResource(int resId) {
    }

    @Override // androidx.appcompat.widget.SwitchCompat
    public void setTrackTintList(ColorStateList tint) {
    }

    @Override // android.widget.TextView
    public void setTypeface(Typeface tf2) {
    }

    @Override // android.widget.TextView
    public void setLineSpacing(float add, float mult) {
    }

    @Override // android.widget.TextView
    public void setCompoundDrawables(Drawable left, Drawable top, Drawable right, Drawable bottom) {
    }
}
