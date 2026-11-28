package com.paytm.android.pd.tomobile.widgets;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.util.AttributeSet;
import androidx.appcompat.widget.AppCompatTextView;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0015\b\u0007\u0018\u00002\u00020\u0001B\u0011\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005B\u001b\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u0004\u0010\bB#\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u0004\u0010\u000bJ\u0017\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u0015\u0010\u0012\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\t¢\u0006\u0004\b\u0012\u0010\u0013J\u0015\u0010\u0012\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u0014¢\u0006\u0004\b\u0012\u0010\u0015J\u0017\u0010\u0018\u001a\u00020\u000e2\b\u0010\u0017\u001a\u0004\u0018\u00010\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u0017\u0010\u001a\u001a\u00020\u000e2\b\u0010\u0017\u001a\u0004\u0018\u00010\u0016¢\u0006\u0004\b\u001a\u0010\u0019J\u0017\u0010\u001a\u001a\u00020\u000e2\b\b\u0001\u0010\u0017\u001a\u00020\t¢\u0006\u0004\b\u001a\u0010\u0013R\u0016\u0010\u001d\u001a\u00020\u00148\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001b\u0010\u001cR\"\u0010\"\u001a\u00020\t8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b \u0010!\"\u0004\b\u0018\u0010\u0013R\"\u0010&\u001a\u00020\t8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b#\u0010\u001f\u001a\u0004\b$\u0010!\"\u0004\b%\u0010\u0013R\"\u0010*\u001a\u00020\t8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b'\u0010\u001f\u001a\u0004\b(\u0010!\"\u0004\b)\u0010\u0013¨\u0006+"}, d2 = {"Lcom/paytm/android/pd/tomobile/widgets/CircularTextView;", "Landroidx/appcompat/widget/AppCompatTextView;", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "Landroid/util/AttributeSet;", "attrs", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "", "defStyleAttr", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "Landroid/graphics/Canvas;", "canvas", "", "draw", "(Landroid/graphics/Canvas;)V", "dp", "setStrokeWidth", "(I)V", "", "(F)V", "", "color", "setStrokeColor", "(Ljava/lang/String;)V", "setSolidColor", "njNibPNp", "F", "strokeWidth", "vo5p9AUA", "I", "getStrokeColor", "()I", "strokeColor", "gmzPK", "getMSolidColor", "setMSolidColor", "mSolidColor", "zYD7SXW6", "getRadius", "setRadius", "radius", "paytm-discovery_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class CircularTextView extends AppCompatTextView {

    /* JADX INFO: renamed from: gmzPK, reason: from kotlin metadata */
    public int mSolidColor;

    /* JADX INFO: renamed from: njNibPNp, reason: from kotlin metadata */
    public float strokeWidth;

    /* JADX INFO: renamed from: vo5p9AUA, reason: from kotlin metadata */
    public int strokeColor;

    /* JADX INFO: renamed from: zYD7SXW6, reason: from kotlin metadata */
    public int radius;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CircularTextView(Context context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        this.radius = -1;
    }

    @Override // android.view.View
    public void draw(Canvas canvas) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        Paint paint = new Paint();
        paint.setColor(this.mSolidColor);
        paint.setFlags(1);
        Paint paint2 = new Paint();
        paint2.setColor(this.strokeColor);
        paint2.setFlags(1);
        int height = getHeight();
        int width = getWidth();
        if (height <= width) {
            height = width;
        }
        int i10 = height / 2;
        if (i10 != this.radius) {
            this.radius = i10;
            int i11 = i10 * 2;
            setHeight(i11);
            setWidth(i11);
        }
        int i12 = this.radius;
        canvas.drawCircle(i12, i12, i12, paint2);
        int i13 = this.radius;
        canvas.drawCircle(i13, i13, i13 - this.strokeWidth, paint);
        super.draw(canvas);
    }

    public final int getMSolidColor() {
        return this.mSolidColor;
    }

    public final int getRadius() {
        return this.radius;
    }

    public final int getStrokeColor() {
        return this.strokeColor;
    }

    public final void setMSolidColor(int i10) {
        this.mSolidColor = i10;
    }

    public final void setRadius(int i10) {
        this.radius = i10;
    }

    public final void setSolidColor(String color) {
        this.mSolidColor = Color.parseColor(color);
    }

    public final void setStrokeColor(int i10) {
        this.strokeColor = i10;
    }

    public final void setStrokeWidth(int dp2) {
        this.strokeWidth = dp2 * getContext().getResources().getDisplayMetrics().density;
    }

    public final void setSolidColor(int color) {
        this.mSolidColor = color;
    }

    public final void setStrokeColor(String color) {
        this.strokeColor = Color.parseColor(color);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CircularTextView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        this.radius = -1;
    }

    public final void setStrokeWidth(float dp2) {
        this.strokeWidth = dp2 * getContext().getResources().getDisplayMetrics().density;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CircularTextView(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        Intrinsics.checkNotNullParameter(context, "context");
        this.radius = -1;
    }
}
