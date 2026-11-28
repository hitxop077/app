package net.one97.paytm.design.element;

import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.InsetDrawable;
import android.util.AttributeSet;
import com.google.android.material.checkbox.MaterialCheckBox;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt;
import net.one97.storefront.utils.SFConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
@Metadata(d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0007\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0010\r\n\u0002\b\u0017\b\u0007\u0018\u0000 c2\u00020\u0001:\u0001dB'\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\r\u001a\u00020\nH\u0002¢\u0006\u0004\b\r\u0010\fJ\u0017\u0010\u000f\u001a\u00020\n2\u0006\u0010\u000e\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0011\u001a\u00020\n2\u0006\u0010\u000e\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0011\u0010\u0010J\u000f\u0010\u0013\u001a\u00020\u0012H\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\u000f\u0010\u0015\u001a\u00020\nH\u0002¢\u0006\u0004\b\u0015\u0010\fJ7\u0010\u001c\u001a\u00020\n2\u0006\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0018\u001a\u00020\u00062\u0006\u0010\u0019\u001a\u00020\u00062\u0006\u0010\u001a\u001a\u00020\u00062\u0006\u0010\u001b\u001a\u00020\u0006H\u0014¢\u0006\u0004\b\u001c\u0010\u001dJ\r\u0010\u001e\u001a\u00020\u0006¢\u0006\u0004\b\u001e\u0010\u001fJ\u0019\u0010!\u001a\u00020\n2\b\b\u0001\u0010 \u001a\u00020\u0006H\u0016¢\u0006\u0004\b!\u0010\u0010J\u0019\u0010!\u001a\u00020\n2\b\u0010\"\u001a\u0004\u0018\u00010\u0012H\u0016¢\u0006\u0004\b!\u0010#J\u0017\u0010&\u001a\u00020\n2\u0006\u0010%\u001a\u00020$H\u0014¢\u0006\u0004\b&\u0010'J\u0017\u0010)\u001a\u00020\n2\u0006\u0010(\u001a\u00020\u0006H\u0016¢\u0006\u0004\b)\u0010\u0010J\u001f\u0010)\u001a\u00020\n2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010(\u001a\u00020\u0006H\u0016¢\u0006\u0004\b)\u0010*J\u0017\u0010-\u001a\u00020\n2\u0006\u0010,\u001a\u00020+H\u0016¢\u0006\u0004\b-\u0010.J\u001f\u00101\u001a\u00020\n2\u0006\u0010/\u001a\u00020+2\u0006\u00100\u001a\u00020+H\u0016¢\u0006\u0004\b1\u00102J\u0019\u00105\u001a\u00020\n2\b\u00104\u001a\u0004\u0018\u000103H\u0016¢\u0006\u0004\b5\u00106J!\u00105\u001a\u00020\n2\b\u00104\u001a\u0004\u0018\u0001032\u0006\u00107\u001a\u00020\u0006H\u0016¢\u0006\u0004\b5\u00108J\u0017\u0010:\u001a\u00020\n2\u0006\u00109\u001a\u00020+H\u0016¢\u0006\u0004\b:\u0010.J\u001f\u0010:\u001a\u00020\n2\u0006\u0010;\u001a\u00020\u00062\u0006\u00109\u001a\u00020+H\u0016¢\u0006\u0004\b:\u0010<J\u0017\u0010=\u001a\u00020\n2\u0006\u0010 \u001a\u00020\u0006H\u0016¢\u0006\u0004\b=\u0010\u0010J\u0019\u0010@\u001a\u00020\n2\b\u0010?\u001a\u0004\u0018\u00010>H\u0016¢\u0006\u0004\b@\u0010AJ\u0019\u0010B\u001a\u00020\n2\b\u0010?\u001a\u0004\u0018\u00010>H\u0016¢\u0006\u0004\bB\u0010AJ\u0017\u0010C\u001a\u00020\n2\u0006\u0010(\u001a\u00020\u0006H\u0016¢\u0006\u0004\bC\u0010\u0010J7\u0010D\u001a\u00020\n2\b\u0010\u0018\u001a\u0004\u0018\u00010>2\b\u0010\u0019\u001a\u0004\u0018\u00010>2\b\u0010\u001a\u001a\u0004\u0018\u00010>2\b\u0010\u001b\u001a\u0004\u0018\u00010>H\u0016¢\u0006\u0004\bD\u0010EJ\u0017\u0010G\u001a\u00020\n2\u0006\u0010F\u001a\u00020\u0006H\u0016¢\u0006\u0004\bG\u0010\u0010J\u0017\u0010H\u001a\u00020\n2\u0006\u0010(\u001a\u00020\u0006H\u0016¢\u0006\u0004\bH\u0010\u0010J\u0019\u0010H\u001a\u00020\n2\b\u0010I\u001a\u0004\u0018\u00010>H\u0016¢\u0006\u0004\bH\u0010AJ\u0017\u0010K\u001a\u00020\n2\u0006\u0010J\u001a\u00020\u0006H\u0016¢\u0006\u0004\bK\u0010\u0010J\u0019\u0010M\u001a\u00020\n2\b\u0010L\u001a\u0004\u0018\u00010\u0012H\u0016¢\u0006\u0004\bM\u0010#R\u0018\u0010Q\u001a\u0004\u0018\u00010N8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bO\u0010PR\u0016\u0010T\u001a\u00020+8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bR\u0010SR\u0016\u0010W\u001a\u0004\u0018\u00010>8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bU\u0010VR\u0016\u0010Z\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bX\u0010YR*\u0010b\u001a\u00020\u00162\u0006\u0010[\u001a\u00020\u00168\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b\\\u0010]\u001a\u0004\b^\u0010_\"\u0004\b`\u0010a¨\u0006e"}, d2 = {"Lnet/one97/paytm/design/element/PaytmCheckBox;", "Lcom/google/android/material/checkbox/MaterialCheckBox;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "", "q1ORKN", "()V", "uTIfLNK0", "lineCount", "setLineBasedGravity", "(I)V", "zPJpxWz", "Landroid/content/res/ColorStateList;", "getPaytmThemeColorsTintList", "()Landroid/content/res/ColorStateList;", "qLLw0g", "", "changed", SFConstants.LEFT, SFConstants.TOP, SFConstants.RIGHT, "bottom", "onLayout", "(ZIIII)V", "getDrawableInsetTop", "()I", "color", "setTextColor", "colors", "(Landroid/content/res/ColorStateList;)V", "Landroid/graphics/Canvas;", "canvas", "onDraw", "(Landroid/graphics/Canvas;)V", "resId", "setTextAppearance", "(Landroid/content/Context;I)V", "", "letterSpacing", "setLetterSpacing", "(F)V", "add", "mult", "setLineSpacing", "(FF)V", "Landroid/graphics/Typeface;", "tf", "setTypeface", "(Landroid/graphics/Typeface;)V", "style", "(Landroid/graphics/Typeface;I)V", "size", "setTextSize", Ac.RFQ3AA8.GTM_EVENT_UNIT_LABEL, "(IF)V", "setBackgroundColor", "Landroid/graphics/drawable/Drawable;", "background", "setBackground", "(Landroid/graphics/drawable/Drawable;)V", "setBackgroundDrawable", "setBackgroundResource", "setCompoundDrawables", "(Landroid/graphics/drawable/Drawable;Landroid/graphics/drawable/Drawable;Landroid/graphics/drawable/Drawable;Landroid/graphics/drawable/Drawable;)V", "pad", "setCompoundDrawablePadding", "setButtonDrawable", "buttonDrawable", "gravity", "setGravity", "tint", "setButtonTintList", "", "tEbMphw", "Ljava/lang/CharSequence;", "curLabelText", "vzUOf", "F", "curLabelTextSize", "tsE7SX", "Landroid/graphics/drawable/Drawable;", "checkboxDrawable", "rNBr2J6", "I", "checkboxInsetTop", "value", "gWHlGdCk", "Z", "getShowLabel", "()Z", "setShowLabel", "(Z)V", "showLabel", "mmRtg", "MY3jR", "design_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class PaytmCheckBox extends MaterialCheckBox {

    /* JADX INFO: renamed from: gWHlGdCk, reason: from kotlin metadata */
    public boolean showLabel;

    /* JADX INFO: renamed from: rNBr2J6, reason: from kotlin metadata */
    public int checkboxInsetTop;

    /* JADX INFO: renamed from: tEbMphw, reason: from kotlin metadata */
    public CharSequence curLabelText;

    /* JADX INFO: renamed from: tsE7SX, reason: from kotlin metadata */
    public final Drawable checkboxDrawable;

    /* JADX INFO: renamed from: vzUOf, reason: from kotlin metadata */
    public float curLabelTextSize;
    public static final int iAc5tE = 8;
    public static final int[][] jjhZYMmG = {new int[]{R.attr.state_enabled, R.attr.state_checked}, new int[]{R.attr.state_enabled, -16842912}, new int[]{-16842910, R.attr.state_checked}, new int[]{-16842910, -16842912}};

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public PaytmCheckBox(Context context) {
        this(context, null, 0, 6, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    private final ColorStateList getPaytmThemeColorsTintList() {
        int[][] iArr = jjhZYMmG;
        int[] iArr2 = new int[iArr.length];
        Yc.XbU7b xbU7b = Yc.XbU7b.eszJ2B0a;
        int iELbhX59K = xbU7b.eLbhX59K(this, Kc.AAnYcst.colorControlActivated);
        int iELbhX59K2 = xbU7b.eLbhX59K(this, Kc.AAnYcst.colorSurface);
        int iELbhX59K3 = xbU7b.eLbhX59K(this, Kc.AAnYcst.iconNeutralWeak);
        int iELbhX59K4 = xbU7b.eLbhX59K(this, Kc.AAnYcst.iconNeutralMedium);
        iArr2[0] = xbU7b.rjljd6i(iELbhX59K2, iELbhX59K, 1.0f);
        iArr2[1] = iELbhX59K4;
        iArr2[2] = iELbhX59K3;
        iArr2[3] = iELbhX59K3;
        return new ColorStateList(iArr, iArr2);
    }

    private final void q1ORKN() {
        super.setButtonDrawable(this.checkboxDrawable);
        super.setButtonTintList(getPaytmThemeColorsTintList());
        uTIfLNK0();
        super.setBackgroundDrawable(fc6oya3h.RFQ3AA8.osx7Pl0E(getContext(), Kc.N1vNRFSd.ripple_dark_background));
        setPaddingRelative(Pc.W7Cnq5.aXYSYCVY(this, Kc.LNd998w.compound_button_start_padding), getPaddingTop(), getPaddingEnd(), getPaddingBottom());
    }

    private final void setLineBasedGravity(int lineCount) {
        super.setGravity(lineCount > 1 ? 48 : 16);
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
            qLLw0g();
        }
    }

    @Override // android.widget.TextView, android.view.View
    public void onLayout(boolean changed, int left, int top, int right, int bottom) {
        super.onLayout(changed, left, top, right, bottom);
        setLineBasedGravity(getLineCount());
        zPJpxWz(getLineCount());
    }

    public final void qLLw0g() {
        Drawable drawableEszJ2B0a = androidx.core.widget.RFQ3AA8.eszJ2B0a(this);
        if (drawableEszJ2B0a != null) {
            int intrinsicHeight = drawableEszJ2B0a.getIntrinsicHeight();
            int intrinsicWidth = drawableEszJ2B0a.getIntrinsicWidth();
            int i10 = this.checkboxInsetTop / 2;
            int i11 = intrinsicHeight + i10;
            boolean z10 = androidx.core.view.B7egvu.mK94T(this) == 1;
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
    }

    @Override // android.widget.TextView
    public void setTextColor(int color) {
        Yc.RFQ3AA8 rfq3aa8 = Yc.RFQ3AA8.eszJ2B0a;
        super.setTextColor(color);
    }

    public final void uTIfLNK0() {
        float fAXYSYCVY = Pc.W7Cnq5.aXYSYCVY(this, Kc.LNd998w.title_4_text_size);
        this.curLabelTextSize = fAXYSYCVY;
        super.setTextSize(0, fAXYSYCVY);
        super.setTypeface(Typeface.create("sans-serif", 0));
        super.setLetterSpacing(z6zhp7pd.GU39Hcg.dUI84(getResources(), Kc.LNd998w.compound_button_letter_spacing));
        super.setLineSpacing(getResources().getDimension(Kc.LNd998w.compound_button_line_spacing), 1.0f);
    }

    public final void zPJpxWz(int lineCount) {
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

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public PaytmCheckBox(Context context, AttributeSet attributeSet) {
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

    public /* synthetic */ PaytmCheckBox(Context context, AttributeSet attributeSet, int i10, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i11 & 2) != 0 ? null : attributeSet, (i11 & 4) != 0 ? Kc.AAnYcst.checkboxStyle : i10);
    }

    @Override // android.widget.TextView
    public void setTextColor(ColorStateList colors) {
        Yc.RFQ3AA8 rfq3aa8 = Yc.RFQ3AA8.eszJ2B0a;
        super.setTextColor(colors);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PaytmCheckBox(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        Intrinsics.checkNotNullParameter(context, "context");
        this.curLabelTextSize = getTextSize();
        this.checkboxDrawable = fc6oya3h.RFQ3AA8.osx7Pl0E(context, Kc.N1vNRFSd.paytm_checkbox);
        this.showLabel = true;
        this.curLabelText = getText();
        q1ORKN();
        int[] PaytmCheckBox = Kc.Bv3FS.PaytmCheckBox;
        Intrinsics.checkNotNullExpressionValue(PaytmCheckBox, "PaytmCheckBox");
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, PaytmCheckBox, i10, 0);
        setShowLabel(typedArrayObtainStyledAttributes.getBoolean(Kc.Bv3FS.PaytmCheckBox_showLabel, true));
        typedArrayObtainStyledAttributes.recycle();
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
