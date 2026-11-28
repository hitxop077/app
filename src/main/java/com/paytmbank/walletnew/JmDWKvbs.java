package com.paytmbank.walletnew;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.text.style.ImageSpan;
import android.view.View;
import com.paytm.android.chat.managers.connectivity.EK.lLImZ;
import java.lang.ref.WeakReference;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public final class JmDWKvbs extends ImageSpan {
    public final boolean gmzPK;
    public final View njNibPNp;
    public final boolean vo5p9AUA;
    public WeakReference xINpNt2d;
    public final float zYD7SXW6;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public JmDWKvbs(Drawable drawable, View view, int i10, boolean z10, boolean z11, float f10) {
        super(drawable, i10);
        Intrinsics.checkNotNullParameter(drawable, "drawable");
        Intrinsics.checkNotNullParameter(view, "view");
        this.njNibPNp = view;
        this.vo5p9AUA = z10;
        this.gmzPK = z11;
        this.zYD7SXW6 = f10;
    }

    @Override // android.text.style.DynamicDrawableSpan, android.text.style.ReplacementSpan
    public void draw(Canvas canvas, CharSequence charSequence, int i10, int i11, float f10, int i12, int i13, int i14, Paint paint) {
        float f11;
        float f12;
        int iEszJ2B0a;
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        Intrinsics.checkNotNullParameter(paint, "paint");
        Drawable drawableEszJ2B0a = eszJ2B0a();
        canvas.save();
        int i15 = paint.getFontMetricsInt().descent;
        float f13 = i14 - drawableEszJ2B0a.getBounds().bottom;
        if (!this.vo5p9AUA) {
            if (this.gmzPK) {
                f12 = i15 / 2;
                iEszJ2B0a = NUIvmoc.eszJ2B0a(1.0f, this.njNibPNp.getContext());
            } else {
                f11 = i15 / this.zYD7SXW6;
            }
            canvas.translate(f10, f13 - f11);
            drawableEszJ2B0a.draw(canvas);
            canvas.restore();
        }
        f12 = i15 / 2;
        iEszJ2B0a = NUIvmoc.eszJ2B0a(2.5f, this.njNibPNp.getContext());
        f11 = f12 + iEszJ2B0a;
        canvas.translate(f10, f13 - f11);
        drawableEszJ2B0a.draw(canvas);
        canvas.restore();
    }

    public final Drawable eszJ2B0a() {
        WeakReference weakReference = this.xINpNt2d;
        Drawable drawable = weakReference != null ? (Drawable) weakReference.get() : null;
        if (drawable == null) {
            drawable = getDrawable();
            this.xINpNt2d = new WeakReference(drawable);
        }
        Intrinsics.checkNotNull(drawable);
        return drawable;
    }

    @Override // android.text.style.DynamicDrawableSpan, android.text.style.ReplacementSpan
    public int getSize(Paint paint, CharSequence charSequence, int i10, int i11, Paint.FontMetricsInt fontMetricsInt) {
        Intrinsics.checkNotNullParameter(paint, "paint");
        Rect bounds = eszJ2B0a().getBounds();
        Intrinsics.checkNotNullExpressionValue(bounds, lLImZ.RJdUR);
        if (fontMetricsInt != null) {
            Paint.FontMetricsInt fontMetricsInt2 = paint.getFontMetricsInt();
            fontMetricsInt.ascent = fontMetricsInt2.ascent;
            fontMetricsInt.descent = fontMetricsInt2.descent;
            fontMetricsInt.top = fontMetricsInt2.top;
            fontMetricsInt.bottom = fontMetricsInt2.bottom;
        }
        return bounds.right;
    }

    public /* synthetic */ JmDWKvbs(Drawable drawable, View view, boolean z10, boolean z11, float f10, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(drawable, view, (i10 & 4) != 0 ? false : z10, (i10 & 8) != 0 ? true : z11, (i10 & 16) != 0 ? 2.0f : f10);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public JmDWKvbs(Drawable drawable, View view, boolean z10, boolean z11, float f10) {
        this(drawable, view, 0, z10, z11, f10);
        Intrinsics.checkNotNullParameter(drawable, "drawable");
        Intrinsics.checkNotNullParameter(view, "view");
    }
}
