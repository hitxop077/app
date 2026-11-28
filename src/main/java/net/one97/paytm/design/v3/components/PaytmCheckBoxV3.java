package net.one97.paytm.design.v3.components;

import Ac.RFQ3AA8;
import Kc.AAnYcst;
import Kc.Bv3FS;
import Kc.LNd998w;
import Kc.N1vNRFSd;
import Pc.W7Cnq5;
import Yc.XbU7b;
import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.InsetDrawable;
import android.util.AttributeSet;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.LinearLayout;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.view.B7egvu;
import com.google.android.material.checkbox.MaterialCheckBox;
import com.paytm.sprint.sdk.sdui.theme.FontDefaults;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt;
import net.one97.storefront.utils.SFConstants;
import z6zhp7pd.GU39Hcg;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
@Metadata(d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u0007\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0010\r\n\u0002\b\u001d\b\u0007\u0018\u0000 m2\u00020\u0001:\u0001nB'\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\r\u001a\u00020\nH\u0002¢\u0006\u0004\b\r\u0010\fJ\u0017\u0010\u000f\u001a\u00020\n2\u0006\u0010\u000e\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0011\u001a\u00020\n2\u0006\u0010\u000e\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0011\u0010\u0010J\u000f\u0010\u0013\u001a\u00020\u0012H\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\u000f\u0010\u0015\u001a\u00020\nH\u0002¢\u0006\u0004\b\u0015\u0010\fJ\u000f\u0010\u0016\u001a\u00020\nH\u0002¢\u0006\u0004\b\u0016\u0010\fJ\u0015\u0010\u0018\u001a\u00020\n2\u0006\u0010\u0017\u001a\u00020\u0006¢\u0006\u0004\b\u0018\u0010\u0010J7\u0010\u001f\u001a\u00020\n2\u0006\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u001b\u001a\u00020\u00062\u0006\u0010\u001c\u001a\u00020\u00062\u0006\u0010\u001d\u001a\u00020\u00062\u0006\u0010\u001e\u001a\u00020\u0006H\u0014¢\u0006\u0004\b\u001f\u0010 J\r\u0010!\u001a\u00020\u0006¢\u0006\u0004\b!\u0010\"J\u0019\u0010$\u001a\u00020\n2\b\b\u0001\u0010#\u001a\u00020\u0006H\u0016¢\u0006\u0004\b$\u0010\u0010J\u0019\u0010$\u001a\u00020\n2\b\u0010%\u001a\u0004\u0018\u00010\u0012H\u0016¢\u0006\u0004\b$\u0010&J\u0017\u0010)\u001a\u00020\n2\u0006\u0010(\u001a\u00020'H\u0014¢\u0006\u0004\b)\u0010*J\r\u0010+\u001a\u00020\n¢\u0006\u0004\b+\u0010\fJ\u0017\u0010-\u001a\u00020\n2\u0006\u0010,\u001a\u00020\u0006H\u0016¢\u0006\u0004\b-\u0010\u0010J\u001f\u0010-\u001a\u00020\n2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010,\u001a\u00020\u0006H\u0016¢\u0006\u0004\b-\u0010.J\u0017\u00101\u001a\u00020\n2\u0006\u00100\u001a\u00020/H\u0016¢\u0006\u0004\b1\u00102J\u001f\u00105\u001a\u00020\n2\u0006\u00103\u001a\u00020/2\u0006\u00104\u001a\u00020/H\u0016¢\u0006\u0004\b5\u00106J\u0019\u00109\u001a\u00020\n2\b\u00108\u001a\u0004\u0018\u000107H\u0016¢\u0006\u0004\b9\u0010:J!\u00109\u001a\u00020\n2\b\u00108\u001a\u0004\u0018\u0001072\u0006\u0010;\u001a\u00020\u0006H\u0016¢\u0006\u0004\b9\u0010<J\u0017\u0010>\u001a\u00020\n2\u0006\u0010=\u001a\u00020/H\u0016¢\u0006\u0004\b>\u00102J\u001f\u0010>\u001a\u00020\n2\u0006\u0010?\u001a\u00020\u00062\u0006\u0010=\u001a\u00020/H\u0016¢\u0006\u0004\b>\u0010@J\u0017\u0010A\u001a\u00020\n2\u0006\u0010#\u001a\u00020\u0006H\u0016¢\u0006\u0004\bA\u0010\u0010J\u0019\u0010D\u001a\u00020\n2\b\u0010C\u001a\u0004\u0018\u00010BH\u0016¢\u0006\u0004\bD\u0010EJ\u0019\u0010F\u001a\u00020\n2\b\u0010C\u001a\u0004\u0018\u00010BH\u0016¢\u0006\u0004\bF\u0010EJ\u0017\u0010G\u001a\u00020\n2\u0006\u0010,\u001a\u00020\u0006H\u0016¢\u0006\u0004\bG\u0010\u0010J7\u0010H\u001a\u00020\n2\b\u0010\u001b\u001a\u0004\u0018\u00010B2\b\u0010\u001c\u001a\u0004\u0018\u00010B2\b\u0010\u001d\u001a\u0004\u0018\u00010B2\b\u0010\u001e\u001a\u0004\u0018\u00010BH\u0016¢\u0006\u0004\bH\u0010IJ\u0017\u0010K\u001a\u00020\n2\u0006\u0010J\u001a\u00020\u0006H\u0016¢\u0006\u0004\bK\u0010\u0010J\u0017\u0010L\u001a\u00020\n2\u0006\u0010,\u001a\u00020\u0006H\u0016¢\u0006\u0004\bL\u0010\u0010J\u0019\u0010L\u001a\u00020\n2\b\u0010M\u001a\u0004\u0018\u00010BH\u0016¢\u0006\u0004\bL\u0010EJ\u0017\u0010O\u001a\u00020\n2\u0006\u0010N\u001a\u00020\u0006H\u0016¢\u0006\u0004\bO\u0010\u0010J\u0019\u0010Q\u001a\u00020\n2\b\u0010P\u001a\u0004\u0018\u00010\u0012H\u0016¢\u0006\u0004\bQ\u0010&R\u0018\u0010U\u001a\u0004\u0018\u00010R8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bS\u0010TR\u0016\u0010X\u001a\u00020/8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bV\u0010WR\u0016\u0010[\u001a\u0004\u0018\u00010B8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bY\u0010ZR\u0016\u0010^\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\\\u0010]R\u0016\u0010`\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b_\u0010]R*\u0010e\u001a\u00020\u00062\u0006\u0010a\u001a\u00020\u00068\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\bb\u0010]\u001a\u0004\bc\u0010\"\"\u0004\bd\u0010\u0010R*\u0010l\u001a\u00020\u00192\u0006\u0010a\u001a\u00020\u00198\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\bf\u0010g\u001a\u0004\bh\u0010i\"\u0004\bj\u0010k¨\u0006o"}, d2 = {"Lnet/one97/paytm/design/v3/components/PaytmCheckBoxV3;", "Lcom/google/android/material/checkbox/MaterialCheckBox;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "", "uTIfLNK0", "()V", "uYRSwDm", "lineCount", "setLineBasedGravity", "(I)V", "qLLw0g", "Landroid/content/res/ColorStateList;", "getPaytmThemeColorsTintList", "()Landroid/content/res/ColorStateList;", "q1ORKN", "zPJpxWz", "emphasis", "setCheckboxEmphasis", "", "changed", SFConstants.LEFT, SFConstants.TOP, SFConstants.RIGHT, "bottom", "onLayout", "(ZIIII)V", "getDrawableInsetTop", "()I", "color", "setTextColor", "colors", "(Landroid/content/res/ColorStateList;)V", "Landroid/graphics/Canvas;", "canvas", "onDraw", "(Landroid/graphics/Canvas;)V", "setCheckboxEmphasisTextSize", "resId", "setTextAppearance", "(Landroid/content/Context;I)V", "", "letterSpacing", "setLetterSpacing", "(F)V", "add", "mult", "setLineSpacing", "(FF)V", "Landroid/graphics/Typeface;", "tf", "setTypeface", "(Landroid/graphics/Typeface;)V", "style", "(Landroid/graphics/Typeface;I)V", "size", "setTextSize", RFQ3AA8.GTM_EVENT_UNIT_LABEL, "(IF)V", "setBackgroundColor", "Landroid/graphics/drawable/Drawable;", "background", "setBackground", "(Landroid/graphics/drawable/Drawable;)V", "setBackgroundDrawable", "setBackgroundResource", "setCompoundDrawables", "(Landroid/graphics/drawable/Drawable;Landroid/graphics/drawable/Drawable;Landroid/graphics/drawable/Drawable;Landroid/graphics/drawable/Drawable;)V", "pad", "setCompoundDrawablePadding", "setButtonDrawable", "buttonDrawable", "gravity", "setGravity", "tint", "setButtonTintList", "", "tEbMphw", "Ljava/lang/CharSequence;", "curLabelText", "vzUOf", "F", "curLabelTextSize", "tsE7SX", "Landroid/graphics/drawable/Drawable;", "checkboxDrawable", "rNBr2J6", "I", "checkboxInsetTop", "gWHlGdCk", "checkboxEmphasis", "value", "mmRtg", "getCheckboxLayout", "setCheckboxLayout", "checkboxLayout", "iAc5tE", "Z", "getShowLabel", "()Z", "setShowLabel", "(Z)V", "showLabel", "jjhZYMmG", "MY3jR", "design_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class PaytmCheckBoxV3 extends MaterialCheckBox {

    /* JADX INFO: renamed from: gWHlGdCk, reason: from kotlin metadata */
    public int checkboxEmphasis;

    /* JADX INFO: renamed from: iAc5tE, reason: from kotlin metadata */
    public boolean showLabel;

    /* JADX INFO: renamed from: mmRtg, reason: from kotlin metadata */
    public int checkboxLayout;

    /* JADX INFO: renamed from: rNBr2J6, reason: from kotlin metadata */
    public int checkboxInsetTop;

    /* JADX INFO: renamed from: tEbMphw, reason: from kotlin metadata */
    public CharSequence curLabelText;

    /* JADX INFO: renamed from: tsE7SX, reason: from kotlin metadata */
    public final Drawable checkboxDrawable;

    /* JADX INFO: renamed from: vzUOf, reason: from kotlin metadata */
    public float curLabelTextSize;
    public static final int xDFeab8G = 8;
    public static final int[][] kTQyJgB = {new int[]{R.attr.state_enabled, R.attr.state_checked}, new int[]{R.attr.state_enabled, -16842912}, new int[]{-16842910, R.attr.state_checked}, new int[]{-16842910, -16842912}};

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public PaytmCheckBoxV3(Context context) {
        this(context, null, 0, 6, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    private final ColorStateList getPaytmThemeColorsTintList() {
        int[][] iArr = kTQyJgB;
        int[] iArr2 = new int[iArr.length];
        XbU7b xbU7b = XbU7b.eszJ2B0a;
        int iELbhX59K = xbU7b.eLbhX59K(this, AAnYcst.iconPrimaryMedium);
        int iELbhX59K2 = xbU7b.eLbhX59K(this, AAnYcst.colorSurface);
        int iELbhX59K3 = xbU7b.eLbhX59K(this, AAnYcst.iconNeutralStrong);
        int iELbhX59K4 = xbU7b.eLbhX59K(this, AAnYcst.iconNeutralWeak);
        iArr2[0] = xbU7b.rjljd6i(iELbhX59K2, iELbhX59K, 1.0f);
        iArr2[1] = iELbhX59K3;
        iArr2[2] = iELbhX59K4;
        iArr2[3] = iELbhX59K3;
        return new ColorStateList(iArr, iArr2);
    }

    private final void q1ORKN() {
        Drawable drawableEszJ2B0a = androidx.core.widget.RFQ3AA8.eszJ2B0a(this);
        if (drawableEszJ2B0a != null) {
            int intrinsicHeight = drawableEszJ2B0a.getIntrinsicHeight();
            int intrinsicWidth = drawableEszJ2B0a.getIntrinsicWidth();
            int i10 = this.checkboxInsetTop / 2;
            int i11 = intrinsicHeight + i10;
            boolean z10 = B7egvu.mK94T(this) == 1;
            int width = z10 ? getWidth() - intrinsicWidth : 0;
            if (z10) {
                intrinsicWidth = getWidth();
            }
            Drawable background = getBackground();
            if (background != null) {
                background.setHotspotBounds(width, i10, intrinsicWidth, i11);
            }
        }
    }

    private final void qLLw0g(int lineCount) {
        Drawable drawable = this.checkboxDrawable;
        if (drawable != null) {
            drawable.setBounds(0, 0, 0, 0);
            InsetDrawable insetDrawable = new InsetDrawable(drawable, 0, 0, 0, 0);
            if (lineCount > 1) {
                this.checkboxInsetTop = MathKt.roundToInt(((getPaddingTop() - getPaint().getFontMetricsInt().top) / 2) - getLineSpacingExtra());
                insetDrawable = new InsetDrawable(this.checkboxDrawable, 0, this.checkboxInsetTop, 0, 0);
            }
            super.setButtonDrawable(insetDrawable);
        }
    }

    private final void setLineBasedGravity(int lineCount) {
        super.setGravity(lineCount > 1 ? 48 : 16);
    }

    private final void uTIfLNK0() {
        super.setButtonDrawable(this.checkboxDrawable);
        super.setButtonTintList(getPaytmThemeColorsTintList());
        uYRSwDm();
        super.setBackgroundDrawable(fc6oya3h.RFQ3AA8.osx7Pl0E(getContext(), N1vNRFSd.ripple_dark_background));
        setPaddingRelative(W7Cnq5.aXYSYCVY(this, LNd998w.compound_button_start_padding_v3), getPaddingTop(), getPaddingEnd(), getPaddingBottom());
    }

    private final void uYRSwDm() {
        setCheckboxEmphasisTextSize();
        super.setTextSize(0, this.curLabelTextSize);
        super.setTypeface(Typeface.create(FontDefaults.DEFAULT_FONT_FAMILY, 0));
        super.setLetterSpacing(GU39Hcg.dUI84(getResources(), LNd998w.compound_button_letter_spacing));
        super.setLineSpacing(getResources().getDimension(LNd998w.compound_button_line_spacing), 1.0f);
        invalidate();
    }

    public final int getCheckboxLayout() {
        return this.checkboxLayout;
    }

    /* JADX INFO: renamed from: getDrawableInsetTop, reason: from getter */
    public final int getCheckboxInsetTop() {
        return this.checkboxInsetTop;
    }

    public final boolean getShowLabel() {
        return this.showLabel;
    }

    @Override // com.google.android.material.checkbox.MaterialCheckBox, android.widget.CompoundButton, android.widget.TextView, android.view.View
    public void onDraw(Canvas canvas) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        super.onDraw(canvas);
        if (getLineCount() > 1) {
            q1ORKN();
        }
    }

    @Override // android.widget.TextView, android.view.View
    public void onLayout(boolean changed, int left, int top, int right, int bottom) {
        super.onLayout(changed, left, top, right, bottom);
        setLineBasedGravity(getLineCount());
        qLLw0g(getLineCount());
    }

    public final void setCheckboxEmphasis(int emphasis) {
        this.checkboxEmphasis = emphasis;
        uYRSwDm();
    }

    public final void setCheckboxEmphasisTextSize() {
        this.curLabelTextSize = W7Cnq5.aXYSYCVY(this, this.checkboxEmphasis == 0 ? LNd998w.title_4_text_size : LNd998w.subtext_text_size);
    }

    public final void setCheckboxLayout(int i10) {
        this.checkboxLayout = i10;
        zPJpxWz();
    }

    public final void setShowLabel(boolean z10) {
        if (z10) {
            setText(this.curLabelText);
            super.setTextSize(0, this.curLabelTextSize);
        } else {
            this.curLabelText = getText();
            this.curLabelTextSize = getTextSize();
            setText((CharSequence) null);
            super.setTextSize(0, 0.0f);
        }
        this.showLabel = z10;
        zPJpxWz();
    }

    @Override // android.widget.TextView
    public void setTextColor(int color) {
        Yc.RFQ3AA8 rfq3aa8 = Yc.RFQ3AA8.eszJ2B0a;
        super.setTextColor(color);
    }

    public final void zPJpxWz() {
        ViewParent parent = getParent();
        int i10 = -2;
        if (parent instanceof LinearLayout) {
            ViewGroup.LayoutParams layoutParams = getLayoutParams();
            LinearLayout.LayoutParams layoutParams2 = layoutParams instanceof LinearLayout.LayoutParams ? (LinearLayout.LayoutParams) layoutParams : null;
            if (layoutParams2 != null) {
                if (this.checkboxLayout == 0 && this.showLabel) {
                    i10 = -1;
                }
                layoutParams2.width = i10;
            }
            setLayoutParams(layoutParams2);
            return;
        }
        if (parent instanceof ConstraintLayout) {
            ViewGroup.LayoutParams layoutParams3 = getLayoutParams();
            ConstraintLayout.LayoutParams layoutParams4 = layoutParams3 instanceof ConstraintLayout.LayoutParams ? (ConstraintLayout.LayoutParams) layoutParams3 : null;
            if (layoutParams4 != null) {
                if (this.checkboxLayout == 0 && this.showLabel) {
                    i10 = -1;
                }
                ((ViewGroup.MarginLayoutParams) layoutParams4).width = i10;
            }
            setLayoutParams(layoutParams4);
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public PaytmCheckBoxV3(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    @Override // com.google.android.material.checkbox.MaterialCheckBox, androidx.appcompat.widget.AppCompatCheckBox, android.widget.CompoundButton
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

    public /* synthetic */ PaytmCheckBoxV3(Context context, AttributeSet attributeSet, int i10, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i11 & 2) != 0 ? null : attributeSet, (i11 & 4) != 0 ? AAnYcst.checkboxStyle : i10);
    }

    @Override // android.widget.TextView
    public void setTextColor(ColorStateList colors) {
        Yc.RFQ3AA8 rfq3aa8 = Yc.RFQ3AA8.eszJ2B0a;
        super.setTextColor(colors);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PaytmCheckBoxV3(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        Intrinsics.checkNotNullParameter(context, "context");
        this.curLabelTextSize = getTextSize();
        this.checkboxDrawable = fc6oya3h.RFQ3AA8.osx7Pl0E(context, N1vNRFSd.paytm_checkbox);
        this.showLabel = true;
        this.curLabelText = getText();
        int[] PaytmCheckBoxV3 = Bv3FS.PaytmCheckBoxV3;
        Intrinsics.checkNotNullExpressionValue(PaytmCheckBoxV3, "PaytmCheckBoxV3");
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, PaytmCheckBoxV3, i10, 0);
        setShowLabel(typedArrayObtainStyledAttributes.getBoolean(Bv3FS.PaytmCheckBoxV3_showLabel, true));
        this.checkboxEmphasis = typedArrayObtainStyledAttributes.getInt(Bv3FS.PaytmCheckBoxV3_checkboxEmphasis, 0);
        setCheckboxLayout(typedArrayObtainStyledAttributes.getInt(Bv3FS.PaytmCheckBoxV3_checkboxLayout, 0));
        typedArrayObtainStyledAttributes.recycle();
        uTIfLNK0();
    }

    @Override // android.view.View
    public void setBackground(Drawable background) {
    }

    @Override // android.view.View
    public void setBackgroundColor(int color) {
    }

    @Override // androidx.appcompat.widget.AppCompatCheckBox, android.view.View
    public void setBackgroundDrawable(Drawable background) {
    }

    @Override // androidx.appcompat.widget.AppCompatCheckBox, android.view.View
    public void setBackgroundResource(int resId) {
    }

    @Override // com.google.android.material.checkbox.MaterialCheckBox, androidx.appcompat.widget.AppCompatCheckBox, android.widget.CompoundButton
    public void setButtonDrawable(int resId) {
    }

    @Override // com.google.android.material.checkbox.MaterialCheckBox, android.widget.CompoundButton
    public void setButtonTintList(ColorStateList tint) {
    }

    @Override // android.widget.TextView
    public void setCompoundDrawablePadding(int pad) {
    }

    @Override // android.widget.TextView
    public void setGravity(int gravity) {
    }

    @Override // android.widget.TextView
    public void setLetterSpacing(float letterSpacing) {
    }

    @Override // android.widget.TextView
    public void setTextAppearance(int resId) {
    }

    @Override // android.widget.TextView
    public void setTextSize(float size) {
    }

    @Override // android.widget.TextView
    public void setTypeface(Typeface tf2) {
    }

    @Override // android.widget.TextView
    public void setLineSpacing(float add, float mult) {
    }

    @Override // androidx.appcompat.widget.AppCompatCheckBox, android.widget.TextView
    public void setCompoundDrawables(Drawable left, Drawable top, Drawable right, Drawable bottom) {
    }
}
