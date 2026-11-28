package net.one97.paytm.postpaymentsdk.share.view;

import android.R;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.util.AttributeSet;
import android.util.TypedValue;
import androidx.appcompat.widget.AppCompatTextView;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import net.one97.paytm.postpaymentsdk.util.O5Z56VT6;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u000e\b\u0007\u0018\u00002\u00020\u0001B'\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\r\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\nH\u0014¢\u0006\u0004\b\r\u0010\u000eJ%\u0010\u0013\u001a\u00020\f2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0011\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u000f¢\u0006\u0004\b\u0013\u0010\u0014J\u0015\u0010\u0016\u001a\u00020\f2\u0006\u0010\u0015\u001a\u00020\u0006¢\u0006\u0004\b\u0016\u0010\u0017J'\u0010\u001b\u001a\u00020\u00062\u0006\u0010\u0018\u001a\u00020\u000f2\u0006\u0010\u0019\u001a\u00020\u000f2\u0006\u0010\u001a\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u001b\u0010\u001cR\u0014\u0010 \u001a\u00020\u001d8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001e\u0010\u001fR\u0016\u0010#\u001a\u00020\u000f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b!\u0010\"R\u0016\u0010%\u001a\u00020\u000f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b$\u0010\"R\u0016\u0010'\u001a\u00020\u000f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b&\u0010\"R\u0016\u0010*\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b(\u0010)¨\u0006+"}, d2 = {"Lnet/one97/paytm/postpaymentsdk/share/view/DottedDividerTextView;", "Landroidx/appcompat/widget/AppCompatTextView;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "Landroid/graphics/Canvas;", "canvas", "", "onDraw", "(Landroid/graphics/Canvas;)V", "", "radiusDp", "spacingDp", "paddingDp", "setDotConfiguration", "(FFF)V", "color", "setDotColor", "(I)V", "dotPosition", "inner", "outer", "dUI84", "(FFF)I", "Landroid/graphics/Paint;", "njNibPNp", "Landroid/graphics/Paint;", "dotPaint", "vo5p9AUA", "F", "dotRadius", "gmzPK", "dotSpacing", "zYD7SXW6", "textPadding", "xINpNt2d", "I", "dotColor", "PaytmPps_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class DottedDividerTextView extends AppCompatTextView {

    /* JADX INFO: renamed from: gmzPK, reason: from kotlin metadata */
    public float dotSpacing;

    /* JADX INFO: renamed from: njNibPNp, reason: from kotlin metadata */
    public final Paint dotPaint;

    /* JADX INFO: renamed from: vo5p9AUA, reason: from kotlin metadata */
    public float dotRadius;

    /* JADX INFO: renamed from: xINpNt2d, reason: from kotlin metadata */
    public int dotColor;

    /* JADX INFO: renamed from: zYD7SXW6, reason: from kotlin metadata */
    public float textPadding;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public DottedDividerTextView(Context context) {
        this(context, null, 0, 6, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public final int dUI84(float dotPosition, float inner, float outer) {
        float f10;
        float fAbs = Math.abs(inner - outer);
        if (fAbs <= 0.0f) {
            return Color.alpha(this.dotColor);
        }
        if (inner > outer) {
            f10 = (dotPosition - outer) / fAbs;
        } else {
            f10 = inner < outer ? (outer - dotPosition) / fAbs : 1.0f;
        }
        return RangesKt.coerceIn((int) (Color.alpha(this.dotColor) * RangesKt.coerceIn(f10, 0.0f, 1.0f)), 0, 255);
    }

    @Override // android.widget.TextView, android.view.View
    public void onDraw(Canvas canvas) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        super.onDraw(canvas);
        float height = getHeight() / 2.0f;
        O5Z56VT6 o5z56vt6 = O5Z56VT6.eszJ2B0a;
        float fFIz14cTt = o5z56vt6.fIz14cTt(this.dotRadius);
        float fFIz14cTt2 = o5z56vt6.fIz14cTt(this.dotSpacing);
        float paddingLeft = getPaddingLeft() + fFIz14cTt;
        float width = (getWidth() - getPaddingRight()) - fFIz14cTt;
        CharSequence text = getText();
        if (text == null || text.length() == 0) {
            float width2 = getWidth() / 2.0f;
            float f10 = paddingLeft;
            while (f10 < width) {
                this.dotPaint.setColor(xg1i86h.LNd998w.mTWLV(this.dotColor, f10 < width2 ? dUI84(f10, width2, paddingLeft) : f10 > width2 ? dUI84(f10, width2, width) : Color.alpha(this.dotColor)));
                canvas.drawCircle(f10, height, fFIz14cTt, this.dotPaint);
                f10 += fFIz14cTt2;
            }
            this.dotPaint.setColor(this.dotColor);
            return;
        }
        float fMeasureText = getPaint().measureText(getText().toString());
        float width3 = getWidth() / 2.0f;
        float f11 = fMeasureText / 2.0f;
        float fFIz14cTt3 = o5z56vt6.fIz14cTt(this.textPadding);
        float f12 = (width3 - f11) - fFIz14cTt3;
        float f13 = width3 + f11 + fFIz14cTt3;
        for (float f14 = f12; f14 > paddingLeft; f14 -= fFIz14cTt2) {
            this.dotPaint.setColor(xg1i86h.LNd998w.mTWLV(this.dotColor, dUI84(f14, f12, paddingLeft)));
            canvas.drawCircle(f14, height, fFIz14cTt, this.dotPaint);
        }
        for (float f15 = f13; f15 < width; f15 += fFIz14cTt2) {
            this.dotPaint.setColor(xg1i86h.LNd998w.mTWLV(this.dotColor, dUI84(f15, f13, width)));
            canvas.drawCircle(f15, height, fFIz14cTt, this.dotPaint);
        }
        this.dotPaint.setColor(this.dotColor);
    }

    public final void setDotColor(int color) {
        this.dotColor = color;
        this.dotPaint.setColor(color);
        invalidate();
    }

    public final void setDotConfiguration(float radiusDp, float spacingDp, float paddingDp) {
        this.dotRadius = radiusDp;
        this.dotSpacing = spacingDp;
        this.textPadding = paddingDp;
        invalidate();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public DottedDividerTextView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public /* synthetic */ DottedDividerTextView(Context context, AttributeSet attributeSet, int i10, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i11 & 2) != 0 ? null : attributeSet, (i11 & 4) != 0 ? 0 : i10);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DottedDividerTextView(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        Intrinsics.checkNotNullParameter(context, "context");
        Paint paint = new Paint(1);
        paint.setStyle(Paint.Style.FILL);
        this.dotPaint = paint;
        this.dotRadius = 2.0f;
        this.dotSpacing = 8.0f;
        this.textPadding = 16.0f;
        setGravity(17);
        TypedValue typedValue = new TypedValue();
        context.getTheme().resolveAttribute(context.getResources().getIdentifier("borderNeutralWeak", "attr", context.getPackageName()), typedValue, true);
        int iELbhX59K = typedValue.data;
        iELbhX59K = iELbhX59K == 0 ? fc6oya3h.RFQ3AA8.eLbhX59K(context, R.color.darker_gray) : iELbhX59K;
        if (attributeSet != null) {
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, Sk.JQAVH.DottedDividerTextView);
            Intrinsics.checkNotNullExpressionValue(typedArrayObtainStyledAttributes, "obtainStyledAttributes(...)");
            int i11 = Sk.JQAVH.DottedDividerTextView_dotRadius;
            O5Z56VT6 o5z56vt6 = O5Z56VT6.eszJ2B0a;
            this.dotRadius = o5z56vt6.m8rcW6(typedArrayObtainStyledAttributes.getDimension(i11, o5z56vt6.fIz14cTt(this.dotRadius)));
            this.dotSpacing = o5z56vt6.m8rcW6(typedArrayObtainStyledAttributes.getDimension(Sk.JQAVH.DottedDividerTextView_dotSpacing, o5z56vt6.fIz14cTt(this.dotSpacing)));
            this.textPadding = o5z56vt6.m8rcW6(typedArrayObtainStyledAttributes.getDimension(Sk.JQAVH.DottedDividerTextView_dotTextPadding, o5z56vt6.fIz14cTt(this.textPadding)));
            this.dotColor = typedArrayObtainStyledAttributes.getColor(Sk.JQAVH.DottedDividerTextView_dotColor, iELbhX59K);
            typedArrayObtainStyledAttributes.recycle();
        } else {
            this.dotColor = iELbhX59K;
        }
        paint.setColor(this.dotColor);
    }
}
