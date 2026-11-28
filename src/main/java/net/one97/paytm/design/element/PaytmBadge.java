package net.one97.paytm.design.element;

import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.util.AttributeSet;
import android.widget.TextView;
import com.google.android.material.textview.MaterialTextView;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt;
import kotlin.text.StringsKt;
import net.one97.storefront.utils.SFConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
@Metadata(d1 = {"\u0000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\r\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0010\u0007\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0002\b\u001b\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\u0011\b\u0007\u0018\u00002\u00020\u0001B1\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006\u0012\b\b\u0002\u0010\b\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nJ\u001f\u0010\u000e\u001a\u00020\r2\u0006\u0010\u000b\u001a\u00020\u00062\u0006\u0010\f\u001a\u00020\u0006H\u0014¢\u0006\u0004\b\u000e\u0010\u000fJ#\u0010\u0014\u001a\u00020\r2\b\u0010\u0011\u001a\u0004\u0018\u00010\u00102\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012H\u0016¢\u0006\u0004\b\u0014\u0010\u0015J%\u0010\u0019\u001a\u00020\r2\u0006\u0010\u0003\u001a\u00020\u00062\u0006\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0018\u001a\u00020\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ\r\u0010\u001b\u001a\u00020\u0006¢\u0006\u0004\b\u001b\u0010\u001cJ\r\u0010\u001d\u001a\u00020\u0016¢\u0006\u0004\b\u001d\u0010\u001eJ\r\u0010\u001f\u001a\u00020\u0016¢\u0006\u0004\b\u001f\u0010\u001eJ\u0017\u0010!\u001a\u00020\r2\u0006\u0010 \u001a\u00020\u0016H\u0016¢\u0006\u0004\b!\u0010\"J\u0019\u0010%\u001a\u00020\r2\b\u0010$\u001a\u0004\u0018\u00010#H\u0016¢\u0006\u0004\b%\u0010&J!\u0010%\u001a\u00020\r2\b\u0010$\u001a\u0004\u0018\u00010#2\u0006\u0010'\u001a\u00020\u0006H\u0016¢\u0006\u0004\b%\u0010(J\u0017\u0010*\u001a\u00020\r2\u0006\u0010)\u001a\u00020\u0016H\u0016¢\u0006\u0004\b*\u0010\"J\u0017\u0010,\u001a\u00020\r2\u0006\u0010+\u001a\u00020\u0006H\u0016¢\u0006\u0004\b,\u0010-J\u0017\u0010/\u001a\u00020\r2\u0006\u0010.\u001a\u00020\u0006H\u0016¢\u0006\u0004\b/\u0010-J\u0017\u00101\u001a\u00020\r2\u0006\u00100\u001a\u00020\u0006H\u0016¢\u0006\u0004\b1\u0010-J\u001f\u00105\u001a\u00020\r2\u0006\u00102\u001a\u00020\u00062\u0006\u00104\u001a\u000203H\u0016¢\u0006\u0004\b5\u00106J\u001f\u00108\u001a\u00020\r2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u00107\u001a\u00020\u0006H\u0016¢\u0006\u0004\b8\u00109J\u0017\u0010;\u001a\u00020\r2\u0006\u0010:\u001a\u00020\u0006H\u0016¢\u0006\u0004\b;\u0010-J/\u0010@\u001a\u00020\r2\u0006\u0010<\u001a\u00020\u00062\u0006\u0010=\u001a\u00020\u00062\u0006\u0010>\u001a\u00020\u00062\u0006\u0010?\u001a\u00020\u0006H\u0016¢\u0006\u0004\b@\u0010AJ/\u0010D\u001a\u00020\r2\u0006\u0010B\u001a\u00020\u00062\u0006\u0010=\u001a\u00020\u00062\u0006\u0010C\u001a\u00020\u00062\u0006\u0010?\u001a\u00020\u0006H\u0016¢\u0006\u0004\bD\u0010AJ7\u0010F\u001a\u00020\r2\b\u0010<\u001a\u0004\u0018\u00010E2\b\u0010=\u001a\u0004\u0018\u00010E2\b\u0010>\u001a\u0004\u0018\u00010E2\b\u0010?\u001a\u0004\u0018\u00010EH\u0016¢\u0006\u0004\bF\u0010GJ\u0017\u0010I\u001a\u00020\r2\u0006\u0010H\u001a\u00020\u0006H\u0016¢\u0006\u0004\bI\u0010-J\u0017\u0010J\u001a\u00020\r2\u0006\u00107\u001a\u00020\u0006H\u0016¢\u0006\u0004\bJ\u0010-J\u0019\u0010L\u001a\u00020\r2\b\u0010K\u001a\u0004\u0018\u00010EH\u0016¢\u0006\u0004\bL\u0010MJ\u0019\u0010N\u001a\u00020\r2\b\u0010K\u001a\u0004\u0018\u00010EH\u0016¢\u0006\u0004\bN\u0010MJ\u0017\u0010P\u001a\u00020\r2\u0006\u0010O\u001a\u00020\u0006H\u0016¢\u0006\u0004\bP\u0010-J\u0017\u0010Q\u001a\u00020\r2\u0006\u0010O\u001a\u00020\u0006H\u0016¢\u0006\u0004\bQ\u0010-J\u0017\u0010S\u001a\u00020\r2\u0006\u0010R\u001a\u00020\u0006H\u0016¢\u0006\u0004\bS\u0010-J\u0017\u0010U\u001a\u00020\r2\u0006\u0010T\u001a\u00020\u0006H\u0016¢\u0006\u0004\bU\u0010-J\u0017\u0010W\u001a\u00020\r2\u0006\u0010V\u001a\u00020\u0006H\u0016¢\u0006\u0004\bW\u0010-J\u0017\u0010Y\u001a\u00020\r2\u0006\u0010X\u001a\u00020\u0006H\u0016¢\u0006\u0004\bY\u0010-J\u0017\u0010Z\u001a\u00020\r2\u0006\u0010R\u001a\u00020\u0006H\u0016¢\u0006\u0004\bZ\u0010-J\u0017\u0010[\u001a\u00020\r2\u0006\u0010T\u001a\u00020\u0006H\u0016¢\u0006\u0004\b[\u0010-J\u0017\u0010]\u001a\u00020\r2\u0006\u0010\\\u001a\u00020\u0006H\u0016¢\u0006\u0004\b]\u0010-J\u0017\u0010^\u001a\u00020\r2\u0006\u0010X\u001a\u00020\u0006H\u0016¢\u0006\u0004\b^\u0010-J\u0017\u0010`\u001a\u00020\r2\u0006\u0010_\u001a\u00020\u0006H\u0016¢\u0006\u0004\b`\u0010-J\u0019\u0010c\u001a\u00020\r2\b\u0010b\u001a\u0004\u0018\u00010aH\u0016¢\u0006\u0004\bc\u0010dJ\u000f\u0010e\u001a\u00020\rH\u0002¢\u0006\u0004\be\u0010fJ\u000f\u0010g\u001a\u00020\rH\u0002¢\u0006\u0004\bg\u0010fJ\u000f\u0010h\u001a\u00020\rH\u0002¢\u0006\u0004\bh\u0010fJ\u000f\u0010j\u001a\u00020iH\u0002¢\u0006\u0004\bj\u0010kJ\u000f\u0010l\u001a\u00020\rH\u0002¢\u0006\u0004\bl\u0010fR\u001c\u0010p\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\f\n\u0004\bm\u0010n\u0012\u0004\bo\u0010fR\u0016\u0010s\u001a\u00020\u00168\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bq\u0010rR\u0016\u0010u\u001a\u00020\u00168\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bt\u0010rR\u0016\u0010w\u001a\u00020\u00168\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bv\u0010rR\u0014\u0010y\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bx\u0010n¨\u0006z"}, d2 = {"Lnet/one97/paytm/design/element/PaytmBadge;", "Lcom/google/android/material/textview/MaterialTextView;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "defStyleRes", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;II)V", "widthMeasureSpec", "heightMeasureSpec", "", "onMeasure", "(II)V", "", "text", "Landroid/widget/TextView$BufferType;", "type", "setText", "(Ljava/lang/CharSequence;Landroid/widget/TextView$BufferType;)V", "", "isMuted", "isCount", "setBadgeStyle", "(IZZ)V", "getBadgeContext", "()I", "getBadgeIsMuted", "()Z", "getBadgeIsCount", "singleLine", "setSingleLine", "(Z)V", "Landroid/graphics/Typeface;", "tf", "setTypeface", "(Landroid/graphics/Typeface;)V", "style", "(Landroid/graphics/Typeface;I)V", "allCaps", "setAllCaps", "lines", "setLines", "(I)V", "minLines", "setMinLines", "maxLines", "setMaxLines", Ac.RFQ3AA8.GTM_EVENT_UNIT_LABEL, "", "size", "setTextSize", "(IF)V", "resId", "setTextAppearance", "(Landroid/content/Context;I)V", "gravity", "setGravity", SFConstants.LEFT, SFConstants.TOP, SFConstants.RIGHT, "bottom", "setPadding", "(IIII)V", "start", "end", "setPaddingRelative", "Landroid/graphics/drawable/Drawable;", "setCompoundDrawables", "(Landroid/graphics/drawable/Drawable;Landroid/graphics/drawable/Drawable;Landroid/graphics/drawable/Drawable;Landroid/graphics/drawable/Drawable;)V", "pad", "setCompoundDrawablePadding", "setBackgroundResource", "background", "setBackgroundDrawable", "(Landroid/graphics/drawable/Drawable;)V", "setBackground", "color", "setBackgroundColor", "setTextColor", "pixels", "setWidth", "minPixels", "setMinWidth", "minWidth", "setMinimumWidth", "maxPixels", "setMaxWidth", "setHeight", "setMinHeight", "minHeight", "setMinimumHeight", "setMaxHeight", "lineHeight", "setLineHeight", "Landroid/content/res/ColorStateList;", "tint", "setBackgroundTintList", "(Landroid/content/res/ColorStateList;)V", "uYRSwDm", "()V", "mTWLV", "uTIfLNK0", "", "getProcessedText", "()Ljava/lang/String;", "yxejkub", "njNibPNp", "I", "getBadgeContext$annotations", "badgeContext", "vo5p9AUA", "Z", "badgeIsMuted", "gmzPK", "badgeIsCount", "zYD7SXW6", "isBadgeUIUpdated", "xINpNt2d", "textAppearanceCaption", "design_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class PaytmBadge extends MaterialTextView {

    /* JADX INFO: renamed from: gmzPK, reason: from kotlin metadata */
    public boolean badgeIsCount;

    /* JADX INFO: renamed from: njNibPNp, reason: from kotlin metadata */
    public int badgeContext;

    /* JADX INFO: renamed from: vo5p9AUA, reason: from kotlin metadata */
    public boolean badgeIsMuted;

    /* JADX INFO: renamed from: xINpNt2d, reason: from kotlin metadata */
    public final int textAppearanceCaption;

    /* JADX INFO: renamed from: zYD7SXW6, reason: from kotlin metadata */
    public boolean isBadgeUIUpdated;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public PaytmBadge(Context context) {
        this(context, null, 0, 0, 14, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    private final String getProcessedText() {
        String string;
        if (this.badgeIsCount) {
            CharSequence text = getText();
            Intrinsics.checkNotNullExpressionValue(text, "getText(...)");
            if (text.length() > 0) {
                CharSequence text2 = getText();
                Intrinsics.checkNotNullExpressionValue(text2, "getText(...)");
                if (Intrinsics.areEqual(String.valueOf(StringsKt.last(text2)), ku.XbU7b.ANY_NON_NULL_MARKER)) {
                    CharSequence text3 = getText();
                    Intrinsics.checkNotNullExpressionValue(text3, "getText(...)");
                    CharSequence text4 = getText();
                    Intrinsics.checkNotNullExpressionValue(text4, "getText(...)");
                    string = text3.subSequence(0, StringsKt.getLastIndex(text4)).toString();
                } else {
                    string = getText().toString();
                }
                try {
                    return Integer.parseInt(string) > 99 ? "99+" : getText().toString();
                } catch (NumberFormatException unused) {
                    return getText().toString();
                }
            }
        }
        return getText().toString();
    }

    public final int getBadgeContext() {
        return this.badgeContext;
    }

    public final boolean getBadgeIsCount() {
        return this.badgeIsCount;
    }

    public final boolean getBadgeIsMuted() {
        return this.badgeIsMuted;
    }

    public final void mTWLV() {
        Yc.RFQ3AA8 rfq3aa8 = Yc.RFQ3AA8.eszJ2B0a;
    }

    @Override // androidx.appcompat.widget.AppCompatTextView, android.widget.TextView, android.view.View
    public void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
        super.onMeasure(widthMeasureSpec, heightMeasureSpec);
        yxejkub();
    }

    @Override // androidx.appcompat.widget.AppCompatTextView, android.widget.TextView
    public void setAllCaps(boolean allCaps) {
        super.setAllCaps(false);
    }

    @Override // android.view.View
    public void setBackgroundTintList(ColorStateList tint) {
        super.setBackgroundTintList(null);
    }

    public final void setBadgeStyle(int context, boolean isMuted, boolean isCount) {
        this.badgeContext = context;
        this.badgeIsMuted = isMuted;
        this.badgeIsCount = isCount;
        uYRSwDm();
    }

    @Override // android.widget.TextView
    public void setGravity(int gravity) {
        super.setGravity(17);
    }

    @Override // android.widget.TextView
    public void setLines(int lines) {
        super.setLines(1);
    }

    @Override // android.widget.TextView
    public void setMaxLines(int maxLines) {
        super.setMaxLines(1);
    }

    @Override // android.widget.TextView
    public void setMinLines(int minLines) {
        super.setMinLines(1);
    }

    @Override // android.widget.TextView
    public void setSingleLine(boolean singleLine) {
        super.setSingleLine(true);
    }

    @Override // android.widget.TextView
    public void setText(CharSequence text, TextView.BufferType type) {
        super.setText(text, type);
        if (this.isBadgeUIUpdated) {
            return;
        }
        uYRSwDm();
    }

    @Override // com.google.android.material.textview.MaterialTextView, androidx.appcompat.widget.AppCompatTextView, android.widget.TextView
    public void setTextAppearance(Context context, int resId) {
        Intrinsics.checkNotNullParameter(context, "context");
        super.setTextAppearance(context, this.textAppearanceCaption);
    }

    @Override // androidx.appcompat.widget.AppCompatTextView, android.widget.TextView
    public void setTextSize(int unit, float size) {
        super.setTextSize(2, 10.0f);
    }

    @Override // android.widget.TextView
    public void setTypeface(Typeface tf2) {
        super.setTypeface(Typeface.SANS_SERIF);
    }

    public final void uTIfLNK0() {
        int i10;
        int i11;
        int i12;
        int i13;
        this.isBadgeUIUpdated = true;
        int i14 = this.badgeContext;
        if (i14 != 0) {
            if (i14 != 1) {
                if (i14 != 2) {
                    if (i14 != 3) {
                        if (this.badgeIsCount) {
                            i12 = Kc.AAnYcst.backgroundPrimaryStrong;
                            i13 = Kc.AAnYcst.textUniversalStrong;
                        } else {
                            boolean z10 = this.badgeIsMuted;
                            i10 = z10 ? Kc.AAnYcst.backgroundPrimaryWeak : Kc.AAnYcst.backgroundPrimaryStrong;
                            i11 = z10 ? Kc.AAnYcst.textPrimaryStrong : Kc.AAnYcst.textUniversalStrong;
                            int i15 = i10;
                            i13 = i11;
                            i12 = i15;
                        }
                    } else if (this.badgeIsCount) {
                        i12 = Kc.AAnYcst.backgroundPositiveStrong;
                        i13 = Kc.AAnYcst.textUniversalStrong;
                    } else {
                        boolean z11 = this.badgeIsMuted;
                        i10 = z11 ? Kc.AAnYcst.backgroundPositiveWeak : Kc.AAnYcst.backgroundPositiveStrong;
                        i11 = z11 ? Kc.AAnYcst.textPositiveStrong : Kc.AAnYcst.textUniversalStrong;
                        int i16 = i10;
                        i13 = i11;
                        i12 = i16;
                    }
                } else if (this.badgeIsCount) {
                    i12 = Kc.AAnYcst.backgroundNoticeStrong;
                    i13 = Kc.AAnYcst.textUniversalStrong;
                } else {
                    boolean z12 = this.badgeIsMuted;
                    i10 = z12 ? Kc.AAnYcst.backgroundNoticeWeak : Kc.AAnYcst.backgroundNoticeStrong;
                    i11 = z12 ? Kc.AAnYcst.textNoticeStrong : Kc.AAnYcst.textUniversalStrong;
                    int i17 = i10;
                    i13 = i11;
                    i12 = i17;
                }
            } else if (this.badgeIsCount) {
                i12 = Kc.AAnYcst.backgroundNegativeStrong;
                i13 = Kc.AAnYcst.textUniversalStrong;
            } else {
                boolean z13 = this.badgeIsMuted;
                i10 = z13 ? Kc.AAnYcst.backgroundNegativeWeak : Kc.AAnYcst.backgroundNegativeStrong;
                i11 = z13 ? Kc.AAnYcst.textNegativeStrong : Kc.AAnYcst.textUniversalStrong;
                int i18 = i10;
                i13 = i11;
                i12 = i18;
            }
        } else if (this.badgeIsCount) {
            i12 = Kc.AAnYcst.backgroundPrimaryStrong;
            i13 = Kc.AAnYcst.textUniversalStrong;
        } else {
            boolean z14 = this.badgeIsMuted;
            i10 = z14 ? Kc.AAnYcst.backgroundPrimaryWeak : Kc.AAnYcst.backgroundPrimaryStrong;
            i11 = z14 ? Kc.AAnYcst.textPrimaryStrong : Kc.AAnYcst.textUniversalStrong;
            int i19 = i10;
            i13 = i11;
            i12 = i19;
        }
        Drawable drawableOsx7Pl0E = fc6oya3h.RFQ3AA8.osx7Pl0E(getContext(), this.badgeIsCount ? Kc.N1vNRFSd.badge_count_background : Kc.N1vNRFSd.badge_background);
        if (drawableOsx7Pl0E == null) {
            return;
        }
        Drawable drawableMutate = drawableOsx7Pl0E.mutate();
        Intrinsics.checkNotNull(drawableMutate, "null cannot be cast to non-null type android.graphics.drawable.GradientDrawable");
        GradientDrawable gradientDrawable = (GradientDrawable) drawableMutate;
        Yc.XbU7b xbU7b = Yc.XbU7b.eszJ2B0a;
        gradientDrawable.setColor(xbU7b.eLbhX59K(this, i12));
        super.setBackgroundDrawable(gradientDrawable);
        super.setTextColor(xbU7b.eLbhX59K(this, i13));
        setText(getProcessedText());
        setLines(1);
        invalidate();
        this.isBadgeUIUpdated = false;
    }

    public final void uYRSwDm() {
        mTWLV();
        uTIfLNK0();
        yxejkub();
    }

    public final void yxejkub() {
        if (getLayoutParams() != null) {
            if (!this.badgeIsCount) {
                getLayoutParams().width = -2;
                getLayoutParams().height = -2;
                int iRoundToInt = MathKt.roundToInt(getResources().getDimension(Kc.LNd998w.dimen_08));
                super.setPadding(iRoundToInt, 0, iRoundToInt, 0);
                return;
            }
            int iRoundToInt2 = MathKt.roundToInt(getResources().getDimension(Kc.LNd998w.dimen_20));
            super.setPadding(0, 0, 0, 0);
            int iMax = Math.max(getMeasuredWidth(), getMeasuredHeight());
            if (iMax < iRoundToInt2) {
                setMeasuredDimension(iRoundToInt2, iRoundToInt2);
            } else {
                setMeasuredDimension(iMax, iMax);
            }
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public PaytmBadge(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 0, 12, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    @Override // androidx.appcompat.widget.AppCompatTextView, android.widget.TextView
    public void setTypeface(Typeface tf2, int style) {
        super.setTypeface(Typeface.SANS_SERIF, 0);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public PaytmBadge(Context context, AttributeSet attributeSet, int i10) {
        this(context, attributeSet, i10, 0, 8, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public /* synthetic */ PaytmBadge(Context context, AttributeSet attributeSet, int i10, int i11, int i12, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i12 & 2) != 0 ? null : attributeSet, (i12 & 4) != 0 ? R.attr.textViewStyle : i10, (i12 & 8) != 0 ? Kc.Lx1jI.Caption : i11);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PaytmBadge(Context context, AttributeSet attributeSet, int i10, int i11) {
        super(context, attributeSet, i10, i11);
        Intrinsics.checkNotNullParameter(context, "context");
        int iOsx7Pl0E = Yc.N1vNRFSd.eszJ2B0a.osx7Pl0E(this, Kc.AAnYcst.paytmTextAppearanceCaptionRegular);
        this.textAppearanceCaption = iOsx7Pl0E;
        if (attributeSet != null) {
            setTextAppearance(context, iOsx7Pl0E);
            setGravity(17);
        }
        int[] PaytmBadge = Kc.Bv3FS.PaytmBadge;
        Intrinsics.checkNotNullExpressionValue(PaytmBadge, "PaytmBadge");
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, PaytmBadge, 0, 0);
        String string = typedArrayObtainStyledAttributes.getString(Kc.Bv3FS.PaytmBadge_context);
        this.badgeContext = string != null ? Integer.parseInt(string) : 0;
        this.badgeIsMuted = typedArrayObtainStyledAttributes.getBoolean(Kc.Bv3FS.PaytmBadge_isMuted, false);
        this.badgeIsCount = typedArrayObtainStyledAttributes.getBoolean(Kc.Bv3FS.PaytmBadge_isCount, false);
        uYRSwDm();
        typedArrayObtainStyledAttributes.recycle();
        setLines(1);
        setSingleLine();
        setBackgroundTintList(null);
    }

    private static /* synthetic */ void getBadgeContext$annotations() {
    }

    @Override // android.view.View
    public void setBackground(Drawable background) {
    }

    @Override // android.view.View
    public void setBackgroundColor(int color) {
    }

    @Override // androidx.appcompat.widget.AppCompatTextView, android.view.View
    public void setBackgroundDrawable(Drawable background) {
    }

    @Override // androidx.appcompat.widget.AppCompatTextView, android.view.View
    public void setBackgroundResource(int resId) {
    }

    @Override // android.widget.TextView
    public void setCompoundDrawablePadding(int pad) {
    }

    @Override // android.widget.TextView
    public void setHeight(int pixels) {
    }

    @Override // androidx.appcompat.widget.AppCompatTextView, android.widget.TextView
    public void setLineHeight(int lineHeight) {
    }

    @Override // android.widget.TextView
    public void setMaxHeight(int maxPixels) {
    }

    @Override // android.widget.TextView
    public void setMaxWidth(int maxPixels) {
    }

    @Override // android.widget.TextView
    public void setMinHeight(int minPixels) {
    }

    @Override // android.widget.TextView
    public void setMinWidth(int minPixels) {
    }

    @Override // android.view.View
    public void setMinimumHeight(int minHeight) {
    }

    @Override // android.view.View
    public void setMinimumWidth(int minWidth) {
    }

    @Override // android.widget.TextView
    public void setTextColor(int color) {
    }

    @Override // android.widget.TextView
    public void setWidth(int pixels) {
    }

    @Override // androidx.appcompat.widget.AppCompatTextView, android.widget.TextView
    public void setCompoundDrawables(Drawable left, Drawable top, Drawable right, Drawable bottom) {
    }

    @Override // android.widget.TextView, android.view.View
    public void setPadding(int left, int top, int right, int bottom) {
    }

    @Override // android.widget.TextView, android.view.View
    public void setPaddingRelative(int start, int top, int end, int bottom) {
    }
}
