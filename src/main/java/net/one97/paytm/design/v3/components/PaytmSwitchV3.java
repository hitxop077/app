package net.one97.paytm.design.v3.components;

import Kc.AAnYcst;
import Kc.N1vNRFSd;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import com.google.android.material.switchmaterial.SwitchMaterial;
import fc6oya3h.RFQ3AA8;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\r\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u0001B'\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u000f\u001a\u00020\n2\u0006\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u0019\u0010\u0013\u001a\u00020\n2\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u0019\u0010\u0016\u001a\u00020\n2\b\u0010\u0015\u001a\u0004\u0018\u00010\u0011H\u0016¢\u0006\u0004\b\u0016\u0010\u0014J!\u0010\u0018\u001a\u00020\n2\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0017\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u0019\u0010\u001c\u001a\u00020\n2\b\u0010\u001b\u001a\u0004\u0018\u00010\u001aH\u0016¢\u0006\u0004\b\u001c\u0010\u001dJ\u0019\u0010\u001f\u001a\u00020\n2\b\u0010\u001e\u001a\u0004\u0018\u00010\u001aH\u0016¢\u0006\u0004\b\u001f\u0010\u001dJ\u000f\u0010 \u001a\u00020\nH\u0002¢\u0006\u0004\b \u0010\f¨\u0006!"}, d2 = {"Lnet/one97/paytm/design/v3/components/PaytmSwitchV3;", "Lcom/google/android/material/switchmaterial/SwitchMaterial;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "", "mTWLV", "()V", "", "showText", "setShowText", "(Z)V", "", "textOn", "setTextOn", "(Ljava/lang/CharSequence;)V", "textOff", "setTextOff", "resid", "setSwitchTextAppearance", "(Landroid/content/Context;I)V", "Landroid/graphics/drawable/Drawable;", "track", "setTrackDrawable", "(Landroid/graphics/drawable/Drawable;)V", "thumb", "setThumbDrawable", "rJCQt16", "design_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class PaytmSwitchV3 extends SwitchMaterial {
    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public PaytmSwitchV3(Context context) {
        this(context, null, 0, 6, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    private final void mTWLV() {
        super.setShowText(false);
        super.setTextOn("");
        super.setTextOff("");
        super.setSwitchTextAppearance(getContext(), 0);
    }

    public final void rJCQt16() {
        super.setTrackDrawable(RFQ3AA8.osx7Pl0E(getContext(), N1vNRFSd.paytm_switch_track_v3));
        super.setThumbDrawable(RFQ3AA8.osx7Pl0E(getContext(), N1vNRFSd.paytm_switch_thumb));
        mTWLV();
    }

    @Override // androidx.appcompat.widget.SwitchCompat
    public void setShowText(boolean showText) {
        super.setShowText(false);
    }

    @Override // androidx.appcompat.widget.SwitchCompat
    public void setSwitchTextAppearance(Context context, int resid) {
        super.setSwitchTextAppearance(context, 0);
    }

    @Override // androidx.appcompat.widget.SwitchCompat
    public void setTextOff(CharSequence textOff) {
        super.setTextOff("");
    }

    @Override // androidx.appcompat.widget.SwitchCompat
    public void setTextOn(CharSequence textOn) {
        super.setTextOn("");
    }

    @Override // androidx.appcompat.widget.SwitchCompat
    public void setThumbDrawable(Drawable thumb) {
        super.setThumbDrawable(RFQ3AA8.osx7Pl0E(getContext(), N1vNRFSd.paytm_switch_thumb));
    }

    @Override // androidx.appcompat.widget.SwitchCompat
    public void setTrackDrawable(Drawable track) {
        super.setTrackDrawable(RFQ3AA8.osx7Pl0E(getContext(), N1vNRFSd.paytm_switch_track_v3));
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public PaytmSwitchV3(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public /* synthetic */ PaytmSwitchV3(Context context, AttributeSet attributeSet, int i10, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i11 & 2) != 0 ? null : attributeSet, (i11 & 4) != 0 ? AAnYcst.switchStyle : i10);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PaytmSwitchV3(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        Intrinsics.checkNotNullParameter(context, "context");
        setUseMaterialThemeColors(false);
        rJCQt16();
    }
}
