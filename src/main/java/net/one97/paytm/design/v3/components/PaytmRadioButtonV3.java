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
import androidx.core.view.B7egvu;
import com.google.android.material.radiobutton.MaterialRadioButton;
import com.paytm.sprint.sdk.sdui.theme.FontDefaults;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt;
import net.one97.paytm.design.v3.components.PaytmRadioButtonV3;
import net.one97.storefront.utils.SFConstants;
import z6zhp7pd.GU39Hcg;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
@Metadata(d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0007\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0010\r\n\u0002\b\u001d\b\u0007\u0018\u0000 q2\u00020\u0001:\u0001rB'\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\r\u001a\u00020\nH\u0002¢\u0006\u0004\b\r\u0010\fJ\u000f\u0010\u000e\u001a\u00020\nH\u0002¢\u0006\u0004\b\u000e\u0010\fJ\u000f\u0010\u000f\u001a\u00020\nH\u0002¢\u0006\u0004\b\u000f\u0010\fJ\u0017\u0010\u0011\u001a\u00020\n2\u0006\u0010\u0010\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u0017\u0010\u0013\u001a\u00020\n2\u0006\u0010\u0010\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0013\u0010\u0012J\u000f\u0010\u0015\u001a\u00020\u0014H\u0002¢\u0006\u0004\b\u0015\u0010\u0016J\u000f\u0010\u0017\u001a\u00020\nH\u0002¢\u0006\u0004\b\u0017\u0010\fJ\u001f\u0010\u001a\u001a\u00020\n2\u0006\u0010\u0018\u001a\u00020\u00062\u0006\u0010\u0019\u001a\u00020\u0006H\u0014¢\u0006\u0004\b\u001a\u0010\u001bJ\u0015\u0010\u001d\u001a\u00020\n2\u0006\u0010\u001c\u001a\u00020\u0006¢\u0006\u0004\b\u001d\u0010\u0012J7\u0010$\u001a\u00020\n2\u0006\u0010\u001f\u001a\u00020\u001e2\u0006\u0010 \u001a\u00020\u00062\u0006\u0010!\u001a\u00020\u00062\u0006\u0010\"\u001a\u00020\u00062\u0006\u0010#\u001a\u00020\u0006H\u0014¢\u0006\u0004\b$\u0010%J\r\u0010&\u001a\u00020\u0006¢\u0006\u0004\b&\u0010'J\u0019\u0010)\u001a\u00020\n2\b\b\u0001\u0010(\u001a\u00020\u0006H\u0016¢\u0006\u0004\b)\u0010\u0012J\u0019\u0010)\u001a\u00020\n2\b\u0010*\u001a\u0004\u0018\u00010\u0014H\u0016¢\u0006\u0004\b)\u0010+J\u0017\u0010.\u001a\u00020\n2\u0006\u0010-\u001a\u00020,H\u0014¢\u0006\u0004\b.\u0010/J\u0017\u00101\u001a\u00020\n2\u0006\u00100\u001a\u00020\u0006H\u0016¢\u0006\u0004\b1\u0010\u0012J\u001f\u00101\u001a\u00020\n2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u00100\u001a\u00020\u0006H\u0016¢\u0006\u0004\b1\u00102J\u0017\u00105\u001a\u00020\n2\u0006\u00104\u001a\u000203H\u0016¢\u0006\u0004\b5\u00106J\u001f\u00109\u001a\u00020\n2\u0006\u00107\u001a\u0002032\u0006\u00108\u001a\u000203H\u0016¢\u0006\u0004\b9\u0010:J\u0019\u0010=\u001a\u00020\n2\b\u0010<\u001a\u0004\u0018\u00010;H\u0016¢\u0006\u0004\b=\u0010>J!\u0010=\u001a\u00020\n2\b\u0010<\u001a\u0004\u0018\u00010;2\u0006\u0010?\u001a\u00020\u0006H\u0016¢\u0006\u0004\b=\u0010@J\u0017\u0010B\u001a\u00020\n2\u0006\u0010A\u001a\u000203H\u0016¢\u0006\u0004\bB\u00106J\u001f\u0010B\u001a\u00020\n2\u0006\u0010C\u001a\u00020\u00062\u0006\u0010A\u001a\u000203H\u0016¢\u0006\u0004\bB\u0010DJ\u0017\u0010E\u001a\u00020\n2\u0006\u0010(\u001a\u00020\u0006H\u0016¢\u0006\u0004\bE\u0010\u0012J\u0019\u0010H\u001a\u00020\n2\b\u0010G\u001a\u0004\u0018\u00010FH\u0016¢\u0006\u0004\bH\u0010IJ\u0019\u0010J\u001a\u00020\n2\b\u0010G\u001a\u0004\u0018\u00010FH\u0016¢\u0006\u0004\bJ\u0010IJ\u0017\u0010K\u001a\u00020\n2\u0006\u00100\u001a\u00020\u0006H\u0016¢\u0006\u0004\bK\u0010\u0012J7\u0010L\u001a\u00020\n2\b\u0010 \u001a\u0004\u0018\u00010F2\b\u0010!\u001a\u0004\u0018\u00010F2\b\u0010\"\u001a\u0004\u0018\u00010F2\b\u0010#\u001a\u0004\u0018\u00010FH\u0016¢\u0006\u0004\bL\u0010MJ\u0017\u0010O\u001a\u00020\n2\u0006\u0010N\u001a\u00020\u0006H\u0016¢\u0006\u0004\bO\u0010\u0012J\u0017\u0010P\u001a\u00020\n2\u0006\u00100\u001a\u00020\u0006H\u0016¢\u0006\u0004\bP\u0010\u0012J\u0019\u0010P\u001a\u00020\n2\b\u0010Q\u001a\u0004\u0018\u00010FH\u0016¢\u0006\u0004\bP\u0010IJ\u0017\u0010S\u001a\u00020\n2\u0006\u0010R\u001a\u00020\u0006H\u0016¢\u0006\u0004\bS\u0010\u0012J\u0019\u0010U\u001a\u00020\n2\b\u0010T\u001a\u0004\u0018\u00010\u0014H\u0016¢\u0006\u0004\bU\u0010+R\u0018\u0010Y\u001a\u0004\u0018\u00010V8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bW\u0010XR\u0016\u0010\\\u001a\u0002038\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bZ\u0010[R\u0016\u0010_\u001a\u0004\u0018\u00010F8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b]\u0010^R\u0016\u0010b\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b`\u0010aR\u0016\u0010d\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bc\u0010aR*\u0010i\u001a\u00020\u00062\u0006\u0010e\u001a\u00020\u00068\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\bf\u0010a\u001a\u0004\bg\u0010'\"\u0004\bh\u0010\u0012R*\u0010p\u001a\u00020\u001e2\u0006\u0010e\u001a\u00020\u001e8\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\bj\u0010k\u001a\u0004\bl\u0010m\"\u0004\bn\u0010o¨\u0006s"}, d2 = {"Lnet/one97/paytm/design/v3/components/PaytmRadioButtonV3;", "Lcom/google/android/material/radiobutton/MaterialRadioButton;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "", "aXYSYCVY", "()V", "osx7Pl0E", "dUI84", "oZ7qYn", "lineCount", "setLineBasedGravity", "(I)V", "ivfTYNl", "Landroid/content/res/ColorStateList;", "getPaytmThemeColorsTintList", "()Landroid/content/res/ColorStateList;", "zDWsfFRp", "widthMeasureSpec", "heightMeasureSpec", "onMeasure", "(II)V", "emphasis", "setRadioEmphasis", "", "changed", SFConstants.LEFT, SFConstants.TOP, SFConstants.RIGHT, "bottom", "onLayout", "(ZIIII)V", "getDrawableInsetTop", "()I", "color", "setTextColor", "colors", "(Landroid/content/res/ColorStateList;)V", "Landroid/graphics/Canvas;", "canvas", "onDraw", "(Landroid/graphics/Canvas;)V", "resId", "setTextAppearance", "(Landroid/content/Context;I)V", "", "letterSpacing", "setLetterSpacing", "(F)V", "add", "mult", "setLineSpacing", "(FF)V", "Landroid/graphics/Typeface;", "tf", "setTypeface", "(Landroid/graphics/Typeface;)V", "style", "(Landroid/graphics/Typeface;I)V", "size", "setTextSize", RFQ3AA8.GTM_EVENT_UNIT_LABEL, "(IF)V", "setBackgroundColor", "Landroid/graphics/drawable/Drawable;", "background", "setBackground", "(Landroid/graphics/drawable/Drawable;)V", "setBackgroundDrawable", "setBackgroundResource", "setCompoundDrawables", "(Landroid/graphics/drawable/Drawable;Landroid/graphics/drawable/Drawable;Landroid/graphics/drawable/Drawable;Landroid/graphics/drawable/Drawable;)V", "pad", "setCompoundDrawablePadding", "setButtonDrawable", "buttonDrawable", "gravity", "setGravity", "tint", "setButtonTintList", "", "xINpNt2d", "Ljava/lang/CharSequence;", "curLabelText", "fdmP9GD", "F", "curLabelTextSize", "vskcqLTQ", "Landroid/graphics/drawable/Drawable;", "radioButtonDrawable", "pz7TsV", "I", "radioButtonInsetTop", "dNE3s", "radioEmphasis", "value", "i2VlO", "getRadioButtonLayout", "setRadioButtonLayout", "radioButtonLayout", "zigsCJW", "Z", "getShowLabel", "()Z", "setShowLabel", "(Z)V", "showLabel", "ca3iT", "MY3jR", "design_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class PaytmRadioButtonV3 extends MaterialRadioButton {

    /* JADX INFO: renamed from: dNE3s, reason: from kotlin metadata */
    public int radioEmphasis;

    /* JADX INFO: renamed from: fdmP9GD, reason: from kotlin metadata */
    public float curLabelTextSize;

    /* JADX INFO: renamed from: i2VlO, reason: from kotlin metadata */
    public int radioButtonLayout;

    /* JADX INFO: renamed from: pz7TsV, reason: from kotlin metadata */
    public int radioButtonInsetTop;

    /* JADX INFO: renamed from: vskcqLTQ, reason: from kotlin metadata */
    public final Drawable radioButtonDrawable;

    /* JADX INFO: renamed from: xINpNt2d, reason: from kotlin metadata */
    public CharSequence curLabelText;

    /* JADX INFO: renamed from: zigsCJW, reason: from kotlin metadata */
    public boolean showLabel;
    public static final int bBHqyf = 8;
    public static final int[][] xnFvJEz = {new int[]{R.attr.state_enabled, R.attr.state_checked}, new int[]{R.attr.state_enabled, -16842912}, new int[]{-16842910, R.attr.state_checked}, new int[]{-16842910, -16842912}};

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public PaytmRadioButtonV3(Context context) {
        this(context, null, 0, 6, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    private final void dUI84() {
        oZ7qYn();
        super.setTextSize(0, this.curLabelTextSize);
        super.setTypeface(Typeface.create(FontDefaults.DEFAULT_FONT_FAMILY, 0));
        super.setLetterSpacing(GU39Hcg.dUI84(getResources(), LNd998w.compound_button_letter_spacing));
        super.setLineSpacing(getResources().getDimension(LNd998w.compound_button_line_spacing), 1.0f);
    }

    public static final void eLbhX59K(PaytmRadioButtonV3 paytmRadioButtonV3) {
        ViewGroup.LayoutParams layoutParams = paytmRadioButtonV3.getLayoutParams();
        if (layoutParams != null) {
            layoutParams.width = paytmRadioButtonV3.radioButtonLayout == 0 ? -1 : -2;
            paytmRadioButtonV3.setLayoutParams(layoutParams);
        }
    }

    private final ColorStateList getPaytmThemeColorsTintList() {
        int[][] iArr = xnFvJEz;
        int[] iArr2 = new int[iArr.length];
        XbU7b xbU7b = XbU7b.eszJ2B0a;
        int iELbhX59K = xbU7b.eLbhX59K(this, AAnYcst.iconPrimaryMedium);
        int iELbhX59K2 = xbU7b.eLbhX59K(this, AAnYcst.colorSurface);
        int iELbhX59K3 = xbU7b.eLbhX59K(this, AAnYcst.iconNeutralMedium);
        int iELbhX59K4 = xbU7b.eLbhX59K(this, AAnYcst.iconNeutralWeak);
        iArr2[0] = xbU7b.rjljd6i(iELbhX59K2, iELbhX59K, 1.0f);
        iArr2[1] = iELbhX59K3;
        iArr2[2] = iELbhX59K4;
        iArr2[3] = iELbhX59K4;
        return new ColorStateList(iArr, iArr2);
    }

    private final void ivfTYNl(int lineCount) {
        Drawable drawable = this.radioButtonDrawable;
        if (drawable != null) {
            drawable.setBounds(0, 0, 0, 0);
            InsetDrawable insetDrawable = new InsetDrawable(drawable, 0, 0, 0, 0);
            if (lineCount > 1) {
                this.radioButtonInsetTop = MathKt.roundToInt(((getPaddingTop() - getPaint().getFontMetricsInt().top) / 2) - getLineSpacingExtra());
                insetDrawable = new InsetDrawable(this.radioButtonDrawable, 0, this.radioButtonInsetTop, 0, 0);
            }
            super.setButtonDrawable(insetDrawable);
        }
    }

    private final void osx7Pl0E() {
        super.setButtonDrawable(this.radioButtonDrawable);
        super.setButtonTintList(getPaytmThemeColorsTintList());
        dUI84();
        super.setBackgroundDrawable(fc6oya3h.RFQ3AA8.osx7Pl0E(getContext(), N1vNRFSd.ripple_dark_background));
    }

    private final void setLineBasedGravity(int lineCount) {
        super.setGravity(lineCount > 1 ? 48 : 16);
    }

    private final void zDWsfFRp() {
        Drawable drawableEszJ2B0a = androidx.core.widget.RFQ3AA8.eszJ2B0a(this);
        if (drawableEszJ2B0a != null) {
            int intrinsicHeight = drawableEszJ2B0a.getIntrinsicHeight();
            int intrinsicWidth = drawableEszJ2B0a.getIntrinsicWidth();
            int i10 = this.radioButtonInsetTop / 2;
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

    public final void aXYSYCVY() {
        ViewGroup.LayoutParams layoutParams = getLayoutParams();
        if (layoutParams == null) {
            post(new Runnable() { // from class: dd.QeEV5ji
                @Override // java.lang.Runnable
                public final void run() {
                    PaytmRadioButtonV3.eLbhX59K(this.njNibPNp);
                }
            });
        } else {
            layoutParams.width = this.radioButtonLayout == 0 ? -1 : -2;
            setLayoutParams(layoutParams);
        }
    }

    /* JADX INFO: renamed from: getDrawableInsetTop, reason: from getter */
    public final int getRadioButtonInsetTop() {
        return this.radioButtonInsetTop;
    }

    public final int getRadioButtonLayout() {
        return this.radioButtonLayout;
    }

    public final boolean getShowLabel() {
        return this.showLabel;
    }

    public final void oZ7qYn() {
        this.curLabelTextSize = W7Cnq5.aXYSYCVY(this, this.radioEmphasis == 0 ? LNd998w.title_4_text_size : LNd998w.subtext_text_size);
    }

    @Override // android.widget.CompoundButton, android.widget.TextView, android.view.View
    public void onDraw(Canvas canvas) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        super.onDraw(canvas);
        if (getLineCount() > 1) {
            zDWsfFRp();
        }
    }

    @Override // android.widget.TextView, android.view.View
    public void onLayout(boolean changed, int left, int top, int right, int bottom) {
        super.onLayout(changed, left, top, right, bottom);
        setLineBasedGravity(getLineCount());
        ivfTYNl(getLineCount());
    }

    @Override // android.widget.TextView, android.view.View
    public void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
        super.onMeasure(widthMeasureSpec, heightMeasureSpec);
        if (this.showLabel) {
            return;
        }
        Drawable drawable = this.radioButtonDrawable;
        setMeasuredDimension(drawable != null ? drawable.getIntrinsicWidth() : 0, getMeasuredHeight());
    }

    public final void setRadioButtonLayout(int i10) {
        this.radioButtonLayout = i10;
        aXYSYCVY();
    }

    public final void setRadioEmphasis(int emphasis) {
        this.radioEmphasis = emphasis;
        dUI84();
    }

    public final void setShowLabel(boolean z10) {
        if (z10) {
            setText(this.curLabelText);
            super.setTextSize(0, this.curLabelTextSize);
            setPaddingRelative(W7Cnq5.aXYSYCVY(this, LNd998w.compound_button_start_padding_v3), getPaddingTop(), getPaddingEnd(), getPaddingBottom());
        } else {
            this.curLabelText = getText();
            this.curLabelTextSize = getTextSize();
            setText((CharSequence) null);
            super.setTextSize(0, 0.0f);
            setPaddingRelative(0, getPaddingTop(), getPaddingEnd(), getPaddingBottom());
            setPadding(0, 0, 0, 0);
            setMinWidth(0);
            setMinHeight(0);
            ViewGroup.LayoutParams layoutParams = getLayoutParams();
            if (layoutParams != null) {
                layoutParams.width = -2;
            }
            requestLayout();
        }
        this.showLabel = z10;
    }

    @Override // android.widget.TextView
    public void setTextColor(int color) {
        Yc.RFQ3AA8 rfq3aa8 = Yc.RFQ3AA8.eszJ2B0a;
        super.setTextColor(color);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public PaytmRadioButtonV3(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    @Override // androidx.appcompat.widget.AppCompatRadioButton, android.widget.CompoundButton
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

    public /* synthetic */ PaytmRadioButtonV3(Context context, AttributeSet attributeSet, int i10, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i11 & 2) != 0 ? null : attributeSet, (i11 & 4) != 0 ? AAnYcst.radioButtonStyle : i10);
    }

    @Override // android.widget.TextView
    public void setTextColor(ColorStateList colors) {
        Yc.RFQ3AA8 rfq3aa8 = Yc.RFQ3AA8.eszJ2B0a;
        super.setTextColor(colors);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PaytmRadioButtonV3(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        Intrinsics.checkNotNullParameter(context, "context");
        this.curLabelTextSize = getTextSize();
        this.radioButtonDrawable = fc6oya3h.RFQ3AA8.osx7Pl0E(context, N1vNRFSd.paytm_radiobutton);
        this.showLabel = true;
        this.curLabelText = getText();
        int[] PaytmRadioButtonV3 = Bv3FS.PaytmRadioButtonV3;
        Intrinsics.checkNotNullExpressionValue(PaytmRadioButtonV3, "PaytmRadioButtonV3");
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, PaytmRadioButtonV3, i10, 0);
        setShowLabel(typedArrayObtainStyledAttributes.getBoolean(Bv3FS.PaytmRadioButtonV3_showLabel, true));
        this.radioEmphasis = typedArrayObtainStyledAttributes.getInt(Bv3FS.PaytmRadioButtonV3_radioEmphasis, 0);
        setRadioButtonLayout(typedArrayObtainStyledAttributes.getInt(Bv3FS.PaytmRadioButtonV3_radioButtonLayout, 0));
        typedArrayObtainStyledAttributes.recycle();
        osx7Pl0E();
        aXYSYCVY();
        if (this.showLabel) {
            setPaddingRelative(W7Cnq5.aXYSYCVY(this, LNd998w.compound_button_start_padding_v3), getPaddingTop(), getPaddingEnd(), getPaddingBottom());
        } else {
            setPaddingRelative(0, getPaddingTop(), getPaddingEnd(), getPaddingBottom());
        }
    }

    @Override // android.view.View
    public void setBackground(Drawable background) {
    }

    @Override // android.view.View
    public void setBackgroundColor(int color) {
    }

    @Override // androidx.appcompat.widget.AppCompatRadioButton, android.view.View
    public void setBackgroundDrawable(Drawable background) {
    }

    @Override // androidx.appcompat.widget.AppCompatRadioButton, android.view.View
    public void setBackgroundResource(int resId) {
    }

    @Override // androidx.appcompat.widget.AppCompatRadioButton, android.widget.CompoundButton
    public void setButtonDrawable(int resId) {
    }

    @Override // android.widget.CompoundButton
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

    @Override // androidx.appcompat.widget.AppCompatRadioButton, android.widget.TextView
    public void setCompoundDrawables(Drawable left, Drawable top, Drawable right, Drawable bottom) {
    }
}
