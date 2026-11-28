package net.one97.paytm.v2.features.scratchcard.v2;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.LinearGradient;
import android.graphics.Shader;
import android.text.TextPaint;
import android.util.AttributeSet;
import android.widget.TextView;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import net.one97.storefront.utils.SFConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0012\b\u0007\u0018\u00002\u00020\u0001B\u0011\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005B\u001d\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0001\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u0004\u0010\bB%\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0001\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u0004\u0010\u000bJ\u0015\u0010\r\u001a\u00020\u00002\u0006\u0010\f\u001a\u00020\t¢\u0006\u0004\b\r\u0010\u000eJ\u0015\u0010\u000f\u001a\u00020\u00002\u0006\u0010\f\u001a\u00020\t¢\u0006\u0004\b\u000f\u0010\u000eJ7\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0012\u001a\u00020\t2\u0006\u0010\u0013\u001a\u00020\t2\u0006\u0010\u0014\u001a\u00020\t2\u0006\u0010\u0015\u001a\u00020\tH\u0015¢\u0006\u0004\b\u0017\u0010\u0018J!\u0010\u0019\u001a\u00020\u00162\u0006\u0010\u0003\u001a\u00020\u00022\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0002¢\u0006\u0004\b\u0019\u0010\bR\u0016\u0010\u001c\u001a\u00020\u00108\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001a\u0010\u001bR\"\u0010#\u001a\u00020\t8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001f\u0010 \"\u0004\b!\u0010\"R\"\u0010'\u001a\u00020\t8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b$\u0010\u001e\u001a\u0004\b%\u0010 \"\u0004\b&\u0010\"¨\u0006("}, d2 = {"Lnet/one97/paytm/v2/features/scratchcard/v2/GradientTextView;", "Landroid/widget/TextView;", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "Landroid/util/AttributeSet;", "attrs", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "", "defStyleAttr", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "color", "eLbhX59K", "(I)Lnet/one97/paytm/v2/features/scratchcard/v2/GradientTextView;", "aXYSYCVY", "", "changed", SFConstants.LEFT, SFConstants.TOP, SFConstants.RIGHT, "bottom", "", "onLayout", "(ZIIII)V", "eszJ2B0a", "njNibPNp", "Z", "isVertical", "vo5p9AUA", "I", "getStartColor", "()I", "setStartColor", "(I)V", "startColor", "gmzPK", "getEndColor", "setEndColor", "endColor", "cashback_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class GradientTextView extends TextView {

    /* JADX INFO: renamed from: gmzPK, reason: from kotlin metadata */
    public int endColor;

    /* JADX INFO: renamed from: njNibPNp, reason: from kotlin metadata */
    public boolean isVertical;

    /* JADX INFO: renamed from: vo5p9AUA, reason: from kotlin metadata */
    public int startColor;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GradientTextView(Context context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        this.startColor = -16776961;
        this.endColor = -16711936;
        eszJ2B0a(context, null);
    }

    public final GradientTextView aXYSYCVY(int color) {
        this.endColor = color;
        return this;
    }

    public final GradientTextView eLbhX59K(int color) {
        this.startColor = color;
        return this;
    }

    public final void eszJ2B0a(Context context, AttributeSet attrs) {
        if (attrs != null) {
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attrs, Mp.Lx1jI.GradientTextView);
            Intrinsics.checkNotNullExpressionValue(typedArrayObtainStyledAttributes, "obtainStyledAttributes(...)");
            this.isVertical = typedArrayObtainStyledAttributes.getBoolean(Mp.Lx1jI.GradientTextView_isVertical, false);
            this.startColor = typedArrayObtainStyledAttributes.getColor(Mp.Lx1jI.GradientTextView_endColor, this.startColor);
            this.endColor = typedArrayObtainStyledAttributes.getColor(Mp.Lx1jI.GradientTextView_startColor, this.endColor);
            typedArrayObtainStyledAttributes.recycle();
        }
    }

    public final int getEndColor() {
        return this.endColor;
    }

    public final int getStartColor() {
        return this.startColor;
    }

    @Override // android.widget.TextView, android.view.View
    public void onLayout(boolean changed, int left, int top, int right, int bottom) {
        super.onLayout(changed, left, top, right, bottom);
        if (changed) {
            TextPaint paint = getPaint();
            Intrinsics.checkNotNullExpressionValue(paint, "getPaint(...)");
            float fMeasureText = paint.measureText(getText().toString());
            if (this.isVertical) {
                getPaint().setShader(new LinearGradient(0.0f, 0.0f, fMeasureText, getLineHeight(), this.endColor, this.startColor, Shader.TileMode.CLAMP));
            } else {
                getPaint().setShader(new LinearGradient(0.0f, 0.0f, 0.0f, getLineHeight(), this.endColor, this.startColor, Shader.TileMode.CLAMP));
            }
        }
    }

    public final void setEndColor(int i10) {
        this.endColor = i10;
    }

    public final void setStartColor(int i10) {
        this.startColor = i10;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GradientTextView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        this.startColor = -16776961;
        this.endColor = -16711936;
        eszJ2B0a(context, attributeSet);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GradientTextView(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        Intrinsics.checkNotNullParameter(context, "context");
        this.startColor = -16776961;
        this.endColor = -16711936;
        eszJ2B0a(context, attributeSet);
    }
}
